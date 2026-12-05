package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Auto Clicker module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class AutoClicker extends Module {
    public AutoClicker() {
        super("Auto Clicker", ModuleCategory.COMBAT);
    }
}
