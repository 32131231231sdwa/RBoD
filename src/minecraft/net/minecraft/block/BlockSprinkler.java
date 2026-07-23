package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySprinkler;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockSprinkler extends BlockContainer {

	public BlockSprinkler(Material p_i45386_1_) 
	{
		super(p_i45386_1_);
        float var1 = 0.375F;
        float var2 = var1 / 2.0F;
        this.setBlockBounds(0.5F - var2, 0.0F, 0.5F - var2, 0.5F + var2, var1, 0.5F + var2);
	}
	
    public void onNeighborBlockChange(World currentworld, int x, int y, int z, Block block) 
    {
    	this.onBlockAdded(currentworld, x, y, z);
    }
    
    public void onBlockAdded(World currentworld, int x, int y, int z) 
    {
    	if (currentworld.getBlock(x, y-1, z) == Blocks.gearbox)
    	{
    		if((currentworld.getBlockMetadata(x, y-1, z)&1) != 0)
    		{
    			currentworld.setBlockMetadataWithNotify(x, y, z, 1, 2);
    		}
    		else
    		{
    			currentworld.setBlockMetadataWithNotify(x, y, z, 0, 2);
    		}
    	}
    }
    
    public void onBlockPlacedBy(World currentworld, int x, int y, int z, EntityLivingBase p_149689_5_, ItemStack p_149689_6_) 
    {
    	super.onBlockPlacedBy(currentworld, x, y, z, p_149689_5_, p_149689_6_);
    	this.onBlockAdded(currentworld, x, y, z);
    }
	
    public int getRenderType()
    {
        return 22;
    }
    
    public boolean isOpaqueCube()
    {
    	return false;
    }
    
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }
    
    public boolean renderAsNormalBlock()
    {
    	return false;
    }

	public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) 
	{
		return new TileEntitySprinkler();
	}

}
