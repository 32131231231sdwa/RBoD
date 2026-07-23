package net.minecraft.world.gen.feature;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class WorldGenLiquids extends WorldGenerator
{
    private Block field_150521_a;
    private static final String __OBFID = "CL_00000434";

    public WorldGenLiquids(Block p_i45465_1_)
    {
        this.field_150521_a = p_i45465_1_;
    }

    public boolean generate(World world, Random rand, int x, int y, int z)
    {
	        if (world.getBlock(x, y + 1, z) != Blocks.stone)
	        {
	            return false;
	        }
	        else if (world.getBlock(x, y - 1, z) != Blocks.stone)
	        {
	            return false;
	        }
	        else if (world.getBlock(x, y, z).getMaterial() != Material.air && world.getBlock(x, y, z) != Blocks.stone)
	        {
	            return false;
	        }
	        else
	        {
	            int var6 = 0;
	
	            if (world.getBlock(x - 1, y, z) == Blocks.stone)
	            {
	                ++var6;
	            }
	
	            if (world.getBlock(x + 1, y, z) == Blocks.stone)
	            {
	                ++var6;
	            }
	
	            if (world.getBlock(x, y, z - 1) == Blocks.stone)
	            {
	                ++var6;
	            }
	
	            if (world.getBlock(x, y, z + 1) == Blocks.stone)
	            {
	                ++var6;
	            }
	
	            int var7 = 0;
	
	            if (world.isAirBlock(x - 1, y, z))
	            {
	                ++var7;
	            }
	
	            if (world.isAirBlock(x + 1, y, z))
	            {
	                ++var7;
	            }
	
	            if (world.isAirBlock(x, y, z - 1))
	            {
	                ++var7;
	            }
	
	            if (world.isAirBlock(x, y, z + 1))
	            {
	                ++var7;
	            }
	
	            if (var6 == 3 && var7 == 1)
	            {
	                world.setBlock(x, y, z, this.field_150521_a, 0, 2);
	                world.scheduledUpdatesAreImmediate = true;
	                this.field_150521_a.updateTick(world, x, y, z, rand);
	                world.scheduledUpdatesAreImmediate = false;
	            }
	
	            return true;
	        }			
    }
}
