package net.crazy_boy29.endupdate.datagen;

import net.crazy_boy29.endupdate.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.MatchToolLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.predicate.item.ItemPredicate;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.END_GRASS_BLOCK);
        addDrop(ModBlocks.END_SOIL_BRICKS);
        addDrop(ModBlocks.END_LANTERN);
        addDrop(ModBlocks.ENDSLATE);
        addDrop(ModBlocks.END_SOIL);
        addDrop(ModBlocks.ENDSTONE_PILLAR);
        addDrop(ModBlocks.PACKED_END_SOIL);
        addDrop(ModBlocks.SMOOTH_ENDSTONE);
        addDrop(ModBlocks.CRACKED_ENDSTONE);
        addDrop(ModBlocks.END_SOIL_BRICKS_STAIRS);
        addDrop(ModBlocks.END_SOIL_BRICKS_SLAB, slabDrops(ModBlocks.END_SOIL_BRICKS_SLAB));
        addDrop(ModBlocks.END_SOIL_BRICKS_WALL);
        addDrop(ModBlocks.CHORUS_PLANKS);
        addDrop(ModBlocks.CHORUS_LOG);
        addDrop(ModBlocks.STRIPPED_CHORUS_LOG);
        addDrop(ModBlocks.CHORUS_WOOD);
        addDrop(ModBlocks.STRIPPED_CHORUS_WOOD);
        addDrop(ModBlocks.CHORUS_SAPLING);

        addDrop(ModBlocks.END_GRASS, block -> LootTable.builder().pool(LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1))
                .conditionally(MatchToolLootCondition.builder(ItemPredicate.Builder.create()
                        .items(Items.SHEARS))
                )
                .with(ItemEntry.builder(ModBlocks.END_GRASS))));

        addDrop(ModBlocks.TALL_END_GRASS, block -> LootTable.builder().pool(LootPool.builder()
                .rolls(ConstantLootNumberProvider.create(1))
                .conditionally(MatchToolLootCondition.builder(ItemPredicate.Builder.create()
                        .items(Items.SHEARS))
                )
                .with(ItemEntry.builder(ModBlocks.TALL_END_GRASS))));


        addDrop(ModBlocks.CHORUS_LEAVES, leavesDrops(ModBlocks.CHORUS_LEAVES, ModBlocks.CHORUS_SAPLING, 0.0625f));


        // addDrop(ModBlocks.ORE_BLOCK, oreDrops(ModBlocks.ORE_BLOCK, ModItems.ORE_ITEM));
        // addDrop(ModBlocks.ORE_BLOCK, multipleOreDrops(ModBlocks.ORE_BLOCK, ModItems.ORE_ITEM, minValue, maxValue));
    }

    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop,this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops, maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }

}
