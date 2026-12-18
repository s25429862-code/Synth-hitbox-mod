package dev.synth.hitbox;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SynthHitboxClient implements ClientModInitializer {
    public static final String MOD_ID = "synth_hitbox";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Synth Hitbox client initialized.");
        SynthConfig.load();
    }
}
