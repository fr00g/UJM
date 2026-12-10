package net.mcreator.untitledjammod.potion;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.untitledjammod.UntitledjammodMod;

public class BrainFreezeMobEffect extends MobEffect {
	public BrainFreezeMobEffect() {
		super(MobEffectCategory.NEUTRAL, -10450006);
		this.withSoundOnAdded(BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.glass.break")));
		this.addAttributeModifier(Attributes.MOVEMENT_SPEED, Identifier.fromNamespaceAndPath(UntitledjammodMod.MODID, "effect.brain_freeze_0"), -0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE);
	}
}