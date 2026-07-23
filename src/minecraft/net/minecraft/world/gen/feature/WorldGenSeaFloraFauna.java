package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenSeaFloraFauna extends WorldGenerator {
	
	private boolean isCoral = false;
	
	public WorldGenSeaFloraFauna(boolean flag)
	{
		isCoral = flag;
	}

	public boolean generate(World world, Random rand, int x, int y, int z) 
	{
		if(y <=62)
		{
			if(isCoral)
			{
				genCorals(world, rand, x, y, z);
			}
			else
			{
				genSeaWeed(world, rand, x, y, z);
			}
		}
		return true;
	}
	
	public void genCorals(World world, Random rand, int x, int y, int z)
	{
        for (int var6 = 0; var6 < 64; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);
            Block blockAbove = world.getBlock(var7, var8 + 1, var9);

	        if (blockCenter.getMaterial() == Material.water)
	        {
	            if(blockBelow == Blocks.dirt && blockAbove != Blocks.air)
	            {
	            	world.setBlock(var7, var8, var9, Block.getBlockById(177), rand.nextInt(3), 2);
	            }
	        }
        }
	}
	
	public void genSeaWeed(World world, Random rand, int x, int y, int z)
	{
    	int metadata = rand.nextInt(2);
    	
        for (int var6 = 0; var6 < 64; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);

            for(int i = 0; i < rand.nextInt(8); i++)
            {
            	blockCenter = world.getBlock(var7, var8+i, var9);
            	Block blockAbove = world.getBlock(var7, var8 + i + 1, var9);
            	
	            if (blockCenter.getMaterial() == Material.water)
	            {
	            	blockBelow = world.getBlock(var7, var8 + i - 1, var9);
	            	if(blockBelow == Blocks.dirt && i == 0)
	            	{
	            		world.setBlock(var7, var8, var9, Block.getBlockById(178), metadata, 2);
	            	}
	            	else if(blockBelow == Block.getBlockById(178) && blockAbove.getMaterial() == Material.water)
	            	{
	            		world.setBlock(var7, var8+i, var9, Block.getBlockById(178), metadata, 2);
	            	}
	            }
            }
        }
	}

}
