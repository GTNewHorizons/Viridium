package net.junedev.viridium.worldgen.treegen;

import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.worldgen.SoilType;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenAbstractTree;
import org.apache.logging.log4j.Level;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Random;

import static net.junedev.viridium.Viridium.LOGGER;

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

        return
            hasValidSoil(world, x, y, z, saplingLayout) &&
            hasValidSaplings(world, x, y, z, saplingLayout) &&
            canTreeFitVertically(y, height) &&
            // Make sure that all the needed chunks are loaded
            world.checkChunksExist(
                x - chunkCheck,
                y - chunkCheck,
                z - chunkCheck,
                x + chunkCheck,
                y + chunkCheck,
                z + chunkCheck) &&
            checkTreeShape(world, rand, x, y, z, height, radius);
    }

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
            if (!world.blockExists(soilX, y - 1, soilZ) || !isValidSoil(world.getBlock(soilX, y - 1, soilZ)))
                return false;
        }
        return true;
    }

    protected final boolean hasValidSaplings(World world, int x, int y, int z, SaplingLayout layout) {
        for (SaplingLayout.Offset offset : layout.getOffsets()) {
            int saplingX = x + offset.x();
            int saplingZ = z + offset.z();
            if (!world.blockExists(saplingX, y, saplingZ) || world.getBlock(saplingX, y, saplingZ) != blockSet.sapling) return false;
        }
        return true;
    }

    // TODO find a better spot for all these methods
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
        return checkTrunk(x, y, z, new int[][] { new int[] { height } }, log, world);
    }

    public boolean place1x1Trunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(x, y, z, new int[][] { new int[] { height } }, log, world);
    }

    public boolean check2x2Trunk(int x, int y, int z, int height, Block log, World world, boolean inWater) {
        return checkTrunk(
            x,
            y,
            z,
            new int[][] { new int[] { height, height }, new int[] { height, height } },
            log,
            world);
    }

    public boolean place2x2Trunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(
            x,
            y,
            z,
            new int[][] { new int[] { height, height }, new int[] { height, height } },
            log,
            world);
    }

    public boolean check4x4PlusSignTrunk(int x, int y, int z, int height, Block log, World world, boolean inWater) {
        return checkTrunk(
            x,
            y,
            z,
            new int[][] { new int[] { 0, height, height, 0 }, new int[] { height, height, height, height },
                new int[] { height, height, height, height }, new int[] { 0, height, height, 0 } },
            log,
            world);
    }

    public boolean place4x4PlusSignTrunk(int x, int y, int z, int height, Block log, World world) {
        return placeTrunk(
            x,
            y,
            z,
            new int[][] { new int[] { 0, height, height, 0 }, new int[] { height, height, height, height },
                new int[] { height, height, height, height }, new int[] { 0, height, height, 0 } },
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

        // Number of steps = length of the longest axis
        int steps = Math.max(Math.abs(dx), Math.max(Math.abs(dy), Math.abs(dz)));

        for (int i = 0; i <= steps; i++) {
            double t = (steps == 0) ? 0 : (double) i / steps;
            int x = (int) Math.round(start[0] + dx * t);
            int y = (int) Math.round(start[1] + dy * t);
            int z = (int) Math.round(start[2] + dz * t);
            if (!world.isAirBlock(x, y, z)) return false;
        }

        return true;
    }

    public void placeBlockLine(int[] start, int[] end, Block logBlock, World world) {
        if (start.length != 3 || end.length != 3) return;

        int dx = end[0] - start[0];
        int dy = end[1] - start[1];
        int dz = end[2] - start[2];

        // Number of steps = length of the longest axis
        int steps = Math.max(Math.abs(dx), Math.max(Math.abs(dy), Math.abs(dz)));

        for (int i = 0; i <= steps; i++) {
            double t = (steps == 0) ? 0 : (double) i / steps;
            int x = (int) Math.round(start[0] + dx * t);
            int y = (int) Math.round(start[1] + dy * t);
            int z = (int) Math.round(start[2] + dz * t);
            if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
            // TODO: Placeholder 1
        }
    }

    public boolean placeThinBlockLine(int[] start, int[] end, Block logBlock, World world) {
        if (start.length != 3 || end.length != 3) return false;

        int[] last = { start[0], start[1], start[2] };

        // Get the direction vector
        int[] direction = { start[0] - end[0], start[1] - end[1], start[2] - end[2] };
        if (Math.abs(direction[2]) > Math.abs(direction[1]) && Math.abs(direction[2]) > Math.abs(direction[0])) {
            // We are going to use the y axis as our major axis
            if (direction[2] >= 0) {
                for (int z = start[2]; z >= end[2]; z--) {
                    double m = (z - start[2]) / (double) direction[2];
                    int x = (int) (start[0] + (direction[0] * m));
                    int y = (int) (start[1] + (direction[1] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    // LogHelper.info("Dist: %d", dist);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1 | 8);
                        // TODO: Placeholder 1
                    } else if (dist == 3) {
                        if (direction[0] > 0) {
                            setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, y, last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                        } else {
                            setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, y, last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            } else {
                for (int z = start[2]; z <= end[2]; z++) {
                    double m = (z - start[2]) / (double) direction[2];
                    int x = (int) (start[0] + (direction[0] * m));
                    int y = (int) (start[1] + (direction[1] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    // LogHelper.info("Dist: %d", dist);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
                        // TODO: Placeholder 1
                        setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1 | 8);
                    } else if (dist == 3) {
                        if (direction[0] > 0) {
                            setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1 | 8);
                            setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 8);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, y, last[2], logBlock, 1 | 8);
                        } else {
                            setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, y, last[2], logBlock, 1 | 8);
                            // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            }
        } else if (Math.abs(direction[0]) > Math.abs(direction[1])) {
            // Treverse along the x axis
            if (direction[0] >= 0) {
                for (int x = start[0]; x >= end[0]; x--) {
                    double m = (x - start[0]) / (double) direction[0];
                    int z = (int) (start[2] + (direction[2] * m));
                    int y = (int) (start[1] + (direction[1] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 4);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1 | 4); // TODO: Placeholder 1
                    } else if (dist == 3) {
                        if (direction[2] > 0) {
                            setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1 | 4);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, last[0], y, z, logBlock, 1 | 4); // TODO: Placeholder 1
                        } else {
                            setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1 | 4);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, last[0], y, z, logBlock, 1 | 4); // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            } else {
                for (int x = start[0]; x <= end[0]; x++) {
                    double m = (x - start[0]) / (double) direction[0];
                    int z = (int) (start[2] + (direction[2] * m));
                    int y = (int) (start[1] + (direction[1] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1 | 4);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1 | 4); // TODO: Placeholder 1
                    } else if (dist == 3) {
                        if (direction[2] > 0) {
                            setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1 | 4);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, last[0], y, z, logBlock, 1 | 4); // TODO: Placeholder 1
                        } else {
                            setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1 | 4);
                            // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, last[0], y, z, logBlock, 1 | 4); // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            }
        } else {
            // We will use the y axis as our major axis
            if (direction[1] >= 0) {
                for (int y = start[1]; y >= end[1]; y--) {
                    double m = (y - start[1]) / (double) direction[1];
                    int x = (int) (start[0] + (direction[0] * m));
                    int z = (int) (start[2] + (direction[2] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1); // TODO: Placeholder 1
                    } else if (dist == 3) {
                        if (direction[2] > 0) {
                            setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1); // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, last[1], z, logBlock, 1); // TODO: Placeholder 1
                        } else {
                            setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1); // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, last[1], z, logBlock, 1); // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            } else {
                for (int y = start[1]; y <= end[1]; y++) {
                    double m = (y - start[1]) / (double) direction[1];
                    int x = (int) (start[0] + (direction[0] * m));
                    int z = (int) (start[2] + (direction[2] * m));
                    if (world.isAirBlock(x, y, z)) setBlockAndNotifyAdequately(world, x, y, z, logBlock, 1);
                    // TODO: Placeholder 1

                    // Detect the distance
                    int dist = Math.abs(last[0] - x) + Math.abs(last[1] - y) + Math.abs(last[2] - z);
                    if (dist == 2) {
                        setBlockAndNotifyAdequately(world, last[0], y, last[2], logBlock, 1); // TODO: Placeholder 1
                    } else if (dist == 3) {
                        if (direction[2] > 0) {
                            setBlockAndNotifyAdequately(world, last[0], last[1], z, logBlock, 1); // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, last[1], z, logBlock, 1); // TODO: Placeholder 1
                        } else {
                            setBlockAndNotifyAdequately(world, x, last[1], last[2], logBlock, 1); // TODO: Placeholder 1
                            setBlockAndNotifyAdequately(world, x, last[1], z, logBlock, 1); // TODO: Placeholder 1
                        }
                    }

                    last[0] = x;
                    last[1] = y;
                    last[2] = z;
                }
            }
        }

        return true;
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
