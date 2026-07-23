package net.minecraft.client.renderer.tileentity;

import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.model.ModelLever;
import net.minecraft.client.model.ModelSign;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityLever;
import net.minecraft.util.ResourceLocation;

public class TileEntityLeverRenderer extends TileEntitySpecialRenderer {

    private static final ResourceLocation texture = new ResourceLocation("textures/entity/boat");
    private final ModelLever model = new ModelLever();

	public void renderTileEntityAt(TileEntityLever p_147500_1_, double p_147500_2_,
			double p_147500_4_, double p_147500_6_, float p_147500_8_) 
	{
        float p = 0.0625F;
        Block block = p_147500_1_.getBlockType();
        int meta = p_147500_1_.getBlockMetadata();
        
        GL11.glPushMatrix();
        
        if(meta == 5 || meta == 13)
        {
        	GL11.glTranslatef((float)p_147500_2_, (float)p_147500_4_ + 0.5F - p, (float)p_147500_6_ + 4*p);
        }
        else if (meta == 6 || meta == 14)
        {
        	GL11.glTranslatef((float)p_147500_2_ + 4*p, (float)p_147500_4_ + 0.5F - p, (float)p_147500_6_ + 1);
        	GL11.glRotatef(90F, 0.0F, 1.0F, 0.0F);
        }
        else
        {
        	GL11.glTranslatef((float)p_147500_2_, (float)p_147500_4_, (float)p_147500_6_);
        }
        
        GL11.glRotatef(90F, 1.0F, 0.0F, 0.0F);
        
        this.model.leverBase.showModel = true;
        this.model.leverStick.showModel = true;
        this.bindTexture(texture);
        
        float f0 = p_147500_1_.angle;

        
        if(meta - 8 < 0)
        {
        	model.leverStick.rotateAngleX = (float)(-f0 * Math.PI * 1.5F + 2F);
        }
        else
        {
        	model.leverStick.rotateAngleX = (float) (f0 * Math.PI * 1.5F + 1F);
        }
        
        model.leverStick.offsetX = p* 7;
        model.leverStick.offsetY = p* 3;
        model.leverStick.offsetZ = p* 6;
        
        this.model.renderAll();
        
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
	}
	
    public void renderTileEntityAt(TileEntity p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_)
    {
        this.renderTileEntityAt((TileEntityLever)p_147500_1_, p_147500_2_, p_147500_4_, p_147500_6_, p_147500_8_);
    }

}
