package de.grizzly.tools;

import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.world.World;

public class ItemAreaScythe extends ItemTool implements IAreaTool {
    public ItemAreaScythe(ToolMaterial m) {
        super(2.0F, m, new HashSet());
    }

    @Override
    public float func_150893_a(ItemStack stack, Block b) {
        Material mat = b.getMaterial();
        boolean plant = mat == Material.plants || mat == Material.vine || mat == Material.leaves;
        return plant ? this.efficiencyOnProperMaterial : 1.0F;
    }

    // Linksklick: Pflanzen in der Box schneiden
    @Override
    public boolean onBlockStartBreak(ItemStack stack, int x, int y, int z, EntityPlayer p) {
        AreaHelper.breakArea(stack, p.worldObj, x, y, z, p);
        return false;
    }

    // Rechtsklick: reife Pflanzen ernten und neu pflanzen
    @Override
    public boolean onItemUse(ItemStack stack, EntityPlayer p, World w, int cx, int cy, int cz,
                             int side, float hx, float hy, float hz) {
        if (w.isRemote) return true;
        int[] s = AreaHelper.getSize(stack);
        int x0 = -(s[0] / 2), y0 = -(s[1] / 2), z0 = -(s[2] / 2);
        for (int x = x0; x < x0 + s[0]; x++)
            for (int y = y0; y < y0 + s[1]; y++)
                for (int z = z0; z < z0 + s[2]; z++) {
                    if (p.getCurrentEquippedItem() == null) return true;
                    int bx = cx + x, by = cy + y, bz = cz + z;
                    Block b = w.getBlock(bx, by, bz);
                    if (b instanceof BlockCrops && w.getBlockMetadata(bx, by, bz) >= 7) {
                        w.func_147480_a(bx, by, bz, true);  // abbauen mit Drops
                        w.setBlock(bx, by, bz, b, 0, 3);     // neu pflanzen
                        stack.damageItem(1, p);
                    }
                }
        return true;
    }
}
