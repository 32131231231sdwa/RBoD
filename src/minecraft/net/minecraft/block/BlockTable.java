package net.minecraft.block;

import net.minecraft.block.material.Material;

public class BlockTable extends Block {

	public BlockTable(Material isHard) 
	{
		super(isHard);
	}
	
	public boolean isOpaqueCube()
	{
		return false;
	}
	
    
    public int getRenderType()
    {
    	return 45;
    }
	
}
