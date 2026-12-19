package de.grizzly.tools;

import cpw.mods.fml.client.registry.ClientRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.InputEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.item.ItemStack;
import org.lwjgl.input.Keyboard;

@SideOnly(Side.CLIENT)
public class ClientEvents {
    public static final KeyBinding KEY = new KeyBinding("Größe einstellen", Keyboard.KEY_K, "Variable Tools");

    public static void init() {
        ClientRegistry.registerKeyBinding(KEY);
        FMLCommonHandler.instance().bus().register(new ClientEvents());
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent e) {
        Minecraft mc = Minecraft.getMinecraft();
        if (KEY.isPressed() && mc.currentScreen == null && mc.thePlayer != null) {
            ItemStack s = mc.thePlayer.getCurrentEquippedItem();
            if (s != null && s.getItem() instanceof IAreaTool) {
                mc.displayGuiScreen(new GuiAreaSize(AreaHelper.getSize(s)));
            }
        }
    }
}
