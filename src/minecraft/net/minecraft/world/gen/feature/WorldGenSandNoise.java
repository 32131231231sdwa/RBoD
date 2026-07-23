package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenSandNoise {
	
    public boolean generate(World world, Random rand, int x, int y, int z)
    {
    	if(world.getBlock(x, y, z) == Blocks.sand && world.isAirBlock(x, y, z))
    	{
    		for(int i = 0; i < 2; i ++)
    			for(int j = 0; j < 2; j ++){
    				
    				if(world.getBlock(x+i, y, z+j) == Blocks.grass)
    				{
    					noiseGen(world, rand, x, y, z, Blocks.grass);
    				}
    				else if(world.getBlock(x+i, y, z+j) == Blocks.limegrass)
    				{
    					noiseGen(world, rand, x, y, z, Blocks.limegrass);
    				}	
    			}
		        return true;
		        
	    }
    	
    	return false;
    }

	public void noiseGen(World world, Random rand, int x, int y, int z, Block block)
	{
        for (int var6 = 0; var6 < 128; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);

            if (world.getBlock(var7, var8, var9) == Blocks.sand && 
            	world.getBlock(var7, var8+1, var9) == Blocks.air)
            {
                world.setBlock(var7, var8, var9, block, rand.nextInt(4), 2);
            }
        }
	}
    
}

