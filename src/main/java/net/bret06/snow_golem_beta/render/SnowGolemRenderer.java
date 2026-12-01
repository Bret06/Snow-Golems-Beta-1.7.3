package net.bret06.snow_golem_beta.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.render.block.BlockRenderer;
import net.minecraft.client.render.entity.MobRenderer;
import net.bret06.snow_golem_beta.entity.SnowGolemEntity;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;

@Environment(EnvType.CLIENT)
public class SnowGolemRenderer extends MobRenderer<SnowGolemEntity> {
    private SnowGolemModel model;

    public SnowGolemRenderer() {
        super(new SnowGolemModel(), 0.5F);
        this.model = (SnowGolemModel) super.model;
        this.setDecorationModel(this.model);
    }

    protected void renderMore(SnowGolemEntity entity, float tickDelta) {
        super.renderMore(entity, tickDelta);
        if (!entity.isSheared()) {
            ItemStack itemStack = new ItemStack(Block.PUMPKIN, 1);
            if (itemStack != null && itemStack.getItem().id < 256) {
                GL11.glPushMatrix();
                this.model.head.transform(0.0625F);
                if (BlockRenderer.isItem3d(Block.BY_ID[itemStack.id].getRenderType())) {
                    float f = 0.625F;
                    GL11.glTranslatef(0.0F, -0.34375F, 0.0F);
                    GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
                    GL11.glScalef(f, -f, f);
                }

                this.dispatcher.itemInHandRenderer.render(entity, itemStack);
                GL11.glPopMatrix();
            }
        }
    }
}
