package de.grizzly.tools;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;

public class CommandAreaSize extends CommandBase {
    public String getCommandName() { return "areasize"; }
    public String getCommandUsage(ICommandSender s) { return "/areasize <x> <y> <z>"; }
    public int getRequiredPermissionLevel() { return 0; }

    public void processCommand(ICommandSender sender, String[] a) {
        if (a.length != 3) throw new WrongUsageException(getCommandUsage(sender));
        EntityPlayer p = getCommandSenderAsPlayer(sender);
        ItemStack stack = p.getCurrentEquippedItem();
        if (stack == null || !(stack.getItem() instanceof IAreaTool)) {
            sender.addChatMessage(new ChatComponentText("Du musst ein Area-Werkzeug in der Hand halten!"));
            return;
        }
        int x = parseIntBounded(sender, a[0], 1, AreaHelper.MAX);
        int y = parseIntBounded(sender, a[1], 1, AreaHelper.MAX);
        int z = parseIntBounded(sender, a[2], 1, AreaHelper.MAX);
        AreaHelper.setSize(stack, x, y, z);
        sender.addChatMessage(new ChatComponentText("Größe: " + x + "x" + y + "x" + z));
    }
}
