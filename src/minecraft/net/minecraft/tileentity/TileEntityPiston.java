package net.minecraft.tileentity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Facing;

public class TileEntityPiston extends TileEntity
{
    private Block theBlock;
    private int data;
    private int face;
    private boolean extending;
    private boolean shouldSideBeRendered;
    private float last_progress;
    private float progress;
    private List field_145871_o = new ArrayList();
    private static final String __OBFID = "CL_00000369";

    public TileEntityPiston() {}

    public TileEntityPiston(Block p_i45444_1_, int p_i45444_2_, int p_i45444_3_, boolean p_i45444_4_, boolean p_i45444_5_)
    {
        this.theBlock = p_i45444_1_;
        this.data = p_i45444_2_;
        this.face = p_i45444_3_;
        this.extending = p_i45444_4_;
        this.shouldSideBeRendered = p_i45444_5_;
    }

    public Block getBlock()
    {
        return this.theBlock;
    }

    public int getBlockMetadata()
    {
        return this.data;
    }

    public boolean isExtending()
    {
        return this.extending;
    }

    public int getFacing()
    {
        return this.face;
    }

    public boolean func_145867_d()
    {
        return this.shouldSideBeRendered;
    }

    public float getProgress(float p_145860_1_)
    {
        if (p_145860_1_ > 1.0F)
        {
            p_145860_1_ = 1.0F;
        }

        return this.progress + (this.last_progress - this.progress) * p_145860_1_;
    }

    public float getOffsetX(float p_145865_1_)
    {
        return this.extending ? (this.getProgress(p_145865_1_) - 1.0F) * (float)Facing.offsetsXForSide[this.face] : (1.0F - this.getProgress(p_145865_1_)) * (float)Facing.offsetsXForSide[this.face];
    }

    public float getOffsetY(float p_145862_1_)
    {
        return this.extending ? (this.getProgress(p_145862_1_) - 1.0F) * (float)Facing.offsetsYForSide[this.face] : (1.0F - this.getProgress(p_145862_1_)) * (float)Facing.offsetsYForSide[this.face];
    }

    public float getOffsetZ(float p_145859_1_)
    {
        return this.extending ? (this.getProgress(p_145859_1_) - 1.0F) * (float)Facing.offsetsZForSide[this.face] : (1.0F - this.getProgress(p_145859_1_)) * (float)Facing.offsetsZForSide[this.face];
    }

    private void moveCollidedEntities(float p_145863_1_, float p_145863_2_)
    {
    	Random rand = new Random();
    	
        if (this.extending)
        {
            p_145863_1_ = 1.0F - p_145863_1_;
        }
        else
        {
            --p_145863_1_;
        }

        AxisAlignedBB var3 = Blocks.piston_extension.func_149964_a(this.worldObj, this.coordX, this.coordY, this.coordZ, this.theBlock, p_145863_1_, this.face);

        if (var3 != null)
        {
            List var4 = this.worldObj.getEntitiesWithinAABBExcludingEntity((Entity)null, var3);

            if (!var4.isEmpty())
            {
                this.field_145871_o.addAll(var4);
                Iterator var5 = this.field_145871_o.iterator();

                while (var5.hasNext())
                {
                    Entity var6 = (Entity)var5.next();
                    var6.moveEntity((double)(p_145863_2_ * (float)Facing.offsetsXForSide[this.face]), (double)(p_145863_2_ * (float)Facing.offsetsYForSide[this.face]), (double)(p_145863_2_ * (float)Facing.offsetsZForSide[this.face]));
                    if (var6 instanceof EntityPlayer)
                    {
                    this.worldObj.playSoundAtEntity(var6, "random.boing", 0.8F + rand.nextInt(20)*0.1F, 1.0F);
                    }
                    this.launchEntity(var6, ((float)Facing.offsetsXForSide[this.face]), ((float)Facing.offsetsYForSide[this.face]), ((float)Facing.offsetsZForSide[this.face]));
                }

                this.field_145871_o.clear();
            }
        }
    }

    public void clearPistonTileEntity()
    {
        if (this.progress < 1.0F && this.worldObj != null)
        {
            this.progress = this.last_progress = 1.0F;
            this.worldObj.removeTileEntity(this.coordX, this.coordY, this.coordZ);
            this.invalidate();

            if (this.worldObj.getBlock(this.coordX, this.coordY, this.coordZ) == Blocks.piston_extension)
            {
                this.worldObj.setBlock(this.coordX, this.coordY, this.coordZ, this.theBlock, this.data, 3);
                this.worldObj.func_147460_e(this.coordX, this.coordY, this.coordZ, this.theBlock);
            }
        }
    }

    public void updateEntity()
    {
        this.progress = this.last_progress;
        
        if (this.progress >= 1.0F)
        {
            this.moveCollidedEntities(1.0F, 0.25F);
            this.worldObj.removeTileEntity(this.coordX, this.coordY, this.coordZ);
            this.invalidate();

            if (this.worldObj.getBlock(this.coordX, this.coordY, this.coordZ) == Blocks.piston_extension)
            {
                this.worldObj.setBlock(this.coordX, this.coordY, this.coordZ, this.theBlock, this.data, 3);
                this.worldObj.func_147460_e(this.coordX, this.coordY, this.coordZ, this.theBlock);
            }
        }
        else
        {
            this.last_progress += 0.5F;

            if (this.last_progress >= 1.0F)
            {
                this.last_progress = 1.0F;
            }

            if (this.extending)
            {
            	if(theBlock instanceof BlockFalling)
            	{
            			this.launchBlock();
            	}
                this.moveCollidedEntities(this.last_progress, this.last_progress - this.progress + 0.0625F);
            }
        }
    }
    
    private void launchEntity(Entity entity, float vx, float vy, float vz)
    {
    	entity.motionX += vx;
    	entity.motionY += vy + 0.1F;
    	entity.motionZ += vz;
    }
    
    private void launchBlock()
    {
		EntityFallingBlock sand = new EntityFallingBlock(this.worldObj, this.coordX+0.5, this.coordY+0.5, this.coordZ+0.5, theBlock);
				
		sand.isLaunched = true;
		
		if(!this.worldObj.isClient)
		{
			this.worldObj.spawnEntityInWorld(sand);
		}
	    this.worldObj.setBlockToAir(this.coordX, this.coordY, this.coordZ);
    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        super.readFromNBT(p_145839_1_);
        this.theBlock = Block.getBlockById(p_145839_1_.getInteger("blockId"));
        this.data = p_145839_1_.getInteger("blockData");
        this.face = p_145839_1_.getInteger("facing");
        this.progress = this.last_progress = p_145839_1_.getFloat("progress");
        this.extending = p_145839_1_.getBoolean("extending");
    }

    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        super.writeToNBT(p_145841_1_);
        p_145841_1_.setInteger("blockId", Block.getIdFromBlock(this.theBlock));
        p_145841_1_.setInteger("blockData", this.data);
        p_145841_1_.setInteger("facing", this.face);
        p_145841_1_.setFloat("progress", this.progress);
        p_145841_1_.setBoolean("extending", this.extending);
    }
}
