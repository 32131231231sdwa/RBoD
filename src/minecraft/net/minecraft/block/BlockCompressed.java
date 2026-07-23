package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCompressed extends Block
{
    private final MapColor field_150202_a;
    private static final String __OBFID = "CL_00000268";
    private static final String[] metadata = {"0", "1"};
    
    private IIcon icon_top;
    private IIcon[] icon_side;
    private IIcon icon_bottom;

    public BlockCompressed(MapColor p_i45414_1_)
    {
        super(Material.iron);
        this.field_150202_a = p_i45414_1_;
        this.setCreativeTab(CreativeTabs.tabBlock);
    }
    
    public void registerBlockIcons(IIconRegister var1)
    {
    	if(this == Blocks.iron_block || this == Blocks.gold_block || this == Blocks.diamond_block){
	    	this.icon_side = new IIcon[metadata.length];
	    	this.icon_top = var1.registerIcon(this.getTextureName() + "_top");
	    	this.icon_bottom = var1.registerIcon(this.getTextureName() + "_bottom");
	    	for(int i = 0; i < this.metadata.length; i++)
	    	{
	    		this.icon_side[i] = var1.registerIcon(this.getTextureName() + "_side_" + i);
	    	}
    	}
    	else super.registerBlockIcons(var1);
    }
    
    public void onBlockAdded(World world, int x, int y, int z)
    {
    	int meta = 0;
    	if(world.getBlock(x, y-1, z) == this)
    		meta = 1;
    	else
    		meta = 0;
		world.setBlockMetadataWithNotify(x, y, z, meta, 2);
    }
    
    public IIcon getIcon(int a, int b)
    {
    	if (this == Blocks.iron_block || this == Blocks.gold_block || this == Blocks.diamond_block)
    		return a == 1 ? this.icon_top : a == 0 ? this.icon_bottom : this.icon_side[b];
    	else return super.getIcon(a, b);
    }

    public MapColor getMapColor(int p_149728_1_)
    {
        return this.field_150202_a;
    }
    
    public boolean isOpaqueCube()
    {
        return false;
    }
    
    public int getRenderBlockPass()
    {
        return 1;
    }
    
    public boolean shouldSideBeRendered(IBlockAccess p_149646_1_, int p_149646_2_, int p_149646_3_, int p_149646_4_, int p_149646_5_)
    {
        return true;
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return this == Blocks.iron_block ? Items.iron_ingot : this == Blocks.diamond_block ? Items.diamond : this == Blocks.gold_block ? Items.gold_ingot : this == Blocks.emerald_block ? Items.emerald : new ItemStack(Items.dye, 4).getItem();
    }
    
    public int damageDropped(int p_149692_1_)
    {
        return this == Blocks.lapis_block ? 4 : 0;
    }
    
    public int quantityDropped(Random p_149745_1_)
    {
        return 9;
    }
}
