package net.minecraft.tileentity;

public class TileEntityTrapDoor extends TileEntity 
{
    private int prevMetadata = -1;
    
    public float angle = 2.0F;
    public float prevAngle;
    
    public void updateEntity()
    {
        super.updateEntity();
        int meta = this.getBlockMetadata();
        float f1;
        f1 = 0.4F;
        
        if(this.prevMetadata == -1)
        {
        	angle = 2.0F;
        	this.prevMetadata = meta;
        }
        if(meta != prevMetadata)
        {
        	this.angle = 0.0F;
        }  
        this.prevAngle = this.angle;
    	prevMetadata = meta;
        if (this.angle > 2.0F)
        {
            this.angle = 2.0F;
        }
        
        if(angle < 2.0F)
        {
        	angle+=f1;
        }
    }
}
