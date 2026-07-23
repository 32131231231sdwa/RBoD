package net.minecraft.item;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class ItemFishingRod extends Item
{
    private IIcon theIcon;
    private static final String __OBFID = "CL_00000034";
    private EntityFishHook hook;
    private boolean delaySound = true;

    public ItemFishingRod()
    {
        this.setMaxDamage(64);
        this.setMaxStackSize(1);
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    /**
     * Returns True is the item is renderer in full 3D when hold.
     */
    public boolean isFull3D()
    {
        return true;
    }

    /**
     * Returns true if this item should be rotated by 180 degrees around the Y axis when being held in an entities
     * hands.
     */
    public boolean shouldRotateAroundWhenRendering()
    {
        return true;
    }

    /**
     * Called whenever this item is equipped and the right mouse button is pressed. Args: itemStack, world, entityPlayer
     */
    public ItemStack onItemRightClick(ItemStack itemstack, World world, EntityPlayer player)
    {
        if (player.fishEntity != null)
        {
        	if(hook != null && hook.getDistanceToEntity(player) < 6 || hook.isInGround() || hook.caughtEntity != null)
        	{
	            int dmg = player.fishEntity.func_146034_e();
	            itemstack.damageItem(dmg, player);
	            player.swingItem();
	            player.ticksSinceFishCought = 10;
        	}
        	else
        	{
            	double mult = 0.1D;
	            double var2 = player.posX - hook.posX;
	            double var4 = player.posY - hook.posY;
	            double var6 = player.posZ - hook.posZ;
	            double var8 = (double)MathHelper.sqrt_double(var2 * var2 + var4 * var4 + var6 * var6);
	            double var10 = 0.1D;
	            hook.motionX += var2 * var10 * mult;
	            hook.motionZ += var6 * var10 * mult;

	            delaySound = !delaySound;
	            if(true)
	            {
	            	world.playSoundAtEntity(player, "random.fishingrod", 0.75F, 1.2F + world.rand.nextInt(20)*0.01F);
	            }
	        }
            
            if(hook != null && hook.isInGround())
            {
            	double mult = 2;
	            double var2 = player.posX - hook.posX;
	            double var4 = player.posY - hook.posY;
	            double var6 = player.posZ - hook.posZ;
	            double var8 = (double)MathHelper.sqrt_double(var2 * var2 + var4 * var4 + var6 * var6);
	            double var10 = 0.1D;
	            player.motionX -= var2 * var10 * mult;
	            if(var4 < 1)
	            	player.motionY += -var4 * var10 + (double)MathHelper.sqrt_double(var8) * 0.1D;
	            player.motionZ -= var6 * var10 * mult;
            }
        }
        else if (player.ticksSinceFishCought == 0)
        {
            world.playSoundAtEntity(player, "random.whoosh", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));

            if (!world.isClient)
            {
            	hook = new EntityFishHook(world, player);
                world.spawnEntityInWorld(hook);
            }

            player.swingItem();
        }

        return itemstack;
    }

    public void registerIcons(IIconRegister p_94581_1_)
    {
        this.itemIcon = p_94581_1_.registerIcon(this.getIconString() + "_uncast");
        this.theIcon = p_94581_1_.registerIcon(this.getIconString() + "_cast");
    }

    public IIcon func_94597_g()
    {
        return this.theIcon;
    }

    /**
     * Checks isDamagable and if it cannot be stacked
     */
    public boolean isItemTool(ItemStack p_77616_1_)
    {
        return super.isItemTool(p_77616_1_);
    }

    /**
     * Return the enchantability factor of the item, most of the time is based on material.
     */
    public int getItemEnchantability()
    {
        return 1;
    }
}
