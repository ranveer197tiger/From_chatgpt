package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Silent Aim module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class SilentAim extends Module {
    public SilentAim() {
        super("Silent Aim", ModuleCategory.COMBAT);
    }
}
