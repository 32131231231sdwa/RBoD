package net.minecraft.client.model;

public class ModelTrapDoor extends ModelBase {
	
	public ModelRenderer box1;
	public ModelRenderer box2;
	
	public ModelTrapDoor()
	{
		this.box1 = new ModelRenderer(this, 0, 0).setTextureSize(64, 32);
		this.box1.addBox(0, 0, 0, 16, 2, 16);
		this.box1.setRotationPoint(0, -2, 0);
		this.box2 = new ModelRenderer(this, 0, 0).setTextureSize(64, 32);
		this.box2.addBox(0, 0, 0, 16, 2, 16);
		this.box2.setRotationPoint(0, 0, 0);
	}
	
	public void RenderDoor()
	{
		this.box1.render(0.0625F);
		this.box2.render(0.0625F);
	}

}
