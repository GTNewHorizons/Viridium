package net.junedev.viridium.blocks.sets;

import cpw.mods.fml.common.registry.GameRegistry;
import net.junedev.viridium.Viridium;
import net.junedev.viridium.blocks.vanilike.BaseLeaves;
import net.junedev.viridium.blocks.vanilike.BaseSaplingBlock;
import net.junedev.viridium.blocks.vanilike.BaseSeedling;
import net.junedev.viridium.items.ItemBlockScientificName;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;

public abstract class TreeBlockSet extends WoodBlockSet {

    public final Block leaves;
    public final Block sapling;
    public final Block seedling;
    public final Item seed;

    public TreeBlockSet(String name, Supplier<Block> log, String suffix, BlockFactory<BaseSeedling> seedling,
                        BlockFactory<BaseSaplingBlock> sapling, BiFunction<Block, Block, Item> seed) {
        super(name, log);

        this.sapling = sapling.create(Viridium.MOD_ID + ":" + name, this).setBlockName(name + "_sapling")
            .setBlockTextureName(getAssetDirectory() + name + "_sapling");

        this.seedling = seedling.create(Viridium.MOD_ID + ":" + name, this)
            .setSapling(this.sapling)
            .setBlockName(name + "_seedling")
            .setBlockTextureName(name);
        this.seed = seed.apply(this.seedling, Blocks.grass)
            .setUnlocalizedName(name + suffix)
            .setTextureName(name + suffix);

        leaves = new BaseLeaves().setItemDropped(this.seed)
            .setBlockName(name + "_leaves")
            .setBlockTextureName(getAssetDirectory() + name + "_leaves");

        // TODO: Deffer registry to method
        GameRegistry.registerBlock(leaves, name + "_leaves");
        GameRegistry.registerBlock(this.sapling, ItemBlockScientificName.class, name + "_sapling");
        GameRegistry.registerBlock(this.seedling, name + getSeedlingName());
        GameRegistry.registerItem(this.seed, name + suffix);
    }

    public abstract String getSeedlingName();

    // Every block of this set that has an inventory item. The double slab is left out because it has none.
    // Returns a new mutable list so subclasses can append their own blocks.
    public List<Block> getBlocksWithItems() {
        List<Block> blocks = super.getBlocksWithItems();
        blocks.add(leaves);
        blocks.add(sapling);
        blocks.add(seedling);
        return blocks;
    }

    @FunctionalInterface
    public interface BlockFactory<T extends Block> {
        T create(String name, TreeBlockSet blockSet);
    }
}
