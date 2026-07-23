package net.minecraft.item;

import java.util.List;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemArmorStand extends Item {
	
    public ItemArmorStand()
    {
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }
    
    public boolean onItemUse(ItemStack stack, EntityPlayer player, World world, int side, int x, int y, int z, float hitX, float hitY, float hitZ)
    {
    	if (side == 0) return false;
    	
    	else
    	{
    		if(!player.canPlayerEdit(x, y, z, side, stack)) return false;
    		
    		else
    		{
    			boolean flag1 = !world.isAirBlock(x, y+1, z) && !world.getBlock(x, y, z).getMaterial().isReplaceable();
    			
    			if(flag1) return false;
    			
    			else
    			{
                    List<Entity> list = world.getEntitiesWithinAABBExcludingEntity((Entity)null, AxisAlignedBB.getBoundingBox(x, y, z, x + 1.0D, y + 2.0D, z + 1.0D));
                    
                    if (list.size() > 0)
                    {
                        return false;
                    }
                    else if (!world.isClient)
                    {
                    	world.setBlockToAir(x, y, z);
                    	world.setBlockToAir(x, y+1, z);
                    }
    			}
    		}
    	}
		return false;
    }

}
