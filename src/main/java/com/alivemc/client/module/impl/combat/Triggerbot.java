package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Triggerbot module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class Triggerbot extends Module {
    public Triggerbot() {
        super("Triggerbot", ModuleCategory.COMBAT);
    }
}
