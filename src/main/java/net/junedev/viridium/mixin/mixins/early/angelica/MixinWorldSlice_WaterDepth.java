package net.junedev.viridium.mixin.mixins.early.angelica;

import com.gtnewhorizons.angelica.rendering.celeritas.world.WorldSlice;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = WorldSlice.class, remap = false)
    public abstract class MixinWorldSlice_WaterDepth {

        /** Angelica only copies 2 blocks below the section, WaterTint looks up to 8 blocks down, we therefore need 6 additional blocks. */
        @ModifyArg(
            method = "prepare",
            at = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/world/gen/structure/StructureBoundingBox;<init>(IIIIII)V"),
            index = 1)
        private static int viridium$extendDown(int minY) {
            return minY - 6;
        }
    }

