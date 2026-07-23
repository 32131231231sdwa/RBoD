package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.BlockLectern.TileEntityLectern;
import net.minecraft.client.model.ModelLectern;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntityLecternRenderer extends TileEntitySpecialRenderer
{
	private static final ResourceLocation texture = new ResourceLocation("textures/models/Lectern.png");
	
	private ModelLectern model;
	
	public TileEntityLecternRenderer()
	{
		model = new ModelLectern();
	}
	
	public void renderAModelAt(TileEntityLectern tile, double d, double d1, double d2, float f) 
	{
		int rotation = 0;
		if(tile != null && tile.hasWorldObj())
		{
			rotation = tile.getBlockMetadata();
		}
		this.bindTexture(texture);
		GL11.glPushMatrix();
		GL11.glTranslatef((float)d + 0.5F, (float)d1 + 1.5F, (float)d2 + 0.5F);
		GL11.glScalef(1.0F, -1F, -1F);
		GL11.glRotatef(rotation*90, 0.0F, 1.0F, 0.0F);
		
		model.renderAll();
		GL11.glPopMatrix(); 
	}
	
	public void renderTileEntityAt(TileEntity par1TileEntity, double par2, double par4, double par6, float par8)
	{
		this.renderAModelAt((TileEntityLectern)par1TileEntity, par2, par4, par6, par8);
	}
}