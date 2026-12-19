package de.grizzly.tools;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT)
public class GuiAreaSize extends GuiScreen {
    private final GuiTextField[] f = new GuiTextField[3];
    private final int[] start;

    public GuiAreaSize(int[] start) { this.start = start; }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        int cx = width / 2, cy = height / 2;
        for (int i = 0; i < 3; i++) {
            f[i] = new GuiTextField(fontRendererObj, cx - 65 + i * 45, cy - 10, 40, 20);
            f[i].setMaxStringLength(2);
            f[i].setText(String.valueOf(start[i]));
        }
        f[0].setFocused(true);
        buttonList.clear();
        buttonList.add(new GuiButton(0, cx - 60, cy + 20, 120, 20, "Übernehmen"));
    }

    @Override
    public void onGuiClosed() { Keyboard.enableRepeatEvents(false); }

    @Override
    public void updateScreen() { for (GuiTextField t : f) t.updateCursorCounter(); }

    @Override
    protected void keyTyped(char c, int key) {
        if (key == Keyboard.KEY_ESCAPE) { mc.displayGuiScreen(null); return; }
        if (key == Keyboard.KEY_RETURN) { apply(); return; }
        if (key == Keyboard.KEY_TAB) {
            for (int i = 0; i < 3; i++) {
                if (f[i].isFocused()) {
                    f[i].setFocused(false);
                    f[(i + 1) % 3].setFocused(true);
                    break;
                }
            }
            return;
        }
        boolean ok = Character.isDigit(c) || key == Keyboard.KEY_BACK || key == Keyboard.KEY_DELETE
                || key == Keyboard.KEY_LEFT || key == Keyboard.KEY_RIGHT
                || key == Keyboard.KEY_HOME || key == Keyboard.KEY_END;
        if (ok) for (GuiTextField t : f) t.textboxKeyTyped(c, key);
    }

    @Override
    protected void mouseClicked(int mx, int my, int btn) {
        super.mouseClicked(mx, my, btn);
        for (GuiTextField t : f) t.mouseClicked(mx, my, btn);
    }

    @Override
    protected void actionPerformed(GuiButton b) { if (b.id == 0) apply(); }

    private void apply() {
        int[] v = new int[3];
        for (int i = 0; i < 3; i++) {
            try { v[i] = Integer.parseInt(f[i].getText().trim()); }
            catch (NumberFormatException e) { v[i] = 1; }
            v[i] = AreaHelper.clamp(v[i]);
        }
        VariableTools.NET.sendToServer(new PacketSetSize(v[0], v[1], v[2]));
        mc.displayGuiScreen(null);
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawDefaultBackground();
        int cx = width / 2, cy = height / 2;
        drawCenteredString(fontRendererObj, "Größe einstellen (1 bis 15)", cx, cy - 40, 0xFFFFFF);
        String[] names = {"X", "Y", "Z"};
        for (int i = 0; i < 3; i++) {
            drawCenteredString(fontRendererObj, names[i], cx - 45 + i * 45, cy - 22, 0xAAAAAA);
            f[i].drawTextBox();
        }
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
