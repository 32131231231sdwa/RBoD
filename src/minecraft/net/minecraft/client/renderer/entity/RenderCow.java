package net.minecraft.client.renderer.entity;

import java.util.Map;

import com.google.common.collect.Maps;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.texture.LayeredTexture;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.util.ResourceLocation;

public class RenderCow extends RenderLiving
{
    private static final Map LAYERED_LOCATION_CACHE = Maps.newHashMap();

    private static final ResourceLocation cowTextures = new ResourceLocation("textures/entity/cow/cow.png");
    private static final ResourceLocation oldCowTextures = new ResourceLocation("textures/entity/cow/cow_old.png");

    private static final String __OBFID = "CL_00000984";

    public RenderCow(ModelBase p_i1253_1_, float p_i1253_2_)
    {
        super(p_i1253_1_, p_i1253_2_);
    }

    /**
     * Returns the location of an entity's texture. Doesn't seem to be called unless you call Render.bindEntityTexture.
     */
    protected ResourceLocation getEntityTexture(EntityCow p_110775_1_)
    {
        return getCowTexture(p_110775_1_);
    }
    
    private ResourceLocation getCowTexture(EntityCow p_110848_1_)
    {
        String var2 = p_110848_1_.getCowTexture();
        ResourceLocation var3 = (ResourceLocation)LAYERED_LOCATION_CACHE.get(var2);

        if (var3 == null)
        {
            var3 = new ResourceLocation(var2);
            Minecraft.getMinecraft().getTextureManager().loadTexture(var3, new LayeredTexture(p_110848_1_.getVariantTexturePaths()));
            LAYERED_LOCATION_CACHE.put(var2, var3);
        }

        return var3;
    }

    /**
     * Returns the location of an entity's texture. Doesn't seem to be called unless you call Render.bindEntityTexture.
     */
    protected ResourceLocation getEntityTexture(Entity p_110775_1_)
    {
        return this.getEntityTexture((EntityCow)p_110775_1_);
    }
}
