package breadbb.is_it_verity.client.custom;

import breadbb.is_it_verity.Is_it_verity;
import breadbb.is_it_verity.custom.PngVerity;
import breadbb.is_it_verity.custom.PngVerityCatalog;
import breadbb.is_it_verity.sphere.VerityBlocks;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@EventBusSubscriber(modid = Is_it_verity.MOD_ID, value = Dist.CLIENT)
public final class PngVerityTextures {
    private static final ResourceLocation DEFAULT = Is_it_verity.id("textures/block/verity/verity.png");
    private static final Map<String, ResourceLocation> TEXTURES = new LinkedHashMap<>();

    private PngVerityTextures() {}

    public static ResourceLocation get(String id) {
        return TEXTURES.getOrDefault(id, DEFAULT);
    }

    public static void replace(PngVerityCatalog catalog) {
        clear();
        var manager = Minecraft.getInstance().getTextureManager();
        for (var entry : catalog.entries()) {
            ResourceLocation id = Is_it_verity.id("runtime/verity/" + entry.id());
            try {
                NativeImage image = NativeImage.read(new ByteArrayInputStream(entry.image()));
                manager.register(id, new DynamicTexture(image));
                TEXTURES.put(entry.id(), id);
            } catch (IOException | RuntimeException error) {
                LogUtils.getLogger().warn("Could not decode custom Verity PNG {}", entry.id(), error);
            }
        }
    }

    private static void clear() {
        var manager = Minecraft.getInstance().getTextureManager();
        TEXTURES.values().forEach(manager::release);
        TEXTURES.clear();
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        clear();
    }

    @SubscribeEvent
    public static void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(VerityBlocks.TAB)) {
            TEXTURES.keySet().forEach(id -> event.accept(PngVerity.stack(id)));
        }
    }
}
