package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockObsidian extends BlockStone
{
    private IIcon field_150158_M;
    private IIcon field_150159_N;
    private IIcon field_150160_O;
    private boolean isLit;
    public int fuel = 0;
    private int prevMeta = -1;
    
	protected BlockObsidian(boolean var1) {
		super();
		this.setTickRandomly(true);
		this.isLit = var1;
	}
	
    public IIcon getIcon(int p_149691_1_, int p_149691_2_)
    {
    	if(this==Blocks.hibachi)
        return p_149691_1_ == 1 ? this.field_150159_N : p_149691_1_ == 0 ? this.field_150160_O : this.blockIcon;
    	else return this.blockIcon;
    }
    
    public void onBlockAdded(World world, int x, int y, int z)
    {
    	if(this==Blocks.hibachi){
    		
	        if (!world.isClient)
	        {
	            if (!world.isBlockIndirectlyGettingPowered(x, y, z) )
	            {
	            	world.setBlockMetadataWithNotify(x, y, z, 0, 2 );
	                world.scheduleBlockUpdate(x, y, z, this, 4);
	                if(world.getBlock(x, y+1, z) == Blocks.fire)
	                world.setBlock(x, y+1, z, Blocks.air, 0, 2);
	            }
	            else if (world.isBlockIndirectlyGettingPowered(x, y, z) && world.isAirBlock(x, y+1, z))
	            {
	            	world.setBlockMetadataWithNotify(x, y, z, 1, 2 );
	                world.setBlock(x, y+1, z, Blocks.fire, 0, 2);
	                world.playSoundEffect(x+0.5D, y, z+0.5D, "block.ignite", 0.5F, 1.0F);
	            }
	        }
    	}
    }
    
    public void onNeighborBlockChange(World world, int x, int y, int z, Block p_149695_5_)
    {
    	int meta = world.getBlockMetadata(x, y, z);
    	
        if (!world.isClient && this==Blocks.hibachi)
        {
            if (!world.isBlockIndirectlyGettingPowered(x, y, z))
            {
                world.scheduleBlockUpdate(x, y, z, this, 4);
                if(world.getBlock(x, y+1, z) == Blocks.fire)
                {
                	world.setBlock(x, y+1, z, Blocks.air, 0, 2);
                	world.setBlockMetadataWithNotify(x, y, z, 0, 2 );
                }
            }
            else if (world.isBlockIndirectlyGettingPowered(x, y, z))
            {
            	if(world.isAirBlock(x, y+1, z))
            	{
            		world.setBlock(x, y+1, z, Blocks.fire, 0, 2);
            		world.setBlockMetadataWithNotify(x, y, z, 1, 2 );
            	}
            }
            
            meta = world.getBlockMetadata(x, y, z);
        	
        	if(meta != this.prevMeta)
        	{
        		if(meta == 1 && prevMeta != -1)
        		{
        			world.playSoundEffect(x+0.5D, y, z+0.5D, "block.ignite", 1.0F, 1.0F);
        		}
        		
        		prevMeta = meta;
        	}
        }
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
    	BlockObsidian block = (BlockObsidian)world.getBlock(x, y, z);
		if(p_149727_5_.inventory.getCurrentItem()!= null)
		{
			if(p_149727_5_.inventory.getCurrentItem().getItem() == Items.coal)
			{
				block.fuel+=1000;
				if(block.fuel > 16000)
					block.fuel = 16000;
				if(block.fuel!=16000)
				{
				p_149727_5_.inventory.getCurrentItem().stackSize--;
				world.spawnParticle("plus", x+0.5D, y+0.5D, z+0.5D, 0.0D, 0.5D, 0.0D);
				}
			}
			return super.onBlockActivated(world, x, y, z, p_149727_5_, p_149727_6_, p_149727_7_, p_149727_8_, p_149727_9_);
		}
		else return super.onBlockActivated(world, x, y, z, p_149727_5_, p_149727_6_, p_149727_7_, p_149727_8_, p_149727_9_);
	}
    
    public void updateTick(World world, int x, int y, int z, Random rand)
    {
        if (!world.isClient && this==Blocks.hibachi)
        {
	        if (world.isBlockIndirectlyGettingPowered(x, y, z) && world.isAirBlock(x, y+1, z))
	        {
	            world.setBlock(x, y+1, z, Blocks.fire, 0, 2);
	        }
	        else if(!world.isBlockIndirectlyGettingPowered(x, y, z) && world.getBlock(x, y+1, z) == Blocks.fire)
	        {
	        	world.setBlock(x, y+1, z, Blocks.air, 0, 2);
	        }
        }
        
        else if(!world.isClient)
        	if(world.getBlock(x, y-1, z) == Blocks.lava && this == Blocks.obsidian)
        	{
        		if(rand.nextInt(6) == 0)
        			world.setBlock(x, y, z, Blocks.obsidian_molten, 0, 2);
        		super.updateTick(world, x, y, z, rand);
        	}
    }
    
    public void onEntityWalking(World p_149724_1_, int p_149724_2_, int p_149724_3_, int p_149724_4_, Entity p_149724_5_) 
    {
    	if(this == Blocks.obsidian_molten)
    	{
    		p_149724_5_.attackEntityFrom(DamageSource.onFire, 1.0F);
    		onEntityCollidedWithBlock( p_149724_1_,  p_149724_2_,  p_149724_3_+1,  p_149724_4_,  p_149724_5_);
    	}
    }
    
    public void onEntityCollidedWithBlock(World p_149670_1_, int p_149670_2_, int p_149670_3_, int p_149670_4_, Entity p_149670_5_) {
    	p_149670_5_.attackEntityFrom(DamageSource.onFire, 1.0F);
    }
    
    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
    	if(this==Blocks.hibachi){
        this.blockIcon = p_149651_1_.registerIcon(this.getTextureName() + "_side");
        this.field_150159_N = p_149651_1_.registerIcon(this.getTextureName() + "_top");
        this.field_150160_O = p_149651_1_.registerIcon(this.getTextureName() + "_bottom");
    }
    	else
            this.blockIcon = p_149651_1_.registerIcon(this.getTextureName());
    	}
    
    private static final String __OBFID = "CL_00000279";

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random p_149745_1_)
    {
        return 1;
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
    	if(this==Blocks.hibachi) return Item.getItemFromBlock(Blocks.hibachi);
    	else return Item.getItemFromBlock(Blocks.obsidian);
    }

    public MapColor getMapColor(int p_149728_1_)
    {
        return MapColor.field_151654_J;
    }
    
    
}
