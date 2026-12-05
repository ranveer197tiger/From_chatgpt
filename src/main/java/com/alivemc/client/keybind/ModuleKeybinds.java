package com.alivemc.client.keybind;

import com.alivemc.client.config.ClientConfig;
import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleRegistry;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.LinkedHashMap;
import java.util.Map;

/** Real per-module key mappings, visible in Options > Controls. */
public final class ModuleKeybinds {
    private static final Map<Module, KeyBinding> BINDINGS = new LinkedHashMap<>();
    private static final KeyBinding.Category CATEGORY =
            KeyBinding.Category.create(Identifier.of("aliveclient", "modules"));
    private static Module waitingFor;

    private ModuleKeybinds() {}

    public static void register() {
        for (Module module : ModuleRegistry.getModules()) {
            String id = module.getName().toLowerCase().replaceAll("[^a-z0-9]+", "_");
            KeyBinding binding = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                    "key.aliveclient.module." + id,
                    InputUtil.Type.KEYSYM,
                    GLFW.GLFW_KEY_UNKNOWN,
                    CATEGORY
            ));
            int savedCode = ClientConfig.getKeyCode(module.getName());
            if (savedCode >= 0) binding.setBoundKey(InputUtil.Type.KEYSYM.createFromCode(savedCode));
            BINDINGS.put(module, binding);
        }
    }

    public static void tick() {
        for (Map.Entry<Module, KeyBinding> entry : BINDINGS.entrySet()) {
            while (entry.getValue().wasPressed()) {
                entry.getKey().toggle();
                ClientConfig.save();
            }
        }
    }

    public static KeyBinding get(Module module) { return BINDINGS.get(module); }
    public static void beginListening(Module module) { waitingFor = module; }
    public static boolean isListening() { return waitingFor != null; }
    public static Module getWaitingFor() { return waitingFor; }

    public static void finishListening(int keyCode) {
        if (waitingFor == null) return;
        Module target = waitingFor;
        waitingFor = null;
        setKey(target, keyCode);
    }

    public static void setKey(Module module, int keyCode) {
        KeyBinding binding = BINDINGS.get(module);
        if (binding == null) return;
        binding.setBoundKey(keyCode < 0 ? InputUtil.UNKNOWN_KEY
                : InputUtil.Type.KEYSYM.createFromCode(keyCode));
        ClientConfig.setKeyCode(module.getName(), keyCode);
    }

    public static String getKeyLabel(Module module) {
        KeyBinding binding = BINDINGS.get(module);
        return binding == null ? "UNBOUND"
                : Text.translatable(binding.getBoundKeyTranslationKey()).getString();
    }
}
