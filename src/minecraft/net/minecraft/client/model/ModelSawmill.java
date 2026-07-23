package net.minecraft.client.model;

public class ModelSawmill extends ModelBase {
	
	public ModelRenderer box[] = new ModelRenderer[3];
	public ModelRenderer pole = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
	public ModelRenderer gear1 = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
	public ModelRenderer gear2 = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
	public ModelRenderer saw = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
	
	public ModelSawmill()
	{
		for(int i = 0; i < box.length; i ++)
		{
			this.box[i] = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
		}
		
		this.box[0].addBox(0, 0, 0, 16, 4, 16);
		this.box[1].addBox(1, 1, 1, 6, 16, 14);
		this.box[2].addBox(9, 1, 1, 6, 16, 14);
		this.pole.addBox(0, 16, 7, 16, 2, 2);
		this.saw.addBox(0, -8, -8, 0, 16, 16);
		this.gear1.addBox(0, 0, 0, 0, 16, 16).setTextureOffset(0, 0);
		this.gear2.addBox(16, 0, 0, 0, 16, 16).setTextureOffset(0, 0);
	}

}
