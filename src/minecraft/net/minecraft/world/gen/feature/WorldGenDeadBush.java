package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenDeadBush extends WorldGenerator
{
    private Block block;
    private static final String __OBFID = "CL_00000406";

    public WorldGenDeadBush(Block p_i45451_1_)
    {
        this.block = p_i45451_1_;
    }

    public boolean generate(World world, Random rand, int x, int y, int z)
    {
        Block var6;

        
        while (((var6 = world.getBlock(x, y, z)).getMaterial() == Material.air || var6.getMaterial() == Material.leaves) && y > 0)
        {
            --y;
        }

        if(block== Blocks.sponge)
        	
            for (int l = 0; l < 3; ++l)
            {
                int i1 = x + rand.nextInt(8) - rand.nextInt(8);
                int j1 = y + rand.nextInt(4) - rand.nextInt(4);
                int k1 = z + rand.nextInt(8) - rand.nextInt(8);

                if (world.isAirBlock(i1, j1, k1)
                		&& j1 < 65
                		&& world.getBlock(i1, j1 - 1, k1) == Blocks.sand && Blocks.sponge.canPlaceBlockAt(world, i1, j1, k1))
                {
                    world.setBlock(i1, j1 - rand.nextInt(2) - 2, k1, Blocks.sponge, rand.nextInt(4), 2);
                }
            }
        
        else if (block == Blocks.diamond_ore)
        {
            for (int l = 0; l < 16; ++l)
            {
                int i1 = x + rand.nextInt(8) - rand.nextInt(8);
                int j1 = y + rand.nextInt(4) - rand.nextInt(4);
                int k1 = z + rand.nextInt(8) - rand.nextInt(8);

                if (world.isAirBlock(i1, j1, k1) && j1<=16)
                {
                	if(world.getBlock(i1, j1-1, k1)== Blocks.stone)
                		 world.setBlock(i1, j1-1, k1, Blocks.diamond_ore, rand.nextInt(4), 2);
                	
                	if(world.getBlock(i1, j1, k1-1)== Blocks.stone)
               		 world.setBlock(i1, j1, k1-1, Blocks.diamond_ore, rand.nextInt(4), 2);
                	
                	if(world.getBlock(i1-1, j1, k1)== Blocks.stone)
                  		world.setBlock(i1-1, j1, k1, Blocks.diamond_ore, rand.nextInt(4), 2);
                	
                	if(world.getBlock(i1, j1, k1+1)== Blocks.stone)
                  		 world.setBlock(i1, j1, k1+1, Blocks.diamond_ore, rand.nextInt(4), 2);
                	
                	if(world.getBlock(i1+1, j1, k1)== Blocks.stone)
                  		 world.setBlock(i1+1, j1, k1, Blocks.diamond_ore, rand.nextInt(4), 2);
                }
            }
        }
        
        else if(block == Blocks.grass)
        {
        	if(y == 62)
        	for (int var7 = 0; var7 < 64; ++var7){
                int var8 = x + rand.nextInt(8) - rand.nextInt(8);
                int var9 = y;
                int var10 = z + rand.nextInt(8) - rand.nextInt(8);
                
                if (world.getBlock(var8, var9, var10).getMaterial() == Material.water
                		&& world.getBlock(var8, var9-1, var10).getMaterial() != Material.water)
                {
                    world.setBlock(var8, var9, var10, this.block, 0, 2);
                    for(int i = 1; i < 10; i++)
                    	if(world.getBlock(var8, var9-i, var10).getMaterial() == Material.water)
                    		world.setBlock(var8, var9-i, var10, Blocks.dirt, 0, 2);
                }
        	}
        }
        
        else if (block == Blocks.flowing_water_classic)
        {
        	genCaveWater(world, rand, x, y, z);
        }
        
        else if (block == Blocks.glowing_mushroom)
        {
        //	genGlowingMushroom(world, rand, x, y, z);
            for (int l = 0; l < 16; ++l)
            {
                int i1 = x + rand.nextInt(8) - rand.nextInt(8);
                int j1 = y + rand.nextInt(4) - rand.nextInt(4);
                int k1 = z + rand.nextInt(8) - rand.nextInt(8);

    	            if (world.isAirBlock(i1, j1, k1) && j1<=62 && world.getBlock(i1, j1-1, k1) == Blocks.stone)
    	            {
    	                world.setBlock(i1, j1, k1, this.block, 0, 2);
    	            }
            }
        }
        	
        else for (int var7 = 0; var7 < 4; ++var7)
        {
            int var8 = x + rand.nextInt(8) - rand.nextInt(8);
            int var9 = y + rand.nextInt(4) - rand.nextInt(4);
            int var10 = z + rand.nextInt(8) - rand.nextInt(8);

            if (world.isAirBlock(var8, var9, var10) && this.block.canBlockStay(world, var8, var9, var10))
            {
                world.setBlock(var8, var9, var10, this.block, 0, 2);
            }
        }

        return true;
    }
    
    public void genGlowingMushroom(World world, Random rand, int x, int y, int z)
    {

    }
    
    public void genCaveWater(World world, Random rand, int x, int y, int z)
    {
        int l = 4;
        int b0 = 2;
        if(rand.nextInt(2) == 0){
	        for (int i1 = x - l; i1 <= x + l; ++i1)
	        {
	            for (int j1 = z - l; j1 <= z + l; ++j1)
	            {
	                int k1 = i1 - x;
	                int l1 = j1 - z;
	
	                if (k1 * k1 + l1 * l1 <= 62)
	                {
	                    for (int i2 = y - b0; i2 <= y + b0; ++i2)
	                    {
	                    	if(i2 <=30 && i2 >=15){
	                        Block block = world.getBlock(i1, i2, j1);
	                        if(world.getBlock(i1, i2+1, j1).getMaterial() == Material.plants)
	                        {
	                        	world.setBlock(i1, i2+1, j1, Blocks.air);
	                        }
	
	                        if (block == Blocks.air || block == Blocks.water)
	                        {
	                        	if( world.getBlock(i1, i2-1, j1).getMaterial().isSolid()){
	                            	world.setBlock(i1, i2, j1, this.block, 0, 2);
	                        	}
	                        }
	                    	}
	                    }
	                }
	            }
	        }
        }
        
        /*
        for (int i1 = x - l; i1 <= x + l; ++i1)
        {
            for (int j1 = z - l; j1 <= z + l; ++j1)
            {
                int k1 = i1 - x;
                int l1 = j1 - z;

                if (k1 * k1 + l1 * l1 <= 62)
                {
                    for (int i2 = y - b0; i2 <= y + b0; ++i2)
                    {
                    	if(i2 <=45){
                        Block block = world.getBlock(i1, i2, j1);
                        if(world.getBlock(i1, i2+1, j1).getMaterial() == Material.plants)
                        {
                        	world.setBlock(i1, i2+1, j1, Blocks.air);
                        }

                        if (block == Blocks.air || block == Blocks.water)
                        {
                        	if( world.canBlockSeeTheSky(i1, i2, j1)){
                            	world.setBlock(i1, i2, j1, this.block, 0, 2);
                        	}
                        }
                    	}
                    }
                }
            }
        }*/
        
        if(rand.nextInt(2) == 0)
        for (int i1 = x - l; i1 <= x + l; ++i1)
        {
            for (int j1 = z - l; j1 <= z + l; ++j1)
            {
                int k1 = i1 - x;
                int l1 = j1 - z;

                if (k1 * k1 + l1 * l1 <= 62)
                {
                    for (int i2 = y - b0; i2 <= y + b0; ++i2)
                    {
                    	if(i2 <=42){
                        Block block = world.getBlock(i1, i2, j1);
                        if(world.getBlock(i1, i2+1, j1).getMaterial() == Material.plants)
                        {
                        	world.setBlock(i1, i2+1, j1, Blocks.air);
                        }

                        if (block == Blocks.air || block == Blocks.water)
                        {
                        	boolean flag = true;
                        	for(int i = 0; i < 20; i ++)
                        	{
                        		if(world.getBlock(i1, i2+i, j1)!=Blocks.air)
                        		{
                        			flag = false;
                        			break;
                        		}
                        	}
                        	
                        	for(int i = 3; i < 6; i++)
                        	{
                        		if(world.getBlock(i1, i2-i, j1).getMaterial() != Material.rock)
                        		{
                        			flag = false;
                        			break;
                        		}
                        	}
                        	
                        	if(flag)
                        	{
                            	world.setBlock(i1, i2, j1, this.block, 0, 2);
                        	}
                        }
                    	}
                    }
                }
            }
        }
    }
}
