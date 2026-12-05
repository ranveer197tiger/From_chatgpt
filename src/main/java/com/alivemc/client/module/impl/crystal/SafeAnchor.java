package com.alivemc.client.module.impl.crystal;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Safe Anchor module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class SafeAnchor extends Module {
    public SafeAnchor() {
        super("Safe Anchor", ModuleCategory.CRYSTAL);
    }
}
