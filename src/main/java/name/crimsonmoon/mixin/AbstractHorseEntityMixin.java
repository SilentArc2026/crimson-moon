package name.crimsonmoon.mixin;

import name.crimsonmoon.item.ModItems;
import name.crimsonmoon.item.custom.CustomSaddleHolder;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractHorseEntity.class)
public abstract class AbstractHorseEntityMixin extends AnimalEntity implements CustomSaddleHolder {

    @Shadow protected SimpleInventory items;

    @Shadow protected abstract void setHorseFlag(int bitmask, boolean flag);

    @Unique
    private static final TrackedData<Boolean> HAS_ACIDIC_SADDLE =
            DataTracker.registerData(AbstractHorseEntityMixin.class, TrackedDataHandlerRegistry.BOOLEAN);

    protected AbstractHorseEntityMixin(EntityType<? extends AnimalEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public boolean crimson_moon$hasAcidicSaddle() {
        return this.dataTracker.get(HAS_ACIDIC_SADDLE);
    }

    @Override
    public void crimson_moon$setAcidicSaddle(boolean value) {
        this.dataTracker.set(HAS_ACIDIC_SADDLE, value);
    }

    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void initAcidicSaddleTracker(CallbackInfo ci) {
        this.dataTracker.startTracking(HAS_ACIDIC_SADDLE, false);
    }

    @Inject(method = "updateSaddle", at = @At("TAIL"))
    private void updateAcidicSaddleFlag(CallbackInfo ci) {
        if (!this.getWorld().isClient) {
            ItemStack saddleStack = this.items.getStack(0);
            boolean hasCustom = saddleStack.isOf(ModItems.ACIDIC_SADDLE);
            this.crimson_moon$setAcidicSaddle(hasCustom);
            if (hasCustom) {
                // Bitmask 4 = AbstractHorseEntity.SADDLED_FLAG (enables riding & 3D saddle model)
                this.setHorseFlag(4, true);
            }
        }
    }

    @Inject(method = "saddle", at = @At("HEAD"), cancellable = true)
    private void equipCustomSaddleOnRightClick(SoundCategory sound, CallbackInfo ci) {
        if (this.crimson_moon$hasAcidicSaddle()) {
            this.items.setStack(0, new ItemStack(ModItems.ACIDIC_SADDLE));
            if (sound != null) {
                this.getWorld().playSoundFromEntity(null, this, SoundEvents.ENTITY_HORSE_SADDLE, sound, 0.5F, 1.0F);
            }
            ci.cancel();
        }
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void writeAcidicSaddleNbt(NbtCompound nbt, CallbackInfo ci) {
        nbt.putBoolean("HasAcidicSaddle", this.crimson_moon$hasAcidicSaddle());
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void readAcidicSaddleNbt(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("SaddleItem", 10)) {
            ItemStack saddleStack = ItemStack.fromNbt(nbt.getCompound("SaddleItem"));
            if (saddleStack.isOf(ModItems.ACIDIC_SADDLE)) {
                this.items.setStack(0, saddleStack);
                this.updateSaddle();
            }
        }
    }

    @Shadow protected abstract void updateSaddle();


}
