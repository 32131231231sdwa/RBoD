package net.minecraft.client.model;

public class ModelLargeChest extends ModelChest
{
    private static final String __OBFID = "CL_00000841";

    public ModelLargeChest()
    {
        this.chestLid = (new ModelRenderer(this, 0, 0)).setTextureSize(128, 64);
        this.chestLid.addBox(-1.0F, -7.0F, -15.0F, 32, 6, 16, 0.0F);
        this.chestLid.rotationPointX = 1.0F;
        this.chestLid.rotationPointY = 7.0F;
        this.chestLid.rotationPointZ = 15.0F;
        this.chestKnob = (new ModelRenderer(this, 0, 0)).setTextureSize(128, 64);
        this.chestKnob.addBox(-1.0F, -4.0F, -16.0F, 2, 4, 1, 0.0F);
        this.chestKnob.rotationPointX = 16.0F;
        this.chestKnob.rotationPointY = 7.0F;
        this.chestKnob.rotationPointZ = 15.0F;
        this.chestBelow = (new ModelRenderer(this, 0, 16)).setTextureSize(128, 64).setTextureOffset(0, 22);
        this.chestBelow.addBox(-1.0F, -1.0F, -1.0F, 32, 11, 16, 0.0F);
        this.chestBelow.rotationPointX = 1.0F;
        this.chestBelow.rotationPointY = 6.0F;
        this.chestBelow.rotationPointZ = 1.0F;
    }
}
