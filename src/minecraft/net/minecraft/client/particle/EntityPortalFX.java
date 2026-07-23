package net.minecraft.client.particle;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;

public class EntityPortalFX extends EntityFX
{
    private float portalParticleScale;
    private double portalPosX;
    private double portalPosY;
    private double portalPosZ;
    
    private Material materialType;
    private static final String __OBFID = "CL_00000921";

    public EntityPortalFX(World p_i46351_1_, double p_i46351_2_, double p_i46351_4_, double p_i46351_6_, double p_i46351_8_, double p_i46351_10_, double p_i46351_12_, Material mat)
    {
        super(p_i46351_1_, p_i46351_2_, p_i46351_4_, p_i46351_6_, p_i46351_8_, p_i46351_10_, p_i46351_12_);
        materialType = mat;
        if(mat == Material.Portal){
	        this.motionX = p_i46351_8_;
	        this.motionY = p_i46351_10_;
	        this.motionZ = p_i46351_12_;
	        this.portalPosX = this.posX = p_i46351_2_;
	        this.portalPosY = this.posY = p_i46351_4_;
	        this.portalPosZ = this.posZ = p_i46351_6_;
	        float var14 = this.rand.nextFloat() * 0.6F + 0.4F;
	        this.portalParticleScale = this.particleScale = this.rand.nextFloat() * 0.2F + 0.5F;
	        this.particleRed = this.particleGreen = this.particleBlue = 1.0F * var14;
	        this.particleGreen *= 0.3F;
	        this.particleRed *= 0.9F;
	        this.particleMaxAge = (int)(Math.random() * 10.0D) + 40;
	        this.noClip = true;
	        this.setParticleTextureIndex((int)(Math.random() * 8.0D));
        }
        else
        	{
        	this.setParticleTextureIndex(179 - rand.nextInt(4));
            this.particleRed = 1.0F;
            this.particleGreen = 1.0F;
            this.particleBlue = 1.0F;
            this.setSize(0.04F, 0.04F);
            this.particleScale = this.rand.nextFloat() * 0.6F + 0.5F;
            this.particleScale *= 2.0F;
            this.motionX = p_i46351_8_ * 0.20000000298023224D + (double)((float)(Math.random() * 2.0D - 1.0D) * 0.02F);
            this.motionY = p_i46351_10_ * 0.20000000298023224D + (double)((float)(Math.random() * 2.0D - 1.0D) * 0.02F);
            this.motionZ = p_i46351_12_ * 0.20000000298023224D + (double)((float)(Math.random() * 2.0D - 1.0D) * 0.02F);
            this.particleMaxAge = (int)(128.0D / (Math.random() * 0.8D + 0.2D));
            this.noClip = false;
        	}
    }

    public void renderParticle(Tessellator p_70539_1_, float p_70539_2_, float p_70539_3_, float p_70539_4_, float p_70539_5_, float p_70539_6_, float p_70539_7_)
    {
    	if(this.materialType == Material.Portal){
        float var8 = ((float)this.particleAge + p_70539_2_) / (float)this.particleMaxAge;
        var8 = 1.0F - var8;
        var8 *= var8;
        var8 = 1.0F - var8;
        this.particleScale = this.portalParticleScale * var8;
    	}
        super.renderParticle(p_70539_1_, p_70539_2_, p_70539_3_, p_70539_4_, p_70539_5_, p_70539_6_, p_70539_7_);
    }

    public int getBrightnessForRender(float p_70070_1_)
    {
        int var2 = super.getBrightnessForRender(p_70070_1_);
        float var3 = (float)this.particleAge / (float)this.particleMaxAge;
        var3 *= var3;
        var3 *= var3;
        int var4 = var2 & 255;
        int var5 = var2 >> 16 & 255;
        var5 += (int)(var3 * 15.0F * 16.0F);

        if (var5 > 240)
        {
            var5 = 240;
        }

        return var4 | var5 << 16;
    }

    /**
     * Gets how bright this entity is.
     */
    public float getBrightness(float p_70013_1_)
    {
        float var2 = super.getBrightness(p_70013_1_);
        float var3 = (float)this.particleAge / (float)this.particleMaxAge;
        var3 = var3 * var3 * var3 * var3;
        return var2 * (1.0F - var3) + var3;
    }

    /**
     * Called to update the entity's position/logic.
     */
    public void onUpdate()
    {
    	if(this.materialType == Material.Portal){
	        this.prevPosX = this.posX;
	        this.prevPosY = this.posY;
	        this.prevPosZ = this.posZ;
	        float var1 = (float)this.particleAge / (float)this.particleMaxAge;
	        float var2 = var1;
	        var1 = -var1 + var1 * var1 * 2.0F;
	        var1 = 1.0F - var1;
	        this.posX = this.portalPosX + this.motionX * (double)var1;
	        this.posY = this.portalPosY + this.motionY * (double)var1 + (double)(1.0F - var2);
	        this.posZ = this.portalPosZ + this.motionZ * (double)var1;
	
	        if (this.particleAge++ >= this.particleMaxAge)
	        {
	            this.setDead();
	        }
    	}
    	
    	else
    	{
            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            this.motionY -= 0.002D;
            this.motionZ -= Math.random()*0.001D;
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.8500000238418579D;
            this.motionY *= 0.8500000238418579D;
            this.motionZ *= 0.8500000238418579D;


            if (this.particleMaxAge-- <= 0)
            {
                this.setDead();
            }
    	}
    }
}
