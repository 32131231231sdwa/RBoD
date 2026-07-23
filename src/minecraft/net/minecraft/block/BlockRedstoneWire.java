package net.minecraft.block;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Direction;
import net.minecraft.util.IIcon;
import net.minecraft.world.ChunkPosition;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRedstoneWire extends Block
{
    private boolean canProvidePower = true;
    private Set blocksNeedingUpdate = new HashSet();
    private IIcon icon_cross;
    private IIcon icon_line;
    private IIcon field_150184_O;
    private IIcon field_150180_P;
    private static final String __OBFID = "CL_00000295";

    public BlockRedstoneWire()
    {
        super(Material.circuits);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F);
    }

    /**
     * Returns a bounding box from the pool of bounding boxes (this means this box can change after the pool has been
     * cleared to be reused)
     */
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
        return 5;
    }

    /**
     * Returns a integer with hex for 0xrrggbb with this color multiplied against the blocks color. Note only called
     * when first determining what to render.
     */
    public int colorMultiplier(IBlockAccess p_149720_1_, int p_149720_2_, int p_149720_3_, int p_149720_4_)
    {
        return 8388608;
    }

    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
        return World.doesBlockHaveSolidTopSurface(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_) || p_149742_1_.getBlock(p_149742_2_, p_149742_3_ - 1, p_149742_4_) == Blocks.glowstone
        		|| p_149742_1_.getBlock(p_149742_2_, p_149742_3_ - 1, p_149742_4_) == this;
    }

    private void updateSurroundingRedstone(World p_150177_1_, int p_150177_2_, int p_150177_3_, int p_150177_4_)
    {
        this.calculateCurrentChanges(p_150177_1_, p_150177_2_, p_150177_3_, p_150177_4_, p_150177_2_, p_150177_3_, p_150177_4_);
        ArrayList var5 = new ArrayList(this.blocksNeedingUpdate);
        this.blocksNeedingUpdate.clear();

        for (int var6 = 0; var6 < var5.size(); ++var6)
        {
            ChunkPosition var7 = (ChunkPosition)var5.get(var6);
            p_150177_1_.notifyBlocksOfNeighborChange(var7.x, var7.y, var7.z, this);
        }
    }

    private void calculateCurrentChanges(World p_150175_1_, int x, int y, int z, int p_150175_5_, int p_150175_6_, int p_150175_7_)
    {
        int var8 = p_150175_1_.getBlockMetadata(x, y, z);
        byte var9 = 0;
        int var15 = this.getMaxCurrentStrength(p_150175_1_, p_150175_5_, p_150175_6_, p_150175_7_, var9);
        this.canProvidePower = false;
        int var10 = p_150175_1_.getStrongestIndirectPower(x, y, z);
        this.canProvidePower = true;

        if (var10 > 0 && var10 > var15 - 1)
        {
            var15 = var10;
        }

        int var11 = 0;

        for (int var12 = 0; var12 < 4; ++var12)
        {
            int var13 = x;
            int var14 = z;

            if (var12 == 0)
            {
                var13 = x - 1;
            }

            if (var12 == 1)
            {
                ++var13;
            }

            if (var12 == 2)
            {
                var14 = z - 1;
            }

            if (var12 == 3)
            {
                ++var14;
            }

            if (var13 != p_150175_5_ || var14 != p_150175_7_)
            {
                var11 = this.getMaxCurrentStrength(p_150175_1_, var13, y, var14, var11);
            }

            if (p_150175_1_.getBlock(var13, y, var14).isNormalCube() && !p_150175_1_.getBlock(x, y + 1, z).isNormalCube())
            {
                if ((var13 != p_150175_5_ || var14 != p_150175_7_) && y >= p_150175_6_)
                {
                    var11 = this.getMaxCurrentStrength(p_150175_1_, var13, y + 1, var14, var11);
                }
            }
            else if (!p_150175_1_.getBlock(var13, y, var14).isNormalCube() && (var13 != p_150175_5_ || var14 != p_150175_7_) && y <= p_150175_6_)
            {
                var11 = this.getMaxCurrentStrength(p_150175_1_, var13, y - 1, var14, var11);
            }
        }

        if (var11 > var15)
        {
            var15 = var11 - 1;
        }
        else if (var15 > 0)
        {
            --var15;
        }
        else
        {
            var15 = 0;
        }

        if (var10 > var15 - 1)
        {
            var15 = var10;
        }

        if (var8 != var15)
        {
            p_150175_1_.setBlockMetadataWithNotify(x, y, z, var15, 2);
            this.blocksNeedingUpdate.add(new ChunkPosition(x, y, z));
            this.blocksNeedingUpdate.add(new ChunkPosition(x - 1, y, z));
            this.blocksNeedingUpdate.add(new ChunkPosition(x + 1, y, z));
            this.blocksNeedingUpdate.add(new ChunkPosition(x, y - 1, z));
            this.blocksNeedingUpdate.add(new ChunkPosition(x, y + 1, z));
            this.blocksNeedingUpdate.add(new ChunkPosition(x, y, z - 1));
            this.blocksNeedingUpdate.add(new ChunkPosition(x, y, z + 1));
        }
    }

    private void notifyWireNeighborsOfStateChange(World p_150172_1_, int p_150172_2_, int p_150172_3_, int p_150172_4_)
    {
        if (p_150172_1_.getBlock(p_150172_2_, p_150172_3_, p_150172_4_) == this)
        {
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_, p_150172_3_, p_150172_4_, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_ - 1, p_150172_3_, p_150172_4_, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_ + 1, p_150172_3_, p_150172_4_, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_, p_150172_3_, p_150172_4_ - 1, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_, p_150172_3_, p_150172_4_ + 1, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_, p_150172_3_ - 1, p_150172_4_, this);
            p_150172_1_.notifyBlocksOfNeighborChange(p_150172_2_, p_150172_3_ + 1, p_150172_4_, this);
        }
    }

    public void onBlockAdded(World world, int x, int y, int z)
    {
        super.onBlockAdded(world, x, y, z);

        if (!world.isClient)
        {
            this.updateSurroundingRedstone(world, x, y, z);
            world.notifyBlocksOfNeighborChange(x, y + 1, z, this);
            world.notifyBlocksOfNeighborChange(x, y - 1, z, this);
            this.notifyWireNeighborsOfStateChange(world, x - 1, y, z);
            this.notifyWireNeighborsOfStateChange(world, x + 1, y, z);
            this.notifyWireNeighborsOfStateChange(world, x, y, z - 1);
            this.notifyWireNeighborsOfStateChange(world, x, y, z + 1);

            if (world.getBlock(x - 1, y, z).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(world, x - 1, y + 1, z);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(world, x - 1, y - 1, z);
            }

            if (world.getBlock(x + 1, y, z).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(world, x + 1, y + 1, z);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(world, x + 1, y - 1, z);
            }

            if (world.getBlock(x, y, z - 1).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(world, x, y + 1, z - 1);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(world, x, y - 1, z - 1);
            }

            if (world.getBlock(x, y, z + 1).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(world, x, y + 1, z + 1);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(world, x, y - 1, z + 1);
            }
        }
    }

    public void breakBlock(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_)
    {
        super.breakBlock(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_);

        if (!p_149749_1_.isClient)
        {
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_, p_149749_3_ + 1, p_149749_4_, this);
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_, p_149749_3_ - 1, p_149749_4_, this);
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_ + 1, p_149749_3_, p_149749_4_, this);
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_ - 1, p_149749_3_, p_149749_4_, this);
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_, p_149749_3_, p_149749_4_ + 1, this);
            p_149749_1_.notifyBlocksOfNeighborChange(p_149749_2_, p_149749_3_, p_149749_4_ - 1, this);
            this.updateSurroundingRedstone(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_);
            this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ - 1, p_149749_3_, p_149749_4_);
            this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ + 1, p_149749_3_, p_149749_4_);
            this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_ - 1);
            this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_ + 1);

            if (p_149749_1_.getBlock(p_149749_2_ - 1, p_149749_3_, p_149749_4_).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ - 1, p_149749_3_ + 1, p_149749_4_);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ - 1, p_149749_3_ - 1, p_149749_4_);
            }

            if (p_149749_1_.getBlock(p_149749_2_ + 1, p_149749_3_, p_149749_4_).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ + 1, p_149749_3_ + 1, p_149749_4_);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_ + 1, p_149749_3_ - 1, p_149749_4_);
            }

            if (p_149749_1_.getBlock(p_149749_2_, p_149749_3_, p_149749_4_ - 1).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_ + 1, p_149749_4_ - 1);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_ - 1, p_149749_4_ - 1);
            }

            if (p_149749_1_.getBlock(p_149749_2_, p_149749_3_, p_149749_4_ + 1).isNormalCube())
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_ + 1, p_149749_4_ + 1);
            }
            else
            {
                this.notifyWireNeighborsOfStateChange(p_149749_1_, p_149749_2_, p_149749_3_ - 1, p_149749_4_ + 1);
            }
        }
    }

    private int getMaxCurrentStrength(World p_150178_1_, int p_150178_2_, int p_150178_3_, int p_150178_4_, int p_150178_5_)
    {
        if (p_150178_1_.getBlock(p_150178_2_, p_150178_3_, p_150178_4_) != this)
        {
            return p_150178_5_;
        }
        else
        {
            int var6 = p_150178_1_.getBlockMetadata(p_150178_2_, p_150178_3_, p_150178_4_);
            return var6 > p_150178_5_ ? var6 : p_150178_5_;
        }
    }

    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        if (!p_149695_1_.isClient)
        {
            boolean var6 = this.canPlaceBlockAt(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_);

            if (var6)
            {
                this.updateSurroundingRedstone(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_);
            }
            else
            {
                this.dropBlockAsItem(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_, 0, 0);
                p_149695_1_.setBlockToAir(p_149695_2_, p_149695_3_, p_149695_4_);
            }

            super.onNeighborBlockChange(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_, p_149695_5_);
        }
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Items.redstone;
    }

    public int isProvidingStrongPower(IBlockAccess p_149748_1_, int p_149748_2_, int p_149748_3_, int p_149748_4_, int p_149748_5_)
    {
        return !this.canProvidePower ? 0 : this.isProvidingWeakPower(p_149748_1_, p_149748_2_, p_149748_3_, p_149748_4_, p_149748_5_);
    }

    public int isProvidingWeakPower(IBlockAccess p_149709_1_, int x, int y, int z, int p_149709_5_)
    {
        if (!this.canProvidePower)
        {
            return 0;
        }
        else
        {
            int var6 = p_149709_1_.getBlockMetadata(x, y, z);

            if (var6 == 0)
            {
                return 0;
            }
            else if (p_149709_5_ == 1)
            {
                return var6;
            }
            else
            {
                boolean left = canConnectToCircuit(p_149709_1_, x - 1, y, z, 1) || !p_149709_1_.getBlock(x - 1, y, z).isNormalCube() && canConnectToCircuit(p_149709_1_, x - 1, y - 1, z, -1);
                boolean right = canConnectToCircuit(p_149709_1_, x + 1, y, z, 3) || !p_149709_1_.getBlock(x + 1, y, z).isNormalCube() && canConnectToCircuit(p_149709_1_, x + 1, y - 1, z, -1);
                boolean behind = canConnectToCircuit(p_149709_1_, x, y, z - 1, 2) || !p_149709_1_.getBlock(x, y, z - 1).isNormalCube() && canConnectToCircuit(p_149709_1_, x, y - 1, z - 1, -1);
                boolean forward = canConnectToCircuit(p_149709_1_, x, y, z + 1, 0) || !p_149709_1_.getBlock(x, y, z + 1).isNormalCube() && canConnectToCircuit(p_149709_1_, x, y - 1, z + 1, -1);
                boolean up = canConnectToCircuit(p_149709_1_, x, y+1, z, 4) || !p_149709_1_.getBlock(x, y+1, z).isNormalCube();

                if (!p_149709_1_.getBlock(x, y + 1, z).isNormalCube())
                {
                    if (p_149709_1_.getBlock(x - 1, y, z).isNormalCube() && canConnectToCircuit(p_149709_1_, x - 1, y + 1, z, -1))
                    {
                    	left = true;
                    }

                    if (p_149709_1_.getBlock(x + 1, y, z).isNormalCube() && canConnectToCircuit(p_149709_1_, x + 1, y + 1, z, -1))
                    {
                        right = true;
                    }

                    if (p_149709_1_.getBlock(x, y, z - 1).isNormalCube() && canConnectToCircuit(p_149709_1_, x, y + 1, z - 1, -1))
                    {
                        behind = true;
                    }

                    if (p_149709_1_.getBlock(x, y, z + 1).isNormalCube() && canConnectToCircuit(p_149709_1_, x, y + 1, z + 1, -1))
                    {
                        forward = true;
                    }
                    if (p_149709_1_.getBlock(x, y+1, z).isNormalCube() && canConnectToCircuit(p_149709_1_, x, y + 1, z, -1))
                    {
                    	up = true;
                    }
                }

                return !behind && !right && !left && !forward && !up && p_149709_5_ >= 2 && p_149709_5_ <= 5 ? var6 : (p_149709_5_ == 2 && behind && !left && !right ? var6 : (p_149709_5_ == 3 && forward && !left && !right ? var6 : (p_149709_5_ == 4 && left && !behind && !forward ? var6 : (p_149709_5_ == 5 && right && !behind && !forward ? var6 : 0))));
            }
        }
    }

    /**
     * Can this block provide power. Only wire currently seems to have this change based on its state.
     */
    public boolean canProvidePower()
    {
        return this.canProvidePower;
    }

    /**
     * A randomly called display update to be able to add particles or other items for display
     */
    public void randomDisplayTick(World p_149734_1_, int p_149734_2_, int p_149734_3_, int p_149734_4_, Random p_149734_5_)
    {
        int var6 = p_149734_1_.getBlockMetadata(p_149734_2_, p_149734_3_, p_149734_4_);

        if (var6 > 0)
        {
            double var7 = (double)p_149734_2_ + 0.5D + ((double)p_149734_5_.nextFloat() - 0.5D) * 0.2D;
            double var9 = (double)((float)p_149734_3_ + 0.0625F);
            double var11 = (double)p_149734_4_ + 0.5D + ((double)p_149734_5_.nextFloat() - 0.5D) * 0.2D;
            float var13 = (float)var6 / 15.0F;
            float var14 = var13 * 0.6F + 0.4F;

            if (var6 == 0)
            {
                var14 = 0.0F;
            }

            float var15 = var13 * var13 * 0.7F - 0.5F;
            float var16 = var13 * var13 * 0.6F - 0.7F;

            if (var15 < 0.0F)
            {
                var15 = 0.0F;
            }

            if (var16 < 0.0F)
            {
                var16 = 0.0F;
            }

            p_149734_1_.spawnParticle("reddust", var7, var9, var11, (double)var14, (double)var15, (double)var16);
        }
    }

    public static boolean canConnectTo(IBlockAccess p_150174_0_, int p_150174_1_, int p_150174_2_, int p_150174_3_, int p_150174_4_)
    {
        Block var5 = p_150174_0_.getBlock(p_150174_1_, p_150174_2_, p_150174_3_);

        if (var5 == Blocks.redstone_wire)
        {
            return true;
        }
        else if (!Blocks.unpowered_repeater.func_149907_e(var5))
        {
            return var5.canProvidePower() && p_150174_4_ != -1;
        }
        else
        {
            int var6 = p_150174_0_.getBlockMetadata(p_150174_1_, p_150174_2_, p_150174_3_);
            return p_150174_4_ == (var6 & 3) || p_150174_4_ == Direction.rotateOpposite[var6 & 3];
        }
    }

    public static boolean canConnectToCircuit(IBlockAccess p_150176_0_, int x, int y, int z, int p_150176_4_)
    {
        if (canConnectTo(p_150176_0_, x, y, z, p_150176_4_))
        {
            return true;
        }
        else if (p_150176_0_.getBlock(x, y, z) == Blocks.powered_repeater)
        {
            int var5 = p_150176_0_.getBlockMetadata(x, y, z);
            return p_150176_4_ == (var5 & 3);
        }
        else
        {
            return false;
        }
    }

    /**
     * Gets an item for the block being called on. Args: world, x, y, z
     */
    public Item getItem(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_)
    {
        return Items.redstone;
    }

    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.icon_cross = p_149651_1_.registerIcon(this.getTextureName() + "_" + "cross");
        this.icon_line = p_149651_1_.registerIcon(this.getTextureName() + "_" + "line");
        this.field_150184_O = p_149651_1_.registerIcon(this.getTextureName() + "_" + "cross_overlay");
        this.field_150180_P = p_149651_1_.registerIcon(this.getTextureName() + "_" + "line_overlay");
        this.blockIcon = this.icon_cross;
    }

    public static IIcon func_150173_e(String p_150173_0_)
    {
        return p_150173_0_.equals("cross") ? Blocks.redstone_wire.icon_cross : (p_150173_0_.equals("line") ? Blocks.redstone_wire.icon_line : (p_150173_0_.equals("cross_overlay") ? Blocks.redstone_wire.field_150184_O : (p_150173_0_.equals("line_overlay") ? Blocks.redstone_wire.field_150180_P : null)));
    }
}
