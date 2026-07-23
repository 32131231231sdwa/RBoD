package net.minecraft.tileentity;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;

public class TileEntityLever extends TileEntity {
	
    private int prevMetadata = -1;
    
    public float angle = 0.0F;
    
    public void updateEntity()
    {
        super.updateEntity();

        int meta = this.getBlockMetadata();
        
        if(this.prevMetadata == -1)
        {
        	angle = 0.6F;
        	this.prevMetadata = meta;
        }
        
        if(meta != prevMetadata)
        {
        	prevMetadata = meta;
        	this.angle = 1.0F;
        }  
        
        if(angle > 0.6F)
        {
        	angle-=0.05F;
        }
    }
}
