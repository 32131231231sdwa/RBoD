package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Blocks;

public class EntityAISwimming extends EntityAIBase
{
    private EntityLiving theEntity;
    private static final String __OBFID = "CL_00001584";

    public EntityAISwimming(EntityLiving p_i1624_1_)
    {
        this.theEntity = p_i1624_1_;
        p_i1624_1_.getNavigator().setCanSwim(true);
    }

    /**
     * Returns whether the EntityAIBase should begin execution.
     */
    public boolean shouldExecute()
    {
        return this.theEntity.isInWater();
    }

    /**
     * Updates the task
     */
    public void updateTask()
    {
        if(theEntity.isInWater())
        {
        	theEntity.getJumpHelper().setJumping();
        }
        else
        {
        	theEntity.setJumping(true);
        }
    }
}
