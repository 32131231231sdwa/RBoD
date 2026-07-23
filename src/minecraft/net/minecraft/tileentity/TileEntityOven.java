package net.minecraft.tileentity;

import net.minecraft.init.Blocks;

public class TileEntityOven extends TileEntityFurnace 
{
    public String getInventoryName()
    {
    	if(this.blockType == Blocks.millingstone)
    	{
    		return "Milling Stone";
    	}
    	
        return "Brick Oven";
    }
    
    private boolean canSmelt()
    {
    	return false;
    }
}
