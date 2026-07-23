package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockLectern extends BlockContainer {
	
    private Random random = new Random();
    /** Axis aligned bounding box. */
    public final AxisAlignedBB boundingBox;
    public int height = 1;
    public int meta;

	public BlockLectern() {
		super(Material.wood);
        this.setBlockBounds(0.125F, 0.0F, 0.125F, 0.875F, 1.0F, 0.875F);
        this.boundingBox = AxisAlignedBB.getBoundingBox(0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
	}

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }
	
    public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLiving, ItemStack itemStack)
    {
    	Block l = par1World.getBlock(par2, par3, par4 - 1);
    	Block i1 = par1World.getBlock(par2, par3, par4 + 1);
    	Block j1 = par1World.getBlock(par2 - 1, par3, par4);
    	Block k1 = par1World.getBlock(par2 + 1, par3, par4);
        byte b0 = 0;
        int l1 = MathHelper.floor_double((double)(par5EntityLiving.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;

        if (l1 == 0)
        {
            b0 = 2;
        }

        if (l1 == 1)
        {
            b0 = 3;
        }

        if (l1 == 2)
        {
            b0 = 4;
        }

        if (l1 == 3)
        {
            b0 = 5;
        }

        if (l != this && i1 != this && j1 != this && k1 != this)
        {
            par1World.setBlockMetadataWithNotify(par2, par3, par4, b0, 3);
        }
        else
        {
            if ((l == this || i1 == this) && (b0 == 4 || b0 == 5))
            {
                if (l == this)
                {
                    par1World.setBlockMetadataWithNotify(par2, par3, par4 - 1, b0, 3);
                }
                else
                {
                    par1World.setBlockMetadataWithNotify(par2, par3, par4 + 1, b0, 3);
                }

                par1World.setBlockMetadataWithNotify(par2, par3, par4, b0, 3);
            }

            if ((j1 == this || k1 == this) && (b0 == 2 || b0 == 3))
            {
                if (j1 == this)
                {
                    par1World.setBlockMetadataWithNotify(par2 - 1, par3, par4, b0, 3);
                }
                else
                {
                    par1World.setBlockMetadataWithNotify(par2 + 1, par3, par4, b0, 3);
                }

                par1World.setBlockMetadataWithNotify(par2, par3, par4, b0, 3);
            }
        }
    }

	public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) {
		return new TileEntityLectern();
	}
	
    public int getRenderType()
    {
    	return -1;
    }
    
    public void setBlockBoundsBasedOnState(IBlockAccess par1IBlockAccess, int par2, int par3, int par4)
    {
        this.setBlockBounds(0.125F, 0.0F, 0.125F, 0.875F, 1.2F, 0.875F);
    }
    
    public boolean onBlockActivated(World par1World, int par2, int par3, int par4, EntityPlayer par5EntityPlayer, int par6, float par7, float par8, float par9)
    {
    	ItemStack book = par5EntityPlayer.getCurrentEquippedItem();
    	if(book != null)
    	{
    		if((book.getItem() == Items.book || book.getItem() == Items.knowledge_book) && book.stackSize == 1)
    		{
    			ItemStack book2 = new ItemStack(Items.knowledge_book);
    			book2.setTagInfo("skills", new NBTTagInt(par5EntityPlayer.experienceTotal));
    			par5EntityPlayer.experienceTotal = 0;
    			par5EntityPlayer.inventory.addItemStackToInventory(book2);
    			--book.stackSize;
    		}
    	}
    	par5EntityPlayer.activateLectern();
        return true;
    }
    
    public int quantityDropped(Random random)
    {
        return 1;
    }
    
    public class TileEntityLectern extends TileEntity
    {
    	public TileEntityLectern()
    	{
    		super();
    	}
    }
}
