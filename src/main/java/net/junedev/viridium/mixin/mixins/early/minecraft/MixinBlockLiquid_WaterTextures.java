package net.junedev.viridium.mixin.mixins.early.minecraft;

import net.junedev.viridium.client.textures.WaterIcons;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.IIcon;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

@Mixin(BlockLiquid.class)
public abstract class MixinBlockLiquid_WaterTextures {

    @WrapOperation(
        method = "registerBlockIcons",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/texture/IIconRegister;registerIcon(Ljava/lang/String;)Lnet/minecraft/util/IIcon;"))
    private IIcon viridium$waterIcons(IIconRegister register, String name, Operation<IIcon> original) {
        if (register instanceof TextureMap map) {
            if ("water_still".equals(name)) return WaterIcons.registerStill(map);
            if ("water_flow".equals(name)) return WaterIcons.registerFlow(map);
        }
        return original.call(register, name);
    }
}
