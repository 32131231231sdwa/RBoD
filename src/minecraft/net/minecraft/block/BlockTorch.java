package net.minecraft.block;

import java.util.Random;











import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class BlockTorch extends Block
{
    private static final String __OBFID = "CL_00000325";
    private boolean field_150113_q;
    private int timeUntilNextBlowOut;
    Random rand = new Random();

    protected BlockTorch()
    {
    	super(Material.circuits);
    	this.field_150113_q = true;
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.timeUntilNextBlowOut= 160 + rand.nextInt(80);
    }

    /**
     * Returns a bounding box from the pool of bounding boxes (this means this box can change after the pool has been
     * cleared to be reused)
     */
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
        return 2;
    }
    
    public void updateTick(World world, int x, int y, int z, Random rand)
    {
    	this.checkAndChangeBlock(world, x, y, z);
        super.updateTick(world, x, y, z, rand);
    }
    
    public boolean canRun(World world, int x, int y, int z)
    {
        return world.getClosestPlayer((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D, 16D) == null;
    }
    
    protected void spawnAnimal(World world, int x, int y, int z, Random rand)
    {
    	if(world.getBlock(x, y-1, z) == Blocks.limegrass && rand.nextInt(1) == 0)
    	{
			EntityAnimal mob = (EntityAnimal) spawnCreature(world, 90, x, y, z);
	    	mob.setTemp(true);
    	}
    	for(int i = -5; i < 5; i ++)
    		for(int j = -5; j < 5; j++)
    		{
    			if(world.getBlock(x+i, y-1, z+i) == Blocks.limegrass)
    				if (rand.nextInt(8) == 0)
    					{
    					EntityAnimal mob = (EntityAnimal) spawnCreature(world, 90, x, y, z);
    			    	mob.setTemp(true);
    				}
    		}
    }
    
    public static Entity spawnCreature(World p_77840_0_, int p_77840_1_, double p_77840_2_, double p_77840_4_, double p_77840_6_)
    {
        if (!EntityList.entityEggs.containsKey(Integer.valueOf(p_77840_1_)))
        {
            return null;
        }
        else
        {
            Entity var8 = null;
            Random rand = new Random();

            for (int var9 = 0; var9 < 1; ++var9)
            {
                var8 = EntityList.createEntityByID(p_77840_1_+rand.nextInt(4), p_77840_0_);

                if (var8 != null && var8 instanceof EntityLivingBase)
                {
                    EntityLiving var10 = (EntityLiving)var8;
                    var8.setLocationAndAngles(p_77840_2_, p_77840_4_, p_77840_6_, MathHelper.wrapAngleTo180_float(p_77840_0_.rand.nextFloat() * 360.0F), 0.0F);
                    var10.rotationYawHead = var10.rotationYaw;
                    var10.renderYawOffset = var10.rotationYaw;
                    var10.onSpawnWithEgg((IEntityLivingData)null);
                    p_77840_0_.spawnEntityInWorld(var8);
                    var10.playLivingSound();
                }
            }

            return var8;
        }
    }
    
    protected void checkAndChangeBlock(World currentworld, int x, int y, int z)
    {
        double d0 = (double)x + rand.nextDouble() * 0.6D + 0.2D;
        double d1 = (double)y + rand.nextDouble() * 0.6D + 0.2D;
        double d2 = (double)z + rand.nextDouble() * 0.6D + 0.2D;
        if (!this.canBlockStay(currentworld, x, y, z) || currentworld.isRaining() && currentworld.canBlockSeeTheSky(x, y, z) && currentworld.getBlock(x, y, z) == Blocks.torch
        		&& currentworld.canLightningStrikeAt(x, y, z))
        {
        	currentworld.spawnParticle("largesmoke", d0, d1, d2, 0.0D, 0.5D, 0.0D);
            currentworld.setBlock(x, y, z, Blocks.torch_off, currentworld.getBlockMetadata(x, y, z), 2);
			currentworld.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D, "random.fizz", 1.0F, rand.nextFloat() * 0.4F + 0.8F);
            for (int l = 0; l < 5; ++l)
            {
                currentworld.spawnParticle("smoke", d0, d1, d2, 0.0D, 0.5D, 0.0D);
            }
        }
        
        if (--timeUntilNextBlowOut <= 0 && currentworld.getBlock(x, y, z) != Blocks.torch_off && this!=Blocks.lantern)
        {      
        	currentworld.spawnParticle("largesmoke", d0, d1, d2, 0.0D, 0.5D, 0.0D);
        	currentworld.setBlock(x, y, z, Blocks.torch_off, currentworld.getBlockMetadata(x, y, z), 2);
        	currentworld.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D, "random.fizz", 1.0F, rand.nextFloat() * 0.4F + 0.8F);
        	currentworld.spawnParticle("largesmoke", d0, d1, d2, 0.0D, 0.5D, 0.0D);
            this.timeUntilNextBlowOut= 160 + rand.nextInt(80);
        }
    }
    

    private boolean func_150107_m(World p_150107_1_, int p_150107_2_, int p_150107_3_, int p_150107_4_)
    {
        if (World.doesBlockHaveSolidTopSurface(p_150107_1_, p_150107_2_, p_150107_3_, p_150107_4_))
        {
            return true;
        }
        if(p_150107_1_.getBlock(p_150107_2_, p_150107_3_, p_150107_4_) instanceof BlockSlab) return true;
        else
        {
            Block var5 = p_150107_1_.getBlock(p_150107_2_, p_150107_3_, p_150107_4_);
            return var5 == Blocks.fence || var5 == Blocks.nether_brick_fence || var5 == Blocks.glass || var5 == Blocks.cobblestone_wall;
        }
    }

    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
        return p_149742_1_.isBlockNormalCubeDefault(p_149742_2_ - 1, p_149742_3_, p_149742_4_, true) ? true : (p_149742_1_.isBlockNormalCubeDefault(p_149742_2_ + 1, p_149742_3_, p_149742_4_, true) ? true : (p_149742_1_.isBlockNormalCubeDefault(p_149742_2_, p_149742_3_, p_149742_4_ - 1, true) ? true : (p_149742_1_.isBlockNormalCubeDefault(p_149742_2_, p_149742_3_, p_149742_4_ + 1, true) ? true : this.func_150107_m(p_149742_1_, p_149742_2_, p_149742_3_ - 1, p_149742_4_))));
    }

    public int onBlockPlaced(World p_149660_1_, int p_149660_2_, int p_149660_3_, int p_149660_4_, int p_149660_5_, float p_149660_6_, float p_149660_7_, float p_149660_8_, int p_149660_9_)
    {
        int var10 = p_149660_9_;

        if (p_149660_5_ == 1 && this.func_150107_m(p_149660_1_, p_149660_2_, p_149660_3_ - 1, p_149660_4_))
        {
            var10 = 5;
        }

        if (p_149660_5_ == 2 && p_149660_1_.isBlockNormalCubeDefault(p_149660_2_, p_149660_3_, p_149660_4_ + 1, true))
        {
            var10 = 4;
        }

        if (p_149660_5_ == 3 && p_149660_1_.isBlockNormalCubeDefault(p_149660_2_, p_149660_3_, p_149660_4_ - 1, true))
        {
            var10 = 3;
        }

        if (p_149660_5_ == 4 && p_149660_1_.isBlockNormalCubeDefault(p_149660_2_ + 1, p_149660_3_, p_149660_4_, true))
        {
            var10 = 2;
        }

        if (p_149660_5_ == 5 && p_149660_1_.isBlockNormalCubeDefault(p_149660_2_ - 1, p_149660_3_, p_149660_4_, true))
        {
            var10 = 1;
        }

        return var10;
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
        Random rand = new Random();
		double d0;
        double d1;
        double d2;
        if (p_149727_5_.getCurrentEquippedItem() != null && p_149727_5_.getCurrentEquippedItem().getItem() instanceof ItemFlintAndSteel && this!=Blocks.lantern)
        {
			int l1 = world.getBlockMetadata(x, y, z);
            world.playSoundEffect((double)x + 0.5D, (double)y + 0.5D, (double)z + 0.5D, "fire.ignite", 1.0F, rand.nextFloat() * 0.4F + 0.8F);
			world.setBlock(x, y, z, Blocks.torch, l1, 4);
			
            for (int i = 0; i < 5; ++i)
            {
                d0 = (double)x + rand.nextDouble() * 0.6D + 0.2D;
                d1 = (double)y + rand.nextDouble() * 0.6D + 0.2D;
                d2 = (double)z + rand.nextDouble() * 0.6D + 0.2D;
                world.spawnParticle("smoke", d0, d1, d2, 0.0D, 0.0D, 0.0D);
                world.spawnParticle("flame", d0, d1, d2, 0.0D, 0.0D, 0.0D);
                
                p_149727_5_.getCurrentEquippedItem().damageItem(1, p_149727_5_);
            }
            return true;
        }
        else
        {
            return super.onBlockActivated(world, x, y, z, p_149727_5_, p_149727_6_, p_149727_7_, p_149727_8_, p_149727_9_);
        }
    }

    /**
     * Ticks the block if it's been scheduled
     */


    public void onBlockAdded(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_)
    {
        if (p_149726_1_.getBlockMetadata(p_149726_2_, p_149726_3_, p_149726_4_) == 0)
        {
            if (p_149726_1_.isBlockNormalCubeDefault(p_149726_2_ - 1, p_149726_3_, p_149726_4_, true))
            {
                p_149726_1_.setBlockMetadataWithNotify(p_149726_2_, p_149726_3_, p_149726_4_, 1, 2);
            }
            else if (p_149726_1_.isBlockNormalCubeDefault(p_149726_2_ + 1, p_149726_3_, p_149726_4_, true))
            {
                p_149726_1_.setBlockMetadataWithNotify(p_149726_2_, p_149726_3_, p_149726_4_, 2, 2);
            }
            else if (p_149726_1_.isBlockNormalCubeDefault(p_149726_2_, p_149726_3_, p_149726_4_ - 1, true))
            {
                p_149726_1_.setBlockMetadataWithNotify(p_149726_2_, p_149726_3_, p_149726_4_, 3, 2);
            }
            else if (p_149726_1_.isBlockNormalCubeDefault(p_149726_2_, p_149726_3_, p_149726_4_ + 1, true))
            {
                p_149726_1_.setBlockMetadataWithNotify(p_149726_2_, p_149726_3_, p_149726_4_, 4, 2);
            }
            else if (this.func_150107_m(p_149726_1_, p_149726_2_, p_149726_3_ - 1, p_149726_4_))
            {
                p_149726_1_.setBlockMetadataWithNotify(p_149726_2_, p_149726_3_, p_149726_4_, 5, 2);
            }
        }

        this.func_150109_e(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_);
    }

    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        this.func_150108_b(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_, p_149695_5_);
    }

    protected boolean func_150108_b(World p_150108_1_, int p_150108_2_, int p_150108_3_, int p_150108_4_, Block p_150108_5_)
    {
        if (this.func_150109_e(p_150108_1_, p_150108_2_, p_150108_3_, p_150108_4_))
        {
            int var6 = p_150108_1_.getBlockMetadata(p_150108_2_, p_150108_3_, p_150108_4_);
            boolean var7 = false;

            if (!p_150108_1_.isBlockNormalCubeDefault(p_150108_2_ - 1, p_150108_3_, p_150108_4_, true) && var6 == 1)
            {
                var7 = true;
            }

            if (!p_150108_1_.isBlockNormalCubeDefault(p_150108_2_ + 1, p_150108_3_, p_150108_4_, true) && var6 == 2)
            {
                var7 = true;
            }

            if (!p_150108_1_.isBlockNormalCubeDefault(p_150108_2_, p_150108_3_, p_150108_4_ - 1, true) && var6 == 3)
            {
                var7 = true;
            }

            if (!p_150108_1_.isBlockNormalCubeDefault(p_150108_2_, p_150108_3_, p_150108_4_ + 1, true) && var6 == 4)
            {
                var7 = true;
            }

            if (!this.func_150107_m(p_150108_1_, p_150108_2_, p_150108_3_ - 1, p_150108_4_) && var6 == 5)
            {
                var7 = true;
            }

            if (var7)
            {
                this.dropBlockAsItem(p_150108_1_, p_150108_2_, p_150108_3_, p_150108_4_, p_150108_1_.getBlockMetadata(p_150108_2_, p_150108_3_, p_150108_4_), 0);
                p_150108_1_.setBlockToAir(p_150108_2_, p_150108_3_, p_150108_4_);
                return true;
            }
            else
            {
                return false;
            }
        }
        else
        {
            return true;
        }
    }

    protected boolean func_150109_e(World p_150109_1_, int p_150109_2_, int p_150109_3_, int p_150109_4_)
    {
        if (!this.canPlaceBlockAt(p_150109_1_, p_150109_2_, p_150109_3_, p_150109_4_))
        {
            if (p_150109_1_.getBlock(p_150109_2_, p_150109_3_, p_150109_4_) == this)
            {
                this.dropBlockAsItem(p_150109_1_, p_150109_2_, p_150109_3_, p_150109_4_, p_150109_1_.getBlockMetadata(p_150109_2_, p_150109_3_, p_150109_4_), 0);
                p_150109_1_.setBlockToAir(p_150109_2_, p_150109_3_, p_150109_4_);
            }

            return false;
        }
        else
        {
            return true;
        }
    }

    public MovingObjectPosition collisionRayTrace(World world, int x, int y, int z, Vec3 p_149731_5_, Vec3 p_149731_6_)
    {
        int var7 = world.getBlockMetadata(x, y, z) & 7;
        float f = 0.15F;

        if (var7 == 1)
        {
            this.setBlockBounds(0.0F, 0.2F, 0.5F - f, f * 2.0F, 0.8F, 0.5F + f);
        }
        else if (var7 == 2)
        {
            this.setBlockBounds(1.0F - f * 2.0F, 0.2F, 0.5F - f, 1.0F, 0.8F, 0.5F + f);
        }
        else if (var7 == 3)
        {
            this.setBlockBounds(0.5F - f, 0.2F, 0.0F, 0.5F + f, 0.8F, f * 2.0F);
        }
        else if (var7 == 4)
        {
            this.setBlockBounds(0.5F - f, 0.2F, 1.0F - f * 2.0F, 0.5F + f, 0.8F, 1.0F);
        }
        else
        {
            boolean flag = true;
            if(world.getBlock(x, y-1, z) instanceof BlockSlab
            		&& (world.getBlockMetadata(x, y-1, z) & 8) == 0){
            	BlockSlab slab = (BlockSlab)world.getBlock(x, y-1, z);
            	if(!slab.field_150004_a )
            	{
            		flag = false;
            	}
            }
            
        	if(!flag){
        		f = 0.1F;
	            this.setBlockBounds(0.5F - f, -0.5F, 0.5F - f, 0.5F + f, 0.1F, 0.5F + f);
        	}
        	else
        	{
        		f = 0.1F;
                this.setBlockBounds(0.5F - f, 0.0F, 0.5F - f, 0.5F + f, 0.6F, 0.5F + f);
        	}
        }

        return super.collisionRayTrace(world, x, y, z, p_149731_5_, p_149731_6_);
    }

    /**
     * A randomly called display update to be able to add particles or other items for display
     */
    public void randomDisplayTick(World w, int x, int y, int z, Random rand)
    {
        int l = w.getBlockMetadata(x, y, z);
        double d0 = (double)((float)x + 0.5F);
        double d1 = (double)((float)y + 0.7F);
        double d2 = (double)((float)z + 0.5F);
        double d3 = 0.2199999988079071D;
        double d4 = 0.27000001072883606D;

        if(!(this.getLightValue() == 0.0F) && this!=Blocks.lantern){
        if (l == 1)
        {
            w.spawnParticle("smoke", d0 - d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
            w.spawnParticle("flame", d0 - d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
        }
        else if (l == 2)
        {
            w.spawnParticle("smoke", d0 + d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
            w.spawnParticle("flame", d0 + d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
        }
        else if (l == 3)
        {
            w.spawnParticle("smoke", d0, d1 + d3, d2 - d4, 0.0D, 0.0D, 0.0D);
            w.spawnParticle("flame", d0, d1 + d3, d2 - d4, 0.0D, 0.0D, 0.0D);
        }
        else if (l == 4)
        {
            w.spawnParticle("smoke", d0, d1 + d3, d2 + d4, 0.0D, 0.0D, 0.0D);
            w.spawnParticle("flame", d0, d1 + d3, d2 + d4, 0.0D, 0.0D, 0.0D);
        }
        else
        {
        	if(w.getBlock(x, y-1, z) instanceof BlockSlab
        			&& (w.getBlockMetadata(x, y-1, z) & 8) == 0
        			&& !w.getBlock(x, y-1, z).isOpaqueCube()){
	            w.spawnParticle("smoke", d0, d1 - 0.5D, d2, 0.0D, 0.0D, 0.0D);
	            w.spawnParticle("flame", d0, d1 - 0.5D, d2, 0.0D, 0.0D, 0.0D);
        	}
            else
            {
	            w.spawnParticle("smoke", d0, d1, d2, 0.0D, 0.0D, 0.0D);
	            w.spawnParticle("flame", d0, d1, d2, 0.0D, 0.0D, 0.0D);
            }
        }
        
        if(rand.nextInt(100) == 0 && w.getBlock(x, y, z) == Blocks.torch)
        {
        	w.playSound((double)x, (double)y, (double)z, "block.torch", 0.2F + rand.nextFloat() * 0.2F, 0.9F + rand.nextFloat() * 0.15F, false);
        }
        
        
        if(!(this.getLightValue() == 0.0F) && w.isRaining() && w.canBlockSeeTheSky(x, y, z)
        		&& w.canLightningStrikeAt(x, y, z)){
            if (l == 1)
            {
                w.spawnParticle("largesmoke", d0 - d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
            }
            else if (l == 2)
            {
                w.spawnParticle("largesmoke", d0 + d4, d1 + d3, d2, 0.0D, 0.0D, 0.0D);
            }
            else if (l == 3)
            {
                w.spawnParticle("largesmoke", d0, d1 + d3, d2 - d4, 0.0D, 0.0D, 0.0D);
            }
            else if (l == 4)
            {
                w.spawnParticle("largesmoke", d0, d1 + d3, d2 + d4, 0.0D, 0.0D, 0.0D);
            }
            else
            {
                w.spawnParticle("largesmoke", d0, d1, d2, 0.0D, 0.0D, 0.0D);
            }
            
            w.playSoundEffect(d0, d1, d2, "random.fizz", 1.0F, 1.0F);
        }

        }
        else if (this!=Blocks.torch_off)
        {
            int var6 = w.getBlockMetadata(x, y, z);
            double var7 = (double)((float)x + 0.5F) + (double)(rand.nextFloat() - 0.5F) * 0.2D;
            double var9 = (double)((float)y + 0.5F) + (double)(rand.nextFloat() - 0.5F) * 0.8D;
            double var11 = (double)((float)z + 0.5F) + (double)(rand.nextFloat() - 0.5F) * 0.2D;
            double var13 = 0.2199999988079071D;
            double var15 = 0.27000001072883606D;

            if (var6 == 1)
            {
                w.spawnParticle("glowdust", var7 - var15, var9 + var13, var11, 0.0D, 0.0D, 0.0D);
            }
            else if (var6 == 2)
            {
                w.spawnParticle("glowdust", var7 + var15, var9 + var13, var11, 0.0D, 0.0D, 0.0D);
            }
            else if (var6 == 3)
            {
                w.spawnParticle("glowdust", var7, var9 + var13, var11 - var15, 0.0D, 0.0D, 0.0D);
            }
            else if (var6 == 4)
            {
                w.spawnParticle("glowdust", var7, var9 + var13, var11 + var15, 0.0D, 0.0D, 0.0D);
            }
            else
            {
                w.spawnParticle("glowdust", var7, var9, var11, 0.0D, 0.0D, 0.0D);
            }
        }
    }
    
    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
    	if(this == Blocks.torch) return Item.getItemFromBlock(Blocks.torch_off);
    	else return Item.getItemFromBlock(this);
    }

    public Item getItem(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_)
    {
        return Item.getItemFromBlock(Blocks.torch_off);
    }
    
    public boolean isAssociatedBlock(Block p_149667_1_)
    {
        return p_149667_1_ == Blocks.torch_off || p_149667_1_ == Blocks.torch;
    }
}
