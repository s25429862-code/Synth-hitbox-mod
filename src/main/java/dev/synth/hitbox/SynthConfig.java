package dev.synth.hitbox;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class SynthConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("synth-hitbox.json");

    public boolean playerHitboxes = false;
    public double hitboxWidth = 0.6;
    public double hitboxHeight = 1.8;
    public boolean searchBlocks = false;
    public int searchRadius = 32;

    public boolean fullBright = true;
    public boolean lowShield = true;
    public boolean lowFire = true;
    public boolean cleanWater = true;
    public boolean cleanLava = true;
    public boolean noPumpkinOverlay = true;
    public boolean noBlockBreakParticles = true;

    public boolean smallerGoldenApples = true;
    public boolean smallerEnderPearls = true;
    public boolean smallerWindCharges = true;
    public boolean smallerTotemEffects = true;
    public double globalItemScale = 0.70;
    public double goldenAppleScale = 0.70;
    public double enderPearlScale = 0.70;
    public double windChargeScale = 0.70;
    public double totemEffectScale = 0.70;

    public static SynthConfig load() {
        try {
            if (Files.exists(FILE)) {
                SynthConfig loaded = GSON.fromJson(Files.readString(FILE), SynthConfig.class);
                if (loaded != null) return loaded;
            }
        } catch (Exception e) {
            SynthHitboxClient.LOGGER.error("Could not load Synth Hitbox config", e);
        }
        SynthConfig config = new SynthConfig();
        config.save();
        return config;
    }

    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException e) {
            SynthHitboxClient.LOGGER.error("Could not save Synth Hitbox config", e);
        }
    }
}
