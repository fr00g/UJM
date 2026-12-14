/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.untitledjammod.UntitledjammodMod;

@EventBusSubscriber
public class UntitledjammodModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, UntitledjammodMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(UntitledjammodModItems.JAM_JAR.get());
			tabData.accept(UntitledjammodModItems.APPLE_JAM.get());
			tabData.accept(UntitledjammodModItems.CARROT_JAM.get());
			tabData.accept(UntitledjammodModItems.CHORUS_FRUIT_JAM.get());
			tabData.accept(UntitledjammodModItems.SWEET_BERRY_JAM.get());
			tabData.accept(UntitledjammodModItems.GLOW_BERRY_JAM.get());
			tabData.accept(UntitledjammodModItems.APPLE_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.CARROT_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.CHORUS_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.SWEET_BERRY_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.GLOW_BERRY_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.GOLD_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_APPLE_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.GOLDEN_SWEET_BERRY.get());
			tabData.accept(UntitledjammodModItems.GOLDEN_CHORUS_FRUIT.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_CARROT_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_CHORUS_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_GLOW_BERRY_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_SWEET_BERRY_JAMSICLE.get());
			tabData.accept(UntitledjammodModItems.FROSTBITE_GOLD_JAMSICLE.get());
		}
	}
}