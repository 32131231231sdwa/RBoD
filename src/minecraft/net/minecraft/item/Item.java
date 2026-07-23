package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import net.minecraft.item.ItemScarecrow;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWood;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionHelper;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.RegistryNamespaced;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Item
{
    public static final RegistryNamespaced itemRegistry = new RegistryNamespaced();
    protected static final UUID field_111210_e = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
    private CreativeTabs tabToDisplayOn;

    /** The RNG used by the Item subclasses. */
    protected static Random itemRand = new Random();

    /** Maximum size of the stack. */
    protected int maxStackSize = 64;
    protected int craftingCost = 0;
    protected float weight = 0;

    /** Maximum damage an item can handle. */
    private int maxDamage;

    /** If true, render the object in full 3D, like weapons and tools. */
    protected boolean bFull3D;

    /**
     * Some items (like dyes) have multiple subtypes on same item, this is field define this behavior
     */
    protected boolean hasSubtypes;
    private Item containerItem;
    private String potionEffect;

    /** The unlocalized name of this item. */
    private String unlocalizedName;

    /** Icon index in the icons table. */
    protected IIcon itemIcon;

    /** The string associated with this Item's Icon. */
    protected String iconString;
    private static final String __OBFID = "CL_00000041";

    public static int getIdFromItem(Item p_150891_0_)
    {
        return p_150891_0_ == null ? 0 : itemRegistry.getIDForObject(p_150891_0_);
    }

    public static Item getItemById(int p_150899_0_)
    {
        return (Item)itemRegistry.getObjectForID(p_150899_0_);
    }

    public static Item getItemFromBlock(Block p_150898_0_)
    {
        return getItemById(Block.getIdFromBlock(p_150898_0_));
    }

    public static void registerItems()
    {
        itemRegistry.addObject(256, "iron_shovel", (new ItemSpade(Item.ToolMaterial.IRON)).setWeight(0.95F).setUnlocalizedName("shovelIron").setTextureName("iron_shovel").setCraftingCost(11));
        itemRegistry.addObject(257, "iron_pickaxe", (new ItemPickaxe(Item.ToolMaterial.IRON)).setWeight(2.69F).setUnlocalizedName("pickaxeIron").setTextureName("iron_pickaxe").setCraftingCost(15));
        itemRegistry.addObject(258, "iron_axe", (new ItemAxe(Item.ToolMaterial.IRON)).setWeight(0.95F).setUnlocalizedName("hatchetIron").setTextureName("iron_axe").setCraftingCost(15));
        itemRegistry.addObject(259, "flint_and_steel", (new ItemFlintAndSteel()).setMaxDamage(180).setWeight(1.13F).setUnlocalizedName("flintAndSteel").setTextureName("flint_and_steel"));
        itemRegistry.addObject(260, "apple", (new ItemFood(4, 0.3F, false, 5)).setFoodType(0).setUnlocalizedName("apple").setTextureName("apple"));
        itemRegistry.addObject(261, "bow", (new ItemBow()).setUnlocalizedName("bow").setWeight(0.27F).setTextureName("bow").setCraftingCost(9));
        itemRegistry.addObject(262, "arrow", (new Item()).setUnlocalizedName("arrow").setWeight(0.085F).setCreativeTab(CreativeTabs.tabCombat).setTextureName("arrow").setCraftingCost(1));
        itemRegistry.addObject(263, "coal", (new ItemCoal()).setUnlocalizedName("coal").setTextureName("coal").setWeight(0.09F));
        itemRegistry.addObject(264, "diamond", (new Item()).setUnlocalizedName("diamond").setWeight(0.39F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("diamond"));
        itemRegistry.addObject(265, "iron_ingot", (new Item()).setUnlocalizedName("ingotIron").setWeight(0.87F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("iron_ingot"));
        itemRegistry.addObject(266, "gold_ingot", (new Item()).setUnlocalizedName("ingotGold").setWeight(2.14F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gold_ingot"));
        itemRegistry.addObject(267, "iron_sword", (new ItemSword(Item.ToolMaterial.IRON)).setWeight(1.78F).setUnlocalizedName("swordIron").setTextureName("iron_sword").setCraftingCost(14));
        itemRegistry.addObject(268, "wooden_sword", (new ItemSword(Item.ToolMaterial.WOOD)).setWeight(0.36F).setUnlocalizedName("swordWood").setTextureName("wood_sword").setCraftingCost(1));
        itemRegistry.addObject(269, "wooden_shovel", (new ItemSpade(Item.ToolMaterial.WOOD)).setWeight(0.24F).setUnlocalizedName("shovelWood").setTextureName("wood_shovel").setCraftingCost(1));
        itemRegistry.addObject(270, "wooden_pickaxe", (new ItemPickaxe(Item.ToolMaterial.WOOD)).setWeight(0.56F).setUnlocalizedName("pickaxeWood").setTextureName("wood_pickaxe").setCraftingCost(1));
        itemRegistry.addObject(271, "wooden_axe", (new ItemAxe(Item.ToolMaterial.WOOD)).setWeight(0.56F).setUnlocalizedName("hatchetWood").setTextureName("wood_axe").setCraftingCost(1));
        itemRegistry.addObject(272, "stone_sword", (new ItemSword(Item.ToolMaterial.STONE)).setWeight(1.04F).setUnlocalizedName("swordStone").setTextureName("stone_sword").setCraftingCost(8));
        itemRegistry.addObject(273, "stone_shovel", (new ItemSpade(Item.ToolMaterial.STONE)).setWeight(0.58F).setUnlocalizedName("shovelStone").setTextureName("stone_shovel").setCraftingCost(6));
        itemRegistry.addObject(274, "stone_pickaxe", (new ItemPickaxe(Item.ToolMaterial.STONE)).setWeight(1.58F).setUnlocalizedName("pickaxeStone").setTextureName("stone_pickaxe").setCraftingCost(8));
        itemRegistry.addObject(275, "stone_axe", (new ItemAxe(Item.ToolMaterial.STONE)).setWeight(1.58F).setUnlocalizedName("hatchetStone").setTextureName("stone_axe").setCraftingCost(8));
        itemRegistry.addObject(276, "diamond_sword", (new ItemSword(Item.ToolMaterial.EMERALD)).setWeight(0.82F).setUnlocalizedName("swordDiamond").setTextureName("diamond_sword").setCraftingCost(34));
        itemRegistry.addObject(277, "diamond_shovel", (new ItemSpade(Item.ToolMaterial.EMERALD)).setWeight(0.47F).setUnlocalizedName("shovelDiamond").setTextureName("diamond_shovel").setCraftingCost(28));
        itemRegistry.addObject(278, "diamond_pickaxe", (new ItemPickaxe(Item.ToolMaterial.EMERALD)).setWeight(1.25F).setUnlocalizedName("pickaxeDiamond").setTextureName("diamond_pickaxe").setCraftingCost(35));
        itemRegistry.addObject(279, "diamond_axe", (new ItemAxe(Item.ToolMaterial.EMERALD)).setWeight(1.25F).setUnlocalizedName("hatchetDiamond").setTextureName("diamond_axe").setCraftingCost(30));
        itemRegistry.addObject(280, "stick", (new Item()).setFull3D().setUnlocalizedName("stick").setWeight(0.04F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("stick"));
        itemRegistry.addObject(281, "bowl", (new Item()).setUnlocalizedName("bowl").setWeight(0.12F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("bowl"));
        itemRegistry.addObject(282, "mushroom_stew", (new ItemSoup(6)).setFoodType(2).setUnlocalizedName("mushroomStew").setWeight(0.18F).setTextureName("mushroom_stew"));
        itemRegistry.addObject(283, "golden_sword", (new ItemSword(Item.ToolMaterial.GOLD)).setUnlocalizedName("swordGold").setTextureName("gold_sword").setCraftingCost(1));
        itemRegistry.addObject(284, "golden_shovel", (new ItemSpade(Item.ToolMaterial.GOLD)).setUnlocalizedName("shovelGold").setTextureName("gold_shovel").setCraftingCost(1));
        itemRegistry.addObject(285, "golden_pickaxe", (new ItemPickaxe(Item.ToolMaterial.GOLD)).setUnlocalizedName("pickaxeGold").setTextureName("gold_pickaxe").setCraftingCost(1));
        itemRegistry.addObject(286, "golden_axe", (new ItemAxe(Item.ToolMaterial.GOLD)).setUnlocalizedName("hatchetGold").setTextureName("gold_axe").setCraftingCost(1));
        itemRegistry.addObject(287, "string", (new ItemReed(Blocks.tripwire)).setWeight(0.05F).setUnlocalizedName("string").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("string"));
        itemRegistry.addObject(288, "feather", (new Item()).setUnlocalizedName("feather").setWeight(0.0025F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("feather"));
        itemRegistry.addObject(289, "gunpowder", (new Item()).setUnlocalizedName("sulphur").setWeight(0.005F).setPotionEffect(PotionHelper.gunpowderEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gunpowder"));
        itemRegistry.addObject(290, "wooden_hoe", (new ItemHoe(Item.ToolMaterial.WOOD)).setUnlocalizedName("hoeWood").setTextureName("wood_hoe").setCraftingCost(1));
        itemRegistry.addObject(291, "stone_hoe", (new ItemHoe(Item.ToolMaterial.STONE)).setUnlocalizedName("hoeStone").setTextureName("stone_hoe").setCraftingCost(1));
        itemRegistry.addObject(292, "iron_hoe", (new ItemHoe(Item.ToolMaterial.IRON)).setUnlocalizedName("hoeIron").setTextureName("iron_hoe").setCraftingCost(2));
        itemRegistry.addObject(293, "diamond_hoe", (new ItemHoe(Item.ToolMaterial.EMERALD)).setUnlocalizedName("hoeDiamond").setTextureName("diamond_hoe").setCraftingCost(6));
        itemRegistry.addObject(294, "golden_hoe", (new ItemHoe(Item.ToolMaterial.GOLD)).setUnlocalizedName("hoeGold").setTextureName("gold_hoe").setCraftingCost(1));
        itemRegistry.addObject(295, "wheat_seeds", (new ItemSeeds(Blocks.wheat, Blocks.farmland)).setWeight(0.005F).setUnlocalizedName("seeds").setTextureName("seeds_wheat"));
        itemRegistry.addObject(296, "wheat", (new Item()).setUnlocalizedName("wheat").setWeight(0.08F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("wheat"));
        itemRegistry.addObject(297, "bread", (new ItemFood(15, 0.6F, false, 25)).setFoodType(4).setUnlocalizedName("bread").setWeight(0.24F).setTextureName("bread").setCraftingCost(6));
        itemRegistry.addObject(298, "leather_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 0)).setUnlocalizedName("helmetCloth").setTextureName("leather_helmet").setCraftingCost(1));
        itemRegistry.addObject(299, "leather_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 1)).setUnlocalizedName("chestplateCloth").setTextureName("leather_chestplate").setCraftingCost(2));
        itemRegistry.addObject(300, "leather_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 2)).setUnlocalizedName("leggingsCloth").setTextureName("leather_leggings").setCraftingCost(1));
        itemRegistry.addObject(301, "leather_boots", (new ItemArmor(ItemArmor.ArmorMaterial.CLOTH, 0, 3)).setUnlocalizedName("bootsCloth").setTextureName("leather_boots").setCraftingCost(1));
        itemRegistry.addObject(302, "chainmail_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 0)).setUnlocalizedName("helmetChain").setTextureName("chainmail_helmet"));
        itemRegistry.addObject(303, "chainmail_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 1)).setUnlocalizedName("chestplateChain").setTextureName("chainmail_chestplate"));
        itemRegistry.addObject(304, "chainmail_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 2)).setUnlocalizedName("leggingsChain").setTextureName("chainmail_leggings"));
        itemRegistry.addObject(305, "chainmail_boots", (new ItemArmor(ItemArmor.ArmorMaterial.CHAIN, 1, 3)).setUnlocalizedName("bootsChain").setTextureName("chainmail_boots"));
        itemRegistry.addObject(306, "iron_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 0)).setUnlocalizedName("helmetIron").setTextureName("iron_helmet").setCraftingCost(5));
        itemRegistry.addObject(307, "iron_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 1)).setUnlocalizedName("chestplateIron").setTextureName("iron_chestplate").setCraftingCost(14));
        itemRegistry.addObject(308, "iron_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 2)).setUnlocalizedName("leggingsIron").setTextureName("iron_leggings").setCraftingCost(9));
        itemRegistry.addObject(309, "iron_boots", (new ItemArmor(ItemArmor.ArmorMaterial.IRON, 2, 3)).setUnlocalizedName("bootsIron").setTextureName("iron_boots").setCraftingCost(6));
        itemRegistry.addObject(310, "diamond_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 0)).setUnlocalizedName("helmetDiamond").setTextureName("diamond_helmet").setCraftingCost(18));
        itemRegistry.addObject(311, "diamond_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 1)).setUnlocalizedName("chestplateDiamond").setTextureName("diamond_chestplate").setCraftingCost(30));
        itemRegistry.addObject(312, "diamond_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 2)).setUnlocalizedName("leggingsDiamond").setTextureName("diamond_leggings").setCraftingCost(26));
        itemRegistry.addObject(313, "diamond_boots", (new ItemArmor(ItemArmor.ArmorMaterial.DIAMOND, 3, 3)).setUnlocalizedName("bootsDiamond").setTextureName("diamond_boots").setCraftingCost(17));
        itemRegistry.addObject(314, "golden_helmet", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 0)).setUnlocalizedName("helmetGold").setTextureName("gold_helmet").setCraftingCost(1));
        itemRegistry.addObject(315, "golden_chestplate", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 1)).setUnlocalizedName("chestplateGold").setTextureName("gold_chestplate").setCraftingCost(5));
        itemRegistry.addObject(316, "golden_leggings", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 2)).setUnlocalizedName("leggingsGold").setTextureName("gold_leggings").setCraftingCost(3));
        itemRegistry.addObject(317, "golden_boots", (new ItemArmor(ItemArmor.ArmorMaterial.GOLD, 4, 3)).setUnlocalizedName("bootsGold").setTextureName("gold_boots").setCraftingCost(18));
        itemRegistry.addObject(318, "flint", (new Item()).setUnlocalizedName("flint").setWeight(0.3F).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("flint"));
        itemRegistry.addObject(319, "porkchop", (new ItemFood(3, 0.3F, true, 2)).setFoodType(1).setPotionEffect(Potion.hunger.id, 30, 0, 0.3F).setWeight(0.1F).setUnlocalizedName("porkchopRaw").setTextureName("porkchop_raw"));
        itemRegistry.addObject(320, "cooked_porkchop", (new ItemFood(8, 0.8F, true, 10)).setFoodType(1).setUnlocalizedName("porkchopCooked").setWeight(0.1F).setTextureName("porkchop_cooked"));
        itemRegistry.addObject(321, "painting", (new ItemHangingEntity(EntityPainting.class)).setUnlocalizedName("painting").setWeight(0.54F).setTextureName("painting").setCraftingCost(15));
        itemRegistry.addObject(322, "golden_apple", (new ItemAppleGold(4, 1.2F, false)).setAlwaysEdible().setPotionEffect(Potion.regeneration.id, 5, 1, 1.0F).setWeight(1.0F).setUnlocalizedName("appleGold").setTextureName("apple_golden").setCraftingCost(1));
        itemRegistry.addObject(323, "sign", (new ItemSign()).setUnlocalizedName("sign").setTextureName("sign").setCraftingCost(64).setWeight(1F));
        itemRegistry.addObject(324, "wooden_door", (new ItemDoor(Material.wood)).setUnlocalizedName("doorWood").setTextureName("door_wood").setCraftingCost(64).setWeight(0.96F));
        Item var0 = (new ItemBucket(Blocks.air)).setUnlocalizedName("bucket").setMaxStackSize(1).setTextureName("bucket_empty").setWeight(0.29F).setCraftingCost(6);
        itemRegistry.addObject(325, "bucket", var0);
        itemRegistry.addObject(326, "water_bucket", (new ItemBucket(Blocks.flowing_water)).setUnlocalizedName("bucketWater").setWeight(1.29F).setContainerItem(var0).setTextureName("bucket_water"));
        itemRegistry.addObject(327, "lava_bucket", (new ItemBucket(Blocks.flowing_lava)).setUnlocalizedName("bucketLava").setWeight(1.8F).setContainerItem(var0).setTextureName("bucket_lava"));
        itemRegistry.addObject(328, "minecart", (new ItemMinecart(0)).setUnlocalizedName("minecart").setTextureName("minecart_normal").setCraftingCost(24));
        itemRegistry.addObject(329, "saddle", (new ItemSaddle()).setUnlocalizedName("saddle").setTextureName("saddle"));
        itemRegistry.addObject(330, "iron_door", (new ItemDoor(Material.iron)).setUnlocalizedName("doorIron").setTextureName("door_iron").setWeight(5.22F).setCraftingCost(3));
        itemRegistry.addObject(331, "redstone", (new ItemRedstone()).setUnlocalizedName("redstone").setPotionEffect(PotionHelper.redstoneEffect).setTextureName("redstone_dust"));
        itemRegistry.addObject(332, "snowball", (new ItemSnowball()).setUnlocalizedName("snowball").setTextureName("snowball").setWeight(0.02F));
        itemRegistry.addObject(333, "boat", (new ItemBoat()).setUnlocalizedName("boat").setTextureName("boat").setWeight(0.64F).setCraftingCost(23));
        itemRegistry.addObject(334, "leather", (new Item()).setUnlocalizedName("leather").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("leather").setWeight(0.15F));
        itemRegistry.addObject(335, "milk_bucket", (new ItemBucketMilk()).setUnlocalizedName("milk").setContainerItem(var0).setTextureName("bucket_milk").setWeight(1.30F));
        itemRegistry.addObject(336, "brick", (new Item()).setUnlocalizedName("brick").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("brick").setWeight(1.6F));
        itemRegistry.addObject(337, "clay_ball", (new Item()).setUnlocalizedName("clay").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("clay_ball").setWeight(1.6F));
        itemRegistry.addObject(338, "reeds", (new ItemReed(Blocks.reeds)).setUnlocalizedName("reeds").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("reeds").setWeight(0.045F));
        itemRegistry.addObject(339, "paper", (new Item()).setUnlocalizedName("paper").setCreativeTab(CreativeTabs.tabMisc).setTextureName("paper").setCraftingCost(1).setWeight(0.045F));
        itemRegistry.addObject(340, "book", (new ItemBook()).setUnlocalizedName("book").setCreativeTab(CreativeTabs.tabMisc).setTextureName("book_normal").setCraftingCost(2).setWeight(0.635F));
        itemRegistry.addObject(341, "slime_ball", (new Item()).setUnlocalizedName("slimeball").setCreativeTab(CreativeTabs.tabMisc).setTextureName("slimeball").setWeight(0.02F));
        itemRegistry.addObject(342, "chest_minecart", (new ItemMinecart(1)).setUnlocalizedName("minecartChest").setTextureName("minecart_chest").setWeight(5.63F));
        itemRegistry.addObject(343, "furnace_minecart", (new ItemMinecart(2)).setUnlocalizedName("minecartFurnace").setTextureName("minecart_furnace").setWeight(8.35F));
        itemRegistry.addObject(344, "egg", (new ItemEgg()).setUnlocalizedName("egg").setTextureName("egg"));
        itemRegistry.addObject(345, "compass", (new Item()).setUnlocalizedName("compass").setCreativeTab(CreativeTabs.tabTools).setTextureName("compass").setCraftingCost(30));
        itemRegistry.addObject(346, "fishing_rod", (new ItemFishingRod()).setUnlocalizedName("fishingRod").setTextureName("fishing_rod").setCraftingCost(17).setWeight(8.35F).setWeight(0.22F));
        itemRegistry.addObject(347, "clock", (new Item()).setUnlocalizedName("clock").setCreativeTab(CreativeTabs.tabTools).setTextureName("clock").setCraftingCost(1));
        itemRegistry.addObject(348, "glowstone_dust", (new Item()).setUnlocalizedName("yellowDust").setPotionEffect(PotionHelper.glowstoneEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("glowstone_dust").setWeight(0.034F));
        itemRegistry.addObject(349, "fish", (new ItemFishFood(false)).setFoodType(3).setPotionEffect(Potion.hunger.id, 30, 0, 0.3F).setUnlocalizedName("fish").setTextureName("fish_raw").setHasSubtypes(true).setWeight(0.1F));
        itemRegistry.addObject(350, "cooked_fished", (new ItemFishFood(true)).setFoodType(3).setUnlocalizedName("fish").setTextureName("fish_cooked").setHasSubtypes(true).setWeight(0.1F));
        itemRegistry.addObject(351, "dye", (new ItemDye()).setUnlocalizedName("dyePowder").setTextureName("dye_powder").setWeight(0.01F));
        itemRegistry.addObject(352, "bone", (new Item()).setUnlocalizedName("bone").setFull3D().setCreativeTab(CreativeTabs.tabMisc).setTextureName("bone").setWeight(0.03F));
        itemRegistry.addObject(353, "sugar", (new Item()).setUnlocalizedName("sugar").setPotionEffect(PotionHelper.sugarEffect).setCreativeTab(CreativeTabs.tabMaterials).setTextureName("sugar").setWeight(0.01F));
        itemRegistry.addObject(354, "cake", (new ItemReed(Blocks.cake)).setMaxStackSize(1).setUnlocalizedName("cake").setCreativeTab(CreativeTabs.tabFood).setTextureName("cake").setCraftingCost(17).setWeight(1.3F));
        itemRegistry.addObject(355, "bed", (new ItemBed()).setMaxStackSize(1).setUnlocalizedName("bed").setTextureName("bed").setCraftingCost(50));
        itemRegistry.addObject(356, "repeater", (new ItemReed(Blocks.unpowered_repeater)).setUnlocalizedName("diode").setCreativeTab(CreativeTabs.tabRedstone).setTextureName("repeater").setCraftingCost(30).setWeight(0.25F));
        itemRegistry.addObject(357, "cookie", (new ItemFood(1, 0.1F, false, 1)).setFoodType(2).setMaxStackSize(8).setUnlocalizedName("cookie").setTextureName("cookie").setCraftingCost(3).setWeight(0.005F));
        itemRegistry.addObject(358, "filled_map", (new ItemMap(1)).setUnlocalizedName("map").setTextureName("map_filled").setWeight(0.36F));
        itemRegistry.addObject(359, "shears", (new ItemShears()).setUnlocalizedName("shears").setTextureName("shears").setCraftingCost(38).setWeight(0.5F));
        itemRegistry.addObject(360, "melon", (new ItemFood(1, 0.3F, false, 1)).setFoodType(1).setMaxStackSize(8).setUnlocalizedName("melon").setTextureName("melon").setWeight(0.054F));
        itemRegistry.addObject(361, "pumpkin_seeds", (new ItemSeeds(Blocks.pumpkin_stem, Blocks.farmland)).setUnlocalizedName("seeds_pumpkin").setTextureName("seeds_pumpkin").setWeight(0.014F));
        itemRegistry.addObject(362, "melon_seeds", (new ItemSeeds(Blocks.melon_stem, Blocks.farmland)).setUnlocalizedName("seeds_melon").setTextureName("seeds_melon").setWeight(0.014F));
        itemRegistry.addObject(363, "beef", (new ItemFood(3, 0.3F, true, 3)).setFoodType(1).setPotionEffect(Potion.hunger.id, 30, 0, 0.3F).setUnlocalizedName("beefRaw").setTextureName("beef_raw").setWeight(0.05F));
        itemRegistry.addObject(364, "cooked_beef", (new ItemFood(8, 0.8F, true, 10)).setFoodType(1).setUnlocalizedName("beefCooked").setTextureName("beef_cooked").setWeight(0.05F));
        itemRegistry.addObject(365, "chicken", (new ItemFood(2, 0.3F, true, 1)).setFoodType(1).setPotionEffect(Potion.hunger.id, 30, 0, 0.3F).setUnlocalizedName("chickenRaw").setTextureName("chicken_raw").setWeight(0.04F));
        itemRegistry.addObject(366, "cooked_chicken", (new ItemFood(6, 0.6F, true, 5)).setFoodType(1).setUnlocalizedName("chickenCooked").setTextureName("chicken_cooked").setWeight(0.04F));
        itemRegistry.addObject(367, "rotten_flesh", (new ItemFood(4, 0.1F, true, 0)).setFoodType(1).setPotionEffect(Potion.hunger.id, 30, 0, 0.8F).setUnlocalizedName("rottenFlesh").setTextureName("rotten_flesh").setWeight(0.02F));
        itemRegistry.addObject(368, "ender_pearl", (new ItemEnderPearl()).setUnlocalizedName("enderPearl").setTextureName("ender_pearl").setWeight(0.02F));
        itemRegistry.addObject(369, "blaze_rod", (new Item()).setUnlocalizedName("blazeRod").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("blaze_rod").setWeight(0.025F));
        itemRegistry.addObject(370, "ghast_tear", (new Item()).setUnlocalizedName("ghastTear").setPotionEffect(PotionHelper.ghastTearEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("ghast_tear").setWeight(0.01F));
        itemRegistry.addObject(371, "gold_nugget", (new Item()).setUnlocalizedName("goldNugget").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("gold_nugget").setWeight(0.23F));
        itemRegistry.addObject(372, "nether_wart", (new ItemSeeds(Blocks.nether_wart, Blocks.soul_sand)).setUnlocalizedName("netherStalkSeeds").setPotionEffect("+4").setTextureName("nether_wart").setWeight(0.03F));
        itemRegistry.addObject(373, "potion", (new ItemPotion()).setUnlocalizedName("potion").setTextureName("potion").setWeight(0.2F));
        itemRegistry.addObject(374, "glass_bottle", (new ItemGlassBottle()).setUnlocalizedName("glassBottle").setTextureName("potion_bottle_empty").setCraftingCost(2));
        itemRegistry.addObject(375, "spider_eye", (new ItemFood(2, 0.8F, false, 0)).setPotionEffect(Potion.poison.id, 5, 0, 1.0F).setUnlocalizedName("spiderEye").setWeight(0.01F).setPotionEffect(PotionHelper.spiderEyeEffect).setTextureName("spider_eye"));
        itemRegistry.addObject(376, "fermented_spider_eye", (new Item()).setUnlocalizedName("fermentedSpiderEye").setPotionEffect(PotionHelper.fermentedSpiderEyeEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("spider_eye_fermented").setWeight(0.01F));
        itemRegistry.addObject(377, "blaze_powder", (new Item()).setUnlocalizedName("blazePowder").setPotionEffect(PotionHelper.blazePowderEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("blaze_powder").setWeight(0.012F));
        itemRegistry.addObject(378, "magma_cream", (new Item()).setUnlocalizedName("magmaCream").setPotionEffect(PotionHelper.magmaCreamEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("magma_cream").setWeight(0.012F));
        itemRegistry.addObject(379, "brewing_stand", (new ItemReed(Blocks.brewing_stand)).setUnlocalizedName("brewingStand").setCreativeTab(CreativeTabs.tabBrewing).setTextureName("brewing_stand").setCraftingCost(48).setWeight(1F));
        itemRegistry.addObject(380, "cauldron", (new ItemReed(Blocks.cauldron)).setUnlocalizedName("cauldron").setCreativeTab(CreativeTabs.tabBrewing).setTextureName("cauldron").setCraftingCost(7).setWeight(6.09F));
        itemRegistry.addObject(381, "ender_eye", (new ItemEnderEye()).setUnlocalizedName("eyeOfEnder").setTextureName("ender_eye").setWeight(0.014F));
        itemRegistry.addObject(382, "speckled_melon", (new Item()).setUnlocalizedName("speckledMelon").setPotionEffect(PotionHelper.speckledMelonEffect).setCreativeTab(CreativeTabs.tabBrewing).setTextureName("melon_speckled").setWeight(0.014F));
        itemRegistry.addObject(383, "spawn_egg", (new ItemMonsterPlacer()).setUnlocalizedName("monsterPlacer").setTextureName("spawn_egg"));
        itemRegistry.addObject(384, "experience_bottle", (new ItemExpBottle()).setUnlocalizedName("expBottle").setTextureName("experience_bottle").setWeight(0.5F));
        itemRegistry.addObject(385, "fire_charge", (new ItemFireball()).setUnlocalizedName("fireball").setTextureName("fireball"));
        itemRegistry.addObject(386, "writable_book", (new ItemWritableBook()).setUnlocalizedName("writingBook").setCreativeTab(CreativeTabs.tabMisc).setTextureName("book_writable").setWeight(0.29F));
        itemRegistry.addObject(387, "written_book", (new ItemEditableBook()).setUnlocalizedName("writtenBook").setTextureName("book_written").setMaxStackSize(16).setWeight(0.29F));
        itemRegistry.addObject(388, "emerald", (new Item()).setUnlocalizedName("emerald").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("emerald").setWeight(0.3F));
        itemRegistry.addObject(389, "item_frame", (new ItemHangingEntity(EntityItemFrame.class)).setUnlocalizedName("frame").setTextureName("item_frame").setCraftingCost(15).setWeight(1.43F));
        itemRegistry.addObject(390, "flower_pot", (new ItemReed(Blocks.flower_pot)).setUnlocalizedName("flowerPot").setCreativeTab(CreativeTabs.tabDecorations).setTextureName("flower_pot").setCraftingCost(15).setWeight(0.45F));
        itemRegistry.addObject(391, "carrot", (new ItemSeedFood(4, 0.6F, Blocks.carrots, Blocks.farmland)).setFoodType(1).setMaxStackSize(4).setUnlocalizedName("carrots").setTextureName("carrot").setWeight(0.03F));
        itemRegistry.addObject(392, "potato", (new ItemSeedFood(0, 0.3F, Blocks.potatoes, Blocks.farmland)).setFoodType(1).setMaxStackSize(16).setUnlocalizedName("potato").setTextureName("potato").setWeight(0.03F));
        itemRegistry.addObject(393, "baked_potato", (new ItemFood(6, 0.6F, false, 3)).setFoodType(1).setUnlocalizedName("potatoBaked").setTextureName("potato_baked").setWeight(0.03F));
        itemRegistry.addObject(394, "poisonous_potato", (new ItemFood(2, 0.3F, false, -5)).setPotionEffect(Potion.poison.id, 5, 0, 0.6F).setUnlocalizedName("potatoPoisonous").setTextureName("potato_poisonous").setWeight(0.03F));
        itemRegistry.addObject(395, "map", (new ItemEmptyMap(1)).setUnlocalizedName("emptyMap").setTextureName("map_empty").setCraftingCost(30).setWeight(0.36F));
        itemRegistry.addObject(396, "golden_carrot", (new ItemFood(6, 1.2F, false, 3)).setUnlocalizedName("carrotGolden").setPotionEffect(PotionHelper.goldenCarrotEffect).setTextureName("carrot_golden").setWeight(0.33F));
        itemRegistry.addObject(397, "skull", (new ItemSkull()).setUnlocalizedName("skull").setTextureName("skull").setWeight(0.12F));
        itemRegistry.addObject(398, "carrot_on_a_stick", (new ItemCarrotOnAStick()).setUnlocalizedName("carrotOnAStick").setTextureName("carrot_on_a_stick"));
        itemRegistry.addObject(399, "nether_star", (new ItemSimpleFoiled()).setUnlocalizedName("netherStar").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("nether_star"));
        itemRegistry.addObject(400, "pumpkin_pie", (new ItemFood(8, 0.3F, false, 20)).setUnlocalizedName("pumpkinPie").setCreativeTab(CreativeTabs.tabFood).setTextureName("pumpkin_pie"));
        itemRegistry.addObject(401, "fireworks", (new ItemFirework()).setUnlocalizedName("fireworks").setTextureName("fireworks"));
        itemRegistry.addObject(402, "firework_charge", (new ItemFireworkCharge()).setUnlocalizedName("fireworksCharge").setCreativeTab(CreativeTabs.tabMisc).setTextureName("fireworks_charge"));
        itemRegistry.addObject(403, "enchanted_book", (new ItemEnchantedBook()).setMaxStackSize(1).setUnlocalizedName("enchantedBook").setTextureName("book_enchanted"));
        itemRegistry.addObject(404, "comparator", (new ItemReed(Blocks.unpowered_comparator)).setUnlocalizedName("comparator").setCreativeTab(CreativeTabs.tabRedstone).setTextureName("comparator").setCraftingCost(23));
        itemRegistry.addObject(405, "netherbrick", (new Item()).setUnlocalizedName("netherbrick").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("netherbrick"));
        itemRegistry.addObject(406, "quartz", (new Item()).setUnlocalizedName("netherquartz").setCreativeTab(CreativeTabs.tabMaterials).setTextureName("quartz"));
        itemRegistry.addObject(407, "tnt_minecart", (new ItemMinecart(3)).setUnlocalizedName("minecartTnt").setTextureName("minecart_tnt"));
        itemRegistry.addObject(408, "hopper_minecart", (new ItemMinecart(5)).setUnlocalizedName("minecartHopper").setTextureName("minecart_hopper"));
        itemRegistry.addObject(417, "iron_horse_armor", (new Item()).setUnlocalizedName("horsearmormetal").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMisc).setTextureName("iron_horse_armor"));
        itemRegistry.addObject(418, "golden_horse_armor", (new Item()).setUnlocalizedName("horsearmorgold").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMisc).setTextureName("gold_horse_armor"));
        itemRegistry.addObject(419, "diamond_horse_armor", (new Item()).setUnlocalizedName("horsearmordiamond").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMisc).setTextureName("diamond_horse_armor"));
        itemRegistry.addObject(420, "lead", (new ItemLead()).setUnlocalizedName("leash").setTextureName("lead").setCraftingCost(27));
        itemRegistry.addObject(421, "name_tag", (new ItemNameTag()).setUnlocalizedName("nameTag").setTextureName("name_tag"));
        itemRegistry.addObject(422, "command_block_minecart", (new ItemMinecart(6)).setUnlocalizedName("minecartCommandBlock").setTextureName("minecart_command_block").setCreativeTab((CreativeTabs)null));
        itemRegistry.addObject(423, "apple_green", (new ItemFood(2, 0.3F, false, 6)).setFoodType(1).setPotionEffect(Potion.regeneration.id, 5, 0, 1F).setUnlocalizedName("applegreen").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabFood).setTextureName("apple_green"));
        itemRegistry.addObject(424, "apple_green_slice", (new ItemFood(2, 0.3F, false, 2)).setPotionEffect(Potion.regeneration.id, 2, 0, 1F).setUnlocalizedName("applegreenslice").setMaxStackSize(4).setCreativeTab(CreativeTabs.tabFood).setTextureName("apple_green_slice1"));
        itemRegistry.addObject(425, "dough", (new Item()).setUnlocalizedName("dough").setTextureName("flour"));
        itemRegistry.addObject(426, "cherry", (new Item().setUnlocalizedName("cherry")).setTextureName("cherry"));
        //itemRegistry.addObject(427, "blueberry", (new Item().setUnlocalizedName("blueberry")).setTextureName("blueberry"));
        itemRegistry.addObject(428, "orange", (new ItemFood(4, 0.3F, false, 10)).setFoodType(1).setUnlocalizedName("orange").setTextureName("orange"));
        itemRegistry.addObject(429, "salad_fruit", (new ItemSoup(10)).setPotionEffect(Potion.heal.id, 1, 2, 1.0F).setUnlocalizedName("fruitSalad").setTextureName("salad_fruit"));
        itemRegistry.addObject(430, "egg_golden", (new ItemEgg()).setUnlocalizedName("goldenEgg").setTextureName("egg_golden"));
        itemRegistry.addObject(432, "glowing_stew", (new ItemSoup(9)).setPotionEffect(Potion.nightVision.id, 180, 0, 1.0F).setUnlocalizedName("glowing_stew").setTextureName("mushroom_glowing_stew").setCreativeTab((CreativeTabs)null));
        itemRegistry.addObject(433, "golden_hammer", (new Item()).setFull3D().setUnlocalizedName("hammergold").setCreativeTab(CreativeTabs.tabTools).setTextureName("golden_hammer"));
        itemRegistry.addObject(434, "mashed_potatoes", (new ItemSoup(9)).setUnlocalizedName("mashedPotatoes").setTextureName("mashed_potatoes").setCraftingCost(6));
        itemRegistry.addObject(435, "filled_map_cave", (new ItemMap(0)).setUnlocalizedName("mapCave").setTextureName("map_filled"));
        itemRegistry.addObject(436, "iron_nugget", (new Item()).setUnlocalizedName("ironNugget").setTextureName("iron_nugget").setCreativeTab(CreativeTabs.tabMaterials));
        itemRegistry.addObject(437, "iron_chunk", (new Item()).setUnlocalizedName("ironNugget").setTextureName("iron_chunk").setCreativeTab(CreativeTabs.tabMaterials));
        itemRegistry.addObject(438, "gold_chunk", (new Item()).setUnlocalizedName("ironNugget").setTextureName("gold_chunk").setCreativeTab(CreativeTabs.tabMaterials));
        itemRegistry.addObject(452, "realdough", (new Item()).setUnlocalizedName("dough").setTextureName("dough"));
        itemRegistry.addObject(453, "hearts", (new Item()).setUnlocalizedName("hearts").setTextureName("hearts"));
        itemRegistry.addObject(454, "beef_boiled", (new ItemFood(8, 0.6F, true, 6)).setFoodType(3).setUnlocalizedName("boiledbeef").setTextureName("porkchop_boiled"));
        itemRegistry.addObject(455, "porkchop_boiled", (new ItemFood(8, 0.6F, true, 6)).setFoodType(3).setUnlocalizedName("boiledporkchop").setTextureName("porkchop_boiled"));
        itemRegistry.addObject(456, "bomb", (new ItemExpBottle()).setUnlocalizedName("bomb").setTextureName("bomb").setCreativeTab(CreativeTabs.tabCombat));
        itemRegistry.addObject(457, "gear", (new Item()).setUnlocalizedName("gear").setTextureName("gear").setCreativeTab(CreativeTabs.tabMaterials).setCraftingCost(1));
        itemRegistry.addObject(458, "map_cave", (new ItemEmptyMap(0)).setUnlocalizedName("emptyMapCave").setTextureName("map_empty"));        
        itemRegistry.addObject(459, "beetroot", (new ItemFood(1, 0.6F, false, 0)).setFoodType(1).setUnlocalizedName("beetroot").setTextureName("beetroot").setMaxStackSize(1));
        itemRegistry.addObject(460, "beetroot_soup", (new ItemSoup(9)).setFoodType(1).setUnlocalizedName("beetroot_soup").setTextureName("beetroot_soup"));
        itemRegistry.addObject(461, "scarecrow", (new ItemScarecrow()).setUnlocalizedName("Scarecrow").setTextureName("doll").setCraftingCost(27));
        itemRegistry.addObject(462, "gear", new Item().setUnlocalizedName("gear").setTextureName("gear"));
        itemRegistry.addObject(463, "quiver", new Item().setUnlocalizedName("quiver").setTextureName("quiver").setCreativeTab(CreativeTabs.tabCombat));
        //itemRegistry.addObject(457, "geared_minecart", (new ItemMinecart(7)).setUnlocalizedName("minecart").setTextureName("minecart_command_block").setCreativeTab(CreativeTabs.tabTransport));
        // itemRegistry.addObject(461, "beetroot_seeds", new ItemSeeds(Blocks.beetroots, Blocks.farmland).setUnlocalizedName("beetroot_seeds").setTextureName("beetroot_seeds"));

        itemRegistry.addObject(464, "red_mushroom", (new ItemPlantFood(-2, false, Block.getBlockById(224))).setMaxStackSize(64).setUnlocalizedName("red_mushroom").setTextureName("mushroom_red"));
        itemRegistry.addObject(465, "brown_mushroom", (new ItemPlantFood(-1, false, Block.getBlockById(225))).setMaxStackSize(64).setUnlocalizedName("brown_mushroom").setTextureName("mushroom_brown"));
        itemRegistry.addObject(466, "glowing_mushroom", (new ItemPlantFood(0, false, Block.getBlockById(226)).setPotionEffect(Potion.nightVision.id, 60, 0, 1.0F)).setMaxStackSize(64).setUnlocalizedName("glowing_mushroom").setTextureName("mushroom_glowing"));
        itemRegistry.addObject(467, "tallow", (new ItemFood(1, true)).setMaxStackSize(64).setUnlocalizedName("tallow").setTextureName("tallow").setWeight(0.02F));
        itemRegistry.addObject(468, "sunfloweroil", (new ItemBucketMilk()).setMaxStackSize(1).setUnlocalizedName("sunfloweroil").setTextureName("sunflower_oil").setWeight(0.20F));
        itemRegistry.addObject(469, "seasalt", (new Item()).setUnlocalizedName("seasalt").setTextureName("seasalt").setCreativeTab(CreativeTabs.tabMaterials).setWeight(0.01F));
        itemRegistry.addObject(470, "irondust", (new Item()).setUnlocalizedName("irondust").setTextureName("iron_dust").setCreativeTab(CreativeTabs.tabMaterials).setWeight(0.90F));
        itemRegistry.addObject(471, "golddust", (new Item()).setUnlocalizedName("golddust").setTextureName("gold_dust").setCreativeTab(CreativeTabs.tabMaterials).setWeight(2.25F));
        itemRegistry.addObject(472, "windmill_detail", (new Item()).setUnlocalizedName("windmill_detail").setTextureName("windmill_detail").setCreativeTab(CreativeTabs.tabMaterials).setWeight(1.0F));
        itemRegistry.addObject(473, "flint_lighter", (new ItemFlintAndSteel()).setMaxDamage(40).setUnlocalizedName("flint_lighter").setTextureName("flint_lighter").setCreativeTab(CreativeTabs.tabTools).setWeight(1.0F));
        itemRegistry.addObject(474, "book_knowledge", (new ItemKnowledgeBook()).setMaxStackSize(1).setUnlocalizedName("knowledge_book").setTextureName("book_knowledge").setCreativeTab((CreativeTabs)null));
        
        itemRegistry.addObject(2256, "record_13", (new ItemRecord("13")).setUnlocalizedName("record").setTextureName("record_13"));
        itemRegistry.addObject(2257, "record_cat", (new ItemRecord("cat")).setUnlocalizedName("record").setTextureName("record_cat"));
        itemRegistry.addObject(2258, "record_blocks", (new ItemRecord("blocks")).setUnlocalizedName("record").setTextureName("record_blocks"));
        itemRegistry.addObject(2259, "record_chirp", (new ItemRecord("chirp")).setUnlocalizedName("record").setTextureName("record_chirp"));
        itemRegistry.addObject(2260, "record_far", (new ItemRecord("far")).setUnlocalizedName("record").setTextureName("record_far"));
        itemRegistry.addObject(2261, "record_mall", (new ItemRecord("mall")).setUnlocalizedName("record").setTextureName("record_mall"));
        itemRegistry.addObject(2262, "record_mellohi", (new ItemRecord("mellohi")).setUnlocalizedName("record").setTextureName("record_mellohi"));
        itemRegistry.addObject(2263, "record_stal", (new ItemRecord("stal")).setUnlocalizedName("record").setTextureName("record_stal"));
        itemRegistry.addObject(2264, "record_strad", (new ItemRecord("strad")).setUnlocalizedName("record").setTextureName("record_strad"));
        itemRegistry.addObject(2265, "record_ward", (new ItemRecord("ward")).setUnlocalizedName("record").setTextureName("record_ward"));
        itemRegistry.addObject(2266, "record_11", (new ItemRecord("11")).setUnlocalizedName("record").setTextureName("record_11"));
        itemRegistry.addObject(2267, "record_wait", (new ItemRecord("wait")).setUnlocalizedName("record").setTextureName("record_wait"));
        HashSet var1 = Sets.newHashSet(new Block[] {Blocks.air, Blocks.brewing_stand, Blocks.bed, Blocks.nether_wart, Blocks.cauldron, Blocks.flower_pot, Blocks.wheat, Blocks.reeds, Blocks.cake, Blocks.skull, Blocks.piston_head, Blocks.piston_extension, Blocks.lit_redstone_ore, Blocks.powered_repeater, Blocks.pumpkin_stem, Blocks.standing_sign, Blocks.powered_comparator, Blocks.tripwire, Blocks.lit_redstone_lamp, Blocks.melon_stem, Blocks.unlit_redstone_torch, Blocks.unpowered_comparator, Blocks.redstone_wire, Blocks.wall_sign, Blocks.unpowered_repeater, Blocks.iron_door, Blocks.wooden_door});
        Iterator var2 = Block.blockRegistry.getKeys().iterator();

        while (var2.hasNext())
        {
            String var3 = (String)var2.next();
            Block var4 = (Block)Block.blockRegistry.getObject(var3);
            Object var5;

            if (var4 == Blocks.wool)
            {
                var5 = (new ItemCloth(Blocks.wool)).setUnlocalizedName("cloth");
            }
            else if (var4 == Blocks.stained_hardened_clay)
            {
                var5 = (new ItemCloth(Blocks.stained_hardened_clay)).setUnlocalizedName("clayHardenedStained");
            }
            else if (var4 == Blocks.stained_glass)
            {
                var5 = (new ItemCloth(Blocks.stained_glass)).setUnlocalizedName("stainedGlass");
            }
            else if (var4 == Blocks.stained_glass_pane)
            {
                var5 = (new ItemCloth(Blocks.stained_glass_pane)).setUnlocalizedName("stainedGlassPane");
            }
            else if (var4 == Blocks.carpet)
            {
                var5 = (new ItemCloth(Blocks.carpet)).setUnlocalizedName("woolCarpet");
            }
            else if (var4 == Blocks.dirt)
            {
                var5 = (new ItemMultiTexture(Blocks.dirt, Blocks.dirt, BlockDirt.field_150009_a)).setUnlocalizedName("dirt");
            }
            else if (var4 == Blocks.sand)
            {
                var5 = (new ItemMultiTexture(Blocks.sand, Blocks.sand, BlockSand.field_149838_a)).setUnlocalizedName("sand");
            }
            else if (var4 == Blocks.log)
            {
                var5 = (new ItemMultiTexture(Blocks.log, Blocks.log, BlockOldLog.field_150168_M)).setUnlocalizedName("log");
            }
            else if (var4 == Blocks.log2)
            {
                var5 = (new ItemMultiTexture(Blocks.log2, Blocks.log2, BlockNewLog.field_150169_M)).setUnlocalizedName("log");
            }
            else if (var4 == Blocks.planks)
            {
                var5 = (new ItemMultiTexture(Blocks.planks, Blocks.planks, BlockWood.field_150096_a)).setUnlocalizedName("wood");
            }
            else if (var4 == Blocks.monster_egg)
            {
                var5 = (new ItemMultiTexture(Blocks.monster_egg, Blocks.monster_egg, BlockSilverfish.field_150198_a)).setUnlocalizedName("monsterStoneEgg");
            }
            else if (var4 == Blocks.stonebrick)
            {
                var5 = (new ItemMultiTexture(Blocks.stonebrick, Blocks.stonebrick, BlockStoneBrick.field_150142_a)).setUnlocalizedName("stonebricksmooth");
            }
            else if (var4 == Blocks.sandstone)
            {
                var5 = (new ItemMultiTexture(Blocks.sandstone, Blocks.sandstone, BlockSandStone.field_150157_a)).setUnlocalizedName("sandStone");
            }
            else if (var4 == Blocks.quartz_block)
            {
                var5 = (new ItemMultiTexture(Blocks.quartz_block, Blocks.quartz_block, BlockQuartz.field_150191_a)).setUnlocalizedName("quartzBlock");
            }
            else if (var4 == Blocks.stone_slab)
            {
                var5 = (new ItemSlab(Blocks.stone_slab, Blocks.stone_slab, Blocks.double_stone_slab, false)).setUnlocalizedName("stoneSlab");
            }
            else if (var4 == Blocks.double_stone_slab)
            {
                var5 = (new ItemSlab(Blocks.double_stone_slab, Blocks.stone_slab, Blocks.double_stone_slab, true)).setUnlocalizedName("stoneSlab");
            }
            else if (var4 == Blocks.wooden_slab)
            {
                var5 = (new ItemSlab(Blocks.wooden_slab, Blocks.wooden_slab, Blocks.double_wooden_slab, false)).setUnlocalizedName("woodSlab");
            }
            else if (var4 == Blocks.double_wooden_slab)
            {
                var5 = (new ItemSlab(Blocks.double_wooden_slab, Blocks.wooden_slab, Blocks.double_wooden_slab, true)).setUnlocalizedName("woodSlab");
            }
            else if (var4 == Blocks.sapling)
            {
                var5 = (new ItemMultiTexture(Blocks.sapling, Blocks.sapling, BlockSapling.field_149882_a)).setUnlocalizedName("sapling");
            }
            else if (var4 == Blocks.leaves)
            {
                var5 = (new ItemLeaves(Blocks.leaves)).setUnlocalizedName("leaves");
            }
            else if (var4 == Blocks.leaves2)
            {
                var5 = (new ItemLeaves(Blocks.leaves2)).setUnlocalizedName("leaves");
            }
            else if (var4 == Blocks.vine)
            {
                var5 = new ItemColored(Blocks.vine, false);
            }
            else if (var4 == Blocks.tallgrass)
            {
                var5 = (new ItemColored(Blocks.tallgrass, true)).func_150943_a(new String[] {"shrub", "grass", "fern"});
            }
            else if (var4 == Blocks.yellow_flower)
            {
                var5 = (new ItemMultiTexture(Blocks.yellow_flower, Blocks.yellow_flower, BlockFlower.field_149858_b)).setUnlocalizedName("flower");
            }
            else if (var4 == Blocks.red_flower)
            {
                var5 = (new ItemMultiTexture(Blocks.red_flower, Blocks.red_flower, BlockFlower.field_149859_a)).setUnlocalizedName("rose");
            }
            else if (var4 == Blocks.snow_layer)
            {
                var5 = new ItemSnow(Blocks.snow_layer, Blocks.snow_layer);
            }
            else if (var4 == Blocks.waterlily)
            {
                var5 = new ItemLilyPad(Blocks.waterlily);
            }
            else if (var4 == Blocks.piston)
            {
                var5 = new ItemPiston(Blocks.piston);
            }
            else if (var4 == Blocks.sticky_piston)
            {
                var5 = new ItemPiston(Blocks.sticky_piston);
            }
            else if (var4 == Blocks.cobblestone_wall)
            {
                var5 = (new ItemMultiTexture(Blocks.cobblestone_wall, Blocks.cobblestone_wall, BlockWall.field_150092_a)).setUnlocalizedName("cobbleWall");
            }
            else if (var4 == Blocks.anvil)
            {
                var5 = (new ItemAnvilBlock(Blocks.anvil)).setUnlocalizedName("anvil");
            }
            else if (var4 == Blocks.double_plant)
            {
                var5 = (new ItemDoublePlant(Blocks.double_plant, Blocks.double_plant, BlockDoublePlant.field_149892_a)).setUnlocalizedName("doublePlant");
            }
            else
            {
                if (var1.contains(var4))
                {
                    continue;
                }

                var5 = new ItemBlock(var4);
            }

            itemRegistry.addObject(Block.getIdFromBlock(var4), var3, var5);
        }
    }

    public Item setMaxStackSize(int p_77625_1_)
    {
        this.maxStackSize = p_77625_1_;
        return this;
    }
    
    public Item setCraftingCost(int p1)
    {
    	this.craftingCost = p1;
    	return this;
    }
    
    public Item setWeight(float f)
    {
    	this.weight = f;
    	return this;
    }
       
    public float getWeight()
    {
    	Block blockitem = Block.getBlockFromItem(this);
    	
    	if(this instanceof ItemBlock)
    	{
    		return blockitem.getWeight();
    	}
    	else return this.weight;
    }

    /**
     * Returns 0 for /terrain.png, 1 for /gui/items.png
     */
    public int getSpriteNumber()
    {
        return 1;
    }

    /**
     * Gets an icon index based on an item's damage value
     */
    public IIcon getIconFromDamage(int p_77617_1_)
    {
        return this.itemIcon;
    }

    /**
     * Returns the icon index of the stack given as argument.
     */
    public final IIcon getIconIndex(ItemStack p_77650_1_)
    {
        return this.getIconFromDamage(p_77650_1_.getItemDamage());
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public boolean onItemUse(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int x, int y, int z, int side, float hitX, float hitY, float hitZ)
    {
    	if(side == 0) return false;
    	
    	
    	
        return false;
    }

    public float func_150893_a(ItemStack p_150893_1_, Block p_150893_2_)
    {
        return 1.0F;
    }

    /**
     * Called whenever this item is equipped and the right mouse button is pressed. Args: itemStack, world, entityPlayer
     */
    public ItemStack onItemRightClick(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_)
    {
        return p_77659_1_;
    }

    public ItemStack onEaten(ItemStack p_77654_1_, World p_77654_2_, EntityPlayer p_77654_3_)
    {
        return p_77654_1_;
    }

    /**
     * Returns the maximum size of the stack for a specific item.
     */
    public int getItemStackLimit()
    {
        return this.maxStackSize;
    }
    
    public int getCraftingCost()
    {
    	Block blockitem = Block.getBlockFromItem(this);
    	
    	if(this instanceof ItemBlock)
    	{
    		return blockitem.getCraftingCost();
    	}
    	else return this.craftingCost;
    }

    /**
     * Returns the metadata of the block which this Item (ItemBlock) can place
     */
    public int getMetadata(int p_77647_1_)
    {
        return 0;
    }
    
    public int getMetadata(ItemStack stack)
    {
        return stack.getItemDamage();
    }

    public boolean getHasSubtypes()
    {
        return this.hasSubtypes;
    }

    protected Item setHasSubtypes(boolean p_77627_1_)
    {
        this.hasSubtypes = p_77627_1_;
        return this;
    }

    /**
     * Returns the maximum damage an item can take.
     */
    public int getMaxDamage()
    {
        return this.maxDamage;
    }

    /**
     * set max damage of an Item
     */
    protected Item setMaxDamage(int p_77656_1_)
    {
        this.maxDamage = p_77656_1_;
        return this;
    }

    public boolean isDamageable()
    {
        return this.maxDamage > 0 && !this.hasSubtypes;
    }

    /**
     * Current implementations of this method in child classes do not use the entry argument beside ev. They just raise
     * the damage on the stack.
     */
    public boolean hitEntity(ItemStack p_77644_1_, EntityLivingBase p_77644_2_, EntityLivingBase p_77644_3_)
    {
        return false;
    }

    public boolean onBlockDestroyed(ItemStack p_150894_1_, World p_150894_2_, Block p_150894_3_, int p_150894_4_, int p_150894_5_, int p_150894_6_, EntityLivingBase p_150894_7_)
    {
        return false;
    }

    public boolean func_150897_b(Block p_150897_1_)
    {
        return false;
    }

    /**
     * Returns true if the item can be used on the given entity, e.g. shears on sheep.
     */
    public boolean itemInteractionForEntity(ItemStack p_111207_1_, EntityPlayer p_111207_2_, EntityLivingBase p_111207_3_)
    {
        return false;
    }

    /**
     * Sets bFull3D to True and return the object.
     */
    public Item setFull3D()
    {
        this.bFull3D = true;
        return this;
    }

    /**
     * Returns True is the item is renderer in full 3D when hold.
     */
    public boolean isFull3D()
    {
        return this.bFull3D;
    }

    /**
     * Returns true if this item should be rotated by 180 degrees around the Y axis when being held in an entities
     * hands.
     */
    public boolean shouldRotateAroundWhenRendering()
    {
        return false;
    }

    /**
     * Sets the unlocalized name of this item to the string passed as the parameter, prefixed by "item."
     */
    public Item setUnlocalizedName(String p_77655_1_)
    {
        this.unlocalizedName = p_77655_1_;
        return this;
    }

    /**
     * Translates the unlocalized name of this item, but without the .name suffix, so the translation fails and the
     * unlocalized name itself is returned.
     */
    public String getUnlocalizedNameInefficiently(ItemStack p_77657_1_)
    {
        String var2 = this.getUnlocalizedName(p_77657_1_);
        return var2 == null ? "" : StatCollector.translateToLocal(var2);
    }

    /**
     * Returns the unlocalized name of this item.
     */
    public String getUnlocalizedName()
    {
        return "item." + this.unlocalizedName;
    }

    /**
     * Returns the unlocalized name of this item. This version accepts an ItemStack so different stacks can have
     * different names based on their damage or NBT.
     */
    public String getUnlocalizedName(ItemStack p_77667_1_)
    {
        return "item." + this.unlocalizedName;
    }

    public Item setContainerItem(Item p_77642_1_)
    {
        this.containerItem = p_77642_1_;
        return this;
    }

    /**
     * If this returns true, after a recipe involving this item is crafted the container item will be added to the
     * player's inventory instead of remaining in the crafting grid.
     */
    public boolean doesContainerItemLeaveCraftingGrid(ItemStack p_77630_1_)
    {
        return true;
    }

    /**
     * If this function returns true (or the item is damageable), the ItemStack's NBT tag will be sent to the client.
     */
    public boolean getShareTag()
    {
        return true;
    }

    public Item getContainerItem()
    {
        return this.containerItem;
    }

    /**
     * True if this Item has a container item (a.k.a. crafting result)
     */
    public boolean hasContainerItem()
    {
        return this.containerItem != null;
    }

    public int getColorFromItemStack(ItemStack p_82790_1_, int p_82790_2_)
    {
        return 16777215;
    }

    /**
     * Called each tick as long the item is on a player inventory. Uses by maps to check if is on a player hand and
     * update it's contents.
     */
    public void onUpdate(ItemStack p_77663_1_, World p_77663_2_, Entity p_77663_3_, int p_77663_4_, boolean p_77663_5_) {}

    /**
     * Called when item is crafted/smelted. Used only by maps so far.
     */
    public void onCreated(ItemStack p_77622_1_, World p_77622_2_, EntityPlayer p_77622_3_) {}

    /**
     * false for all Items except sub-classes of ItemMapBase
     */
    public boolean isMap()
    {
        return false;
    }

    /**
     * returns the action that specifies what animation to play when the items is being used
     */
    public EnumAction getItemUseAction(ItemStack p_77661_1_)
    {
        return EnumAction.none;
    }

    /**
     * How long it takes to use or consume an item
     */
    public int getMaxItemUseDuration(ItemStack p_77626_1_)
    {
        return 0;
    }

    /**
     * called when the player releases the use item button. Args: itemstack, world, entityplayer, itemInUseCount
     */
    public void onPlayerStoppedUsing(ItemStack p_77615_1_, World p_77615_2_, EntityPlayer p_77615_3_, int p_77615_4_) {}

    /**
     * Sets the string representing this item's effect on a potion when used as an ingredient.
     */
    protected Item setPotionEffect(String p_77631_1_)
    {
        this.potionEffect = p_77631_1_;
        return this;
    }

    public String getPotionEffect(ItemStack p_150896_1_)
    {
        return this.potionEffect;
    }

    public boolean isPotionIngredient(ItemStack p_150892_1_)
    {
        return this.getPotionEffect(p_150892_1_) != null;
    }

    /**
     * allows items to add custom lines of information to the mouseover description
     */
    public void addInformation(ItemStack p_77624_1_, EntityPlayer p_77624_2_, List p_77624_3_, boolean p_77624_4_) {}

    public String getItemStackDisplayName(ItemStack p_77653_1_)
    {
    	Item item = p_77653_1_.getItem();
    	if(item == Items.orange) 				return "Orange";
    	else if(item == Items.apple_green) 		return "Green Apple";
    	else if(item == Items.golden_egg) 		return "Golden Egg";
    	else if(item == Items.bomb) 			return "Bomb";
    	else if(item == Items.mashed_potatoes) 	return "Mashed Potatoes";
    	else if(item == Items.glowing_stew) 	return "Glowing Mix";
    	else if(item == Items.porkchop_boiled) 	return "Boiled Porkchop";
    	else if(item == Items.beef_boiled) 		return "Boiled Beef";
    	else if(item == Items.flour) 			return "Flour";
    	else if(item == Items.beetroot) 		return "Beetroot";
    	else if(item == Items.cave_map) 		return "Empty Cave Map";
    	else if(item == Items.filled_cave_map) 	return "Cave Map";
    	else if(item == Item.getItemById(464)) 	return "Red Mushroom";
    	else if(item == Item.getItemById(465)) 	return "Brown Mushroom";
    	else if(item == Item.getItemById(466)) 	return "Bioluminescent Mushroom";
    	else if(item == Items.gold_chunk) 		return "Gold Chunk";
    	else if(item == Items.iron_chunk) 		return "Iron Chunk";
    	else if(item == Items.iron_nugget) 		return "Iron Nugget";
    	else if(item == Items.quiver) 			return "Quiver";
    	else if(item == Items.windmill_detail) 	return "Windmill Detail";
    	else if(item == Items.dough) 			return "Dough";
    	else if(item == Items.sea_salt) 		return "Sea Salt";
    	else if(item == Items.sunflower_oil) 	return "Sunflower Oil";
    	else if(item == Items.gold_dust) 		return "Gold Dust";
    	else if(item == Items.gear) 			return "Gear";
    	else if(item == Items.iron_dust) 		return "Iron Dust";
    	else if(item == Items.beetroot_soup) 	return "Beetrout Soup";
    	else if(item == Items.flint_lighter) 	return "Flint Lighter";
    	//else if(item == Items.knowledge_book) 	return "Knowledge Book";
    	
    	if(Item.getIdFromItem(item) == 247)		return "Pig Carcas";
    	if(Item.getIdFromItem(item) == 248)		return "Sheep Carcas";
    	if(Item.getIdFromItem(item) == 249)		return "Cow Carcas";
    	if(Item.getIdFromItem(item) == 250)		return "Chicken Carcas";
    	if(Item.getIdFromItem(item) == 251)		return "Squid Carcas";
    	if(Item.getIdFromItem(item) == 252)		return "Pig";
    	if(Item.getIdFromItem(item) == 253)		return "Sheep";
    	if(Item.getIdFromItem(item) == 254)		return "Cow";
    	if(Item.getIdFromItem(item) == 255)		return "Chicken";
    	
    	Block block = Block.getBlockFromItem(p_77653_1_.getItem());
    			
    	if (block == Blocks.cage) 				return "Cage";
    	if (block == Blocks.obsidian_molten) 	return "Molten Obsidian";
    	if (block == Blocks.hibachi) 			return "Hibachi";
    	if (block == Blocks.iron_trapdoor) 		return "Iron Trapdoor";
        if (block == Blocks.glowing_mushroom) 	return "Glowing Mushroom";
   	    if (block == Blocks.lantern) 			return "Lantern";
   	    if (block == Blocks.limegrass) 			return "Limegrass";
   	    if (block == Blocks.acorn) 				return "Acorn";
   	    if (block == Blocks.cyan_flower) 		return "Cyan Rose";    	    
   	    if (block == Blocks.lectern) 			return "Lectern";
    	if (block == Block.getBlockById(234)) 	return "Sea Shell";
        if (block == Block.getBlockById(235)) 	return "Sea Shell";
        if (block == Block.getBlockById(236)) 	return "Sea Shell";
        if (block == Block.getBlockById(237)) 	return "Sea Shell";
        if (block == Block.getBlockById(238)) 	return "Sea Shell";
        if (block == Blocks.windmill) 			return "Windmill";
        if (block == Blocks.oven) 				return "Oven";
        if (block == Blocks.stonecutter) 		return "Stonecutter";
        if (block == Blocks.millingstone) 		return "Milling Stone";
        if (block == Blocks.cooking_table) 		return "Cooking Table";
        if (block == Blocks.gearbox) 			return "Gear Box";
        
        return ("" + StatCollector.translateToLocal(this.getUnlocalizedNameInefficiently(p_77653_1_) + ".name")).trim();
    }

    public boolean hasEffect(ItemStack p_77636_1_)
    {
        return p_77636_1_.isItemEnchanted();
    }

    /**
     * Return an item rarity from EnumRarity
     */
    public EnumRarity getRarity(ItemStack p_77613_1_)
    {
        return p_77613_1_.isItemEnchanted() ? EnumRarity.rare : EnumRarity.common;
    }

    /**
     * Checks isDamagable and if it cannot be stacked
     */
    public boolean isItemTool(ItemStack p_77616_1_)
    {
        return this.getItemStackLimit() == 1 && this.isDamageable();
    }

    protected MovingObjectPosition getMovingObjectPositionFromPlayer(World p_77621_1_, EntityPlayer p_77621_2_, boolean p_77621_3_)
    {
        float var4 = 1.0F;
        float var5 = p_77621_2_.prevRotationPitch + (p_77621_2_.rotationPitch - p_77621_2_.prevRotationPitch) * var4;
        float var6 = p_77621_2_.prevRotationYaw + (p_77621_2_.rotationYaw - p_77621_2_.prevRotationYaw) * var4;
        double var7 = p_77621_2_.prevPosX + (p_77621_2_.posX - p_77621_2_.prevPosX) * (double)var4;
        double var9 = p_77621_2_.prevPosY + (p_77621_2_.posY - p_77621_2_.prevPosY) * (double)var4 + 1.62D - (double)p_77621_2_.yOffset;
        double var11 = p_77621_2_.prevPosZ + (p_77621_2_.posZ - p_77621_2_.prevPosZ) * (double)var4;
        Vec3 var13 = Vec3.createVectorHelper(var7, var9, var11);
        float var14 = MathHelper.cos(-var6 * 0.017453292F - (float)Math.PI);
        float var15 = MathHelper.sin(-var6 * 0.017453292F - (float)Math.PI);
        float var16 = -MathHelper.cos(-var5 * 0.017453292F);
        float var17 = MathHelper.sin(-var5 * 0.017453292F);
        float var18 = var15 * var16;
        float var20 = var14 * var16;
        double var21 = 5.0D;
        Vec3 var23 = var13.addVector((double)var18 * var21, (double)var17 * var21, (double)var20 * var21);
        return p_77621_1_.rayTraceBlocks(var13, var23, p_77621_3_, !p_77621_3_, false);
    }

    /**
     * Return the enchantability factor of the item, most of the time is based on material.
     */
    public int getItemEnchantability()
    {
        return 0;
    }

    public boolean requiresMultipleRenderPasses()
    {
        return false;
    }

    /**
     * Gets an icon index based on an item's damage value and the given render pass
     */
    public IIcon getIconFromDamageForRenderPass(int p_77618_1_, int p_77618_2_)
    {
        return this.getIconFromDamage(p_77618_1_);
    }

    /**
     * This returns the sub items
     */
    public void getSubItems(Item p_150895_1_, CreativeTabs p_150895_2_, List p_150895_3_)
    {
        p_150895_3_.add(new ItemStack(p_150895_1_, 1, 0));
    }

    /**
     * gets the CreativeTab this item is displayed on
     */
    public CreativeTabs getCreativeTab()
    {
        return this.tabToDisplayOn;
    }

    /**
     * returns this;
     */
    public Item setCreativeTab(CreativeTabs p_77637_1_)
    {
        this.tabToDisplayOn = p_77637_1_;
        return this;
    }

    /**
     * Returns true if players can use this item to affect the world (e.g. placing blocks, placing ender eyes in portal)
     * when not in creative
     */
    public boolean canItemEditBlocks()
    {
        return true;
    }

    /**
     * Return whether this item is repairable in an anvil.
     */
    public boolean getIsRepairable(ItemStack p_82789_1_, ItemStack p_82789_2_)
    {
        return false;
    }

    public void registerIcons(IIconRegister p_94581_1_)
    {
        this.itemIcon = p_94581_1_.registerIcon(this.getIconString());
    }

    /**
     * Gets a map of item attribute modifiers, used by ItemSword to increase hit damage.
     */
    public Multimap getItemAttributeModifiers()
    {
        return HashMultimap.create();
    }

    protected Item setTextureName(String p_111206_1_)
    {
        this.iconString = p_111206_1_;
        return this;
    }

    /**
     * Returns the string associated with this Item's Icon.
     */
    public String getIconString()
    {
        return this.iconString == null ? "MISSING_ICON_ITEM_" + itemRegistry.getIDForObject(this) + "_" + this.unlocalizedName : this.iconString;
    }

    public static enum ToolMaterial
    {
        WOOD("WOOD", 0, 0, 59, 2.0F, 0.0F, 15),
        STONE("STONE", 1, 1, 131, 4.0F, 1.0F, 5),
        IRON("IRON", 2, 2, 250, 6.0F, 2.0F, 14),
        EMERALD("EMERALD", 3, 3, 1119, 8.0F, 3.0F, 10),
        GOLD("GOLD", 4, 0, 32, 12.0F, 0.0F, 22);
        private final int harvestLevel;
        private final int maxUses;
        private final float efficiencyOnProperMaterial;
        private final float damageVsEntity;
        private final int enchantability;

        private static final Item.ToolMaterial[] $VALUES = new Item.ToolMaterial[]{WOOD, STONE, IRON, EMERALD, GOLD};
        private static final String __OBFID = "CL_00000042";

        private ToolMaterial(String p_i1874_1_, int p_i1874_2_, int p_i1874_3_, int p_i1874_4_, float p_i1874_5_, float p_i1874_6_, int p_i1874_7_)
        {
            this.harvestLevel = p_i1874_3_;
            this.maxUses = p_i1874_4_;
            this.efficiencyOnProperMaterial = p_i1874_5_;
            this.damageVsEntity = p_i1874_6_;
            this.enchantability = p_i1874_7_;
        }

        public int getMaxUses()
        {
            return this.maxUses;
        }

        public float getEfficiencyOnProperMaterial()
        {
            return this.efficiencyOnProperMaterial;
        }

        public float getDamageVsEntity()
        {
            return this.damageVsEntity;
        }

        public int getHarvestLevel()
        {
            return this.harvestLevel;
        }

        public int getEnchantability()
        {
            return this.enchantability;
        }

        public Item func_150995_f()
        {
            return this == WOOD ? Item.getItemFromBlock(Blocks.planks) : (this == STONE ? Item.getItemFromBlock(Blocks.cobblestone) : (this == GOLD ? Items.gold_ingot : (this == IRON ? Items.iron_ingot : (this == EMERALD ? Items.diamond : null))));
        }
    }
    
	public ArrayList<ItemStack> getDrops(World world, int x, int y, int z,
			int metadata) {
		// TODO Auto-generated method stub
		return null;
	}
}
