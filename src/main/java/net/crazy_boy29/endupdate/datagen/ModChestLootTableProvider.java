package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.item.ModItems;
import net.crazy_boy29.endupdate.datagen.ModLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModChestLootTableProvider extends SimpleFabricLootTableProvider {
    public ModChestLootTableProvider(FabricDataOutput output,
                                     CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup, LootContextTypes.CHEST);
    }

    @Override
    public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> consumer) {
        // ==============================
        // END DUNGEON CHEST
        // ==============================
        consumer.accept(
                ModLootTables.END_DUNGEON_CHEST_LOOT,
                LootTable.builder()
                        .pool(LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(1.0f))

                                // Diamonds
                                .with(ItemEntry.builder(Items.DIAMOND)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 3.0f)
                                        ))
                                )

                                // Ingots
                                .with(ItemEntry.builder(Items.IRON_INGOT)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(2.0f, 10.0f)
                                        )))
                                .with(ItemEntry.builder(Items.GOLD_INGOT)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(3.0f, 10.0f)
                                        )))

                                // Blocks
                                .with(ItemEntry.builder(Items.IRON_BLOCK)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        )))
                                .with(ItemEntry.builder(Items.GOLD_BLOCK)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        )))
                                .with(ItemEntry.builder(ModItems.ENDERITE_INGOT)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        )))

                                // Armor
                                .with(ItemEntry.builder(Items.IRON_BOOTS)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.IRON_LEGGINGS) 
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.IRON_CHESTPLATE)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.IRON_HELMET)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )

                                // Weapons / Tools
                                .with(ItemEntry.builder(Items.IRON_SWORD)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.IRON_PICKAXE)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.IRON_AXE)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                                .with(ItemEntry.builder(Items.DIAMOND_SWORD)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        ))
                                )
                        )
        );

        // ==============================
        // END RUINS CHEST
        // ==============================
        consumer.accept(
                ModLootTables.END_RUINS_CHEST_LOOT,
                LootTable.builder()
                        .pool(LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(1.0f))

                                .with(ItemEntry.builder(Items.DIAMOND)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 2.0f)
                                        ))
                                )

                                .with(ItemEntry.builder(Items.IRON_INGOT)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(1.0f, 6.0f)
                                        )))

                                .with(ItemEntry.builder(Items.GOLD_INGOT)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(2.0f, 10.0f)
                                        )))

                                .with(ItemEntry.builder(Items.IRON_BLOCK)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        )))

                                .with(ItemEntry.builder(Items.GOLD_BLOCK)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 1.0f)
                                        )))

                                .with(ItemEntry.builder(Items.ROTTEN_FLESH)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(5.0f, 28.0f)
                                        )))

                                .with(ItemEntry.builder(Items.SPIDER_EYE)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 10.0f)
                                        )))

                                .with(ItemEntry.builder(Items.GUNPOWDER)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 20.0f)
                                        )))

                                .with(ItemEntry.builder(Items.STRING)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(0.0f, 10.0f)
                                        )))

                                .with(ItemEntry.builder(Items.BONE)
                                        .apply(SetCountLootFunction.builder(
                                                UniformLootNumberProvider.create(2.0f, 29.0f)
                                        )))
                        )
        );
    }
}
