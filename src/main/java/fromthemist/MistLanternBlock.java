package fromthemist;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A lantern burning mist essence behind glass. Stingers come to ordinary light; they take no notice of light
 * within MistState.LANTERN_REACH blocks of one of these. Positions are tracked in MistState like talismans.
 */
public class MistLanternBlock extends LanternBlock {
	public MistLanternBlock(final BlockBehaviour.Properties properties) {
		super(properties);
	}

	@Override
	protected void onPlace(final BlockState state, final Level level, final BlockPos pos, final BlockState oldState, final boolean movedByPiston) {
		super.onPlace(state, level, pos, oldState, movedByPiston);
		if (level instanceof ServerLevel serverLevel && level.dimension() == Level.OVERWORLD) {
			MistState.get(serverLevel).addLantern(pos);
		}
	}
}
