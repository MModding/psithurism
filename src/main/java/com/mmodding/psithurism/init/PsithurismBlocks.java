package com.mmodding.psithurism.init;

import com.mmodding.library.block.api.catalog.HorizontalFacingCarpetBlock;
import com.mmodding.library.block.api.catalog.SimpleHorizontalFacingBlock;
import com.mmodding.library.block.api.util.BlockFactory;
import com.mmodding.library.block.api.util.BlockHeapUtil;
import com.mmodding.library.block.api.wrapper.BlockHeap;
import com.mmodding.library.block.api.wrapper.BlockRelatives;
import com.mmodding.library.core.api.AdvancedContainer;
import com.mmodding.library.java.api.function.AutoMapper;
import com.mmodding.psithurism.Psithurism;
import com.mmodding.psithurism.block.*;
import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.PushReaction;

public class PsithurismBlocks {

	public static final Block ONSEN_WATER = register("onsen_water", properties -> new LiquidBlock(PsithurismFluids.ONSEN_WATER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.WATER));

	public static final Block WHITE_PETALS = register("white_petals", p -> new FlowerBedBlock(p, 3), BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_PETALS)).registerItem();

	public static final Block CHERRY_BONSAI = register("cherry_bonsai", SimpleHorizontalFacingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_WOOD).noOcclusion()).registerItem();
	public static final Block DARK_CHERRY_BONSAI = register("dark_cherry_bonsai", SimpleHorizontalFacingBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();

	public static final Block GOLDEN_CHAIN = register("golden_chain", ChainBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_CHAIN)).registerItem();

	public static final Block DARK_CHERRY_LAMINATE = register("dark_cherry_laminate", BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood())).registerItem();
	public static final Block DARK_CHERRY_MOLDING = register("dark_cherry_molding", BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood())).registerItem();

	public static final Block SLIDING_DOOR = register("sliding_door", SlidingDoorBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_DOOR)).registerItem();
	public static final Block ORNATE_SLIDING_DOOR = register("ornate_sliding_door", SlidingDoorBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_DOOR)).registerItem();

	public static final Block FLOOR_LAMP = register("floor_lamp", FloorLampBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_WOOD).lightLevel(state -> state.getValue(FloorLampBlock.LIT) ? 15 : 0)).registerItem();

	public static final Block NAWA_NOREN = register("nawa_noren", NorenBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).noCollision()).registerItem();

	public static final Block PAPER_WALL_BLOCK = register("paper_wall_block", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block LARGE_PAPER_WALL_BLOCK = register("large_paper_wall_block", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block HORIZONTAL_PAPER_WALL_BLOCK = register("horizontal_paper_wall_block", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block VERTICAL_PAPER_WALL_BLOCK = register("vertical_paper_wall_block", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block PAPER_WALL = register("paper_wall", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block LARGE_PAPER_WALL = register("large_paper_wall", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block HORIZONTAL_PAPER_WALL = register("horizontal_paper_wall", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block VERTICAL_PAPER_WALL = register("vertical_paper_wall", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();

	public static final Block DARK_CHERRY_GLASS = register("dark_cherry_glass", TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block HORIZONTAL_DARK_CHERRY_GLASS = register("horizontal_dark_cherry_glass", TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block VERTICAL_DARK_CHERRY_GLASS = register("vertical_dark_cherry_glass", TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block TILED_DARK_CHERRY_GLASS = register("tiled_dark_cherry_glass", TransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block DARK_CHERRY_GLASS_PANE = register("dark_cherry_glass_pane", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block HORIZONTAL_DARK_CHERRY_GLASS_PANE = register("horizontal_dark_cherry_glass_pane", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block VERTICAL_DARK_CHERRY_GLASS_PANE = register("vertical_dark_cherry_glass_pane", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();
	public static final Block TILED_DARK_CHERRY_GLASS_PANE = register("tiled_dark_cherry_glass_pane", IronBarsBlock::new, BlockBehaviour.Properties.ofFullCopy(PsithurismWoodSets.DARK_CHERRY.getWood()).noOcclusion()).registerItem();

	public static final Block SMALL_TATAMI = register("small_tatami", SimpleHorizontalFacingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block MEDIUM_TATAMI = register("medium_tatami", MediumTatamiBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block LARGE_TATAMI = register("large_tatami", LargeTatamiBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block SMALL_TATAMI_MAT = register("small_tatami_mat", HorizontalFacingCarpetBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();
	public static final Block MEDIUM_TATAMI_MAT = register("medium_tatami_mat", MediumTatamiMatBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();
	public static final Block LARGE_TATAMI_MAT = register("large_tatami_mat", LargeTatamiMatBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();

	public static final Block SMALL_PLAITED_TATAMI = register("small_plaited_tatami", SimpleHorizontalFacingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block MEDIUM_PLAITED_TATAMI = register("medium_plaited_tatami", MediumTatamiBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block LARGE_PLAITED_TATAMI = register("large_plaited_tatami", LargeTatamiBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.IMMOVEABLE)).registerItem();
	public static final Block SMALL_PLAITED_TATAMI_MAT = register("small_plaited_tatami_mat", HorizontalFacingCarpetBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();
	public static final Block MEDIUM_PLAITED_TATAMI_MAT = register("medium_plaited_tatami_mat", MediumTatamiMatBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();
	public static final Block LARGE_PLAITED_TATAMI_MAT = register("large_plaited_tatami_mat", LargeTatamiMatBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CARPET.white()).pushReaction(PushReaction.POPPED)).registerItem();

	public static final Block REGULAR_PAPER_LANTERN = register("regular_paper_lantern", PaperLanternBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).sound(BlockSoundSets.PACKED_MUD).lightLevel(_ -> 13)).registerItem();
	public static final Block RED_PAPER_LANTERN = register("red_paper_lantern", PaperLanternBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).sound(BlockSoundSets.PACKED_MUD).lightLevel(_ -> 13)).registerItem();

	public static final Block STONE_LANTERN = register("stone_lantern", StoneLanternBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).sound(BlockSoundSets.STONE).lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 15 : 0)).registerItem();
	public static final Block NAMAKO_KABE = register("namako_kabe", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();
	public static final Block LARGE_NAMAKO_KABE = register("large_namako_kabe", BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())).registerItem();

	public static final Block NOKIMARUGAWARA = register("nokimarugawara", NokiXXXXGawara::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();
	public static final Block NOKIHIRAGAWARA = register("nokihiragawara", NokiXXXXGawara::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();

	public static final Block LARGE_NOKIMARUGAWARA_MEDALLION = register("large_nokimarugawara_medallion", LargeNokiXXXXGawaraMedallion::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();
	public static final Block LARGE_NOKIMARUGAWARA_BORDER = register("large_nokimarugawara_border", LargeNokiXXXXGawaraBorder::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();
	public static final Block LARGE_NOKIHIRAGAWARA_MEDALLION = register("large_nokihiragawara_medallion", LargeNokiXXXXGawaraMedallion::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();
	public static final Block LARGE_NOKIHIRAGAWARA_BORDER = register("large_nokihiragawara_border", LargeNokiXXXXGawaraBorder::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion()).registerItem();

	public static final Block THREAD = register("thread", ChainBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).noCollision()).registerItem();
	public static final Block TERU_TERU_BOZU = register("teru_teru_bozu", TeruTeruBozuBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).noCollision()).registerItem();
	public static final Block MANEKI_NEKO = register("maneki_neko", ManekiNekoBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).noOcclusion()).registerItem();

	public static final BlockRelatives ASHINO_STONE = BlockRelatives.registerStone(Psithurism.createId("ashino_stone"), AutoMapper.identity(), false, false);
	public static final BlockRelatives POLISHED_ASHINO_STONE = BlockRelatives.registerStone(Psithurism.createId("polished_ashino_stone"), AutoMapper.identity(), false, false);
	public static final BlockRelatives ASHINO_BRICKS = BlockRelatives.registerStone(Psithurism.createId("ashino_brick"), true, AutoMapper.identity(), false, false);
	public static final BlockRelatives MOSSY_ASHINO_BRICKS = BlockRelatives.registerStone(Psithurism.createId("mossy_ashino_brick"), true, AutoMapper.identity(), false, false);
	public static final BlockRelatives CRACKED_ASHINO_STONE_BRICKS = BlockRelatives.registerStone(Psithurism.createId("cracked_ashino_stone_brick"), true, AutoMapper.identity(), false, false);
	public static final Block CHISELED_ASHINO_STONE_BRICKS = register("chiseled_ashino_stone_bricks", BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_STONE_BRICKS)).registerItem();

	public static final Block ASHINO_STONE_PEDESTAL = register("ashino_stone_pedestal", AshinoStonePedestalBlock::new, BlockBehaviour.Properties.ofFullCopy(ASHINO_STONE.getMain())).registerItem();

	public static final BlockRelatives STONE_KAWARA_TILES = BlockRelatives.registerStone(Psithurism.createId("stone_kawara_tile"), true, AutoMapper.identity(), false, false);
	public static final BlockRelatives DEEPSLATE_KAWARA_TILES = BlockRelatives.registerStone(Psithurism.createId("deepslate_kawara_tile"), true, AutoMapper.identity(), false, false);
	public static final BlockRelatives BLACKSTONE_KAWARA_TILES = BlockRelatives.registerStone(Psithurism.createId("blackstone_kawara_tile"), true, AutoMapper.identity(), false, false);
	public static final BlockRelatives ASHINO_KAWARA_TILES = BlockRelatives.registerStone(Psithurism.createId("ashino_kawara_tile"), true, AutoMapper.identity(), false, false);

	public static final Block RICE = register("rice", RiceCropBlock::new, BlockBehaviour.Properties.of().noCollision().randomTicks().instabreak().sound(BlockSoundSets.CROP).pushReaction(PushReaction.POPPED));
	public static final Block SOYA = register("soya", SoyaCropBlock::new, BlockBehaviour.Properties.of().noCollision().randomTicks().instabreak().sound(BlockSoundSets.CROP).pushReaction(PushReaction.POPPED));

	public static final Block IRON_MANHOLE = register("iron_manhole", properties -> new IronManholeBlock(BlockSetType.IRON, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_TRAPDOOR)).registerItem();
	public static final Block COPPER_MANHOLE = register("copper_manhole", properties -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.UNAFFECTED, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.weathering().unaffected())).registerItem();
	public static final Block EXPOSED_COPPER_MANHOLE = register("exposed_copper_manhole", properties -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.EXPOSED, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.weathering().exposed())).registerItem();
	public static final Block WEATHERED_COPPER_MANHOLE = register("weathered_copper_manhole", properties -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.WEATHERED, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.weathering().weathered())).registerItem();
	public static final Block OXIDIZED_COPPER_MANHOLE = register("oxidized_copper_manhole", properties -> new WeatheringCopperTrapDoorBlock(BlockSetType.COPPER, WeatheringCopper.WeatherState.OXIDIZED, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.weathering().oxidized())).registerItem();
	public static final Block WAXED_COPPER_MANHOLE = register("waxed_copper_manhole", properties -> new TrapDoorBlock(BlockSetType.COPPER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.waxed().unaffected())).registerItem();
	public static final Block WAXED_EXPOSED_COPPER_MANHOLE = register("waxed_exposed_copper_manhole", properties -> new TrapDoorBlock(BlockSetType.COPPER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.waxed().exposed())).registerItem();
	public static final Block WAXED_WEATHERED_COPPER_MANHOLE = register("waxed_weathered_copper_manhole", properties -> new TrapDoorBlock(BlockSetType.COPPER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.waxed().weathered())).registerItem();
	public static final Block WAXED_OXIDIZED_COPPER_MANHOLE = register("waxed_oxidized_copper_manhole", properties -> new TrapDoorBlock(BlockSetType.COPPER, properties), BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_TRAPDOOR.waxed().oxidized())).registerItem();

	public static final BlockHeap FUTON = BlockHeap.register(FutonBlock::new, constructor -> constructor + "_futon", BlockHeapUtil.mapForColors(() -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())), Psithurism.namespace(), BlockHeapUtil.COLORS).registerBlockItems();
	public static final BlockHeap ZABUTONS = BlockHeap.register(SlabBlock::new, constructor -> constructor + "_zabuton", BlockHeapUtil.mapForColors(() -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white())), Psithurism.namespace(), BlockHeapUtil.COLORS).registerBlockItems();
	public static final BlockHeap NOREN = BlockHeap.register(NorenBlock::new, constructor -> constructor + "_noren", BlockHeapUtil.mapForColors(() -> BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.white()).noOcclusion()), Psithurism.namespace(), BlockHeapUtil.COLORS).registerBlockItems();

	public static final Block BIRDBATH = register("birdbath", BirdbathBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)).registerItem();

	private static Block register(String path, BlockBehaviour.Properties properties) {
		return register(path, Block::new, properties);
	}

	private static <T extends Block> Block register(String path, BlockFactory<T> factory, BlockBehaviour.Properties properties) {
		return Blocks.register(ResourceKey.create(Registries.BLOCK, Psithurism.createId(path)), factory::make, properties);
	}

	public static void register(AdvancedContainer mod) {
		OxidizableBlocksRegistry.registerWeatheringCopperBlocks(new WeatheringCopperCollection<>(
			new WeatheringCopperCollection.ByState<>(COPPER_MANHOLE, EXPOSED_COPPER_MANHOLE, WEATHERED_COPPER_MANHOLE, OXIDIZED_COPPER_MANHOLE),
			new WeatheringCopperCollection.ByState<>(WAXED_COPPER_MANHOLE, WAXED_EXPOSED_COPPER_MANHOLE, WAXED_WEATHERED_COPPER_MANHOLE, WAXED_OXIDIZED_COPPER_MANHOLE)
		));

		// Until I make some modded Data Fixer thing or that it appears from FAPI or Vanilla
		BuiltInRegistries.BLOCK.addAlias(Psithurism.createId("dark_cherry_hangign_sign_wall"), Psithurism.createId("dark_cherry_hanging_sign_wall"));
	}
}
