package de.grizzly.tools;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;

public class PacketSetSize implements IMessage {
    public int x, y, z;

    public PacketSetSize() {}
    public PacketSetSize(int x, int y, int z) { this.x = x; this.y = y; this.z = z; }

    @Override public void fromBytes(ByteBuf b) { x = b.readInt(); y = b.readInt(); z = b.readInt(); }
    @Override public void toBytes(ByteBuf b) { b.writeInt(x); b.writeInt(y); b.writeInt(z); }

    public static class Handler implements IMessageHandler<PacketSetSize, IMessage> {
        @Override
        public IMessage onMessage(PacketSetSize m, MessageContext ctx) {
            EntityPlayerMP p = ctx.getServerHandler().playerEntity;
            ItemStack s = p.getCurrentEquippedItem();
            if (s != null && s.getItem() instanceof IAreaTool) {
                AreaHelper.setSize(s, AreaHelper.clamp(m.x), AreaHelper.clamp(m.y), AreaHelper.clamp(m.z));
            }
            return null;
        }
    }
}
