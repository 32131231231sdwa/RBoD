package net.minecraft.client.model;

public class ModelMillingStone extends ModelBase {
	
	public ModelRenderer block1 = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
	public ModelRenderer block2 = new ModelRenderer(this, 0, 32).setTextureSize(64, 64);
	
	public ModelMillingStone()
	{
		this.block1.addBox(0, 0, 0, 16, 8, 16).setTextureOffset(0, 0);
		this.block2.addBox(0, 8, 0, 16, 8, 16).setTextureOffset(0, 32);
	}
	
	public void render()
	{
		this.block1.render(0.0625F);
		this.block2.render(0.0625F);
		this.block2.setRotationPoint(8, 0, 8);
	}
}
