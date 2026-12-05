package com.alivemc.client.module.impl.crystal;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Auto Crystal module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class AutoCrystal extends Module {
    public AutoCrystal() {
        super("Auto Crystal", ModuleCategory.CRYSTAL);
    }
}
