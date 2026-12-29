package net.junedev.viridium;

import javax.annotation.Nullable;

import net.junedev.viridium.items.TheMagicWand;
import net.minecraft.item.Item;

import cpw.mods.fml.common.registry.GameRegistry;

public class ViriItems {

    public void preInit() {
        if (Viridium.IS_DEV_ENV) {
            theMagicWand = new TheMagicWand().setUnlocalizedName("the_magic_wand")
                .setTextureName(Viridium.MOD_ID + ":debug/the_magic_wand");
            GameRegistry.registerItem(theMagicWand, "the_magic_wand");
        }
    }

    @Nullable
    public static Item theMagicWand;
}
