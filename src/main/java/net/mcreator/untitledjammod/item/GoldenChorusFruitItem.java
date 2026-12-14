package net.mcreator.untitledjammod.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.untitledjammod.procedures.ChorusJamsiclePlayerFinishesUsingItemProcedure;

public class GoldenChorusFruitItem extends Item {
	public GoldenChorusFruitItem(Item.Properties properties) {
		super(properties.food((new FoodProperties.Builder()).nutrition(4).saturationModifier(0.3f).alwaysEdible().build(), Consumables.defaultFood().animation(ItemUseAnimation.NONE).consumeSeconds(0.2F).build()));
	}

	@Override
	public ItemStack finishUsingItem(ItemStack itemstack, Level world, LivingEntity entity) {
		ItemStack retval = super.finishUsingItem(itemstack, world, entity);
		ChorusJamsiclePlayerFinishesUsingItemProcedure.execute(entity);
		return retval;
	}
}