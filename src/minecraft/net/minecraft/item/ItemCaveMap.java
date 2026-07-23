package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.storage.MapData;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Iterables;
import com.google.common.collect.Multisets;

public class ItemCaveMap  {
	
	public void updateMapData(World world, Entity viewer, MapData data)
    {
        if (world.provider.dimensionId == data.dimension && viewer instanceof EntityPlayer)
        {
            int var4 = 1 << data.scale;
            int var5 = data.xCenter;
            int var6 = data.zCenter;
            int var7 = MathHelper.floor_double(viewer.posX - (double)var5) / var4 + 64;
            int var8 = MathHelper.floor_double(viewer.posZ - (double)var6) / var4 + 64;
            int var9 = 8 / var4;

            if (world.provider.hasNoSky)
            {
                var9 /= 2;
            }

            MapData.MapInfo var10 = data.getMapInfo((EntityPlayer)viewer);
            ++var10.step;
            
            boolean flag = !world.canBlockSeeTheSky((int)viewer.posX, (int)viewer.posY, (int)viewer.posZ) && viewer.posY <= 60;

            for (int var11 = var7 - var9 + 1; var11 < var7 + var9 && flag; ++var11)
            {
                if ((var11 & 15) == (var10.step & 15))
                {
                    int var12 = 255;
                    int var13 = 0;
                    double var14 = 0.0D;

                    for (int var16 = var8 - var9 - 1; var16 < var8 + var9; ++var16)
                    {
                        if (var11 >= 0 && var16 >= -1 && var11 < 128 && var16 < 128)
                        {
                            int var17 = var11 - var7;
                            int var18 = var16 - var8;
                            boolean var19 = var17 * var17 + var18 * var18 > (var9 - 2) * (var9 - 2);
                            int var20 = (var5 / var4 + var11 - 64) * var4;
                            int var21 = (var6 / var4 + var16 - 64) * var4;
                            HashMultiset var22 = HashMultiset.create();
                            Chunk var23 = world.getChunkFromBlockCoords(var20, var21);

                            if (!var23.isEmpty())
                            {
                                int var24 = var20 & 15;
                                int var25 = var21 & 15;
                                int var26 = 0;
                                double var27 = 0.0D;
                                int var29;

                                if (world.provider.hasNoSky)
                                {
                                    var29 = var20 + var21 * 231871;
                                    var29 = var29 * var29 * 31287121 + var29 * 11;

                                    if ((var29 >> 20 & 1) == 0)
                                    {
                                        var22.add(Blocks.dirt.getMapColor(0), 10);
                                    }
                                    else
                                    {
                                        var22.add(Blocks.stone.getMapColor(0), 100);
                                    }

                                    var27 = 100.0D;
                                }
                                else
                                {
                                    for (var29 = 0; var29 < var4; ++var29)
                                    {
                                        for (int var30 = 0; var30 < var4; ++var30)
                                        {
                                            int var31 = 2;
                                            Block var32 = Blocks.air;
                                            int var33 = 0;
                                            MapColor color = MapColor.AIR;

                                            if (var31 > 1)
                                            {
                                                do
                                                {
                                                	++var31;
                                                	if(var23.getBlockState(var29 + var24, var31+1, var30 + var25) == Blocks.air && !var23.canBlockSeeTheSky(var29 + var24, var31+1, var30 + var25)
                                                			&& var23.getBlockState(var29 + var24, var31, var30 + var25) != Blocks.grass){
                                                    	var32 = var23.getBlockState(var29 + var24, var31, var30 + var25);
                                                    	var33 = var23.getBlockMetadata(var29 + var24, var31, var30 + var25);
                                                	}
                                                }
                                                while (var32.getMapColor(var33) == MapColor.AIR && var31 < var23.getHeightValue(var29 + var24, var30 + var25) + 1);

                                                
                                                if (var31 > 0 && var32.getMaterial().isLiquid())
                                                {
                                                    int var34 = var31 + 1;
                                                    Block var35;

                                                    do
                                                    {
                                                        var35 = var23.getBlockState(var29 + var24, var34--, var30 + var25);
                                                        ++var26;
                                                    }
                                                    while (var34 < var23.getHeightValue(var29 + var24, var30 + var25) + 1 && var35.getMaterial().isLiquid());
                                                }
                                                	color = var32.getMapColor(var33);
                                                	
                                                	if(color == MapColor.GRASS)
                                                	{
                                                		color = MapColor.AIR;
                                                	}
                                            }

                                            var27 += (double)var31 / (double)(var4 * var4);
                                            var22.add(color);
                                        }
                                    }
                                }

                                var26 /= var4 * var4;
                                double var36 = (var27 - var14) * 4.0D / (double)(var4 + 4) + ((double)(var11 + var16 & 1) - 0.5D) * 0.4D;
                                byte var37 = 1;

                                if (var36 > 0.6D)
                                {
                                    var37 = 2;
                                }

                                if (var36 < -0.6D)
                                {
                                    var37 = 0;
                                }

                                MapColor var38 = (MapColor)Iterables.getFirst(Multisets.copyHighestCountFirst(var22), MapColor.AIR);

                                if (var38 == MapColor.field_151662_n)
                                {
                                    var36 = (double)var26 * 0.1D + (double)(var11 + var16 & 1) * 0.2D;
                                    var37 = 1;

                                    if (var36 < 0.5D)
                                    {
                                        var37 = 2;
                                    }

                                    if (var36 > 0.9D)
                                    {
                                        var37 = 0;
                                    }
                                }

                                var14 = var27;

                                if (var16 >= 0 && var17 * var17 + var18 * var18 < var9 * var9 && (!var19 || (var11 + var16 & 1) != 0))
                                {
                                    byte var39 = data.colors[var11 + var16 * 128];
                                    byte var40 = (byte)(var38.colorIndex * 4 + var37);

                                    if (var39 != var40)
                                    {
                                        if (var12 > var16)
                                        {
                                            var12 = var16;
                                        }

                                        if (var13 < var16)
                                        {
                                            var13 = var16;
                                        }

                                        data.colors[var11 + var16 * 128] = var40;
                                    }
                                }
                            }
                        }
                    }

                    if (var12 <= var13)
                    {
                        data.setColumnDirty(var11, var12, var13);
                    }
                }
            }
        }
    }
}
