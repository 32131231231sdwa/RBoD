package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

public class BlockWeb extends Block
{
    private static final String __OBFID = "CL_00000333";

    public BlockWeb(Material var1)
    {
        super(var1);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    public void onEntityCollidedWithBlock(World p_149670_1_, int p_149670_2_, int p_149670_3_, int p_149670_4_, Entity p_149670_5_)
    {
    	if(this== Blocks.web)
        p_149670_5_.setInWeb();
    }

    public boolean isOpaqueCube()
    {
        return false;
    }
    
    public void onNeighborBlockChange(World world, int x, int y, int z, Block p_149695_5_) 
    {
    	if(world.getBlock(x,  y+1, z).getMaterial()!=Material.leaves){
    		this.dropBlockAsItem(world, x, y, z, world.getBlockMetadata(x, y, z), 0);
    		world.setBlockToAir(x,y,z);
    	}
    }


    /**
     * Returns a bounding box from the pool of bounding boxes (this means this box can change after the pool has been
     * cleared to be reused)
     */
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
        return 1;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }
    
    public boolean canPlaceBlockAt(World p_149742_1_, int x, int y, int z)
    {
    	if(this!=Blocks.web)
    		return super.canPlaceBlockAt(p_149742_1_, x, y, z) && p_149742_1_.getBlock(x, y + 1, z).getMaterial() == Material.leaves;
    	else return super.canPlaceBlockAt(p_149742_1_, x, y, z);
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
    	if(this == Blocks.web)
    		return Items.string;
    	else if(this == Blocks.apple_gold) return Items.golden_apple;
    	else if(this == Blocks.apple_red) return Items.apple;
    	else return null;
    }

    protected boolean canSilkHarvest()
    {
    	if(this == Blocks.web)
    		return true;
    	else
    		return false;
    }
}
