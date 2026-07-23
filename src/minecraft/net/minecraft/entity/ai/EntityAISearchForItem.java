package net.minecraft.entity.ai;

import java.util.List;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAISearchForItem extends EntityAIBase {
	
	private EntityLiving animal;
	private int searchTimer;
	private Item[] ItemsToEat;
	private World worldObj;
	
	public EntityAISearchForItem(EntityLiving entity, Item[] itemList)
	{
		this.animal = entity;
		this.ItemsToEat = itemList;
		this.worldObj = animal.worldObj;
	}
	
	public boolean shouldExecute()
	{
		if(animal.getRNG().nextInt(2) == 0)
			return true;
		return false;
	}
	
	public void startExecuting()
	{
		this.searchTimer = 400;
	}
	
    public boolean continueExecuting()
    {
        return this.searchTimer > 0;
    }
	
	public void updateTask()
	{
    	this.searchTimer = Math.max(0, searchTimer - 1);
		for (int i = 0; i < ItemsToEat.length; i ++)
		{
			this.searchForItem(ItemsToEat[i]);
		}
	}
	
    public void resetTask()
    {
        this.searchTimer = 0;
    }
	
    protected void searchForItem(Item item)
    {
        List var1 = this.animal.worldObj.getEntitiesWithinAABBExcludingEntity(this.animal, this.animal.boundingBox.expand(20D, 5.0D, 20D));

        if (var1 != null && !var1.isEmpty())
        {
            for (int var2 = 0; var2 < var1.size(); ++var2)
            {
            	Random rand = new Random();
                Entity var3 = (Entity)var1.get(var2);
                double RD = rand.nextInt(6) * 0.1D;
                
                if(var3 instanceof EntityItem)
                {
                	EntityItem ent = (EntityItem)var3;
                	if(ent.getEntityItem().getItem() == item){
                		double x = ent.posX;
                		double y = ent.posY;
                		double z = ent.posZ;
                		
                		this.animal.getNavigator().tryMoveToXYZ(x+RD, y, z+RD, 1.0F);
                	}
                }
            }
        }
    }
}