package com.omar.treasurevillages;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TreasureVillages implements ModInitializer {
    public static final String MOD_ID = "treasure_villages_omar";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Treasure Villages (Omar) initialized. New world-generation content is being prepared.");
    }
}
