package com.alivemc.client.module.impl.render;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;

/** HUD module; feature implementation is isolated here. */
public final class HUD extends Module {
    public HUD() {
        super("HUD", ModuleCategory.RENDER);
    }
}
