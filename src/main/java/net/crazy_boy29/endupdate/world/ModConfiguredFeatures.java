package net.crazy_boy29.endupdate.world;

import net.crazy_boy29.endupdate.EndUpdate;
import net.crazy_boy29.endupdate.block.ModBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.*;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.PredicatedStateProvider;
import net.minecraft.world.gen.trunk.BendingTrunkPlacer;
import net.minecraft.world.gen.trunk.ForkingTrunkPlacer;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

public class ModConfiguredFeatures {

    public static final RegistryKey<ConfiguredFeature<?, ?>> CHORUS_KEY = registerKey("chorus");
    public static final RegistryKey<ConfiguredFeature<?,?>> END_GRASS_PATCH = registerKey("end_grass");
    public static final RegistryKey<ConfiguredFeature<?,?>> TALL_END_GRASS_PATCH = registerKey("tall_end_grass");
    public static final RegistryKey<ConfiguredFeature<?,?>> SMALL_WATER_POND = registerKey("small_water_pound");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {

        register(context, CHORUS_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.CHORUS_LOG),
                new ForkingTrunkPlacer(
                        2,
                        2,
                        3
                ),

                BlockStateProvider.of(ModBlocks.CHORUS_LEAVES),

                new BlobFoliagePlacer(
                        ConstantIntProvider.create(2),
                        ConstantIntProvider.create(0),
                        1
                ),
                new TwoLayersFeatureSize(1, 0, 2)).build());

        register(context, END_GRASS_PATCH, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(
                48,
                14,
                5,
                PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
                        BlockStateProvider.of(ModBlocks.END_GRASS)
                ))
        ));
        register(context, TALL_END_GRASS_PATCH, Feature.RANDOM_PATCH, new RandomPatchFeatureConfig(
                48,
                11,
                5,
                PlacedFeatures.createEntry(Feature.SIMPLE_BLOCK, new SimpleBlockFeatureConfig(
                        BlockStateProvider.of(ModBlocks.TALL_END_GRASS)
                ))
        ));



        register(context, SMALL_WATER_POND, Feature.DISK, new DiskFeatureConfig(
                PredicatedStateProvider.of(Blocks.WATER),
                BlockPredicate.matchingBlocks(
                        List.of(ModBlocks.END_SOIL, Blocks.END_STONE)
                ),
                UniformIntProvider.create(2, 4),
                1
        ));


    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(EndUpdate.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

}
