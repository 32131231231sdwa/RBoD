package net.minecraft.tileentity;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockMillingStone;
import net.minecraft.block.BlockOven;
import net.minecraft.block.BlockSawmill;
import net.minecraft.block.material.Material;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityButcheryTable extends TileEntity implements IInventory
{
	private static final int[] SLOTS_TOP = new int[] {0};
    private static final int[] SLOTS_BOTTOM = new int[] {2, 1};
    private static final int[] SLOTS_SIDES = new int[] {1};
    public ItemStack[] tableItemStacks = new ItemStack[32];
    public int burnTime;
    public int currentItemBurnTime;
    public int cookTime;
    private String customName;
    private static final String __OBFID = "CL_00000357";
    private int speedMultiplier = 1;
    public int angle = 0;
    public boolean canMill = false;

    /**
     * Returns the number of slots in the inventory.
     */
    public int getSizeInventory()
    {
        return this.tableItemStacks.length;
    }
    
    public int getSpeedMultiplier()
    {
    	return this.speedMultiplier;
    }
    
    public void setSpeedMultiplier(int i)
    {
    	this.speedMultiplier = i;
    }

    /**
     * Returns the stack in slot i
     */
    public ItemStack getStackInSlot(int p_70301_1_)
    {
        return this.tableItemStacks[p_70301_1_];
    }

    /**
     * Removes from an inventory slot (first arg) up to a specified number (second arg) of items and returns them in a
     * new stack.
     */
    public ItemStack decrStackSize(int p_70298_1_, int p_70298_2_)
    {
        if (this.tableItemStacks[p_70298_1_] != null)
        {
            ItemStack var3;

            if (this.tableItemStacks[p_70298_1_].stackSize <= p_70298_2_)
            {
                var3 = this.tableItemStacks[p_70298_1_];
                this.tableItemStacks[p_70298_1_] = null;
                return var3;
            }
            else
            {
                var3 = this.tableItemStacks[p_70298_1_].splitStack(p_70298_2_);

                if (this.tableItemStacks[p_70298_1_].stackSize == 0)
                {
                    this.tableItemStacks[p_70298_1_] = null;
                }

                return var3;
            }
        }
        else
        {
            return null;
        }
    }

    /**
     * When some containers are closed they call this on each slot, then drop whatever it returns as an EntityItem -
     * like when you close a workbench GUI.
     */
    public ItemStack getStackInSlotOnClosing(int p_70304_1_)
    {
        if (this.tableItemStacks[p_70304_1_] != null)
        {
            ItemStack var2 = this.tableItemStacks[p_70304_1_];
            this.tableItemStacks[p_70304_1_] = null;
            return var2;
        }
        else
        {
            return null;
        }
    }

    /**
     * Sets the given item stack to the specified slot in the inventory (can be crafting or armor sections).
     */
    public void setInventorySlotContents(int p_70299_1_, ItemStack p_70299_2_)
    {
        this.tableItemStacks[p_70299_1_] = p_70299_2_;

        if (p_70299_2_ != null && p_70299_2_.stackSize > this.getInventoryStackLimit())
        {
            p_70299_2_.stackSize = this.getInventoryStackLimit();
        }
    }

    /**
     * Returns the name of the inventory
     */
    public String getInventoryName()
    {
        return this.isInventoryNameLocalized() ? this.customName : "container.furnace";
    }

    /**
     * Returns if the inventory name is localized
     */
    public boolean isInventoryNameLocalized()
    {
        return this.customName != null && this.customName.length() > 0;
    }

    public void func_145951_a(String p_145951_1_)
    {
        this.customName = p_145951_1_;
    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        super.readFromNBT(p_145839_1_);
        NBTTagList var2 = p_145839_1_.getTagList("Items", 10);
        this.tableItemStacks = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); ++var3)
        {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            byte var5 = var4.getByte("Slot");

            if (var5 >= 0 && var5 < this.tableItemStacks.length)
            {
                this.tableItemStacks[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }

        this.burnTime = p_145839_1_.getShort("BurnTime");
        this.cookTime = p_145839_1_.getShort("CookTime");
        this.currentItemBurnTime = getItemBurnTime(this.tableItemStacks[1]);

        if (p_145839_1_.func_150297_b("CustomName", 8))
        {
            this.customName = p_145839_1_.getString("CustomName");
        }
    }

    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        super.writeToNBT(p_145841_1_);
        p_145841_1_.setShort("BurnTime", (short)this.burnTime);
        p_145841_1_.setShort("CookTime", (short)this.cookTime);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.tableItemStacks.length; ++var3)
        {
            if (this.tableItemStacks[var3] != null)
            {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.tableItemStacks[var3].writeToNBT(var4);
                var2.appendTag(var4);
            }
        }

        p_145841_1_.setTag("Items", var2);

        if (this.isInventoryNameLocalized())
        {
            p_145841_1_.setString("CustomName", this.customName);
        }
    }

    /**
     * Returns the maximum stack size for a inventory slot.
     */
    public int getInventoryStackLimit()
    {
        return 64;
    }

    public int func_145953_d(int p_145953_1_)
    {
        return this.cookTime * p_145953_1_ / 200;
    }

    public boolean func_145950_i()
    {
        return this.burnTime > 0;
    }
    
    public boolean speedUpProcess()
    {
        double var4 = 16.0D;
        double var6 = 8D;

        List var8 = this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, AxisAlignedBB.getBoundingBox((double)this.coordX - var4, (double)this.coordY - var6, (double)this.coordZ - var4, (double)this.coordX + var4, (double)this.coordY + var6, (double)this.coordZ + var4));
        if(var8 != null)
        {
        	for(int i = 0; i < var8.size(); i ++)
        	{
        		EntityPlayer player = (EntityPlayer) var8.get(i);
        		if(player.isPlayerSleeping()) return true;
        	}
        }
        return false;
    }

    public void updateEntity()
    {
        boolean var1 = this.burnTime > 0;
        boolean var2 = false;

        int speed = 1;
        
    	customName = "Butchery Table";
    	
    	{
    		this.burnTime = 0;
    	}
        
        if (this.burnTime > 0)
        {
            this.burnTime-=speed;
        }

        if (!this.worldObj.isClient)
        {
            if (this.tableItemStacks[1]!=null)
            if(this.tableItemStacks[1].getItem() instanceof ItemAxe)
            {
            	this.smeltItem();
                var2 = true;
            }

        }

        if (var2)
        {
            this.onInventoryChanged();
        }
    }
    
    /*
    private boolean canSmelt()
    {
        if (this.tableItemStacks[0] == null)
        {
            return false;
        }
        else
        {
        	int type = 0;
            ItemStack var1;
            switch (type)
            {
	            case 1 :
	            	var1 = FurnaceRecipes.smelting().getCookingResult(this.tableItemStacks[0]);
	            	break;
	            case 2 :
	            	var1 = FurnaceRecipes.smelting().getMillingResult(this.tableItemStacks[0]);
	            	break;
	            case 3 :
	            	var1 = FurnaceRecipes.smelting().getCuttingResult(this.tableItemStacks[0]);
	            	break;
	            default :
	            	var1 = FurnaceRecipes.smelting().getSmeltingResult(this.tableItemStacks[0]);
	            	break;
            }
            return var1 == null ? false : (this.tableItemStacks[2] == null ? true : (!this.tableItemStacks[2].isItemEqual(var1) ? false : (this.tableItemStacks[2].stackSize < this.getInventoryStackLimit() && this.tableItemStacks[2].stackSize < this.tableItemStacks[2].getMaxStackSize() ? true : this.tableItemStacks[2].stackSize < var1.getMaxStackSize())));
        }
    }*/
    
    public void craft(int level, Item item, int intIn)
    {
    	this.tableItemStacks[0]=null;
    	this.worldObj.playSoundEffect(coordX, coordY, coordZ, "random.sawmill", 0.8F, 1.2F);
    	
		for(int j = 0; j < this.worldObj.rand.nextInt(level) + intIn; j++)
    	for(int i = 9; i < 18; i ++)
    	{
    		if(this.tableItemStacks[i] == null)
    		{
                this.tableItemStacks[i] = new ItemStack(item);
                break;
    		}
    	}
    }

    public void smeltItem()
    {
        if (true)
        {        	
        	int type = 3;
            ItemAxe axe = (ItemAxe)tableItemStacks[1].getItem();
            int level = axe.getToolMaterial().getHarvestLevel();
            
            int bonus = level>=2 ? 1 : 0;
            
        	//this.worldObj.playSoundEffect(coordX, coordY, coordZ, "random.sawmill", 0.8F, 1.2F);

            /*
            switch (type)
            {
	            case 1 :
	            	var1 = FurnaceRecipes.smelting().getCookingResult(this.tableItemStacks[0]);
	            	break;
	            case 2 :
	            	var1 = FurnaceRecipes.smelting().getMillingResult(this.tableItemStacks[0]);
	            	break;
	            case 3 :
	            	var1 = FurnaceRecipes.smelting().getCuttingResult(this.tableItemStacks[0]);
	            	break;
	            default :
	            	var1 = FurnaceRecipes.smelting().getCuttingResult(this.tableItemStacks[0]);
	            	break;
            }*/
                     
            if(tableItemStacks[0]!=null && !this.worldObj.isClient)
            {
	            if(Item.getIdFromItem(tableItemStacks[0].getItem()) == 247)
	            {
	            	this.craft(level, Items.porkchop, 1);
	            }
	            
	            else if(Item.getIdFromItem(tableItemStacks[0].getItem()) == 248)
	            {
	            	this.craft(level, Item.getItemFromBlock(Blocks.wool), 1);
	            }
	            
	            else if(Item.getIdFromItem(tableItemStacks[0].getItem()) == 249)
	            {
	            	this.craft(level, Items.beef, 1);
	            	this.craft(level, Items.leather, 0);
	            }
	            
	            else if(Item.getIdFromItem(tableItemStacks[0].getItem()) == 250)
	            {
	            	this.craft(level, Items.feather, 0);
	            	
	            	for(int i = 9; i < 18; i ++)
	            	{
	            		if(this.tableItemStacks[i] == null)
	            		{
	                        this.tableItemStacks[i] = new ItemStack(Items.chicken);
	                        break;
	            		}
	            	}
	            }
	            
	            else if(Item.getIdFromItem(tableItemStacks[0].getItem()) == 251)
	            {
	            	this.craft(level, Items.dye, 1);
	            }
            }
            
            /*
            if(var1 != null)
            {
	            if(var1.getItem() == Items.cooked_beef || var1.getItem() == Items.cooked_porkchop || var1.getItem() == Items.cooked_chicken)
	            {
	            	for(int i = 9; i < 16; i ++)
	            	{
	            		if(this.tableItemStacks[i] == null)
	            		{
	                        this.tableItemStacks[i] = new ItemStack(Items.tallow);
	                        this.tableItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4);
	                        break;
	            		}
	                    else if (this.tableItemStacks[i].getItem() == Items.tallow && this.tableItemStacks[i].stackSize < 64)
	                    {
	                        this.tableItemStacks[i].stackSize+=this.worldObj.rand.nextInt(5);
	                        break;
	                    }
	                    else continue;
	            	}
	            }
	            else if(var1.getItem() == Item.getItemFromBlock(Blocks.planks))
	            {
	            	for(int i = 9; i < 16; i ++)
	            	{
	            		if(this.tableItemStacks[i] == null)
	            		{
	                        this.tableItemStacks[i] = new ItemStack(Blocks.planks);
	                        this.tableItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4) + 4;
	                        break;
	            		}
	                    else if (this.tableItemStacks[i].getItem() == Item.getItemFromBlock(Blocks.planks) && this.tableItemStacks[i].stackSize < 64)
	                    {
	                        this.tableItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4) + 4;
	                        break;
	                    }
	                    else continue;
	            	}
	            }
            }

            
            /*
            if(this.tableItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.planks))
            {
            	this.tableItemStacks[2] = null;
            }
                
            else if(this.tableItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.tnt))
            {
            	float offsetX = 0;
            	float offsetZ = 0;
            	
            	if(this.blockMetadata == 2) offsetZ = -1;
            	if(this.blockMetadata == 3) offsetZ = 1;
            	if(this.blockMetadata == 4) offsetX = -1;
            	if(this.blockMetadata == 5) offsetX = 1;
            	
            	

            	EntityTNTPrimed tnt = new EntityTNTPrimed(this.worldObj);
            	tnt.setPosition(this.coordX + 0.5D + offsetX, this.coordY + 1.0D, this.coordZ + 0.5D + offsetZ);
            	tnt.motionY = 0.2F;
            	tnt.motionX = offsetX*0.1F;
            	tnt.motionZ = offsetZ*0.1F;
            	tnt.fuse = 80;
            	if(!this.worldObj.isClient){
            		this.worldObj.spawnEntityInWorld(tnt);
            		this.worldObj.playSoundAtEntity(tnt, "game.tnt.primed", 1.0F, 1.0F);
            	}
            	
            	this.tableItemStacks[2] = null;
            }
            */

           // else this.getBonusItems();
        }
    }
    
    public void getBonusItems()
    {
        if(this.tableItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.double_plant))
        {
        	for(int i = 9; i < 16; i ++)
        	{
        		if(this.tableItemStacks[i] != null)
        		{
        			if(this.tableItemStacks[i].getItem() == Items.bucket)
        			{
        				this.tableItemStacks[i] = new ItemStack(Items.sunflower_oil);
        				break;
        			}
        		}
        	}
        	this.tableItemStacks[2] = null;
        }
    }

    public static int getItemBurnTime(ItemStack p_145952_0_)
    {
        if (p_145952_0_ == null)
        {
            return 0;
        }
        else
        {
            Item var1 = p_145952_0_.getItem();

            if (var1 instanceof ItemBlock && Block.getBlockFromItem(var1) != Blocks.air)
            {
                Block var2 = Block.getBlockFromItem(var1);

                if (var2 == Blocks.wooden_slab)
                {
                    return 150;
                }

                if (var2.getMaterial() == Material.wood)
                {
                    return 300;
                }
            }
            
            if(var1 == Items.tallow)
            {
            	return 800;
            }

            return var1 instanceof ItemTool && ((ItemTool)var1).getToolMaterialName().equals("WOOD") ? 200 : (var1 instanceof ItemSword && ((ItemSword)var1).func_150932_j().equals("WOOD") ? 200 : (var1 instanceof ItemHoe ? 200 : (var1 == Items.stick ? 100 : (var1 == Items.coal ? 1600 : (var1 == Items.lava_bucket ? 20000 : (var1 == Item.getItemFromBlock(Blocks.sapling) ? 100 : (var1 == Items.blaze_rod ? 2400 : 0)))))));
        }
    }

    public static boolean isItemFuel(ItemStack p_145954_0_)
    {
        return getItemBurnTime(p_145954_0_) > 0;
    }
    
    public void updateOnSleep()
    {
    	for(int i = 0; i < 64; i ++)
    	{
    		this.smeltItem();
    	}
    }

    /**
     * Do not make give this method the name canInteractWith because it clashes with Container
     */
    public boolean isUseableByPlayer(EntityPlayer p_70300_1_)
    {
        return this.worldObj.getTileEntity(this.coordX, this.coordY, this.coordZ) != this ? false : p_70300_1_.getDistanceSq((double)this.coordX + 0.5D, (double)this.coordY + 0.5D, (double)this.coordZ + 0.5D) <= 64.0D;
    }

    public void openInventory() {}

    public void closeInventory() {}

    /**
     * Returns true if automation is allowed to insert the given stack (ignoring stack size) into the given slot.
     */
    public boolean isItemValidForSlot(int p_94041_1_, ItemStack p_94041_2_)
    {
        return p_94041_1_ == 2 ? false : (p_94041_1_ == 1 ? isItemFuel(p_94041_2_) : true);
    }

    /**
     * Returns an array containing the indices of the slots that can be accessed by automation on the given side of this
     * block.
     */
    public int[] getAccessibleSlotsFromSide(int p_94128_1_)
    {
        return p_94128_1_ == 0 ? SLOTS_BOTTOM : (p_94128_1_ == 1 ? SLOTS_TOP : SLOTS_SIDES);
    }

    /**
     * Returns true if automation can insert the given item in the given slot from the given side. Args: Slot, item,
     * side
     */
    public boolean canInsertItem(int p_102007_1_, ItemStack p_102007_2_, int p_102007_3_)
    {
        return this.isItemValidForSlot(p_102007_1_, p_102007_2_);
    }

    /**
     * Returns true if automation can extract the given item in the given slot from the given side. Args: Slot, item,
     * side
     */
    public boolean canExtractItem(int p_102008_1_, ItemStack p_102008_2_, int p_102008_3_)
    {
        return p_102008_3_ != 0 || p_102008_1_ != 1 || p_102008_2_.getItem() == Items.bucket;
    }
}
