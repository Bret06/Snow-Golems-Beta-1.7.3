package net.bret06.snow_golem_beta.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.bret06.snow_golem_beta.entity.SnowGolemEntity;
import net.minecraft.block.Block;
import net.minecraft.block.PumpkinBlock;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.world.World;

@Mixin(PumpkinBlock.class)
public class PumpkinPlaced {

    @Inject(method = "onPlaced", at = @At(value = "HEAD"))
    public void placedEvent(World world, int x, int y, int z, MobEntity entity, CallbackInfo ci) {
        if (world.getBlock(x, y - 1, z) != Block.SNOW.id) {
            return;
        }
        if (world.getBlock(x, y - 2, z) != Block.SNOW.id) {
            return;
        }
        world.setBlock(x, y, z, 0);
        world.setBlock(x, y - 1, z, 0);
        world.setBlock(x, y - 2, z, 0);
        SnowGolemEntity golem = new SnowGolemEntity(world);
        golem.setPosition(x + 0.5, y - 2, z + 0.5);
        world.addEntity(golem);
    }
}
