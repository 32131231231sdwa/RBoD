package net.minecraft.tileentity;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

import net.minecraft.block.Block;
import net.minecraft.block.BlockItem.TileEntityItemBlock;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLectern.TileEntityLectern;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.world.World;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TileEntity
{
    private static final Logger logger = LogManager.getLogger();

    /**
     * A HashMap storing string names of classes mapping to the actual java.lang.Class type.
     */
    private static Map nameToClassMap = new HashMap();

    /**
     * A HashMap storing the classes and mapping to the string names (reverse of nameToClassMap).
     */
    private static Map classToNameMap = new HashMap();

    /** the instance of the world the tile entity is in. */
    protected World worldObj;
    public int coordX;
    public int coordY;
    public int coordZ;
    protected boolean tileEntityInvalid;
    public int blockMetadata = -1;

    /** the Block type that this TileEntity is contained within */
    public Block blockType;
    private static final String __OBFID = "CL_00000340";

    private static void registerTileEntity(Class p_145826_0_, String p_145826_1_)
    {
        if (nameToClassMap.containsKey(p_145826_1_))
        {
            throw new IllegalArgumentException("Duplicate id: " + p_145826_1_);
        }
        else
        {
            nameToClassMap.put(p_145826_1_, p_145826_0_);
            classToNameMap.put(p_145826_0_, p_145826_1_);
        }
    }

    /**
     * Returns the worldObj for this tileEntity.
     */
    public World getWorldObj()
    {
        return this.worldObj;
    }

    /**
     * Sets the worldObj for this tileEntity.
     */
    public void setWorldObj(World p_145834_1_)
    {
        this.worldObj = p_145834_1_;
    }

    /**
     * Returns true if the worldObj isn't null.
     */
    public boolean hasWorldObj()
    {
        return this.worldObj != null;
    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        this.coordX = p_145839_1_.getInteger("x");
        this.coordY = p_145839_1_.getInteger("y");
        this.coordZ = p_145839_1_.getInteger("z");
    }

    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        String var2 = (String)classToNameMap.get(this.getClass());

        if (var2 == null)
        {
            throw new RuntimeException(this.getClass() + " is missing a mapping! This is a bug!");
        }
        else
        {
            p_145841_1_.setString("id", var2);
            p_145841_1_.setInteger("x", this.coordX);
            p_145841_1_.setInteger("y", this.coordY);
            p_145841_1_.setInteger("z", this.coordZ);
        }
    }

    public void updateEntity() {}

    /**
     * Creates a new entity and loads its data from the specified NBT.
     */
    public static TileEntity createAndLoadEntity(NBTTagCompound p_145827_0_)
    {
        TileEntity var1 = null;

        try
        {
            Class var2 = (Class)nameToClassMap.get(p_145827_0_.getString("id"));

            if (var2 != null)
            {
                var1 = (TileEntity)var2.newInstance();
            }
        }
        catch (Exception var3)
        {
            var3.printStackTrace();
        }

        if (var1 != null)
        {
            var1.readFromNBT(p_145827_0_);
        }
        else
        {
            logger.warn("Skipping BlockEntity with id " + p_145827_0_.getString("id"));
        }

        return var1;
    }

    public int getBlockMetadata()
    {
        if (this.blockMetadata == -1)
        {
            this.blockMetadata = this.worldObj.getBlockMetadata(this.coordX, this.coordY, this.coordZ);
        }

        return this.blockMetadata;
    }

    /**
     * Called when an the contents of an Inventory change, usually
     */
    public void onInventoryChanged()
    {
        if (this.worldObj != null)
        {
            this.blockMetadata = this.worldObj.getBlockMetadata(this.coordX, this.coordY, this.coordZ);
            this.worldObj.func_147476_b(this.coordX, this.coordY, this.coordZ, this);

            if (this.getBlockType() != Blocks.air)
            {
                this.worldObj.func_147453_f(this.coordX, this.coordY, this.coordZ, this.getBlockType());
            }
        }
    }

    /**
     * Returns the square of the distance between this entity and the passed in coordinates.
     */
    public double getDistanceFrom(double p_145835_1_, double p_145835_3_, double p_145835_5_)
    {
        double var7 = (double)this.coordX + 0.5D - p_145835_1_;
        double var9 = (double)this.coordY + 0.5D - p_145835_3_;
        double var11 = (double)this.coordZ + 0.5D - p_145835_5_;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public double getMaxRenderDistanceSquared()
    {
        return 4096.0D;
    }

    /**
     * Gets the block type at the location of this entity (client-only).
     */
    public Block getBlockType()
    {
        if (this.blockType == null)
        {
            this.blockType = this.worldObj.getBlock(this.coordX, this.coordY, this.coordZ);
        }

        return this.blockType;
    }

    /**
     * Overriden in a sign to provide the text.
     */
    public Packet getDescriptionPacket()
    {
        return null;
    }

    public boolean isInvalid()
    {
        return this.tileEntityInvalid;
    }

    /**
     * invalidates a tile entity
     */
    public void invalidate()
    {
        this.tileEntityInvalid = true;
    }

    /**
     * validates a tile entity
     */
    public void validate()
    {
        this.tileEntityInvalid = false;
    }

    public boolean receiveClientEvent(int p_145842_1_, int p_145842_2_)
    {
        return false;
    }

    public void updateContainingBlockInfo()
    {
        this.blockType = null;
        this.blockMetadata = -1;
    }

    public void func_145828_a(CrashReportCategory p_145828_1_)
    {
        p_145828_1_.addCrashSectionCallable("Name", new Callable()
        {
            private static final String __OBFID = "CL_00000341";
            public String call()
            {
                return (String)TileEntity.classToNameMap.get(TileEntity.this.getClass()) + " // " + TileEntity.this.getClass().getCanonicalName();
            }
        });
        CrashReportCategory.func_147153_a(p_145828_1_, this.coordX, this.coordY, this.coordZ, this.getBlockType(), this.getBlockMetadata());
        p_145828_1_.addCrashSectionCallable("Actual block type", new Callable()
        {
            private static final String __OBFID = "CL_00000343";
            public String call()
            {
                int var1 = Block.getIdFromBlock(TileEntity.this.worldObj.getBlock(TileEntity.this.coordX, TileEntity.this.coordY, TileEntity.this.coordZ));

                try
                {
                    return String.format("ID #%d (%s // %s)", new Object[] {Integer.valueOf(var1), Block.getBlockById(var1).getUnlocalizedName(), Block.getBlockById(var1).getClass().getCanonicalName()});
                }
                catch (Throwable var3)
                {
                    return "ID #" + var1;
                }
            }
        });
        p_145828_1_.addCrashSectionCallable("Actual block data value", new Callable()
        {
            private static final String __OBFID = "CL_00000344";
            public String call()
            {
                int var1 = TileEntity.this.worldObj.getBlockMetadata(TileEntity.this.coordX, TileEntity.this.coordY, TileEntity.this.coordZ);

                if (var1 < 0)
                {
                    return "Unknown? (Got " + var1 + ")";
                }
                else
                {
                    String var2 = String.format("%4s", new Object[] {Integer.toBinaryString(var1)}).replace(" ", "0");
                    return String.format("%1$d / 0x%1$X / 0b%2$s", new Object[] {Integer.valueOf(var1), var2});
                }
            }
        });
    }

    static
    {
        registerTileEntity(TileEntityFurnace.class, "Furnace");
        registerTileEntity(TileEntityChest.class, "Chest");
        registerTileEntity(TileEntityEnderChest.class, "EnderChest");
        registerTileEntity(BlockJukebox.TileEntityJukebox.class, "RecordPlayer");
        registerTileEntity(TileEntityDispenser.class, "Trap");
        registerTileEntity(TileEntityDropper.class, "Dropper");
        registerTileEntity(TileEntitySign.class, "Sign");
        registerTileEntity(TileEntityMobSpawner.class, "MobSpawner");
        registerTileEntity(TileEntityNote.class, "Music");
        registerTileEntity(TileEntityPiston.class, "Piston");
        registerTileEntity(TileEntityBrewingStand.class, "Cauldron");
        registerTileEntity(TileEntityEnchantmentTable.class, "EnchantTable");
        registerTileEntity(TileEntityEndPortal.class, "Airportal");
        registerTileEntity(TileEntityCommandBlock.class, "Control");
        registerTileEntity(TileEntityBeacon.class, "Beacon");
        registerTileEntity(TileEntitySkull.class, "Skull");
        registerTileEntity(TileEntityDaylightDetector.class, "DLDetector");
        registerTileEntity(TileEntityHopper.class, "Hopper");
        registerTileEntity(TileEntityComparator.class, "Comparator");
        registerTileEntity(TileEntityFlowerPot.class, "FlowerPot");
        registerTileEntity(TileEntityLever.class, "Lever");
        registerTileEntity(TileEntityDoor.class, "Door");
        registerTileEntity(TileEntityLectern.class, "Lectern");
        registerTileEntity(TileEntityTrapDoor.class, "TrapDoor");
        registerTileEntity(TileEntityPopping.class, "PoppingPlant");
        registerTileEntity(TileEntityItemBlock.class, "ItemBlock");
        registerTileEntity(TileEntityOven.class, "Oven");
        registerTileEntity(TileEntityTable.class, "Table");
        registerTileEntity(TileEntityWindow.class, "Window");
        registerTileEntity(TileEntitySprinkler.class, "Sprkinkler");
        registerTileEntity(TileEntityButcheryTable.class, "BTable");
    }
}
