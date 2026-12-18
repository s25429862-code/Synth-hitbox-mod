package dev.synth.hitbox;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SynthMenuScreen extends Screen {
    public SynthMenuScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        SynthConfig c = SynthHitboxClient.CONFIG;
        int colWidth = 190;
        int gap = 8;
        int left = this.width / 2 - colWidth - gap / 2;
        int right = this.width / 2 + gap / 2;
        int top = 42;
        int row = 25;

        addToggle("Player hitbox outlines", c.playerHitboxes, left, top, () -> c.playerHitboxes = !c.playerHitboxes);
        addToggle("Search blocks", c.searchBlocks, right, top, () -> c.searchBlocks = !c.searchBlocks);
        addToggle("Full Bright", c.fullBright, left, top + row, () -> c.fullBright = !c.fullBright);
        addToggle("Low Shield", c.lowShield, right, top + row, () -> c.lowShield = !c.lowShield);
        addToggle("Low Fire", c.lowFire, left, top + row * 2, () -> c.lowFire = !c.lowFire);
        addToggle("Clean Water", c.cleanWater, right, top + row * 2, () -> c.cleanWater = !c.cleanWater);
        addToggle("Clean Lava", c.cleanLava, left, top + row * 3, () -> c.cleanLava = !c.cleanLava);
        addToggle("No Pumpkin Overlay", c.noPumpkinOverlay, right, top + row * 3, () -> c.noPumpkinOverlay = !c.noPumpkinOverlay);
        addToggle("No Break Particles", c.noBlockBreakParticles, left, top + row * 4, () -> c.noBlockBreakParticles = !c.noBlockBreakParticles);
        addToggle("Smaller Golden Apples", c.smallerGoldenApples, right, top + row * 4, () -> c.smallerGoldenApples = !c.smallerGoldenApples);
        addToggle("Smaller Ender Pearls", c.smallerEnderPearls, left, top + row * 5, () -> c.smallerEnderPearls = !c.smallerEnderPearls);
        addToggle("Smaller Wind Charges", c.smallerWindCharges, right, top + row * 5, () -> c.smallerWindCharges = !c.smallerWindCharges);
        addToggle("Smaller Totem Effects", c.smallerTotemEffects, left, top + row * 6, () -> c.smallerTotemEffects = !c.smallerTotemEffects);

        addRenderableWidget(Button.builder(Component.literal("Save & close"), b -> {
            c.save();
            this.minecraft.gui.setScreen(null);
        }).bounds(this.width / 2 - 95, top + row * 7 + 8, 190, 20).build());
    }

    private void addToggle(String name, boolean enabled, int x, int y, Runnable toggle) {
        String label = name + ": " + (enabled ? "ON" : "OFF");
        addRenderableWidget(Button.builder(Component.literal(label), button -> {
            toggle.run();
            SynthHitboxClient.CONFIG.save();
            this.minecraft.gui.setScreen(new SynthMenuScreen(this.title));
        }).bounds(x, y, 190, 20).build());
    }
}
