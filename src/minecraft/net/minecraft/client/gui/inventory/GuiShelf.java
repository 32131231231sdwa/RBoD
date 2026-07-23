package net.minecraft.client.gui.inventory;

import org.lwjgl.opengl.GL11;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerShelf;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityShelf;
import net.minecraft.util.ResourceLocation;

public class GuiShelf extends GuiContainer {

    private static final ResourceLocation texture = new ResourceLocation("textures/gui/container/dispenser.png");

    private IInventory inventory;
    private TileEntityShelf shelf;
    public EntityPlayer player;
    
	public GuiShelf(InventoryPlayer inv, TileEntityShelf shelf) {
		super(new ContainerShelf(inv, shelf));
		this.shelf = shelf;
		this.inventory = inv;
	}

	protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(texture);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
	}

}
