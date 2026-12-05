package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Swap Hit module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class SwapHit extends Module {
    public SwapHit() {
        super("Swap Hit", ModuleCategory.COMBAT);
    }
}
