package io.github.realnuclear.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** 创造模式标签页。 */
public final class RNTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RealNuclearMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.real_nuclear"))
                    .icon(() -> new ItemStack(RNItems.URANIUM_INGOT.get()))
                    .displayItems((params, output) -> {
                        output.accept(RNBlocks.URANIUM_ORE.get());
                        output.accept(RNBlocks.DEEPSLATE_URANIUM_ORE.get());
                        output.accept(RNBlocks.URANIUM_BLOCK.get());
                        output.accept(RNItems.RAW_URANIUM.get());
                        output.accept(RNItems.URANIUM_INGOT.get());
                        output.accept(RNItems.URANIUM_FUEL_ROD.get());
                        output.accept(RNBlocks.REACTOR_CORE.get());
                    })
                    .build());

    private RNTabs() {
    }
}
