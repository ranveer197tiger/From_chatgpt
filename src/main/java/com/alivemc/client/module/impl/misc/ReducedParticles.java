package com.alivemc.client.module.impl.misc;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticlesMode;

public final class ReducedParticles extends Module {
    private ParticlesMode previousMode;

    public ReducedParticles() {
        super("Reduced Particles", ModuleCategory.MISC);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null) {
            previousMode = client.options.getParticles().getValue();
            client.options.getParticles().setValue(ParticlesMode.MINIMAL);
        }
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && previousMode != null) {
            client.options.getParticles().setValue(previousMode);
            previousMode = null;
        }
    }
}
