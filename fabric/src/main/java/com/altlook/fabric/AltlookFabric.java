package com.altlook.fabric;

import com.altlook.Altlook;
import net.fabricmc.api.ModInitializer;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public final class AltlookFabric implements ModInitializer {
    public static KeyMapping.Category MY_CATEGORY;

    @Override
    public void onInitialize() {
        Altlook.init();
        MY_CATEGORY = KeyMapping.Category.register(Identifier.parse(Altlook.MOD_ID));
    }
}
