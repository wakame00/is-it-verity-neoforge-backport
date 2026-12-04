package breadbb.is_it_verity.custom;

import breadbb.is_it_verity.Is_it_verity;
import breadbb.is_it_verity.client.custom.PngVerityTextures;
import breadbb.is_it_verity.sphere.VerityBlocks;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.network.ConfigurationTask;
import net.minecraft.network.protocol.configuration.ServerConfigurationPacketListener;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerAboutToStartEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.network.configuration.ICustomConfigurationTask;
import net.neoforged.neoforge.network.event.RegisterConfigurationTasksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class PngVerity {
    static final String IMAGE_KEY = "verity_image";
    public static final String BLOCK_ID = "png_verity";
    private static final String CHANNEL_VERSION = "png-verity-1";

    public static final DeferredBlock<PngVerityBlock> BLOCK = Is_it_verity.BLOCKS.register(BLOCK_ID,
            () -> new PngVerityBlock(VerityBlocks.defaultSettings()));
    private static final DeferredItem<BlockItem> ITEM = Is_it_verity.ITEMS.registerSimpleBlockItem(BLOCK);
    public static final Supplier<BlockEntityType<PngVerityBlockEntity>> ENTITY =
            Is_it_verity.BLOCK_ENTITIES.register(BLOCK_ID,
                    () -> BlockEntityType.Builder.of(PngVerityBlockEntity::new, BLOCK.get()).build(null));

    private static volatile PngVerityCatalog serverCatalog = new PngVerityCatalog(List.of());

    private PngVerity() {}

    public static void init(IEventBus bus) {
        bus.addListener(PngVerity::registerNetwork);
        NeoForge.EVENT_BUS.addListener(PngVerity::load);
        bus.addListener(PngVerity::configureClient);
        NeoForge.EVENT_BUS.addListener(PngVerity::clear);
    }

    private static void registerNetwork(RegisterPayloadHandlersEvent event) {
        event.registrar(CHANNEL_VERSION).configurationToClient(
                PngVerityCatalog.TYPE, PngVerityCatalog.CODEC,
                (catalog, context) -> PngVerityTextures.replace(catalog));
    }

    private static void load(ServerAboutToStartEvent event) {
        serverCatalog = PngVerityCatalog.load(FMLPaths.CONFIGDIR.get().resolve("is_it_verity").resolve("variants"));
    }

    private static void configureClient(RegisterConfigurationTasksEvent event) {
        event.register(new SendCatalog(event.getListener(), serverCatalog));
    }

    private record SendCatalog(ServerConfigurationPacketListener listener, PngVerityCatalog catalog)
            implements ICustomConfigurationTask {
        private static final ConfigurationTask.Type TYPE =
                new ConfigurationTask.Type(Is_it_verity.id("sync_png_verity_catalog"));

        @Override
        public void run(Consumer<CustomPacketPayload> sender) {
            sender.accept(catalog);
            listener.finishCurrentTask(TYPE);
        }

        @Override
        public ConfigurationTask.Type type() {
            return TYPE;
        }
    }

    private static void clear(ServerStoppedEvent event) {
        serverCatalog = new PngVerityCatalog(List.of());
    }

    public static ItemStack stack(String imageId) {
        ItemStack stack = new ItemStack(ITEM.get());
        if (PngVerityCatalog.isId(imageId)) {
            CompoundTag tag = new CompoundTag();
            tag.putString(IMAGE_KEY, imageId);
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
            stack.set(DataComponents.ITEM_NAME, Component.translatable("item.is_it_verity.png_verity.variant", imageId));
        }
        return stack;
    }

    public static String image(ItemStack stack) {
        String id = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getString(IMAGE_KEY);
        return PngVerityCatalog.isId(id) ? id : "";
    }
}
