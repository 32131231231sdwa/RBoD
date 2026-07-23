package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityTable;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockStonecutter extends Block
{
    private IIcon topIcon;
    private IIcon frontIcon;
    private IIcon bottom_icon;
    private static final String __OBFID = "CL_00000292";

    protected BlockStonecutter()
    {
        super(Material.rock);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    public int tickRate(World p_149738_1_)
    {
        return 4;
    }
    
    protected boolean canSilkHarvest()
    {
        return true;
    }
    
    /**
     * Gets the block's texture. Args: side, meta
     */
    public IIcon getIcon(int side, int meta)
    {
        return side == 1 ? this.topIcon : (side == 0 ? this.bottom_icon : (meta == 2 && side == 2 ? this.frontIcon : (meta == 3 && side == 5 ? this.frontIcon : (meta == 0 && side == 3 ? this.frontIcon : (meta == 1 && side == 4 ? this.frontIcon : this.blockIcon)))));
    }
    
    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.frontIcon = p_149651_1_.registerIcon(this.getTextureName() + "_front");
        this.topIcon = p_149651_1_.registerIcon(this.getTextureName() + "_top");
        this.blockIcon = p_149651_1_.registerIcon("furnace_side");
        this.bottom_icon = p_149651_1_.registerIcon("furnace_top");
    }

    /**
     * Called upon block activation (right click on the block.)
     */
    public boolean onBlockActivated(World p_149727_1_, int p_149727_2_, int p_149727_3_, int p_149727_4_, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
        p_149727_5_.displayGUIWorkbench(p_149727_2_, p_149727_3_, p_149727_4_);
        return true;
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Item.getItemFromBlock(Blocks.cobblestone);
    }
    
    public int quantityDropped(Random p_149745_1_)
    {
        return 4;
    }

}