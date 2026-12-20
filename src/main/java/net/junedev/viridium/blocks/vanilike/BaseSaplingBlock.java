package net.junedev.viridium.blocks.vanilike;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.junedev.viridium.Viridium;
import net.junedev.viridium.blocks.IBlockScientificName;
import net.junedev.viridium.blocks.sets.TreeBlockSet;
import net.junedev.viridium.items.ScientificNameRegistry;
import net.junedev.viridium.worldgen.treegen.SaplingLayout;
import net.junedev.viridium.worldgen.treegen.TreeRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSapling;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

import java.util.List;
import java.util.Objects;
import java.util.Random;

public class BaseSaplingBlock extends BlockSapling implements IBlockScientificName {

    protected final TreeRegistry.TreeGenerator treeGenerator;
    protected final String treeId;
    protected final TreeBlockSet blockSet;

    public static BaseSaplingBlock createLargeTreeSapling(String treeId, TreeBlockSet blockSet) {
        return new BaseSaplingBlock(treeId, blockSet, TreeRegistry::createLargeGenerator);
    }

    public static BaseSaplingBlock createSmallTreeSapling(String treeId, TreeBlockSet blockSet) {
        return new BaseSaplingBlock(treeId, blockSet, TreeRegistry::createSmallGenerator);
    }

    protected BaseSaplingBlock(String treeId, TreeBlockSet blockSet, TreeRegistry.TreeGenerator treeGenerator) {
        super();
        this.treeId = Objects.requireNonNull(treeId, "treeId");
        this.blockSet = Objects.requireNonNull(blockSet, "blockSet");
        this.treeGenerator = treeGenerator;
        this.setCreativeTab(Viridium.VTab);
        this.setStepSound(soundTypeGrass);
    }

    @Override
    public Block setBlockTextureName(String texName) {
        this.textureName = Viridium.MOD_ID + ":" + texName;
        return this;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister register) {
        this.blockIcon = register.registerIcon(this.textureName);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        return this.blockIcon;
    }

    @Override
    public void getSubBlocks(Item itemIn, CreativeTabs tab, List<ItemStack> list) {
        list.add(new ItemStack(itemIn, 1, 0));
    }

    @Override
    public void func_149878_d(World world, int x, int y, int z, Random rand) {
        if (!net.minecraftforge.event.terraingen.TerrainGen.saplingGrowTree(world, rand, x, y, z)) return;

        SaplingLayout.Match match = findLayout(world, x, y, z);
        List<SaplingLayout.Offset> offsets = match.layout()
            .getOffsets();

        // Check if any sapling of the layout is not above an invalid soil
        for (SaplingLayout.Offset offset : offsets) {
            if (!canBlockStay(world, match.originX() + offset.x(), y, match.originZ() + offset.z())) return;
        }

        WorldGenerator generator = treeGenerator.get(treeId, blockSet, match.layout(), true);

        // We store the blocks data and remove them for the generation check
        int[] metadata = new int[offsets.size()];
        for (int i = 0; i < offsets.size(); i++) {
            SaplingLayout.Offset offset = offsets.get(i);
            metadata[i] = world.getBlockMetadata(match.originX() + offset.x(), y, match.originZ() + offset.z());
        }
        for (SaplingLayout.Offset offset : offsets) {
            world.setBlock(match.originX() + offset.x(), y, match.originZ() + offset.z(), Blocks.air, 0, 4);
        }

        if (!generator.generate(world, rand, match.originX(), y, match.originZ())) {
            // Restore them if the tree was not placed
            for (int i = 0; i < offsets.size(); i++) {
                SaplingLayout.Offset offset = offsets.get(i);
                world.setBlock(match.originX() + offset.x(), y, match.originZ() + offset.z(), this, metadata[i], 3);
            }
        }
    }

    protected SaplingLayout.Match findLayout(World world, int x, int y, int z) {
        for (SaplingLayout layout : SaplingLayout.largestFirst()) {
            if (!TreeRegistry.hasLayout(treeId, layout)) continue;

            SaplingLayout.Match match = layout.findMatch(x, y, z, this, world);

            if (match != null) return match;
        }
        // Unregistered layouts do not consume neighboring saplings.
        return new SaplingLayout.Match(SaplingLayout.SINGLE, x, z);
    }

    @Override
    protected boolean canPlaceBlockOn(Block ground) {
        return TreeRegistry.isValidSoil(treeId, ground);
    }

    @Override
    public boolean canBlockStay(World world, int x, int y, int z) {
        return world.blockExists(x, y - 1, z) && canPlaceBlockOn(world.getBlock(x, y - 1, z));
    }

    // Getters

    public String getTreeId() {
        return treeId;
    }

    public TreeBlockSet getBlockSet() {
        return blockSet;
    }

    @Override
    public String getScientificName() {
        return ScientificNameRegistry.getScientificName(treeId);
    }
}
