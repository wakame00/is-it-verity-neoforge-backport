package breadbb.is_it_verity.social_media;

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

public final class SocialMediaBlocks {
	private static final List<RegistryObject<Block>> REGISTERED = new ArrayList<>();

	public static final ResourceKey<CreativeModeTab> TAB =
			ResourceKey.create(Registries.CREATIVE_MODE_TAB, Is_it_verity.id("social_media"));

	// social media blocks -------------------
	public static final RegistryObject<Block> DISCORD = register("discord");
		public static final RegistryObject<Block> TIKTOK = register("tiktok");
		public static final RegistryObject<Block> INSTAGRAM = register("instagram");
		public static final RegistryObject<Block> FACEBOOK = register("facebook");
		public static final RegistryObject<Block> TWITTER = register("twitter");
		public static final RegistryObject<Block> X = register("x");
		public static final RegistryObject<Block> YOUTUBE = register("youtube");
	// ---------------------------------------

	private SocialMediaBlocks() {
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
				.title(Component.translatable("itemGroup.is_it_verity.social_media"))
				.icon(() -> new ItemStack(DISCORD.get()))
				.displayItems((context, entries) -> {
					for (RegistryObject<Block> block : REGISTERED) {
						entries.accept(block.get());
					}
				})
				.build());
	}
}
