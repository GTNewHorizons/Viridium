package net.junedev.viridium.client.textures;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import net.junedev.viridium.Viridium;
import net.junedev.viridium.client.renderers.world.water.profiles.WaterProfile;
import net.junedev.viridium.client.renderers.world.water.profiles.WaterProfileHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;

public final class TintedWaterSprite extends TextureAtlasSprite {

    private final ResourceLocation whiteTexture;

    public TintedWaterSprite(String name, ResourceLocation whiteTexture) {
        super(name);
        this.whiteTexture = whiteTexture;
    }

    @Override
    public boolean hasCustomLoader(IResourceManager manager, ResourceLocation location) {
        return true;
    }

    @Override
    public boolean load(IResourceManager manager, ResourceLocation location) {
        GameSettings settings = Minecraft.getMinecraft().gameSettings;
        try {
            IResource resource = manager.getResource(whiteTexture);
            BufferedImage[] mipmaps = new BufferedImage[settings.mipmapLevels + 1];
            mipmaps[0] = tint(ImageIO.read(resource.getInputStream()));
            AnimationMetadataSection animation = (AnimationMetadataSection) resource.getMetadata("animation");
            loadSprite(mipmaps, animation, settings.anisotropicFiltering > 1);
            return false;
        } catch (IOException exception) {
            Viridium.LOGGER.error("Could not load {}", whiteTexture, exception);
            return true;
        }
    }

    private static BufferedImage tint(BufferedImage white) {
        WaterProfile profile = WaterProfileHandler.defaultProfile();
        BufferedImage tinted = new BufferedImage(white.getWidth(), white.getHeight(), BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < white.getHeight(); y++) {
            for (int x = 0; x < white.getWidth(); x++) {
                int argb = white.getRGB(x, y);
                int red = (int) ((argb >> 16 & 0xFF) * profile.shallowR);
                int green = (int) ((argb >> 8 & 0xFF) * profile.shallowG);
                int blue = (int) ((argb & 0xFF) * profile.shallowB);
                tinted.setRGB(x, y, (argb & 0xFF000000) | red << 16 | green << 8 | blue);
            }
        }
        return tinted;
    }
}
