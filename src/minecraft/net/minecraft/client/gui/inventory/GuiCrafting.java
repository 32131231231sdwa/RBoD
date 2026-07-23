package net.minecraft.client.gui.inventory;

import java.util.ArrayList;
import java.util.List;

import org.lwjgl.opengl.GL11;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class GuiCrafting extends GuiContainer
{
	private CraftBookButton craftBookBtn;
    private NextPageButton pageBtn;
    private RecipeSlot slotBtn;
    private World worldObj;
    private int coordX, coordY, coordZ;
    private boolean hideRecipes = true;
    private int page = 0;
    private int row = 0;
    private ArrayList<ItemStack> stackList;
    private ItemStack craftStack;

	
    private static final ResourceLocation field_147019_u = new ResourceLocation("textures/gui/container/crafting_table.png");
    private static final String __OBFID = "CL_00000750";
    private ContainerWorkbench containerCrafting;
    private InventoryPlayer inventory;
    private final StatFileWriter statFiles;
    private Minecraft mc;

    public GuiCrafting(Minecraft mc, InventoryPlayer p_i46397_1_, World p_i46397_2_, int i, int j, int k, boolean hideRecipes)
    {
        super(new ContainerWorkbench(mc.thePlayer.getStatFiles(), p_i46397_1_, p_i46397_2_, i, j, k));
        this.containerCrafting = (ContainerWorkbench)this.inventorySlots;
        this.inventory = p_i46397_1_;
        this.mc = mc;
        this.statFiles = mc.thePlayer.getStatFiles();
        this.stackList = new ArrayList();
        this.hideRecipes = hideRecipes;
        this.coordX = i;
        this.coordY = j;
        this.coordZ = k;
        this.worldObj = p_i46397_2_;
    }
    
    public void reInitGui()
    {
    	stackList.clear();
        buttonList.clear();
        int id = 0;
        int index = page*20;
        int var1 = (this.width - 120)/2;
        int var2 = (this.height - 407)/2;
        this.buttonList.add(this.craftBookBtn = new CraftBookButton(1, var1 + 120, var2 + 154, true));
          
        Block table = this.worldObj.getBlock(containerCrafting.posX, containerCrafting.posY, containerCrafting.posZ);
        
        List recipes = CraftingManager.getInstance().getRecipeList();
        
        if(table == Blocks.stonecutter)
        {
        	recipes =  CraftingManager.getInstance().getStonecutterRecipes();
        }
        
        for(int i = 0; i < recipes.size(); i ++)
        {
        	{
        		IRecipe recipe = (IRecipe) recipes.get(i);
        		if(recipe.getRecipeOutput()!=null)
        		{
        			this.stackList.add(recipe.getRecipeOutput());
        		}
        	}
        }
        
        if(hideRecipes)
        {
        	this.buttonList.add(this.pageBtn = new NextPageButton(2, var1 + 227, var2 + 256, true));
        	this.buttonList.add(this.pageBtn = new NextPageButton(3, var1 + 207, var2 + 256, false));
        	for(int i = 0; i < 5; i++)
        	{
        		for(int j = 0; j < 4; j++)
        		{
        			if(stackList.size() <= index)
        			{
        				break;
        			}
        			
        			int stackId = Item.getIdFromItem(stackList.get(index).getItem());
        			
        			if(mc.thePlayer.getString().charAt(stackId) == '0' && Item.getItemById(stackId).getCraftingCost() != 0)
        			{
        				this.buttonList.add(this.slotBtn = new RecipeSlot(fontRendererObj, index+4, var1 + 173 + j*24, var2 + 130 + i*24, false, stackList.get(index)));
        			}
        			else
        			{
        				this.buttonList.add(this.slotBtn = new RecipeSlot(fontRendererObj, index+4, var1 + 172 + j*24, var2 + 130 + i*24, true, stackList.get(index)));
        			}
		        	index++;
        		}
        	}
        }
    }
    
    public void initGui()
    {
        super.initGui();
        reInitGui();
    }
    
    public void setPage(int i)
    {
    	this.page = i;
    }
    
    protected void actionPerformed(GuiButton p_146284_1_)
    {
    	super.actionPerformed(p_146284_1_);
        if (p_146284_1_.enabled)
        {
        	if (p_146284_1_.id == 1)
            {
        		hideRecipes = !hideRecipes;
        		this.reInitGui();
        		//mc.displayGuiScreen(new GuiCrafting(mc, inventory, worldObj, coordX, coordY, coordZ, !hideRecipes));
            }
        	
        	GuiCrafting guiCrafting = this; //new GuiCrafting(mc, inventory, worldObj, coordX, coordY, coordZ, false);
        	
        	if(p_146284_1_.id == 2)
        	{
        		if(hideRecipes)
        		{
        			if(page <= stackList.size()/20 - 1)
        			{
	        			guiCrafting.setPage(page + 1);
        			}
        			else
        			{
        				guiCrafting.setPage(0);
        			}
        			mc.displayGuiScreen(guiCrafting);

        			System.out.println(page);
        		}
        	}
        	else if(p_146284_1_.id == 3)
        	{
        		if(hideRecipes)
        		{
        			if(page !=0)
        			{
        				guiCrafting.setPage(page - 1);
        			}
        			else
        			{
        				guiCrafting.setPage(stackList.size()/20);
        			}
        			mc.displayGuiScreen(guiCrafting);
        			System.out.println(page);
        		}
        	}
        	else
        	{
        		if(p_146284_1_ instanceof RecipeSlot)
        		{
        			RecipeSlot recipeSlot = (RecipeSlot)p_146284_1_;
        			if(recipeSlot.isUnlocked())
        			{
        				this.craftStack = recipeSlot.stack;
        			}
        			else if(mc.thePlayer.getString().charAt(Item.getIdFromItem(recipeSlot.stack.getItem())) == '0')
        			{
        				if(mc.thePlayer.experienceLevel >= recipeSlot.stack.getItem().getCraftingCost())
        				{
        					mc.thePlayer.updateString(Item.getIdFromItem(recipeSlot.stack.getItem()));
        					mc.thePlayer.addExperienceLevel(-recipeSlot.stack.getItem().getCraftingCost());
        					this.reInitGui();
        					//System.out.println("executed");
        				}
        				//mc.thePlayer.getString().charAt(Item.getIdFromItem(recipeSlot.stack.getItem())) == '1'
        			}
        		}
        	}
        }
    }

    protected void func_146979_b(int p_146979_1_, int p_146979_2_)
    {
        this.fontRendererObj.drawString(I18n.format("container.crafting", new Object[0]), 28, 6, 4210752);
        this.fontRendererObj.drawString(I18n.format("container.inventory", new Object[0]), 8, this.ySize - 96 + 2, 4210752);
        
        if(this.containerCrafting.craftResult.getStackInSlot(0)!=null)
        {        	
        	int cost = this.containerCrafting.craftResult.getStackInSlot(0).getItem().getCraftingCost();
        	if(cost > 0 && inventory.player.getString().charAt(Item.getIdFromItem(this.containerCrafting.craftResult.getStackInSlot(0).getItem())) != '1')
        	{
	            String var5 = I18n.format("Skill Cost: " + Integer.valueOf(cost), new Object[0]);
	
	            int var3 = 8453920;
	            
	            if(inventory.player.experienceLevel < cost)
	            {
	            	var3 = 16736352;
	            }
	            int var6 = -16777216 | (var3 & 16579836) >> 2 | var3 & -16777216;
	            int var7 = this.xSize - 8 - this.fontRendererObj.getStringWidth(var5);
	            int var8 = this.ySize - 96 + 2;
	            
	            Item result = this.containerCrafting.craftResult.getStackInSlot(0).getItem();
	            
	            if(result == Item.getItemFromBlock(Blocks.furnace) && !statFiles.hasAchievementUnlocked(AchievementList.smelting))
	            {
	            	var5 = I18n.format("Requires Smelting 1", new Object[0]);
	            	var3 = 16736352;
	            	var6 = -16777216 | (var3 & 16579836) >> 2 | var3 & -16777216;
	            	var7-=34;
	            }
	            
	            if((result == Item.getItemFromBlock(Blocks.oven) || result == Item.getItemFromBlock(Blocks.cooking_table)) && !statFiles.hasAchievementUnlocked(AchievementList.cooking))
	            {
	            	var5 = I18n.format("Requires Cooking 1", new Object[0]);
	            	var3 = 16736352;
	            	var6 = -16777216 | (var3 & 16579836) >> 2 | var3 & -16777216;
	            	var7-=34;
	            }
	            
	            if((result == Items.gear || result == Items.windmill_detail || result == Item.getItemFromBlock(Blocks.gearbox) || result == Item.getItemFromBlock(Blocks.windmill)) && !statFiles.hasAchievementUnlocked(AchievementList.mechanics))
	            {
	            	var5 = I18n.format("Requires Mechanics 1", new Object[0]);
	            	var3 = 16736352;
	            	var6 = -16777216 | (var3 & 16579836) >> 2 | var3 & -16777216;
	            	var7-=34;
	            }
	            
	
	            if (this.fontRendererObj.getUnicodeFlag())
	            {
	                drawRect(var7 - 3, var8 - 2, this.xSize - 7, var8 + 10, -16777216);
	                drawRect(var7 - 2, var8 - 1, this.xSize - 8, var8 + 9, -12895429);
	            }
	            else
	            {
	                this.fontRendererObj.drawString(var5, var7, var8 + 1, var6);
	                this.fontRendererObj.drawString(var5, var7 + 1, var8, var6);
	                this.fontRendererObj.drawString(var5, var7 + 1, var8 + 1, var6);
	            }
	
		            this.fontRendererObj.drawString(var5, var7, var8, var3);
        	}
        }
        
    }

    protected void func_146976_a(float p_146976_1_, int p_146976_2_, int p_146976_3_)
    {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(field_147019_u);
        int j = (this.width - this.xSize) / 2;
        int k = (this.height - this.ySize) / 2;
        this.drawTexturedModalRect(j, k, 0, 0, this.xSize, this.ySize);
        
        if(hideRecipes)
        {
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            mc.renderEngine.bindTexture(new ResourceLocation("textures/gui/recipe_book.png"));
            drawTexturedModalRect(j + 175, k-1, 0, 0, xSize-25, ySize);
        }
        
        if(craftStack!=null)
        {
        	drawTexturedModalRect(j - 150, k+15, 150, 200, xSize-70, 56);
        	
            RenderItem renderitem = new RenderItem();
            GL11.glPushMatrix();
            GL11.glRotatef(180F, 1.0F, 0.0F, 0.0F);
            RenderHelper.enableStandardItemLighting();
            GL11.glPopMatrix();
            
            GL11.glDisable(2896 /*GL_LIGHTING*/);
            GL11.glEnable(32826 /*GL_RESCALE_NORMAL_EXT*/);
            GL11.glEnable(2903 /*GL_COLOR_MATERIAL*/);
            
            GL11.glEnable(2896 /*GL_LIGHTING*/);
            GL11.glEnable(2884 /*GL_CULL_FACE*/);
            GL11.glPushMatrix();
            //GL11.glScalef(1.2F, 1.2F, 1.2F);
            
            
            GL11.glPushMatrix();
            GL11.glScalef(1.0F, 1.0F, 1.0F);
            GL11.glTranslatef(-84.6F, -49, 0);
	        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
	        GL11.glEnable(32826 /*GL_RESCALE_NORMAL_EXT*/);
            GL11.glEnable(3042 /*GL_BLEND*/);
            //GL11.glEnable(GL11.GL_ALPHA);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

            GL11.glPopMatrix();
            
            List recipes = CraftingManager.getInstance().getRecipeList();
            boolean isCraftable = false;  
            
            int i3 = 9;
            int j3 = 9;
            
            //for(int i0 = 0; i0 < 1; i0 ++)
            {
            	
            	//if(true)
            	{
            		
            		Block table = this.worldObj.getBlock(containerCrafting.posX, containerCrafting.posY, containerCrafting.posZ);
                                        
                    if(table == Blocks.stonecutter)
                    {
                    	recipes =  CraftingManager.getInstance().getStonecutterRecipes();
                    }
                    else if (table == Blocks.cooking_table)
                    {
                    	recipes =  CraftingManager.getInstance().getCookingRecipes();
                    }
                    
                    ItemStack[] recipeItems = new ItemStack[9];
                    ShapedRecipes shr = null;
                    ShapelessRecipes slr = null;
                    
                    for(int i = 0; i < recipes.size(); i ++)
                    {
                    	IRecipe currentRecipe = (IRecipe)recipes.get(i);
                    	if(currentRecipe.getRecipeOutput() == craftStack)
                    	{
                    		//if(currentRecipe instanceof ShapedRecipes)
                    		{
	                    		for(int i1 = 0; i1 < (currentRecipe).getRecipeItems().length; i1++)
	                    		{       			
	                    			if(currentRecipe instanceof ShapelessRecipes)
	                    			{
	                    				slr = (ShapelessRecipes)recipes.get(i);
	                    			}
	                    			else
	                    			{
	                    				shr = (ShapedRecipes)recipes.get(i);
	                    			}
	                    			recipeItems[i1] = currentRecipe.getRecipeItems()[i1];
	                    		}
                    		}
                    	}
                    }
                    
                    int recipeIndex = 0;
                    if(shr != null)
                    {
                    	for(int i1 = 0; i1 < shr.recipeHeight; i1 ++)
                    	{
                    		for(int j1 = 0; j1 < shr.recipeWidth; j1 ++)
                    		{
                    			int xpos = j+30 + (j1)*18;
            					int ypos = k+17 + (i1)*18;
            					
            					GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            			        GL11.glEnable(32826 );
                                GL11.glEnable(3042);
                                GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.55F);
                                GL11.glDisable(GL11.GL_DEPTH_TEST);
                                
                                int currentIndex = (j1) + 3 * (i1);
                                
                                if(craftStack!=null && containerCrafting.craftMatrix.getStackInSlot(currentIndex) == null)
                                {
                            		this.func_146982_a(recipeItems[recipeIndex], xpos, ypos, null);
                                    this.drawGradientRect(xpos, ypos, xpos + 16, ypos + 16, 0x886B6B6B, 0x886B6B6B);
                                }
                                
                                GL11.glEnable(GL11.GL_DEPTH_TEST);
                                GL11.glDisable(3042);
            		            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            		            
            		            recipeIndex++;
                    		}
                    	}
                    }
                    else if(slr != null)
                    {
                    	L0: for(int i1 = 0; i1 < 3; i1 ++)
                    	{
                    		for(int j1 = 0; j1 < 3; j1 ++)
                    		{
                    			int xpos = j+30 + (j1)*18;
            					int ypos = k+17 + (i1)*18;
            					
            					GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            			        GL11.glEnable(32826 );
                                GL11.glEnable(3042);
                                GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.55F);
                                GL11.glDisable(GL11.GL_DEPTH_TEST);
                                
                                int currentIndex = (j1) + 3 * (i1);
                                
                                if(currentIndex >= recipeItems.length)
                                {
                                	break L0;
                                }
                                
                                if(craftStack!=null && containerCrafting.craftMatrix.getStackInSlot(currentIndex) == null)
                                {
                            		this.func_146982_a(recipeItems[recipeIndex], xpos, ypos, null);
                                    this.drawGradientRect(xpos, ypos, xpos + 16, ypos + 16, 0x886B6B6B, 0x886B6B6B);
                                }
                                
                                GL11.glEnable(GL11.GL_DEPTH_TEST);
                                GL11.glDisable(3042);
            		            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            		            
            		            recipeIndex++;
                    		}
                    	}
                    }
                    
                    recipeIndex = 0;  
            		
            	}
            }
            
            GL11.glPopMatrix();
        }
    }
    
}
