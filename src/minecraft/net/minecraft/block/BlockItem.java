package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockItem extends Block {

	public BlockItem(int itemToDropIn) 
	{
		super(Material.cloth);
		this.dropAsBlock = false;
		this.itemToDrop = itemToDropIn;
        float var1 = 0.5F;
        float var2 = 0.015625F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var2, 0.5F + var1);
	}
	
	public BlockItem() 
	{
		this(0);
		this.dropAsBlock = true;
	}
		
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
    	return null;
    }
	
	public boolean renderAsNormalBlock()
	{
		return false;
	}
	
    public boolean isOpaqueCube()
    {
        return false;
    }
    
    public boolean canReplace(World p_149705_1_, int p_149705_2_, int p_149705_3_, int p_149705_4_, int p_149705_5_, ItemStack p_149705_6_)
    {
    	return true;    
    }
    
    public int getRenderBlockPass()
    {
        return 1;
    }

    public int getRenderType()
    {
    	return 23;
    }
    
    public boolean canPlaceBlockAt(World world, int x, int y, int z)
    {
    	Block blockBelow = world.getBlock(x, y-1, z);
    	if(blockBelow.isBlockNormalCube())
    	{
    		return true;
    	}
    	else return false;
    }
    
    public boolean canBlockStay(World world, int x, int y, int z)
    {
    	return canPlaceBlockAt(world, x ,y, z);
    }
    
    public void onNeighborBlockChange(World world, int x, int y, int z, Block block) 
    {
    	if(!canBlockStay(world, x, y, z))
    	{
    		this.breakBlock(world, x, y, z, block, world.getBlockMetadata(x, y, z));
    		if(this.isInWater(world, x, y, z, 15))
    		{
    			world.setBlock(x, y, z, Blocks.water);
    		}
    		else
    			world.setBlockToAir(x, y ,z);
    		this.dropBlockAsItem(world, x, y, z, world.getBlockMetadata(x, y, z), 0);
    	}
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
    	if(dropAsBlock)	return Item.getItemFromBlock(this);
    	else if(itemToDrop != 0)
    		{
    			return Item.getItemById(itemToDrop);
    		}
    	else return null;
    }
    
    private boolean dropAsBlock;
    private int itemToDrop;
    
    public class TileEntityItemBlock extends TileEntity{}
}
