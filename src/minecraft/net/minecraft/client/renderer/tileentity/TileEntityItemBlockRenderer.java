package net.minecraft.client.renderer.tileentity;

import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.block.BlockItem;
import net.minecraft.block.BlockItem.TileEntityItemBlock;
import net.minecraft.client.model.ModelBlockItem;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class TileEntityItemBlockRenderer extends TileEntitySpecialRenderer {

	private ResourceLocation texture;
    private ModelBlockItem model = new ModelBlockItem();
	
	public void renderTileEntityAt(TileEntity entity, double x, double y, double z, float anim) 
	{
		this.renderTileEntityAt((TileEntityItemBlock)entity, x, y, z);
	}
	
	public void renderTileEntityAt(TileEntityItemBlock entity, double x, double y, double z)
	{

	}

}
