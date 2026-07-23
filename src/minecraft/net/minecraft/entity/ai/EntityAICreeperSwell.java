package net.minecraft.entity.ai;

import java.util.Random;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.world.EnumDifficulty;

public class EntityAICreeperSwell extends EntityAIBase
{
    /** The creeper that is swelling. */
    EntityCreeper swellingCreeper;
    /** The creeper's attack target. This is used for the changing of the creeper's state. */
    EntityLivingBase creeperAttackTarget;
    private static final String __OBFID = "CL_00001614";

    public EntityAICreeperSwell(EntityCreeper p_i1655_1_)
    {
        this.swellingCreeper = p_i1655_1_;
        this.setMutexBits(1);
    }

    /**
     * Returns whether the EntityAIBase should begin execution.
     */
    public boolean shouldExecute()
    {
        EntityLivingBase entitylivingbase = this.swellingCreeper.getAttackTarget();
        return this.swellingCreeper.getCreeperState() > 0 || entitylivingbase != null && this.swellingCreeper.getDistanceSqToEntity(entitylivingbase) < 9.0D;
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void startExecuting()
    {
        this.swellingCreeper.getNavigator().clearPathEntity();
        this.creeperAttackTarget = this.swellingCreeper.getAttackTarget();
    }

    /**
     * Resets the task
     */
    public void resetTask()
    {
        this.creeperAttackTarget = null;
    }

    /**
     * Updates the task
     */
    public void updateTask()
    {
    	Random rand = new Random();
    	boolean flag = swellingCreeper.worldObj.difficultySetting == EnumDifficulty.HARD;
    	int chance = 4;
    	
    	if(flag) chance = 1;
    	
        if (this.creeperAttackTarget == null)
        {
        	if(rand.nextInt(chance) == 0)             this.swellingCreeper.setCreeperState(-1);
        	else 								 this.swellingCreeper.setCreeperState(1);
        }
        else if (this.swellingCreeper.getDistanceSqToEntity(this.creeperAttackTarget) > 49.0D)
        {
        	if(rand.nextInt(chance) == 0)             this.swellingCreeper.setCreeperState(-1);
        	else 								 this.swellingCreeper.setCreeperState(1);
        }
        else if (!this.swellingCreeper.getEntitySenses().canSee(this.creeperAttackTarget))
        {
        	if(rand.nextInt(chance) == 0)             this.swellingCreeper.setCreeperState(-1);
        	else 								 this.swellingCreeper.setCreeperState(1);
        }
        else
        {
            this.swellingCreeper.setCreeperState(1);
        }
    }
}
