package net.junedev.viridium.blocks.sets.small_tree;

import net.junedev.viridium.blocks.SmallLogBlock;
import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.blocks.vanilike.BaseSaplingBlock;
import net.junedev.viridium.blocks.vanilike.BaseSeedling;
import net.junedev.viridium.items.BaseSeed;
import net.junedev.viridium.items.TreeFruit;
import net.junedev.viridium.items.TreeNut;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

import java.util.function.BiFunction;

public class SmallTreeBlockSet extends TreeBlockSet {

    public SmallTreeBlockSet(String name) {
        this(name, 4, 4, true, "_seeds", BaseSeedling::new, BaseSeed::new);
    }

    public SmallTreeBlockSet(String name, int halfWidth, int faceHalfWidth, boolean doSidesConnect, String suffix,
                             BlockFactory<BaseSeedling> seedling, BiFunction<Block, Block, Item> seed) {
        super(name, () -> new SmallLogBlock(halfWidth, faceHalfWidth, doSidesConnect), suffix, seedling,
            BaseSaplingBlock::createSmallTreeSapling, seed);
    }

    @Override
    public String getSeedlingName() {
        return "_seedling";
    }

    @Override
    public String getAssetDirectory() {
        return "small_trees/";
    }

    @Override
    public String getBarkDirectory() {
        return "_bark";
    }

    public static SmallTreeBlockSet genericBlockSet(String name) {
        return new SmallTreeBlockSet(name, 4, 4, true, "_seed", BaseSeedling::new, BaseSeed::new);
    }

    public static SmallTreeBlockSet acornBlockSet(String name) {
        return new SmallTreeBlockSet(name, 4, 4, true, "_acorn", BaseSeedling::new, BaseSeed::new);
    }

    public static SmallTreeBlockSet coneBlockSet(String name) {
        return new SmallTreeBlockSet(name, 4, 4, true, "_cone", BaseSeedling::new, BaseSeed::new);
    }

    public static SmallTreeBlockSet fruitBlockSet(String name) {
        return new SmallTreeBlockSet(
            name,
            4,
            4,
            true,
            "_fruit",
            BaseSeedling::new,
            (seedling, soilblock) -> new TreeFruit(1, 1.0f, seedling, soilblock));
    }

    public static SmallTreeBlockSet nutBlockSet(String name) {
        return new SmallTreeBlockSet(
            name,
            4,
            4,
            true,
            "_nut",
            BaseSeedling::new,
            (seedling, soilblock) -> new TreeNut(1, 1.0f, seedling, soilblock));
    }
}
