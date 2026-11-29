package io.github.realnuclear.core;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** 方块实体类型注册表。 */
public final class RNBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, RealNuclearMod.MOD_ID);

    public static final RegistryObject<BlockEntityType<ReactorCoreBlockEntity>> REACTOR_CORE =
            BLOCK_ENTITIES.register("reactor_core",
                    () -> BlockEntityType.Builder.of(ReactorCoreBlockEntity::new, RNBlocks.REACTOR_CORE.get()).build(null));

    private RNBlockEntities() {
    }
}
