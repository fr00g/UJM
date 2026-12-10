/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.untitledjammod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

import net.mcreator.untitledjammod.block.*;
import net.mcreator.untitledjammod.UntitledjammodMod;

import java.util.function.Function;

public class UntitledjammodModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(UntitledjammodMod.MODID);
	public static final DeferredBlock<Block> JAM_JAR_BLOCK;
	public static final DeferredBlock<Block> APPLE_JAM_BLOCK;
	public static final DeferredBlock<Block> CARROT_JAM_BLOCK;
	public static final DeferredBlock<Block> CHORUS_FRUIT_JAM_BLOCK;
	public static final DeferredBlock<Block> SWEET_BERRY_JAM_BLOCK;
	public static final DeferredBlock<Block> GLOW_BERRY_JAM_BLOCK;
	static {
		JAM_JAR_BLOCK = register("jam_jar_block", JamJarBlockBlock::new);
		APPLE_JAM_BLOCK = register("apple_jam_block", AppleJamBlockBlock::new);
		CARROT_JAM_BLOCK = register("carrot_jam_block", CarrotJamBlockBlock::new);
		CHORUS_FRUIT_JAM_BLOCK = register("chorus_fruit_jam_block", ChorusFruitJamBlockBlock::new);
		SWEET_BERRY_JAM_BLOCK = register("sweet_berry_jam_block", SweetBerryJamBlockBlock::new);
		GLOW_BERRY_JAM_BLOCK = register("glow_berry_jam_block", GlowBerryJamBlockBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static <B extends Block> DeferredBlock<B> register(String name, Function<BlockBehaviour.Properties, ? extends B> supplier) {
		return REGISTRY.registerBlock(name, supplier);
	}
}