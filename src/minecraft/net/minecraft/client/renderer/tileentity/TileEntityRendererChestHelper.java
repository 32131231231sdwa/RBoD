package net.minecraft.client.renderer.tileentity;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityAnimal;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySprinkler;
import net.minecraft.tileentity.TileEntityTable;
import net.minecraft.tileentity.TileEntityWindow;

public class TileEntityRendererChestHelper
{
    public static TileEntityRendererChestHelper instance = new TileEntityRendererChestHelper();
    private TileEntityChest field_147717_b = new TileEntityChest(0);
    private TileEntityChest field_147718_c = new TileEntityChest(1);
    private TileEntityEnderChest field_147716_d = new TileEntityEnderChest();
    private TileEntityFurnace furnace = new TileEntityFurnace();
    private TileEntitySign sign = new TileEntitySign();
    private TileEntityTable table = new TileEntityTable();
    private TileEntityAnimal pig = new TileEntityAnimal(0);
    private TileEntityAnimal sheep = new TileEntityAnimal(1);
    private TileEntityAnimal cow = new TileEntityAnimal(2);
    private TileEntityAnimal chicken = new TileEntityAnimal(3);
    private TileEntityAnimal squid = new TileEntityAnimal(4);
    private TileEntitySprinkler sprinkler = new TileEntitySprinkler();
    private TileEntityWindow window = new TileEntityWindow();
    
    private static final String __OBFID = "CL_00000946";

    public void func_147715_a(Block p_147715_1_, int p_147715_2_, float p_147715_3_)
    {
        if (p_147715_1_ == Blocks.ender_chest)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.field_147716_d, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if (p_147715_1_ == Blocks.trapped_chest)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.field_147718_c, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Blocks.millingstone)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.furnace, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Blocks.standing_sign)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.sign, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Blocks.cooking_table)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.table, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Block.getBlockById(247) || p_147715_1_ == Block.getBlockById(252))
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.pig, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Block.getBlockById(248) || p_147715_1_ == Block.getBlockById(253))
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.sheep, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Block.getBlockById(249) || p_147715_1_ == Block.getBlockById(254))
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.cow, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Block.getBlockById(250) || p_147715_1_ == Block.getBlockById(255))
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.chicken, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Block.getBlockById(251))
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.squid, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Blocks.sprinkler)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.sprinkler, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else if(p_147715_1_ == Blocks.window)
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.window, 0.0D, 0.0D, 0.0D, 0.0F);
        }
        else
        {
            TileEntityRendererDispatcher.instance.func_147549_a(this.field_147717_b, 0.0D, 0.0D, 0.0D, 0.0F);
        }
    }
}
