package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class BlockSponge extends Block
{
    private static final String __OBFID = "CL_00000311";

    protected BlockSponge()
    {
        super(Material.sponge);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setTickRandomly(true);
    }
    
    public int tickRate()
    {
        return 1;
    }
    
    public void updateTick(World p_149957_1_, int x, int y, int z, Random p_149674_5_)
    {
    	p_149957_1_.scheduleBlockUpdate(x, y, z, this, 1);
    	this.checkAndChangeBlock(p_149957_1_, x, y, z);
        super.updateTick(p_149957_1_, x, y, z, p_149674_5_);
    }
    
    public void onBlockAdded(World currentworld, int x, int y, int z)
    {
    	currentworld.scheduleBlockUpdate(x, y, z, this, 1);
    	this.checkAndChangeBlock(currentworld, x, y, z);
    }
    
    protected void checkAndChangeBlock(World currentworld, int x, int y, int z)
    {
    	int i1=x, j1=y, k1=z;
		for(int j=0; j>=-2 && currentworld.getBlock(x, y+1, z)!=Blocks.sand; j--){
			for(int a=0; a<=2; a++){
    			for(int i=0; i>=-2; i--){
    				for(int b=0; b<=2; b++){
    					for(int k=0; k>=-2; k--){
    						for(int c=0; c<=2; c++){
    					
    			i1 = i + x + b;
    			j1 = j + y + a;
    			k1 = k + z + c;
    			if(currentworld.getBlock(x, j1, z+1).getMaterial() == Material.air || currentworld.getBlock(x, j1, z+1).getMaterial() == Material.water){
    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    			} 
    			if(currentworld.getBlock(x+1, j1, z).getMaterial() == Material.air || currentworld.getBlock(x+1, j1, z).getMaterial() == Material.water){
    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    			} 
    			
    			if(currentworld.getBlock(x, j1, z-1).getMaterial() == Material.air || currentworld.getBlock(x, j1, z-1).getMaterial() == Material.water){
    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    			} 
    			if(currentworld.getBlock(x-1, j1, z).getMaterial() == Material.air || currentworld.getBlock(x-1, j1, z).getMaterial() == Material.water){
    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    			} 
    			
    			}
    			}
    				}
    	}
    	}
		}
    			for(int j=0; j>=-2 && currentworld.getBlock(x, y+1, z)!=Blocks.sand; j--){
    					for(int a=0; a<=2; a++){
    		XN:    			for(int i=0; i>=-2; i--){
    		XP:    				for(int b=0; b<=2; b++){
    		ZN:    					for(int k=0; k>=-2; k--){
    		ZP:    						for(int c=0; c<=2; c++){
    		    					
    		    			i1 = i + x + b;
    		    			j1 = j + y + a;
    		    			k1 = k + z + c;
    		    			if(currentworld.getBlock(x, j1, z+1).getMaterial() == Material.air || currentworld.getBlock(x, j1, z+1).getMaterial() == Material.water){
    		    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    		    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    		    			} else break ZP;
    		    			if(currentworld.getBlock(x+1, j1, z).getMaterial() == Material.air || currentworld.getBlock(x+1, j1, z).getMaterial() == Material.water){
    		    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    		    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    		    			} else break XP; 
    		    			
    		    			if(currentworld.getBlock(x, j1, z-1).getMaterial() == Material.air || currentworld.getBlock(x, j1, z-1).getMaterial() == Material.water){
    		    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    		    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    		    			} else break ZN;
    		    			if(currentworld.getBlock(x-1, j1, z).getMaterial() == Material.air || currentworld.getBlock(x-1, j1, z).getMaterial() == Material.water){
    		    			if(currentworld.getBlock(i1, j1, k1).getMaterial() == Material.water)
    		    				currentworld.setBlock(i1, j1, k1, Blocks.air);
    		    			} else break XN;
    		    			
    		    			}
    		    			}
    		    				}
    		    	}
    		    	}
    				}
    }
        
    }