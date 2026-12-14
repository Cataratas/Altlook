package com.altlook.mixins;

import net.minecraft.client.Camera;
import org.joml.Quaternionf;
import com.altlook.Altlook;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = Camera.class, priority=9999)
public class CameraMixin {
    @Shadow private float xRot;
    @Shadow private float yRot;
    @Final @Shadow private Quaternionf rotation;

    @Inject(method = "alignWithEntity", at = @At("TAIL"), remap = false)
    private void altlookSetup(CallbackInfo ci) {
        if (!Altlook.updateAndShouldOverride(this.yRot, this.xRot)) return;

        this.yRot = (float) Altlook.cameraYaw;
        this.xRot = (float) Altlook.cameraPitch;
        this.rotation.rotationYXZ((float)Math.PI - this.yRot * ((float)Math.PI / 180F), -this.xRot * ((float)Math.PI / 180F), 0.0F);
    }
}
