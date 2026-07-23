package net.minecraft.block;

import java.util.ArrayList;
import java.util.Random;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockPotato extends BlockCrops
{
    private IIcon[] field_149869_a;
    private static final String __OBFID = "CL_00000286";

    /**
     * Gets the block's texture. Args: side, meta
     */
    public IIcon getIcon(int p_149691_1_, int p_149691_2_)
    {
        if (p_149691_2_ < 7)
        {
            if (p_149691_2_ == 6)
            {
                p_149691_2_ = 5;
            }

            return this.field_149869_a[p_149691_2_ >> 1];
        }
        else
        {
            return this.field_149869_a[3];
        }
    }

    protected Item func_149866_i()
    {
        return this == Blocks.potatoes ? Items.potato : Items.beetroot;
    }

    protected Item func_149865_P()
    {
        return this == Blocks.potatoes ? Items.potato : Items.beetroot;
    }
/*
    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int meta, int fortune)
    {
        ArrayList<ItemStack> ret = super.getDrops(world, x, y, z, meta, fortune);
        if(this == Blocks.potatoes){
        if (meta >= 7 && world.rand.nextInt(50) == 0)
            ret.add(new ItemStack(Items.poisonous_potato));
        if (meta >= 7)
            ret.add(new ItemStack(Items.potato));
        if (meta >= 7 && world.rand.nextInt(2) == 0)
            ret.add(new ItemStack(Items.potato));
        }
        else
        {
            if (meta >= 7)
                ret.add(new ItemStack(Items.beetroot));
            if (meta >= 7 && world.rand.nextInt(2) == 0)
                ret.add(new ItemStack(Items.beetroot));
            if (meta >= 7 && world.rand.nextInt(3) == 0)
                ret.add(new ItemStack(Items.beetroot));
            if (meta >= 7 && world.rand.nextInt(4) == 0)
                ret.add(new ItemStack(Items.beetroot_seeds));
        }
        return ret;
    }

    /**
     * Drops the block items with a specified chance of dropping the specified items
     */
    public void dropBlockAsItemWithChance(World world, int p_149690_2_, int p_149690_3_, int p_149690_4_, int meta, float p_149690_6_, int p_149690_7_)
    {
        super.dropBlockAsItemWithChance(world, p_149690_2_, p_149690_3_, p_149690_4_, meta, p_149690_6_, p_149690_7_);

        if (!world.isClient)
        {
        	if(this == Blocks.potatoes){
	            if (meta >= 7 && world.rand.nextInt(50) == 0)
	            {
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.poisonous_potato));
	            }
	            if (meta >= 7)
	            {
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.potato));
	            }
        	}
        	else
        	{
                if (meta >= 7)
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.beetroot));
                if (meta >= 7 && world.rand.nextInt(2) == 0)
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.beetroot));
                if (meta >= 7 && world.rand.nextInt(3) == 0)
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.beetroot));
                if (meta >= 7 && world.rand.nextInt(4) == 0)
	                this.dropBlockAsItem_do(world, p_149690_2_, p_149690_3_, p_149690_4_, new ItemStack(Items.beetroot_seeds));
        	}
        	
        }
    }
    

    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.field_149869_a = new IIcon[4];

        for (int var2 = 0; var2 < this.field_149869_a.length; ++var2)
        {
            this.field_149869_a[var2] = p_149651_1_.registerIcon(this.getTextureName() + "_stage_" + var2);
        }
    }
}
