package net.junedev.viridium.blocks.sets.large_tree;

import net.junedev.viridium.blocks.sets.WoodBlockSet;
import net.junedev.viridium.blocks.vanilike.BaseFullLog;

public class DriftwoodBlockSet extends WoodBlockSet {

    public DriftwoodBlockSet(String name) {
        super(name, BaseFullLog::new);
    }

    @Override
    public String getAssetDirectory() {
        return "large_trees/";
    }

    @Override
    public String getBarkTextureSuffix() {
        return "_log_side";
    }
}
