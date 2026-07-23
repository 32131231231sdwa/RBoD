package net.minecraft.entity.ai;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAISearchForBlock extends EntityAIBase {
	
	private EntityLiving animal;
	private int searchTimer;
	private Block[] blocksToEat;
	private World worldObj;
	
	public EntityAISearchForBlock(EntityLiving entity, Block[] blockList)
	{
		this.animal = entity;
		this.blocksToEat = blockList;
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
		for (int i = 0; i < blocksToEat.length; i ++)
		{
			this.searchForBlock(blocksToEat[i]);
		}
	}
	
    public void resetTask()
    {
        this.searchTimer = 0;
    }
	
    protected void searchForBlock(Block block)
    {
    	EntityPig pig = (EntityPig) animal;
    	
        for (int i = 0; i < 5 && !pig.EAIEG.shouldExecute(); ++i)
        {
        	Random rand = new Random();
            int var3 = MathHelper.floor_double(this.animal.posX + (double)rand.nextInt(20) - 10.0D);
            int var4 = MathHelper.floor_double(this.animal.boundingBox.minY + (double)rand.nextInt(6) - 3.0D);
            int var5 = MathHelper.floor_double(this.animal.posZ + (double)rand.nextInt(20) - 10.0D);
            double RD = rand.nextInt(8) * 0.1D;

            if (this.animal.worldObj.getBlock(var3, var4, var5) == block)
            {
            	this.animal.getNavigator().tryMoveToXYZ(var3+RD, var4-1, var5+RD, 1.0D);
            }
        }
    }
}
