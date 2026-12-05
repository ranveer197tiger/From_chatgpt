package com.alivemc.client.module.impl.render;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;
import com.alivemc.client.module.ModuleRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class InfoHud extends Module {
    public InfoHud() {
        super("Info HUD", ModuleCategory.RENDER);
    }

    public static void registerHud() {
        HudElementRegistry.addLast(Identifier.of("aliveclient", "info_hud"), (context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            Module module = ModuleRegistry.getByName("Info HUD");
            if (module == null || !module.isEnabled() || client.player == null || client.world == null
                    || client.options.hudHidden) return;

            String fps = "ALIVE CLIENT  |  " + client.getCurrentFps() + " FPS";
            String coords = String.format(java.util.Locale.ROOT, "XYZ  %.1f  %.1f  %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ());
            int width = Math.max(client.textRenderer.getWidth(fps), client.textRenderer.getWidth(coords));
            context.fill(6, 6, width + 20, 34, 0xB8171421);
            context.fill(6, 6, 8, 34, 0xFF8B5CF6);
            context.drawTextWithShadow(client.textRenderer, Text.literal(fps), 13, 10, 0xFFE9D5FF);
            context.drawTextWithShadow(client.textRenderer, Text.literal(coords), 13, 21, 0xFFFFFFFF);
        });
    }
}
