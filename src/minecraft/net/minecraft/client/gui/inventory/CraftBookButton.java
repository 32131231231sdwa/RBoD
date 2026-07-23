package net.minecraft.client.gui.inventory;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

public class CraftBookButton extends GuiButton {
	private final boolean field_146151_o;
    private static final String __OBFID = "CL_00000745";
    private static final ResourceLocation texture = new ResourceLocation("textures/gui/container/crafting_table.png");


    public CraftBookButton(int p_i46316_1_, int p_i46316_2_, int p_i46316_3_, boolean p_i46316_4_)
    {
        super(p_i46316_1_, p_i46316_2_, p_i46316_3_, 23, 18, "");
        this.field_146151_o = p_i46316_4_;
    }

    public void drawButton(Minecraft mc, int p_146112_2_, int p_146112_3_)
    {
        if (true)
        {
            boolean var4 = p_146112_2_ >= this.xPosition && p_146112_3_ >= this.yPosition && p_146112_2_ < this.xPosition + this.width && p_146112_3_ < this.yPosition + this.height;
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.getTextureManager().bindTexture(texture);
            int var5 = 0;
            int var6 = 168;

            if (var4)
            {
            	var6 += 19;
            }

            if (!this.field_146151_o)
            {
                var6 += 0;
            }

            this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, var6, 23, 18);
        }
    }
}
