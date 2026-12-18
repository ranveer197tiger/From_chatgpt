package com.aimbot;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Properties;

public final class AimBotClient implements ClientModInitializer {
    private static boolean enabled = false;
    private static double range = 32.0;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        loadConfig();
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.aim_bot.toggle", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_R,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                if (client.player != null) {
                    client.player.sendMessage(Text.literal("aim-bot: " + (enabled ? "ON" : "OFF")
                            + " | range: " + (int) range + " blocks"), true);
                }
            }
            if (!enabled || client.player == null || client.world == null) return;
            PlayerEntity target = findTarget(client);
            if (target != null) aimAt(client.player, target);
        });
    }

    private static PlayerEntity findTarget(MinecraftClient client) {
        PlayerEntity self = client.player;
        Vec3d eyes = self.getEyePos();
        Vec3d look = self.getRotationVec(1.0F).normalize();

        return client.world.getPlayers().stream()
                .filter(p -> p != self && p.isAlive() && !p.isSpectator())
                .filter(p -> self.squaredDistanceTo(p) <= range * range)
                .min(Comparator.comparingDouble(p -> angularDistance(look,
                        p.getPos().add(0, p.getHeight() * 0.90, 0).subtract(eyes))))
                .orElse(null);
    }

    private static double angularDistance(Vec3d look, Vec3d toward) {
        if (toward.lengthSquared() < 1.0E-8) return Double.MAX_VALUE;
        return 1.0 - MathHelper.clamp(look.dotProduct(toward.normalize()), -1.0, 1.0);
    }

    private static void aimAt(PlayerEntity player, PlayerEntity target) {
        Vec3d from = player.getEyePos();
        Vec3d to = target.getPos().add(0, target.getHeight() * 0.90, 0);
        Vec3d delta = to.subtract(from);
        double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
        float yaw = (float) (MathHelper.atan2(delta.z, delta.x) * (180.0 / Math.PI)) - 90.0F;
        float pitch = (float) (-(MathHelper.atan2(delta.y, horizontal) * (180.0 / Math.PI)));
        player.setYaw(yaw);
        player.setPitch(MathHelper.clamp(pitch, -90.0F, 90.0F));
    }

    private static void loadConfig() {
        Path file = MinecraftClient.getInstance().runDirectory.toPath()
                .resolve("config/aim-bot.properties");
        Properties properties = new Properties();
        try {
            Files.createDirectories(file.getParent());
            if (Files.exists(file)) {
                try (var in = Files.newInputStream(file)) { properties.load(in); }
                range = Double.parseDouble(properties.getProperty("range", "32"));
                range = MathHelper.clamp(range, 1.0, 256.0);
            } else {
                properties.setProperty("range", "32");
                try (var out = Files.newOutputStream(file)) {
                    properties.store(out, "aim-bot settings; range is in blocks (1-256)");
                }
            }
        } catch (IOException | NumberFormatException ignored) {
            range = 32.0;
        }
    }
}
