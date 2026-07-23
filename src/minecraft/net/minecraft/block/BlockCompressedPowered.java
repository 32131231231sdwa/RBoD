package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.MapColor;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCompressedPowered extends BlockCompressed
{
    private static final String __OBFID = "CL_00000287";

    public BlockCompressedPowered(MapColor p_i45416_1_)
    {
        super(p_i45416_1_);
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    /**
     * Can this block provide power. Only wire currently seems to have this change based on its state.
     */
    public boolean canProvidePower()
    {
        return true;
    }

    public int isProvidingWeakPower(IBlockAccess p_149709_1_, int p_149709_2_, int p_149709_3_, int p_149709_4_, int p_149709_5_)
    {
        return 15;
    }
    
    public void onBlockDestroyedByPlayer(World world, int x, int y, int z, int p_149664_5_) 
    {
    	destroyBlock(world,x,y,z);
    }
    
    public void destroyBlock(World world, int x, int y, int z)
    {
    	Random rand = new Random();
    	for(int i = 0; i< 5 + rand.nextInt(7); i ++){
	        double var6 = (double)((float)x + rand.nextFloat());
	        double var8 = (double)y + rand.nextFloat();
	        double var10 = (double)((float)z + rand.nextFloat());
	    	if (world.getBlockMetadata(x, y, z) == 0) world.spawnParticle("reddust", var6, var8, var10, 0.0D, 0.1D, 0.0D);
    	}
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Items.redstone;
    }
    
    public int quantityDropped(Random p_149745_1_)
    {
        return 9;
    }
}
