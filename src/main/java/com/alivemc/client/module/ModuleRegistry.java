package com.alivemc.client.module;

import com.alivemc.client.module.impl.player.Sprint;
import com.alivemc.client.module.impl.render.InfoHud;
import com.alivemc.client.module.impl.misc.ReducedParticles;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Only modules with implemented behaviour are registered. */
public final class ModuleRegistry {
    private static final List<Module> MODULES = new ArrayList<>();
    private ModuleRegistry() {}

    public static void registerDefaults() {
        if (!MODULES.isEmpty()) return;
        MODULES.add(new Sprint());
        MODULES.add(new InfoHud());
        MODULES.add(new ReducedParticles());
    }

    public static List<Module> getModules() { return Collections.unmodifiableList(MODULES); }
    public static List<Module> getModules(ModuleCategory category) {
        return MODULES.stream().filter(module -> module.getCategory() == category).toList();
    }
    public static Module getByName(String name) {
        return MODULES.stream().filter(module -> module.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
