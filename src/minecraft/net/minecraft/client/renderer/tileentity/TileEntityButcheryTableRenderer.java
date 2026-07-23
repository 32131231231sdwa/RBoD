package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelTable;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityButcheryTable;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntityButcheryTableRenderer extends TileEntitySpecialRenderer {
	
	public ResourceLocation texture = new ResourceLocation("textures/entity/iron.png");
	public ModelTable table;
	
	public TileEntityButcheryTableRenderer()
	{
		this.table = new ModelTable();
	}

	public void renderTileEntityAt(TileEntity entity, double x,
			double y, double z, float p_147500_8_) 
	{
		this.renderTileEntityAt((TileEntityButcheryTable)entity, x, y, z, p_147500_8_);
	}
	
	public void renderTileEntityAt(TileEntityButcheryTable entity, double x,
			double y, double z, float p_147500_8_) 
	{
		float P = 0.0625F;
		ItemStack itemtorender = new ItemStack(Items.iron_axe);
		
		EntityItem item = new EntityItem(entity.getWorldObj(), 0D, 0D, 0D);
		TileEntityButcheryTable bt = (TileEntityButcheryTable) entity.getWorldObj().getTileEntity((int)x, (int)y, (int)z);
		
		item.setEntityItemStack(itemtorender);
		item.hoverStart = 0;
		item.setHealth(0);
		
		GL11.glPushMatrix();
		
			this.bindTexture(texture);
			GL11.glTranslated(x, y, z);
			if(entity.getBlockMetadata() != 2 && entity.getBlockMetadata() != 3)
			{
				GL11.glRotatef(90, 0, 1, 0);
				GL11.glTranslatef(-1, 0, 0);
			}
			//1
			GL11.glPushMatrix();
			table.plane1.render(0.0625F);
			
			GL11.glTranslatef(0.0625F, 0, 0.0625F-0.02F);
			GL11.glTranslatef(0, 0.125F, 0);
			GL11.glRotatef(45, 1, 0, 0);
			table.leg[0].render(0.0625F);
			
			GL11.glTranslatef(0.75F, 0, 0F);
			table.leg[1].render(0.0625F);
			GL11.glPopMatrix();
			
			//2
			GL11.glPushMatrix();
			
			GL11.glTranslatef(0.8125F, 0.0F, 0.8125F+0.0625F);
			GL11.glRotatef(-45, 1, 0, 0);
			table.leg[2].render(0.0625F);
			
			GL11.glTranslatef(-0.75F, 0, 0F);
			table.leg[3].render(0.0625F);
			GL11.glPopMatrix();
			
			//3
			GL11.glPushMatrix();
			GL11.glTranslated(-0.5F + P, 0, 0.5F - P);
			table.pole.render(0.0625F);
			GL11.glPopMatrix();
			
			GL11.glTranslatef(0.5F, 1, 0.5F);
			GL11.glRotatef(180, 0, 1, 1);
			GL11.glRotatef(45, 0, 0, 1);
			
			RenderItem.renderInFrame = true;
			RenderManager.instance.func_147940_a(item, 0.0D, 0.0D, 0.075D, 0.0F, 0.0F);
			RenderItem.renderInFrame = false;
			
		GL11.glPopMatrix();
	}
}
