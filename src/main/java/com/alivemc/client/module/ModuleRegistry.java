package com.alivemc.client.module;

import com.alivemc.client.module.impl.combat.*;
import com.alivemc.client.module.impl.crystal.*;
import com.alivemc.client.module.impl.mace.*;
import com.alivemc.client.module.impl.player.*;
import com.alivemc.client.module.impl.render.*;
import com.alivemc.client.module.impl.misc.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleRegistry {
    private static final List<Module> MODULES = new ArrayList<>();
    private ModuleRegistry() {}

    public static void registerDefaults() {
        if (!MODULES.isEmpty()) return;
        Collections.addAll(MODULES,
            new Aimbot(), new AutoClicker(), new BridgeAssist(), new Hitboxes(),
            new NoJumpDelay(), new NoMissDelay(), new SwapHit(), new Triggerbot(),
            new WTap(), new Hitflick(), new SilentAim(),
            new AnchorMacro(), new AutoCrystal(), new AutoHitCrystal(), new AutoTotem(),
            new BreachSwap(), new DoubleAnchor(), new SafeAnchor(), new CrystalOptimizer(), new AutoDrain(),
            new AutoMace(), new AutoPearlCatch(), new InstantLunge(), new Ebounce(),
            new ElytraWindCharge(), new WindChargeMacro(), new AutoCart(),
            new AutoJumpReset(), new FakeLag(), new FastXP(), new PearlMacro(), new PotMacro(),
            new AutoPot(), new AutoShieldBreak(), new AutoTool(), new FastPlace(), new Sprint(),
            new ESP(), new HitEffect(), new HUD(), new Themes(), new Optimization(),
            new AntiBot(), new AntiAction(), new Configs(), new Socials(), new SelfDestruct()
        );
    }

    public static List<Module> getModules() { return Collections.unmodifiableList(MODULES); }
    public static List<Module> getModules(ModuleCategory category) {
        return MODULES.stream().filter(m -> m.getCategory() == category).toList();
    }
    public static Module getByName(String name) {
        return MODULES.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}