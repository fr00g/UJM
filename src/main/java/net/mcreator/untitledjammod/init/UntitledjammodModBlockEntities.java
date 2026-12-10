/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.transfer.item.WorldlyContainerWrapper;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.untitledjammod.block.entity.*;
import net.mcreator.untitledjammod.UntitledjammodMod;

@EventBusSubscriber
public class UntitledjammodModBlockEntities {
	public static final DeferredRegister<BlockEntityType<?>> REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, UntitledjammodMod.MODID);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<JamJarBlockBlockEntity>> JAM_JAR_BLOCK = register("jam_jar_block", UntitledjammodModBlocks.JAM_JAR_BLOCK, JamJarBlockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AppleJamBlockBlockEntity>> APPLE_JAM_BLOCK = register("apple_jam_block", UntitledjammodModBlocks.APPLE_JAM_BLOCK, AppleJamBlockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CarrotJamBlockBlockEntity>> CARROT_JAM_BLOCK = register("carrot_jam_block", UntitledjammodModBlocks.CARROT_JAM_BLOCK, CarrotJamBlockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ChorusFruitJamBlockBlockEntity>> CHORUS_FRUIT_JAM_BLOCK = register("chorus_fruit_jam_block", UntitledjammodModBlocks.CHORUS_FRUIT_JAM_BLOCK,
			ChorusFruitJamBlockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SweetBerryJamBlockBlockEntity>> SWEET_BERRY_JAM_BLOCK = register("sweet_berry_jam_block", UntitledjammodModBlocks.SWEET_BERRY_JAM_BLOCK, SweetBerryJamBlockBlockEntity::new);
	public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GlowBerryJamBlockBlockEntity>> GLOW_BERRY_JAM_BLOCK = register("glow_berry_jam_block", UntitledjammodModBlocks.GLOW_BERRY_JAM_BLOCK, GlowBerryJamBlockBlockEntity::new);

	// Start of user code block custom block entities
	// End of user code block custom block entities
	private static <T extends BlockEntity> DeferredHolder<BlockEntityType<?>, BlockEntityType<T>> register(String registryname, DeferredHolder<Block, Block> block, BlockEntityType.BlockEntitySupplier<T> supplier) {
		return REGISTRY.register(registryname, () -> new BlockEntityType(supplier, block.get()));
	}

	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(Capabilities.Item.BLOCK, JAM_JAR_BLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, APPLE_JAM_BLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CARROT_JAM_BLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, CHORUS_FRUIT_JAM_BLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, SWEET_BERRY_JAM_BLOCK.get(), WorldlyContainerWrapper::new);
		event.registerBlockEntity(Capabilities.Item.BLOCK, GLOW_BERRY_JAM_BLOCK.get(), WorldlyContainerWrapper::new);
	}
}