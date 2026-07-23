package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.gen.feature.WorldGenerator;

public abstract class BlockLog extends BlockRotatedPillar
{
    protected IIcon[] field_150167_a;
    protected IIcon[] field_150166_b;
    private static final String __OBFID = "CL_00000266";

    public BlockLog()
    {
        super(Material.wood);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setHardness(2.0F);
        this.setStepSound(soundTypeWood);
        this.setTickRandomly(true);
    }

    public static int func_150165_c(int p_150165_0_)
    {
        return p_150165_0_ & 3;
    }
   
    public void updateTick(World world, int x, int y, int z, Random rand) 
    {
        Object var7 = rand.nextInt(10) == 0 ? new WorldGenBigTree(true) : new WorldGenTrees(true);
    	
    	//super.updateTick(world, x, y, z, rand);
    	if( 
    	world.getBlock(x, y, z ) == Blocks.log_tickable&&
    	world.getBlock(x, y+1+1, z) == Blocks.log&&
    	world.getBlock(x, y+1, z)== Blocks.log&&
    	world.getBlock(x, y+1+2, z) == Blocks.leaves&&
    	world.getBlock(x-1, y+1, z) == Blocks.leaves&&
    	world.getBlock(x+1, y+1, z) == Blocks.leaves&&
    	world.getBlock(x, y+1, z-1) == Blocks.leaves&&
    	world.getBlock(x, y+1, z+1) == Blocks.leaves&&
    	world.getBlock(x-1, y+1+1, z) == Blocks.leaves&&
    	world.getBlock(x+1, y+1+1, z) == Blocks.leaves&&
    	world.getBlock(x, y+1+1, z-1) == Blocks.leaves&&
    	world.getBlock(x, y+1+1, z+1) == Blocks.leaves&&
    	world.getBlock(x-1, y+1, z+1) == Blocks.leaves&&
    	world.getBlock(x-1, y+1, z-1) == Blocks.leaves&&
    	world.getBlock(x+1, y+1, z+1) == Blocks.leaves&&
    	world.getBlock(x+1, y+1, z-1) == Blocks.leaves)
    	{
        	world.setBlock(x, y, z, Blocks.air);
        	world.setBlock(x, y+1+1, z, Blocks.air);
        	world.setBlock(x, y+1, z, Blocks.air);
        	world.setBlock(x, y+1+2, z, Blocks.air);
        	world.setBlock(x-1, y+1, z, Blocks.air);
        	world.setBlock(x+1, y+1, z, Blocks.air);
        	world.setBlock(x, y+1, z-1, Blocks.air);
        	world.setBlock(x, y+1, z+1, Blocks.air);
        	world.setBlock(x-1, y+1+1, z, Blocks.air);
        	world.setBlock(x+1, y+1+1, z, Blocks.air);
        	world.setBlock(x, y+1+1, z-1, Blocks.air);
        	world.setBlock(x, y+1+1, z+1, Blocks.air);
        	world.setBlock(x-1, y+1, z+1, Blocks.air);
        	world.setBlock(x-1, y+1, z-1, Blocks.air);
        	world.setBlock(x+1, y+1, z+1, Blocks.air);
        	world.setBlock(x+1, y+1, z-1, Blocks.air);
        	
        	((WorldGenerator)var7).generate(world, rand, x, y, z);
    	}
    }
    
    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random p_149745_1_)
    {
        return 1;
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Item.getItemFromBlock(this);
    }

    public void breakBlock(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_)
    {
        byte var7 = 4;
        int var8 = var7 + 1;

        if (p_149749_1_.checkChunksExist(p_149749_2_ - var8, p_149749_3_ - var8, p_149749_4_ - var8, p_149749_2_ + var8, p_149749_3_ + var8, p_149749_4_ + var8))
        {
            for (int var9 = -var7; var9 <= var7; ++var9)
            {
                for (int var10 = -var7; var10 <= var7; ++var10)
                {
                    for (int var11 = -var7; var11 <= var7; ++var11)
                    {
                        if (p_149749_1_.getBlock(p_149749_2_ + var9, p_149749_3_ + var10, p_149749_4_ + var11).getMaterial() == Material.leaves)
                        {
                            int var12 = p_149749_1_.getBlockMetadata(p_149749_2_ + var9, p_149749_3_ + var10, p_149749_4_ + var11);

                            if ((var12 & 8) == 0)
                            {
                                p_149749_1_.setBlockMetadataWithNotify(p_149749_2_ + var9, p_149749_3_ + var10, p_149749_4_ + var11, var12 | 8, 4);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public int tickRate(World p_149738_1_)
    {
        return 10;
    }

    protected IIcon func_150163_b(int p_150163_1_)
    {
        return this.field_150167_a[p_150163_1_ % this.field_150167_a.length];
    }

    protected IIcon func_150161_d(int p_150161_1_)
    {
        return this.field_150166_b[p_150161_1_ % this.field_150166_b.length];
    }
}
