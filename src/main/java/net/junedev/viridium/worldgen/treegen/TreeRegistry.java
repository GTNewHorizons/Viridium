package net.junedev.viridium.worldgen.treegen;

import net.junedev.viridium.ViriPlants;
import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.worldgen.SoilType;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenerator;

import java.util.*;
import java.util.function.Function;

public final class TreeRegistry {

    private static final Map<String, TreeType> TREES = new HashMap<>();

    public static void preInit() {

        register(
            "viridium:american_chestnut",
            (notifiesNeighbors) -> createDefaultLargeGenerator(
                ViriPlants.AMERICAN_CHESTNUT.getBlocks(),
                notifiesNeighbors)).withLayout(
                    SaplingLayout.TWO_BY_TWO,
                    (notifiesNeighbors) -> new AmericanChestnutTreeGen(
                        notifiesNeighbors,
                        ViriPlants.AMERICAN_CHESTNUT.getBlocks(),
                        17,
                        4,
                        0.30D,
                        5,
                        2,
                        12,
                        3));
        register(
            "viridium:pedunculate_oak",
            (notifiesNeighbors) -> createDefaultLargeGenerator(
                ViriPlants.PEDUNCULATE_OAK.getBlocks(),
                notifiesNeighbors)).withLayout(
                    SaplingLayout.TWO_BY_TWO,
                    (notifiesNeighbors) -> new MediumPedunculateOakTreeGen(
                        notifiesNeighbors,
                        ViriPlants.PEDUNCULATE_OAK.getBlocks(),
                        10,
                        3,
                        0.40D,
                        7,
                        2,
                        12,
                        3));
        register(
            "viridium:coconut_palm",
            (notifiesNeighbors) -> new CoconutPalmTreeGen(notifiesNeighbors, ViriPlants.COCONUT_PALM.getBlocks()))
                .withSoils(SoilType.GENERIC, SoilType.SAND);
    }

    private TreeRegistry() {}

    public static TreeType register(String treeId, Function<Boolean, WorldGenerator> defaultFactory) {
        Objects.requireNonNull(treeId, "treeId");
        TreeType tree = new TreeType(Objects.requireNonNull(defaultFactory, "defaultFactory"));
        TREES.put(treeId, tree);
        return tree;
    }

    // Create a new generator for each tree to avoid reusing state from previous generations
    public static WorldGenerator createLargeGenerator(String treeId, TreeBlockSet blockSet, boolean notifiesNeighbors) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? createDefaultLargeGenerator(blockSet, notifiesNeighbors)
            : configureSoil(tree.defaultFactory.apply(notifiesNeighbors), tree);
    }

    public static WorldGenerator createSmallGenerator(String treeId, TreeBlockSet blockSet, boolean notifiesNeighbors) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? createDefaultLargeGenerator(blockSet, notifiesNeighbors)
            : configureSoil(tree.defaultFactory.apply(notifiesNeighbors), tree);
    }

    public static WorldGenerator createLargeGenerator(String treeId, TreeBlockSet blockSet, SaplingLayout layout,
                                                      boolean notifiesNeighbors) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? createDefaultLargeGenerator(blockSet, notifiesNeighbors)
            : configureSoil(
                tree.layoutFactories.getOrDefault(layout, tree.defaultFactory)
                    .apply(notifiesNeighbors),
                tree);
    }

    public static WorldGenerator createSmallGenerator(String treeId, TreeBlockSet blockSet, SaplingLayout layout,
                                                      boolean notifiesNeighbors) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? createDefaultSmallGenerator(blockSet, notifiesNeighbors)
            : configureSoil(
                tree.layoutFactories.getOrDefault(layout, tree.defaultFactory)
                    .apply(notifiesNeighbors),
                tree);
    }

    public static WorldGenerator createSeedlingGenerator(String treeId, TreeBlockSet blockSet, SaplingLayout layout,
                                                         boolean notifiesNeighbors) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? createSeedlingGenerator(blockSet, notifiesNeighbors)
            : configureSoil(
                tree.layoutFactories.getOrDefault(layout, tree.defaultFactory)
                    .apply(notifiesNeighbors),
                tree);
    }

    public static boolean hasLayout(String treeId, SaplingLayout layout) {
        TreeType tree = TREES.get(treeId);
        return tree != null && tree.layoutFactories.containsKey(layout);
    }

    private static WorldGenerator createDefaultLargeGenerator(TreeBlockSet blockSet, boolean notifiesNeighbors) {
        return new DeciduousTreeGen(notifiesNeighbors, blockSet, 8, 4, 0.30D, 2, 4, 8, 6);
    }

    // TODO create the small tree generator
    private static WorldGenerator createDefaultSmallGenerator(TreeBlockSet blockSet, boolean notifiesNeighbors) {
        return new DeciduousTreeGen(notifiesNeighbors, blockSet, 8, 4, 0.30D, 2, 4, 8, 6);
    }

    private static WorldGenerator createSeedlingGenerator(TreeBlockSet blockSet, boolean notifiesNeighbors) {
        return new SeedlingTreeGen(notifiesNeighbors, blockSet);
    }

    public static boolean isValidSoil(String treeId, Block soil) {
        TreeType tree = TREES.get(treeId);
        return tree == null ? SoilType.GENERIC.matches(soil) : tree.isValidSoil(soil);
    }

    private static WorldGenerator configureSoil(WorldGenerator generator, TreeType tree) {
        if (generator instanceof TreeWorldgenBase treeGenerator) {
            treeGenerator.setSoils(tree.soils);
        }
        return generator;
    }

    @FunctionalInterface
    public interface TreeGenerator {
        WorldGenerator get(String treeId, TreeBlockSet blockSet, SaplingLayout layout, boolean notifiesNeighbors);
    }

    public static final class TreeType {

        private final Function<Boolean, WorldGenerator> defaultFactory;
        private final Map<SaplingLayout, Function<Boolean, WorldGenerator>> layoutFactories = new EnumMap<>(
            SaplingLayout.class);
        private EnumSet<SoilType> soils = EnumSet.of(SoilType.GENERIC);

        private TreeType(Function<Boolean, WorldGenerator> defaultFactory) {
            this.defaultFactory = defaultFactory;
        }

        /** Replaces the allowed soil categories for every layout of this tree. */
        public TreeType withSoils(SoilType... soilTypes) {
            EnumSet<SoilType> allowed = EnumSet.noneOf(SoilType.class);
            for (SoilType soilType : soilTypes) {
                allowed.add(Objects.requireNonNull(soilType, "soilType"));
            }
            soils = allowed;
            return this;
        }

        private boolean isValidSoil(Block soil) {
            for (SoilType soilType : soils) {
                if (soilType.matches(soil)) return true;
            }
            return false;
        }

        public TreeType withLayout(SaplingLayout layout, Function<Boolean, WorldGenerator> generatorFactory) {
            layoutFactories.put(
                Objects.requireNonNull(layout, "layout"),
                Objects.requireNonNull(generatorFactory, "generatorFactory"));
            return this;
        }
    }
}
