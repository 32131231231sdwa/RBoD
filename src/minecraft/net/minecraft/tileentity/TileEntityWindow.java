package net.minecraft.tileentity;

public class TileEntityWindow extends TileEntity 
{
	public int windowMeta = this.blockMetadata;
	
	public void setWindowMeta(int i1)
	{
		this.windowMeta = i1;
		blockMetadata = i1;
	}
}
