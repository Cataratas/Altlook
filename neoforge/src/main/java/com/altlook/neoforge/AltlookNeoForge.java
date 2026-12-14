package com.altlook.neoforge;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;

import com.altlook.Altlook;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@Mod(Altlook.MOD_ID)
public final class AltlookNeoForge {
    public static final KeyMapping.Category MY_CATEGORY = new KeyMapping.Category(Identifier.parse(Altlook.MOD_ID));

    public AltlookNeoForge(IEventBus modEventBus) {
        Altlook.init();
        modEventBus.addListener(AltlookNeoForge::registerKeyMappings);

    }

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(MY_CATEGORY);

        Altlook.MY_KEY = new KeyMapping("key.altlook.key", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT, MY_CATEGORY);
        event.register(Altlook.MY_KEY);
    }
}
