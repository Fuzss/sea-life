package fuzs.sealife.common.world.level.block.entity;

import fuzs.puzzleslib.common.api.block.v1.entity.TickingBlockEntity;
import fuzs.puzzleslib.common.api.container.v1.ContainerSerializationHelper;
import fuzs.sealife.common.init.ModBlockEntityTypes;
import fuzs.sealife.common.init.ModParticleTypes;
import fuzs.sealife.common.init.ModTags;
import fuzs.sealife.common.world.level.block.FishTrapBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ListBackedContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;

import java.util.Optional;

public class FishTrapBlockEntity extends BlockEntity implements ListBackedContainer, TickingBlockEntity {
    private final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);
    private float currentSpin;
    private float previousSpin;
    private ItemStack displayItem = ItemStack.EMPTY;

    public FishTrapBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntityTypes.FISH_TRAP_BLOCK_ENTITY_TYPE.value(), blockPos, blockState);
    }

    @Override
    public void clientTick(Level level, BlockPos blockPos, BlockState blockState) {
        RandomSource randomSource = level.getRandom();
        this.previousSpin = this.currentSpin;
        this.currentSpin = Mth.wrapDegrees(this.currentSpin + 5.0F);
        if (level.getGameTime() % 100L == 0L) {
            Optional<Holder<Item>> optional = level.registryAccess()
                    .lookupOrThrow(Registries.ITEM)
                    .getRandomElementOf(ModTags.Items.FISHING_BAIT_ITEM_TAG, randomSource);
            this.displayItem = optional.map(ItemStack::new).orElse(ItemStack.EMPTY);
        }

        if (randomSource.nextFloat() <= 0.5F) {
            Vec3 vec3 = randomPosInsideCage(blockPos, randomSource);
            if (blockState.getValue(FishTrapBlock.ENABLED) && this.isBaited()) {
                level.addParticle(ModParticleTypes.BUBBLE_PARTICLE_TYPE.value(),
                        vec3.x(),
                        vec3.y(),
                        vec3.z(),
                        0.0,
                        0.0,
                        0.0);
            }
        }
    }

    private static Vec3 randomPosInsideCage(BlockPos pos, RandomSource random) {
        return Vec3.atLowerCornerOf(pos)
                .add(Mth.nextDouble(random, 0.1, 0.9),
                        Mth.nextDouble(random, 0.25, 1.25),
                        Mth.nextDouble(random, 0.1, 0.9));
    }

    public float getSpin(float partialTick) {
        return Mth.rotLerp(partialTick, this.previousSpin, this.currentSpin);
    }

    public boolean isBaited() {
        return this.getItem(0).is(ModTags.Items.FISHING_BAIT_ITEM_TAG);
    }

    public ItemStack getDisplayItem() {
        if (this.isBaited()) {
            return ItemStack.EMPTY;
        } else {
            ItemStack itemStack = this.getItem(0);
            return itemStack.isEmpty() ? this.displayItem : itemStack;
        }
    }

    @Override
    protected void loadAdditional(ValueInput valueInput) {
        super.loadAdditional(valueInput);
        ContainerSerializationHelper.loadAllItems(valueInput, this.items);
    }

    @Override
    protected void saveAdditional(ValueOutput valueOutput) {
        super.saveAdditional(valueOutput);
        ContainerHelper.saveAllItems(valueOutput, this.items, true);
    }

    @Override
    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level != null) {
            this.level.sendBlockUpdated(this.worldPosition,
                    this.getBlockState(),
                    this.getBlockState(),
                    Block.UPDATE_ALL);
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return this.saveCustomOnly(registries);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (this.level != null) {
            Containers.dropContents(this.level, pos, this.getItems());
        }
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter componentGetter) {
        super.applyImplicitComponents(componentGetter);
        componentGetter.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
                .copyInto(this.getItems());
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        components.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(this.getItems()));
    }

    @Override
    public void removeComponentsFromTag(ValueOutput valueOutput) {
        valueOutput.discard("Items");
    }
}
