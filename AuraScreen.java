package vn.auraclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.Locale;

public final class AuraScreen extends Screen {
    private String search = "";
    private Module.Category category = Module.Category.COMBAT;
    private int scroll = 0;

    public AuraScreen() { super(Component.literal("AuraClient")); }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_LEFT_ALT) {
            onClose(); return true;
        }
        if (keyCode == GLFW.GLFW_KEY_BACKSPACE && !search.isEmpty()) {
            search = search.substring(0, search.length() - 1); scroll = 0; return true;
        }
        if (keyCode == GLFW.GLFW_KEY_UP) { scroll = Math.max(0, scroll - 1); return true; }
        if (keyCode == GLFW.GLFW_KEY_DOWN) { scroll++; return true; }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(char chr, int modifiers) {
        if (!Character.isISOControl(chr)) { search += chr; scroll = 0; return true; }
        return super.charTyped(chr, modifiers);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        renderBackground(g, mouseX, mouseY, delta);
        int panelW = Math.min(850, width - 28), panelH = Math.min(520, height - 28);
        int left = (width - panelW) / 2, top = (height - panelH) / 2;
        g.fill(left, top, left + panelW, top + panelH, 0xF010101B);
        g.fill(left, top, left + panelW, top + 4, 0xFF9D5CFF);
        g.drawString(font, "AURA CLIENT  /  MODULE CENTER", left + 18, top + 15, 0xFFE8D9FF, false);
        g.drawString(font, "LEFT ALT  •  ESC TO CLOSE", left + panelW - 190, top + 15, 0xFF9E91B8, false);
        g.fill(left + 16, top + 38, left + panelW - 16, top + 62, 0xFF242333);
        g.drawString(font, "Search modules: " + search, left + 24, top + 46, 0xFFBDB5D0, false);

        int sideX = left + 16, sideY = top + 76;
        for (Module.Category c : Module.Category.values()) {
            int color = c == category ? 0xFF8750E8 : 0xFF242333;
            g.fill(sideX, sideY, sideX + 166, sideY + 29, color);
            g.drawString(font, c.name().replace('_', ' '), sideX + 10, sideY + 10, 0xFFF4EEFF, false);
            sideY += 35;
        }
        int contentX = left + 198, contentRight = left + panelW - 16;
        g.drawString(font, category.name().replace('_', ' ') + "  /  MODULES", contentX, top + 78, 0xFFBFA5FF, false);
        g.drawString(font, "Click a row to toggle • type to filter • ↑ ↓ to scroll",
            contentX, top + 94, 0xFFAAA2B8, false);

        int rowY = top + 118, shown = 0;
        String needle = search.toLowerCase(Locale.ROOT);
        for (Module m : AuraClient.MODULES) {
            if (m.category != category || !m.name.toLowerCase(Locale.ROOT).contains(needle)) continue;
            if (shown++ < scroll) continue;
            if (rowY > top + panelH - 20) break;
            g.fill(contentX, rowY, contentRight, rowY + 27, m.enabled ? 0xFF49306F : 0xFF211F2C);
            g.drawString(font, m.name, contentX + 10, rowY + 5, 0xFFF2ECFF, false);
            g.drawString(font, m.enabled ? "ON" : "OFF", contentRight - 42, rowY + 5,
                m.enabled ? 0xFFCDAAFF : 0xFF898397, false);
            rowY += 31;
        }
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int panelW = Math.min(850, width - 28), panelH = Math.min(520, height - 28);
        int left = (width - panelW) / 2, top = (height - panelH) / 2;
        int sideX = left + 16, sideY = top + 76;
        for (Module.Category c : Module.Category.values()) {
            if (mouseX >= sideX && mouseX <= sideX + 166 && mouseY >= sideY && mouseY <= sideY + 29) {
                category = c; scroll = 0; return true;
            }
            sideY += 35;
        }
        int contentX = left + 198, contentRight = left + panelW - 16;
        int rowY = top + 118, shown = 0;
        String needle = search.toLowerCase(Locale.ROOT);
        for (Module m : AuraClient.MODULES) {
            if (m.category != category || !m.name.toLowerCase(Locale.ROOT).contains(needle)) continue;
            if (shown++ < scroll) continue;
            if (rowY > top + panelH - 20) break;
            if (mouseX >= contentX && mouseX <= contentRight && mouseY >= rowY && mouseY <= rowY + 27) {
                m.enabled = !m.enabled; return true;
            }
            rowY += 31;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
