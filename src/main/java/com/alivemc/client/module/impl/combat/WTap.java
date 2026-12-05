package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * WTap module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class WTap extends Module {
    public WTap() {
        super("WTap", ModuleCategory.COMBAT);
    }
}
