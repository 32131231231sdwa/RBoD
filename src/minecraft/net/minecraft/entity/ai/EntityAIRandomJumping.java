package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;

public class EntityAIRandomJumping extends EntityAIBase {

    private EntityLiving animal;
    private World worldObj;
    private int jumpingTimer;
    
	public EntityAIRandomJumping(EntityLiving entity)
	{
		this.animal = entity;
		this.worldObj = animal.worldObj;
        this.setMutexBits(4);
	}
	
	public boolean shouldExecute() 
	{
		if(this.animal.getRNG().nextInt(500) == 0)
		{
			return true;
		}
		return false;
	}
    
    public void startExecuting()
    {
        this.jumpingTimer = 40 + this.animal.getRNG().nextInt(40);
    	this.animal.getJumpHelper().setJumping();
    }
    
    public void resetTask()
    {
        this.jumpingTimer = 0;
        this.animal.setJumping(false);
    }
    
    public boolean continueExecuting()
    {
        return this.jumpingTimer > 0;
    }

    public int getJumpingTimer()
    {
        return this.jumpingTimer;
    }
    
    public void updateTask()
    {
    	this.jumpingTimer = Math.max(0, jumpingTimer - 1);
    	this.animal.getJumpHelper().setJumping();
    }
}
