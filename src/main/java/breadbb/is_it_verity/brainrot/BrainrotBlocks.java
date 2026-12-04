package breadbb.is_it_verity.brainrot;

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
import breadbb.is_it_verity.obesity.ObesityBlock;
import breadbb.is_it_verity.sphere.VerityBlock;

public final class BrainrotBlocks {
	private static final List<DeferredBlock<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("brainrot"));

	public static final DeferredBlock<Block> SAHUR_BLOCK = registerTall("tung_tung_tung_sahur", 2);
	public static final DeferredBlock<Block> SAHUR_HEAD_BLOCK = register("tung_tung_tung_sahur_head");
	public static final DeferredBlock<Block> GUBBY_BLOCK = register("gubby");
	public static final DeferredBlock<Block> THE_HAM_BLOCK = register("the_ham");

	private BrainrotBlocks() {
	}

	public static DeferredBlock<Block> register(String name) {
		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, id -> new VerityBlock(defaultSettings().setId(ResourceKey.create(Registries.BLOCK, id))));

		return withItem(block);
	}

	public static DeferredBlock<Block> registerTall(String name, int height) {
		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, id -> new ObesityBlock(defaultSettings().setId(ResourceKey.create(Registries.BLOCK, id)), 1, height, 1));

		return withItem(block);
	}

	private static DeferredBlock<Block> withItem(DeferredBlock<Block> block) {
		Is_it_verity.ITEMS.registerSimpleBlockItem(block);

		REGISTERED.add(block);
		return block;
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.WOOD)
				.noOcclusion();
	}

	public static List<DeferredBlock<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.identifier().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.brainrot"))
				.icon(() -> new ItemStack(SAHUR_HEAD_BLOCK.get()))
				.displayItems((context, entries) -> {
					for (DeferredBlock<Block> block : REGISTERED) {
						entries.accept(block.get());
					}
				})
				.build());
	}
}
