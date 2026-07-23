package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityAnimal;
import net.minecraft.world.World;

public class BlockAnimal extends BlockContainer {

	private final int animalType;
	private final boolean isAlive;
	
	public BlockAnimal(int type, boolean isAlive) 
	{
		super(Material.cloth);
		this.animalType = type;
		this.isAlive = true;
	}
	
    public int getRenderType()
    {
    	return 22;
    }
    
    public boolean isAnimalAlive()
    {
    	return this.isAlive;
    }
    
    public boolean isOpaqueCube()
    {
    	return false;
    }
    
    public boolean renderAsNormalBlock()
    {
    	return false;
    }
    
    public boolean canPlaceBlockAt(World p_149742_1_, int p_149742_2_, int p_149742_3_, int p_149742_4_)
    {
        return this.isAlive ? true : p_149742_1_.getBlock(p_149742_2_, p_149742_3_, p_149742_4_).blockMaterial.isReplaceable();
    }

	public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) 
	{
		return new TileEntityAnimal(animalType);
	}
	
    public void onBlockDestroyedByPlayer(World world, int x, int y, int z, int p_149664_5_) 
    {
    	if(this.isInWater(world, x, y, z, 16) && !this.isOpaqueCube())
    		world.setBlock(x, y, z, Blocks.flowing_water);
    	
    	if(this.animalType == 2 && !world.isClient)
    	{
    		EntityItem item = new EntityItem(world);	
    		item.setEntityItemStack(new ItemStack(Items.beef));
    		int counter = world.rand.nextInt(3) + 1;
    		for(int i = 0; i < counter; i ++)
    		{
	    		world.spawnEntityInWorld(item);
    		}
    	}
    }

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random rand)
    {
    	switch (animalType)
    	{
    	case 1:
    		return 1;
    	case 3:
    		return 1;
    	default:
    		return rand.nextInt(3);
    	}
    }

    public Item getItemDropped(int p_149650_1_, Random rand, int p_149650_3_)
    {
    	switch (animalType)
    	{
    	case 0:
    		return Items.porkchop;
    	case 1:
    		return Item.getItemFromBlock(Blocks.wool);
    	case 2:
    		return rand.nextInt(2) == 0 ? Items.leather : Items.beef;
    	case 3:
    		return Items.chicken;
    	case 4:
    		return Items.dye;
    	default:
    		return super.getItemDropped(p_149650_1_, rand, p_149650_3_);
    	}
    }
}
