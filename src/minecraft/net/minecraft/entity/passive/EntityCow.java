package net.minecraft.entity.passive;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIEatGrass;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAIRandomJumping;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityCow extends EntityAnimal
{
    private static final String __OBFID = "CL_00001640";
    private static final String[] cowTextures = new String[] {"textures/entity/cow/cow.png", "textures/entity/cow/cow_old.png",};
    private static final String[] cowTexturesABBR = new String[] {"cn", "cb"};
    private int cowTimer;
    private boolean hungry = false;
    private String texturePrefix;
    private String[] textureLayers = new String[3];
    Block[] blocksToEat = {Blocks.grass, Blocks.limegrass, Blocks.leaves, Blocks.hay_block};
    Block[] cropsToEat = {Blocks.wheat};
    
    private EntityAIEatGrass EAIEG = new EntityAIEatGrass(this, blocksToEat, cropsToEat);
    public EntityAIRandomJumping EAIRJ = new EntityAIRandomJumping(this);

    public EntityCow(World p_i1683_1_)
    {
        super(p_i1683_1_);
        this.setSize(0.9F, 1.3F);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIPanic(this, 2.0D));
        this.tasks.addTask(2, new EntityAIMate(this, 1.0D));
        this.tasks.addTask(3, new EntityAITempt(this, 1.25D, Items.wheat, false));
        this.tasks.addTask(4, new EntityAIFollowParent(this, 1.25D));
        this.tasks.addTask(5, this.EAIEG);
        this.tasks.addTask(6, this.EAIRJ);
        this.tasks.addTask(7, new EntityAIWander(this, 1.0D));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0F));
        this.tasks.addTask(9, new EntityAILookIdle(this));
    }
    
    protected void entityInit()
    {
    	super.entityInit();
        this.dataWatcher.addObject(20, Integer.valueOf(0));
    }

    /**
     * Returns true if the newer Entity AI code should be run
     */
    public boolean isAIEnabled()
    {
        return true;
    }
    
    protected void updateAITasks()
    {
        this.cowTimer = this.EAIEG.getEatingTimer();
        super.updateAITasks();
    }

    protected void applyEntityAttributes()
    {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(10.0D);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.20000000298023224D);
    }
    
    public void setHungry(boolean flag)
    {
    	this.hungry = flag;
    }
    
    public boolean isHungry()
    {
    	return this.hungry;
    }
    
    public void onLivingUpdate()
    {
        if (this.worldObj.isClient)
        {
            this.cowTimer = Math.max(0, this.cowTimer - 1);
        }
        
        super.onLivingUpdate();
    }

    /**
     * Returns the sound this mob makes while it's alive.
     */
    protected String getLivingSound()
    {
        return "mob.cow.say";
    }

    /**
     * Returns the sound this mob makes when it is hurt.
     */
    protected String getHurtSound()
    {
        return "mob.cow.hurt";
    }

    /**
     * Returns the sound this mob makes on death.
     */
    protected String getDeathSound()
    {
        return "mob.cow.hurt";
    }

    protected void playStepSound(int p_145780_1_, int p_145780_2_, int p_145780_3_, Block p_145780_4_)
    {
        this.playSound("mob.cow.step", 0.15F, 1.0F);
    }

    /**
     * Returns the volume for the sounds this mob makes.
     */
    protected float getSoundVolume()
    {
        return 0.4F;
    }

    protected Item func_146068_u()
    {
        return Items.leather;
    }
    
    private void setCowTexturePaths()
    {
    	this.texturePrefix = "cow/";
    	this.textureLayers[0] = null;
    	this.textureLayers[1] = null;
    	this.textureLayers[2] = null;
    	int var = this.getCowVariant();
    	int i1;
    	
        i1 = var & 255;
        int var4 = (var & 65280) >> 2;
        this.textureLayers[0] = cowTextures[i1];
        this.texturePrefix = this.texturePrefix + cowTexturesABBR[i1];
    }
    
    public String getCowTexture()
    {
    	if(this.texturePrefix == null)
    	{
    		this.setCowTexturePaths();
    	}
    	
    	return this.texturePrefix;
    }
    
    public String[] getVariantTexturePaths()
    {
        if (this.texturePrefix == null)
        {
            this.setCowTexturePaths();
        }

        return this.textureLayers;
    }
    
    public void setCowVariant(int p_110235_1_)
    {
        this.dataWatcher.updateObject(20, Integer.valueOf(p_110235_1_));
        this.resetTexturePrefix();
    }
    
    private void resetTexturePrefix()
    {
        this.texturePrefix = null;
    }

    public int getCowVariant()
    {
        return this.dataWatcher.getWatchableObjectInt(20);
    }

    /**
     * Drop 0-2 items of this living's type
     */
    protected void dropFewItems(boolean p_70628_1_, int p_70628_2_)
    {
        int var3 = this.rand.nextInt(3) + this.rand.nextInt(1 + p_70628_2_);
        int var4 = this.rand.nextInt(3) + this.rand.nextInt(1 + p_70628_2_);

        this.dropItem(Items.leather, var3);
        this.dropItem(Items.beef, var4);

    }
    
    public void handleHealthUpdate(byte p_70103_1_)
    {
        if (p_70103_1_ == 10)
        {
            this.cowTimer = 40;
        }
        else
        {
            super.handleHealthUpdate(p_70103_1_);
        }
    }
    
    public float func_rotation(float p_70894_1_)
    {
        return this.cowTimer <= 0 ? 0.0F : (this.cowTimer >= 4 && this.cowTimer <= 36 ? 1.0F : (this.cowTimer < 4 ? ((float)this.cowTimer - p_70894_1_) / 4.0F : -((float)(this.cowTimer - 40) - p_70894_1_) / 4.0F));
    }

    public float getHeadRotationAngleX(float p_70890_1_)
    {
        if (this.cowTimer > 4 && this.cowTimer <= 36)
        {
            float var2 = ((float)(this.cowTimer - 4) - p_70890_1_) / 32.0F;
            return ((float)Math.PI / 5F) + ((float)Math.PI * 7F / 100F) * MathHelper.sin(var2 * 28.7F);
        }
        else
        {
            return this.cowTimer > 0 ? ((float)Math.PI / 5F) : this.rotationPitch / (180F / (float)Math.PI);
        }
    }

    /**
     * Called when a player interacts with a mob. e.g. gets milk from a cow, gets into the saddle on a pig.
     */
    public boolean interact(EntityPlayer p_70085_1_)
    {
        ItemStack itemstack = p_70085_1_.inventory.getCurrentItem();

        if (itemstack != null && itemstack.getItem() == Items.bucket && !p_70085_1_.capabilities.isCreativeMode && !this.isHungry())
        {
            if (itemstack.stackSize-- == 1)
            {
                this.playSound("entity.shulker.shoot", 0.15F, 1.0F);
                p_70085_1_.inventory.setInventorySlotContents(p_70085_1_.inventory.currentItem, new ItemStack(Items.milk_bucket));
                this.setHungry(true);
            }
            else if (!p_70085_1_.inventory.addItemStackToInventory(new ItemStack(Items.milk_bucket)))
            {
                p_70085_1_.dropPlayerItemWithRandomChoice(new ItemStack(Items.milk_bucket, 1, 0), false);
                this.setHungry(true);
            }

            return true;
        }
        else
        {
            return super.interact(p_70085_1_);
        }
    }
    
    /**
     * (abstract) Protected helper method to write subclass entity data to NBT.
     */
    public void writeEntityToNBT(NBTTagCompound p_70014_1_)
    {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setBoolean("Hungry", this.isHungry());
    }

    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    public void readEntityFromNBT(NBTTagCompound p_70037_1_)
    {
        super.readEntityFromNBT(p_70037_1_);
        this.setHungry(p_70037_1_.getBoolean("Hungry"));
        this.setCowVariant(p_70037_1_.getInteger("Variant"));
    }
    
    public IEntityLivingData onSpawnWithEgg(IEntityLivingData p_110161_1_)
    {
        Object p_110161_1_1 = super.onSpawnWithEgg(p_110161_1_);
        int var3 = 0;
        int var7;

            if (this.rand.nextInt(10) == 0)
            {
                var7 = 1;
            }
            else
            {
                int var4 = this.rand.nextInt(2);
                int var5 = this.rand.nextInt(1);
                var7 = 0;
                var3 = var4 | var5 << 8;
            }
            
        this.setCowVariant(var3);

        if (this.rand.nextInt(20) == 0)
        {
            this.setGrowingAge(-24000);
        }

        this.setHealth(this.getMaxHealth());
        return (IEntityLivingData)p_110161_1_1;
    }

    public EntityCow createChild(EntityAgeable p_90011_1_)
    {
        return new EntityCow(this.worldObj);
    }
    
    public void eatGrassBonus()
    {
    	this.setHungry(false);
    }

	@Override
	public ItemStack getCurrentArmor(int slotIn) {
		// TODO Auto-generated method stub
		return null;
	}
}
