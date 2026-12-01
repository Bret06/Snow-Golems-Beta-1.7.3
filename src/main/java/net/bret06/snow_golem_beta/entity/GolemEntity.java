package net.bret06.snow_golem_beta.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.EnvironmentInterface;
import net.fabricmc.api.EnvironmentInterfaces;
import net.minecraft.entity.SpawnableEntity;
import net.minecraft.entity.mob.PathFinderMobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;

@EnvironmentInterfaces({ @EnvironmentInterface(value = EnvType.SERVER, itf = SpawnableEntity.class) })
public abstract class GolemEntity extends PathFinderMobEntity implements SpawnableEntity {
    public GolemEntity(World world) {
        super(world);
    }

    protected void takeFallDamage(float distance) {
    }

    public void writeCustomNbt(NbtCompound nbt) {
        super.writeCustomNbt(nbt);
    }

    public void readCustomNbt(NbtCompound nbt) {
        super.readCustomNbt(nbt);
    }

    protected String getAmbientSound() {
        return "none";
    }

    protected String getHurtSound() {
        return "none";
    }

    protected String getDeathSound() {
        return "none";
    }

    public int getAmbientSoundInterval() {
        return 120;
    }

    protected boolean canDespawn() {
        return false;
    }
}
