package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.Block;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.model.ModelWindmill;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class TileEntitySignRenderer extends TileEntitySpecialRenderer
{
    private static final ResourceLocation field_147513_b = new ResourceLocation("textures/entity/sign.png");
    private static final ResourceLocation field_scarecrow = new ResourceLocation("textures/entity/scarecrow.png");
    private static final ResourceLocation field_windmill = new ResourceLocation("textures/entity/windmill.png");
    private static final ResourceLocation field_mechanism = new ResourceLocation("textures/entity/mechanical_block.png");
    private final ModelSign signmodel = new ModelSign();
    private final ModelWindmill windmillmodel = new ModelWindmill();
    private static final String __OBFID = "CL_00000970";

    public void renderTileEntityAt(TileEntitySign p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_)
    {
        Block var9 = p_147500_1_.getBlockType();
        GL11.glPushMatrix();
        float f1 = 0.6666667F;
        float f3 = 0.0F;
        float var12;
        long time = 0;

        if (var9 == Blocks.standing_sign)
        {
            GL11.glTranslatef((float)p_147500_2_ + 0.5F, (float)p_147500_4_ + 0.75F * f1, (float)p_147500_6_ + 0.5F);
            float f2 = (float)(p_147500_1_.getBlockMetadata() * 360) / 16.0F;
            GL11.glRotatef(-f2, 0.0F, 1.0F, 0.0F);
            
            this.signmodel.signStick.showModel = true;
            this.signmodel.signBoard.showModel = true;
            this.signmodel.scarecrowStick.showModel = false;
            this.signmodel.scarecrowHead.showModel = false;
            this.signmodel.scarecrowStickHorizontal.showModel = false;
            this.signmodel.scarecrowBody.showModel = false;
            this.signmodel.scarecrowLeftArm.showModel = false;
            this.signmodel.scarecrowRightArm.showModel = false;
            this.bindTexture(field_147513_b);
            
            GL11.glPushMatrix();
            GL11.glScalef(f1, -f1, -f1);           
            this.signmodel.renderSign();
            GL11.glPopMatrix();
        }
        
        else if(var9 == Blocks.scarecrow)
        {
            GL11.glTranslatef((float)p_147500_2_ + 0.5F, (float)p_147500_4_ + 0.75F * f1, (float)p_147500_6_ + 0.5F);
            float f2 = (float)(p_147500_1_.getBlockMetadata() * 360) / 16.0F;
            GL11.glRotatef(-f2, 0.0F, 1.0F, 0.0F);
            
            this.signmodel.signStick.showModel = false;
            this.signmodel.signBoard.showModel = false;
            this.signmodel.scarecrowStick.showModel = true;
            this.signmodel.scarecrowHead.showModel = true;
            this.signmodel.scarecrowStickHorizontal.showModel = true;
            this.signmodel.scarecrowBody.showModel = true;
            this.signmodel.scarecrowLeftArm.showModel = true;
            this.signmodel.scarecrowRightArm.showModel = true;
            this.bindTexture(field_scarecrow);
            
            GL11.glPushMatrix();
            GL11.glScalef(1, -1, -1);
            this.signmodel.renderSign();
            GL11.glPopMatrix();
        }
        
        else if(var9 == Blocks.windmill)
        {
            int j = p_147500_1_.getBlockMetadata();
            
            f3 = 0.0F;
            float f4 = 0.0F;        

            if (j >= 0 && j < 6)
            {
                f3 = 180.0F;
                GL11.glTranslatef((float)p_147500_2_+0.5F, (float)p_147500_4_+0.5F, (float)p_147500_6_+1.0F);
            }


            if (j >= 8 && j < 14)
            {
                f3 = 90.0F;
                GL11.glTranslatef((float)p_147500_2_+1.0F, (float)p_147500_4_+0.5F, (float)p_147500_6_+0.5F);
            }
            
            
            if(j == 5 || j == 13) time = System.currentTimeMillis() % 40000L;
            
            GL11.glRotatef(-f3, 0.0F, 1.0F, 0.0F);
            
            //GL11.glTranslatef(0.0F, -0.3125F, -0.4375F);
            
            this.windmillmodel.WMpole.showModel = false;
            this.windmillmodel.Mechanism.showModel = false;
            /*
            this.windmillmodel.WMWing1.showModel = false;
            this.windmillmodel.WMWingPole1.showModel = false;
            */
            this.bindTexture(field_windmill);
            
            GL11.glPushMatrix();
            GL11.glRotatef(time * 0.01F * 3.6F, 0.0F, 0.0F, 1.0F);
            GL11.glScalef(1, 1, 1);
            
            this.windmillmodel.WMbase.showModel = true;
            this.windmillmodel.WMpole.showModel = true;
            this.windmillmodel.WMWingPole1.showModel = false;
            this.windmillmodel.WMWingPole2.showModel = false;
            this.windmillmodel.WMWingPole3.showModel = false;
            this.windmillmodel.WMWingPole4.showModel = false;
            this.windmillmodel.WMWing1.showModel = false;
            this.windmillmodel.WMWing2.showModel = false;
            this.windmillmodel.WMWing3.showModel = false;
            this.windmillmodel.WMWing4.showModel = false;
            
            int lvl = p_147500_1_.progressLvl;
            
            if(lvl > 1 || j == 5 || j == 13) this.windmillmodel.WMWingPole1.showModel = true;
            if(lvl > 2 || j == 5 || j == 13) this.windmillmodel.WMWingPole2.showModel = true;
            if(lvl > 3 || j == 5 || j == 13) this.windmillmodel.WMWingPole3.showModel = true;
            if(lvl > 4 || j == 5 || j == 13) this.windmillmodel.WMWingPole4.showModel = true;
            if(lvl > 5 || j == 5 || j == 13) this.windmillmodel.WMWing1.showModel = true;
            if(lvl > 6 || j == 5 || j == 13) this.windmillmodel.WMWing2.showModel = true;
            if(lvl > 7 || j == 5 || j == 13) this.windmillmodel.WMWing3.showModel = true;
            if(lvl > 8 || j == 5 || j == 13) this.windmillmodel.WMWing4.showModel = true;
            	
            
            this.windmillmodel.renderWindmill();
            GL11.glPopMatrix();
        }
        
        else
        {
            int j = p_147500_1_.getBlockMetadata();
            f3 = 0.0F;

            if (j == 2)
            {
                f3 = 180.0F;
            }

            if (j == 4)
            {
                f3 = 90.0F;
            }

            if (j == 5)
            {
                f3 = -90.0F;
            }

            GL11.glTranslatef((float)p_147500_2_ + 0.5F, (float)p_147500_4_ + 0.75F * f1, (float)p_147500_6_ + 0.5F);
            GL11.glRotatef(-f3, 0.0F, 1.0F, 0.0F);
            GL11.glTranslatef(0.0F, -0.3125F, -0.4375F);
            this.signmodel.signStick.showModel = false;
            this.signmodel.signBoard.showModel = true;
            this.signmodel.scarecrowStick.showModel = false;
            this.signmodel.scarecrowHead.showModel = false;
            this.signmodel.scarecrowStickHorizontal.showModel = false;
            this.signmodel.scarecrowBody.showModel = false;
            this.signmodel.scarecrowLeftArm.showModel = false;
            this.signmodel.scarecrowRightArm.showModel = false;
            //this.signmodel.Mechanism.showModel = false;
            this.bindTexture(field_147513_b);
            
            GL11.glPushMatrix();
            GL11.glScalef(f1, -f1, -f1);
            this.signmodel.renderSign();
            GL11.glPopMatrix();
            
            this.bindTexture(field_147513_b);
            GL11.glPushMatrix();
            GL11.glScalef(f1, -f1, -f1);
            this.signmodel.renderSign();
            GL11.glPopMatrix();
        }

        FontRenderer var17 = this.func_147498_b();
        var12 = 0.016666668F * f1;
        GL11.glTranslatef(0.0F, 0.5F * f1, 0.07F * f1);
        GL11.glScalef(var12, -var12, var12);
        GL11.glNormal3f(0.0F, 0.0F, -1.0F * var12);
        GL11.glDepthMask(false);
        byte var13 = 0;

        for (int var14 = 0; var14 < p_147500_1_.prgstr.length; ++var14)
        {
            String var15 = p_147500_1_.prgstr[var14];

            if (var14 == p_147500_1_.field_145918_i)
            {
                var15 = "> " + var15 + " <";
                var17.drawString(var15, -var17.getStringWidth(var15) / 2, var14 * 10 - p_147500_1_.prgstr.length * 5, var13);
            }
            else
            {
                var17.drawString(var15, -var17.getStringWidth(var15) / 2, var14 * 10 - p_147500_1_.prgstr.length * 5, var13);
            }
        }

        GL11.glDepthMask(true);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
    }

    public void renderTileEntityAt(TileEntity p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_)
    {
        this.renderTileEntityAt((TileEntitySign)p_147500_1_, p_147500_2_, p_147500_4_, p_147500_6_, p_147500_8_);
    }
}
