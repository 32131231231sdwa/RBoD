package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenFallenTree extends WorldGenerator {

	public boolean generate(World world, Random rand, int x, int y, int z) 
	{
		if(world.getBlock(x, y, z) == Blocks.air && world.getBlock(x, y-1, z).getMaterial() == Material.grass && rand.nextInt(16) == 0)
		{
			
			int dir = rand.nextInt(4);
			switch (dir)
			{
			case 0:
				
				world.setBlock(x, y, z, Blocks.log);
				for(int i1 = 3; i1 < 7; i1++){
					int i = y+5;
					if(world.getBlock(x-i1, i, z) == Blocks.air)
					{
						do
						{
							i--;
						}while(world.getBlock(x-i1, i-1, z) == Blocks.air || world.getBlock(x-i1, i-1, z) == Blocks.log);
						if(world.isAirBlock(x-i1, i, z))
						{
							world.setBlock(x-i1, i, z, Blocks.log, 4, 2);
							if(i1 == 3)
							{
								world.setBlock(x-i1+1, i, z, Blocks.log, 4, 2);
							}
						}
						if(i1 < 5)
						{
							for(int j1 = z - 2; j1 < z + 3; j1++)
							{
								for(int j2 = i; j2 <= i + 1; j2 ++)
								{
									if(world.getBlock(x-i1, j2, j1).getMaterial() != Material.wood && world.isAirBlock(x-i1, j2, j1))
									{
										world.setBlock(x-i1, j2, j1, Blocks.leaves);
									}
								}
							}
							for(int j1 = z - 1; j1 < z + 2; j1 ++)
							{
								int j2 = i+2;
								if(world.getBlock(x-i1, j2, j1).getMaterial() != Material.wood && world.isAirBlock(x-i1, j2, j1))
								{
									world.setBlock(x-i1, j2, j1, Blocks.leaves);
								}
							}
						}
					}
					i = y + 5;
					do
					{
						i--;
					}while(world.getBlock(x-i1, i-1, z) == Blocks.air || world.getBlock(x-i1, i-1, z) == Blocks.log);
					if(i1 == 5)
					{
						for(int j1 = z -1; j1 <= z + 1; j1 ++)
						{
							for(int j2 = i-1; j2 <= i + 1; j2 ++)
							{
								if(world.getBlock(x-i1, j2, j1).getMaterial() != Material.wood && world.isAirBlock(x-i1, j2, j1))
								{
									world.setBlock(x-i1, j2, j1, Blocks.leaves);
								}
							}
						}
					}
					if(i1 == 6)
					{
						if(world.isAirBlock(x-i1, i+1, z))
						{
							world.setBlock(x-i1, i+1, z, Blocks.leaves);	
						}
						if(world.isAirBlock(x-i1, i-1, z))
						{
							world.setBlock(x-i1, i-1, z, Blocks.leaves);	
						}
						if(world.isAirBlock(x-i1, i, z+1))
						{
							world.setBlock(x-i1, i, z+1, Blocks.leaves);	
						}
						if(world.isAirBlock(x-i1, i, z-1))
						{
							world.setBlock(x-i1, i, z-1, Blocks.leaves);	
						}
						if(world.isAirBlock(x-i1-1, i, z))
						{
							world.setBlock(x-i1-1, i, z, Blocks.leaves);	
						}
					}
				}
				break;
			case 1:
			case 2:
			case 3:
			default:
				break;
			}
		}
			return false;
	}

}
