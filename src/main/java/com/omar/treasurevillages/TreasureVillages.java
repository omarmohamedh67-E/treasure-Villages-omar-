package com.omar.treasurevillages;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TreasureVillages implements ModInitializer {
    public static final String MOD_ID = "treasure_villages_omar";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            String path = key.location().getPath();

            // The current village structure reuses vanilla plains-village pieces.
            // Until custom structure templates exist, add a small bonus pool to
            // vanilla village chest tables so the treasure content is functional.
            if (path.startsWith("chests/village/")) {
                LootPool.Builder treasurePool = LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .add(LootItem.lootTableItem(Items.EMERALD).setWeight(8))
                    .add(LootItem.lootTableItem(Items.IRON_INGOT).setWeight(8))
                    .add(LootItem.lootTableItem(Items.GOLD_INGOT).setWeight(5))
                    .add(LootItem.lootTableItem(Items.GOLDEN_APPLE).setWeight(2))
                    .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(1));

                tableBuilder.pool(treasurePool);
            }
        });

        LOGGER.info("Treasure Villages (Omar) initialized. Village chest bonus loot is enabled.");
    }
}
