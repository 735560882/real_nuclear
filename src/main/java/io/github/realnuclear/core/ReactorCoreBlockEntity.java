package io.github.realnuclear.core;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** 反应堆堆芯方块实体：存放燃料棒并累积热量。当前版本只做热工，不产出能量。 */
public class ReactorCoreBlockEntity extends BlockEntity {
    public static final int MAX_HEAT = 1000;
    private static final int TICKS_PER_HEAT = 20;

    private ItemStack fuel = ItemStack.EMPTY;
    private int heat;
    private int burnTicks;

    public ReactorCoreBlockEntity(BlockPos pos, BlockState state) {
        super(RNBlockEntities.REACTOR_CORE.get(), pos, state);
    }

    public ItemStack getFuel() {
        return fuel;
    }

    public boolean insertFuel(ItemStack stack) {
        if (!fuel.isEmpty()) {
            return false;
        }
        fuel = stack.split(1);
        setChanged();
        return true;
    }

    public ItemStack extractFuel() {
        if (fuel.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack out = fuel;
        fuel = ItemStack.EMPTY;
        setChanged();
        return out;
    }

    public int getHeat() {
        return heat;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, ReactorCoreBlockEntity core) {
        if (core.fuel.isEmpty()) {
            // 无燃料时缓慢散热
            if (core.heat > 0 && level.getGameTime() % 20 == 0) {
                core.heat = Math.max(0, core.heat - 2);
                core.setChanged();
            }
            return;
        }

        core.burnTicks++;
        if (core.burnTicks % TICKS_PER_HEAT == 0 && core.heat < MAX_HEAT) {
            core.heat++;
            core.setChanged();
        }

        if (level instanceof ServerLevel server && level.getGameTime() % 10 == 0) {
            if (core.heat >= MAX_HEAT) {
                server.sendParticles(ParticleTypes.LARGE_SMOKE,
                        pos.getX() + 0.5, pos.getY() + 1.05, pos.getZ() + 0.5,
                        3, 0.15, 0.05, 0.15, 0.01);
            } else if (core.heat > 200) {
                server.sendParticles(ParticleTypes.SMOKE,
                        pos.getX() + 0.5, pos.getY() + 1.05, pos.getZ() + 0.5,
                        1, 0.1, 0.02, 0.1, 0.005);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putInt("Heat", heat);
        tag.putInt("BurnTicks", burnTicks);
        if (!fuel.isEmpty()) {
            tag.put("Fuel", fuel.save(new CompoundTag()));
        }
    }

    @Override
    public void load(CompoundTag tag) {
        super.load(tag);
        heat = tag.getInt("Heat");
        burnTicks = tag.getInt("BurnTicks");
        fuel = tag.contains("Fuel") ? ItemStack.of(tag.getCompound("Fuel")) : ItemStack.EMPTY;
    }

    @Override
    public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.putInt("Heat", heat);
        return tag;
    }
}
