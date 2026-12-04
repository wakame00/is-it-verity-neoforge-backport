package breadbb.is_it_verity.sphere;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.minecraft.world.level.material.PushReaction;

import breadbb.is_it_verity.Is_it_verity;
import net.minecraftforge.registries.RegistryObject;
import breadbb.is_it_verity.obesity.ObesityBlock;
import breadbb.is_it_verity.obesity.ObesityFillerBlock;

public final class VerityBlocks {
	private static final List<RegistryObject<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("is_it_verity"));

	// ─── veritys ─────────────────────────────────────────────────────────────
	public static final RegistryObject<Block> VERITY_BLOCK = register("verity");
	public static final RegistryObject<Block> LOVITY_BLOCK = register("lovity");
	public static final RegistryObject<Block> FALSITY_BLOCK = register("falsity");
	public static final RegistryObject<Block> CRUELTY_BLOCK = register("cruelty");
	public static final RegistryObject<Block> BLACK_VERITY_BLOCK = register("black_verity");
	public static final RegistryObject<Block> GREEN_VERITY_BLOCK = register("green_verity");
	public static final RegistryObject<Block> QUACKITY_BLOCK = register("quackity");
	public static final RegistryObject<Block> FREAKITY_BLOCK = register("freakity");
	public static final RegistryObject<Block> MOGGITY_BLOCK = register("moggity");
	public static final RegistryObject<Block> POOPITY_BLOCK = register("poopity");
	public static final RegistryObject<Block> GAYITY_BLOCK = register("gayity");
	public static final RegistryObject<Block> OBSURITY_BLOCK = register("obsurity");
	public static final RegistryObject<Block> POINTY_BLOCK = register("pointy");
	public static final RegistryObject<Block> SQUARITY_BLOCK = register("squarity");
	public static final RegistryObject<Block> PREGNACY_BLOCK = register("pregnacy");
	public static final RegistryObject<Block> FEET_VERITY_BLOCK = register("feet_verity");
	public static final RegistryObject<Block> KAWAIITY_BLOCK = register("kawaiity");
	public static final RegistryObject<Block> OBESITY_FILLER = registerFiller("obesity_filler");
	public static final RegistryObject<Block> OBESITY_BLOCK = registerObesity("obesity", 1);
	public static final RegistryObject<Block> MEDIUM_OBESITY_BLOCK = registerObesity("medium_obesity", 2);
	public static final RegistryObject<Block> BIG_OBESITY_BLOCK = registerObesity("big_obesity", 3);
	public static final RegistryObject<Block> LARGE_OBESITY_BLOCK = registerObesity("large_obesity", 4);
	public static final RegistryObject<Block> OBESE_OBESITY_BLOCK = registerObesity("obese_obesity", 5);
	// ─────────────────────────────────────────────────────────────────────────

	private VerityBlocks() {
	}

	public static RegistryObject<Block> register(String name) {
		return register(name, defaultSettings());
	}

	public static RegistryObject<Block> register(String name, BlockBehaviour.Properties settings) {
		RegistryObject<Block> block = Is_it_verity.BLOCKS.register(name, () -> new VerityBlock(settings));

		Is_it_verity.ITEMS.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));

		REGISTERED.add(block);
		return block;
	}

	public static RegistryObject<Block> registerObesity(String name, int size) {
		RegistryObject<Block> block = Is_it_verity.BLOCKS.register(name, () -> new ObesityBlock(defaultSettings(), size));

		Is_it_verity.ITEMS.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));

		REGISTERED.add(block);
		return block;
	}

	public static RegistryObject<Block> registerFiller(String name) {
		return Is_it_verity.BLOCKS.register(name, () -> new ObesityFillerBlock(BlockBehaviour.Properties.of()
						.strength(1.0F)
						.sound(SoundType.STONE)
						.noOcclusion()
						.isSuffocating((state, level, pos) -> false)
						.isViewBlocking((state, level, pos) -> false)
						.noLootTable()
						.pushReaction(PushReaction.BLOCK)));
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.STONE)
				.noOcclusion();
	}

	public static List<RegistryObject<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.location().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.is_it_verity"))
				.icon(() -> new ItemStack(VERITY_BLOCK.get()))
				.displayItems((context, entries) -> {
					for (RegistryObject<Block> verity : REGISTERED) {
						entries.accept(verity.get());
					}
				})
				.build());
	}
}
