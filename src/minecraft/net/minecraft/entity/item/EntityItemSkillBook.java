package net.minecraft.entity.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.world.World;

public class EntityItemSkillBook extends EntityItem {
	
	public String unlocks;

	public EntityItemSkillBook(World p_i1711_1_, String scin) 
	{
		super(p_i1711_1_);
		unlocks = scin;
	}
	
	@Override
    public void onCollideWithPlayer(EntityPlayer p_70100_1_)
    {
        if (!this.worldObj.isClient)
        {
            if (true)
            {            
                String sound = "random.pop";
                
                this.worldObj.playSoundAtEntity(p_70100_1_, sound, 1.2F, 0.3F);
                p_70100_1_.onItemPickup(this, 1);
                p_70100_1_.setString(unlocks);
                this.setDead();
            }
        }
    }
	
    public void writeEntityToNBT(NBTTagCompound p_70014_1_)
    {
    	super.writeEntityToNBT(p_70014_1_);
    	p_70014_1_.setString("Unlocks", unlocks);
    	/*
        p_70014_1_.setShort("Health", (short)((byte)this.health));
        p_70014_1_.setShort("Age", (short)this.age);

        if (this.getOwner() != null)
        {
            p_70014_1_.setString("Thrower", this.field_145801_f);
        }

        if (this.getThrower() != null)
        {
            p_70014_1_.setString("Owner", this.thrower);
        }

        if (this.getEntityItem() != null)
        {
            p_70014_1_.setTag("Item", this.getEntityItem().writeToNBT(new NBTTagCompound()));
        }*/
    }

    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    public void readEntityFromNBT(NBTTagCompound p_70037_1_)
    {
    	super.readEntityFromNBT(p_70037_1_);
    	this.unlocks = p_70037_1_.getString("Unlocks");
    	/*
        this.health = p_70037_1_.getShort("Health") & 255;
        this.age = p_70037_1_.getShort("Age");

        if (p_70037_1_.hasKey("Owner"))
        {
            this.thrower = p_70037_1_.getString("Owner");
        }

        if (p_70037_1_.hasKey("Thrower"))
        {
            this.field_145801_f = p_70037_1_.getString("Thrower");
        }

        NBTTagCompound var2 = p_70037_1_.getCompoundTag("Item");
        this.setEntityItemStack(ItemStack.loadItemStackFromNBT(var2));

        if (this.getEntityItem() == null)
        {
            this.setDead();
        }
        */
    }
    
    @Override
    public ItemStack getEntityItem()
    {
        return new ItemStack(Items.enchanted_book);
    }

}
