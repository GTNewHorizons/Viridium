package net.junedev.viridium.blocks.sets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

import net.junedev.viridium.blocks.vanilike.BaseBark;
import net.junedev.viridium.blocks.vanilike.BaseFence;
import net.junedev.viridium.blocks.vanilike.BaseFenceGate;
import net.junedev.viridium.blocks.vanilike.BasePlanks;
import net.junedev.viridium.blocks.vanilike.BaseSlab;
import net.junedev.viridium.blocks.vanilike.BaseStairs;
import net.junedev.viridium.items.BaseSlabItem;
import net.minecraft.block.Block;

import cpw.mods.fml.common.registry.GameRegistry;

public abstract class WoodBlockSet {

    public final Block planks;
    public final Block stairs;
    public final Block fence;
    public final Block fenceGate;
    public final BaseSlab slab;
    public final BaseSlab doubleSlab;
    public final Block log;
    public final Block bark;

    public WoodBlockSet(String name, Supplier<Block> log) {

        planks = new BasePlanks().setBlockName(name + "_planks")
            .setBlockTextureName(getAssetDirectory() + name + "_planks");

        this.log = log.get()
            .setBlockName(name + "_log")
            .setBlockTextureName(getAssetDirectory() + name + "_log");

        // TODO: Change to custom block type?
        bark = new BaseBark().setBlockName(name + "_bark")
            .setBlockTextureName(getAssetDirectory() + name + getBarkTextureSuffix());

        stairs = new BaseStairs(planks).setBlockName(name + "_planks_stairs");
        fence = new BaseFence(planks).setBlockName(name + "_planks_fence");
        fenceGate = new BaseFenceGate(planks).setBlockName(name + "_planks_fence_gate");
        slab = new BaseSlab(planks);
        slab.setBlockName(name + "_planks_slab");
        doubleSlab = new BaseSlab(slab);
        doubleSlab.setBlockName(name + "_planks_double_slab");

        // TODO: Deffer registry to method
        GameRegistry.registerBlock(planks, name + "_planks");
        GameRegistry.registerBlock(stairs, name + "_planks_stairs");
        GameRegistry.registerBlock(fence, name + "_planks_fence");
        GameRegistry.registerBlock(fenceGate, name + "_planks_fence_gate");
        // The double slab exists in the world but has no separate inventory item.
        GameRegistry.registerBlock(doubleSlab, null, name + "_planks_double_slab");
        GameRegistry.registerBlock(slab, BaseSlabItem.class, name + "_planks_slab", slab, doubleSlab);
        GameRegistry.registerBlock(this.log, name + "_log");
        GameRegistry.registerBlock(bark, name + "_bark");
    }

    public abstract String getAssetDirectory();

    public abstract String getBarkTextureSuffix();

    // Every block of this set that has an inventory item. The double slab is left out because it has none.
    // Returns a new mutable list so subclasses can append their own blocks.
    public List<Block> getBlocksWithItems() {
        return new ArrayList<>(Arrays.asList(planks, stairs, fence, fenceGate, slab, log, bark));
    }
}
