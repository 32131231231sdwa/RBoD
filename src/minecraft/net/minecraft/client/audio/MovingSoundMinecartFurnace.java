package net.minecraft.client.audio;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class MovingSoundMinecartFurnace extends MovingSound {
	
    private final EntityMinecart minecart;

	public MovingSoundMinecartFurnace(EntityMinecart minecart) {
		super(new ResourceLocation("minecraft:minecart.inside"));
        this.minecart = minecart;
        this.field_147666_i = ISound.AttenuationType.NONE;
        this.field_147659_g = true;
        this.field_147665_h = 0;
	}

	@Override
	public void update() {
        if (!this.minecart.isDead)
        {
            float var1 = MathHelper.sqrt_double(this.minecart.motionX * this.minecart.motionX + this.minecart.motionZ * this.minecart.motionZ);

            if ((double)var1 >= 0.01D)
            {
                this.field_147662_b = 0.0F + MathHelper.clamp_float(var1, 0.0F, 1.0F) * 0.75F;
            }
            else
            {
                this.field_147662_b = 0.0F;
            }
        }
        else
        {
            this.field_147668_j = true;
        }
	}

}
