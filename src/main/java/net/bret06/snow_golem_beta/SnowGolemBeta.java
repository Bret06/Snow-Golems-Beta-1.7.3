package net.bret06.snow_golem_beta;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.bret06.snow_golem_beta.entity.SnowGolemEntityType;
import net.ornithemc.osl.entities.api.EntityEvents;
import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class SnowGolemBeta implements ModInitializer {

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod name as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LogManager.getLogger("Snow Golems Beta");

	@Override
	public void init() {
		LOGGER.info("Initializing Snow Golems Beta!");
		EntityEvents.REGISTER_ENTITY_TYPES.register(SnowGolemEntityType::init);
	}
}
