package net.minecraft.client.model;

import org.lwjgl.opengl.GL11;

public class ModelLever extends ModelBase {
	
	
	/** The rocky base */
    public ModelRenderer leverBase;

    /** The stick a sign stands on. */
    public ModelRenderer leverStick;
    
    public ModelLever()
    {
    	this.leverStick = new ModelRenderer(this, 0, 0).setTextureSize(64, 32);
    	this.leverBase = new ModelRenderer(this, 0, 0).setTextureSize(64, 32);
    	
    	this.leverBase.addBox(5, 0, 4, 6, 8, 3);
    	this.leverStick.addBox(0, 0, 0, 2, 10, 2);
    	this.leverStick.setRotationPoint(0, 0, 0);
    }
    
    public void renderAll()
    {
    	this.leverBase.render(0.0625F);
    	this.leverStick.render(0.0625F);
    }

}
