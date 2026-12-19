package de.grizzly.tools;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class AreaHelper {
    public static final int MAX = 15;
    private static boolean busy = false; // verhindert Endlosschleife

    public static int clamp(int v) {
        return Math.max(1, Math.min(MAX, v));
    }

    public static int[] getSize(ItemStack s) {
        NBTTagCompound t = s.getTagCompound();
        if (t == null || !t.hasKey("sx")) return new int[]{3, 3, 3};
        return new int[]{t.getInteger("sx"), t.getInteger("sy"), t.getInteger("sz")};
    }

    public static void setSize(ItemStack s, int x, int y, int z) {
        if (s.getTagCompound() == null) s.setTagCompound(new NBTTagCompound());
        NBTTagCompound t = s.getTagCompound();
        t.setInteger("sx", x);
        t.setInteger("sy", y);
        t.setInteger("sz", z);
    }

    public static void breakArea(ItemStack stack, World w, int cx, int cy, int cz, EntityPlayer p) {
        if (busy || w.isRemote || !(p instanceof EntityPlayerMP)) return;
        EntityPlayerMP mp = (EntityPlayerMP) p;
        int[] s = getSize(stack);
        int x0 = -(s[0] / 2), y0 = -(s[1] / 2), z0 = -(s[2] / 2);

        busy = true;
        try {
            for (int x = x0; x < x0 + s[0]; x++)
                for (int y = y0; y < y0 + s[1]; y++)
                    for (int z = z0; z < z0 + s[2]; z++) {
                        if (x == 0 && y == 0 && z == 0) continue; // Hauptblock bricht Minecraft selbst
                        if (mp.getCurrentEquippedItem() == null) return; // Werkzeug kaputt
                        int bx = cx + x, by = cy + y, bz = cz + z;
                        Block b = w.getBlock(bx, by, bz);
                        if (b.isAir(w, bx, by, bz)) continue;
                        if (b.getBlockHardness(w, bx, by, bz) < 0) continue; // Bedrock usw.
                        if (stack.func_150997_a(b) <= 1.0F) continue; // Werkzeug unpassend
                        mp.theItemInWorldManager.tryHarvestBlock(bx, by, bz);
                    }
        } finally {
            busy = false;
        }
    }
}
