package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelWindow;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityWindow;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntityWindowRenderer extends TileEntitySpecialRenderer {
	
	public ResourceLocation windowTextures = new ResourceLocation("textures/entity/wood.png");
	public ModelWindow model = new ModelWindow();

	public void renderTileEntityAt(TileEntity e, double x,
			double y, double z, float p8) 
	{
		this.renderTileEntityAt((TileEntityWindow)e, x, y, z, p8);
	}
	
	public void renderTileEntityAt(TileEntityWindow e, double x,
			double y, double z, float p8) 
	{
		GL11.glPushMatrix();
		this.bindTexture(windowTextures);
		GL11.glTranslated(x, y, z);
		if(e.blockMetadata == 2 || e.blockMetadata == 4)
		{
			GL11.glTranslatef(0, 0, 1);
			GL11.glRotated(90, 0, 1, 0);
		}
		for(int i = 0; i < model.framePart.length; i ++)
		{
			model.framePart[i].render(0.0625F);
		}
		GL11.glPopMatrix();
	}
}
