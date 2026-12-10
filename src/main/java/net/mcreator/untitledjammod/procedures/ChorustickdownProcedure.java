package net.mcreator.untitledjammod.procedures;

import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.untitledjammod.network.UntitledjammodModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class ChorustickdownProcedure {
	@SubscribeEvent
	public static void onPlayerTick(PlayerTickEvent.Post event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES).chorus_timer != 0) {
			{
				UntitledjammodModVariables.PlayerVariables _vars = entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES);
				_vars.chorus_timer = entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES).chorus_timer - 1;
				_vars.markSyncDirty();
			}
		}
	}
}