package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * No Miss Delay module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class NoMissDelay extends Module {
    public NoMissDelay() {
        super("No Miss Delay", ModuleCategory.COMBAT);
    }
}
