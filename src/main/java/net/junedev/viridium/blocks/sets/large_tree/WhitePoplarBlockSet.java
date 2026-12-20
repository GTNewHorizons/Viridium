package net.junedev.viridium.blocks.sets.large_tree;

//import java.util.List;
//
//import net.junedev.viridium.Viridium;
//import net.junedev.viridium.blocks.vanilike.BaseLeaves;
//import net.junedev.viridium.blocks.vanilike.BaseSaplingBlock;
//import net.junedev.viridium.items.ItemBlockScientificName;
//import net.minecraft.block.Block;
//
//import cpw.mods.fml.common.registry.GameRegistry;
//
//public class WhitePoplarBlockSet extends DriftwoodBlockSet {
//
//    public final Block leaves_yellow;
//    public final Block leaves_orange;
//    public final Block leaves_red;
//
//    public final Block sapling_yellow;
//    public final Block sapling_orange;
//    public final Block sapling_red;
//
//    public WhitePoplarBlockSet(String name) {
//        super(name);
//
//        leaves_yellow = new BaseLeaves().setBlockName(name + "_leaves_yellow")
//            .setBlockTextureName(getAssetDirectory() + name + "_leaves_yellow");
//        leaves_orange = new BaseLeaves().setBlockName(name + "_leaves_orange")
//            .setBlockTextureName(getAssetDirectory() + name + "_leaves_orange");
//        leaves_red = new BaseLeaves().setBlockName(name + "_leaves_red")
//            .setBlockTextureName(getAssetDirectory() + name + "_leaves_red");
//
//        sapling_yellow = BaseSaplingBlock.createLargeTreeSapling(Viridium.MOD_ID + ":" + name, this)
//            .setBlockName(name + "_sapling_yellow")
//            .setBlockTextureName(getAssetDirectory() + name + "_sapling_yellow");
//        sapling_orange = BaseSaplingBlock.createLargeTreeSapling(Viridium.MOD_ID + ":" + name, this)
//            .setBlockName(name + "_sapling_orange")
//            .setBlockTextureName(getAssetDirectory() + name + "_sapling_orange");
//        sapling_red = BaseSaplingBlock.createLargeTreeSapling(Viridium.MOD_ID + ":" + name, this)
//            .setBlockName(name + "_sapling_red")
//            .setBlockTextureName(getAssetDirectory() + name + "_sapling_red");
//
//        GameRegistry.registerBlock(leaves_yellow, name + "_leaves_yellow");
//        GameRegistry.registerBlock(leaves_orange, name + "_leaves_orange");
//        GameRegistry.registerBlock(leaves_red, name + "_leaves_red");
//
//        GameRegistry.registerBlock(sapling_yellow, ItemBlockScientificName.class, name + "_sapling_yellow");
//        GameRegistry.registerBlock(sapling_orange, ItemBlockScientificName.class, name + "_sapling_orange");
//        GameRegistry.registerBlock(sapling_red, ItemBlockScientificName.class, name + "_sapling_red");
//    }
//
//    @Override
//    public List<Block> getBlocksWithItems() {
//        List<Block> blocks = super.getBlocksWithItems();
//        blocks.add(leaves_yellow);
//        blocks.add(leaves_orange);
//        blocks.add(leaves_red);
//        blocks.add(sapling_yellow);
//        blocks.add(sapling_orange);
//        blocks.add(sapling_red);
//        return blocks;
//    }
//}
