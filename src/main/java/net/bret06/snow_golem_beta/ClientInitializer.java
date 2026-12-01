package net.bret06.snow_golem_beta;

import net.bret06.snow_golem_beta.entity.SnowGolemEntity;
import net.bret06.snow_golem_beta.render.SnowGolemRenderer;
import net.ornithemc.osl.entities.api.client.EntityRenderingEvents;
import net.ornithemc.osl.entrypoints.api.client.ClientModInitializer;

public class ClientInitializer implements ClientModInitializer {

    @Override
    public void initClient() {
        // Register Snow Golems's renderer.
        EntityRenderingEvents.REGISTER_ENTITY_RENDERERS.register(registry -> {
            registry.register(SnowGolemEntity.class, SnowGolemRenderer::new);
        });
    }

}