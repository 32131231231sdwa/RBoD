package net.minecraft.block;

import java.util.Random;

import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IIcon;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public abstract class BlockLiquid extends Block
{
    private IIcon[] field_149806_a;
    private static final String __OBFID = "CL_00000265";

    protected BlockLiquid(Material p_i45413_1_)
    {
        super(p_i45413_1_);
        float var2 = 0.0F;
        float var3 = 0.0F;
        this.setBlockBounds(0.0F + var3, 0.0F + var2, 0.0F + var3, 1.0F + var3, 1.0F + var2, 1.0F + var3);
        this.setTickRandomly(true);
    }

    public boolean getBlocksMovement(IBlockAccess p_149655_1_, int p_149655_2_, int p_149655_3_, int p_149655_4_)
    {
        return this.blockMaterial != Material.lava;
    }

    public int getBlockColor()
    {
        return 16777215;
    }

    /**
     * Returns a integer with hex for 0xrrggbb with this color multiplied against the blocks color. Note only called
     * when first determining what to render.
     */
    public int colorMultiplier(IBlockAccess p_149720_1_, int p_149720_2_, int p_149720_3_, int p_149720_4_)
    {
        if (this.blockMaterial != Material.water || p_149720_3_!=62)
        {
            return 16777215;
        }
        else
        {
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;
            
            int i1 = 5;
            int i2 = 121;

            for (int var8 = -i1; var8 <= i1; ++var8)
            {
                for (int var9 = -i1; var9 <= i1; ++var9)
                {
                    int var10 = p_149720_1_.getBiomeGenForCoords(p_149720_2_ + var9, p_149720_4_ + var8).waterColorMultiplier;
                    var5 += (var10 & 16711680) >> 16;
                    var6 += (var10 & 65280) >> 8;
                    var7 += var10 & 255;
                }
            }
            
            return (var5 / i2 & 255) << 16 | (var6 / i2 & 255) << 8 | var7 / i2 & 255;
        }
    }

    public static float func_149801_b(int p_149801_0_)
    {
        if (p_149801_0_ >= 8)
        {
            p_149801_0_ = 0;
        }

        return (float)(p_149801_0_ + 1) / 9.0F;
    }

    /**
     * Gets the block's texture. Args: side, meta
     */
    public IIcon getIcon(int p_149691_1_, int p_149691_2_)
    {
        return p_149691_1_ != 0 && p_149691_1_ != 1 ? this.field_149806_a[1] : this.field_149806_a[0];
    }

    protected int func_149804_e(World p_149804_1_, int p_149804_2_, int p_149804_3_, int p_149804_4_)
    {
        return p_149804_1_.getBlock(p_149804_2_, p_149804_3_, p_149804_4_).getMaterial() == this.blockMaterial ? p_149804_1_.getBlockMetadata(p_149804_2_, p_149804_3_, p_149804_4_) : -1;
    }

    protected int func_149798_e(IBlockAccess p_149798_1_, int p_149798_2_, int p_149798_3_, int p_149798_4_)
    {
        if (p_149798_1_.getBlock(p_149798_2_, p_149798_3_, p_149798_4_).getMaterial() != this.blockMaterial)
        {
            return -1;
        }
        else
        {
            int var5 = p_149798_1_.getBlockMetadata(p_149798_2_, p_149798_3_, p_149798_4_);

            if (var5 >= 8)
            {
                var5 = 0;
            }

            return var5;
        }
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    /**
     * Returns whether this block is collideable based on the arguments passed in \n@param par1 block metaData \n@param
     * par2 whether the player right-clicked while holding a boat
     */
    public boolean canCollideCheck(int p_149678_1_, boolean p_149678_2_)
    {
        return p_149678_2_ && p_149678_1_ == 0;
    }

    public boolean isBlockSolid(IBlockAccess p_149747_1_, int p_149747_2_, int p_149747_3_, int p_149747_4_, int p_149747_5_)
    {
        Material var6 = p_149747_1_.getBlock(p_149747_2_, p_149747_3_, p_149747_4_).getMaterial();
        return var6 == this.blockMaterial ? false : (p_149747_5_ == 1 ? true : (var6 == Material.ice ? false : super.isBlockSolid(p_149747_1_, p_149747_2_, p_149747_3_, p_149747_4_, p_149747_5_)));
    }

    public boolean shouldSideBeRendered(IBlockAccess world, int x, int y, int z, int side)
    {
    	Block[] waterBlocks = {Blocks.wooden_door, Blocks.iron_bars, Blocks.glass_pane, Blocks.iron_door, Blocks.bed, Blocks.standing_sign, Blocks.wall_sign, Blocks.reeds, Blocks.scarecrow, Blocks.fence, Blocks.ladder, Blocks.skull, Blocks.trapdoor, Blocks.iron_trapdoor, Blocks.web, Block.getBlockById(177), Block.getBlockById(178)};
        Material var6 = world.getBlock(x, y, z).getMaterial();
        Block block = world.getBlock(x, y, z);
        int meta = world.getBlockMetadata(x, y, z);
		
        boolean flag = false;
        
        for(int i = 0; i < waterBlocks.length; i++)
        {
	        if(block == waterBlocks[i] && side == 1 &&
	        !world.getBlock(x, y, z).isInWater(world, x, y, z, 15))
	        {
	        	return true;
	        }
        }
        
        for(int i = 0; i < waterBlocks.length; i++)
        {
        	if(block == waterBlocks[i]) flag = true;
        }
        
        if(block instanceof BlockItem)
        {
        	flag = true;
        }
        
        if(world.getBlock(x, y+1, z) instanceof BlockPopping)
        {
        	flag = true;
        }
        
        return var6 == this.blockMaterial || flag ? false : 
        	(side == 1 ? true : super.shouldSideBeRendered(world, x, y, z, side));
    }

    /**
     * Returns a bounding box from the pool of bounding boxes (this means this box can change after the pool has been
     * cleared to be reused)
     */
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_, int p_149668_4_)
    {
        return null;
    }

    /**
     * The type of render function that is called for this block
     */
    public int getRenderType()
    {
        return 4;
    }

    public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_)
    {
        return null;
    }

    /**
     * Returns the quantity of items to drop on block destruction.
     */
    public int quantityDropped(Random p_149745_1_)
    {
        return 0;
    }

    private Vec3 func_149800_f(IBlockAccess p_149800_1_, int p_149800_2_, int p_149800_3_, int p_149800_4_)
    {
        Vec3 var5 = Vec3.createVectorHelper(0.0D, 0.0D, 0.0D);
        int var6 = this.func_149798_e(p_149800_1_, p_149800_2_, p_149800_3_, p_149800_4_);

        for (int var7 = 0; var7 < 4; ++var7)
        {
            int var8 = p_149800_2_;
            int var10 = p_149800_4_;

            if (var7 == 0)
            {
                var8 = p_149800_2_ - 1;
            }

            if (var7 == 1)
            {
                var10 = p_149800_4_ - 1;
            }

            if (var7 == 2)
            {
                ++var8;
            }

            if (var7 == 3)
            {
                ++var10;
            }

            int var11 = this.func_149798_e(p_149800_1_, var8, p_149800_3_, var10);
            int var12;

            if (var11 < 0)
            {
                if (!p_149800_1_.getBlock(var8, p_149800_3_, var10).getMaterial().blocksMovement())
                {
                    var11 = this.func_149798_e(p_149800_1_, var8, p_149800_3_ - 1, var10);

                    if (var11 >= 0)
                    {
                        var12 = var11 - (var6 - 8);
                        var5 = var5.addVector((double)((var8 - p_149800_2_) * var12), (double)((p_149800_3_ - p_149800_3_) * var12), (double)((var10 - p_149800_4_) * var12));
                    }
                }
            }
            else if (var11 >= 0)
            {
                var12 = var11 - var6;
                var5 = var5.addVector((double)((var8 - p_149800_2_) * var12), (double)((p_149800_3_ - p_149800_3_) * var12), (double)((var10 - p_149800_4_) * var12));
            }
        }

        if (p_149800_1_.getBlockMetadata(p_149800_2_, p_149800_3_, p_149800_4_) >= 8)
        {
            boolean var13 = false;

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_, p_149800_3_, p_149800_4_ - 1, 2))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_, p_149800_3_, p_149800_4_ + 1, 3))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_ - 1, p_149800_3_, p_149800_4_, 4))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_ + 1, p_149800_3_, p_149800_4_, 5))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_, p_149800_3_ + 1, p_149800_4_ - 1, 2))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_, p_149800_3_ + 1, p_149800_4_ + 1, 3))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_ - 1, p_149800_3_ + 1, p_149800_4_, 4))
            {
                var13 = true;
            }

            if (var13 || this.isBlockSolid(p_149800_1_, p_149800_2_ + 1, p_149800_3_ + 1, p_149800_4_, 5))
            {
                var13 = true;
            }

            if (var13)
            {
                var5 = var5.normalize().addVector(0.0D, -6.0D, 0.0D);
            }
        }

        var5 = var5.normalize();
        return var5;
    }

    public void velocityToAddToEntity(World p_149640_1_, int p_149640_2_, int p_149640_3_, int p_149640_4_, Entity p_149640_5_, Vec3 p_149640_6_)
    {
        Vec3 var7 = this.func_149800_f(p_149640_1_, p_149640_2_, p_149640_3_, p_149640_4_);
        p_149640_6_.xCoord += var7.xCoord;
        p_149640_6_.yCoord += var7.yCoord;
        p_149640_6_.zCoord += var7.zCoord;
    }

    public int tickRate(World p_149738_1_)
    {
        return this.blockMaterial == Material.water ? 5 : (this.blockMaterial == Material.lava ? (p_149738_1_.provider.hasNoSky ? 10 : 30) : 0);
    }

    public int getBlockBrightness(IBlockAccess p_149677_1_, int p_149677_2_, int p_149677_3_, int p_149677_4_)
    {
        int var5 = p_149677_1_.getLightBrightnessForSkyBlocks(p_149677_2_, p_149677_3_, p_149677_4_, 0);
        int var6 = p_149677_1_.getLightBrightnessForSkyBlocks(p_149677_2_, p_149677_3_ + 1, p_149677_4_, 0);
        int var7 = var5 & 255;
        int var8 = var6 & 255;
        int var9 = var5 >> 16 & 255;
        int var10 = var6 >> 16 & 255;
        return (var7 > var8 ? var7 : var8) | (var9 > var10 ? var9 : var10) << 16;
    }

    /**
     * Returns which pass should this block be rendered on. 0 for solids and 1 for alpha
     */
    public int getRenderBlockPass()
    {
        return this.blockMaterial == Material.water ? 1 : 0;
    }

    /**
     * A randomly called display update to be able to add particles or other items for display
     */
    public void randomDisplayTick(World world, int x, int y, int z, Random rand)
    {
        int l = 0;
        
        Block block = this;
        
        if(rand.nextInt(128) == 0 && (world.getBiomeGenForCoords(x, z) == BiomeGenBase.desert || world.getBiomeGenForCoords(x, z) == BiomeGenBase.desertHills))
        {
        	dryBlockOut(world, x, y, z);
        }

        if (this.blockMaterial == Material.water)
        {
            if (rand.nextInt(10) == 0)
            {

                if (l <= 0 || l >= 8)
                {
                    world.spawnParticle("suspended", (double)((float)x + rand.nextFloat()), (double)((float)y + rand.nextFloat()), (double)((float)z + rand.nextFloat()), 0.0D, 0.0D, 0.0D);
                }
            }

            for (l = 0; l < 0; ++l)
            {
                int i1 = rand.nextInt(4);
                int j1 = x;
                int k1 = z;

                if (i1 == 0)
                {
                    j1 = x - 1;
                }

                if (i1 == 1)
                {
                    ++j1;
                }

                if (i1 == 2)
                {
                    k1 = z - 1;
                }

                if (i1 == 3)
                {
                    ++k1;
                }

                if (world.getBlock(j1, y, k1).getMaterial() == Material.air && (world.getBlock(j1, y - 1, k1).getMaterial().blocksMovement() || world.getBlock(j1, y - 1, k1).getMaterial().isLiquid()))
                {
                    float f = 0.0625F;
                    double d0 = (double)((float)x + rand.nextFloat());
                    double d1 = (double)((float)y + rand.nextFloat());
                    double d2 = (double)((float)z + rand.nextFloat());

                    if (i1 == 0)
                    {
                        d0 = (double)((float)x - f);
                    }

                    if (i1 == 1)
                    {
                        d0 = (double)((float)(x + 1) + f);
                    }

                    if (i1 == 2)
                    {
                        d2 = (double)((float)z - f);
                    }

                    if (i1 == 3)
                    {
                        d2 = (double)((float)(z + 1) + f);
                    }

                    double d3 = 0.0D;
                    double d4 = 0.0D;

                    if (i1 == 0)
                    {
                        d3 = (double)(-f);
                    }

                    if (i1 == 1)
                    {
                        d3 = (double)f;
                    }

                    if (i1 == 2)
                    {
                        d4 = (double)(-f);
                    }

                    if (i1 == 3)
                    {
                        d4 = (double)f;
                    }

                    world.spawnParticle("splash", d0, d1, d2, d3, 0.0D, d4);
                }
            }
        }

        if (this.blockMaterial == Material.water && rand.nextInt(64) == 0)
        {
            l = world.getBlockMetadata(x, y, z);

            if (l > 0 && l < 8 && !isSingleBlock(world, x, y, z))
            {
                world.playSound((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), "liquid.water", rand.nextFloat() * 0.25F + 0.75F, rand.nextFloat() * 1.0F + 0.5F, false);
            }
        }
        
        if (this.blockMaterial == Material.water )
        {
        	l = world.getBlockMetadata(x, y, z);
        	if(l == 0 ){
        	if (world.getBlock(x, y+1, z).getMaterial() == Material.water && world.getBlockMetadata(x, y+1, z) >0
        			&& world.getBlock(x, y+5, z).getMaterial() == Material.water && world.getBlockMetadata(x, y+5, z) >0)   	
        	{
        		for(int i=0; i < 20; i++)
        		{
        			if(rand.nextInt(3) != 0)
        			world.spawnParticle("explode", (double)x+rand.nextDouble() - rand.nextInt(50)*0.01, (double)y+1.1, (double)z+rand.nextDouble() - rand.nextInt(50)*0.01, 0, 0.01D, 0);
        		}
        			if(rand.nextInt(3) == 0)
        		world.playSound((float)x+0.5, (float)y+0.5, (float)z+0.5, "ambient.loops.waterfall", 0.5F, 0.9F + rand.nextFloat()*0.1F, false);
        	}
        	}
        }
        
        if (this.blockMaterial == Material.water && rand.nextInt(2) == 0)
        {
        	Material heat = world.getBlock(x,y-2,z).getMaterial();
        	
        	if(heat == Material.lava || heat == Material.fire){
        		if(rand.nextInt(5) == 0){
	        		world.spawnParticle("cloud", (double)x+0.5, (double)y+1.1, (double)z+0.5, 0.0D, 0.1D, 0.0D);
	        		world.spawnParticle("bubble", (double)x+0.5, (double)y+0.5, (double)z+0.5, 0.0D, 0.0D, 0.0D);
	        		world.spawnParticle("bubble", (double)x+0.5, (double)y+0.5, (double)z+0.5, 0.0D, 0.0D, 0.0D);
	        		world.spawnParticle("bubble", (double)x+0.5, (double)y+0.1, (double)z+0.5, 0.0D, 0.0D, 0.0D);
	        		world.spawnParticle("bubble", (double)x+0.5, (double)y+0.1, (double)z+0.5, 0.0D, 0.0D, 0.0D);
        		if(rand.nextInt(30) == 0 && world.getBlock(x, y-1, z) == Blocks.obsidian_molten)
        			world.playSound((float)x+0.5, (float)y+0.5, (float)z+0.5, "random.boiling", rand.nextFloat() * 0.25F + 0.75F, rand.nextFloat() * 1.0F + 0.5F, false);
        		
        		else if(rand.nextInt(10) == 0)
        		{
        			world.playSound((float)x+0.5, (float)y+0.5, (float)z+0.5, "random.boiling", rand.nextFloat() * 0.25F + 0.75F, rand.nextFloat() * 1.0F + 0.5F, false);
        		}
        		}
        	}
        }
        
        if(!world.canBlockSeeTheSky(x, y, z) && world.getBlock(x, y-1, z) == Blocks.stone && !world.isAirBlock(x, y+1, z) && y<63)
        {
        	if(rand.nextInt(1028) == 0)
        		world.playSound((float)x+0.5, (float)y+0.5, (float)z+0.5, "ambient.cave.cavewater", 3F, 0.9F + rand.nextFloat()*0.1F, false);
        }

        double d5;
        double d6;
        double d7;

        if (this.blockMaterial == Material.lava && world.getBlock(x, y + 1, z).getMaterial() == Material.air && !world.getBlock(x, y + 1, z).isOpaqueCube())
        {
            if (rand.nextInt(100) == 0)
            {
                d5 = (double)((float)x + rand.nextFloat());
                d6 = (double)y + this.field_149756_F;
                d7 = (double)((float)z + rand.nextFloat());
                world.spawnParticle("lava", d5, d6, d7, 0.0D, 0.0D, 0.0D);
                world.playSound(d5, d6, d7, "liquid.lavapop", 0.2F + rand.nextFloat() * 0.2F, 0.9F + rand.nextFloat() * 0.15F, false);
            }

            if (rand.nextInt(200) == 0)
            {
                world.playSound((double)x, (double)y, (double)z, "liquid.lava", 0.2F + rand.nextFloat() * 0.2F, 0.9F + rand.nextFloat() * 0.15F, false);
            }
        }

        if (rand.nextInt(10) == 0 && World.doesBlockHaveSolidTopSurface(world, x, y - 1, z) && !world.getBlock(x, y - 2, z).getMaterial().blocksMovement())
        {
            d5 = (double)((float)x + rand.nextFloat());
            d6 = (double)y - 1.05D;
            d7 = (double)((float)z + rand.nextFloat());

            if (this.blockMaterial == Material.water)
            {
                world.spawnParticle("dripWater", d5, d6, d7, 0.0D, 0.0D, 0.0D);
                if (rand.nextInt(2) == 0)
                	world.playSound((double)((float)d5), (double)((float)d6), (double)((float)d7), "liquid.waterdrop", rand.nextFloat() * 0.25F + 0.75F, rand.nextFloat() * 1.0F + 0.5F, false);
            }
            else
            {
                world.spawnParticle("dripLava", d5, d6, d7, 0.0D, 0.0D, 0.0D);
            }
        }
    }

    public static double func_149802_a(IBlockAccess p_149802_0_, int p_149802_1_, int p_149802_2_, int p_149802_3_, Material p_149802_4_)
    {
        Vec3 var5 = null;

        if (p_149802_4_ == Material.water)
        {
            var5 = Blocks.flowing_water.func_149800_f(p_149802_0_, p_149802_1_, p_149802_2_, p_149802_3_);
        }

        if (p_149802_4_ == Material.lava)
        {
            var5 = Blocks.flowing_lava.func_149800_f(p_149802_0_, p_149802_1_, p_149802_2_, p_149802_3_);
        }

        return var5.xCoord == 0.0D && var5.zCoord == 0.0D ? -1000.0D : Math.atan2(var5.zCoord, var5.xCoord) - (Math.PI / 2D);
    }

    public void onBlockAdded(World p_149726_1_, int p_149726_2_, int p_149726_3_, int p_149726_4_)
    {
        this.func_149805_n(p_149726_1_, p_149726_2_, p_149726_3_, p_149726_4_);
    }

    public void onNeighborBlockChange(World p_149695_1_, int p_149695_2_, int p_149695_3_, int p_149695_4_, Block p_149695_5_)
    {
        this.func_149805_n(p_149695_1_, p_149695_2_, p_149695_3_, p_149695_4_);
    }

    private void func_149805_n(World p_149805_1_, int p_149805_2_, int p_149805_3_, int p_149805_4_)
    {
        if (p_149805_1_.getBlock(p_149805_2_, p_149805_3_, p_149805_4_) == this)
        {
            if (this.blockMaterial == Material.lava)
            {
                boolean var5 = false;

                if (var5 || p_149805_1_.getBlock(p_149805_2_, p_149805_3_, p_149805_4_ - 1).getMaterial() == Material.water)
                {
                    var5 = true;
                }

                if (var5 || p_149805_1_.getBlock(p_149805_2_, p_149805_3_, p_149805_4_ + 1).getMaterial() == Material.water)
                {
                    var5 = true;
                }

                if (var5 || p_149805_1_.getBlock(p_149805_2_ - 1, p_149805_3_, p_149805_4_).getMaterial() == Material.water)
                {
                    var5 = true;
                }

                if (var5 || p_149805_1_.getBlock(p_149805_2_ + 1, p_149805_3_, p_149805_4_).getMaterial() == Material.water)
                {
                    var5 = true;
                }

                if (var5 || p_149805_1_.getBlock(p_149805_2_, p_149805_3_ + 1, p_149805_4_).getMaterial() == Material.water)
                {
                    var5 = true;
                }

                if (var5)
                {
                    int var6 = p_149805_1_.getBlockMetadata(p_149805_2_, p_149805_3_, p_149805_4_);

                    if (var6 == 0)
                    {
                        p_149805_1_.setBlock(p_149805_2_, p_149805_3_, p_149805_4_, Blocks.obsidian);
                    }
                    else if (var6 <= 4)
                    {
                        p_149805_1_.setBlock(p_149805_2_, p_149805_3_, p_149805_4_, Blocks.cobblestone);
                    }

                    this.func_149799_m(p_149805_1_, p_149805_2_, p_149805_3_, p_149805_4_);
                }
            }
        }
    }
    
    public boolean isSingleBlock(World world, int x, int y, int z)
    {
    	if( world.getBlock(x-1, y, z) != this && 
        		world.getBlock(x+1, y, z) != this &&
        		world.getBlock(x, y, z+1) != this &&
        		world.getBlock(x, y, z-1) != this)
    		return true;
    	else return false;
    }
    
    public void dryBlockOut(World world,int x, int y, int z)
    {
    	if(isSingleBlock(world, x, y, z) && this.getMaterial() == Material.water)
    	{
    		int meta = world.getBlockMetadata(x, y, z);
    		if(meta < 8)
    		{
            	world.spawnParticle("cloud", (double)x+0.5, (double)y+1.1, (double)z+0.5, 0.0D, 0.1D, 0.0D);
    			world.playSound((float)x+0.5, (float)y+0.5, (float)z+0.5, "random.fizz", world.rand.nextFloat() * 0.25F + 0.75F, world.rand.nextFloat() * 4.0F + 0.8F, false);
    			world.setBlockMetadataWithNotify(x, y, z, meta+1, 2);
    		}
    		if(meta == 7)
    		{
    			world.setBlockToAir(x, y, z);
    		}
    	}
    }
    
    public void onEntityCollidedWithBlock(World p_149670_1_, int x, int y, int z, Entity p_149670_5_)
    {
    	int stack = 0;
    	
    	//if(p_149670_1_.getBlock(x, y-3, z) != Blocks.hibachi){
    	if(p_149670_1_.getBlock(x, y-2, z).getMaterial() == Material.lava
    			|| p_149670_1_.getBlock(x, y-2, z).getMaterial() == Material.fire)
    		if(!(p_149670_5_ instanceof EntityItem) &&
    				p_149670_1_.getBlock(x, y-3, z)!= Blocks.hibachi)
    			p_149670_5_.attackEntityFrom(DamageSource.onFire, 1.0F);
    	/*
    		else if (p_149670_5_ instanceof EntityItem)
    		{
        		EntityItem e = (EntityItem)p_149670_5_;
        		stack = e.getEntityItem().stackSize;
        		ItemStack itemstack1 = new ItemStack(Items.orange);
        		if(e.getEntityItem().getItem() == Items.egg)
        			itemstack1.stackSize = stack;
        			e.setEntityItemStack(itemstack1);
    		}*/
    	//}
    }

    protected void func_149799_m(World p_149799_1_, int p_149799_2_, int p_149799_3_, int p_149799_4_)
    {
        p_149799_1_.playSoundEffect((double)((float)p_149799_2_ + 0.5F), (double)((float)p_149799_3_ + 0.5F), (double)((float)p_149799_4_ + 0.5F), "random.fizz", 0.5F, 2.6F + (p_149799_1_.rand.nextFloat() - p_149799_1_.rand.nextFloat()) * 0.8F);

        for (int var5 = 0; var5 < 8; ++var5)
        {
            p_149799_1_.spawnParticle("largesmoke", (double)p_149799_2_ + Math.random(), (double)p_149799_3_ + 1.2D, (double)p_149799_4_ + Math.random(), 0.0D, 0.0D, 0.0D);
        }
    }

    public void registerBlockIcons(IIconRegister p_149651_1_)
    {
        if (this.blockMaterial == Material.lava)
        {
            this.field_149806_a = new IIcon[] {p_149651_1_.registerIcon("lava_still"), p_149651_1_.registerIcon("lava_flow")};
        }
        else
        {
            this.field_149806_a = new IIcon[] {p_149651_1_.registerIcon("water_still"), p_149651_1_.registerIcon("water_flow")};
        }
    }

    public static IIcon func_149803_e(String p_149803_0_)
    {
        return p_149803_0_ == "water_still" ? Blocks.flowing_water.field_149806_a[0] : (p_149803_0_ == "water_flow" ? Blocks.flowing_water.field_149806_a[1] : (p_149803_0_ == "lava_still" ? Blocks.flowing_lava.field_149806_a[0] : (p_149803_0_ == "lava_flow" ? Blocks.flowing_lava.field_149806_a[1] : null)));
    }
}
