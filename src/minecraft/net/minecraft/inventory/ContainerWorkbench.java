package net.minecraft.inventory;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.world.World;

public class ContainerWorkbench extends Container
{
    /** The crafting matrix inventory (3x3). */
    public InventoryCrafting craftMatrix = new InventoryCrafting(this, 3, 3);
    public IInventory craftResult = new InventoryCraftResult();
    private World worldObj;
    public int posX;
    public int posY;
    public int posZ;
    private static final String __OBFID = "CL_00001744";
    private InventoryPlayer inventoryplayer;
    private StatFileWriter stats;

    public ContainerWorkbench(StatFileWriter fw, InventoryPlayer p_i1808_1_, World p_i1808_2_, int p_i1808_3_, int p_i1808_4_, int p_i1808_5_)
    {
        this.worldObj = p_i1808_2_;
        this.posX = p_i1808_3_;
        this.posY = p_i1808_4_;
        this.posZ = p_i1808_5_;
        this.inventoryplayer = p_i1808_1_;
        this.stats = fw;
        
        this.addSlotToContainer(new SlotCrafting(p_i1808_1_.player, this.craftMatrix, this.craftResult, 0, 124, 35)
        {
            public boolean canTakeStack(EntityPlayer p_82869_1_)
            {
            	if(this.getStack() == null) return false;
            	
            	boolean flag = p_82869_1_.getString().charAt(Item.getIdFromItem(this.getStack().getItem())) == '1';
            	/*
            	if(!stats.hasAchievementUnlocked(AchievementList.smelting) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.furnace))
            	{
            		return false;
            	}
            	
            	if(!stats.hasAchievementUnlocked(AchievementList.cooking) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.oven))
            	{
            		return false;
            	}
            	
            	if(!stats.hasAchievementUnlocked(AchievementList.cooking) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.cooking_table))
            	{
            		return false;
            	}
            	
            	if(!stats.hasAchievementUnlocked(AchievementList.mechanics) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.gearbox))
            	{
            		return false;
            	}
            	
            	if(!stats.hasAchievementUnlocked(AchievementList.mechanics) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.windmill))
            	{
            		return false;
            	}
            	
            	if(!stats.hasAchievementUnlocked(AchievementList.mechanics) && this.getStack().getItem() == Item.getItemFromBlock(Blocks.sprinkler))
            	{
            		return false;
            	}
            	
            	/*
            	if(!stats.hasAchievementUnlocked(AchievementList.agriculture) && this.getStack().getItem() instanceof ItemHoe)
            	{
            		return false;
            	}*/
            	
            	return (thePlayer.experienceLevel >= this.getStack().getItem().getCraftingCost() || flag) && this.getHasStack();
            }
            
            public void onPickupFromSlot(EntityPlayer p_82870_1_, ItemStack p_82870_2_) 
            {
            	//System.out.println(thePlayer.getTest());
            	if(p_82870_2_ != null && p_82870_2_.getItem()!=null)
            	{
                	boolean flag = p_82870_1_.getString().charAt(Item.getIdFromItem(p_82870_2_.getItem())) == '1';

                	destroyIngredients(p_82870_2_);
                	
            		if(!flag && !p_82870_1_.worldObj.isClient)
            		{
            			thePlayer.addExperienceLevel(-p_82870_2_.getItem().getCraftingCost());
            		}
        			if(!thePlayer.worldObj.isClient)
        			{
        				thePlayer.updateString(Item.getIdFromItem(p_82870_2_.getItem()));
        				System.out.println(thePlayer.getString());
        			}
            	}
            	super.onPickupFromSlot(p_82870_1_, p_82870_2_);
            }
            
            public void destroyIngredients(ItemStack stack)
            {
            	if(stack.getItem() == Items.dough)
            	{
            		for(int i = 0; i < craftMatrix.getSizeInventory(); i ++)
            		{
            			if(craftMatrix.getStackInSlot(i)!=null)
            			{
	            			if(craftMatrix.getStackInSlot(i).getItem() == Items.flour)
	            			{
	            				craftMatrix.getStackInSlot(i).stackSize-=9;
	            			}
	            			if(craftMatrix.getStackInSlot(i).getItem() == Items.sugar)
	            			{
	            				craftMatrix.getStackInSlot(i).stackSize-=2;
	            			}
	            			if(craftMatrix.getStackInSlot(i).getItem() == Items.egg)
	            			{
	            				craftMatrix.getStackInSlot(i).stackSize-=1;
	            			}
	            			if(craftMatrix.getStackInSlot(i).getItem() == Items.sunflower_oil)
	            			{
	            				thePlayer.inventory.addItemStackToInventory(new ItemStack(Items.bucket));
	            			}
	            			if(craftMatrix.getStackInSlot(i).getItem() == Items.sea_salt)
	            			{
	            				craftMatrix.getStackInSlot(i).stackSize-=1;
	            			}
            			}
            		}
            	}
            	
            }
        });
        int var6;
        int var7;

        for (var6 = 0; var6 < 3; ++var6)
        {
            for (var7 = 0; var7 < 3; ++var7)
            {
                this.addSlotToContainer(new Slot(this.craftMatrix, var7 + var6 * 3, 30 + var7 * 18, 17 + var6 * 18));
            }
        }

        for (var6 = 0; var6 < 3; ++var6)
        {
            for (var7 = 0; var7 < 9; ++var7)
            {
                this.addSlotToContainer(new Slot(p_i1808_1_, var7 + var6 * 9 + 9, 8 + var7 * 18, 84 + var6 * 18));
            }
        }

        for (var6 = 0; var6 < 9; ++var6)
        {
            this.addSlotToContainer(new Slot(p_i1808_1_, var6, 8 + var6 * 18, 142));
        }

        this.onCraftMatrixChanged(this.craftMatrix);
    }

    /**
     * Callback for when the crafting matrix is changed.
     */
    public void onCraftMatrixChanged(IInventory p_75130_1_)
    {
    	Block table = this.worldObj.getBlock(this.posX, this.posY, this.posZ);
    	System.out.println("x: " + posX + " y: " + posY + " z: " + posZ); 
    	if(table == Blocks.stonecutter)
    	{
    		this.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingStonecutterRecipe(this.craftMatrix, this.worldObj));
    	}
    	else if(table == Blocks.cooking_table)
    	{
    		this.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingCookingRecipe(this.craftMatrix, this.worldObj));
    		//if(CraftingManager.getInstance().findMushroomStewRecipe(this.craftMatrix, this.worldObj) == null)
    		{
    			//this.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findDoughRecipe(this.craftMatrix, this.worldObj));
    		}
    	}
    	else
    	{
    		this.craftResult.setInventorySlotContents(0, CraftingManager.getInstance().findMatchingRecipe(this.craftMatrix, this.worldObj));
    	}
    }

    /**
     * Called when the container is closed.
     */
    public void onContainerClosed(EntityPlayer p_75134_1_)
    {
        super.onContainerClosed(p_75134_1_);

        if (!this.worldObj.isClient)
        {
            for (int var2 = 0; var2 < 9; ++var2)
            {
                ItemStack var3 = this.craftMatrix.getStackInSlotOnClosing(var2);

                if (var3 != null)
                {
                    p_75134_1_.dropPlayerItemWithRandomChoice(var3, false);
                }
            }
        }
    }

    public boolean canInteractWith(EntityPlayer p_75145_1_)
    {
    	Block thisblock = this.worldObj.getBlock(this.posX, this.posY, this.posZ);
        return thisblock != Blocks.crafting_table && thisblock != Blocks.stonecutter && thisblock != Blocks.cooking_table ? false : p_75145_1_.getDistanceSq((double)this.posX + 0.5D, (double)this.posY + 0.5D, (double)this.posZ + 0.5D) <= 64.0D;
    }

    /**
     * Called when a player shift-clicks on a slot. You must override this or you will crash when someone does that.
     */
    public ItemStack transferStackInSlot(EntityPlayer p_82846_1_, int p_82846_2_)
    {
        ItemStack var3 = null;
        Slot var4 = (Slot)this.inventorySlots.get(p_82846_2_);

        if (var4 != null && var4.getHasStack())
        {
            ItemStack var5 = var4.getStack();
            var3 = var5.copy();

            if (p_82846_2_ == 0)
            {
                if (!this.mergeItemStack(var5, 10, 46, true))
                {
                    return null;
                }
                var4.onSlotChange(var5, var3);
            }
            else if (p_82846_2_ >= 10 && p_82846_2_ < 37)
            {
                if (!this.mergeItemStack(var5, 37, 46, false))
                {
                    return null;
                }
            }
            else if (p_82846_2_ >= 37 && p_82846_2_ < 46)
            {
                if (!this.mergeItemStack(var5, 10, 37, false))
                {
                    return null;
                }
            }
            else if (!this.mergeItemStack(var5, 10, 46, false))
            {
                return null;
            }

            if (var5.stackSize == 0)
            {
                var4.putStack((ItemStack)null);
            }
            else
            {
                var4.onSlotChanged();
            }

            if (var5.stackSize == var3.stackSize)
            {
                return null;
            }

            var4.onPickupFromSlot(p_82846_1_, var5);
        }

        return var3;
    }

    public boolean func_94530_a(ItemStack p_94530_1_, Slot p_94530_2_)
    {
        return p_94530_2_.inventory != this.craftResult && super.func_94530_a(p_94530_1_, p_94530_2_);
    }
}
