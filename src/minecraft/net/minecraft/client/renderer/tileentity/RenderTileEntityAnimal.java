package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelCow;
import net.minecraft.client.model.ModelPig;
import net.minecraft.client.model.ModelSheep1;
import net.minecraft.client.model.ModelSheep2;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityAnimal;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class RenderTileEntityAnimal extends TileEntitySpecialRenderer {
	
    private static final ResourceLocation pigTextures = new ResourceLocation("textures/entity/pig/pig.png");
    private static final ResourceLocation sheepTextures = new ResourceLocation("textures/entity/sheep/sheep_fur.png");
    private static final ResourceLocation shearedSheepTextures = new ResourceLocation("textures/entity/sheep/sheep.png");
    private static final ResourceLocation cowTextures = new ResourceLocation("textures/entity/cow/cow.png");
    private static final ResourceLocation chickenTextures = new ResourceLocation("textures/entity/chicken.png");
    private static final ResourceLocation squidTextures = new ResourceLocation("textures/entity/squid.png");

	ModelPig pig;
	ModelSheep1 sheep1;
	ModelSheep2 sheep2;
	ModelCow cow;
	ModelChicken chicken;
	ModelSquid squid;
	
	public RenderTileEntityAnimal()
	{
		this.pig = new ModelPig();
		this.sheep1 = new ModelSheep1();
		this.sheep2 = new ModelSheep2();
		this.cow = new ModelCow();
		this.chicken = new ModelChicken();
		this.squid = new ModelSquid();
	}

	@Override
	public void renderTileEntityAt(TileEntity anim, double x,
			double y, double z, float p8) 
	{
		this.renderTileEntityAt((TileEntityAnimal)anim, x, y, z, p8);
	}
	
	public void renderTileEntityAt(TileEntityAnimal anim, double x,
			double y, double z, float p8) 
	{
		GL11.glPushMatrix();
		GL11.glTranslated(x+0.5, y-0.5, z+0.5);
		if(!anim.hasWorldObj())
		{
			GL11.glTranslatef(0, 2, 0);
			GL11.glRotatef(180, 1, 0, 0);
		}
		
		if(anim.animalType == 0)
		{
			this.bindTexture(pigTextures);
			this.pig.head.render(0.0625F);
			this.pig.leg1.render(0.0625F);
			this.pig.leg2.render(0.0625F);
			this.pig.leg3.render(0.0625F);
			this.pig.leg4.render(0.0625F);
			GL11.glTranslatef(0, 0.8125F, -0.5625F);
			GL11.glRotatef(90, 1, 0, 0);
			this.pig.body.render(0.0625F);
		}
		else if (anim.animalType == 1)
		{
			this.bindTexture(sheepTextures);
			GL11.glTranslatef(0, 0.25F, 0);
			this.sheep1.head.render(0.0625F);
			this.sheep1.leg1.render(0.0625F);
			this.sheep1.leg2.render(0.0625F);
			this.sheep1.leg3.render(0.0625F);
			this.sheep1.leg4.render(0.0625F);
			GL11.glPushMatrix();
			GL11.glTranslatef(0, 0.5F, -0.1725F);
			GL11.glRotatef(90, 1, 0, 0);
			this.sheep1.body.render(0.0625F);
			GL11.glPopMatrix();
			
			this.bindTexture(shearedSheepTextures);
			this.sheep2.head.render(0.0625F);
			this.sheep2.leg1.render(0.0625F);
			this.sheep2.leg2.render(0.0625F);
			this.sheep2.leg3.render(0.0625F);
			this.sheep2.leg4.render(0.0625F);
		}
		else if(anim.animalType == 2)
		{
			this.bindTexture(cowTextures);
			this.cow.head.render(0.0625F);
			this.cow.leg1.render(0.0625F);
			this.cow.leg2.render(0.0625F);
			this.cow.leg3.render(0.0625F);
			this.cow.leg4.render(0.0625F);
			GL11.glTranslatef(0, 0.5F - 0.0625F, -0.1875F);
			GL11.glRotatef(90, 1, 0, 0);
			this.cow.body.render(0.0625F);
		}
		else if(anim.animalType == 3)
		{
			this.bindTexture(chickenTextures);
			this.chicken.head.render(0.0625F);
			this.chicken.leftLeg.render(0.0625F);
			this.chicken.rightLeg.render(0.0625F);
			this.chicken.leftWing.render(0.0625F);
			this.chicken.rightWing.render(0.0625F);
			this.chicken.chin.render(0.0625F);
			this.chicken.bill.render(0.0625F);
			GL11.glTranslatef(0, 1, -1);
			GL11.glRotatef(90, 1, 0, 0);
			this.chicken.body.render(0.0625F);
		}
		else if(anim.animalType == 4)
		{
			this.bindTexture(squidTextures);
			this.squid.squidBody.render(0.0625F);
			
			for(int i = 0; i < squid.squidTentacles.length; i ++)
			{
				this.squid.squidTentacles[i].render(0.0625F);
			}
		}
		GL11.glPopMatrix();
	}

}
