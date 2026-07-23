package net.minecraft.block;

import java.util.Random;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityOven;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockMillingStone extends BlockFurnace {

	public BlockMillingStone(boolean p_i45407_1_) 
	{
		super(p_i45407_1_);
		this.setTickRandomly(true);
	}

    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        this.blockIcon = p_149651_1_.registerIcon("stone_slab_side");
        this.field_149936_O = p_149651_1_.registerIcon(this.isLit ? "stone_slab_side" : "stone_slab_side");
        this.field_149935_N = p_149651_1_.registerIcon("stone_slab_top");
    }
    
    public int tickRate(World world)
    {
    	return 4;
    }
    
    public void updateTick(World world, int x, int y, int z, Random rand) 
    {
		if(world.getBlock(x, y+1, z) == Block.getBlockById(203))
		{
	        world.setBlockMetadataWithNotify(x, y, z, 1, 2);
		}
		else world.setBlockMetadataWithNotify(x, y, z, 0, 2);
		
    	for(int i = -5; i < 5; i++)
    	{
        	for(int j = -5; j < 5; j++)
        	{
            	for(int k = -5; k < 5; k++)
            	{
            		if(world.getBlock(x, y+1, z) == Block.getBlockById(203))
            		{
            	        world.setBlockMetadataWithNotify(x, y, z, 1, 2);
            	        break;
            		}
            		else world.setBlockMetadataWithNotify(x, y, z, 0, 2);
            	}
        	}
    	}
    }
    
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer p_149727_5_, int p_149727_6_, float p_149727_7_, float p_149727_8_, float p_149727_9_)
    {
    	System.out.println(world.getBlockMetadata(x, y, z));
    	
        if (world.isClient)
        {
            return true;
        }
        else
        {
            TileEntityOven var10 = (TileEntityOven)world.getTileEntity(x, y, z);

            if (var10 != null)
            {
                p_149727_5_.displayGUIFurnace(var10);
            }

            return true;
        }
    }
    
    public int getRenderType()
    {
        return 48;
    }
    
    public boolean isOpaqueCube()
    {
    	return false;
    }
    
    public boolean renderAsNormalBlock()
    {
    	return false;
    }
    
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase p_149689_5_, ItemStack p_149689_6_)
    {
		if(world.getBlock(x, y+1, z) == Block.getBlockById(203))
		{
	        world.setBlockMetadataWithNotify(x, y, z, 1, 2);
		}
		else world.setBlockMetadataWithNotify(x, y, z, 0, 2);
		
        if (p_149689_6_.hasDisplayName())
        {
            ((TileEntityOven)world.getTileEntity(x, y, z)).func_145951_a(p_149689_6_.getDisplayName());
        }
    }
    
    public void breakBlock(World p_149749_1_, int p_149749_2_, int p_149749_3_, int p_149749_4_, Block p_149749_5_, int p_149749_6_)
    {
        if (!field_149934_M)
        {
            TileEntityOven var7 = (TileEntityOven)p_149749_1_.getTileEntity(p_149749_2_, p_149749_3_, p_149749_4_);

            if (var7 != null)
            {
                for (int var8 = 0; var8 < var7.getSizeInventory(); ++var8)
                {
                    ItemStack var9 = var7.getStackInSlot(var8);

                    if (var9 != null)
                    {
                        float var10 = this.field_149933_a.nextFloat() * 0.8F + 0.1F;
                        float var11 = this.field_149933_a.nextFloat() * 0.8F + 0.1F;
                        float var12 = this.field_149933_a.nextFloat() * 0.8F + 0.1F;

                        while (var9.stackSize > 0)
                        {
                            int var13 = this.field_149933_a.nextInt(21) + 10;

                            if (var13 > var9.stackSize)
                            {
                                var13 = var9.stackSize;
                            }

                            var9.stackSize -= var13;
                            EntityItem var14 = new EntityItem(p_149749_1_, (double)((float)p_149749_2_ + var10), (double)((float)p_149749_3_ + var11), (double)((float)p_149749_4_ + var12), new ItemStack(var9.getItem(), var13, var9.getItemDamage()));

                            if (var9.hasTagCompound())
                            {
                                var14.getEntityItem().setTagCompound((NBTTagCompound)var9.getTagCompound().copy());
                            }

                            float var15 = 0.05F;
                            var14.motionX = (double)((float)this.field_149933_a.nextGaussian() * var15);
                            var14.motionY = (double)((float)this.field_149933_a.nextGaussian() * var15 + 0.2F);
                            var14.motionZ = (double)((float)this.field_149933_a.nextGaussian() * var15);
                            p_149749_1_.spawnEntityInWorld(var14);
                        }
                    }
                }

                p_149749_1_.func_147453_f(p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_);
            }
        }

        super.breakBlock(p_149749_1_, p_149749_2_, p_149749_3_, p_149749_4_, p_149749_5_, p_149749_6_);
    }
    
    public static void func_149931_a(boolean p_149931_0_, World p_149931_1_, int p_149931_2_, int p_149931_3_, int p_149931_4_)
    {
    	
    }
    
    public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_)
    {
        return new TileEntityOven();
    }
}
