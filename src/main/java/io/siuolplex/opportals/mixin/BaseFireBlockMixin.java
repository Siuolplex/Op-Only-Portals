package io.siuolplex.opportals.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.PortalShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(BaseFireBlock.class)
public class BaseFireBlockMixin {
    @ModifyExpressionValue(method = "onPlace", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/portal/PortalShape;findEmptyPortalShape(Lnet/minecraft/world/level/LevelAccessor;Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction$Axis;)Ljava/util/Optional;"))
    public Optional<PortalShape> fas$doWhatTheForgeEventDoes(Optional<PortalShape> original, BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (level.getBlockState(pos).op_only_portals$getPlacedByPlayer() == null || !level.getBlockState(pos).op_only_portals$getPlacedByPlayer().hasPermissions(2)) {
           original = Optional.empty();
        } else {
            state.op_only_portals$setPlacedByPlayer(null); // Needs to be reset because otherwise it wil always forever think that this is ok.
        }
        return original;
    }
}
