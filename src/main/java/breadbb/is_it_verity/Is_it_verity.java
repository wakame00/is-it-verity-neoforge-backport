package breadbb.is_it_verity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;

import breadbb.is_it_verity.brainrot.BrainrotBlocks;
import breadbb.is_it_verity.emoji.EmojiBlocks;
import breadbb.is_it_verity.gdfaces.GdFaceBlocks;
import breadbb.is_it_verity.player.PlayerBlocks;
import breadbb.is_it_verity.social_media.SocialMediaBlocks;
import breadbb.is_it_verity.sphere.VerityBlocks;
import breadbb.is_it_verity.wordle.WordleBlocks;

@Mod(Is_it_verity.MOD_ID)
public class Is_it_verity {
	public static final String MOD_ID = "is_it_verity";

	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MOD_ID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MOD_ID);
	public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
	public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MOD_ID);
	public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);

	public Is_it_verity() {
		IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		VerityBlocks.init();
		BrainrotBlocks.init();
		PlayerBlocks.init();
		SocialMediaBlocks.init();
		WordleBlocks.init();
		GdFaceBlocks.init();
		EmojiBlocks.init();
	    BLOCKS.register(bus);
	    ITEMS.register(bus);
	    TABS.register(bus);
	    SOUNDS.register(bus);
	    BLOCK_ENTITIES.register(bus);
	}

	public static ResourceLocation id(String path) {
		return new ResourceLocation(MOD_ID, path);
	}
}
