package net.minecraft.item;

import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemGlassBottle extends Item
{
    private static final String __OBFID = "CL_00001776";

    public ItemGlassBottle()
    {
        this.setCreativeTab(CreativeTabs.tabBrewing);
    }

    /**
     * Gets an icon index based on an item's damage value
     */
    public IIcon getIconFromDamage(int p_77617_1_)
    {
        return Items.potionitem.getIconFromDamage(0);
    }

    /**
     * Called whenever this item is equipped and the right mouse button is pressed. Args: itemStack, world, entityPlayer
     */
    public ItemStack onItemRightClick(ItemStack stack, World p_77659_2_, EntityPlayer p_77659_3_)
    {
        MovingObjectPosition var4 = this.getMovingObjectPositionFromPlayer(p_77659_2_, p_77659_3_, true);

        if (var4 == null)
        {
            return stack;
        }
        else
        {
            if (var4.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK)  
            {
                int var5 = var4.blockX;
                int var6 = var4.blockY;
                int var7 = var4.blockZ;

                if (!p_77659_2_.canMineBlock(p_77659_3_, var5, var6, var7))
                {
                    return stack;
                }

                if (!p_77659_3_.canPlayerEdit(var5, var6, var7, var4.sideHit, stack))
                {
                    return stack;
                }

                if (p_77659_2_.getBlock(var5, var6, var7).getMaterial() == Material.water)
                {
                    --stack.stackSize;
                    
                    BlockLiquid water = (BlockLiquid) p_77659_2_.getBlock(var5, var6, var7);
                    
                    if(water.isSingleBlock(p_77659_2_, var5, var6, var7))
                    {
                    	int meta = p_77659_2_.getBlockMetadata(var5, var6, var7);
                    	p_77659_2_.setBlockMetadataWithNotify(var5, var6, var7, meta + 1, 2);
                    }

                    if (stack.stackSize <= 0)
                    {
                        return new ItemStack(Items.potionitem);
                    }

                    if (!p_77659_3_.inventory.addItemStackToInventory(new ItemStack(Items.potionitem)))
                    {
                        p_77659_3_.dropPlayerItemWithRandomChoice(new ItemStack(Items.potionitem, 1, 0), false);
                    }
                }
            }

            return stack;
        }
    }

    public void registerIcons(IIconRegister p_94581_1_) {}
}
