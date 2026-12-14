package net.mcreator.untitledjammod.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.untitledjammod.init.UntitledjammodModMobEffects;
import net.mcreator.untitledjammod.init.UntitledjammodModItems;

public class GlowJamsiclePlayerFinishesUsingItemProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == UntitledjammodModItems.FROSTBITE_GLOW_BERRY_JAMSICLE.get()) {
			if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1800,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 2, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1000, 2, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1800, 2, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1000, 2, false, false));
			}
		} else {
			if (entity instanceof LivingEntity _livEnt8 && _livEnt8.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 1, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 720, 1, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200, 1, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 720, 1, false, false));
			}
		}
	}
}