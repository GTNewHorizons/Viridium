package net.junedev.viridium.worldgen.treegen;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

import java.util.Random;

public class AmericanChestnutTreeGen extends DeciduousTreeGen {

    public AmericanChestnutTreeGen(boolean par1, TreeBlockSet blockSet, int baseTrunkHeight, int trunkHeightVariance,
                                   double trunkHeightPercent, int baseBranchCount, int maxExtraBranches, int leafCanopyWidth,
                                   int leafCanopyWidthVariance) {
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

//        for (SaplingLayout.Offset offset : saplingLayout.getOffsets()) {
//            world.setBlock(x + offset.x(), y, z + offset.z(), Blocks.air, 0, 4);
//        }
        // Draw the main trunk
        if (!check2x2Trunk(x, y, z, trunkPercent + 3, blockSet.log, world, false)) return false;
        // Generate the branches
        return checkBranches(world, rand, x, y + trunkPercent, z, height - trunkPercent - 1, radius);
    }

    @Override
    protected boolean generateTree(World world, Random rand, int x, int y, int z, int height, double radius,
                                   int trunkPercent) {
        // Draw the main trunk
        if (place2x2Trunk(x, y, z, trunkPercent + 3, blockSet.log, world)) {
            // Generate the branches
            generateBranches2x2(world, rand, x, y + trunkPercent, z, height - trunkPercent - 1, radius, -4);
            place1x1Trunk(x, y + trunkPercent + 3, z, height - trunkPercent - 3, blockSet.log, world);

            return true;
        }

        return false;
    }
}
