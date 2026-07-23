package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenFlowers extends WorldGenerator
{
    private Block field_150552_a;
    private int field_150551_b;
    private static final String __OBFID = "CL_00000410";

    public WorldGenFlowers(Block p_i45452_1_)
    {
        this.field_150552_a = p_i45452_1_;
    }

    public void func_150550_a(Block p_150550_1_, int p_150550_2_)
    {
        this.field_150552_a = p_150550_1_;
        this.field_150551_b = p_150550_2_;
    }

    public boolean generate(World p_76484_1_, Random rand, int p_76484_3_, int p_76484_4_, int p_76484_5_)
    {
    	if(this.field_150552_a != Blocks.apple_red){
        for (int var6 = 0; var6 < 64; ++var6)
        {
            int var7 = p_76484_3_ + rand.nextInt(8) - rand.nextInt(8);
            int var8 = p_76484_4_ + rand.nextInt(4) - rand.nextInt(4);
            int var9 = p_76484_5_ + rand.nextInt(8) - rand.nextInt(8);

            if (p_76484_1_.isAirBlock(var7, var8, var9) && (!p_76484_1_.provider.hasNoSky || var8 < 255) && this.field_150552_a.canBlockStay(p_76484_1_, var7, var8, var9))
            {
            	if(rand.nextInt(1028) == 0)
                    p_76484_1_.setBlock(var7, var8, var9, Blocks.cyan_flower, this.field_150551_b, 2);

            	else p_76484_1_.setBlock(var7, var8, var9, this.field_150552_a, this.field_150551_b, 2);
            }
        }
    	}
    	else
            for (int l = 0; l < 128; ++l)
            {
                int i1 = p_76484_3_ + rand.nextInt(8) - rand.nextInt(8);
                int j1 = p_76484_4_ + rand.nextInt(4) - rand.nextInt(4);
                int k1 = p_76484_5_ + rand.nextInt(8) - rand.nextInt(8);

                if (p_76484_1_.isAirBlock(i1, j1, k1) )
                {
                	if (p_76484_1_.getBlock(i1, j1 + 1, k1) == Blocks.leaves && p_76484_1_.getBlockMetadata(i1, j1 + 1, k1) == 0
                			&& rand.nextInt(3) == 0){
                		
                		if(rand.nextInt(6) == 0){
                		 p_76484_1_.setBlock(i1, j1, k1, Blocks.apple_red, 0, 2);
                		}
                		else if (rand.nextInt(600) == 0) p_76484_1_.setBlock(i1, j1, k1, Blocks.apple_gold, 0, 2);
                	}
                	
                	if (p_76484_1_.getBlock(i1, j1 + 1, k1) == Blocks.leaves && p_76484_1_.getBlockMetadata(i1, j1 + 1, k1) == 1)
                        p_76484_1_.setBlock(i1, j1, k1, Blocks.sprucecone, 0, 2);
                	if (p_76484_1_.getBlock(i1, j1 + 1, k1) == Blocks.leaves2 && p_76484_1_.getBlockMetadata(i1, j1 + 1, k1) == 1)
                        p_76484_1_.setBlock(i1, j1, k1, Blocks.acorn, 0, 2);
                }
            }

        return true;
    }
}
