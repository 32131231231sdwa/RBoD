package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.world.World;

public class BlockBranchExtension extends BlockBranch {

	protected BlockBranchExtension(Material p_i45394_1_) {
		super(p_i45394_1_);
	}
	
    public int getRenderType()
    {
    	return 47;
    }
    
    public boolean canBlockStay(World world, int x, int y, int z)
    {
        return world.getBlock(x-1, y, z) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 1 ||
        		world.getBlock(x+1, y, z) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 2 ||
        		world.getBlock(x, y, z-1) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 3 ||
        		world.getBlock(x-1, y, z+1) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 4;
    }

    public void onBlockAdded(World world, int x, int y, int z)
    {
    	if(world.getBlock(x-1, y, z) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 1, 2);
    	if(world.getBlock(x+1, y, z) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 2, 2);
    	if(world.getBlock(x, y, z-1) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 3, 2);
    	if(world.getBlock(x, y, z+1) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 4, 2);
    }
    
    public void updateTick(World world, int x, int y, int z, Random rand) 
    {
    	if ((!(world.getBlock(x-1, y, z) instanceof BlockLog) && world.getBlockMetadata(x, y, z) == 1) ||
    	(!(world.getBlock(x+1, y, z) instanceof BlockLog) && world.getBlockMetadata(x, y, z) == 2) || 
    	(!(world.getBlock(x, y, z-1) instanceof BlockLog) && world.getBlockMetadata(x, y, z) == 3) ||
    	(!(world.getBlock(x, y, z+1) instanceof BlockLog) && world.getBlockMetadata(x, y, z) == 4))
    	{
    		this.dropBlockAsItem(world, x, y, z, world.getBlockMetadata(x, y, z), 0);
    		world.setBlockToAir(x, y, z);
    	}
    }
    
    public void onNeighborBlockChange(World world, int x, int y, int z, Block p_149695_5_) 
    {
    	Random rand = new Random();
    	this.updateTick(world, x, y, z, rand);
    }

}
