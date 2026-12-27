package net.junedev.viridium.worldgen.treegen;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Random;

import javax.annotation.Nullable;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.worldgen.SoilType;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;

public abstract class TreeWorldgenBase extends WorldGenAbstractTree {

    int leafCount = 0;
    private EnumSet<SoilType> soils = EnumSet.of(SoilType.GENERIC);

    public final TreeBlockSet blockSet;
    public final SaplingLayout saplingLayout;

    public TreeWorldgenBase(boolean par1, TreeBlockSet blockSet, SaplingLayout saplingLayout) {
        super(par1);
        this.blockSet = blockSet;
        this.saplingLayout = saplingLayout;
    }

    protected boolean checkTree(World world, Random rand, int x, int y, int z, int height, double radius) {
        final int chunkCheck = (int) Math.ceil(radius) + 5;

        return world.checkChunksExist(
            x - chunkCheck,
            y - chunkCheck,
            z - chunkCheck,
            x + chunkCheck,
            y + chunkCheck,
            z + chunkCheck) && hasValidSoil(world, x, y, z, saplingLayout)
            && hasValidSaplings(world, x, y, z, saplingLayout)
            && canTreeFitVertically(y, height)
            && checkTreeShape(world, rand, x, y, z, height, radius);
    }

    // TODO this will cause bugs when Viridium 2.0 development starts and Cubic Chunks is added, must update then
    public boolean canTreeFitVertically(int y, int height) {
        return y >= 1 && y + height + 4 <= 256;
    }

    abstract boolean checkTreeShape(World world, Random rand, int x, int y, int z, int height, double radius);

    // Gets set by the tree registry!
    final void setSoils(EnumSet<SoilType> soils) {
        this.soils = soils;
    }

    // Can be overridden if it needs some extra logic other than the actual block
    protected boolean isValidSoil(Block block) {
        for (SoilType soil : soils) {
            if (soil.matches(block)) return true;
        }
        return false;
    }

    protected final boolean hasValidSoil(World world, int x, int y, int z, SaplingLayout layout) {
        for (SaplingLayout.Offset offset : layout.getOffsets()) {
            int soilX = x + offset.x();
            int soilZ = z + offset.z();
            if (!isValidSoil(world.getBlock(soilX, y - 1, soilZ))) return false;
        }
        return true;
    }

    protected final boolean hasValidSaplings(World world, int x, int y, int z, SaplingLayout layout) {
        for (SaplingLayout.Offset offset : layout.getOffsets()) {
            int saplingX = x + offset.x();
            int saplingZ = z + offset.z();
            if (world.getBlock(saplingX, y, saplingZ) != blockSet.sapling) return false;
        }
        return true;
    }

    public boolean checkCanopyLayer(World world, double x, int y, double z, double radius, double minDist) {
        double maxDist = radius * radius;

        for (int z1 = (int) -radius; z1 < (radius + 1); z1++) {
            for (int x1 = (int) -radius; x1 < (radius + 1); x1++) {
                Block block;

                try {
                    block = world.getBlock((int) (x1 + x), y, (int) (z1 + z));
                } catch (Exception e) {
                    return false;
                }

                if ((((x1 * x1) + (z1 * z1)) <= maxDist) && (((x1 * x1) + (z1 * z1)) >= minDist)) {
                    if (block != null && !block.isReplaceable(world, (int) (x1 + x), y, (int) (z1 + z))) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public boolean placeTrunk(int x, int y, int z, int[][] height, Block log, World world) {

        int size = height.length;

        for (int j = 0; j < size; j++) {
            for (int k = 0; k < size; k++) {
                try {
                    for (int l = 0; l < height[j][k]; l++) {
                        setBlockAndNotifyAdequately(world, x + j, y + l, z + k, log, 3);
                    }
                } catch (IndexOutOfBoundsException _) {
                    throw new IllegalArgumentException(
                        "Height array is malformed for block " + log + ": " + Arrays.deepToString(height));
                }
            }
        }

        return true;
    }

    public boolean checkTrunk(int x, int y, int z, int[][] height, @Nullable Block log, World world) {

        replaceSaplingsWithAir(world, x, y, z);

        int size = height.length;

        for (int j = 0; j < size; j++) {
            for (int k = 0; k < size; k++) {
                try {
                    for (int l = 0; l < height[j][k]; l++) {
                        // TODO once the logic for the height array calculation is implemented it should probably go in
                        // here to avoid looping through the array again
                        if (!world.getBlock(x + j, y + l, z + k)
                            .isReplaceable(world, x + j, y + l, z + k)) return false;
                    }
                } catch (IndexOutOfBoundsException _) {
                    throw new IllegalArgumentException(
                        "Height array is malformed for block " + log + ": " + Arrays.deepToString(height));
                }
            }
        }

        return true;
    }

    public void replaceSaplingsWithAir(World world, int x, int y, int z) {
        for (SaplingLayout.Offset offset : saplingLayout.getOffsets()) {
            world.setBlock(x + offset.x(), y, z + offset.z(), Blocks.air, 0, 4);
        }
    }

    public boolean check1x1Trunk(int x, int y, int z, int height, Block log, World world) {
        return checkTrunk(x, y, z, new int[][] { { height } }, log, world);
    }

    public boolean place1x1Trunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(x, y, z, new int[][] { { height } }, log, world);
    }

    public boolean check2x2Trunk(int x, int y, int z, int height, Block log, World world) {
        return checkTrunk(x, y, z, new int[][] { { height, height }, { height, height } }, log, world);
    }

    public boolean place2x2Trunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(x, y, z, new int[][] { { height, height }, { height, height } }, log, world);
    }

    public boolean check4x4PlusSignTrunk(int x, int y, int z, int height, Block log, World world) {
        return checkTrunk(
            x,
            y,
            z,
            new int[][] { { 0, height, height, 0 }, { height, height, height, height },
                { height, height, height, height }, { 0, height, height, 0 } },
            log,
            world);
    }

    public boolean place4x4PlusSignTrunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(
            x,
            y,
            z,
            new int[][] { { 0, height, height, 0 }, { height, height, height, height },
                { height, height, height, height }, { 0, height, height, 0 } },
            log,
            world);
    }

    public boolean placeKnee(int x, int y, int z, int height, int direction, ItemStack logs, ItemStack knees,
        World world) {
        Block logBlock = Block.getBlockFromItem(logs.getItem());

        if (direction > 3) return false;

        int orientation = 0;

        switch (direction) {
            case 0:
                orientation = 4;
                break;
            case 1:
                orientation = 9;
                break;
            case 2:
                orientation = 5;
                break;
            case 3:
                orientation = 8;
                break;
            default:
                break;
        }

        for (int y1 = y - 1; y1 > 1; y1--) {
            Block block = world.getBlock(x, y1, z);
            if (block != null && !block.canBeReplacedByLeaves(world, x, y1, z)) break;

            // If there is an air block here place a root log
            setBlockAndNotifyAdequately(world, x, y1, z, logBlock, logs.getItemDamage());
        }

        for (int y1 = y; y1 < y + height - 1; y1++) {
            setBlockAndNotifyAdequately(world, x, y1, z, logBlock, logs.getItemDamage());
        }

        // Place the knee on top
        setBlockAndNotifyAdequately(world, x, y + height - 1, z, Block.getBlockFromItem(knees.getItem()), orientation);

        return true;
    }

    public boolean checkBlockLine(int[] start, int[] end, Block log, World world) {
        if (start.length != 3 || end.length != 3) return false;

        int dx = end[0] - start[0];
        int dy = end[1] - start[1];
        int dz = end[2] - start[2];

        int longestAxisLength = Math.max(Math.abs(dx), Math.max(Math.abs(dy), Math.abs(dz)));

        for (int i = 0; i <= longestAxisLength; i++) {
            double t = (longestAxisLength == 0) ? 0 : (double) i / longestAxisLength;
            int x = (int) Math.round(start[0] + dx * t);
            int y = (int) Math.round(start[1] + dy * t);
            int z = (int) Math.round(start[2] + dz * t);
            if (!world.isAirBlock(x, y, z)) return false;
        }

        return true;
    }

    public void placeBlockLine(Random rand, int[] start, int[] end, Block logBlock, World world) {
        if (start.length != 3 || end.length != 3) return;

        int dx = end[0] - start[0];
        int dy = end[1] - start[1];
        int dz = end[2] - start[2];

        int longestAxisLength = Math.max(Math.abs(dx), Math.max(Math.abs(dy), Math.abs(dz)));

        int[] options = new int[3];
        int count = 0;

        if (Math.abs(dy) == longestAxisLength) options[count++] = 0;
        if (Math.abs(dx) == longestAxisLength) options[count++] = 4;
        if (Math.abs(dz) == longestAxisLength) options[count++] = 8;

        for (int i = 0; i <= longestAxisLength; i++) {
            double t = (longestAxisLength == 0) ? 0 : (double) i / longestAxisLength;
            int x = (int) Math.round(start[0] + dx * t);
            int y = (int) Math.round(start[1] + dy * t);
            int z = (int) Math.round(start[2] + dz * t);
            if (world.isAirBlock(x, y, z))
                setBlockAndNotifyAdequately(world, x, y, z, logBlock, options[rand.nextInt(count)]);
        }
    }

    public boolean placeThinBlockLine(int[] start, int[] end, Block logBlock, World world) {
        if (start.length != 3 || end.length != 3) return false;

        int[] delta = { end[0] - start[0], end[1] - start[1], end[2] - start[2] };
        int[] abs = { Math.abs(delta[0]), Math.abs(delta[1]), Math.abs(delta[2]) };

        // Major axis = longest span (z, then x, then y)
        int major = 1;
        if (abs[2] > abs[1] && abs[2] > abs[0]) major = 2;
        else if (abs[0] > abs[1]) major = 0;

        // Log metadata: type 1, with orientation following the major axis (x = 4, z = 8, y = 0)
        int meta = 1 | (major == 0 ? 4 : major == 2 ? 8 : 0);

        int steps = abs[major];
        int[] last = start.clone();
        placeIfAir(world, last, logBlock, meta);

        for (int i = 1; i <= steps; i++) {
            double t = (double) i / steps;
            int[] cur = { (int) Math.round(start[0] + delta[0] * t), (int) Math.round(start[1] + delta[1] * t),
                (int) Math.round(start[2] + delta[2] * t) };

            // Move from the last block to this one, one axis at a time (major axis first),
            // placing a block after each move so consecutive blocks always share a face.
            int[] p = last.clone();
            for (int k = 0; k < 3; k++) {
                int axis = (major + k) % 3;
                if (p[axis] == cur[axis]) continue;
                p[axis] = cur[axis];
                placeIfAir(world, p, logBlock, meta);
            }

            last = cur;
        }

        return true;
    }

    private void placeIfAir(World world, int[] p, Block block, int meta) {
        if (world.isAirBlock(p[0], p[1], p[2])) {
            setBlockAndNotifyAdequately(world, p[0], p[1], p[2], block, meta);
        }
    }

    public boolean checkLeavesCircle(double x, int y, double z, double r, World world) {
        double dist = r * r;

        for (double z1 = Math.floor(-r); z1 < r + 1; z1++) {
            for (double x1 = Math.floor(-r); x1 < r + 1; x1++) {
                int x2 = (int) (x1 + x);
                int z2 = (int) (z1 + z);

                final Block block = world.getBlock(x2, y, z2);

                if (((x1 * x1) + (z1 * z1)) <= dist) {
                    if (block != null && !block.isAir(world, x2, y, z2)) return false;
                }
            }
        }

        return true;
    }

    public void placeLeavesCircle(double x, int y, double z, double r, Block leafBlock, World world) {
        double dist = r * r;

        for (double z1 = Math.floor(-r); z1 < r + 1; z1++) {
            for (double x1 = Math.floor(-r); x1 < r + 1; x1++) {
                int x2 = (int) (x1 + x);
                int z2 = (int) (z1 + z);

                final Block block = world.getBlock(x2, y, z2);

                if ((((x1 * x1) + (z1 * z1)) <= dist)
                    && (block == null || block.canBeReplacedByLeaves(world, x2, y, z2))) {
                    setLeafBlock(world, x2, y, z2, leafBlock);
                }
            }
        }
    }

    public void setLeafBlock(World world, int x, int y, int z, Block leafBlock) {
        leafCount++;
        setBlockAndNotifyAdequately(world, x, y, z, leafBlock, 1); // TODO: Placeholder 1
    }

    public boolean checkLeafCluster(World world, int x, int y, int z, int height, int radius) {
        for (int layer = -height; layer <= height; layer++) {
            if (!checkLeavesCircle(x, y + layer, z, radius * Math.cos(layer / (height / 1.3)), world)) return false;
        }

        return true;
    }

    public void generateLeafCluster(World world, int x, int y, int z, int height, int radius, Block leafBlock) {
        for (int layer = -height; layer <= height; layer++) {
            placeLeavesCircle(x, y + layer, z, radius * Math.cos(layer / (height / 1.3)), leafBlock, world);
        }
    }
}
