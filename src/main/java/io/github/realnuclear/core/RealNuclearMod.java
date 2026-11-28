package io.github.realnuclear.core;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.eventbus.api.IEventBus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** 模组入口。Alpha 阶段仅完成 1.20.1 Forge 的启动骨架，玩法内容待后续迁移。 */
@Mod(RealNuclearMod.MOD_ID)
public final class RealNuclearMod {
    public static final String MOD_ID = "real_nuclear";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public RealNuclearMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        LOGGER.info("真实核电 0.1.0-alpha 已加载（1.20.1 Forge 骨架）");
    }
}
