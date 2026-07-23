package net.minecraft.client.model;

public class ModelDoor extends ModelBase{
	
	public ModelRenderer box;
	public ModelRenderer box2;
	
	public ModelDoor()
	{
		this.box = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
		this.box.addBox(0, 0, 0, 16, 32, 2);
		this.box.setRotationPoint(0, 0, 0);
		this.box2 = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
		this.box2.addBox(0, 0, 0, 16, 32, 2);
		this.box2.setRotationPoint(0, 0, -2);
		
	}
	
	public void RenderDoor()
	{
		this.box.render(0.0625F);
		this.box2.render(0.0625F);
	}

}
