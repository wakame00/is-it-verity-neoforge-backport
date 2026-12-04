package breadbb.is_it_verity.brainrot;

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
import breadbb.is_it_verity.obesity.ObesityBlock;
import breadbb.is_it_verity.sphere.VerityBlock;

public final class BrainrotBlocks {
	private static final List<RegistryObject<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("brainrot"));

	public static final RegistryObject<Block> SAHUR_BLOCK = registerTall("tung_tung_tung_sahur", 2);
	public static final RegistryObject<Block> SAHUR_HEAD_BLOCK = register("tung_tung_tung_sahur_head");
	public static final RegistryObject<Block> GUBBY_BLOCK = register("gubby");
	public static final RegistryObject<Block> THE_HAM_BLOCK = register("the_ham");

	private BrainrotBlocks() {
	}

	public static RegistryObject<Block> register(String name) {
		RegistryObject<Block> block = Is_it_verity.BLOCKS.register(name, () -> new VerityBlock(defaultSettings()));

		return withItem(block);
	}

	public static RegistryObject<Block> registerTall(String name, int height) {
		RegistryObject<Block> block = Is_it_verity.BLOCKS.register(name, () -> new ObesityBlock(defaultSettings(), 1, height, 1));

		return withItem(block);
	}

	private static RegistryObject<Block> withItem(RegistryObject<Block> block) {
		Is_it_verity.ITEMS.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));

		REGISTERED.add(block);
		return block;
	}

	public static BlockBehaviour.Properties defaultSettings() {
		return BlockBehaviour.Properties.of()
				.strength(1.0F)
				.sound(SoundType.WOOD)
				.noOcclusion();
	}

	public static List<RegistryObject<Block>> registered() {
		return List.copyOf(REGISTERED);
	}

	public static void init() {
		Is_it_verity.TABS.register(TAB.location().getPath(), () -> CreativeModeTab.builder()
				.title(Component.translatable("itemGroup.is_it_verity.brainrot"))
				.icon(() -> new ItemStack(SAHUR_HEAD_BLOCK.get()))
				.displayItems((context, entries) -> {
					for (RegistryObject<Block> block : REGISTERED) {
						entries.accept(block.get());
					}
				})
				.build());
	}
}
