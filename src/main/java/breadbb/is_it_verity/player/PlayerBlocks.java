package breadbb.is_it_verity.player;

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

import breadbb.is_it_verity.Is_it_verity;
import net.minecraftforge.registries.RegistryObject;

public final class PlayerBlocks {
	private static final List<RegistryObject<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("player_blocks"));

	// player heads -------------------
	public static final RegistryObject<Block> CUBIX_TUBE = register("cubix_tube");
	public static final RegistryObject<Block> NATHANLIVE = register("nathanlive");
	public static final RegistryObject<Block> MRTICKLES = register("mrtickles");
	public static final RegistryObject<Block> RIVVERSS = register("rivverss");
	public static final RegistryObject<Block> NINE2K16 = register("nine2k16");
	public static final RegistryObject<Block> ACOLOTLGAMES = register("acolotlgames");
	public static final RegistryObject<Block> SPINKLEDORB = register("spinkledorb");
	public static final RegistryObject<Block> WOOSHMC = register("wooshmc");
	public static final RegistryObject<Block> MAGMAVR = register("magmavr");
	public static final RegistryObject<Block> ZAPRYN = register("zapryn");
	public static final RegistryObject<Block> SEARAVIOLI = register("searavioli");
	public static final RegistryObject<Block> ZENITHZV = register("zenithzv");
	public static final RegistryObject<Block> ARKZ_ONNOKIA = register("arkz_onnokia");
	public static final RegistryObject<Block> STARIAZ = register("stariaz");
	public static final RegistryObject<Block> BABONCIA5 = register("baboncia5");
	public static final RegistryObject<Block> FIVESYLVEON = register("5sylveon");
	public static final RegistryObject<Block> MARS09 = register("mars09");
 	// ---------------
	private PlayerBlocks() {
	}

	public static RegistryObject<Block> register(String name) {
		return register(name, defaultSettings());
	}

	public static RegistryObject<Block> register(String name, BlockBehaviour.Properties settings) {
		RegistryObject<Block> block = Is_it_verity.BLOCKS.register(name, () -> new Block(settings));

		Is_it_verity.ITEMS.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));

		REGISTERED.add(block);
		return block;
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.STONE);
	}

	public static List<RegistryObject<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.location().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.player_blocks"))
				.icon(() -> new ItemStack(CUBIX_TUBE.get()))
				.displayItems((context, entries) -> {
					for (RegistryObject<Block> head : REGISTERED) {
						entries.accept(head.get());
					}
				})
				.build());
	}
}
