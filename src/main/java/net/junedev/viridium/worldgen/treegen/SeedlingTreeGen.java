package net.junedev.viridium.worldgen.treegen;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.worldgen.SoilType;
import net.minecraft.world.World;

import java.util.EnumSet;
import java.util.Random;

public class SeedlingTreeGen extends TreeWorldgenBase {

    public SeedlingTreeGen(boolean par1, TreeBlockSet blockSet) {
        super(par1, blockSet, SaplingLayout.SINGLE);
        setSoils(EnumSet.of(SoilType.GENERIC, SoilType.SAND));
    }

    private static long lastSeed = 1234;

    @Override
    public boolean generate(World world, Random rand, int x, int y, int z) {
        // Store the seed
        lastSeed = rand.nextLong();

        return checkTree(world, new Random(lastSeed), x, y, z, 0, 1.0D);
    }

    @Override
    public boolean checkTreeShape(World world, Random rand, int x, int y, int z, int height, double radius) {
        setBlockAndNotifyAdequately(world, x, y, z, blockSet.sapling, 1);
        return true;
    }
}
