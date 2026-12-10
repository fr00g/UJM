package net.mcreator.untitledjammod.item;

import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class FrostbiteAppleJamsicleItem extends Item {
	public FrostbiteAppleJamsicleItem(Item.Properties properties) {
		super(properties.stacksTo(16).food((new FoodProperties.Builder()).nutrition(-1).saturationModifier(0.2f).alwaysEdible().build(), Consumables.defaultFood().consumeSeconds(0.1F).build()).usingConvertsTo(Items.STICK).enchantable(6));
	}
}