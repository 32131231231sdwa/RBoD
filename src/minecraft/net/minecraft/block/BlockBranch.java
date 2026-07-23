package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBranch extends Block {

	protected BlockBranch(Material p_i45394_1_) {
		super(p_i45394_1_);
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
    
    public int getRenderType()
    {
    	return 46;
    }
    
    public boolean canBlockStay(World world, int x, int y, int z)
    {
        return world.getBlock(x-1, y, z) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 1 ||
        		world.getBlock(x+1, y, z) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 2 ||
        		world.getBlock(x, y, z-1) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 3 ||
        		world.getBlock(x-1, y, z+1) instanceof BlockLog && world.getBlockMetadata(x, y, z) == 4 ||
        				world.getBlock(x-1, y, z) instanceof BlockBranch && world.getBlockMetadata(x, y, z) == 1 ||
                		world.getBlock(x+1, y, z) instanceof BlockBranch && world.getBlockMetadata(x, y, z) == 2 ||
                		world.getBlock(x, y, z-1) instanceof BlockBranch && world.getBlockMetadata(x, y, z) == 3 ||
                		world.getBlock(x-1, y, z+1) instanceof BlockBranch && world.getBlockMetadata(x, y, z) == 4;
    }

    public void onBlockAdded(World world, int x, int y, int z)
    {
    	if(world.getBlock(x-1, y, z) instanceof BlockBranch) world.setBlockMetadataWithNotify(x, y, z, 1, 2);
    	if(world.getBlock(x+1, y, z) instanceof BlockBranch) world.setBlockMetadataWithNotify(x, y, z, 2, 2);
    	if(world.getBlock(x, y, z-1) instanceof BlockBranch) world.setBlockMetadataWithNotify(x, y, z, 3, 2);
    	if(world.getBlock(x, y, z+1) instanceof BlockBranch) world.setBlockMetadataWithNotify(x, y, z, 4, 2);
    	
    	if(world.getBlock(x-1, y, z) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 1, 2);
    	if(world.getBlock(x+1, y, z) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 2, 2);
    	if(world.getBlock(x, y, z-1) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 3, 2);
    	if(world.getBlock(x, y, z+1) instanceof BlockLog) world.setBlockMetadataWithNotify(x, y, z, 4, 2);
    }
    
    public void updateTick(World world, int x, int y, int z, Random rand) 
    {
    	if (!canBlockStay(world, x, y, z))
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

    
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        this.setBlockBoundsBasedOnState(p_149668_1_, p_149668_2_, p_149668_3_, p_149668_4_);
        return super.getCollisionBoundingBoxFromPool(p_149668_1_, p_149668_2_, p_149668_3_, p_149668_4_);
    }
    
    public void setBlockBoundsBasedOnState(IBlockAccess p_149719_1_, int x, int y, int z) 
    {
    	int meta = p_149719_1_.getBlockMetadata(x, y, z);
    	
    	float p = 0.0625F;
    	switch (meta) {
    	case 1 :
    		this.setBlockBounds(0, 6*p, 6*p, 10*p, 1, 10*p);
    		break;
    	case 2 :
    		this.setBlockBounds(6*p, 6*p, 6*p, 1, 1, 10*p);
    		break;
    	case 3 :
    		this.setBlockBounds(6*p, 6*p, 0, 10*p, 1, 10*p);
    		break;
    	case 4 :
    		this.setBlockBounds(6*p, 6*p, 6*p, 10*p, 1, 1);
    		break;
    	default :
    		this.setBlockBounds(6*p, 6*p, 6*p, 10*p, 10*p, 10*p);
    	}
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Items.stick;
    }

}
