package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPopping;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityPopping;

import org.lwjgl.opengl.GL11;

public class TileEntityPoppingRenderer extends TileEntitySpecialRenderer 
{
	private final RenderBlocks renderBlocks = new RenderBlocks();
	
	public void renderTileEntityAt(TileEntity entity, double x,
			double y, double z, float anim) {
		this.renderTileEntityAt((TileEntityPopping)entity, x, y, z, anim);
	}
	
	public void renderTileEntityAt(TileEntityPopping entity, double x, double y, double z, float anim) 
	{
		float p = 0.0625F;
        Block block = entity.getBlockType();
        BlockPopping bp = (BlockPopping)block;
        int meta = entity.getBlockMetadata();
        
        float var3 = 0.0625F;
        float var4 = 1.0F;
        float var5 = var4 / 2.0F;
        
        float f1 = entity.getWorldObj().getLightBrightness(entity.coordX, entity.coordY, entity.coordZ) + 1.5F;
        this.bindTexture(TextureMap.locationBlocksTexture);
        if(bp.getBlockType().getRenderType() != 1)
        {
        	f1 = 1.25F;
        }
        
        float f0 = entity.prevScale + (entity.prevScale - entity.prevScale) * anim;
        GL11.glEnable(GL11.GL_CULL_FACE);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x+0.5F, (float)y + 0.5F -f0/4, (float)z+0.5F);
        GL11.glScalef(1.0F, 1-f0/2, 1.0F);
        this.renderBlocks.renderBlockAsItem(bp.getBlockType(), 1, f1);
        GL11.glPopMatrix();
        GL11.glDisable(GL11.GL_CULL_FACE);
	}

}
