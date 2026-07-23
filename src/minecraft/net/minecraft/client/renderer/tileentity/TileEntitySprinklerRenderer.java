package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelSprinkler;
import net.minecraft.client.model.ModelTable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySprinkler;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntitySprinklerRenderer extends TileEntitySpecialRenderer {
	
	public ResourceLocation texture = new ResourceLocation("textures/entity/iron.png");
	public ModelSprinkler mainModel;
	
	public TileEntitySprinklerRenderer()
	{
		this.mainModel = new ModelSprinkler();
	}

	public void renderTileEntityAt(TileEntity entity, double x,
			double y, double z, float p_147500_8_) 
	{
		this.renderTileEntityAt((TileEntitySprinkler)entity, x, y, z, p_147500_8_);
	}
	
	public void renderTileEntityAt(TileEntitySprinkler entity, double x,
			double y, double z, float p_147500_8_) 
	{
		float P = 0.0625F;
		//1
		GL11.glPushMatrix();
			this.bindTexture(texture);
			GL11.glTranslated(x, y, z);
			mainModel.base.render(P);
		
			GL11.glPushMatrix();
				GL11.glTranslatef(0.5F, 0, 0.5F);
				GL11.glRotatef(entity.angle, 0, 1, 0);
				GL11.glTranslatef(-0.5F, 0, -0.5F);
				mainModel.box[0].render(P);
			
				GL11.glPushMatrix();
				GL11.glTranslatef(0, 4*P, 6*P);
				GL11.glRotatef(-45, 1, 0, 0);
				mainModel.box[1].render(P);
				GL11.glPopMatrix();
			
				GL11.glPushMatrix();
				GL11.glTranslatef(0, 17*P, -3*P);
				GL11.glRotatef(45, 1, 0, 0);
				mainModel.box[2].render(P);
				GL11.glPopMatrix();
			
			GL11.glPopMatrix();
		
		GL11.glPopMatrix();
	}

}
