/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;

import net.mcreator.untitledjammod.item.*;
import net.mcreator.untitledjammod.UntitledjammodMod;

import java.util.function.Function;

public class UntitledjammodModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(UntitledjammodMod.MODID);
	public static final DeferredItem<Item> APPLE_JAM;
	public static final DeferredItem<Item> JAM_JAR;
	public static final DeferredItem<Item> CARROT_JAM;
	public static final DeferredItem<Item> CHORUS_FRUIT_JAM;
	public static final DeferredItem<Item> SWEET_BERRY_JAM;
	public static final DeferredItem<Item> GLOW_BERRY_JAM;
	public static final DeferredItem<Item> APPLE_JAMSICLE;
	public static final DeferredItem<Item> CARROT_JAMSICLE;
	public static final DeferredItem<Item> CHORUS_JAMSICLE;
	public static final DeferredItem<Item> GLOW_BERRY_JAMSICLE;
	public static final DeferredItem<Item> SWEET_BERRY_JAMSICLE;
	public static final DeferredItem<Item> FROSTBITE_APPLE_JAMSICLE;
	public static final DeferredItem<Item> GOLD_JAMSICLE;
	public static final DeferredItem<Item> GOLDEN_CHORUS_FRUIT;
	public static final DeferredItem<Item> GOLDEN_SWEET_BERRY;
	public static final DeferredItem<Item> FROSTBITE_CARROT_JAMSICLE;
	public static final DeferredItem<Item> FROSTBITE_CHORUS_JAMSICLE;
	public static final DeferredItem<Item> FROSTBITE_GLOW_BERRY_JAMSICLE;
	public static final DeferredItem<Item> FROSTBITE_SWEET_BERRY_JAMSICLE;
	public static final DeferredItem<Item> FROSTBITE_GOLD_JAMSICLE;
	static {
		APPLE_JAM = register("apple_jam", AppleJamItem::new);
		JAM_JAR = register("jam_jar", JamJarItem::new);
		CARROT_JAM = register("carrot_jam", CarrotJamItem::new);
		CHORUS_FRUIT_JAM = register("chorus_fruit_jam", ChorusFruitJamItem::new);
		SWEET_BERRY_JAM = register("sweet_berry_jam", SweetBerryJamItem::new);
		GLOW_BERRY_JAM = register("glow_berry_jam", GlowBerryJamItem::new);
		APPLE_JAMSICLE = register("apple_jamsicle", AppleJamsicleItem::new);
		CARROT_JAMSICLE = register("carrot_jamsicle", CarrotJamsicleItem::new);
		CHORUS_JAMSICLE = register("chorus_jamsicle", ChorusJamsicleItem::new);
		GLOW_BERRY_JAMSICLE = register("glow_berry_jamsicle", GlowBerryJamsicleItem::new);
		SWEET_BERRY_JAMSICLE = register("sweet_berry_jamsicle", SweetBerryJamsicleItem::new);
		FROSTBITE_APPLE_JAMSICLE = register("frostbite_apple_jamsicle", FrostbiteAppleJamsicleItem::new);
		GOLD_JAMSICLE = register("gold_jamsicle", GoldJamsicleItem::new);
		GOLDEN_CHORUS_FRUIT = register("golden_chorus_fruit", GoldenChorusFruitItem::new);
		GOLDEN_SWEET_BERRY = register("golden_sweet_berry", GoldenSweetBerryItem::new);
		FROSTBITE_CARROT_JAMSICLE = register("frostbite_carrot_jamsicle", FrostbiteCarrotJamsicleItem::new);
		FROSTBITE_CHORUS_JAMSICLE = register("frostbite_chorus_jamsicle", FrostbiteChorusJamsicleItem::new);
		FROSTBITE_GLOW_BERRY_JAMSICLE = register("frostbite_glow_berry_jamsicle", FrostbiteGlowBerryJamsicleItem::new);
		FROSTBITE_SWEET_BERRY_JAMSICLE = register("frostbite_sweet_berry_jamsicle", FrostbiteSweetBerryJamsicleItem::new);
		FROSTBITE_GOLD_JAMSICLE = register("frostbite_gold_jamsicle", FrostbiteGoldJamsicleItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}
}