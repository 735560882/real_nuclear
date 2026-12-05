package io.github.realnuclear.core;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** 物品注册表（方块物品由 RNBlocks 追加注册）。 */
public final class RNItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, RealNuclearMod.MOD_ID);

    public static final RegistryObject<Item> RAW_URANIUM =
            ITEMS.register("raw_uranium", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> URANIUM_INGOT =
            ITEMS.register("uranium_ingot", () -> new Item(new Item.Properties()));

    /** 铀燃料棒：尚未接入反应堆逻辑，先作为可堆叠到 16 的工业中间品。 */
    public static final RegistryObject<Item> URANIUM_FUEL_ROD =
            ITEMS.register("uranium_fuel_rod", () -> new Item(new Item.Properties().stacksTo(16)));

    private RNItems() {
    }
}
