package net.junedev.viridium.blocks.sets.large_tree;

import cpw.mods.fml.common.registry.GameRegistry;
import net.junedev.viridium.blocks.vanilike.BaseFullLog;
import net.junedev.viridium.blocks.vanilike.BaseSeedling;
import net.junedev.viridium.items.BaseSeed;
import net.minecraft.block.Block;

import java.util.List;

public class PalmTreeBlockSet extends LargeTreeBlockSet {

    public final Block crown;

    public PalmTreeBlockSet(String name) {
        super(name, "seeds", BaseSeedling::new, BaseSeed::new);

        crown = new BaseFullLog().setBlockName(name + "_crown")
            .setBlockTextureName(getAssetDirectory() + name + "_crown");

        GameRegistry.registerBlock(crown, name + "_crown");
    }

    @Override
    public List<Block> getBlocksWithItems() {
        List<Block> blocks = super.getBlocksWithItems();
        blocks.add(crown);
        return blocks;
    }
}
