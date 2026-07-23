package net.minecraft.client.model;

public class ModelSign extends ModelBase
{
    /** The board on a sign that has the writing on it. */
    public ModelRenderer signBoard = new ModelRenderer(this, 0, 0);

    /** The stick a sign stands on. */
    public ModelRenderer signStick;
    public ModelRenderer scarecrowStick = new ModelRenderer(this, 64, 0).setTextureSize(128, 64);
    public ModelRenderer scarecrowHead = new ModelRenderer(this, 0, 0).setTextureSize(128, 64);
    public ModelRenderer scarecrowStickHorizontal = new ModelRenderer(this, 0, 32).setTextureSize(128, 64);
    public ModelRenderer scarecrowBody = new ModelRenderer(this, 72, 0).setTextureSize(128, 64);
    public ModelRenderer scarecrowRightArm = new ModelRenderer(this, 0, 36).setTextureSize(128, 64);
    public ModelRenderer scarecrowLeftArm = new ModelRenderer(this, 0, 36).setTextureSize(128, 64);
    private static final String __OBFID = "CL_00000854";

    public ModelSign()
    {
    	this.scarecrowHead.addBox(-8.0F, -46.0F, -8.0F, 16, 16, 16, 0.0F);
        this.signBoard.addBox(-12.0F, -14.0F, -1.0F, 24, 12, 2, 0.0F);
        this.signStick = new ModelRenderer(this, 0, 14);
        this.signStick.addBox(-1.0F, -2.0F, -1.0F, 2, 14, 2, 0.0F);
        this.scarecrowStick.addBox(-1.0F, -16.0F, -1.0F, 2, 26, 2, 0.0F);
        this.scarecrowStickHorizontal.addBox(-13.0F, -14.0F, -1.0F, 26, 2, 2, 0.0F);
        this.scarecrowBody.addBox(-4.0F, -15.0F, -2.0F, 8, 14, 4);
        this.scarecrowRightArm.addBox(-11.0F, -15.0F, -2.0F, 7, 5, 4);
        this.scarecrowLeftArm.mirror = true;
        this.scarecrowLeftArm.addBox(4.0F, -15.0F, -2.0F, 7, 5, 4);
    }

    /**
     * Renders the sign model through TileEntitySignRenderer
     */
    public void renderSign()
    {
        this.scarecrowStickHorizontal.render(0.0625F);
    	this.scarecrowHead.render(0.03125F);
        this.signBoard.render(0.0625F);
        this.signStick.render(0.0625F);
        this.scarecrowStick.render(0.0625F);
        this.scarecrowBody.render(0.0625F);
        this.scarecrowLeftArm.render(0.0625F);
        this.scarecrowRightArm.render(0.0625F);
    }
}
