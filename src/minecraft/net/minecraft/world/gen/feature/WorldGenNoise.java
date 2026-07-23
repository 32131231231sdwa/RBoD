package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenNoise extends WorldGenerator {
    private Block field_150517_a;
    private static final String __OBFID = "CL_00000431";

    public WorldGenNoise(Block p_i45462_1_)
    {
        this.field_150517_a = p_i45462_1_;
    }
    
    public boolean generate(World p_76484_1_, Random p_76484_2_, int p_76484_3_, int p_76484_4_, int p_76484_5_)
    {
    	boolean flag=false;
        for (int l = 0; l < 512; ++l)
        {
            int i1 = p_76484_3_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);
            int j1 = p_76484_4_ + p_76484_2_.nextInt(4) - p_76484_2_.nextInt(4);
            int k1 = p_76484_5_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);

            if (p_76484_1_.getBlock(i1, j1 - 1, k1) == Blocks.grass
            		|| p_76484_1_.getBlock(i1, j1 - 1, k1) == Blocks.limegrass)
            {
            	
            	
            	for(int i2=-1; i2<=1; i2++){
            	for(int k2=-1; k2<=1; k2++){
            		if(p_76484_1_.getBlock(i1 + i2, j1-1, k1+k2) == this.field_150517_a)
            		{
            			flag=true;
            		}
            	}
            	}
                if(flag && j1<65)p_76484_1_.setBlock(i1, j1-1, k1, this.field_150517_a, 0, 2);
            }
        }

        return true;
    }

}
