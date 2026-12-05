package com.alivemc.client.module.impl.player;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/** Fake Lag module; feature implementation is isolated here. */
public final class FakeLag extends Module {
    public FakeLag() {
        super("Fake Lag", ModuleCategory.PLAYER);
    }
}
