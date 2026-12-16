package ml.mypals.exit.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "com.mojang.renderpearl.frontend.FrontendGpuDevice")
public class StrictValidationMixin {
	@ModifyExpressionValue(method = "<init>", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/api/device/GpuDebugOptions;strictValidation()Z"))
	private boolean emergency_exit$disableStrictValidation(boolean original) {
		return false;
	}
}
