package net.bret06.snow_golem_beta.entity;

import net.ornithemc.osl.core.api.util.NamespacedIdentifiers;
import net.ornithemc.osl.entities.api.EntityTypeRegistry;
import net.ornithemc.osl.entities.api.entity.EntityType;
import net.ornithemc.osl.entities.api.entity.EntityTypes;

public class SnowGolemEntityType {
    public static final EntityType<SnowGolemEntity> SNOW_GOLEM = EntityTypeRegistry.register(
            NamespacedIdentifiers.from("snow_golem_beta", "snow_golem"),
            EntityTypes.builder(SnowGolemEntity.class, SnowGolemEntity::new));

    public static void init() {
    }
}