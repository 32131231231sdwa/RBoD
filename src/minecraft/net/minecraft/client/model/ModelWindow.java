package net.minecraft.client.model;

public class ModelWindow extends ModelBase {
	
	public ModelRenderer framePart[] = new ModelRenderer[6];
	
	public ModelWindow()
	{
		for(int i = 0; i < framePart.length; i ++)
		{
			framePart[i] = new ModelRenderer(this, 0, 0).setTextureSize(32, 32);
		}
		
		framePart[0].addBox(0, 0, 7F, 16, 2, 2);
		framePart[1].addBox(0, 2, 7F, 2, 12, 2);
		framePart[2].addBox(0, 14, 7F, 16, 2, 2);
		framePart[3].addBox(14, 2, 7F, 2, 12, 2);
		framePart[4].addBox(7.5F, 2, 7.5F, 1, 12, 1);
		framePart[5].addBox(2, 7.5F, 7.5F, 12, 1, 1);
	}

}
