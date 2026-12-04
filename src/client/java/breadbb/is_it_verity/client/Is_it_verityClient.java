package breadbb.is_it_verity.client;

import breadbb.is_it_verity.Is_it_verity;
import breadbb.is_it_verity.custom.PngVerity;
import breadbb.is_it_verity.client.custom.PngVerityRenderer;
import breadbb.is_it_verity.client.custom.PngVerityItemRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import breadbb.is_it_verity.client.mesh.MeshModelDeserializer;
import breadbb.is_it_verity.client.sphere.SphereModelDeserializer;
import breadbb.is_it_verity.client.gdfaces.GdFaceRenderer;
import breadbb.is_it_verity.gdfaces.GdFaceBlocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@EventBusSubscriber(modid = Is_it_verity.MOD_ID, value = Dist.CLIENT)
public final class Is_it_verityClient {
    @SubscribeEvent
    public static void registerLoaders(ModelEvent.RegisterGeometryLoaders event) {
        event.register(Is_it_verity.id("mesh"), new MeshModelDeserializer());
        event.register(Is_it_verity.id("sphere"), new SphereModelDeserializer());
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(GdFaceBlocks.BLOCK_ENTITY.get(), GdFaceRenderer::new);
        event.registerBlockEntityRenderer(PngVerity.ENTITY.get(), PngVerityRenderer::new);
    }

    @SubscribeEvent
    public static void registerItemRenderer(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            private BlockEntityWithoutLevelRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (renderer == null) {
                    renderer = new PngVerityItemRenderer(Minecraft.getInstance());
                }
                return renderer;
            }
        }, PngVerity.BLOCK.get().asItem());
    }
}
