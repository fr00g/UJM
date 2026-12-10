/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.untitledjammod.potion.BrainFreezeMobEffect;
import net.mcreator.untitledjammod.UntitledjammodMod;

public class UntitledjammodModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, UntitledjammodMod.MODID);
	public static final DeferredHolder<MobEffect, MobEffect> BRAIN_FREEZE = REGISTRY.register("brain_freeze", BrainFreezeMobEffect::new);
}