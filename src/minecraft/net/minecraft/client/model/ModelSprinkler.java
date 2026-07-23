package net.minecraft.client.model;

public class ModelSprinkler extends ModelBase{
	
	public ModelRenderer box[] = new ModelRenderer[3];
	public ModelRenderer base = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
	
	public ModelSprinkler()
	{
		for(int i = 0; i < box.length; i ++)
		{
			box[i] = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
		}
		
		base.addBox(4, 0, 4, 8, 2, 8);
		box[0].addBox(6, 0, 6, 4, 6, 4);
		box[1].addBox(7, 0, 0, 2, 6, 2);
		box[2].addBox(7, 0, 16, 2, 6, 2);
	}

}
