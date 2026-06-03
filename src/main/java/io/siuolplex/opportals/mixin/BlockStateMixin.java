package io.siuolplex.opportals.mixin;

import io.siuolplex.opportals.StatePlacementInfo;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(BlockState.class)
public class BlockStateMixin implements StatePlacementInfo {
    @Unique
    Player fas$placedByPlayer = null;

    @Override
    public Player op_only_portals$getPlacedByPlayer() {
        return fas$placedByPlayer;
    }

    @Override
    public void op_only_portals$setPlacedByPlayer(Player placedByPlayer) {
        this.fas$placedByPlayer = placedByPlayer;
    }
}
