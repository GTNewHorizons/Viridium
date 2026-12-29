package net.junedev.viridium.client.textures;

import net.junedev.viridium.client.config.RenderState;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;

/** White icons for water in the world (WaterTint colors them), tinted icons for everything else. */
public final class WaterIcons {

    private static volatile IIcon whiteStill, whiteFlow, tintedStill, tintedFlow;

    private WaterIcons() {}

    public static IIcon registerStill(TextureMap map) {
        whiteStill = map.registerIcon("viridium:water/water_still");
        return tintedStill = registerTinted(map, "water_still");
    }

    public static IIcon registerFlow(TextureMap map) {
        whiteFlow = map.registerIcon("viridium:water/water_flow");
        return tintedFlow = registerTinted(map, "water_flow");
    }

    public static IIcon forWorld(IIcon icon) {
        if (!RenderState.waterTint()) return icon;
        if (icon == tintedStill) return whiteStill;
        if (icon == tintedFlow) return whiteFlow;
        return icon;
    }

    private static IIcon registerTinted(TextureMap map, String fileName) {
        String name = "viridium:water/" + fileName + "_tinted";
        ResourceLocation white = new ResourceLocation("viridium", "textures/blocks/water/" + fileName + ".png");
        map.setTextureEntry(name, new TintedWaterSprite(name, white));
        return map.getTextureExtry(name); // Forge's typo
    }
}
