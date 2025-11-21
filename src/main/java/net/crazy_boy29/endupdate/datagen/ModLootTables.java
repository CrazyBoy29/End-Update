package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.EndUpdate;
import net.minecraft.loot.LootTable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModLootTables {
    public static RegistryKey<LootTable> END_DUNGEON_CHEST_LOOT = RegistryKey.of(
            RegistryKeys.LOOT_TABLE,
            Identifier.of(EndUpdate.MOD_ID, "chests/end_dungeon_loot")
    );
    public static RegistryKey<LootTable> END_RUINS_CHEST_LOOT = RegistryKey.of(
            RegistryKeys.LOOT_TABLE,
            Identifier.of(EndUpdate.MOD_ID, "chests/end_ruins_loot")
    );
}