package net.mcreator.untitledjammod.item;

import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Item;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.core.component.DataComponents;

import net.mcreator.untitledjammod.init.UntitledjammodModItems;

@EventBusSubscriber
public class ChorusFruitJamItem extends Item {
	public ChorusFruitJamItem(Item.Properties properties) {
		super(properties.stacksTo(16).food((new FoodProperties.Builder()).nutrition(5).saturationModifier(0.6f).build(), Consumables.defaultDrink().consumeSeconds(1F).build()));
	}

	@SubscribeEvent
	public static void modifyItemComponents(ModifyDefaultComponentsEvent event) {
		event.modify(UntitledjammodModItems.CHORUS_FRUIT_JAM.get(), (builder, _, _) -> builder.set(DataComponents.USE_REMAINDER, new UseRemainder(new ItemStackTemplate(UntitledjammodModItems.JAM_JAR.get()))));
	}
}