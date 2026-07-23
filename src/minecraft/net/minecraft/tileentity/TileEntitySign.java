package net.minecraft.tileentity;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S33PacketUpdateSign;

public class TileEntitySign extends TileEntity
{
    public String[] prgstr = new String[] {"", "", "", ""};
    public int field_145918_i = -1;
    private boolean field_145916_j = true;
    private EntityPlayer field_145917_k;
    public int progressLvl = 1;
    private static final String __OBFID = "CL_00000363";

    public void writeToNBT(NBTTagCompound p_145841_1_)
    {
        super.writeToNBT(p_145841_1_);
        p_145841_1_.setString("Text1", this.prgstr[0]);
        p_145841_1_.setString("Text2", this.prgstr[1]);
        p_145841_1_.setString("Text3", this.prgstr[2]);
        p_145841_1_.setString("Text4", this.prgstr[3]);
        p_145841_1_.setInteger("Progress", this.progressLvl);
    }

    public void readFromNBT(NBTTagCompound p_145839_1_)
    {
        this.field_145916_j = false;
        super.readFromNBT(p_145839_1_);
        this.progressLvl = p_145839_1_.getInteger("Progress");
        for (int var2 = 0; var2 < 4; ++var2)
        {
            this.prgstr[var2] = p_145839_1_.getString("Text" + (var2 + 1));

            if (this.prgstr[var2].length() > 15)
            {
                this.prgstr[var2] = this.prgstr[var2].substring(0, 15);
            }
        }
    }

    /**
     * Overriden in a sign to provide the text.
     */
    public Packet getDescriptionPacket()
    {
        String[] var1 = new String[4];
        System.arraycopy(this.prgstr, 0, var1, 0, 4);
        return new S33PacketUpdateSign(this.coordX, this.coordY, this.coordZ, var1);
    }

    public boolean func_145914_a()
    {
        return this.field_145916_j;
    }

    public void func_145913_a(boolean p_145913_1_)
    {
        this.field_145916_j = p_145913_1_;

        if (!p_145913_1_)
        {
            this.field_145917_k = null;
        }
    }

    public void func_145912_a(EntityPlayer p_145912_1_)
    {
        this.field_145917_k = p_145912_1_;
    }

    public EntityPlayer func_145911_b()
    {
        return this.field_145917_k;
    }
}
