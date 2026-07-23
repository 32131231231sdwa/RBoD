package net.minecraft.world.biome;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenMelon;

public class BiomeGenOcean extends BiomeGenBase
{
    private static final String __OBFID = "CL_00000179";

    public BiomeGenOcean(int p_i1985_1_)
    {
        super(p_i1985_1_);
        this.theBiomeDecorator.treesPerChunk = 3;
        if(this.biomeID == 24)
        {
            this.theBiomeDecorator.sandPerChunk = 0;
            this.theBiomeDecorator.grassPerChunk = 0;
        	this.theBiomeDecorator.sandPerChunk2 = 0;
        }
        else
        	this.theBiomeDecorator.sandPerChunk2 = 0;
    }

    public BiomeGenBase.TempCategory getTempCategory()
    {
        return BiomeGenBase.TempCategory.OCEAN;
    }

    
    public int getBiomeGrassColor(int p_150558_1_, int p_150558_2_, int p_150558_3_)
    {
        return 0xABFF67;
    }
    
    public int getBiomeFoliageColor(int p_150558_1_, int p_150558_2_, int p_150558_3_)
    {
        return 0x4FFF2B;
    } 
    
    public void decorate(World world, Random p_76728_2_, int p_76728_3_, int p_76728_4_)
    {
        super.decorate(world, p_76728_2_, p_76728_3_, p_76728_4_);
        int k = p_76728_3_ + p_76728_2_.nextInt(16) + 8;
        int l = p_76728_4_ + p_76728_2_.nextInt(16) + 8;
        int height = world.getHeightValue(k, l) * 2; //This was the original input for the nextInt below.  But it could == 0, which crashes nextInt
        if (height < 1) height = 1;
        int i1 = p_76728_2_.nextInt(height);
        (new WorldGenMelon()).generate(world, p_76728_2_, k, i1, l);
    }

    public void genTerrainBlocks(World p_150573_1_, Random p_150573_2_, Block[] p_150573_3_, byte[] p_150573_4_, int p_150573_5_, int p_150573_6_, double p_150573_7_)
    {
        super.genTerrainBlocks(p_150573_1_, p_150573_2_, p_150573_3_, p_150573_4_, p_150573_5_, p_150573_6_, p_150573_7_);
    }
}
