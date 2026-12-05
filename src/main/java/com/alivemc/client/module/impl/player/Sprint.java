package com.alivemc.client.module.impl.player;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;

/** Automatically keeps sprint enabled while the player can sprint. */
public final class Sprint extends Module {
    public Sprint() {
        super("Sprint", ModuleCategory.PLAYER);
    }

    @Override
    protected void onTick(MinecraftClient client) {
        if (client.player != null && client.player.isOnGround()
                && !client.player.isSneaking() && client.player.getHungerManager().getFoodLevel() > 6) {
            client.player.setSprinting(true);
        }
    }
}
