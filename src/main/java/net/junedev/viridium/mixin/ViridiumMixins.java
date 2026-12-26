package net.junedev.viridium.mixin;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum ViridiumMixins implements IMixins {

    WATER_DEPTH_TINT(new MixinBuilder("Depth-dependent water tint and shore brightening")
        .addClientMixins("minecraft.MixinRenderBlocks_WaterTint")
        .setPhase(Phase.EARLY)),

    WATER_TEXTURES(new MixinBuilder("Own water textures in the viridium namespace")
        .addClientMixins("minecraft.MixinBlockLiquid_WaterTextures")
        .setPhase(Phase.EARLY)),

    VEGETATION_RENDERING(new MixinBuilder("Overwritting of the vanilla vegetation rendering")
        .addClientMixins("minecraft.MixinRenderBlocks_RenderVegetation")
        .setPhase(Phase.EARLY)),

    VIDEO_SETTINGS_PAGE(new MixinBuilder("Viridium page in Angelica's video settings")
        .addClientMixins("angelica.MixinReeseSodiumVideoOptionsScreen_ViridiumPage")
        .setPhase(Phase.EARLY)),

    WATER_DEPTH_RANGE(new MixinBuilder("Lets the water tint see 8 blocks below a chunk section")
        .addClientMixins("angelica.MixinWorldSlice_WaterDepth")
        .setPhase(Phase.EARLY));

    private final MixinBuilder builder;

    ViridiumMixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
