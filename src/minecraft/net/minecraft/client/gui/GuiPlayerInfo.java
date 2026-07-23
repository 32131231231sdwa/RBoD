package net.minecraft.client.gui;

public class GuiPlayerInfo
{
    /** The string value of the object */
    public final String name;

    /** Player name in lowercase. */
    private final String nameinLowerCase;

    /** Player response time to server in milliseconds */
    public int responseTime;
    private static final String __OBFID = "CL_00000888";

    public GuiPlayerInfo(String p_i1190_1_, GuiMainMenu guimainmenu, int i, int j)
    {
        mainMenu = guimainmenu;
        this.name = p_i1190_1_;
        this.nameinLowerCase = p_i1190_1_.toLowerCase();
        field_1312_a = field_1311_b = (double)(10 + j) + GuiMainMenu.getRand().nextDouble() * 32D + (double)i;
    }
    
    public void func_875_a()
    {
        field_1311_b = field_1312_a;
        if(field_1312_a > 0.0D)
        {
            field_1314_c -= 0.59999999999999998D;
        }
        field_1312_a += field_1314_c;
        field_1314_c *= 0.90000000000000002D;
        if(field_1312_a < 0.0D)
        {
            field_1312_a = 0.0D;
            field_1314_c = 0.0D;
        }
    }
    
    public double field_1312_a;
    public double field_1311_b;
    public double field_1314_c;
    final GuiMainMenu mainMenu; /* synthetic field */
}
