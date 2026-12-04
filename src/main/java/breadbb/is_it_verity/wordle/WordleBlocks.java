package breadbb.is_it_verity.wordle;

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

public final class WordleBlocks {
	public static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	public static final String[] STATES = {"guess", "wrong", "correct", "elsewhere"};

	private static final List<DeferredBlock<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("wordle"));

	private WordleBlocks() {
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
		DeferredBlock<Block> correctA = null;

		for (String state : STATES) {
			for (int i = 0; i < CHARACTERS.length(); i++) {
				DeferredBlock<Block> block = register(state + "_" + Character.toLowerCase(CHARACTERS.charAt(i)));

				if (correctA == null && state.equals("correct")) {
					correctA = block;
				}
			}
		}

		DeferredBlock<Block> icon = correctA;

		Is_it_verity.TABS.register(TAB.identifier().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.wordle"))
				.icon(() -> new ItemStack(icon.get()))
				.displayItems((context, entries) -> {
					for (DeferredBlock<Block> block : REGISTERED) {
						entries.accept(block.get());
					}
				})
				.build());
	}
}
