package de.grizzly.tools;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;

public class ItemAreaAxe extends ItemAxe implements IAreaTool {
    public ItemAreaAxe(ToolMaterial m) { super(m); }

    @Override
    public boolean onBlockStartBreak(ItemStack stack, int x, int y, int z, EntityPlayer p) {
        AreaHelper.breakArea(stack, p.worldObj, x, y, z, p);
        return false;
    }
}
