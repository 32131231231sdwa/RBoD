package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockApple extends BlockWeb {

	
    public BlockApple(Material var1) {
		super(var1);
		// TODO Auto-generated constructor stub
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }
    
    public boolean isOpaqueCube()
    {
    	return false;
    }
    
    public boolean renderAsNormalBlock()
    {
    	return false;
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return null;
    }
    
    public int tickRate(World p_149738_1_)
    {
        return 200;
    }
    
    public int getRenderType(){
    	return 2;
    }
    
    public void updateTick(World p_149957_1_, int p_149957_2_, int p_149957_3_, int p_149957_4_, Random p_149674_5_)
    {
    	this.checkAndChangeBlock(p_149957_1_, p_149957_2_, p_149957_3_, p_149957_4_);
        super.updateTick(p_149957_1_, p_149957_2_, p_149957_3_, p_149957_4_, p_149674_5_);
    }

    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
        return super.canPlaceBlockAt(p_149742_1_, p_149742_2_, p_149742_3_, p_149742_4_) && World.doesBlockHaveSolidTopSurface(p_149742_1_, p_149742_2_, p_149742_3_ -1, p_149742_4_);
    }
    
    public void onEntityCollidedWithBlock(World p_149670_1_, int p_149670_2_, int p_149670_3_, int p_149670_4_, Entity p_149670_5_)
    {
    }
    
    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        if (!World.doesBlockHaveSolidTopSurface(p_149695_1_, p_149695_2_, p_149695_3_ - 1, p_149695_4_))
        {
            p_149695_1_.setBlockToAir(p_149695_2_, p_149695_3_, p_149695_4_);
        }
    }
    
    public void randomDisplayTick(World world, int x, int y, int z, Random rand)
    {
    	double d0= (rand.nextInt(2) == 0) ? (0.5 + rand.nextDouble()*0.1) : (0.5 - rand.nextDouble()*0.1);
    	float f1 = rand.nextInt(10)*0.1F;
    	float f2 = rand.nextInt(10)*0.1F;
        world.spawnParticle("smoke", x+f1, y, z+f2, 0.0D, 0.01D, 0.0D);
        world.spawnParticle("smoke", x+f1, y, z+f2, 0.0D, 0.01D, 0.0D);
    }
    

    protected void checkAndChangeBlock(World currentworld, int x, int y, int z)
    {
    	currentworld.setBlock(x, y, z, Blocks.air, currentworld.getBlockMetadata(x, y, z), 2);
    }
    
    public Item getItem(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_)
    {
        return null;
    }
}
