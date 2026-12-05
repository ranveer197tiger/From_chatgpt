package com.alivemc.client.module.impl.crystal;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Auto Hit Crystal module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class AutoHitCrystal extends Module {
    public AutoHitCrystal() {
        super("Auto Hit Crystal", ModuleCategory.CRYSTAL);
    }
}
