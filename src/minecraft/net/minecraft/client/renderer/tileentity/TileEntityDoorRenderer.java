package net.minecraft.client.renderer.tileentity;

import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.client.model.ModelDoor;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDoor;
import net.minecraft.util.ResourceLocation;

public class TileEntityDoorRenderer extends TileEntitySpecialRenderer {

    private static final ResourceLocation wood = new ResourceLocation("textures/entity/door.png");
    private static final ResourceLocation iron = new ResourceLocation("textures/entity/door_iron.png");
    
    private final ModelDoor model = new ModelDoor();
		
	public void renderTileEntityAt(TileEntityDoor entity, double x,
			double y, double z, float p8) {
        
		float p = 0.0625F;
        Block block = entity.getBlockType();
        int meta = entity.getBlockMetadata();
        
        boolean isLeft = false;
        boolean isRight = false;
        
        if(entity.getWorldObj().getBlock((int)entity.coordX, (int)entity.coordY + 1, entity.coordZ) == block &&
           entity.getWorldObj().getBlockMetadata(entity.coordX, entity.coordY + 1, entity.coordZ) == 9)
        {
        	isRight = true;
        }
        else
        {
        	isLeft = true;
        }
        
        GL11.glPushMatrix();
        
        GL11.glTranslatef((float)x, (float)y, (float)z + p*13);
        
        
              
        if(isLeft)
        {
        	this.model.box2.showModel = false;
        	
        	if(meta == -1)
        	{
        		GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(0, 0, -p*14);
        	}
        	
        	else if(meta == 3)
        	{
        		GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1*p, 0, 0);
        	}
        	else if (meta == 7)
        	{
        		GL11.glRotatef(0, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(0, 0, p);
        	}
        	else if (meta == 6)
        	{
        		GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-p*3, 0, 14*p);
        	}
        	
        	else if (meta == 2)
        	{
        		GL11.glRotatef(-180F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1+2*p, 0, -3*p);
        	}
        	
        	else if (meta == 0)
        	{
        		GL11.glRotatef(0F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(2*p, 0, -13*p);
        	}
        	
        	else if (meta == 4)
        	{
        		GL11.glRotatef(-90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-13*p, 0, -2*p);
        	}
        	
        	else if (meta == 1)
        	{
        		GL11.glRotatef(270F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1 + 5*p, 0, -1);
        	}
        	
        	else if (meta == 5)
        	{
        		GL11.glRotatef(180F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1, 0, 11*p);
        	}
        	GL11.glScalef(1.0F, 1.0F, 1.0F);
        }
        
        else if(isRight)
        {
        	this.model.box2.showModel = true;
        	this.model.box.showModel = false;
        	
        	if (meta == 1)
        	{
        		GL11.glRotatef(-90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-11*p, 0, 0);
        	}
        	
        	else if (meta == 5)
        	{
        		GL11.glRotatef(0F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(0, 0, -11*p);
        	}
        	
        	if (meta == 0)
        	{
        		GL11.glRotatef(0F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(2*p, 0, 3*p);
        	}
        	
        	else if (meta == 4)
        	{
        		GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-3*p, 0, 2*p);
        	}
        	
        	if (meta == 3)
        	{
        		GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1*p, 0, 1);
        	}
        	
        	else if (meta == 7)
        	{
        		GL11.glRotatef(180F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1, 0, -1*p);
        	}
        	
        	if (meta == 2)
        	{
        		GL11.glRotatef(180F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-14*p, 0, 1-3*p);
        	}
        	
        	else if (meta == 6)
        	{
        		GL11.glRotatef(270F, 0.0F, 1.0F, 0.0F);
        		GL11.glTranslatef(-1+3*p, 0, -1+2*p);
        	}
        }
        
        if(meta == 8 || meta == 9)
        {
        	this.model.box.showModel = false;
        	this.model.box2.showModel = false;
        }
        else if(isLeft)
        {
        	this.model.box.showModel = true;
        }
        else if(isRight)
        {
        	this.model.box2.showModel = true;
        }
        
        if(block == Blocks.wooden_door)
        {
        	this.bindTexture(wood);
        }
        else
        {
        	this.bindTexture(iron);
        }
        
        float f0 = entity.prevAngle + (entity.angle - entity.prevAngle) * p8;
        
        if(isLeft)
        {
        	this.animateLeft(meta, f0);
        }
        
        if(isRight)
        {
        	this.animateRight(meta, f0);
        }
        
        this.model.RenderDoor();
        
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
	}
	
	public void renderTileEntityAt(TileEntity entity, double x, double y, double z, float p_147500_8_) {
		this.renderTileEntityAt((TileEntityDoor)entity, x, y, z, p_147500_8_);
	}
	
	public void animateRight(int meta, float f0)
	{
    	if (meta == 2 || meta == 0 || meta == 1 || meta == 3)
    	{
    		GL11.glRotatef(45F *f0, 0.0F, 1.0F, 0.0F);
    	}
    	
    	else if (meta == 6 || meta == 4 || meta == 5 || meta == 7)
    	{
    		GL11.glRotatef(-45F *f0, 0.0F, 1.0F, 0.0F);
    	}
	}
	
	public void animateLeft(int meta, float f0)
	{
    	if (meta == 2 || meta == 0 || meta == 1 || meta == 3)
    	{
    		GL11.glRotatef(-45F *f0, 0.0F, 1.0F, 0.0F);
    	}
    	
    	else if (meta == 6 || meta == 4 || meta == 5 || meta == 7)
    	{
    		GL11.glRotatef(45F *f0, 0.0F, 1.0F, 0.0F);
    	}
	}
}
