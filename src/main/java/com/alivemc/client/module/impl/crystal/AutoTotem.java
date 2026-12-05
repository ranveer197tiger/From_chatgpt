package com.alivemc.client.module.impl.crystal;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Auto Totem module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class AutoTotem extends Module {
    public AutoTotem() {
        super("Auto Totem", ModuleCategory.CRYSTAL);
    }
}
