package net.mcreator.untitledjammod.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.untitledjammod.network.UntitledjammodModVariables;
import net.mcreator.untitledjammod.init.UntitledjammodModMobEffects;
import net.mcreator.untitledjammod.init.UntitledjammodModItems;

public class ChorusJamsiclePlayerFinishesUsingItemProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() == UntitledjammodModItems.FROSTBITE_CHORUS_JAMSICLE.get()) {
			{
				UntitledjammodModVariables.PlayerVariables _vars = entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES);
				_vars.chorus_timer = 60;
				_vars.markSyncDirty();
			}
			if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1800,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 2, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1800, 2, false, false));
			}
		} else {
			{
				UntitledjammodModVariables.PlayerVariables _vars = entity.getData(UntitledjammodModVariables.PLAYER_VARIABLES);
				_vars.chorus_timer = 60;
				_vars.markSyncDirty();
			}
			if (entity instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE)) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200,
							(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(UntitledjammodModMobEffects.BRAIN_FREEZE) ? _livEnt.getEffect(UntitledjammodModMobEffects.BRAIN_FREEZE).getAmplifier() : 0) + 2, false, false));
			} else {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(UntitledjammodModMobEffects.BRAIN_FREEZE, 1200, 1, false, false));
			}
		}
	}
}