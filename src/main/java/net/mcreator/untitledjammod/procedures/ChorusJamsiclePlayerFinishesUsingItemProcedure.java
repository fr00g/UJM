package net.mcreator.untitledjammod.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.untitledjammod.network.UntitledjammodModVariables;
import net.mcreator.untitledjammod.init.UntitledjammodModMobEffects;

public class ChorusJamsiclePlayerFinishesUsingItemProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			UntitledjammodModVariables.PlayerVariables _vars = entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES);
			_vars.chorus_timer = 60;
			_vars.markSyncDirty();
		}
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200,
						(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 1, false, false));
		} else {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200, 1, false, false));
		}
	}
}