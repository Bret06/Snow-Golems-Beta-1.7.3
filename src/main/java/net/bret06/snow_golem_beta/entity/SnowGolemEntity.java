package net.bret06.snow_golem_beta.entity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.monster.MonsterEntity;
import net.minecraft.entity.mob.player.PlayerEntity;
import net.minecraft.entity.projectile.SnowballEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public class SnowGolemEntity extends GolemEntity {
    public SnowGolemEntity(World world) {
        super(world);
        this.texture = "/assets/snow_golem_beta/textures/mob/snowman.png";
        this.setSize(0.4F, 1.8F);
    }

    @SuppressWarnings("deprecation")
    protected void registerSyncedData() {
        super.registerSyncedData();
        this.syncedData.register(16, new Byte((byte) 0));
    }

    public boolean interact(PlayerEntity player) {
        ItemStack itemStack = player.inventory.getSelectedItem();
        if (itemStack != null && itemStack.id == Item.SHEARS.id && !this.isSheared()) {
            if (!this.world.isMultiplayer) {
                this.setSheared(true);
                this.dropItem(new ItemStack(Block.PUMPKIN, 1), 1.0F);
            }

            itemStack.takeDamageAndBreak(1, player);
        }

        return false;
    }

    public boolean isSheared() {
        return (this.syncedData.getByte(16) & 16) != 0;
    }

    public void setSheared(boolean sheared) {
        int i = this.syncedData.getByte(16);
        if (sheared) {
            this.syncedData.update(16, (byte) (i | 16));
        } else {
            this.syncedData.update(16, (byte) (i & -17));
        }

    }

    public int getMaxHealth() {
        return 4;
    }

    public void mobTick() {
        super.mobTick();
        if (this.walkTarget == null && !this.hasPath() && this.world.random.nextInt(100) == 0) {
            @SuppressWarnings("rawtypes")
            List list = this.world.getEntitiesOfType(MonsterEntity.class,
                    Box.fromPool(this.x, this.y, this.z, this.x + 1.0D, this.y + 1.0D, this.z + 1.0D).grown(16.0D, 4.0D,
                            16.0D));
            if (!list.isEmpty()) {
                this.setWalkTarget((Entity) list.get(this.world.random.nextInt(list.size())));
            }
        }

        int i = MathHelper.floor(this.x);
        int j = MathHelper.floor(this.y);
        int k = MathHelper.floor(this.z);
        if (this.world.getBiomeSource().getBiome(i, k) == Biome.DESERT) {
            this.takeDamage((Entity) null, 1);
        }

        for (i = 0; i < 4; ++i) {
            j = MathHelper.floor(this.x + (double) ((float) (i % 2 * 2 - 1) * 0.25F));
            k = MathHelper.floor(this.y);
            int l = MathHelper.floor(this.z + (double) ((float) (i / 2 % 2 * 2 - 1) * 0.25F));
            if (this.world.getBlock(j, k, l) == 0 && this.world.getBiomeSource().getBiome(i, k) != Biome.DESERT
                    && Block.SNOW_LAYER.canBePlaced(this.world, j, k, l)) {
                this.world.setBlock(j, k, l, Block.SNOW_LAYER.id);
            }
        }

    }

    protected void targetInSight(Entity target, float distance) {
        if (distance < 10.0F) {
            double d = target.x - this.x;
            double e = target.z - this.z;
            if (this.attackTimer == 0) {
                SnowballEntity snowballEntity = new SnowballEntity(this.world, this);
                double f6 = target.y + (double) target.getEyeHeight() - 1.100000023841858D - snowballEntity.y;
                float f7 = MathHelper.sqrt(d * d + e * e) * 0.2F;
                this.world.playSound(this, "random.bow", 1.0F, 1.0F / (this.random.nextFloat() * 0.4F + 0.8F));
                this.world.addEntity(snowballEntity);
                snowballEntity.thrown(d, f6 + (double) f7, e, 1.6F, 12.0F);
                this.attackTimer = 10;
            }

            this.yaw = (float) (Math.atan2(e, d) * 180.0D / 3.1415927410125732D) - 90.0F;
            this.stoppedMoving = true;
        }

    }

    public void writeCustomNbt(NbtCompound nbt) {
        super.writeCustomNbt(nbt);
        nbt.putBoolean("Sheared", this.isSheared());
    }

    public void readCustomNbt(NbtCompound nbt) {
        super.readCustomNbt(nbt);
        this.setSheared(nbt.getBoolean("Sheared"));
    }

    protected int getDropItem() {
        return Item.SNOWBALL.id;
    }

    protected void dropItems(boolean loot, int lootingMultiplier) {
        int i = this.random.nextInt(16);

        for (int j = 0; j < i; ++j) {
            this.dropItem(Item.SNOWBALL.id, 1);
        }

    }
}
