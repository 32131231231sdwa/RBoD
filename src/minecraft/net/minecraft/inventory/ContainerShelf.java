package net.minecraft.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityShelf;

public class ContainerShelf extends Container {

    private TileEntityShelf shelf;
    
    public ContainerShelf(IInventory inventory, TileEntityShelf shelf)
    {
    	this.shelf = shelf;
    }
	@Override
	public boolean canInteractWith(EntityPlayer p_75145_1_) {
		// TODO Auto-generated method stub
		return false;
	}
	

}
