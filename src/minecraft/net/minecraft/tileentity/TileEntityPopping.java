package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPopping;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;

public class TileEntityPopping extends TileEntity
{
    public boolean reverse = false;
    public float Scale = 2.0F;
    public float prevScale = 0.0F;
    
    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        super.writeToNBT(p_145841_1_);
        p_145841_1_.setFloat("Scale", this.Scale);

    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        super.readFromNBT(p_145839_1_);

            this.Scale = p_145839_1_.getFloat("Scale");
    }
    
    public void updateEntity()
    {
        super.updateEntity();
        float f1;
        f1 = 0.8F;
        
        this.prevScale = this.Scale;

        if (this.Scale < -1.0F && !reverse)
        {
            this.reverse = true;
        }
        if(Scale > -1.0F && !reverse)
        {
        	Scale-=f1;
        }
        else if(reverse)
        {
        	if(Scale > 0)
        		Scale = 0;
        		
        	if(Scale < 0)
        	{
        		Scale+=f1;
        	}
        }
        if(Scale == 0)
        {
        	Block block = getWorldObj().getBlock(coordX, coordY, coordZ);
        	if (block instanceof BlockPopping)
        	{
        		BlockPopping mushroom = (BlockPopping) block;
        		int meta = mushroom.getBlockType() == Blocks.tallgrass ? 1 : 0;
            	this.getWorldObj().setBlock(coordX, coordY, coordZ, mushroom.getBlockType(), meta ,2);
        	}
        }
    }
}
