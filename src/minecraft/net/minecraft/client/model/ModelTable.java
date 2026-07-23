package net.minecraft.client.model;

public class ModelTable extends ModelBase {
	
	public ModelRenderer plane1 = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
	public ModelRenderer leg[] = new ModelRenderer[4];
	public ModelRenderer pole = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
	
	public ModelTable()
	{
		for(int i = 0; i < 4; i ++)
		{
			this.leg[i] = new ModelRenderer(this, 0, 0).setTextureSize(64, 64);
			this.leg[i].addBox(0, 0, 0, 2, 20, 2);
		}
		
		this.plane1.addBox(0, 14, 0, 16, 2, 16);
		this.pole.addBox(7, 7, 0, 16, 2, 2);
	}

}
