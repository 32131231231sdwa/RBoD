package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelMillingStone;
import net.minecraft.client.model.ModelSawmill;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntityMillingStoneRenderer extends TileEntitySpecialRenderer {
	
	public ResourceLocation texture = new ResourceLocation("textures/entity/millingstone.png");
	public ResourceLocation planks = new ResourceLocation("textures/entity/planks.png");
	public ResourceLocation iron = new ResourceLocation("textures/entity/iron.png");
	public ResourceLocation sawmill = new ResourceLocation("textures/entity/sawmill.png");
	public ModelMillingStone modelMS;
	public ModelSawmill modelSM;
	
	public TileEntityMillingStoneRenderer()
	{
		this.modelMS = new ModelMillingStone();
		this.modelSM = new ModelSawmill();
	}

	public void renderTileEntityAt(TileEntity e, double x,
			double y, double z, float p8) 
	{
		this.renderAt((TileEntityFurnace)e, x, y, z, p8);
	}
	
	public void renderAt(TileEntityFurnace millstone, double x, double y, double z, float p8)
	{
		float P = 0.0625F;
		
		long time = System.currentTimeMillis() % 40000L;
		
		if(millstone.burnTime == 0)
		{
			time = 0;
		}
		
		if(millstone.getFurnaceType() == 2)
		{
			this.bindTexture(texture);
			GL11.glPushMatrix();
			GL11.glTranslated(x, y, z);
			this.modelMS.block1.render(0.0625F);
			this.modelMS.block2.setRotationPoint(-8, 0, -8);
			GL11.glTranslated(0.5, 0, 0.5);
			GL11.glRotatef(time * 0.01F * 3.6F, 0, 1, 0);
			this.modelMS.block2.render(0.0625F);
			GL11.glPopMatrix();
		}
		
		if(millstone.getFurnaceType() == 3)
		{		
			this.bindTexture(planks);
			GL11.glPushMatrix();
			GL11.glTranslated(x, y, z);
			this.modelSM.box[0].render(0.0625F);
			this.modelSM.box[1].render(0.0625F);
			this.modelSM.box[2].render(0.0625F);
			this.bindTexture(iron);
			this.modelSM.pole.render(0.0625F);
			this.bindTexture(sawmill);
			GL11.glTranslatef(-0.025F, 0, 0);
			
			this.modelSM.gear1.render(0.0625F);
			GL11.glTranslatef(0.05F, 0, 0);
			this.modelSM.gear2.render(0.0625F);
			GL11.glTranslatef(-0.025F, 0, 0);
			this.modelSM.saw.setRotationPoint(0, 0, 0);
			GL11.glTranslatef(8*P, 17*P, 8*P);
			GL11.glRotatef(time * 0.2F * 3.6F, 1, 0, 0);
			this.modelSM.saw.render(0.0625F);
			GL11.glPopMatrix();
		}
	}
}
