package net.minecraft.client.renderer.tileentity;


import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.client.model.ModelDoor;
import net.minecraft.client.model.ModelTrapDoor;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityTrapDoor;
import net.minecraft.util.ResourceLocation;

public class TileEntityTrapDoorRenderer extends TileEntitySpecialRenderer 
{
	private static final ResourceLocation wood = new ResourceLocation("textures/entity/trapdoor_wood.png");
	private static final ResourceLocation iron = new ResourceLocation("textures/entity/trapdoor_iron.png");

    private final ModelTrapDoor model = new ModelTrapDoor();
		
	public void renderTileEntityAt(TileEntityTrapDoor entity, double x, double y, double z, float p8) {
        
		float p = 0.0625F;
        Block block = entity.getBlockType();
        int meta = entity.getBlockMetadata();
        
        boolean isLower = false;
        boolean isUpper = false;
        
        if(meta > 7)
        {
        	isUpper = true;
        }
        else
        {
        	isLower = true;
        }
        
        GL11.glPushMatrix();
        
        GL11.glTranslatef((float)x, (float)y + p*2, (float)z);

        
        if(isUpper)
        {
        	GL11.glTranslatef(0, 1-p*4, 0);
        }
        
        if(isLower)
        {
        	if(meta == 1)
        	{
        		GL11.glRotatef(-90, 1, 0, 0);
        	}
        	if(meta == 5)
        	{
        		GL11.glRotatef(0, 1, 0, 0);
        	}
        	if(meta == 2)
        	{
        		GL11.glRotatef(-90, 1, 0, 0);
        		GL11.glRotatef(-90, 0, 0, 1);
        		GL11.glTranslatef(0, 1, 0);
        	}
        	if(meta == 6)
        	{
        		GL11.glRotatef(-90, 0, 1, 0);
        		GL11.glTranslatef(0, 0, -1);
        	}
        	if(meta == 0)
        	{
        		GL11.glRotatef(90, 1, 0, 0);
        		GL11.glRotatef(180, 0, 1, 0);
        		GL11.glTranslatef(-1, 1, 0);
        	}
        	if(meta == 4)
        	{
        		GL11.glRotatef(180, 0, 1, 0);
        		GL11.glTranslatef(-1, 0, -1);
        	}
        	if(meta == 3)
        	{
        		GL11.glRotatef(90, 0, 1, 0);
        		GL11.glRotatef(270, 1, 0, 0);
        		GL11.glTranslatef(-1, 0, 0);
        	}
        	if(meta == 7)
        	{
        		GL11.glRotatef(90, 0, 1, 0);
        		GL11.glTranslatef(-1, 0, 0);
        	}
        }
        
        if(isUpper)
        {
        	if(meta == 13)
        	{
        		GL11.glRotatef(0, 1, 0, 0);
        	}
        	else if (meta == 9)
        	{
        		GL11.glRotatef(90, 1, 0, 0);
        	}
        	else if (meta == 10)
        	{
        		GL11.glRotatef(270, 0, 1, 0);
        		GL11.glRotatef(90, 1, 0, 0);
        		GL11.glTranslatef(0,-1,0);
        	}
        	else if (meta == 14)
        	{
        		GL11.glRotatef(270, 0, 1, 0);
        		GL11.glTranslatef(0,0,-1);
        	}
        	else if (meta == 8)
        	{
        		GL11.glRotatef(180, 0, 1, 0);
        		GL11.glRotatef(90, 1, 0, 0);
        		GL11.glTranslatef(-1,0,0);
        		GL11.glTranslatef(0,-1,0);
        	}
        	else if (meta == 12)
        	{
        		GL11.glRotatef(180, 0, 1, 0);
        		GL11.glTranslatef(-1,0,0);
        		GL11.glTranslatef(0,0,-1);
        	}
        	else if (meta == 11)
        	{
        		GL11.glRotatef(-270, 0, 1, 0);
        		GL11.glRotatef(90, 1, 0, 0);
        		GL11.glTranslatef(-1,0,0);
        		GL11.glTranslatef(0,0,0);
        	}
        	else if (meta == 15)
        	{
        		GL11.glRotatef(-270, 0, 1, 0);
        		GL11.glTranslatef(-1,0,0);
        		GL11.glTranslatef(0,0,0);
        	}
        }
        
        GL11.glRotatef(0, 1, 0, 0);
              
        if(isLower)
        {
        	this.model.box1.showModel = true;
        	this.model.box2.showModel = false;
        }
        
        else if(isUpper)
        {
        	this.model.box2.showModel = true;
        	this.model.box1.showModel = false;
        }
              
        if(block == Blocks.trapdoor)
        {
        	this.bindTexture(wood);
        }
        else
        {
        	this.bindTexture(iron);
        }
        
        float f0 = entity.prevAngle + (entity.angle - entity.prevAngle) * p8;

        if(isLower)
        {
        	this.animateLower(meta, f0);
        }
        
        if(isUpper)
        {
        	this.animateUpper(meta, f0);
        }
        
        this.model.RenderDoor();
        
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
	}
	
	public void renderTileEntityAt(TileEntity entity, double x, double y, double z, float p_147500_8_) 
	{
		this.renderTileEntityAt((TileEntityTrapDoor)entity, x, y, z, p_147500_8_);
	}
	
	public void animateUpper(int meta, float f0)
	{
		float p = 0.0625F;
		if(meta == 9 || meta == 10 || meta == 8 || meta == 11)
		{
			GL11.glRotatef(-45*f0, 1, 0, 0);
		}
		else if (meta == 13 || meta == 14 || meta == 12 || meta == 15)
		{
			GL11.glRotatef(45*f0, 1, 0, 0);
		}
	}
	
	public void animateLower(int meta, float f0)
	{
		float p = 0.0625F;
		if(meta == 0 || meta == 1 || meta == 2 || meta == 3)
		{
			GL11.glRotatef(45*f0, 1, 0, 0);
		}
		else if (meta == 4 || meta == 5 || meta == 6 || meta == 7)
		{
			GL11.glRotatef(-45*f0, 1, 0, 0);
		}
	}
}
