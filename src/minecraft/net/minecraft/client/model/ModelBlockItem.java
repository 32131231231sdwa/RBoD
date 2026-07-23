package net.minecraft.client.model;

public class ModelBlockItem extends ModelBase {
	
    public ModelRenderer plane = (new ModelRenderer(this, 0, 0)).setTextureSize(16, 16);
    
    public ModelBlockItem()
    {
    	this.plane.addBox(0, 0, 0, 16, 1, 16);
    	this.plane.rotationPointY = 8.0F;
    }

    public void renderAll()
    {
    	this.plane.render(0.0625F);
    }
}
