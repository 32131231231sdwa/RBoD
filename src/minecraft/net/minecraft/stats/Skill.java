package net.minecraft.stats;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.StatCollector;

public class Skill extends StatBase {
	
    /**
     * Is the column (related to center of achievement gui, in 24 pixels unit) that the achievement will be displayed.
     */
    public final int displayColumn;

    /**
     * Is the row (related to center of achievement gui, in 24 pixels unit) that the achievement will be displayed.
     */
    public final int displayRow;

    /**
     * Holds the parent achievement, that must be taken before this achievement is avaiable.
     */
    public final Skill parentSkill;

    /**
     * Holds the description of the achievement, ready to be formatted and/or displayed.
     */
    private final String skillDescription;

    /**
     * Holds a string formatter for the achievement, some of then needs extra dynamic info - like the key used to open
     * the inventory.
     */
    private IStatStringFormat statStringFormatter;

    /**
     * Holds the ItemStack that will be used to draw the achievement into the GUI.
     */
    public final ItemStack theItemStack;
    
    public Skill(String p_i46327_1_, String p_i46327_2_, int p_i46327_3_, int p_i46327_4_, Item p_i46327_5_, Skill p_i46327_6_, int cost)
    {
        this(p_i46327_1_, p_i46327_2_, p_i46327_3_, p_i46327_4_, new ItemStack(p_i46327_5_), p_i46327_6_, cost);
    }

    public Skill(String p_i45301_1_, String p_i45301_2_, int p_i45301_3_, int p_i45301_4_, Block p_i45301_5_, Skill p_i45301_6_, int cost)
    {
        this(p_i45301_1_, p_i45301_2_, p_i45301_3_, p_i45301_4_, new ItemStack(p_i45301_5_), p_i45301_6_, cost);
    }
    
    public String getDescription()
    {
        return this.statStringFormatter != null ? this.statStringFormatter.formatString(StatCollector.translateToLocal(this.skillDescription)) : StatCollector.translateToLocal(this.skillDescription);
    }
    
    public int level = 0;
    public int cost = 0;
    
    public Skill(String p_i45302_1_, String p_i45302_2_, int p_i45302_3_, int p_i45302_4_, ItemStack p_i45302_5_, Skill p_i45302_6_, int cost)
    {
        super(p_i45302_1_, new ChatComponentTranslation(p_i45302_1_, new Object[0]));
        this.theItemStack = p_i45302_5_;
        this.skillDescription = p_i45302_2_;
        this.displayColumn = p_i45302_3_;
        this.displayRow = p_i45302_4_;
        this.cost = cost;

        if (p_i45302_3_ < AchievementList.minDisplayColumn)
        {
            AchievementList.minDisplayColumn = p_i45302_3_;
        }

        if (p_i45302_4_ < AchievementList.minDisplayRow)
        {
            AchievementList.minDisplayRow = p_i45302_4_;
        }

        if (p_i45302_3_ > AchievementList.maxDisplayColumn)
        {
            AchievementList.maxDisplayColumn = p_i45302_3_;
        }

        if (p_i45302_4_ > AchievementList.maxDisplayRow)
        {
            AchievementList.maxDisplayRow = p_i45302_4_;
        }

        this.parentSkill = p_i45302_6_;
    }
    
    public void setLevel(int i)
    {
    	this.level = i;
    }
    
    public int getTotalCost()
    {
    	int newCost = cost + cost*level/15;
    	return newCost;
    }
    
    public void setNewCost(int costIn)
    {
    	this.cost = costIn;
    }
    
    public Skill registerStat()
    {
        super.registerStat();
        return this;
    }
}
