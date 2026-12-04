package breadbb.is_it_verity.player;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import breadbb.is_it_verity.Is_it_verity;
import net.neoforged.neoforge.registries.DeferredBlock;

public final class PlayerBlocks {
	private static final List<DeferredBlock<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("player_blocks"));

	// player heads -------------------
	public static final DeferredBlock<Block> CUBIX_TUBE = register("cubix_tube");
	public static final DeferredBlock<Block> NATHANLIVE = register("nathanlive");
	public static final DeferredBlock<Block> MRTICKLES = register("mrtickles");
	public static final DeferredBlock<Block> RIVVERSS = register("rivverss");
	public static final DeferredBlock<Block> NINE2K16 = register("nine2k16");
	public static final DeferredBlock<Block> ACOLOTLGAMES = register("acolotlgames");
	public static final DeferredBlock<Block> SPINKLEDORB = register("spinkledorb");
	public static final DeferredBlock<Block> WOOSHMC = register("wooshmc");
	public static final DeferredBlock<Block> MAGMAVR = register("magmavr");
	public static final DeferredBlock<Block> ZAPRYN = register("zapryn");
	public static final DeferredBlock<Block> SEARAVIOLI = register("searavioli");
	public static final DeferredBlock<Block> ZENITHZV = register("zenithzv");
	public static final DeferredBlock<Block> ARKZ_ONNOKIA = register("arkz_onnokia");
	public static final DeferredBlock<Block> STARIAZ = register("stariaz");
	public static final DeferredBlock<Block> BABONCIA5 = register("baboncia5");
	public static final DeferredBlock<Block> FIVESYLVEON = register("5sylveon");
	public static final DeferredBlock<Block> MARS09 = register("mars09");
 	// ---------------
	private PlayerBlocks() {
	}

	public static DeferredBlock<Block> register(String name) {
		return register(name, defaultSettings());
	}

	public static DeferredBlock<Block> register(String name, BlockBehaviour.Properties settings) {
		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, id -> new Block(settings.setId(ResourceKey.create(Registries.BLOCK, id))));

		Is_it_verity.ITEMS.registerSimpleBlockItem(block);

		REGISTERED.add(block);
		return block;
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.STONE);
	}

	public static List<DeferredBlock<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.identifier().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.player_blocks"))
				.icon(() -> new ItemStack(CUBIX_TUBE.get()))
				.displayItems((context, entries) -> {
					for (DeferredBlock<Block> head : REGISTERED) {
						entries.accept(head.get());
					}
				})
				.build());
	}
}
