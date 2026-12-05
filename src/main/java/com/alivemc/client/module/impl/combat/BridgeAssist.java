package com.alivemc.client.module.impl.combat;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/**
 * Bridge Assist module.
 * Feature logic is intentionally isolated in this class for incremental implementation.
 */
public final class BridgeAssist extends Module {
    public BridgeAssist() {
        super("Bridge Assist", ModuleCategory.COMBAT);
    }
}
