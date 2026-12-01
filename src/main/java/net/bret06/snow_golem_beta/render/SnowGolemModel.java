package net.bret06.snow_golem_beta.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.Model;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class SnowGolemModel extends Model {
    public SGModelPart top;
    public SGModelPart bottom;
    public SGModelPart head;
    public SGModelPart rightArm;
    public SGModelPart leftArm;

    public SnowGolemModel() {
        float f = 4.0F;
        float g = 0.0F;
        this.head = (new SGModelPart(0, 0));
        this.head.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, g - 0.5F);
        this.head.setPos(0.0F, 0.0F + f, 0.0F);
        this.rightArm = (new SGModelPart(32, 0));
        this.rightArm.addBox(-1.0F, 0.0F, -1.0F, 12, 2, 2, g - 0.5F);
        this.rightArm.setPos(0.0F, 0.0F + f + 9.0F - 7.0F, 0.0F);
        this.leftArm = (new SGModelPart(32, 0));
        this.leftArm.addBox(-1.0F, 0.0F, -1.0F, 12, 2, 2, g - 0.5F);
        this.leftArm.setPos(0.0F, 0.0F + f + 9.0F - 7.0F, 0.0F);
        this.top = (new SGModelPart(0, 16));
        this.top.addBox(-5.0F, -10.0F, -5.0F, 10, 10, 10, g - 0.5F);
        this.top.setPos(0.0F, 0.0F + f + 9.0F, 0.0F);
        this.bottom = (new SGModelPart(0, 36));
        this.bottom.addBox(-6.0F, -12.0F, -6.0F, 12, 12, 12, g - 0.5F);
        this.bottom.setPos(0.0F, 0.0F + f + 20.0F, 0.0F);
    }

    public void setupAnimation(float walkAnimationProgress, float walkAnimationSpeed, float bob, float yaw, float pitch,
            float scale) {
        super.setupAnimation(walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
        this.head.rotationY = yaw / 57.295776F;
        this.head.rotationX = pitch / 57.295776F;
        this.top.rotationY = yaw / 57.295776F * 0.25F;
        float f = MathHelper.sin(this.top.rotationY);
        float g = MathHelper.cos(this.top.rotationY);
        this.rightArm.rotationZ = 1.0F;
        this.leftArm.rotationZ = -1.0F;
        this.rightArm.rotationY = 0.0F + this.top.rotationY;
        this.leftArm.rotationY = 3.1415927F + this.top.rotationY;
        this.rightArm.x = g * 5.0F;
        this.rightArm.z = -f * 5.0F;
        this.leftArm.x = -g * 5.0F;
        this.leftArm.z = f * 5.0F;
    }

    public void render(float walkAnimationProgress, float walkAnimationSpeed, float bob, float yaw,
            float pitch, float scale) {
        this.setupAnimation(walkAnimationProgress, walkAnimationSpeed, bob, yaw, pitch, scale);
        this.top.render(scale);
        this.bottom.render(scale);
        this.head.render(scale);
        this.rightArm.render(scale);
        this.leftArm.render(scale);
    }
}
