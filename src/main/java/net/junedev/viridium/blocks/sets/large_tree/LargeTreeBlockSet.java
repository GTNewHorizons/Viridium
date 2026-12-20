package net.junedev.viridium.blocks.sets.large_tree;

import cpw.mods.fml.common.registry.GameRegistry;
import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.blocks.vanilike.BaseFullLog;
import net.junedev.viridium.blocks.vanilike.BaseSaplingBlock;
import net.junedev.viridium.blocks.vanilike.BaseSeedling;
import net.junedev.viridium.items.BaseSeed;
import net.junedev.viridium.items.TreeFruit;
import net.junedev.viridium.items.TreeNut;
import net.minecraft.block.Block;
import net.minecraft.item.Item;

import java.util.List;
import java.util.function.BiFunction;


public class LargeTreeBlockSet extends TreeBlockSet {

    public final Block stripped;

    public LargeTreeBlockSet(String name, String suffix, BlockFactory<BaseSeedling> seedling,
        BiFunction<Block, Block, Item> seed) {
        super(name, BaseFullLog::new, suffix, seedling, BaseSaplingBlock::createLargeTreeSapling, seed);

        stripped = new BaseFullLog().setBlockName(name + "_stripped")
            .setBlockTextureName(getAssetDirectory() + name + "_stripped");

        GameRegistry.registerBlock(stripped, name + "_stripped");
    }

    @Override
    public String getSeedlingName() {
        return "_crop";
    }

    @Override
    public String getAssetDirectory() {
        return "large_trees/";
    }

    @Override
    public String getBarkDirectory() {
        return "_log_side";
    }

    @Override
    public List<Block> getBlocksWithItems() {
        List<Block> blocks = super.getBlocksWithItems();
        blocks.add(stripped);
        return blocks;
    }

    public static LargeTreeBlockSet genericBlockSet(String name) {
        return new LargeTreeBlockSet(name, "_seeds", BaseSeedling::new, BaseSeed::new);
    }

    public static LargeTreeBlockSet acornBlockSet(String name) {
        return new LargeTreeBlockSet(name, "_acorn", BaseSeedling::new, BaseSeed::new);
    }

    public static LargeTreeBlockSet coneBlockSet(String name) {
        return new LargeTreeBlockSet(name, "_cone", BaseSeedling::new, BaseSeed::new);
    }

    public static LargeTreeBlockSet fruitBlockSet(String name) {
        return new LargeTreeBlockSet(
            name,
            "fruit",
            BaseSeedling::new,
            (seedling, soilblock) -> new TreeFruit(1, 1.0f, seedling, soilblock));
    }

    public static LargeTreeBlockSet nutBlockSet(String name) {
        return new LargeTreeBlockSet(
            name,
            "_nut",
            BaseSeedling::new,
            (seedling, soilblock) -> new TreeNut(1, 1.0f, seedling, soilblock));
    }
}
