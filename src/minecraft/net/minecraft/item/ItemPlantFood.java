package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockPopping;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ItemPlantFood extends ItemFood {
	
	private Block block;

	public ItemPlantFood(int p_i45340_1_, boolean p_i45340_2_, Block blockIn) 
	{
		super(p_i45340_1_, p_i45340_2_);
		this.block = blockIn;
	}
	
    public boolean onItemUse(ItemStack is, EntityPlayer player, World world, int x, int y, int z, int some_par, float p_77648_8_, float p_77648_9_, float p_77648_10_)
    {
    	if (player.canPlayerEdit(x, y, z, some_par, is) && player.canPlayerEdit(x, y + 1, z, some_par, is))
        {
            if (world.isAirBlock(x, y + 1, z) && world.doesBlockHaveSolidTopSurface(world, x, y, z) && Blocks.glowing_mushroom.canBlockStay(world, x, y+1, z))
            {
                world.setBlock(x, y + 1, z, block);
                world.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), this.block.stepSound.func_150496_b(), (this.block.stepSound.getVolume() + 1.0F) / 2.0F, this.block.stepSound.getPitch() * 0.8F);
                --is.stackSize;
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return false;
        }
    }

}
