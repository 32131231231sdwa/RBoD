package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockCoral extends Block {
	
	private IIcon[] blockIcon;

	public BlockCoral(Material p_i45394_1_) 
	{
		super(p_i45394_1_);
		this.setLightOpacity(1);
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
    	return 1;
    }
    
    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.blockIcon = new IIcon[3];

        for (int i = 0; i < this.blockIcon.length; ++i)
        {
            this.blockIcon[i] = p_149651_1_.registerIcon(this.getTextureName() + "_" + (i+1));
        }
    }
    
    public boolean canBlockStay(World world, int x, int y, int z)
    {
    	Block blockBelow = world.getBlock(x, y-1, z);
    	if(blockBelow == Blocks.dirt || blockBelow == this)
    	{
    		return true;
    	}
    	else return false;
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
    	}
    }
    
    public IIcon getIcon(int p_149691_1_, int p_149691_2_)
    {
    	if(p_149691_2_ < 3)
    	{
            return this.blockIcon[p_149691_2_];
    	}
        return this.blockIcon[1];
    }
	
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return null;
    }
}
