package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenSand extends WorldGenerator
{
    private Block field_150517_a;
    /** The maximum radius used when generating a patch of blocks. */
    private int radius;
    private static final String __OBFID = "CL_00000431";

    public WorldGenSand(Block p_i45462_1_, int p_i45462_2_)
    {
        this.field_150517_a = p_i45462_1_;
        this.radius = p_i45462_2_;
    }

    public boolean generate(World p_76484_1_, Random p_76484_2_, int x, int y, int z)
    {

            int l = 7;
            int b0 = 2;

            for (int i1 = x - l; i1 <= x + l; ++i1)
            {
                for (int j1 = z - l; j1 <= z + l; ++j1)
                {
                    int k1 = i1 - x;
                    int l1 = j1 - z;

                    if (k1 * k1 + l1 * l1 <= 64)
                    {
                        for (int i2 = y - b0; i2 <= y + b0; ++i2)
                        {
                        	if(i2 >60 && i2 <=64){
                            Block block = p_76484_1_.getBlock(i1, i2, j1);
                            if(p_76484_1_.getBlock(i1, i2+1, j1).getMaterial() == Material.plants)
                            {
                            	p_76484_1_.setBlock(i1, i2+1, j1, Blocks.air);
                            }

                            if (block == Blocks.sand || block == Blocks.grass || block == Blocks.limegrass)
                            {
                            	int randomint = p_76484_2_.nextInt(3);
                            	
                                	p_76484_1_.setBlock(i1, i2, j1, Blocks.grass, 0, 2);
                                	
                                	p_76484_1_.setBlock(i1, i2-randomint, j1, Blocks.grass, 0, 2);
                                	p_76484_1_.setBlock(i1, i2-randomint-1, j1, Blocks.grass, 0, 2);
                                	p_76484_1_.setBlock(i1, i2-randomint-2, j1, Blocks.grass, 0, 2);
                                	
                                	if(i2 == 64 && field_150517_a == Blocks.gravel)
                                		p_76484_1_.setBlock(i1, i2, j1, Blocks.air);
                            	
                            }
                        	}
                        }
                    }
                }
            }

            return true;
        }
    
}