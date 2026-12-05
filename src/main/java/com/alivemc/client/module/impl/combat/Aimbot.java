package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Aimbot module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class Aimbot extends Module {
    public Aimbot() {
        super("Aimbot", ModuleCategory.COMBAT);
    }
}
