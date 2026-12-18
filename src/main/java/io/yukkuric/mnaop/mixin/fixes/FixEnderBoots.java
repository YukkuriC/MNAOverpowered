package io.yukkuric.mnaop.mixin.fixes;

import com.mna.items.relic.EnderBoots;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderBoots.class)
public class FixEnderBoots {
    @Inject(method = "getGravity", at = @At("HEAD"), cancellable = true, remap = false)
    private static void bypassFakePlayers(Entity entity, CallbackInfoReturnable<Direction> cir) {
        if (entity != null && entity.tickCount < 3) cir.setReturnValue(Direction.DOWN);
    }
}
