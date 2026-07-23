package net.minecraft.block;

import java.util.Random;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPopping;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockPopping extends BlockContainer
{
	private Block blocktype;
	
	public BlockPopping(Block block)
	{
		super(block.getMaterial());
		this.blocktype = block;
        float var1 = 0.2F;
        this.setHardness(block.getBlockHardness());
        this.setBlockTextureName(block.getTextureName());
        this.setBlockName("popping_" + block.getUnlocalizedName());
        this.setCreativeTab((CreativeTabs)null);
        this.setStepSound(block.stepSound);
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var1 * 2.0F, 0.5F + var1);
	}
	
	public Block getBlockType()
	{
		return this.blocktype;
	}
	
    public int getRenderBlockPass()
    {
        return this.blocktype.getRenderBlockPass();
    }
	
    public int getRenderType()
    {
        return -1;
    }
    
    public boolean canBlockStay(World p_149718_1_, int p_149718_2_, int p_149718_3_, int p_149718_4_)
    {
        return this.blocktype.canBlockStay(p_149718_1_, p_149718_2_, p_149718_3_, p_149718_4_);
    }
    
    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
    	return true;    
    }
    
    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
    }
	
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return this.blocktype.getCollisionBoundingBoxFromPool(p_149668_1_, p_149668_2_, p_149668_3_, p_149668_4_);
    }
    
    public boolean isOpaqueCube()
    {
        return false;
    }
    
    public Item getItemDropped(int i, Random rand, int j)
    {
    	return this.blocktype.getItemDropped(i, rand, j);
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }
    
	public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) 
	{
		return new TileEntityPopping();
	}
}
