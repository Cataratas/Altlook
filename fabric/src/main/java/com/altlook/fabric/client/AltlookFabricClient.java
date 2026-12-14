package com.altlook.fabric.client;

import com.altlook.Altlook;
import com.altlook.fabric.AltlookFabric;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.Camera;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;


public final class AltlookFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Altlook.MY_KEY = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.altlook.key",
                GLFW.GLFW_KEY_LEFT_ALT,
                AltlookFabric.MY_CATEGORY
        ));
    }
}
