package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RecipesFood
{
    private static final String __OBFID = "CL_00000084";

    /**
     * Adds the food recipes to the CraftingManager.
     */
    public void addRecipes(CraftingManager p_77608_1_)
    {
        p_77608_1_.addShapelessRecipe(new ItemStack(Items.mushroom_stew), new Object[] {Item.getItemById(464), Item.getItemById(465), Items.bowl});

        p_77608_1_.addRecipe(2, new ItemStack(Items.cookie, 8), new Object[] {"#X#", 'X', new ItemStack(Items.dye, 1, 3), '#', Items.dough});
        p_77608_1_.addRecipe(2, new ItemStack(Blocks.melon_block), new Object[] {"MMM", "MMM", "MMM", 'M', Items.melon});
        p_77608_1_.addRecipe(2, new ItemStack(Items.mashed_potatoes), new Object[] {"MMM", "MMM", " N ", 'M', Items.potato, 'N', Items.bowl});
        p_77608_1_.addRecipe(2, new ItemStack(Items.mushroom_stew), new Object[] {"X", "M", "N", 'M', Item.getItemById(464), 'X', Item.getItemById(465) , 'N', Items.bowl});
        p_77608_1_.addRecipe(2, new ItemStack(Items.mushroom_stew), new Object[] {"M", "X", "N", 'M', Item.getItemById(464), 'X', Item.getItemById(465) , 'N', Items.bowl});

        // p_77608_1_.addRecipe(new ItemStack(Items.melon_seeds), new Object[] {"M", 'M', Items.melon});
        //p_77608_1_.addRecipe(new ItemStack(Items.pumpkin_seeds, 4), new Object[] {"M", 'M', Blocks.pumpkin});
        p_77608_1_.addShapelessRecipe(new ItemStack(Items.pumpkin_pie), new Object[] {Blocks.pumpkin, Items.sugar, Items.egg, Items.dough});
        p_77608_1_.addShapelessRecipe(new ItemStack(Items.fermented_spider_eye), new Object[] {Items.spider_eye, Item.getItemById(464), Items.sugar});
        p_77608_1_.addShapelessRecipe(new ItemStack(Items.blaze_powder, 2), new Object[] {Items.blaze_rod});
        p_77608_1_.addShapelessRecipe(new ItemStack(Items.magma_cream), new Object[] {Items.blaze_powder, Items.slime_ball});
    }
}
