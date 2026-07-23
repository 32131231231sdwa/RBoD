package net.minecraft.block;

import java.util.List;
import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Direction;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCocoa extends BlockDirectional implements IGrowable
{
    private IIcon[] field_149989_a;
    private static final String[] subitems = new String[] {"0", "1", "2", "3", "4", "5", "6", "7"};

    private IIcon[] field_150158_M;
    private IIcon[] field_150159_N;
    private IIcon field_150160_O;
    
    private static final String __OBFID = "CL_00000216";

    public BlockCocoa()
    {
        super(Material.plants);
        this.setTickRandomly(true);
    }
    
    public int tickRate()
    {
        return 4000;
    }
    
    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
    	if(this != Blocks.cocoa)
        return p_149742_1_.getBlock(p_149742_2_, p_149742_3_-1, p_149742_4_) instanceof BlockFarmland ? true : false;
    	else
    		return super.canPlaceBlockAt(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_);
    }

    /**
     * Gets the block's texture. Args: side, meta
     */
    public IIcon getIcon(int side, int meta)
    {
    	if(this == Blocks.cocoa)
    	{
        return this.field_149989_a[2];
    	}
    	else {
            if (side != 1 && (side != 0 || meta != 1 && meta != 2))
            {
                if (side == 0)
                {
                    return this.field_150160_O;
                }
                else
                {
                    if (meta < 0 || meta >= this.field_150158_M.length)
                    {
                        meta = 0;
                    }

                    return this.field_150158_M[meta];
                }
            }
            else
            {
                return this.field_150159_N[meta];
            }
    	}
    }

    public IIcon func_149988_b(int p_149988_1_)
    {
        if (p_149988_1_ < 0 || p_149988_1_ >= this.field_149989_a.length)
        {
            p_149988_1_ = this.field_149989_a.length - 1;
        }

        return this.field_149989_a[p_149988_1_];
    }

    /**
     * Ticks the block if it's been scheduled
     */
    public void updateTick(World world, int x, int y, int z, Random rand)
    {
    	if(this == Blocks.cocoa){
	        if (!this.canBlockStay(world, x, y, z))
	        {
	            this.dropBlockAsItem(world, x, y, z, world.getBlockMetadata(x, y, z), 0);
	            world.setBlock(x, y, z, getBlockById(0), 0, 2);
	        }
	        else if (world.rand.nextInt(5) == 0)
	        {
	            int var6 = world.getBlockMetadata(x, y, z);
	            int var7 = func_149987_c(var6);
	
	            if (var7 < 2)
	            {
	                ++var7;
	                world.setBlockMetadataWithNotify(x, y, z, var7 << 2 | func_149895_l(var6), 2);
	            }
	        }
    	}
    	else
    	{
        	world.scheduleBlockUpdate(x, y, z, this, tickRate() +rand.nextInt(4000));
        	super.updateTick(world, x, y, z, rand);
        	this.func_149863_m(world, x, y, z);
    	}
    }
    
    public void func_149863_m(World world, int x, int y, int z)
    {
    	Random rand = new Random();
        if (world.getBlockLightValue(x, y + 1, z) >= 8)
        {
            int l = world.getBlockMetadata(x, y, z);

            if (l < 7)
            {

             ++l;
             world.setBlockMetadataWithNotify(x, y, z, l, 2);
            }
            if (l >= 7){
            	if(this == Blocks.pumpkin_new)
            		world.setBlock(x,y,z, Blocks.pumpkin, rand.nextInt(4), 2);
            	else if(this == Blocks.melon_new)
            		world.setBlock(x,y,z, Blocks.melon_block, rand.nextInt(4), 2);
            	if(world.getBlock(x, y-1, z) instanceof BlockFarmland)
            		world.setBlock(x,y-1,z, Blocks.dirt, 0, 2);
            }
        }
    }

    /**
     * Can this block stay at this position.  Similar to canPlaceBlockAt except gets checked often with plants.
     */
    public boolean canBlockStay(World p_149718_1_, int p_149718_2_, int p_149718_3_, int p_149718_4_)
    {
    	if(this == Blocks.cocoa){
        int var5 = func_149895_l(p_149718_1_.getBlockMetadata(p_149718_2_, p_149718_3_, p_149718_4_));
        p_149718_2_ += Direction.offsetX[var5];
        p_149718_4_ += Direction.offsetZ[var5];
        Block var6 = p_149718_1_.getBlock(p_149718_2_, p_149718_3_, p_149718_4_);
        return var6 == Blocks.log && BlockLog.func_150165_c(p_149718_1_.getBlockMetadata(p_149718_2_, p_149718_3_, p_149718_4_)) == 3;
    	}
    	else
            return  p_149718_1_.getBlock(p_149718_2_, p_149718_3_ - 1, p_149718_4_) == Blocks.farmland ? true : false;
    	}

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
    	if(this == Blocks.cocoa)
    	{
    		return 28;
    	}
    	else
    	{
    		return super.getRenderType();
    	}
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    public boolean isOpaqueCube()
    {
        return false;
    }
    
    public int damageDropped(int p_149692_1_)
    {
        return p_149692_1_;
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
    	if(this != Blocks.cocoa)
    		return p_149650_1_ == 7 ? Item.getItemFromBlock(Blocks.pumpkin) : null;
        else
        	return super.getItemDropped(p_149650_1_, p_149650_2_, p_149650_3_);
    }
    
    public void breakBlock(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_)
    {
        super.breakBlock(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_);
    }
    
    public void getSubBlocks(Item p_149666_1_, CreativeTabs p_149666_2_, List p_149666_3_)
    {
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 0));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 1));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 2));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 3));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 4));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 5));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 6));
        p_149666_3_.add(new ItemStack(p_149666_1_, 1, 7));
    }

    /**
     * Returns a bounding box from the pool of bounding boxes (this means this box can change after the pool has been
     * cleared to be reused)
     */
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        this.setBlockBoundsBasedOnState(p_149668_1_, p_149668_2_, p_149668_3_, p_149668_4_);
        return super.getCollisionBoundingBoxFromPool(p_149668_1_, p_149668_2_, p_149668_3_, p_149668_4_);
    }

    /**
     * Returns the bounding box of the wired rectangular prism to render.
     */
    public AxisAlignedBB getSelectedBoundingBoxFromPool(World p_149633_1_, int p_149633_2_, int p_149633_3_, int p_149633_4_)
    {
        this.setBlockBoundsBasedOnState(p_149633_1_, p_149633_2_, p_149633_3_, p_149633_4_);
        return super.getSelectedBoundingBoxFromPool(p_149633_1_, p_149633_2_, p_149633_3_, p_149633_4_);
    }

    public void setBlockBoundsBasedOnState(IBlockAccess p_149719_1_, int p_149719_2_, int p_149719_3_, int p_149719_4_)
    {
    	if(this==Blocks.cocoa){
	        int var5 = p_149719_1_.getBlockMetadata(p_149719_2_, p_149719_3_, p_149719_4_);
	        int var6 = func_149895_l(var5);
	        int var7 = func_149987_c(var5);
	        int var8 = 4 + var7 * 2;
	        int var9 = 5 + var7 * 2;
	        float var10 = (float)var8 / 2.0F;
	
	        switch (var6)
	        {
	            case 0:
	                this.setBlockBounds((8.0F - var10) / 16.0F, (12.0F - (float)var9) / 16.0F, (15.0F - (float)var8) / 16.0F, (8.0F + var10) / 16.0F, 0.75F, 0.9375F);
	                break;
	
	            case 1:
	                this.setBlockBounds(0.0625F, (12.0F - (float)var9) / 16.0F, (8.0F - var10) / 16.0F, (1.0F + (float)var8) / 16.0F, 0.75F, (8.0F + var10) / 16.0F);
	                break;
	
	            case 2:
	                this.setBlockBounds((8.0F - var10) / 16.0F, (12.0F - (float)var9) / 16.0F, 0.0625F, (8.0F + var10) / 16.0F, 0.75F, (1.0F + (float)var8) / 16.0F);
	                break;
	
	            case 3:
	                this.setBlockBounds((15.0F - (float)var8) / 16.0F, (12.0F - (float)var9) / 16.0F, (8.0F - var10) / 16.0F, 0.9375F, 0.75F, (8.0F + var10) / 16.0F);
	        }
    	}
    	else this.func_149797_b(p_149719_1_.getBlockMetadata(p_149719_2_, p_149719_3_, p_149719_4_));
    }
    
    
    
    public void func_149797_b(int metadata)
    {
    	int l = metadata;
        switch (l)
        {
    	case 0 : this.setBlockBounds(0.4375F, 0F, 0.4375F, 0.5625F, 0.125F, 0.5625F); break;
    	case 1 : this.setBlockBounds(0.375F, 0F, 0.375F, 0.625F, 0.25F, 0.625F); break;
    	case 2 : this.setBlockBounds(0.3125F, 0F, 0.3125F, 0.6875F, 0.375F, 0.6875F); break;
    	case 3 : this.setBlockBounds(0.25F, 0F, 0.25F, 0.75F, 0.5F, 0.75F); break;
    	case 4 : this.setBlockBounds(0.1875F, 0F, 0.1875F, 0.8125F, 0.625F, 0.8125F); break;
    	case 5 : this.setBlockBounds(0.125F, 0F, 0.125F, 0.875F, 0.75F, 0.875F); break;
    	case 6 : this.setBlockBounds(0.0625F, 0F, 0.0625F, 0.9375F, 0.875F, 0.9375F); break;
    	case 7 : this.setBlockBounds(0.0F, 0F, 0.0F, 1F, 1F, 1F); break;
        }
    }

    /**
     * Called when the block is placed in the world.
     */
    public void onBlockPlacedBy(World p_149689_1_, int p_149689_2_, int p_149689_3_, int p_149689_4_, EntityLivingBase p_149689_5_, ItemStack p_149689_6_)
    {
    	if(this == Blocks.cocoa){
        int var7 = ((MathHelper.floor_double((double)(p_149689_5_.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3) + 0) % 4;
        p_149689_1_.setBlockMetadataWithNotify(p_149689_2_, p_149689_3_, p_149689_4_, var7, 2);
    	}
    }

    public int onBlockPlaced(World p_149660_1_, int p_149660_2_, int p_149660_3_, int p_149660_4_, int p_149660_5_, float p_149660_6_, float p_149660_7_, float p_149660_8_, int p_149660_9_)
    {
    	if(this == Blocks.cocoa){
        if (p_149660_5_ == 1 || p_149660_5_ == 0)
        {
            p_149660_5_ = 2;
        }

        return Direction.rotateOpposite[Direction.facingToDirection[p_149660_5_]];
    	}
    	else return super.onBlockPlaced(p_149660_1_, p_149660_2_, p_149660_3_, p_149660_4_, p_149660_5_, p_149660_6_, p_149660_7_, p_149660_8_, p_149660_9_);
    }

    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        if (!this.canBlockStay(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_))
        {
            this.dropBlockAsItem(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_, p_149695_1_.getBlockMetadata(p_149695_2_, p_149695_3_, p_149695_4_), 0);
            p_149695_1_.setBlock(p_149695_2_, p_149695_3_, p_149695_4_, getBlockById(0), 0, 2);
        }
    }

    public static int func_149987_c(int p_149987_0_)
    {
        return (p_149987_0_ & 12) >> 2;
    }

    /**
     * Drops the block items with a specified chance of dropping the specified items
     */
    public void dropBlockAsItemWithChance(World p_149690_1_, int p_149690_2_, int p_149690_3_, int p_149690_4_, int p_149690_5_, float p_149690_6_, int p_149690_7_)
    {
        int var8 = func_149987_c(p_149690_5_);
        byte var9 = 1;

        if (var8 >= 2)
        {
            var9 = 3;
        }

        for (int var10 = 0; var10 < var9; ++var10)
        {
        	if(this == Blocks.cocoa)
            this.dropBlockAsItem_do(p_149690_1_, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.dye, 1, 3));
        }
    }

    /**
     * Gets an item for the block being called on. Args: world, x, y, z
     */
    public Item getItem(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_)
    {
        return Items.dye;
    }

    /**
     * Get the block's damage value (for use with pick block).
     */
    public int getDamageValue(World p_149643_1_, int p_149643_2_, int p_149643_3_, int p_149643_4_)
    {
        return 3;
    }

    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
    	if(this == Blocks.cocoa){
	        this.field_149989_a = new IIcon[3];
	
	        for (int var2 = 0; var2 < this.field_149989_a.length; ++var2)
	        {
	            this.field_149989_a[var2] = p_149651_1_.registerIcon(this.getTextureName() + "_stage_" + var2);
	        }
    	}
    	else{
            this.field_150158_M = new IIcon[subitems.length];
            this.field_150159_N = new IIcon[subitems.length];
            
            for (int i = 0; i < this.field_150158_M.length; ++i)
            {
                this.field_150158_M[i] = p_149651_1_.registerIcon(this.getTextureName() + "_" + subitems[i]);
                this.field_150159_N[i] = p_149651_1_.registerIcon(this.getTextureName() + "_" + subitems[i]+ "_top");
                this.field_150160_O = p_149651_1_.registerIcon(this.getTextureName() + "_top");
            }
    	}
    }

    public boolean func_149851_a(World p_149851_1_, int p_149851_2_, int p_149851_3_, int p_149851_4_, boolean p_149851_5_)
    {
    	if(this == Blocks.cocoa){
	        int var6 = p_149851_1_.getBlockMetadata(p_149851_2_, p_149851_3_, p_149851_4_);
	        int var7 = func_149987_c(var6);
	        return var7 < 2;
    	}
    	else
            return p_149851_1_.getBlockMetadata(p_149851_2_, p_149851_3_, p_149851_4_) != 7;
    }

    public boolean func_149852_a(World p_149852_1_, Random p_149852_2_, int p_149852_3_, int p_149852_4_, int p_149852_5_)
    {
        return true;
    }

    public void func_149853_b(World p_149853_1_, Random p_149853_2_, int p_149853_3_, int p_149853_4_, int p_149853_5_)
    {
    	if(this == Blocks.cocoa){
        int var6 = p_149853_1_.getBlockMetadata(p_149853_3_, p_149853_4_, p_149853_5_);
        int var7 = BlockDirectional.func_149895_l(var6);
        int var8 = func_149987_c(var6);
        ++var8;
        p_149853_1_.setBlockMetadataWithNotify(p_149853_3_, p_149853_4_, p_149853_5_, var8 << 2 | var7, 2);
    	}
    	else this.func_149863_m(p_149853_1_, p_149853_3_, p_149853_4_, p_149853_5_);
    }
}
