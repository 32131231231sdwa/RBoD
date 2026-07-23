package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenItems extends WorldGenerator 
{
	private Block blockToGen;
	
	public WorldGenItems(Block blockIn)
	{
		this.blockToGen = blockIn;
	}
	
    public boolean generate(World world, Random rand, int x, int y, int z)
    {
    	if(blockToGen == Blocks.seashell && rand.nextInt(3) == 0)
    	{
    		this.genSeaShells(world, rand, x, y, z);
    	}
    	if (blockToGen == Blocks.block_flint)
    	{
    		this.genFlint(world, rand, x, y, z);
    	}
    	if(blockToGen == Blocks.block_feather && rand.nextInt(5) == 0)
    	{
    		this.genMobDrops(world, rand, x, y, z);
    	}
    	if(blockToGen == Blocks.oak_branch && rand.nextInt(10) == 0)
    	{
    		this.genTreeDrops(world, rand, x, y, z);
    	}
        return true;
    }
    
    public void genTreeDrops(World world, Random rand, int x, int y, int z)
    {
    	int blockIds[] = {240, 241, 246};
    	
        for (int var6 = 0; var6 < 16; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);

            if (blockCenter == Blocks.air && (blockBelow == Blocks.grass))
            {
                world.setBlock(var7, var8, var9, Block.getBlockById(blockIds[rand.nextInt(3)]));
            }
        }
    }
    
    public void genSeaShells(World world, Random rand, int x, int y, int z)
    {
        for (int var6 = 0; var6 < 64; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);

            if ((blockCenter.getMaterial() == Material.water) && (blockBelow == Blocks.sand || blockBelow == Blocks.gravel))
            {
                world.setBlock(var7, var8, var9, Block.getBlockById(234 + rand.nextInt(6)));
            }
        }
    }
    
    public void genFlint(World world, Random rand, int x, int y, int z)
    {
        for (int var6 = 0; var6 < 16; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);

            if ((blockCenter.getMaterial() == Material.water || blockCenter == Blocks.air) && (blockBelow == Blocks.gravel))
            {
                world.setBlock(var7, var8, var9, Block.getBlockById(243));
            }
            else if(blockCenter == Blocks.air && blockBelow == Blocks.grass)
            {
            	if(rand.nextInt(8) == 0)
            	{
                    world.setBlock(var7, var8, var9, Block.getBlockById(243));
            	}
            }
        }
    }
    
    public void genMobDrops(World world, Random rand, int x, int y, int z)
    {
        for (int var6 = 0; var6 < 16; ++var6)
        {
            int var7 = x + rand.nextInt(8) - rand.nextInt(8);
            int var8 = y + rand.nextInt(4) - rand.nextInt(4);
            int var9 = z + rand.nextInt(8) - rand.nextInt(8);
            
            Block blockBelow = world.getBlock(var7, var8 - 1, var9);
            Block blockCenter = world.getBlock(var7, var8, var9);

            if (blockCenter == Blocks.air && (blockBelow == Blocks.grass))
            {
            	int chance = rand.nextInt(8);
            	switch(chance)
            	{
            	case 0 :
            		world.setBlock(var7, var8, var9, Block.getBlockById(244));
            		break;
            	case 1 :
            		world.setBlock(var7, var8, var9, Block.getBlockById(245));
            		break;
            	default:
            		world.setBlock(var7, var8, var9, Block.getBlockById(242));
            		break;
            	}
            }
        }
    }
}
