package io.siuolplex.opportals;

import net.minecraft.world.entity.player.Player;

public interface StatePlacementInfo {
    default Player op_only_portals$getPlacedByPlayer() {
        return null;
    }

    default void op_only_portals$setPlacedByPlayer(Player placedByPlayer) {}
}
