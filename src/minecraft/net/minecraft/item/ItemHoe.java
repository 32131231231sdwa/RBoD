package net.minecraft.item;

import java.util.ArrayList;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class ItemHoe extends Item 
{
    protected Item.ToolMaterial theToolMaterial;
    private static final String __OBFID = "CL_00000039";
    
    private Random rand = new Random();

    public ItemHoe(Item.ToolMaterial p_i45343_1_)
    {
        this.theToolMaterial = p_i45343_1_;
        this.maxStackSize = 1;
        this.setMaxDamage(p_i45343_1_.getMaxUses());
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public Item func_149866_i(){
    	if(this.theToolMaterial.getHarvestLevel() <=1)
    	{
    		if(this.rand.nextInt(25) < 3) return Items.wheat_seeds;
    	}
    	if(this.theToolMaterial.getHarvestLevel() >1)
    	{
    		if(this.rand.nextInt(20) < 3) return Items.wheat_seeds;
    		else if (this.rand.nextInt(100) == 3) return Items.pumpkin_seeds;
    	}
    	if(this.theToolMaterial.getHarvestLevel() == 3)
    	{
    		if(this.rand.nextInt(18) < 3) return Items.wheat_seeds;
    		else if (this.rand.nextInt(50) == 0) return Items.pumpkin_seeds;
    		else if (this.rand.nextInt(100) == 0) return Items.melon_seeds;
    	}
    	
    	return Items.apple;
    }
    
    public Item getItemDropped(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_){
    	return this.func_149866_i();
    }
    
    @Override
    public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int metadata)
    {
        ArrayList<ItemStack> ret = new ArrayList<ItemStack>();
        if (world.rand.nextInt(8) != 0) return ret;
        ItemStack seed = new ItemStack(Items.wheat_seeds);
        if (seed != null) ret.add(seed);
        return ret;
    }
    
    
    public Item getItemDropped(int p_149650_1_, Random rand, int p_149650_3_)
    {
        if (p_149650_3_ > 10)
        {
            p_149650_3_ = 10;
        }
    	return	rand.nextInt(51 - p_149650_3_ * 10) == 0 ? Items.wheat_seeds : null;
    }
    
    public boolean onItemUse(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World world1, int x, int y, int z, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_)
    {
        if (!p_77648_2_.canPlayerEdit(x, y, z, p_77648_7_, p_77648_1_))
        {
            return false;
        }
        else
        {

            Block block = world1.getBlock(x, y, z);

            if (p_77648_7_ != 0 && world1.isAirBlock(x, y+1, z) && (block == Blocks.grass || block == Blocks.dirt || block == Blocks.limegrass))
            {
                float f = rand.nextFloat() * 0.8F + 0.1F;
                float f1 = rand.nextFloat() * 0.8F + 0.1F;
                float f2 = rand.nextFloat() * 0.8F + 0.1F;
            	EntityItem entityitem = new EntityItem(world1, (double)((float)x + f), (double)((float)y + 1 + f1), (double)((float)z + f2), new ItemStack(this.getItemDropped(world1, x, y, z)));
                Block block1 = Blocks.farmland;
                Block block2 = Blocks.dirt;
                world1.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), "item.hoe.till", (block1.stepSound.getVolume() + 1.0F) / 2.0F, block1.stepSound.getPitch() * 0.8F);
                
                if (world1.isClient)
                {
                    return true;
                }
                else
                {
                	if(block == Blocks.limegrass || block == Blocks.grass)
                	{
	                	if (entityitem.getEntityItem().getItem()!=Items.apple)
	                	{
	                	world1.spawnEntityInWorld(entityitem);
	                	}
	                	world1.setBlock(x, y, z, block2);
                	}
                	else
                		world1.setBlock(x, y, z, block1);
             //       this.dropBlockAsItem(world1, x, y, z, block1, 0);
                    p_77648_1_.damageItem(1, p_77648_2_);
                    return true;
                }
            }
            else
            {
                return false;
            }
            
        }
    }
    
    /**
     * Returns True is the item is renderer in full 3D when hold.
     */
    public boolean isFull3D()
    {
        return true;
    }

    /**
     * Returns the name of the material this tool is made from as it is declared in Item.ToolMaterial (meaning diamond
     * would return "EMERALD")
     */
    public String getToolMaterialName()
    {
        return this.theToolMaterial.toString();
    }
}