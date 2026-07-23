package net.minecraft.client.gui.inventory;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

public class NextPageButton extends GuiButton {
    private final boolean field_146151_o;
    private static final String __OBFID = "CL_00000745";
    private static final ResourceLocation texture = new ResourceLocation("textures/gui/recipe_book.png");

    public NextPageButton(int p_i46316_1_, int p_i46316_2_, int p_i46316_3_, boolean p_i46316_4_)
    {
        super(p_i46316_1_, p_i46316_2_, p_i46316_3_, 12, 16, "");
        this.field_146151_o = p_i46316_4_;
    }

    public void drawButton(Minecraft mc, int p_146112_2_, int p_146112_3_)
    {
        if (true)
        {
            boolean var4 = p_146112_2_ >= this.xPosition && p_146112_3_ >= this.yPosition && p_146112_2_ < this.xPosition + this.width && p_146112_3_ < this.yPosition + this.height;
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.renderEngine.bindTexture(texture);
            int var5 = 1;
            int var6 = 208;

            if (var4)
            {
            	var6 += 18;
            }

            if (!this.field_146151_o)
            {
                var6 += 0;
                var5+=15;
            }

            this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, var6, 12, 17);
        }
    }
}