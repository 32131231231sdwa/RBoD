package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDoor;
import net.minecraft.tileentity.TileEntityTrapDoor;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTrapDoor extends BlockContainer
{
    private static final String __OBFID = "CL_00000327";

    protected BlockTrapDoor(Material p_i45434_1_)
    {
        super(p_i45434_1_);
        float var2 = 0.5F;
        float var3 = 1.0F;
        this.setBlockBounds(0.5F - var2, 0.0F, 0.5F - var2, 0.5F + var2, var3, 0.5F + var2);
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.setTickRandomly(true);
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    public boolean getBlocksMovement(IBlockAccess p_149655_1_, int p_149655_2_, int p_149655_3_, int p_149655_4_)
    {
        return !func_150118_d(p_149655_1_.getBlockMetadata(p_149655_2_, p_149655_3_, p_149655_4_));
    }

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
        return -1;
    }
    
    public int getRenderBlockPass()
    {
    	return 1;
    }
    
    public void flood(World world, int x, int y, int z)
    {
		Block block1 = world.getBlock(x-1, y, z);
		Block block2 = world.getBlock(x+1, y, z);
		Block block3 = world.getBlock(x, y, z-1);
		Block block4 = world.getBlock(x, y, z+1);
		Block block0 = world.getBlock(x, y-1, z);
		
		Block blockToReplace;
		Block blockToReplaceWith;
		
		int meta = 7;
		int open[] = {4, 5, 6, 7, 11, 12, 13, 14, 15};
		boolean isOpen = false;
		
		for(int i = 0; i < open.length; i ++)
		{
			if(world.getBlockMetadata(x, y, z) == open[i])
			{
				isOpen = true;
				break;
			}
		}
		

			if(block1 == Blocks.air)
			{
				world.setBlock(x-1, y, z, Blocks.flowing_water);
				world.setBlockMetadataWithNotify(x-1, y, z, meta, 2);
			}
			if(block2 == Blocks.air)
			{
				world.setBlock(x+1, y, z, Blocks.flowing_water);
				world.setBlockMetadataWithNotify(x+1, y, z, meta, 2);
			}
			if(block3 == Blocks.air)
			{
				world.setBlock(x, y, z-1, Blocks.flowing_water);
				world.setBlockMetadataWithNotify(x, y, z-1, meta, 2);
			}
			if(block4 == Blocks.air)
			{
				world.setBlock(x, y, z+1, Blocks.flowing_water);
				world.setBlockMetadataWithNotify(x, y, z+1, meta, 2);
			}
			if(isOpen){
				if(block0 == Blocks.air)
				{
					world.setBlock(x, y-1, z, Blocks.flowing_water);
					world.setBlockMetadataWithNotify(x, y-1, z, 0, 2);
				}
			}
			else
			{
				if(block0.getMaterial() == Material.water)
				{
					world.setBlockToAir(x, y-1, z);
				}
			}
    }
    
    public void updateTick(World world, int x, int y, int z, Random p_149674_5_) 
    {
    	if(this.isInWater(world, x, y, z, 15))
    	{
    		this.flood(world, x, y, z);
    	}
    }
    
    public void onBlockAdded(World world, int x, int y, int z) 
    {
    	if(this.isInWater(world, x, y, z, 15))
    	{
    		this.flood(world, x, y, z);
    	}
    }

    /**
     * Returns the bounding box of the wired rectangular prism to render.
     */
    public AxisAlignedBB getSelectedBoundingBoxFromPool(World p_149633_1_, int p_149633_2_, int p_149633_3_, int p_149633_4_)
    {
        this.setBlockBoundsBasedOnState(p_149633_1_, p_149633_2_, p_149633_3_, p_149633_4_);
        return super.getSelectedBoundingBoxFromPool(p_149633_1_, p_149633_2_, p_149633_3_, p_149633_4_);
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

    public void setBlockBoundsBasedOnState(IBlockAccess p_149719_1_, int p_149719_2_, int p_149719_3_, int p_149719_4_)
    {
        this.func_150117_b(p_149719_1_.getBlockMetadata(p_149719_2_, p_149719_3_, p_149719_4_));
    }

    /**
     * Sets the block's bounds for rendering it as an item
     */
    public void setBlockBoundsForItemRender()
    {
        float var1 = 0.1875F;
        this.setBlockBounds(0.0F, 0.5F - var1 / 2.0F, 0.0F, 1.0F, 0.5F + var1 / 2.0F, 1.0F);
    }

    public void func_150117_b(int p_150117_1_)
    {
        float var2 = 0.125F;

        if ((p_150117_1_ & 8) != 0)
        {
            this.setBlockBounds(0.0F, 1.0F - var2, 0.0F, 1.0F, 1.0F, 1.0F);
        }
        else
        {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, var2, 1.0F);
        }

        if (func_150118_d(p_150117_1_))
        {
            if ((p_150117_1_ & 3) == 0)
            {
                this.setBlockBounds(0.0F, 0.0F, 1.0F - var2, 1.0F, 1.0F, 1.0F);
            }

            if ((p_150117_1_ & 3) == 1)
            {
                this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var2);
            }

            if ((p_150117_1_ & 3) == 2)
            {
                this.setBlockBounds(1.0F - var2, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }

            if ((p_150117_1_ & 3) == 3)
            {
                this.setBlockBounds(0.0F, 0.0F, 0.0F, var2, 1.0F, 1.0F);
            }
        }
    }

    /**
     * Called when a player hits the block. Args: world, x, y, z, player
     */
    public void onBlockClicked(World w, int x, int y, int z, EntityPlayer p_149699_5_) 
    {
        if (this.blockMaterial == Material.iron)
        {
            return;
        }
        else
        {
            int var10 = w.getBlockMetadata(x, y, z);
            w.setBlockMetadataWithNotify(x, y, z, var10 ^ 4, 2);
            w.playAuxSFXAtEntity(p_149699_5_, 1003, x, y, z, 0);
            return;
        }
    }

    /**
     * Called upon block activation (right click on the block.)
     */
    public boolean onBlockActivated(World w, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
        if (this.blockMaterial == Material.iron)
        {
            return false;
        }
        else
        {
            int var10 = w.getBlockMetadata(x, y, z);
            w.setBlockMetadataWithNotify(x, y, z, var10 ^ 4, 2);
            w.playAuxSFXAtEntity(p_149727_5_, 1003, x, y, z, 0);
            System.out.println(w.getBlockMetadata(x, y, z));
            
        	if(this.isInWater(w, x, y, z, 15))
        	{
        		this.flood(w, x, y, z);
        	}
        	
            return true;
        }
    }

    public void func_150120_a(World p_150120_1_, int p_150120_2_, int p_150120_3_, int p_150120_4_, boolean p_150120_5_)
    {
        int var6 = p_150120_1_.getBlockMetadata(p_150120_2_, p_150120_3_, p_150120_4_);
        boolean var7 = (var6 & 4) > 0;

        if (var7 != p_150120_5_)
        {
            p_150120_1_.setBlockMetadataWithNotify(p_150120_2_, p_150120_3_, p_150120_4_, var6 ^ 4, 2);
            p_150120_1_.playAuxSFXAtEntity((EntityPlayer)null, 1003, p_150120_2_, p_150120_3_, p_150120_4_, 0);
        }
    }

    public void onNeighborBlockChange(World world, int x, int y, int z, Block p_149695_5_)
    {
        if (!world.isClient)
        {
            int var6 = world.getBlockMetadata(x, y, z);
            int var7 = x;
            int var8 = z;

            if ((var6 & 3) == 0)
            {
                var8 = z + 1;
            }

            if ((var6 & 3) == 1)
            {
                --var8;
            }

            if ((var6 & 3) == 2)
            {
                var7 = x + 1;
            }

            if ((var6 & 3) == 3)
            {
                --var7;
            }

            if (!func_150119_a(world.getBlock(var7, y, var8)))
            {
                world.setBlockToAir(x, y, z);
                this.dropBlockAsItem(world, x, y, z, var6, 0);
            }

            boolean var9 = world.isBlockIndirectlyGettingPowered(x, y, z);

            if (var9 || p_149695_5_.canProvidePower())
            {
                this.func_150120_a(world, x, y, z, var9);
            }
        }
        
    	if(this.isInWater(world, x, y, z, 15))
    	{
    		this.flood(world, x, y, z);
    	}
    }

    public MovingObjectPosition collisionRayTrace(World p_149731_1_, int p_149731_2_, int p_149731_3_, int p_149731_4_, Vec3 p_149731_5_, Vec3 p_149731_6_)
    {
        this.setBlockBoundsBasedOnState(p_149731_1_, p_149731_2_, p_149731_3_, p_149731_4_);
        return super.collisionRayTrace(p_149731_1_, p_149731_2_, p_149731_3_, p_149731_4_, p_149731_5_, p_149731_6_);
    }

    public int onBlockPlaced(World p_149660_1_, int p_149660_2_, int p_149660_3_, int p_149660_4_, int p_149660_5_, float p_149660_6_, float p_149660_7_, float p_149660_8_, int p_149660_9_)
    {
        int var10 = 0;

        if (p_149660_5_ == 2)
        {
            var10 = 0;
        }

        if (p_149660_5_ == 3)
        {
            var10 = 1;
        }

        if (p_149660_5_ == 4)
        {
            var10 = 2;
        }

        if (p_149660_5_ == 5)
        {
            var10 = 3;
        }

        if (p_149660_5_ != 1 && p_149660_5_ != 0 && p_149660_7_ > 0.5F)
        {
            var10 |= 8;
        }

        return var10;
    }

    /**
     * checks to see if you can place this block can be placed on that side of a block: BlockLever overrides
     */
    public boolean canPlaceBlockOnSide(World p_149707_1_, int p_149707_2_, int p_149707_3_, int p_149707_4_, int p_149707_5_)
    {
        if (p_149707_5_ == 0)
        {
            return false;
        }
        else if (p_149707_5_ == 1)
        {
            return false;
        }
        else
        {
            if (p_149707_5_ == 2)
            {
                ++p_149707_4_;
            }

            if (p_149707_5_ == 3)
            {
                --p_149707_4_;
            }

            if (p_149707_5_ == 4)
            {
                ++p_149707_2_;
            }

            if (p_149707_5_ == 5)
            {
                --p_149707_2_;
            }

            return func_150119_a(p_149707_1_.getBlock(p_149707_2_, p_149707_3_, p_149707_4_));
        }
    }

    public static boolean func_150118_d(int p_150118_0_)
    {
        return (p_150118_0_ & 4) != 0;
    }

    private static boolean func_150119_a(Block p_150119_0_)
    {
        return p_150119_0_.blockMaterial.isOpaque() && p_150119_0_.renderAsNormalBlock() || p_150119_0_ == Blocks.glowstone || p_150119_0_ instanceof BlockSlab || p_150119_0_ instanceof BlockStairs;
    }

	public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) {
		TileEntityTrapDoor trapdoor = new TileEntityTrapDoor();
		return trapdoor;
	}
}
