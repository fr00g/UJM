package net.mcreator.untitledjammod.item;

import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;

public class FrostbiteSweetBerryJamsicleItem extends Item {
	public FrostbiteSweetBerryJamsicleItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).stacksTo(16).food((new FoodProperties.Builder()).nutrition(-1).saturationModifier(0.2f).alwaysEdible().build(), Consumables.defaultFood().consumeSeconds(0.1F).build()).usingConvertsTo(Items.STICK)
				.enchantable(6));
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}