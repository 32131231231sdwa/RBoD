package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelFish extends ModelBase {
	
	ModelRenderer body;
	ModelRenderer head;
	ModelRenderer butt;
	ModelRenderer tail;
	ModelRenderer backFin;
	ModelRenderer bellyFin;
	
	public ModelFish()
	{
		float p = 0.0625F;
		this.body = new ModelRenderer(this, 0, 0).setTextureSize(16, 32);
		this.body.addBox(0, 0, 0, 4, 4, 2);
		
		this.head = new ModelRenderer(this, 0, 11).setTextureSize(16, 32);
		this.head.addBox(0, 0, 0, 3, 3, 2);
		this.head.offsetX = 0;
		this.head.offsetZ = 0.0025F;
		this.head.rotateAngleZ = (float) (Math.PI/4);
		
		this.butt = new ModelRenderer(this, 0, 6).setTextureSize(16, 32);
		this.butt.addBox(0, 0, 0, 3, 3, 2);
		this.butt.offsetX = 4*p;
		this.butt.offsetZ = 0.0025F;
		this.butt.rotateAngleZ = (float) (Math.PI/4);
		
		this.tail = new ModelRenderer(this, 0, 16).setTextureSize(16, 32);
		this.tail.addBox(0, 0, 0, 3, 3, 1);
		this.tail.offsetX = 7*p;
		this.tail.offsetZ = 0.03125F;
		this.tail.rotateAngleZ = (float) (Math.PI/4);
		
		this.backFin = new ModelRenderer(this, 0, 20).setTextureSize(16, 32);
		this.backFin.addBox(0, 0, 0, 2, 2, 1);
		this.backFin.offsetY = -p;
		this.backFin.offsetZ = 0.03125F;
		this.backFin.offsetX = 2*p;
		this.backFin.rotateAngleZ = (float) (Math.PI/4);
		
		this.bellyFin = new ModelRenderer(this, 0, 20).setTextureSize(16, 32);
		this.bellyFin.addBox(0, 0, 0, 2, 2, 1);
		this.bellyFin.offsetY = 1.75F*p;
		this.bellyFin.offsetZ = 0.03125F;
		this.bellyFin.offsetX = 2*p;
		this.bellyFin.rotateAngleZ = (float) (Math.PI/4);
	}
	
    public void render(Entity p_78088_1_, float p_78088_2_, float p_78088_3_, float p_78088_4_, float p_78088_5_, float p_78088_6_, float p_78088_7_)
    {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        
        this.head.render(0.06F);
        this.body.render(p_78088_7_);
        this.butt.render(0.06F);
        this.tail.render(0.06F);
        this.backFin.render(p_78088_7_);
        this.bellyFin.render(p_78088_7_);
    }
}
