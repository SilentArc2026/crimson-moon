package name.crimsonmoon.mixin;

import com.google.common.collect.Maps;
import name.crimsonmoon.item.custom.CustomSaddleHolder;
import net.minecraft.client.render.entity.HorseEntityRenderer;
import net.minecraft.entity.passive.HorseColor;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(HorseEntityRenderer.class)
public abstract class HorseEntityRendererMixin {

    @Unique
    private static final Map<HorseColor, Identifier> ACIDIC_SADDLE_TEXTURES = Util.make(Maps.newEnumMap(HorseColor.class), map -> {
        map.put(HorseColor.WHITE, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_white.png"));
        map.put(HorseColor.CREAMY, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_creamy.png"));
        map.put(HorseColor.CHESTNUT, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_chestnut.png"));
        map.put(HorseColor.BROWN, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_brown.png"));
        map.put(HorseColor.BLACK, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_black.png"));
        map.put(HorseColor.GRAY, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_gray.png"));
        map.put(HorseColor.DARK_BROWN, new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_darkbrown.png"));
    });

    @Inject(
            method = "getTexture(Lnet/minecraft/entity/passive/HorseEntity;)Lnet/minecraft/util/Identifier;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void crimsonMoon$useCustomSaddleHorseTexture(HorseEntity entity, CallbackInfoReturnable<Identifier> cir) {
        if (entity instanceof CustomSaddleHolder holder && holder.crimson_moon$hasAcidicSaddle()) {
            cir.setReturnValue(ACIDIC_SADDLE_TEXTURES.get(entity.getVariant()));
        }
    }
}
