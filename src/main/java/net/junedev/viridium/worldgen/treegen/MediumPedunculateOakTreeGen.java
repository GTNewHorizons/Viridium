package net.junedev.viridium.worldgen.treegen;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.minecraft.world.World;

import java.util.Random;

public class MediumPedunculateOakTreeGen extends DeciduousTreeGen {

    public MediumPedunculateOakTreeGen(boolean par1, TreeBlockSet blockSet, int baseTrunkHeight,
                                       int trunkHeightVariance, double trunkHeightPercent, int baseBranchCount, int maxExtraBranches,
                                       int leafCanopyWidth, int leafCanopyWidthVariance) {
        super(
            par1,
            blockSet,
            SaplingLayout.TWO_BY_TWO,
            baseTrunkHeight,
            trunkHeightVariance,
            trunkHeightPercent,
            baseBranchCount,
            maxExtraBranches,
            leafCanopyWidth,
            leafCanopyWidthVariance);
    }

    @Override
    protected boolean checkTreeShape(World world, Random rand, int x, int y, int z, int height, double radius) {
        final int trunkPercent = (int) (height * this.trunkHeightPercent);
        // Draw the main trunk
        if (!check2x2Trunk(x, y, z, trunkPercent, blockSet.log, world, false)) return false;
        // Generate the branches
        return checkBranches(world, rand, x, y + trunkPercent, z, height - trunkPercent - 2, radius);
    }

    @Override
    protected boolean generateTree(World world, Random rand, int x, int y, int z, int height, double radius,
                                   int trunkPercent) {
        // Draw the main trunk
        if (place2x2Trunk(x, y, z, height - 2, blockSet.log, world)) {
            // Generate the branches
            generateBranches2x2(world, rand, x, y + trunkPercent, z, height - trunkPercent, radius, -1);

            return true;
        }

        return false;
    }
}
