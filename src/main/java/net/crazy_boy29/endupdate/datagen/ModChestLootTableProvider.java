package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.item.ModItems;
import net.crazy_boy29.endupdate.datagen.ModLootTables;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.minecraft.data.server.loottable.LootTableGenerator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.entry.EmptyEntry;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.function.EnchantRandomlyLootFunction;
import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModChestLootTableProvider extends SimpleFabricLootTableProvider implements LootTableGenerator {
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
                        .pool(
                                LootPool.builder()
                                        .rolls(ConstantLootNumberProvider.create(1.0F))
                                        .with(ItemEntry.builder(Items.GOLDEN_APPLE).weight(20))
                                        .with(ItemEntry.builder(Items.DIAMOND).weight(20))

                                        .with(ItemEntry.builder(Items.GOLD_INGOT).weight(10))
                                        .with(ItemEntry.builder(Items.IRON_INGOT).weight(5))
                                        .with(ItemEntry.builder(ModItems.ENDERITE_INGOT).weight(30))

                                        .with(ItemEntry.builder(Items.GOLD_BLOCK).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_BLOCK).weight(5))

                                        .with(ItemEntry.builder(Items.IRON_BOOTS).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_LEGGINGS).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_CHESTPLATE).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_HELMET).weight(5))

                                        .with(ItemEntry.builder(Items.DIAMOND_SWORD).weight(7))
                                        .with(ItemEntry.builder(Items.IRON_AXE).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_PICKAXE).weight(5))
                                        .with(ItemEntry.builder(Items.IRON_SWORD).weight(5))


                                        .with(EmptyEntry.builder().weight(5))




                        )
        );

        // ==============================
        // END RUINS CHEST
        // ==============================
        consumer.accept(
                ModLootTables.END_RUINS_CHEST_LOOT,
                LootTable.builder()
                        .pool(
                                LootPool.builder()
                                        .rolls(ConstantLootNumberProvider.create(1.0f))
                                        .with(ItemEntry.builder(Items.GOLDEN_APPLE).weight(20))
                                        .with(ItemEntry.builder(Items.DIAMOND).weight(15))
                                        .with(ItemEntry.builder(Items.GOLD_INGOT).weight(10))
                                        .with(ItemEntry.builder(Items.IRON_INGOT).weight(7))
                                        .with(ItemEntry.builder(ModItems.ENDERITE_INGOT).weight(35))

                                        .with(ItemEntry.builder(Items.GOLD_BLOCK).weight(7))
                                        .with(ItemEntry.builder(Items.IRON_BLOCK).weight(7))

                                        .with(ItemEntry.builder(Items.ROTTEN_FLESH).weight(3))
                                        .with(ItemEntry.builder(Items.SPIDER_EYE).weight(5))
                                        .with(ItemEntry.builder(Items.GUNPOWDER).weight(5))
                                        .with(ItemEntry.builder(Items.STRING).weight(4))


                                        .with(EmptyEntry.builder().weight(5))
                        )
        );
    }
}
