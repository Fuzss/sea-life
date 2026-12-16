package fuzs.sealife.common.data;

import fuzs.puzzleslib.common.api.data.v3.recipes.AbstractRecipeProvider;
import fuzs.sealife.common.init.ModItems;
import fuzs.sealife.common.init.ModTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

public class ModRecipeProvider extends AbstractRecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    public void buildRecipes() {
        //Food
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.FOOD, ModItems.FISH_FINGERS.value())
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(Items.BREAD)
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(Items.BREAD)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG),
                        this.has(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG))
                .save(this.output);
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.FOOD, ModItems.SASHIMI.value())
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG),
                        this.has(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG))
                .save(this.output);
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.FOOD, ModItems.FISH_STEW.value())
                .requires(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG)
                .requires(Items.CARROT)
                .requires(Items.BAKED_POTATO)
                .requires(Items.BEETROOT)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG),
                        this.has(ModTags.Items.RAW_FISH_FOODS_ITEM_TAG))
                .save(this.output);
        //Machines
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.DECORATIONS, ModItems.FISH_TRAP.value())
                .define('W', ItemTags.LOGS)
                .define('S', Items.STRING)
                .pattern("WSW")
                .pattern("S S")
                .pattern("WSW")
                .unlockedBy(getHasName(Items.STRING), this.has(Items.STRING))
                .save(this.output);
        ShapedRecipeBuilder.shaped(this.items, RecipeCategory.DECORATIONS, ModItems.HATCHERY.value())
                .define('F', ItemTags.WOODEN_FENCES)
                .define('S', ItemTags.WOODEN_SLABS)
                .pattern("F F")
                .pattern("F F")
                .pattern("SSS")
                .unlockedBy(getHasName(ItemTags.PLANKS), this.has(ItemTags.PLANKS))
                .save(this.output);
        //Recycler
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.MISC, Items.BONE_MEAL, 7)
                .requires(ModItems.FISH_BONES.value())
                .unlockedBy(getHasName(ModItems.FISH_BONES.value()), this.has(ModItems.FISH_BONES.value()))
                .save(this.output);
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.MISC, Items.LEATHER, 3)
                .requires(ModItems.OLD_BOOT.value())
                .unlockedBy(getHasName(ModItems.OLD_BOOT.value()), this.has(ModItems.OLD_BOOT.value()))
                .save(this.output);
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.MISC, Items.IRON_NUGGET, 5)
                .requires(ModItems.EMPTY_CAN.value())
                .unlockedBy(getHasName(ModItems.EMPTY_CAN.value()), this.has(ModItems.EMPTY_CAN.value()))
                .save(this.output);
        ShapelessRecipeBuilder.shapeless(this.items, RecipeCategory.MISC, Items.COAL, 3)
                .requires(ModItems.FISH_FOSSIL.value())
                .unlockedBy(getHasName(ModItems.FISH_FOSSIL.value()), this.has(ModItems.FISH_FOSSIL.value()))
                .save(this.output);
    }
}
