package net.minecraft.item.crafting;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemStack;

public class FurnaceRecipes
{
    private static final FurnaceRecipes smeltingBase = new FurnaceRecipes();

    /** The list of smelting results. */
    private Map smeltingList = new HashMap();
    private Map cookingList = new HashMap();
    private Map experienceList = new HashMap();
    private Map millingList = new HashMap();
    private Map cuttingList = new HashMap();
    private static final String __OBFID = "CL_00000085";

    /**
     * Used to call methods addSmelting and getSmeltingResult.
     */
    public static FurnaceRecipes smelting()
    {
        return smeltingBase;
    }

    private FurnaceRecipes()
    {
        this.addSmelting(Blocks.iron_ore, new ItemStack(Items.iron_ingot), 0.7F);
        this.addSmelting(Blocks.gold_ore, new ItemStack(Items.gold_ingot), 1.0F);
        this.addSmeltingForItem(Items.iron_chunk, new ItemStack(Items.iron_ingot), 0.7F);
        this.addSmeltingForItem(Items.gold_chunk, new ItemStack(Items.gold_ingot), 1.0F);
        this.addSmelting(Blocks.diamond_ore, new ItemStack(Items.diamond), 1.0F);
        this.addSmelting(Blocks.sand, new ItemStack(Blocks.glass), 0.1F);
        this.addCookingForItem(Items.porkchop, new ItemStack(Items.cooked_porkchop), 0.35F);
        this.addCookingForItem(Items.beef, new ItemStack(Items.cooked_beef), 0.35F);
        this.addCookingForItem(Items.chicken, new ItemStack(Items.cooked_chicken), 0.35F);
        this.addSmelting(Blocks.cobblestone, new ItemStack(Blocks.stone), 0.1F);
        this.addSmeltingForItem(Items.clay_ball, new ItemStack(Items.brick), 0.3F);
        this.addSmelting(Blocks.clay, new ItemStack(Blocks.hardened_clay), 0.35F);
        this.addCooking(Blocks.cactus, new ItemStack(Items.dye, 1, 2), 0.2F);
        this.addCookingForItem(Items.dough, new ItemStack(Items.bread, 1, 2), 1.0F);
        this.addCooking(Block.getBlockById(249), new ItemStack(Items.cooked_beef, 1, 2), 1.0F);
        this.addSmelting(Blocks.log, new ItemStack(Items.coal, 1, 1), 0.15F);
        this.addSmelting(Blocks.log2, new ItemStack(Items.coal, 1, 1), 0.15F);
        this.addSmelting(Blocks.emerald_ore, new ItemStack(Items.emerald), 1.0F);
        this.addSmelting(Blocks.tnt, new ItemStack(Blocks.tnt), 0.0F);
        this.addCutting(Blocks.log, new ItemStack(Blocks.planks), 1.0F);
        this.addCutting(Blocks.log2, new ItemStack(Blocks.planks), 1.0F);
        this.addCutting(Blocks.planks, new ItemStack(Blocks.boards), 1.0F);
        //this.addSmeltingForItem(Items.potato, new ItemStack(Items.baked_potato), 0.35F);
        //this.addSmelting(Blocks.netherrack, new ItemStack(Items.netherbrick), 0.1F);
        ItemFishFood.FishType[] var1 = ItemFishFood.FishType.values();
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; ++var3)
        {
            ItemFishFood.FishType var4 = var1[var3];

            if (var4.func_150973_i())
            {
                this.addRecipe(new ItemStack(Items.fish, 1, var4.func_150976_a()), new ItemStack(Items.cooked_fished, 1, var4.func_150976_a()), 0.35F);
            }
        }

        this.addSmelting(Blocks.coal_ore, new ItemStack(Items.coal), 0.1F);
        this.addSmelting(Blocks.redstone_ore, new ItemStack(Items.redstone), 0.7F);
        this.addSmelting(Blocks.lapis_ore, new ItemStack(Items.dye, 1, 4), 0.2F);
        this.addSmelting(Blocks.quartz_ore, new ItemStack(Items.quartz), 0.2F);
        this.addMillingRecipe(new ItemStack(Item.getItemFromBlock(Blocks.double_plant)), new ItemStack(Item.getItemFromBlock(Blocks.double_plant)), 0.1F);
        
        this.addMillingForItem(Items.wheat, new ItemStack(Items.flour), 0.1F);
        this.addMillingForItem(Items.reeds, new ItemStack(Items.sugar), 0.1F);
    }
    
    public void addCutting(Block p_151393_1_, ItemStack p_151393_2_, float p_151393_3_)
    {
    	this.addCuttingForItem(Item.getItemFromBlock(p_151393_1_), p_151393_2_, p_151393_3_);
    }
    
    public void addCuttingForItem(Item p_151396_1_, ItemStack p_151396_2_, float p_151396_3_)
    {
        this.addCuttingRecipe(new ItemStack(p_151396_1_, 1, 32767), p_151396_2_, p_151396_3_);
    }
    
    public void addCuttingRecipe(ItemStack s0, ItemStack s1, float f1)
    {
    	this.cuttingList.put(s0, s1);
        this.experienceList.put(s1, Float.valueOf(f1));
    }

    public void addSmelting(Block p_151393_1_, ItemStack p_151393_2_, float p_151393_3_)
    {
        this.addSmeltingForItem(Item.getItemFromBlock(p_151393_1_), p_151393_2_, p_151393_3_);
    }

    public void addSmeltingForItem(Item p_151396_1_, ItemStack p_151396_2_, float p_151396_3_)
    {
        this.addRecipe(new ItemStack(p_151396_1_, 1, 32767), p_151396_2_, p_151396_3_);
    }

    public void addRecipe(ItemStack p_151394_1_, ItemStack p_151394_2_, float p_151394_3_)
    {
        this.smeltingList.put(p_151394_1_, p_151394_2_);
        this.experienceList.put(p_151394_2_, Float.valueOf(p_151394_3_));
    }
    
    public void addMilling(Block block, ItemStack stack, float f1)
    {
    	this.addMillingForItem(Item.getItemFromBlock(block), stack, f1);
    }
    
    public void addMillingForItem(Item item, ItemStack stack, float f1)
    {
    	this.addMillingRecipe(new ItemStack(item, 1, 32767), stack, f1);
    }
    
    public void addMillingRecipe(ItemStack s0, ItemStack s1, float f1)
    {
    	this.millingList.put(s0, s1);
        this.experienceList.put(s1, Float.valueOf(f1));
    }
    
    public void addCooking(Block p_151393_1_, ItemStack p_151393_2_, float p_151393_3_)
    {
        this.addCookingForItem(Item.getItemFromBlock(p_151393_1_), p_151393_2_, p_151393_3_);
    }

    public void addCookingForItem(Item p_151396_1_, ItemStack p_151396_2_, float p_151396_3_)
    {
        this.addCookingRecipe(new ItemStack(p_151396_1_, 1, 32767), p_151396_2_, p_151396_3_);
    }

    public void addCookingRecipe(ItemStack p_151394_1_, ItemStack p_151394_2_, float p_151394_3_)
    {
        this.cookingList.put(p_151394_1_, p_151394_2_);
        this.experienceList.put(p_151394_2_, Float.valueOf(p_151394_3_));
    }

    public ItemStack getSmeltingResult(ItemStack p_151395_1_)
    {
        Iterator var2 = this.smeltingList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return null;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.compareItemStacks(p_151395_1_, (ItemStack)var3.getKey()));

        return (ItemStack)var3.getValue();
    }
    
    public ItemStack getCookingResult(ItemStack p_151395_1_)
    {
        Iterator var2 = this.cookingList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return null;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.compareItemStacks(p_151395_1_, (ItemStack)var3.getKey()));

        return (ItemStack)var3.getValue();
    }
    
    public ItemStack getMillingResult(ItemStack p_151395_1_)
    {
        Iterator var2 = this.millingList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return null;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.compareItemStacks(p_151395_1_, (ItemStack)var3.getKey()));

        return (ItemStack)var3.getValue();
    }
    
    public ItemStack getCuttingResult(ItemStack p_151395_1_)
    {
        Iterator var2 = this.cuttingList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return null;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.compareItemStacks(p_151395_1_, (ItemStack)var3.getKey()));

        return (ItemStack)var3.getValue();
    }

    private boolean compareItemStacks(ItemStack p_151397_1_, ItemStack p_151397_2_)
    {
        return p_151397_2_.getItem() == p_151397_1_.getItem() && (p_151397_2_.getItemDamage() == 32767 || p_151397_2_.getItemDamage() == p_151397_1_.getItemDamage());
    }

    public Map getSmeltingList()
    {
        return this.smeltingList;
    }
    
    public Map getCookingList()
    {
        return this.cookingList;
    }
    
    public Map getMillingList()
    {
    	return this.millingList;
    }

    public float getSmeltingExperience(ItemStack p_151398_1_)
    {
        Iterator var2 = this.experienceList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return 0.0F;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.compareItemStacks(p_151398_1_, (ItemStack)var3.getKey()));

        return ((Float)var3.getValue()).floatValue();
    }
}
