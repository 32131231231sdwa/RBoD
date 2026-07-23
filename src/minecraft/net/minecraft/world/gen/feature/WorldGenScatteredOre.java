package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenScatteredOre extends WorldGenerator {
	
	private int density = 4;
	private int radius = 16;
	private int height = 64;
	private Block ore;
	
	public WorldGenScatteredOre(Block block, int radius, int density, int maxHeight)
	{
		this.radius = radius;
		this.density = density;
		this.height = maxHeight;
		this.ore = block;
	}

	public boolean generate(World world, Random rand, int x, int y, int z) 
	{
		int l = this.density;
		int r = this.radius;
		int h = this.height;
		for(int i = 0; i < l; i ++)
		{
			int x1 = x + rand.nextInt(r) - rand.nextInt(r);
			int y1 = y + rand.nextInt(h) - rand.nextInt(h);
			int z1 = z + rand.nextInt(r) - rand.nextInt(r);
			
			if(world.getBlock(x1, y1, z1) == Blocks.stone)
			{
				if(y1 < h && y1 > 0)
				{
					world.setBlock(x1, y1, z1, this.ore);
				}
			}
			
			x1 = x + rand.nextInt(r/2) - rand.nextInt(r/2);
			y1 = y + rand.nextInt(h/2) - rand.nextInt(h/2);
			z1 = z + rand.nextInt(r/2) - rand.nextInt(r/2);
			
			if(world.getBlock(x1, y1, z1) == Blocks.stone)
			{
				if(y1 < h && y1 > 0)
				{
					world.setBlock(x1, y1, z1, this.ore);
				}
			}
		}
		return true;
	}

}
