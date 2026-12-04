package breadbb.is_it_verity.sphere;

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

import net.minecraft.world.level.material.PushReaction;

import breadbb.is_it_verity.Is_it_verity;
import net.neoforged.neoforge.registries.DeferredBlock;
import breadbb.is_it_verity.obesity.ObesityBlock;
import breadbb.is_it_verity.obesity.ObesityFillerBlock;

public final class VerityBlocks {
	private static final List<DeferredBlock<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("is_it_verity"));

	// ─── veritys ─────────────────────────────────────────────────────────────
	public static final DeferredBlock<Block> VERITY_BLOCK = register("verity");
	public static final DeferredBlock<Block> LOVITY_BLOCK = register("lovity");
	public static final DeferredBlock<Block> FALSITY_BLOCK = register("falsity");
	public static final DeferredBlock<Block> CRUELTY_BLOCK = register("cruelty");
	public static final DeferredBlock<Block> BLACK_VERITY_BLOCK = register("black_verity");
	public static final DeferredBlock<Block> GREEN_VERITY_BLOCK = register("green_verity");
	public static final DeferredBlock<Block> QUACKITY_BLOCK = register("quackity");
	public static final DeferredBlock<Block> FREAKITY_BLOCK = register("freakity");
	public static final DeferredBlock<Block> MOGGITY_BLOCK = register("moggity");
	public static final DeferredBlock<Block> POOPITY_BLOCK = register("poopity");
	public static final DeferredBlock<Block> GAYITY_BLOCK = register("gayity");
	public static final DeferredBlock<Block> OBSURITY_BLOCK = register("obsurity");
	public static final DeferredBlock<Block> POINTY_BLOCK = register("pointy");
	public static final DeferredBlock<Block> SQUARITY_BLOCK = register("squarity");
	public static final DeferredBlock<Block> PREGNACY_BLOCK = register("pregnacy");
	public static final DeferredBlock<Block> FEET_VERITY_BLOCK = register("feet_verity");
	public static final DeferredBlock<Block> KAWAIITY_BLOCK = register("kawaiity");
	public static final DeferredBlock<Block> OBESITY_FILLER = registerFiller("obesity_filler");
	public static final DeferredBlock<Block> OBESITY_BLOCK = registerObesity("obesity", 1);
	public static final DeferredBlock<Block> MEDIUM_OBESITY_BLOCK = registerObesity("medium_obesity", 2);
	public static final DeferredBlock<Block> BIG_OBESITY_BLOCK = registerObesity("big_obesity", 3);
	public static final DeferredBlock<Block> LARGE_OBESITY_BLOCK = registerObesity("large_obesity", 4);
	public static final DeferredBlock<Block> OBESE_OBESITY_BLOCK = registerObesity("obese_obesity", 5);
	// ─────────────────────────────────────────────────────────────────────────

	private VerityBlocks() {
	}

	public static DeferredBlock<Block> register(String name) {
		return register(name, defaultSettings());
	}

	public static DeferredBlock<Block> register(String name, BlockBehaviour.Properties settings) {
		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, id -> new VerityBlock(settings.setId(ResourceKey.create(Registries.BLOCK, id))));

		Is_it_verity.ITEMS.registerSimpleBlockItem(block);

		REGISTERED.add(block);
		return block;
	}

	public static DeferredBlock<Block> registerObesity(String name, int size) {
		DeferredBlock<Block> block = Is_it_verity.BLOCKS.register(name, id -> new ObesityBlock(defaultSettings().setId(ResourceKey.create(Registries.BLOCK, id)), size));

		Is_it_verity.ITEMS.registerSimpleBlockItem(block);

		REGISTERED.add(block);
		return block;
	}

	public static DeferredBlock<Block> registerFiller(String name) {
		return Is_it_verity.BLOCKS.register(name, id -> new ObesityFillerBlock(BlockBehaviour.Properties.of()
						.strength(1.0F)
						.sound(SoundType.STONE)
						.noOcclusion()
						.noTerrainParticles()
						.isSuffocating((state, level, pos) -> false)
						.isViewBlocking((state, level, pos) -> false)
						.noLootTable()
						.pushReaction(PushReaction.BLOCK).setId(ResourceKey.create(Registries.BLOCK, id))));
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
				.title(Component.translatable("itemGroup.is_it_verity.is_it_verity"))
				.icon(() -> new ItemStack(VERITY_BLOCK.get()))
				.displayItems((context, entries) -> {
					for (DeferredBlock<Block> verity : REGISTERED) {
						entries.accept(verity.get());
					}
				})
				.build());
	}
}
