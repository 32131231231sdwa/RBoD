package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockBookshelf extends Block
{
    private static final String __OBFID = "CL_00000206";
	private IIcon[] blockIcon;
	private int metadata=0;

    public BlockBookshelf()
    {
        super(Material.wood);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    /**
     * Gets the block's texture. Args: side, meta
     */
    public IIcon getIcon(int p_149691_1_, int p_149691_2_)
    {
        return p_149691_1_ != 1 && p_149691_1_ != 0 ? this.blockIcon[p_149691_2_] : Blocks.planks.getBlockTextureFromSide(p_149691_1_);
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
		int meta = world.getBlockMetadata(x, y, z);
		if(player.inventory.getCurrentItem()!= null && meta<=2){

	    		if (player.inventory.getCurrentItem().getItem() == Items.book){
	    		meta++;
	    		world.setBlockMetadataWithNotify(x, y, z, meta, 2);
	    		player.inventory.consumeInventoryItem(player.getCurrentEquippedItem().getItem());
	    		}}
		this.metadata = meta;
		return super.onBlockActivated(world, x, y, z, player, p_149727_6_, p_149727_7_, p_149727_8_, p_149727_9_);
    }
    
    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.blockIcon = new IIcon[5];

        for (int i = 0; i < this.blockIcon.length; ++i)
        {
            this.blockIcon[i] = p_149651_1_.registerIcon(this.getTextureName() + "_stage_" + i);
        }
    }

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random p_149745_1_)
    {
        return this.metadata;
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Items.book;
    }
}
