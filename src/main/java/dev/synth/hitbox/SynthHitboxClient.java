package dev.synth.hitbox;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.platform.InputConstants;

public final class SynthHitboxClient implements ClientModInitializer {
    public static final String MOD_ID = "synth_hitbox";
    public static SynthConfig CONFIG;
    private static KeyMapping openMenuKey;

    @Override
    public void onInitializeClient() {
        CONFIG = SynthConfig.load();
        openMenuKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.synth_hitbox.open_menu",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_H,
                KeyMapping.Category.MISC
        ));
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.consumeClick()) {
                client.gui.setScreen(new SynthMenuScreen(Component.literal("Synth Hitbox")));
            }
        });
        LOGGER.info("Synth Hitbox initialized. Press H to open settings.");
    }

    public static final org.slf4j.Logger LOGGER =
            org.slf4j.LoggerFactory.getLogger(MOD_ID);
}
