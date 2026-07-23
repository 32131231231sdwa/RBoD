package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockRays extends Block {

	public BlockRays() {
		super(Material.vine);
		this.setTickRandomly(true);
	}
	
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }
    
    public int getRenderBlockPass()
    {
        return 1;
    }
    
    public int tickRate(World world)
    {
    	return 2;
    }
    
    public void updateTick(World world, int x, int y, int z, Random rand)
    {
    	if((world.getBlock(x, y, z-1).isOpaqueCube() && world.getBlock(x, y, z+1).isOpaqueCube()) || (world.getBlock(x+1, y, z).isOpaqueCube() && world.getBlock(x-1, y, z).isOpaqueCube()))
    	{
    		if(world.canBlockSeeTheSky(x, y, z) && world.isDaytime())
    		{
    			int i = 0;
    			while(world.isAirBlock(x, y-i, z))
    			{
    				world.setBlock(x, y-i, z, this);
    				i++;
    			}
    		}
    	}
    	if(world.getBlock(x, y+1, z) != this && !world.canBlockSeeTheSky(x, y+1, z))
    	{
			int i = 0;
			while(world.isAirBlock(x, y-i, z) || world.getBlock(x, y-i, z) == this)
			{
				world.setBlockToAir(x, y-i, z);
				i++;
			}
    	}
    }
    
    public boolean canBlockStay(World world, int x, int y, int z)
    {
        return ((world.getBlock(x, y, z-1).isOpaqueCube() && world.getBlock(x, y, z+1).isOpaqueCube()) || (world.getBlock(x+1, y, z).isOpaqueCube() && world.getBlock(x-1, y, z).isOpaqueCube())) && world.canBlockSeeTheSky(x, y, z) || world.getBlock(x, y+1, z) == this;
    }
    
    public boolean canPlaceBlockAt(World world, int x, int y, int z)
    {
    	return this.canBlockStay(world, x, y, z);
    }
    
    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        this.func_150170_e(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_);
    }

    protected final boolean func_150170_e(World p_150170_1_, int p_150170_2_, int p_150170_3_, int p_150170_4_)
    {
        if (!this.canBlockStay(p_150170_1_, p_150170_2_, p_150170_3_, p_150170_4_))
        {
            p_150170_1_.setBlockToAir(p_150170_2_, p_150170_3_, p_150170_4_);
            return false;
        }
        else
        {
            return true;
        }
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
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
    
    public int getRenderType()
    {
        return 1;
    }

}
