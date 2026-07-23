package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockGlowstone extends Block
{
    private static final String __OBFID = "CL_00000250";

    public BlockGlowstone(Material p_i45409_1_)
    {
        super(p_i45409_1_);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    /**
     * Returns the usual quantity dropped by the block plus a bonus of 1 to 'i' (inclusive).
     */
    public int quantityDroppedWithBonus(int p_149679_1_, Random p_149679_2_)
    {
        return MathHelper.clamp_int(this.quantityDropped(p_149679_2_) + p_149679_2_.nextInt(p_149679_1_ + 1), 1, 4);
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
	    	if (world.getBlockMetadata(x, y, z) == 0) world.spawnParticle("glowdust", var6, var8, var10, 0.0D, 0.1D, 0.0D);
    	}
    }

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random p_149745_1_)
    {
        return 2 + p_149745_1_.nextInt(3);
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Items.glowstone_dust;
    }

    public MapColor getMapColor(int p_149728_1_)
    {
        return MapColor.field_151658_d;
    }
}
