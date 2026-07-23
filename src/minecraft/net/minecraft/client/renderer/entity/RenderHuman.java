package net.minecraft.client.renderer.entity;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityHuman;
import net.minecraft.util.ResourceLocation;

public class RenderHuman extends RenderLiving {
	
	private static final ResourceLocation steveTextures = new ResourceLocation("textures/entity/human.png");
    protected ModelBiped humanModel;
	
    public RenderHuman() 
    {
        super(new ModelBiped(0.0F), 0.5F);
        this.humanModel = (ModelBiped)this.mainModel;
	}

    protected int shouldRenderPass(EntityHuman p_77032_1_, int p_77032_2_, float p_77032_3_)
    {
        return -1;
    }
    
    public void doRender(EntityHuman p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_)
    {
        super.doRender((EntityLiving)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void renderEquippedItems(EntityHuman p_77029_1_, float p_77029_2_)
    {
        super.renderEquippedItems(p_77029_1_, p_77029_2_);
    }
    
    protected void preRenderCallback(EntityHuman p_77041_1_, float p_77041_2_)
    {
        float var3 = 0.9375F;
        this.shadowSize = 0.5F;
        GL11.glScalef(var3, var3, var3);
    }
    
    public void doRender(EntityLiving p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_)
    {
        this.doRender((EntityHuman)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
	
	public ResourceLocation getEntityTexture(EntityHuman p_110775_1_) 
	{
		return steveTextures;
	}
	
    protected int shouldRenderPass(EntityLivingBase p_77032_1_, int p_77032_2_, float p_77032_3_)
    {
        return this.shouldRenderPass((EntityHuman)p_77032_1_, p_77032_2_, p_77032_3_);
    }
	
    protected void renderEquippedItems(EntityLivingBase p_77029_1_, float p_77029_2_)
    {
        this.renderEquippedItems((EntityHuman)p_77029_1_, p_77029_2_);
    }
    
    public void doRender(EntityLivingBase p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_)
    {
        this.doRender((EntityHuman)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(Entity p_110775_1_)
    {
        return this.getEntityTexture((EntityHuman)p_110775_1_);
    }
    
    public void doRender(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_)
    {
        this.doRender((EntityHuman)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
