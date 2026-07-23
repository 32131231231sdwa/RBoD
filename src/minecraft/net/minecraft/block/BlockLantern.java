package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockLantern extends BlockDirectional {
	
    protected BlockLantern(Material p_i45401_1_) {
		super(p_i45401_1_);
		// TODO Auto-generated constructor stub
	}

	public int getRenderType()
    {
    	return 48;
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
    
    private boolean func_150107_m(World p_150107_1_, int p_150107_2_, int p_150107_3_, int p_150107_4_)
    {
        if (World.doesBlockHaveSolidTopSurface(p_150107_1_, p_150107_2_, p_150107_3_, p_150107_4_))
        {
            return true;
        }
        
        if (p_150107_1_.getBlock(p_150107_2_, p_150107_3_, p_150107_4_).opaque)
        {
            return true;
        }
        
        if(p_150107_1_.getBlock(p_150107_2_, p_150107_3_, p_150107_4_) instanceof BlockSlab) return true;
        else
        {
            Block var5 = p_150107_1_.getBlock(p_150107_2_, p_150107_3_, p_150107_4_);
            return var5 == Blocks.fence || var5 == Blocks.nether_brick_fence || var5 == Blocks.glass || var5 == Blocks.cobblestone_wall;
        }
    }
    
    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
        return p_149742_1_.isBlockNormalCubeDefault(p_149742_2_ - 1, p_149742_3_, p_149742_4_, true) ? true : 
        	(p_149742_1_.isBlockNormalCubeDefault(p_149742_2_ + 1, p_149742_3_, p_149742_4_, true) ? true : 
        		(p_149742_1_.isBlockNormalCubeDefault(p_149742_2_, p_149742_3_, p_149742_4_ - 1, true) ? true : 
        			(p_149742_1_.isBlockNormalCubeDefault(p_149742_2_, p_149742_3_, p_149742_4_ + 1, true) ? true : 
        				(p_149742_1_.isBlockNormalCubeDefault(p_149742_2_, p_149742_3_+1, p_149742_4_, true) ? true : 
        				this.func_150107_m(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_)))));
    }

    public int onBlockPlaced(World world, int p_149660_2_, int p_149660_3_, int p_149660_4_, int p_149660_5_, float p_149660_6_, float p_149660_7_, float p_149660_8_, int p_149660_9_)
    {
        int var10 = p_149660_9_;

        if (p_149660_5_ == 1 && this.func_150107_m(world, p_149660_2_, p_149660_3_ - 1, p_149660_4_))
        {
            var10 = 12;
        }
        
        if (p_149660_5_ == 0 && this.func_150107_m(world, p_149660_2_, p_149660_3_ + 1, p_149660_4_))
        {
            var10 = 13;
        }

        if (p_149660_5_ == 2 && world.isBlockNormalCubeDefault(p_149660_2_, p_149660_3_, p_149660_4_ + 1, true))
        {
            var10 = 8;
        }

        if (p_149660_5_ == 3 && world.isBlockNormalCubeDefault(p_149660_2_, p_149660_3_, p_149660_4_ - 1, true))
        {
            var10 = 10;
        }

        if (p_149660_5_ == 4 && world.isBlockNormalCubeDefault(p_149660_2_ + 1, p_149660_3_, p_149660_4_, true))
        {
            var10 = 11;
        }

        if (p_149660_5_ == 5 && world.isBlockNormalCubeDefault(p_149660_2_ - 1, p_149660_3_, p_149660_4_, true))
        {
            var10 = 9;
        }
        
       // System.out.println("Metadata: " + var10);

        return var10;
    }

    public void setBlockBoundsBasedOnState(IBlockAccess p_149719_1_, int p_149719_2_, int p_149719_3_, int p_149719_4_)
    {
    	if(true){
	        int var5 = p_149719_1_.getBlockMetadata(p_149719_2_, p_149719_3_, p_149719_4_);
	        int var6 = func_149895_l(var5);
	        int var7 = func_149987_c(var5);
	        int var8 = 4 + var7 * 2;
	        int var9 = 5 + var7 * 2;
	        float var10 = (float)var8 / 2.0F;
	
	        if(var5 == 12)
	        {
                this.setBlockBounds(0.25F, 0F, 0.25F, 0.75F, 0.5F, 0.75F);
	        	return;
	        }
	        
	        if(var5 == 13)
	        {
                this.setBlockBounds(0.25F, 0.5F, 0.25F, 0.75F, 1.0F, 0.75F);
	        	return;
	        }
	        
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
    }
    
    public static int func_149987_c(int p_149987_0_)
    {
        return (p_149987_0_ & 12) >> 2;
    }
    
}
