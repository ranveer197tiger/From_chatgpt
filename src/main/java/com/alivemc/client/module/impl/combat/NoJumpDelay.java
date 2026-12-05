package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * No Jump Delay module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class NoJumpDelay extends Module {
    public NoJumpDelay() {
        super("No Jump Delay", ModuleCategory.COMBAT);
    }
}
