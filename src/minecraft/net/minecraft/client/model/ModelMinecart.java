package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartGeared;

public class ModelMinecart extends ModelBase
{
    public ModelRenderer[] sideModels = new ModelRenderer[7];
    public ModelRenderer lever;
    public ModelRenderer signStick;
    
    private static final String __OBFID = "CL_00000844";

    public ModelMinecart()
    {
        this.sideModels[0] = new ModelRenderer(this, 0, 10);
        this.sideModels[1] = new ModelRenderer(this, 0, 0);
        this.sideModels[2] = new ModelRenderer(this, 0, 0);
        this.sideModels[3] = new ModelRenderer(this, 0, 0);
        this.sideModels[4] = new ModelRenderer(this, 0, 0);
        this.sideModels[5] = new ModelRenderer(this, 44, 10);
        byte v20 = 20;
        byte v8 = 8;
        byte v16 = 16;
        byte v4 = 4;
        this.sideModels[0].addBox((float)(-v20 / 2), (float)(-v16 / 2), -1.0F, v20, v16, 2, 0.0F);
        this.sideModels[0].setRotationPoint(0.0F, (float)v4, 0.0F);
        this.sideModels[5].addBox((float)(-v20 / 2 + 1), (float)(-v16 / 2 + 1), -1.0F, v20 - 2, v16 - 2, 1, 0.0F);
        this.sideModels[5].setRotationPoint(0.0F, (float)v4, 0.0F);
        this.sideModels[1].addBox((float)(-v20 / 2 + 2), (float)(-v8 - 1), -1.0F, v20 - 4, v8, 2, 0.0F);
        this.sideModels[1].setRotationPoint((float)(-v20 / 2 + 1), (float)v4, 0.0F);
        this.sideModels[2].addBox((float)(-v20 / 2 + 2), (float)(-v8 - 1), -1.0F, v20 - 4, v8, 2, 0.0F);
        this.sideModels[2].setRotationPoint((float)(v20 / 2 - 1), (float)v4, 0.0F);
        this.sideModels[3].addBox((float)(-v20 / 2 + 2), (float)(-v8 - 1), -1.0F, v20 - 4, v8, 2, 0.0F);
        this.sideModels[3].setRotationPoint(0.0F, (float)v4, (float)(-v16 / 2 + 1));
        this.sideModels[4].addBox((float)(-v20 / 2 + 2), (float)(-v8 - 1), -1.0F, v20 - 4, v8, 2, 0.0F);
        this.sideModels[4].setRotationPoint(0.0F, (float)v4, (float)(v16 / 2 - 1));
        this.sideModels[0].rotateAngleX = ((float)Math.PI / 2F);
        this.sideModels[1].rotateAngleY = ((float)Math.PI * 3F / 2F);
        this.sideModels[2].rotateAngleY = ((float)Math.PI / 2F);
        this.sideModels[3].rotateAngleY = (float)Math.PI;
        this.sideModels[5].rotateAngleX = -((float)Math.PI / 2F);
        
        this.lever = new ModelRenderer(this, 44, 10);
        this.lever.addBox((float)(-v20 / 2 + 1), (float)(v16 + 1), -1.0F, 10, 10, 10, 0.0F);
        
        this.signStick = new ModelRenderer(this, 0, 14);
        this.signStick.addBox(-1.0F, -10.0F, -6.0F, 2, 16, 1, 0.0F);
        this.signStick.rotateAngleZ = ((float)Math.PI / 4F);
    }

    /**
     * Sets the models various rotation angles then renders the model.
     */
    public void render(Entity p_78088_1_, float p_78088_2_, float p_78088_3_, float p_78088_4_, float p_78088_5_, float p_78088_6_, float p_78088_7_)
    {
        EntityMinecart minecart = (EntityMinecart)p_78088_1_;
        
        this.sideModels[5].rotationPointY = 4.0F - p_78088_4_;

        if(minecart instanceof EntityMinecartGeared)
        {
        	//this.lever.render(p_78088_7_);
        	if(!minecart.isRiding()) this.signStick.rotateAngleZ = ((float)Math.PI / 8F);
            this.signStick.render(0.0625F);
        }
        
        for (int var8 = 0; var8 < 6; ++var8)
        {
            this.sideModels[var8].render(p_78088_7_);
        }
          
    }
}
