package net.minecraft.client.gui.inventory;

import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerStonecutter;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.item.Item;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

import org.lwjgl.opengl.GL11;

public class GuiStonecutterCrafting extends GuiContainer
{
    private static final ResourceLocation field_147019_u = new ResourceLocation("textures/gui/container/crafting_table.png");
    private static final String __OBFID = "CL_00000750";
    private ContainerStonecutter containerCrafting;
    private InventoryPlayer inventory;

    public GuiStonecutterCrafting(InventoryPlayer p_i46397_1_, World p_i46397_2_, int p_i46397_3_, int p_i46397_4_, int p_i46397_5_)
    {
        super(new ContainerWorkbench(null, p_i46397_1_, p_i46397_2_, p_i46397_3_, p_i46397_4_, p_i46397_5_));
        this.containerCrafting = (ContainerStonecutter)this.inventorySlots;
        this.inventory = p_i46397_1_;
    }

    protected void func_146979_b(int p_146979_1_, int p_146979_2_)
    {
        this.fontRendererObj.drawString(I18n.format("container.crafting", new Object[0]), 28, 6, 4210752);
        this.fontRendererObj.drawString(I18n.format("container.inventory", new Object[0]), 8, this.ySize - 96 + 2, 4210752);
            
        if(this.containerCrafting.craftResult.getStackInSlot(0)!=null)
        {
        	//boolean flag = inventory.player.getCraftList(Item.getIdFromItem(this.containerCrafting.craftResult.getStackInSlot(0).getItem())) == 1;
        	
        	int cost = this.containerCrafting.craftResult.getStackInSlot(0).getItem().getCraftingCost();
        	if(cost > 0 && inventory.player.getString().charAt(Item.getIdFromItem(this.containerCrafting.craftResult.getStackInSlot(0).getItem())) != '1')
        	{
	            String var5 = I18n.format("Skill Cost: " + Integer.valueOf(cost), new Object[0]);
	
	            int var3 = 8453920;
	            
	            if(inventory.player.experienceTotal < cost)
	            {
	            	var3 = 16736352;
	            }
	            int var6 = -16777216 | (var3 & 16579836) >> 2 | var3 & -16777216;
	            int var7 = this.xSize - 8 - this.fontRendererObj.getStringWidth(var5);
	            int var8 = this.ySize - 96 + 2;
	
	            if (this.fontRendererObj.getUnicodeFlag())
	            {
	                drawRect(var7 - 3, var8 - 2, this.xSize - 7, var8 + 10, -16777216);
	                drawRect(var7 - 2, var8 - 1, this.xSize - 8, var8 + 9, -12895429);
	            }
	            else
	            {
	                this.fontRendererObj.drawString(var5, var7, var8 + 1, var6);
	                this.fontRendererObj.drawString(var5, var7 + 1, var8, var6);
	                this.fontRendererObj.drawString(var5, var7 + 1, var8 + 1, var6);
	            }
	
	            if(this.containerCrafting.craftResult.getStackInSlot(0).getItem() == Item.getItemFromBlock(Blocks.furnace) && !mc.thePlayer.getStatFiles().hasAchievementUnlocked(AchievementList.smelting))
	            {
	            	var3 = 16736352;
		            this.fontRendererObj.drawString("Requires Smelting 1", var7, var8, var3);
	            }
	            else
	            {
		            this.fontRendererObj.drawString(var5, var7, var8, var3);
	            }
        	}
        }
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_)
    {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(field_147019_u);
        int var4 = (this.width - this.xSize) / 2;
        int var5 = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
    }
}