package net.mcreator.untitledjammod.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.untitledjammod.init.UntitledjammodModMobEffects;

public class AppleJamsiclePlayerFinishesUsingItemProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200,
						(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 1, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 720, 2, false, false));
		} else {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200, 1, false, false));
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 720, 2, false, false));
		}
	}
}