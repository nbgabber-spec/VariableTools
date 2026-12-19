package de.grizzly.tools;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@Mod(modid = "variabletools", name = "Variable Tools", version = "1.0")
public class VariableTools {
    public static Item pickaxe, hammer, shovel, axe, scythe;
    public static SimpleNetworkWrapper NET;

    @EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        Item.ToolMaterial m = Item.ToolMaterial.EMERALD; // Diamant-Stärke

        pickaxe = new ItemAreaPickaxe(m).setUnlocalizedName("area_pickaxe")
                .setTextureName("variabletools:area_pickaxe").setCreativeTab(CreativeTabs.tabTools);
        hammer = new ItemAreaPickaxe(m).setUnlocalizedName("area_hammer")
                .setTextureName("variabletools:area_hammer").setCreativeTab(CreativeTabs.tabTools);
        shovel = new ItemAreaShovel(m).setUnlocalizedName("area_shovel")
                .setTextureName("variabletools:area_shovel").setCreativeTab(CreativeTabs.tabTools);
        axe = new ItemAreaAxe(m).setUnlocalizedName("area_axe")
                .setTextureName("variabletools:area_axe").setCreativeTab(CreativeTabs.tabTools);
        scythe = new ItemAreaScythe(m).setUnlocalizedName("area_scythe")
                .setTextureName("variabletools:area_scythe").setCreativeTab(CreativeTabs.tabTools);

        GameRegistry.registerItem(pickaxe, "area_pickaxe");
        GameRegistry.registerItem(hammer, "area_hammer");
        GameRegistry.registerItem(shovel, "area_shovel");
        GameRegistry.registerItem(axe, "area_axe");
        GameRegistry.registerItem(scythe, "area_scythe");

        // Rezepte: B = Diamantblock, S = Stock
        GameRegistry.addRecipe(new ItemStack(pickaxe),
                "BBB", " S ", " S ",
                'B', Blocks.diamond_block, 'S', Items.stick);
        GameRegistry.addRecipe(new ItemStack(hammer),
                "BBB", "BSB", " S ",
                'B', Blocks.diamond_block, 'S', Items.stick);
        GameRegistry.addRecipe(new ItemStack(shovel),
                "B", "S", "S",
                'B', Blocks.diamond_block, 'S', Items.stick);
        GameRegistry.addRecipe(new ItemStack(axe),
                "BB", "BS", " S",
                'B', Blocks.diamond_block, 'S', Items.stick);
        GameRegistry.addRecipe(new ItemStack(scythe),
                " BB", "B S", "  S",
                'B', Blocks.diamond_block, 'S', Items.stick);

        NET = NetworkRegistry.INSTANCE.newSimpleChannel("variabletools");
        NET.registerMessage(PacketSetSize.Handler.class, PacketSetSize.class, 0, Side.SERVER);

        if (e.getSide().isClient()) ClientEvents.init();
    }

    @EventHandler
    public void serverStart(FMLServerStartingEvent e) {
        e.registerServerCommand(new CommandAreaSize());
    }
}
