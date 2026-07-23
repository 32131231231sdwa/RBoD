package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAIEatGrass extends EntityAIBase
{
    private EntityLiving animal;
    private World worldObj;
    private Block[] blocks;
    private Block[] crops;
    int eatingGrassTimer;
    private static final String __OBFID = "CL_00001582";

    public EntityAIEatGrass(EntityLiving p_i45314_1_, Block[] blocks, Block[] crops)
    {
    	this.blocks = blocks;
    	this.crops = crops;
        this.animal = p_i45314_1_;
        this.worldObj = p_i45314_1_.worldObj;
        this.setMutexBits(7);
    }

    /**
     * Returns whether the EntityAIBase should begin execution.
     */
    public boolean shouldExecute()
    {
        int var1 = MathHelper.floor_double(this.animal.posX);
        int var2 = MathHelper.floor_double(this.animal.posY);
        int var3 = MathHelper.floor_double(this.animal.posZ);
        
    	boolean isVeryHungry = false;
        
        for(int i = 0; i < crops.length; i ++)
        {
        	isVeryHungry = this.worldObj.getBlock(var1, var2, var3) == crops[i];
        }
    	
        if (this.animal.getRNG().nextInt(this.animal.isChild() ? 25 : 100) == 0 || isVeryHungry || this.animal instanceof EntityPig)
        {
        	boolean flag = false;
        	
        	for(int i = 0; i < blocks.length; i ++)
        	{
        		if(this.worldObj.getBlock(var1, var2 - 1, var3) == blocks[i])
        			flag = true;
        	}
        	
        	boolean isCrops = false;
        	
            for(int i = 0; i < crops.length; i ++)
            {
            	if(this.worldObj.getBlock(var1, var2, var3) == crops[i])
            		isCrops = true;
            }
        	
            return flag ? true : isCrops;
        }
        else return false;
    }

    /**
     * Execute a one shot task or start executing a continuous task
     */
    public void startExecuting()
    {
        this.eatingGrassTimer = 40;
        this.worldObj.setEntityState(this.animal, (byte)10);
        this.animal.getNavigator().clearPathEntity();
    }

    /**
     * Resets the task
     */
    public void resetTask()
    {
        this.eatingGrassTimer = 0;
    }

    /**
     * Returns whether an in-progress EntityAIBase should continue executing
     */
    public boolean continueExecuting()
    {
        return this.eatingGrassTimer > 0;
    }

    public int getEatingTimer()
    {
        return this.eatingGrassTimer;
    }

    /**
     * Updates the task
     */
    public void updateTask()
    {
        this.eatingGrassTimer = Math.max(0, this.eatingGrassTimer - 1);

        if (this.eatingGrassTimer == 4)
        {
            int var1 = MathHelper.floor_double(this.animal.posX);
            int var2 = MathHelper.floor_double(this.animal.posY);
            int var3 = MathHelper.floor_double(this.animal.posZ);
            
            Block blockToEat = this.worldObj.getBlock(var1, var2 - 1, var3);
            Block cropsToEat = this.worldObj.getBlock(var1, var2, var3);
            
        	boolean eatBlocks = false;
        	for(int i = 0; i < blocks.length; i ++)
        	{
        		if(blockToEat == blocks[i]) eatBlocks = true;
        	}
        	boolean eatCrops = false;
        	
        	for(int i = 0; i < crops.length; i ++)
        	{
        		if(cropsToEat == crops[i]) eatCrops = true;
        	}
        	if(eatCrops)
        	{   	
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing") && eatCrops)
                {
                    this.worldObj.playAuxSFX(2001, var1, var2, var3, Block.getIdFromBlock(cropsToEat));
                    this.worldObj.playSoundAtEntity(animal, "mob.bite", 0.8F, 0.8F + worldObj.rand.nextInt(40)*0.01F);
                    this.worldObj.setBlock(var1, var2, var3, Blocks.air, 0, 2);
                    this.worldObj.scheduleBlockUpdate(var1, var2+1, var3, this.worldObj.getBlock(var1, var2+1, var3), 2);
                }

                this.animal.eatGrassBonus();
        	}
        	else if ((blockToEat == Blocks.grass || blockToEat == Blocks.limegrass) && eatBlocks)
            {
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"))
                {
                    this.worldObj.playAuxSFX(2001, var1, var2 - 1, var3, Block.getIdFromBlock(Blocks.grass));
                    this.worldObj.setBlock(var1, var2 - 1, var3, Blocks.dirt, 0, 2);
                }

                this.animal.eatGrassBonus();
            }
            else if ((blockToEat == Blocks.leaves || blockToEat == Blocks.hay_block) && eatBlocks)
            {
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"))
                {
                    this.worldObj.playAuxSFX(2001, var1, var2 - 1, var3, Block.getIdFromBlock(blockToEat));
                    this.worldObj.setBlock(var1, var2 - 1, var3, Blocks.air, 0, 2);
                }

                this.animal.eatGrassBonus();
            }
        }
    }
}
