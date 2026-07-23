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
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.AxisAlignedBB;

public class TileEntityFurnace extends TileEntity implements ISidedInventory
{
    private static final int[] SLOTS_TOP = new int[] {0};
    private static final int[] SLOTS_BOTTOM = new int[] {2, 1};
    private static final int[] SLOTS_SIDES = new int[] {1};
    public ItemStack[] furnaceItemStacks = new ItemStack[32];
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
        return this.furnaceItemStacks.length;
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
        return this.furnaceItemStacks[p_70301_1_];
    }

    /**
     * Removes from an inventory slot (first arg) up to a specified number (second arg) of items and returns them in a
     * new stack.
     */
    public ItemStack decrStackSize(int p_70298_1_, int p_70298_2_)
    {
        if (this.furnaceItemStacks[p_70298_1_] != null)
        {
            ItemStack var3;

            if (this.furnaceItemStacks[p_70298_1_].stackSize <= p_70298_2_)
            {
                var3 = this.furnaceItemStacks[p_70298_1_];
                this.furnaceItemStacks[p_70298_1_] = null;
                return var3;
            }
            else
            {
                var3 = this.furnaceItemStacks[p_70298_1_].splitStack(p_70298_2_);

                if (this.furnaceItemStacks[p_70298_1_].stackSize == 0)
                {
                    this.furnaceItemStacks[p_70298_1_] = null;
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
        if (this.furnaceItemStacks[p_70304_1_] != null)
        {
            ItemStack var2 = this.furnaceItemStacks[p_70304_1_];
            this.furnaceItemStacks[p_70304_1_] = null;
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
        this.furnaceItemStacks[p_70299_1_] = p_70299_2_;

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
        this.furnaceItemStacks = new ItemStack[this.getSizeInventory()];

        for (int var3 = 0; var3 < var2.tagCount(); ++var3)
        {
            NBTTagCompound var4 = var2.getCompoundTagAt(var3);
            byte var5 = var4.getByte("Slot");

            if (var5 >= 0 && var5 < this.furnaceItemStacks.length)
            {
                this.furnaceItemStacks[var5] = ItemStack.loadItemStackFromNBT(var4);
            }
        }

        this.burnTime = p_145839_1_.getShort("BurnTime");
        this.cookTime = p_145839_1_.getShort("CookTime");
        this.speedMultiplier = p_145839_1_.getInteger("SpeedMultiplier");
        this.currentItemBurnTime = getItemBurnTime(this.furnaceItemStacks[1]);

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
        p_145841_1_.setInteger("SpeedMultiplier", (int)this.speedMultiplier);
        NBTTagList var2 = new NBTTagList();

        for (int var3 = 0; var3 < this.furnaceItemStacks.length; ++var3)
        {
            if (this.furnaceItemStacks[var3] != null)
            {
                NBTTagCompound var4 = new NBTTagCompound();
                var4.setByte("Slot", (byte)var3);
                this.furnaceItemStacks[var3].writeToNBT(var4);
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

    public int func_145955_e(int p_145955_1_)
    {
        if (this.currentItemBurnTime == 0)
        {
            this.currentItemBurnTime = 200;
        }

        return this.burnTime * p_145955_1_ / this.currentItemBurnTime;
    }

    public boolean func_145950_i()
    {
        return this.burnTime > 0;
    }
    
    public boolean isMS()
    {
        return this.burnTime > 90000;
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
        
        if(this.customName == null && this.getFurnaceType() == 1)
        {
        	customName = "Brick Oven";
        }
            
        if(this.customName == null && this.getFurnaceType() == 2)
        {
        	customName = "Milling Stone";
        }
        
        if(this.getFurnaceType() == 2 || this.getFurnaceType() == 3)
        { 	
    		if(worldObj.getBlock(coordX, coordY-1, coordZ) == Blocks.gearbox && worldObj.getBlockMetadata(coordX, coordY-1, coordZ)%2 == 1
    				|| worldObj.getBlock(coordX + 1, coordY, coordZ) == Blocks.gearbox && worldObj.getBlockMetadata(coordX+1, coordY, coordZ)%2 == 1
    				|| worldObj.getBlock(coordX, coordY, coordZ + 1) == Blocks.gearbox && worldObj.getBlockMetadata(coordX, coordY, coordZ+1)%2 == 1
    				|| worldObj.getBlock(coordX - 1, coordY, coordZ) == Blocks.gearbox && worldObj.getBlockMetadata(coordX-1, coordY, coordZ)%2 == 1
    				|| worldObj.getBlock(coordX, coordY, coordZ - 1) == Blocks.gearbox && worldObj.getBlockMetadata(coordX, coordY, coordZ-1)%2 == 1)
    		{
    			worldObj.setBlockMetadataWithNotify(coordX, coordY, coordZ, 1, 2);
    		}
    		else
    		{
    			worldObj.setBlockMetadataWithNotify(coordX, coordY, coordZ, 0, 2);
    		}
    		
        	if(this.getBlockMetadata() == 1)
        	{
	        	this.burnTime = 10;
	        	this.angle ++;
	        	if(angle >= 360)
	        	{
	        		this.angle = 0;
	        	}
        	}
        }
        
        if(this.furnaceItemStacks[1]!=null)
        {
	        if(this.furnaceItemStacks[1].getItem() == Items.tallow)
	        {
	        	speed = 10;
	        }
	        else speed = 1;
        }
        
        if(speedUpProcess())
        {
        	speed = 30;
        }
        
        if (this.burnTime > 0)
        {
            this.burnTime-=speed;
        }

        if (!this.worldObj.isClient)
        {
            if (this.burnTime != 0 || this.furnaceItemStacks[1] != null && this.furnaceItemStacks[0] != null)
            {
                if (this.burnTime <= 0 && this.canSmelt())
                {
                    this.currentItemBurnTime = this.burnTime = getItemBurnTime(this.furnaceItemStacks[1]);
                    
                    if (this.burnTime > 0)
                    {
                        var2 = true;

                        if (this.furnaceItemStacks[1] != null)
                        {
                            --this.furnaceItemStacks[1].stackSize;

                            if (this.furnaceItemStacks[1].stackSize == 0)
                            {
                                Item var3 = this.furnaceItemStacks[1].getItem().getContainerItem();
                                this.furnaceItemStacks[1] = var3 != null ? new ItemStack(var3) : null;
                            }
                        }
                    }
                }

                if (this.func_145950_i() && this.canSmelt())
                {
                    this.cookTime+=speed;

                    if (this.cookTime >= 200)
                    {
                        this.cookTime = 0;
                        this.smeltItem();
                        var2 = true;
                    }
                }
                else
                {
                    this.cookTime = 0;
                }
            }

            if (var1 != this.burnTime > 0)
            {
                var2 = true;
                if(this.getFurnaceType() == 0)
                	BlockFurnace.func_149931_a(this.burnTime > 0, this.worldObj, this.coordX, this.coordY, this.coordZ);
                else if(this.getFurnaceType() == 1)
                {
                	BlockOven.func_149931_a(this.burnTime > 0, this.worldObj, this.coordX, this.coordY, this.coordZ);
                }
            }
        }

        if (var2)
        {
            this.onInventoryChanged();
        }
    }
    
    public int getFurnaceType()
    {
    	if(this.worldObj.getBlock(coordX, coordY, coordZ) instanceof BlockOven)
    	{
    		return FurnaceType.OVEN;
    	}
    	else if(this.worldObj.getBlock(coordX, coordY, coordZ) instanceof BlockMillingStone)
    	{
    		return FurnaceType.MILL;
    	}
    	else if(this.worldObj.getBlock(coordX, coordY, coordZ) instanceof BlockSawmill)
    	{
    		return 3;
    	}
    	else return FurnaceType.FURNACE;
    }
    
    
    class FurnaceType
    {
    	static final int MILL = 2;
    	static final int OVEN = 1;
    	static final int FURNACE = 0;
    }

    private boolean canSmelt()
    {
        if (this.furnaceItemStacks[0] == null)
        {
            return false;
        }
        else
        {
        	int type = this.getFurnaceType();
            ItemStack var1;
            switch (type)
            {
	            case 1 :
	            	var1 = FurnaceRecipes.smelting().getCookingResult(this.furnaceItemStacks[0]);
	            	break;
	            case 2 :
	            	var1 = FurnaceRecipes.smelting().getMillingResult(this.furnaceItemStacks[0]);
	            	break;
	            case 3 :
	            	var1 = FurnaceRecipes.smelting().getCuttingResult(this.furnaceItemStacks[0]);
	            	break;
	            default :
	            	var1 = FurnaceRecipes.smelting().getSmeltingResult(this.furnaceItemStacks[0]);
	            	break;
            }
            return var1 == null ? false : (this.furnaceItemStacks[2] == null ? true : (!this.furnaceItemStacks[2].isItemEqual(var1) ? false : (this.furnaceItemStacks[2].stackSize < this.getInventoryStackLimit() && this.furnaceItemStacks[2].stackSize < this.furnaceItemStacks[2].getMaxStackSize() ? true : this.furnaceItemStacks[2].stackSize < var1.getMaxStackSize())));
        }
    }

    public void smeltItem()
    {
        if (this.canSmelt())
        {        	
        	int type = this.getFurnaceType();
            ItemStack var1;
            
            if(type == 4)
        	this.worldObj.playSoundEffect(coordX, coordY, coordZ, "random.sawmill", 0.8F, 1.2F);

            
            switch (type)
            {
	            case 1 :
	            	var1 = FurnaceRecipes.smelting().getCookingResult(this.furnaceItemStacks[0]);
	            	break;
	            case 2 :
	            	var1 = FurnaceRecipes.smelting().getMillingResult(this.furnaceItemStacks[0]);
	            	break;
	            case 3 :
	            	var1 = FurnaceRecipes.smelting().getCuttingResult(this.furnaceItemStacks[0]);
	            	break;
	            default :
	            	var1 = FurnaceRecipes.smelting().getSmeltingResult(this.furnaceItemStacks[0]);
	            	break;
            }
            if (this.furnaceItemStacks[2] == null)
            {
                this.furnaceItemStacks[2] = var1.copy();
            }
            else if (this.furnaceItemStacks[2].getItem() == var1.getItem())
            {
                ++this.furnaceItemStacks[2].stackSize;
            }
            
            if(var1 != null)
            {
	            if(var1.getItem() == Items.cooked_beef || var1.getItem() == Items.cooked_porkchop || var1.getItem() == Items.cooked_chicken)
	            {
	            	for(int i = 9; i < 16; i ++)
	            	{
	            		if(this.furnaceItemStacks[i] == null)
	            		{
	                        this.furnaceItemStacks[i] = new ItemStack(Items.tallow);
	                        this.furnaceItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4);
	                        break;
	            		}
	                    else if (this.furnaceItemStacks[i].getItem() == Items.tallow && this.furnaceItemStacks[i].stackSize < 64)
	                    {
	                        this.furnaceItemStacks[i].stackSize+=this.worldObj.rand.nextInt(5);
	                        break;
	                    }
	                    else continue;
	            	}
	            }
	            else if(var1.getItem() == Item.getItemFromBlock(Blocks.planks))
	            {
	            	for(int i = 9; i < 16; i ++)
	            	{
	            		if(this.furnaceItemStacks[i] == null)
	            		{
	                        this.furnaceItemStacks[i] = new ItemStack(Blocks.planks);
	                        this.furnaceItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4) + 4;
	                        break;
	            		}
	                    else if (this.furnaceItemStacks[i].getItem() == Item.getItemFromBlock(Blocks.planks) && this.furnaceItemStacks[i].stackSize < 64)
	                    {
	                        this.furnaceItemStacks[i].stackSize+=this.worldObj.rand.nextInt(4) + 4;
	                        break;
	                    }
	                    else continue;
	            	}
	            }
            }

            --this.furnaceItemStacks[0].stackSize;

            if (this.furnaceItemStacks[0].stackSize <= 0)
            {
                this.furnaceItemStacks[0] = null;
            }
            
            if(this.furnaceItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.planks))
            {
            	this.furnaceItemStacks[2] = null;
            }
                
            else if(this.furnaceItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.tnt))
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
            	
            	this.furnaceItemStacks[2] = null;
            }

            else this.getBonusItems();
        }
    }
    
    public void getBonusItems()
    {
        if(this.furnaceItemStacks[2].getItem() == Item.getItemFromBlock(Blocks.double_plant))
        {
        	for(int i = 9; i < 16; i ++)
        	{
        		if(this.furnaceItemStacks[i] != null)
        		{
        			if(this.furnaceItemStacks[i].getItem() == Items.bucket)
        			{
        				this.furnaceItemStacks[i] = new ItemStack(Items.sunflower_oil);
        				break;
        			}
        		}
        	}
        	this.furnaceItemStacks[2] = null;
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

