package com.altlook;

import net.minecraft.client.*;

public final class Altlook {
    public static final String MOD_ID = "altlook";
    public static KeyMapping MY_KEY;
    public static boolean enabled;
    public static double cameraPitch;
    public static double cameraYaw;
    public static boolean bendNeckBack;
    public static long lastFrameTime = 0L;

    public static void init() {
        KeyInputHandler.register();
    }

    public static boolean updateAndShouldOverride(float targetYaw, float targetPitch) {
        if (enabled) {
            lastFrameTime = System.nanoTime();
            return true;
        }
        if (!bendNeckBack) return false;

        long now = System.nanoTime();
        double deltaSeconds = Math.min((now - lastFrameTime) / 1_000_000_000.0, 0.1);
        lastFrameTime = now;

        double speed = 18.0;
        double factor = 1.0 - Math.exp(-speed * deltaSeconds);

        double yawDiff = net.minecraft.util.Mth.wrapDegrees(targetYaw - cameraYaw);
        double pitchDiff = targetPitch - cameraPitch;

        cameraYaw += yawDiff * factor;
        cameraPitch += pitchDiff * factor;

        if (Math.abs(yawDiff) < 0.05 && Math.abs(pitchDiff) < 0.05) {
            bendNeckBack = false;
            return false;
        }

        return true;
    }
}
