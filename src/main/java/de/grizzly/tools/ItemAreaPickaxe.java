package de.grizzly.tools;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;

public class ItemAreaPickaxe extends ItemPickaxe implements IAreaTool {
    public ItemAreaPickaxe(ToolMaterial m) { super(m); }

    @Override
    public boolean onBlockStartBreak(ItemStack stack, int x, int y, int z, EntityPlayer p) {
        AreaHelper.breakArea(stack, p.worldObj, x, y, z, p);
        return false;
    }
}
