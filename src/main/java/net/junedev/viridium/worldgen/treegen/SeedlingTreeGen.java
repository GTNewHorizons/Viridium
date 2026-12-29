package net.junedev.viridium.worldgen.treegen;

import java.util.Random;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class SeedlingTreeGen extends WorldGenerator {

    public final TreeBlockSet blockSet;

    public SeedlingTreeGen(boolean par1, TreeBlockSet blockSet) {
        super(par1);
        this.blockSet = blockSet;
    }

    @Override
    public boolean generate(World world, Random rand, int x, int y, int z) {
        setBlockAndNotifyAdequately(world, x, y, z, blockSet.sapling, 1);
        return true;
    }
}
