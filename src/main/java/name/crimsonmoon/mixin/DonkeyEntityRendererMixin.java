package name.crimsonmoon.mixin;

import name.crimsonmoon.item.custom.CustomSaddleHolder;
import net.minecraft.client.render.entity.DonkeyEntityRenderer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.AbstractDonkeyEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DonkeyEntityRenderer.class)
public abstract class DonkeyEntityRendererMixin<T extends AbstractDonkeyEntity> {

    @Unique
    private static final Identifier DONKEY_ACIDIC_SADDLE =
            new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/donkey.png");
    @Unique
    private static final Identifier MULE_ACIDIC_SADDLE =
            new Identifier("crimson-moon", "textures/entity/horse/acidic_saddle/mule.png");

    @Inject(
            method = "getTexture(Lnet/minecraft/entity/passive/AbstractDonkeyEntity;)Lnet/minecraft/util/Identifier;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void crimsonMoon$useCustomDonkeyOrMuleTexture(T entity, CallbackInfoReturnable<Identifier> cir) {
        if (entity instanceof CustomSaddleHolder holder && holder.crimson_moon$hasAcidicSaddle()) {
            if (entity.getType() == EntityType.DONKEY) {
                cir.setReturnValue(DONKEY_ACIDIC_SADDLE);
            } else if (entity.getType() == EntityType.MULE) {
                cir.setReturnValue(MULE_ACIDIC_SADDLE);
            }
        }
    }
}
