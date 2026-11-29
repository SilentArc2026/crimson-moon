package name.crimsonmoon.mixin;

import name.crimsonmoon.item.custom.CustomSaddleHolder;
import net.minecraft.client.render.entity.ZombieHorseEntityRenderer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ZombieHorseEntityRenderer.class)
public abstract class ZombieHorseEntityRendererMixin {

    @Unique
    private static final Identifier SKELETON_ACIDIC_SADDLE =
            new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_skeleton.png");
    @Unique
    private static final Identifier ZOMBIE_ACIDIC_SADDLE =
            new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/horse_zombie.png");

    @Inject(
            method = "getTexture(Lnet/minecraft/entity/passive/AbstractHorseEntity;)Lnet/minecraft/util/Identifier;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void crimsonMoon$useCustomUndeadHorseTexture(AbstractHorseEntity entity, CallbackInfoReturnable<Identifier> cir) {
        if (entity instanceof CustomSaddleHolder holder && holder.crimson_moon$hasAcidicSaddle()) {
            if (entity.getType() == EntityType.SKELETON_HORSE) {
                cir.setReturnValue(SKELETON_ACIDIC_SADDLE);
            } else if (entity.getType() == EntityType.ZOMBIE_HORSE) {
                cir.setReturnValue(ZOMBIE_ACIDIC_SADDLE);
            }
        }
    }
}
