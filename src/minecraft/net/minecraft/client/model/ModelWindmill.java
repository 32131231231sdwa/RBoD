package net.minecraft.client.model;

import net.minecraft.entity.EntityLivingBase;

public class ModelWindmill extends ModelBase
{
 
    public ModelRenderer WMpole = new ModelRenderer(this, 32, 0).setTextureSize(128, 128);
    public ModelRenderer WMbase = new ModelRenderer(this, 0, 0).setTextureSize(128, 128);
    public ModelRenderer WMWingPole1 = new ModelRenderer(this, 0, 32).setTextureSize(128, 128);
    public ModelRenderer WMWingPole2 = new ModelRenderer(this, 0, 32).setTextureSize(128, 128);
    public ModelRenderer WMWing1 = new ModelRenderer(this, 32, 32).setTextureSize(128, 128);
    public ModelRenderer WMWing2 = new ModelRenderer(this, 43, 32).setTextureSize(128, 128);
    public ModelRenderer WMWingPole3 = new ModelRenderer(this, 16, 80).setTextureSize(128, 128);
    public ModelRenderer WMWingPole4 = new ModelRenderer(this, 16, 80).setTextureSize(128, 128);
    public ModelRenderer WMWing3 = new ModelRenderer(this, 16, 112).setTextureSize(128, 128);
    public ModelRenderer WMWing4 = new ModelRenderer(this, 16, 96).setTextureSize(128, 128);
    
    public ModelRenderer Mechanism = new ModelRenderer(this, 0, 0).setTextureSize(64, 32);
    private static final String __OBFID = "CL_00000854";

    public ModelWindmill()
    {
        this.WMpole.addBox(-3.0F, -3.0F, 0.0F, 6, 6, 16);
        this.WMbase.addBox(-4.0F, -4.0F, 6.0F, 8, 8, 4);
        this.WMpole.addChild(this.WMbase);
        this.WMpole.setRotationPoint(0F, 0F, 0F);
        this.WMWingPole1.addBox(-1.0F, 3.0F, 7.0F, 2, 50, 2);
        this.WMWingPole2.addBox(-1.0F, -54.0F, 7.0F, 2, 50, 2); 
        this.WMpole.addChild(this.WMWingPole1);
        this.WMWing1.addBox(-4.0F, 8.0F, 8.0F, 11, 46, 0);
        this.WMpole.addChild(this.WMWing1);
        this.WMWing2.addBox(-7.0F, -54.0F, 8.0F, 11, 46, 0);
        this.WMpole.addChild(this.WMWing2);
        this.WMpole.addChild(this.WMWingPole2);
        this.WMWingPole3.addBox(-54.0F, -1.0F, 7.0F, 50, 2, 2);
        this.WMWingPole4.addBox(3.0F, -1.0F, 7.0F, 50, 2, 2); 
        this.WMpole.addChild(this.WMWingPole3);
        this.WMpole.addChild(this.WMWingPole4);
        this.WMWing3.addBox(8.0F, -7.0F, 8.0F, 46, 11, 0);
        this.WMpole.addChild(this.WMWing3);
        this.WMWing4.addBox(-54.0F, -3.0F, 8.0F, 46, 11, 0);
        this.WMpole.addChild(this.WMWing4);
        
        this.Mechanism.addBox(-4.0F, -4.0F, 0.0F, 8, 8, 16);
    }

    /**
     * Renders the sign model through TileEntitySignRenderer
     */
    public void renderWindmill()
    {
        this.WMpole.render(0.0625F);
        
        this.Mechanism.render(0.0625F);
    }
    
    public void setLivingAnimations(EntityLivingBase p_78086_1_, float p_78086_2_, float p_78086_3_, float p_78086_4_)
    {
        super.setLivingAnimations(p_78086_1_, p_78086_2_, p_78086_3_, p_78086_4_);
        
    }
}