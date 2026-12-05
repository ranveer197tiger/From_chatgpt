package com.alivemc.client.gui;

import com.alivemc.client.module.Module;
import com.alivemc.client.module.ModuleCategory;
import com.alivemc.client.module.ModuleRegistry;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int ROW_HEIGHT = 25;
    private static final int LIST_TOP = 78;
    private ModuleCategory selectedCategory = ModuleCategory.COMBAT;
    private int scroll;

    public ClickGuiScreen() {
        super(Text.literal("Alive Client"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xD9101018);
        int panelWidth = Math.min(560, width - 32);
        int left = (width - panelWidth) / 2;

        context.fill(left, 18, left + panelWidth, height - 18, 0xFF171421);
        context.fill(left, 18, left + panelWidth, 48, 0xFF5424A8);
        context.drawTextWithShadow(textRenderer, Text.literal("ALIVE CLIENT"), left + 14, 29, 0xFFFFFFFF);
        context.drawTextWithShadow(textRenderer, Text.literal("RIGHT SHIFT  •  CLOSE"), left + panelWidth - 150, 29, 0xFFE4D7FF);

        int tabWidth = panelWidth / ModuleCategory.values().length;
        for (int i = 0; i < ModuleCategory.values().length; i++) {
            ModuleCategory category = ModuleCategory.values()[i];
            int x = left + i * tabWidth;
            int color = category == selectedCategory ? 0xFF6332B8 : 0xFF292333;
            context.fill(x + 3, 55, x + tabWidth - 3, 73, color);
            context.drawCenteredTextWithShadow(textRenderer,
                    Text.literal(category.name()), x + tabWidth / 2, 60, 0xFFFFFFFF);
        }

        List<Module> modules = ModuleRegistry.getModules(selectedCategory);
        int visibleRows = Math.max(0, (height - LIST_TOP - 34) / ROW_HEIGHT);
        int maxScroll = Math.max(0, modules.size() - visibleRows);
        scroll = Math.max(0, Math.min(scroll, maxScroll));

        for (int i = scroll; i < Math.min(modules.size(), scroll + visibleRows); i++) {
            Module module = modules.get(i);
            int y = LIST_TOP + (i - scroll) * ROW_HEIGHT;
            boolean hovered = mouseX >= left + 12 && mouseX <= left + panelWidth - 12
                    && mouseY >= y && mouseY < y + ROW_HEIGHT - 2;
            context.fill(left + 12, y, left + panelWidth - 12, y + ROW_HEIGHT - 2,
                    hovered ? 0xFF383044 : 0xFF24202D);
            context.drawTextWithShadow(textRenderer, Text.literal(module.getName()),
                    left + 22, y + 7, 0xFFFFFFFF);
            String state = module.isEnabled() ? "ON" : "OFF";
            int stateColor = module.isEnabled() ? 0xFFB78AFF : 0xFFAAA5B2;
            context.drawTextWithShadow(textRenderer, Text.literal(state),
                    left + panelWidth - 48, y + 7, stateColor);
        }

        context.drawTextWithShadow(textRenderer,
                Text.literal("Click a module to toggle it  •  " + modules.size() + " modules"),
                left + 14, height - 31, 0xFFBDB5CA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return super.mouseClicked(click, doubled);
        }

        double mouseX = click.x();
        double mouseY = click.y();
        int panelWidth = Math.min(560, width - 32);
        int left = (width - panelWidth) / 2;
        int tabWidth = panelWidth / ModuleCategory.values().length;

        if (mouseY >= 55 && mouseY < 74 && mouseX >= left && mouseX < left + panelWidth) {
            int index = (int) ((mouseX - left) / tabWidth);
            if (index >= 0 && index < ModuleCategory.values().length) {
                selectedCategory = ModuleCategory.values()[index];
                scroll = 0;
                return true;
            }
        }

        if (mouseY >= LIST_TOP && mouseX >= left + 12 && mouseX <= left + panelWidth - 12) {
            int row = (int) ((mouseY - LIST_TOP) / ROW_HEIGHT) + scroll;
            List<Module> modules = ModuleRegistry.getModules(selectedCategory);
            if (row >= 0 && row < modules.size()) {
                modules.get(row).toggle();
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        List<Module> modules = ModuleRegistry.getModules(selectedCategory);
        int visibleRows = Math.max(0, (height - LIST_TOP - 34) / ROW_HEIGHT);
        int maxScroll = Math.max(0, modules.size() - visibleRows);
        scroll = Math.max(0, Math.min(maxScroll, scroll - (int) Math.signum(verticalAmount) * 2));
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
