package com.medievalkingdoms;

import java.util.function.Function;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MedievalKingdoms implements ModInitializer {
    public static final String MOD_ID = "medievalkingdoms";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final Item IRON_LONGSWORD = weapon("iron_longsword", ToolMaterial.IRON, 6.0f, -2.4f, 250);
    public static final Item ROYAL_BROADSWORD = weapon("royal_broadsword", ToolMaterial.DIAMOND, 7.0f, -2.7f, 420);
    public static final Item KNIGHTLY_SABER = weapon("knightly_saber", ToolMaterial.IRON, 5.0f, -2.1f, 220);
    public static final Item DUELIST_RAPIER = weapon("duelist_rapier", ToolMaterial.IRON, 4.0f, -1.7f, 180);
    public static final Item STEEL_DAGGER = weapon("steel_dagger", ToolMaterial.IRON, 3.0f, -1.5f, 160);
    public static final Item ASSASSIN_BLADE = weapon("assassin_blade", ToolMaterial.IRON, 4.0f, -1.4f, 190);
    public static final Item WAR_AXE = weapon("war_axe", ToolMaterial.IRON, 7.0f, -3.0f, 260);
    public static final Item VIKING_AXE = weapon("viking_axe", ToolMaterial.IRON, 6.0f, -2.8f, 230);
    public static final Item GREAT_AXE = weapon("great_axe", ToolMaterial.DIAMOND, 9.0f, -3.2f, 380);
    public static final Item WAR_HAMMER = weapon("war_hammer", ToolMaterial.IRON, 8.0f, -3.1f, 320);
    public static final Item MACE = weapon("mace", ToolMaterial.IRON, 6.0f, -2.8f, 280);
    public static final Item MORNINGSTAR = weapon("morningstar", ToolMaterial.IRON, 7.0f, -2.9f, 300);
    public static final Item SPEAR = weapon("spear", ToolMaterial.IRON, 5.0f, -2.5f, 240);
    public static final Item WINGED_SPEAR = weapon("winged_spear", ToolMaterial.IRON, 6.0f, -2.4f, 270);
    public static final Item HALBERD = weapon("halberd", ToolMaterial.DIAMOND, 8.0f, -3.0f, 330);
    public static final Item GLAIVE = weapon("glaive", ToolMaterial.IRON, 7.0f, -2.5f, 290);
    public static final Item PIKE = weapon("pike", ToolMaterial.IRON, 4.0f, -2.8f, 260);
    public static final Item SHORTBOW = register("shortbow", new Item.Properties().durability(180).stacksTo(1));
    public static final Item CROSSBOW_BOLT = register("crossbow_bolt", new Item.Properties().stacksTo(64));
    public static final Item ROYAL_SCEPTER = weapon("royal_scepter", ToolMaterial.GOLD, 5.0f, -2.0f, 240);

    private static Item weapon(String name, ToolMaterial material, float damage, float speed, int durability) {
        return register(name, new Item.Properties()
                .sword(material, damage, speed)
                .durability(durability)
                .stacksTo(1));
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(MOD_ID, name)
        );
        Item item = new Item(properties.setId(key));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    @Override
    public void onInitialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(IRON_LONGSWORD);
            entries.accept(ROYAL_BROADSWORD);
            entries.accept(KNIGHTLY_SABER);
            entries.accept(DUELIST_RAPIER);
            entries.accept(STEEL_DAGGER);
            entries.accept(ASSASSIN_BLADE);
            entries.accept(WAR_AXE);
            entries.accept(VIKING_AXE);
            entries.accept(GREAT_AXE);
            entries.accept(WAR_HAMMER);
            entries.accept(MACE);
            entries.accept(MORNINGSTAR);
            entries.accept(SPEAR);
            entries.accept(WINGED_SPEAR);
            entries.accept(HALBERD);
            entries.accept(GLAIVE);
            entries.accept(PIKE);
            entries.accept(SHORTBOW);
            entries.accept(CROSSBOW_BOLT);
            entries.accept(ROYAL_SCEPTER);
        });
        LOGGER.info("Medieval Kingdoms: registered 20 medieval weapons.");
    }
}
