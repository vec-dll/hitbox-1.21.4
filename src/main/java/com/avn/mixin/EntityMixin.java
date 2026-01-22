package com.avn.mixin;

import com.avn.ChunkReloadFixfabric;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "getDimensions", at = @At("RETURN"), cancellable = true)
    private void modify(EntityPose pose, CallbackInfoReturnable<EntityDimensions> cir) {

        Entity self = (Entity)(Object)this;

        if (!(self instanceof PlayerEntity)) {
            return;
        }

        EntityDimensions original = cir.getReturnValue();

        EntityDimensions scaled = EntityDimensions.changing(
                original.width() * ChunkReloadFixfabric.SCALE,
                original.height() * ChunkReloadFixfabric.SCALE
        );

        cir.setReturnValue(scaled);
    }
}
