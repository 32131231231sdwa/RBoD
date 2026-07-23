package net.minecraft.block;

import java.util.Random;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockWindmill extends BlockSign {

	public BlockWindmill(Class p_i45426_1_, boolean p_i45426_2_) 
	{
		super(p_i45426_1_, p_i45426_2_);
        this.setTickRandomly(true);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
	}
	
    public int TickRate(World p_149738_1_)
    {
    	return 10;
    }
    
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase p_149689_5_, ItemStack p_149689_6_)
    {
        int l = MathHelper.floor_double((double)(p_149689_5_.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        byte b0 = 0;
	        if (l == 0 || l == 2)
	        {
	            b0 = 4;
	        }
	
	        if (l == 1 || l == 3)
	        {
	            b0 = 12;
	        }
	        
	        world.setBlockMetadataWithNotify(x, y, z, b0, 3);
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
    	System.out.println("Current Block metadata: " + (int)world.getBlockMetadata(x, y, z));
    	ItemStack stack = p_149727_5_.getCurrentEquippedItem();
    	if(stack!=null)
    	{
    		if (stack.getItem() == Items.windmill_detail)
    		{
    			TileEntitySign sign = (TileEntitySign) world.getTileEntity(x, y, z);
    			if(sign!=null)
    			{
    				if(sign.progressLvl < 9)
    				{
	    				sign.progressLvl++;
	    				stack.stackSize--;
    				}
    			}
    		}
    	}
        return false;
    }
    
    public void updateTick(World world, int x, int y, int z, Random p_149674_5_)
    {
    	world.scheduleBlockUpdate(x, y, z, this, tickRate(world));
		TileEntitySign sign = (TileEntitySign) world.getTileEntity(x, y, z);
	    int meta = world.getBlockMetadata(x, y, z);
	    	
	    if(sign.progressLvl >= 9)
	    {
	    	if(meta == 4 || meta == 12)
	    	{
		    	if(y >= 72 && !world.isRaining() && !world.provider.hasNoSky && world.canBlockSeeTheSky(x, y, z) 
		    			&& !world.canLightningStrikeAt(x, y, z))
		    	{
		    		world.setBlockMetadataWithNotify(x, y, z, meta + 1, 3);
		    	}
	    	}
		    else if(meta == 5 || meta == 13)
		    {
		    	if(world.isRaining() || y < 72)
		    	{
	    			world.setBlockMetadataWithNotify(x, y, z, meta - 1, 3);
		    	}
		    }
	    }
        super.updateTick(world, x, y, z, p_149674_5_);
    }
    
    public void onBlockAdded(World currentworld, int x, int y, int z)
    {
    	currentworld.scheduleBlockUpdate(x, y, z, this, tickRate(currentworld));
    }
}
