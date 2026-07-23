package net.minecraft.tileentity;


import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class TileEntityNote extends TileEntity
{
    public byte field_145879_a;
    public boolean field_145880_i;
    private static final String __OBFID = "CL_00000362";

    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        super.writeToNBT(p_145841_1_);
        p_145841_1_.setByte("note", this.field_145879_a);
    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        super.readFromNBT(p_145839_1_);
        this.field_145879_a = p_145839_1_.getByte("note");

        if (this.field_145879_a < 0)
        {
            this.field_145879_a = 0;
        }

        if (this.field_145879_a > 24)
        {
            this.field_145879_a = 24;
        }
    }

    public void func_145877_a()
    {
        this.field_145879_a = (byte)((this.field_145879_a + 1) % 25);
        this.onInventoryChanged();
    }

    public void func_145878_a(World world, int x, int y, int z)
    {
        if (world.getBlock(x, y + 1, z).getMaterial() == Material.air)
        {
            Material var5 = world.getBlock(x, y - 1, z).getMaterial();
            Block[] block = {Blocks.reed_bale, Blocks.reed_bale, Blocks.reed_bale, Blocks.reed_bale};      
            
            byte var6 = 0;

            if (var5 == Material.rock)
            {
                var6 = 1;
            }

            if (var5 == Material.sand)
            {
                var6 = 2;
            }

            if (var5 == Material.glass)
            {
                var6 = 3;
            }

            if (var5 == Material.wood)
            {
                var6 = 4;
            }
            
            for(int i = 0; i < 4; i++)
            {
            	block[i] = world.getBlock(x, y - 1 - i, z);
            	
            	if(block[i] == Blocks.reed_bale)
            	{
            		var6 = (byte) (5 + i);
            	}
            	else if(block[i] == Blocks.netherrack)
            	{
            		var6 = (byte) (9 + i);
            	}
            	else break;
            }

            world.func_147452_c(x, y, z, Blocks.noteblock, var6, this.field_145879_a);
        }
    }
}
