package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockGearBox extends Block
{
    private static final String __OBFID = "CL_00000279";
    protected IIcon[] theIcon;
    protected IIcon outputIcon;   
    
    public IIcon getIcon(int par1, int par2)
    {
	    	if((par2 & 1) == 0)
	    	{
	    		if(par2 / 2 == par1)
	    			return this.outputIcon;
	    		else return this.blockIcon;
	    	}
	    	else
	    	{
	    		if(par2 / 2 != par1){
	    		if(par1 == 0 || par1 == 2 || par1 == 5)
	    			return this.theIcon[0];
	    		if(par1 == 1 || par1 == 4 || par1 == 3 )
	    			return this.theIcon[1];
	    		}
	    		else return this.outputIcon;
	    	}
    	return this.blockIcon;
       // return this == this ? ((par2 & 1) != 0 ? (par1 == 0 || par1 == 2 || par1 == 5 ? this.theIcon[0] : par1 == 1 || par1 == 4 || par1 == 3 ? this.theIcon[1] : this.theIcon[1]) : this.blockIcon) : this.blockIcon;
    }

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    
    public BlockGearBox()
    {
        super(Material.rock);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setTickRandomly(true);
    }
    
    public int quantityDropped(Random p_149745_1_)
    {
        return 1;
    }
    
    public int tickRate(World world)
    {
    	return 60;
    }
    
    public static int determineOrientation(World p_150071_0_, int p_150071_1_, int p_150071_2_, int p_150071_3_, EntityLivingBase p_150071_4_)
    {
        if (MathHelper.abs((float)p_150071_4_.posX - (float)p_150071_1_) < 2.0F && MathHelper.abs((float)p_150071_4_.posZ - (float)p_150071_3_) < 2.0F)
        {
            double d0 = p_150071_4_.posY + 1.82D - (double)p_150071_4_.yOffset;

            if (d0 - (double)p_150071_2_ > 2.0D)
            {
                return 2;
            }

            if ((double)p_150071_2_ - d0 > 0.0D)
            {
                return 0;
            }
        }

        int l = MathHelper.floor_double((double)(p_150071_4_.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        return l == 0 ? 4 : (l == 1 ? 10 : (l == 2 ? 6 : (l == 3 ? 8 : 0)));
    }
    
    public void onBlockPlacedBy(World p_149689_1_, int p_149689_2_, int p_149689_3_, int p_149689_4_, EntityLivingBase p_149689_5_, ItemStack p_149689_6_)
    {
        int l = determineOrientation(p_149689_1_, p_149689_2_, p_149689_3_, p_149689_4_, p_149689_5_);
        p_149689_1_.setBlockMetadataWithNotify(p_149689_2_, p_149689_3_, p_149689_4_, l, 2);
    }
    
    public void onNeighborBlockChange(World currentworld, int x, int y, int z, Block neigbor) 
    {
    	
    }

    
    public void updateTick(World currentworld, int x, int y, int z, Random p_149674_5_)
    {
    	currentworld.scheduleBlockUpdate(x, y, z, this, 2);

    	if(!currentworld.isClient){
	    	boolean flag = false;
	    	
	    	Block[] block = new Block[6];
	    	block[0]  = currentworld.getBlock(x, y+1, z);
	    	block[1]  = currentworld.getBlock(x, y-1, z);
	    	block[2]  = currentworld.getBlock(x, y, z+1);
	    	block[3]  = currentworld.getBlock(x, y, z-1);
	    	block[4]  = currentworld.getBlock(x+1, y, z);
	    	block[5]  = currentworld.getBlock(x-1, y, z);
	    	
	    	int meta[] = new int[6];
	    	meta[0]  = currentworld.getBlockMetadata(x, y+1, z);
	    	meta[1]  = currentworld.getBlockMetadata(x, y-1, z);
	    	meta[2]  = currentworld.getBlockMetadata(x, y, z+1);
	    	meta[3]  = currentworld.getBlockMetadata(x, y, z-1);
	    	meta[4]  = currentworld.getBlockMetadata(x+1, y, z);
	    	meta[5]  = currentworld.getBlockMetadata(x-1, y, z);
    	
    	for(int i = 0; i < block.length; i ++)
    	{
    		if((currentworld.getBlockMetadata(x, y, z) & 1) == 0)
    		{
	    		if (block[i] == this && meta[i] == i*2 + 1)
	    			flag = true;
	    		
	    		if(i > 1 && block[i] == Blocks.windmill && y >= 72 && (meta[i] == 5 || meta[i] == 13))
	    			flag = true;
	    		
	    		if(flag) break;
    		}
    	}
		int metanew = currentworld.getBlockMetadata(x, y, z);
    		   	
	    	if(flag && (metanew&1) == 0)
	    	{
	    		currentworld.setBlockMetadataWithNotify(x, y, z, metanew + 1, 2);
	    	}
	    	else if( (metanew & 1) != 0)
	    		currentworld.setBlockMetadataWithNotify(x, y, z, metanew - 1, 2);
	    	else currentworld.setBlockMetadataWithNotify(x, y, z, metanew, 2);

    	}
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
    	System.out.println("Current Block metadata: " + (int)world.getBlockMetadata(x, y, z));
        return false;
    }
    
    
    
    public void onBlockAdded(World currentworld, int x, int y, int z)
    {
    	currentworld.scheduleBlockUpdate(x, y, z, this, tickRate(currentworld));
    }

    /*
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return Item.getItemFromBlock(Blocks.obsidian);
    }*/
    
    public void registerBlockIcons(IIconRegister p_149651_1_)
    { 
        this.theIcon = new IIcon[] {p_149651_1_.registerIcon(this.getTextureName() + "_powered_0"), p_149651_1_.registerIcon(this.getTextureName() + "_powered_1")};
    	this.blockIcon = p_149651_1_.registerIcon(this.getTextureName());
    	this.outputIcon = p_149651_1_.registerIcon(this.getTextureName() + "_output");
    }
}