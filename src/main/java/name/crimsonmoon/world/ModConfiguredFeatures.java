package name.crimsonmoon.world;

import name.crimsonmoon.CrimsonMoon;
import name.crimsonmoon.block.ModBlocks;
import name.crimsonmoon.world.feature.ModFeatures;
import name.crimsonmoon.world.tree.custom.PalmFoliagePlacer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.MushroomBlock;
import net.minecraft.client.gl.Uniform;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.BlockMatchRuleTest;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.util.collection.DataPool;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.*;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.foliage.CherryFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.stateprovider.WeightedBlockStateProvider;
import net.minecraft.world.gen.trunk.CherryTrunkPlacer;
import net.minecraft.world.gen.trunk.ForkingTrunkPlacer;
import net.minecraft.world.gen.trunk.LargeOakTrunkPlacer;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

public class ModConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> CORRUPTED_KEY = registerKey("corrupted");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ACIDIC_KEY = registerKey("acidic");
    public static final RegistryKey<ConfiguredFeature<?, ?>> CHARRED_KEY = registerKey("charred");
    public static final RegistryKey<ConfiguredFeature<?, ?>> PALM_KEY = registerKey("palm");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WITHERED_KEY = registerKey("withered");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ACIDIC_MUSHROOM_KEY = registerKey("acidic_mushroom");
    public static final RegistryKey<ConfiguredFeature<?, ?>> CORRUPTED_MUSHROOM_KEY = registerKey("corrupted_mushroom");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BLACKENED_MUSHROOM_KEY = registerKey("blackened_mushroom");

    public static final RegistryKey<ConfiguredFeature<?, ?>> TURQITE_GEODE_KEY = registerKey("turqite_geode");

    public static final RegistryKey<ConfiguredFeature<?, ?>> VAMPYRITE_ORE_KEY = registerKey("vampyrite_ore");


    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {

        RuleTest stoneReplaceables = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<OreFeatureConfig.Target> overworldVampyriteOres =
                List.of(OreFeatureConfig.createTarget(stoneReplaceables, ModBlocks.Vampyrite_Ore.getDefaultState()),
                        OreFeatureConfig.createTarget(deepslateReplaceables, ModBlocks.Deepslate_Vampyrite_Ore.getDefaultState()));

        register(context, CORRUPTED_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.CORRUPTED_LOG),
                new CherryTrunkPlacer(5, 3, 3, UniformIntProvider.create(1, 2), UniformIntProvider.create(2, 3), UniformIntProvider.create(-1, 0), ConstantIntProvider.create(1)),
                BlockStateProvider.of(ModBlocks.CORRUPTED_LEAVES),
                new CherryFoliagePlacer(ConstantIntProvider.create(4), ConstantIntProvider.create(0), ConstantIntProvider.create(5), 0.25f, 0.25f, 0.16666667f, 0.33333334f),
                new TwoLayersFeatureSize(1, 0, 2)).build());
        register(context, ACIDIC_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.ACIDIC_LOG),
                new CherryTrunkPlacer(5, 3, 3, UniformIntProvider.create(1, 2), UniformIntProvider.create(2, 3), UniformIntProvider.create(-1, 0), ConstantIntProvider.create(1)),
                BlockStateProvider.of(ModBlocks.ACIDIC_LEAVES),
                new CherryFoliagePlacer(ConstantIntProvider.create(4), ConstantIntProvider.create(0), ConstantIntProvider.create(5), 0.25f, 0.25f, 0.16666667f, 0.33333334f),
                new TwoLayersFeatureSize(1, 0, 2)).build());
        register(context, CHARRED_KEY, ModFeatures.CHARRED_HUGE_FUNGUS, new HugeFungusFeatureConfig(
                ModBlocks.CORRUPTED_GRASS_BLOCK.getDefaultState(),
                ModBlocks.CHARRED_LOG.getDefaultState(),
                ModBlocks.CHARRED_WART_BLOCK.getDefaultState(),
                ModBlocks.GLOOMLIGHT.getDefaultState(),
                BlockPredicate.matchingBlockTag(BlockTags.REPLACEABLE_BY_TREES), false));
        register(context, PALM_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.PALM_LOG),
                new ForkingTrunkPlacer(5, 6, 3),
                BlockStateProvider.of(ModBlocks.PALM_LEAVES),
                new PalmFoliagePlacer(ConstantIntProvider.create(3), ConstantIntProvider.create(0), 2),
                new TwoLayersFeatureSize(1, 0, 2)).build());
        register(context, WITHERED_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.WITHERED_PALM_LOG),
                new ForkingTrunkPlacer(5, 6, 3),
                BlockStateProvider.of(ModBlocks.WITHERED_PALM_LEAVES),
                new PalmFoliagePlacer(ConstantIntProvider.create(3), ConstantIntProvider.create(0), 2),
                new TwoLayersFeatureSize(1, 0, 2)).build());
        register(context, CORRUPTED_MUSHROOM_KEY, Feature.HUGE_RED_MUSHROOM, new HugeMushroomFeatureConfig(
                BlockStateProvider.of(ModBlocks.CORRUPTED_MUSHROOM_BLOCK.getDefaultState().with(MushroomBlock.DOWN, false)),
                BlockStateProvider.of(ModBlocks.CORRUPTED_MUSHROOM_STEM.getDefaultState()),
                2
        ));
        register(context, ACIDIC_MUSHROOM_KEY, Feature.HUGE_BROWN_MUSHROOM, new HugeMushroomFeatureConfig(
                BlockStateProvider.of(ModBlocks.ACIDIC_MUSHROOM_BLOCK.getDefaultState().with(MushroomBlock.DOWN, false)),
                BlockStateProvider.of(ModBlocks.ACIDIC_MUSHROOM_STEM.getDefaultState()),
                3
        ));
        register(context, BLACKENED_MUSHROOM_KEY, Feature.HUGE_RED_MUSHROOM, new HugeMushroomFeatureConfig(
                BlockStateProvider.of(ModBlocks.BLACKENED_MUSHROOM_BLOCK.getDefaultState().with(MushroomBlock.DOWN, false)),
                BlockStateProvider.of(ModBlocks.CORRUPTED_MUSHROOM_STEM.getDefaultState()),
                2
        ));

        register(context, TURQITE_GEODE_KEY, Feature.GEODE, new GeodeFeatureConfig(new GeodeLayerConfig(BlockStateProvider.of(Blocks.AIR),
                BlockStateProvider.of(ModBlocks.Crystalized_Turqite_Block),
                BlockStateProvider.of(ModBlocks.Budding_Crystalized_Turqite_Block),
                BlockStateProvider.of(ModBlocks.DOLOMITE),
                new WeightedBlockStateProvider(DataPool.<BlockState>builder()
                        .add(Blocks.SMOOTH_BASALT.getDefaultState(), 85)
                        .add(ModBlocks.Smooth_Basalt_Turqite_Ore.getDefaultState(), 15).build()),
                List.of(ModBlocks.SMALL_TURQITE_BUD.getDefaultState(), ModBlocks.MEDIUM_TURQITE_BUD.getDefaultState(), ModBlocks.LARGE_TURQITE_BUD.getDefaultState(), ModBlocks.Turqite_Cluster.getDefaultState()),
                BlockTags.FEATURES_CANNOT_REPLACE, BlockTags.GEODE_INVALID_BLOCKS),
                new GeodeLayerThicknessConfig(1.7D, 2.2D, 3.2D, 4.2D),
                new GeodeCrackConfig(0.95D, 2.0D, 2),
                0.35D, 0.083D,
                true, UniformIntProvider.create(4,6),
                UniformIntProvider.create(3,4), UniformIntProvider.create(1,2),
                -16, 16, 0.075D, 1));

        register(context, VAMPYRITE_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldVampyriteOres, 12));
    }


    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, new Identifier(CrimsonMoon.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}
