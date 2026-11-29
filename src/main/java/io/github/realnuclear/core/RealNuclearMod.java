package io.github.realnuclear.core;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** 模组入口：注册方块、物品与创造模式标签页。 */
@Mod(RealNuclearMod.MOD_ID)
public final class RealNuclearMod {
    public static final String MOD_ID = "real_nuclear";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public RealNuclearMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        // 先触达 RNBlocks：它会顺带把方块对应的 BlockItem 注册进 RNItems.ITEMS
        RNBlocks.BLOCKS.register(modBus);
        RNItems.ITEMS.register(modBus);
        RNBlockEntities.BLOCK_ENTITIES.register(modBus);
        RNTabs.TABS.register(modBus);
        LOGGER.info("真实核电 0.1.0-alpha 已加载：铀矿、铀锭、燃料棒与创造标签页");
    }
}
