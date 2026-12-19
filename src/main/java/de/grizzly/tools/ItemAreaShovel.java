package de.grizzly.tools;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;

public class ItemAreaShovel extends ItemSpade implements IAreaTool {
    public ItemAreaShovel(ToolMaterial m) { super(m); }

    @Override
    public boolean onBlockStartBreak(ItemStack stack, int x, int y, int z, EntityPlayer p) {
        AreaHelper.breakArea(stack, p.worldObj, x, y, z, p);
        return false;
    }
}
