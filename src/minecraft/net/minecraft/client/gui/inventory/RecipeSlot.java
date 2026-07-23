package net.minecraft.client.gui.inventory;

import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class RecipeSlot extends GuiButton {
	private final boolean field_146151_o;
    private static final String __OBFID = "CL_00000745";
    public ItemStack stack;
    private FontRenderer fontRendererObj;
    private static final ResourceLocation texture = new ResourceLocation("textures/gui/recipe_book.png");


    public RecipeSlot(FontRenderer fro, int p_i46316_1_, int p_i46316_2_, int p_i46316_3_, boolean p_i46316_4_, ItemStack stack)
    {
        super(p_i46316_1_, p_i46316_2_, p_i46316_3_, 26, 26, "");
        this.field_146151_o = p_i46316_4_;
        this.stack = stack;
        this.fontRendererObj = fro;
    }
    
    public boolean isUnlocked()
    {
    	return field_146151_o || stack.getItem().getCraftingCost() == 0;
    }

    public void drawButton(Minecraft mc, int p_146112_2_, int p_146112_3_)
    {
    	//int k8 = Block.sand.blockIndexInTexture;
        RenderItem renderitem = new RenderItem();
    	
        if (true)
        {
            boolean var4 = p_146112_2_ >= this.xPosition && p_146112_3_ >= this.yPosition && p_146112_2_ < this.xPosition + this.width && p_146112_3_ < this.yPosition + this.height;
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.renderEngine.bindTexture(texture);
            int var5 = 28;
            int var6 = 204;

            if (!isUnlocked())
            {
                var5 += 26;
            }
            
            this.drawTexturedModalRect(this.xPosition, this.yPosition, var5, var6, 26, 27);

            GL11.glPushMatrix();
            GL11.glRotatef(180F, 1.0F, 0.0F, 0.0F);
            RenderHelper.enableStandardItemLighting();
            GL11.glPopMatrix();
            
            GL11.glDisable(2896 /*GL_LIGHTING*/);
            GL11.glEnable(32826 /*GL_RESCALE_NORMAL_EXT*/);
            GL11.glEnable(2903 /*GL_COLOR_MATERIAL*/);
            
            GL11.glEnable(2896 /*GL_LIGHTING*/);
            GL11.glEnable(2884 /*GL_CULL_FACE*/);
            renderitem.renderItemIntoGUI(mc.fontRenderer, mc.renderEngine, stack, this.xPosition+ 5, this.yPosition + 6);
            GL11.glDisable(2896 /*GL_LIGHTING*/);
            
            int stackCost = stack.getItem().getCraftingCost();
            
            if(!isUnlocked() && stackCost != 0)
            {
	            String str = I18n.format(Integer.valueOf(stackCost).toString(), new Object[0]);
	            int strX = xPosition + 23 - str.length()*6;
	            int strY = yPosition + 18;
	            
	            int color = 0xFFFFFF;
	            if(mc.thePlayer.experienceLevel >= stackCost)
	            {
	            	color = 8453920;
	            }
	            else color = 16736352;
	            	
	            this.fontRendererObj.drawString(str, strX + 1, strY, -0);
	            this.fontRendererObj.drawString(str, strX, strY + 1, -0);
	            this.fontRendererObj.drawString(str, strX - 1, strY, -0);
	            this.fontRendererObj.drawString(str, strX, strY - 1, -0);
	            
	            this.fontRendererObj.drawString(str, strX, strY, color);
            }
        }
    }
}
