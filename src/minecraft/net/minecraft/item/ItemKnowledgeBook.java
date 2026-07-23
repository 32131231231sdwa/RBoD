package net.minecraft.item;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.World;

public class ItemKnowledgeBook extends ItemEditableBook {
	
	public void onCreated(ItemStack book, World p_77622_2_, EntityPlayer player) 
	{
		book.setTagInfo("unlocks", new NBTTagString(player.getString()));
	}
	
    public ItemStack onItemRightClick(ItemStack book, World p_77659_2_, EntityPlayer p_77659_3_)
    {
        //p_77659_3_.displayGUIBook(p_77659_1_);
    	NBTTagCompound var5 = book.getTagCompound();
    	p_77659_3_.addExperience(var5.getInteger("skills"));
    	p_77659_3_.activateLectern();
    	--book.stackSize;
        return book;
    }
    
    public void addInformation(ItemStack book, EntityPlayer p_77624_2_, List p_77624_3_, boolean p_77624_4_)
    {
    	NBTTagCompound var5 = book.getTagCompound();
    	String var6 = var5.getString("unlocks");
    	int skills = var5.getInteger("skills");
        p_77624_3_.add("Skill points: " + skills);
    }

}
