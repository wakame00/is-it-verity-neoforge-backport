package breadbb.is_it_verity.gdfaces;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import breadbb.is_it_verity.Is_it_verity;
import net.neoforged.neoforge.registries.DeferredBlock;

public final class GdFaceBlocks {
	private static final List<DeferredBlock<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("gd_faces"));

	public static final DeferredBlock<Block> UNRATED = register("gd_unrated", 47);
	public static final DeferredBlock<Block> AUTO = register("gd_auto", 74);
	public static final DeferredBlock<Block> EASY = register("gd_easy", 75);
	public static final DeferredBlock<Block> NORMAL = register("gd_normal", 72);
	public static final DeferredBlock<Block> HARD = register("gd_hard", 74);
	public static final DeferredBlock<Block> HARDER = register("gd_harder", 76);
	public static final DeferredBlock<Block> INSANE = register("gd_insane", 79);
	public static final DeferredBlock<Block> EASY_DEMON = register("gd_easy_demon", 89);
	public static final DeferredBlock<Block> MEDIUM_DEMON = register("gd_medium_demon", 62);
	public static final DeferredBlock<Block> HARD_DEMON = register("gd_hard_demon", 124);
	public static final DeferredBlock<Block> INSANE_DEMON = register("gd_insane_demon", 72);
	public static final DeferredBlock<Block> EXTREME_DEMON = register("gd_extreme_demon", 108);

	public static final java.util.function.Supplier<BlockEntityType<GdFaceBlockEntity>> BLOCK_ENTITY =
			Is_it_verity.BLOCK_ENTITIES.register("gd_face", () -> new BlockEntityType<>(
					GdFaceBlockEntity::new, REGISTERED.stream().map(DeferredBlock::get).toArray(Block[]::new)
			));

	private GdFaceBlocks() {
	}

	public static DeferredBlock<Block> register(String name, int soundTicks) {
		return register(name, soundTicks, defaultSettings());
	}

	public static DeferredBlock<Block> register(String name, int soundTicks, BlockBehaviour.Properties settings) {

		var id = Is_it_verity.id(name);
		var sound = Is_it_verity.SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(id));

		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, blockId -> new GdFaceBlock(settings.setId(ResourceKey.create(Registries.BLOCK, blockId)), sound, soundTicks));

		Is_it_verity.ITEMS.registerSimpleBlockItem(block);

		REGISTERED.add(block);
		return block;
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.STONE)
				.noOcclusion();
	}

	public static List<DeferredBlock<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.identifier().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.gd_faces"))
				.icon(() -> new ItemStack(EXTREME_DEMON.get()))
				.displayItems((context, entries) -> {
					for (DeferredBlock<Block> face : REGISTERED) {
						entries.accept(face.get());
					}
				})
				.build());
	}
}
