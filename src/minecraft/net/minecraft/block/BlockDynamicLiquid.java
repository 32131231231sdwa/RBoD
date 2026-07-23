package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class BlockDynamicLiquid extends BlockLiquid
{
    int field_149815_a;
    boolean[] field_149814_b = new boolean[4];
    int[] field_149816_M = new int[4];
    private static final String __OBFID = "CL_00000234";
    private int convertiontime;

    protected BlockDynamicLiquid(Material p_i45403_1_)
    {
        super(p_i45403_1_);
        this.convertiontime = 50;
    }

    private void placeStaticBlock(World p_149811_1_, int p_149811_2_, int p_149811_3_, int p_149811_4_)
    {
        int var5 = p_149811_1_.getBlockMetadata(p_149811_2_, p_149811_3_, p_149811_4_);
        p_149811_1_.setBlock(p_149811_2_, p_149811_3_, p_149811_4_, Block.getBlockById(Block.getIdFromBlock(this) + 1), var5, 2);
    }
    
    protected void convert(World currentworld, int x, int y, int z)
    {
    	if(--convertiontime <=0)
    	{
    		currentworld.setBlock(x, y, z, Blocks.water);
    	}
    }

    /**
     * Ticks the block if it's been scheduled
     */
    public void updateTick(World world, int x, int y, int z, Random p_149674_5_)
    {
    	if(this == Blocks.water_classic || this == Blocks.flowing_water_classic)
    	{
	        int l = this.func_149804_e(world, x, y, z);
	        byte b0 = 1;
	        
	    	if(world.isAirBlock(x, y-1, z)) world.setBlock(x, y-1, z, Blocks.water_classic, 0, 2);
	    	if(world.isAirBlock(x-1, y, z)) world.setBlock(x-1, y, z, Blocks.water_classic, 0, 2);
	    	if(world.isAirBlock(x+1, y, z)) world.setBlock(x+1, y, z, Blocks.water_classic, 0, 2);
	    	if(world.isAirBlock(x, y, z-1)) world.setBlock(x, y, z-1, Blocks.water_classic, 0, 2);
	    	if(world.isAirBlock(x, y, z+1)) world.setBlock(x, y, z+1, Blocks.water_classic, 0, 2);
	    	
	    	this.convert(world, x, y, z);
    	}

    	else
    	{
    		 int var6 = this.func_149804_e(world, x, y, z);
    	        byte var7 = 1;

    	        if (this.blockMaterial == Material.lava && !world.provider.isHellWorld)
    	        {
    	            var7 = 2;
    	        }

    	        boolean var8 = true;
    	        int var9 = this.tickRate(world);
    	        int var11;

    	        if (var6 > 0)
    	        {
    	            byte var10 = -100;
    	            this.field_149815_a = 0;
    	            int var13 = this.func_149810_a(world, x - 1, y, z, var10);
    	            var13 = this.func_149810_a(world, x + 1, y, z, var13);
    	            var13 = this.func_149810_a(world, x, y, z - 1, var13);
    	            var13 = this.func_149810_a(world, x, y, z + 1, var13);
    	            var11 = var13 + var7;

    	            if (var11 >= 8 || var13 < 0)
    	            {
    	                var11 = -1;
    	            }

    	            if (this.func_149804_e(world, x, y + 1, z) >= 0)
    	            {
    	                int var12 = this.func_149804_e(world, x, y + 1, z);

    	                if (var12 >= 8)
    	                {
    	                    var11 = var12;
    	                }
    	                else
    	                {
    	                    var11 = var12 + 8;
    	                }
    	            }

    	            if (this.field_149815_a >= 2 && this.blockMaterial == Material.water)
    	            {
    	                if (world.getBlock(x, y - 1, z).getMaterial().isSolid())
    	                {
    	                    var11 = 0;
    	                }
    	                else if (world.getBlock(x, y - 1, z).getMaterial() == this.blockMaterial && world.getBlockMetadata(x, y - 1, z) == 0)
    	                {
    	                    var11 = 0;
    	                }
    	            }

    	            if (this.blockMaterial == Material.lava && var6 < 8 && var11 < 8 && var11 > var6 && p_149674_5_.nextInt(4) != 0)
    	            {
    	                var9 *= 4;
    	            }

    	            if (var11 == var6)
    	            {
    	                if (var8)
    	                {
    	                    this.placeStaticBlock(world, x, y, z);
    	                }
    	            }
    	            else
    	            {
    	                var6 = var11;

    	                if (var11 < 0)
    	                {
    	                    world.setBlockToAir(x, y, z);
    	                }
    	                else
    	                {
    	                    world.setBlockMetadataWithNotify(x, y, z, var11, 2);
    	                    world.scheduleBlockUpdate(x, y, z, this, var9);
    	                    world.notifyBlocksOfNeighborChange(x, y, z, this);
    	                }
    	            }
    	        }
    	        else
    	        {
    	            this.placeStaticBlock(world, x, y, z);
    	        }

    	        if (this.canFlowInto(world, x, y - 1, z))
    	        {
    	            if (this.blockMaterial == Material.lava && world.getBlock(x, y - 1, z).getMaterial() == Material.water)
    	            {
    	                world.setBlock(x, y - 1, z, Blocks.stone);
    	                this.func_149799_m(world, x, y - 1, z);
    	                return;
    	            }

    	            if (var6 >= 8)
    	            {
    	                this.tryFlowInto(world, x, y - 1, z, var6);
    	            }
    	            else
    	            {
    	                this.tryFlowInto(world, x, y - 1, z, var6 + 8);
    	            }
    	        }
    	        else if (var6 >= 0 && (var6 == 0 || this.isBlocked(world, x, y - 1, z)))
    	        {
    	            boolean[] var14 = this.getPossibleFlowDirections(world, x, y, z);
    	            var11 = var6 + var7;

    	            if (var6 >= 8)
    	            {
    	                var11 = 1;
    	            }

    	            if (var11 >= 8)
    	            {
    	                return;
    	            }

    	            if (var14[0])
    	            {
    	                this.tryFlowInto(world, x - 1, y, z, var11);
    	            }

    	            if (var14[1])
    	            {
    	                this.tryFlowInto(world, x + 1, y, z, var11);
    	            }

    	            if (var14[2])
    	            {
    	                this.tryFlowInto(world, x, y, z - 1, var11);
    	            }

    	            if (var14[3])
    	            {
    	                this.tryFlowInto(world, x, y, z + 1, var11);
    	            }
    	        }
    	}
    }

    private void tryFlowInto(World p_149813_1_, int p_149813_2_, int p_149813_3_, int p_149813_4_, int p_149813_5_)
    {
        if (this.canFlowInto(p_149813_1_, p_149813_2_, p_149813_3_, p_149813_4_))
        {
            Block var6 = p_149813_1_.getBlock(p_149813_2_, p_149813_3_, p_149813_4_);

            if (this.blockMaterial == Material.lava)
            {
                this.func_149799_m(p_149813_1_, p_149813_2_, p_149813_3_, p_149813_4_);
            }
            else
            {
                var6.dropBlockAsItem(p_149813_1_, p_149813_2_, p_149813_3_, p_149813_4_, p_149813_1_.getBlockMetadata(p_149813_2_, p_149813_3_, p_149813_4_), 0);
            }

            p_149813_1_.setBlock(p_149813_2_, p_149813_3_, p_149813_4_, this, p_149813_5_, 3);
        }
    }

    private int getSlopeDistance(World p_149812_1_, int p_149812_2_, int p_149812_3_, int p_149812_4_, int p_149812_5_, int p_149812_6_)
    {
        int var7 = 1000;

        for (int var8 = 0; var8 < 4; ++var8)
        {
            if ((var8 != 0 || p_149812_6_ != 1) && (var8 != 1 || p_149812_6_ != 0) && (var8 != 2 || p_149812_6_ != 3) && (var8 != 3 || p_149812_6_ != 2))
            {
                int var9 = p_149812_2_;
                int var11 = p_149812_4_;

                if (var8 == 0)
                {
                    var9 = p_149812_2_ - 1;
                }

                if (var8 == 1)
                {
                    ++var9;
                }

                if (var8 == 2)
                {
                    var11 = p_149812_4_ - 1;
                }

                if (var8 == 3)
                {
                    ++var11;
                }

                if (!this.isBlocked(p_149812_1_, var9, p_149812_3_, var11) && (p_149812_1_.getBlock(var9, p_149812_3_, var11).getMaterial() != this.blockMaterial || p_149812_1_.getBlockMetadata(var9, p_149812_3_, var11) != 0))
                {
                    if (!this.isBlocked(p_149812_1_, var9, p_149812_3_ - 1, var11))
                    {
                        return p_149812_5_;
                    }

                    if (p_149812_5_ < 4)
                    {
                        int var12 = this.getSlopeDistance(p_149812_1_, var9, p_149812_3_, var11, p_149812_5_ + 1, var8);

                        if (var12 < var7)
                        {
                            var7 = var12;
                        }
                    }
                }
            }
        }

        return var7;
    }

    private boolean[] getPossibleFlowDirections(World p_149808_1_, int p_149808_2_, int p_149808_3_, int p_149808_4_)
    {
        int side;
        int var6;

        for (side = 0; side < 4; ++side)
        {
            this.field_149816_M[side] = 1000;
            var6 = p_149808_2_;
            int var8 = p_149808_4_;

            if (side == 0)
            {
                var6 = p_149808_2_ - 1;
            }

            if (side == 1)
            {
                ++var6;
            }

            if (side == 2)
            {
                var8 = p_149808_4_ - 1;
            }

            if (side == 3)
            {
                ++var8;
            }

            if (!this.isBlocked(p_149808_1_, var6, p_149808_3_, var8) && (p_149808_1_.getBlock(var6, p_149808_3_, var8).getMaterial() != this.blockMaterial || p_149808_1_.getBlockMetadata(var6, p_149808_3_, var8) != 0))
            {
                if (this.isBlocked(p_149808_1_, var6, p_149808_3_ - 1, var8))
                {
                    this.field_149816_M[side] = this.getSlopeDistance(p_149808_1_, var6, p_149808_3_, var8, 1, side);
                }
                else
                {
                    this.field_149816_M[side] = 0;
                }
            }
        }

        side = this.field_149816_M[0];

        for (var6 = 1; var6 < 4; ++var6)
        {
            if (this.field_149816_M[var6] < side)
            {
                side = this.field_149816_M[var6];
            }
        }

        for (var6 = 0; var6 < 4; ++var6)
        {
            this.field_149814_b[var6] = this.field_149816_M[var6] == side;
        }

        return this.field_149814_b;
    }

    private boolean isBlocked(World p_149807_1_, int p_149807_2_, int p_149807_3_, int p_149807_4_)
    {
        Block var5 = p_149807_1_.getBlock(p_149807_2_, p_149807_3_, p_149807_4_);
        return var5 != Blocks.wooden_door && var5 != Blocks.iron_door && var5 != Blocks.standing_sign && var5 != Blocks.ladder && var5 != Blocks.reeds && var5 != Blocks.iron_bars ? (var5.blockMaterial == Material.Portal ? true : var5.blockMaterial.blocksMovement()) : true;
    }

    protected int func_149810_a(World p_149810_1_, int p_149810_2_, int p_149810_3_, int p_149810_4_, int p_149810_5_)
    {
        int var6 = this.func_149804_e(p_149810_1_, p_149810_2_, p_149810_3_, p_149810_4_);

        if (var6 < 0)
        {
            return p_149810_5_;
        }
        else
        {
            if (var6 == 0)
            {
                ++this.field_149815_a;
            }

            if (var6 >= 8)
            {
                var6 = 0;
            }

            return p_149810_5_ >= 0 && var6 >= p_149810_5_ ? p_149810_5_ : var6;
        }
    }

    private boolean canFlowInto(World p_149809_1_, int p_149809_2_, int p_149809_3_, int p_149809_4_)
    {
        Material var5 = p_149809_1_.getBlock(p_149809_2_, p_149809_3_, p_149809_4_).getMaterial();
        return var5 == this.blockMaterial ? false : (var5 == Material.lava ? false : !this.isBlocked(p_149809_1_, p_149809_2_, p_149809_3_, p_149809_4_));
    }

    public void onBlockAdded(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_)
    {
        super.onBlockAdded(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_);

        if (p_149726_1_.getBlock(p_149726_2_, p_149726_3_, p_149726_4_) == this)
        {
            p_149726_1_.scheduleBlockUpdate(p_149726_2_, p_149726_3_, p_149726_4_, this, this.tickRate(p_149726_1_));
        }
    }

    public boolean func_149698_L()
    {
        return true;
    }
}
