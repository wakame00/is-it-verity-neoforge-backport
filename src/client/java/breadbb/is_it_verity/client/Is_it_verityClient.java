package breadbb.is_it_verity.client;

import breadbb.is_it_verity.Is_it_verity;
import breadbb.is_it_verity.client.mesh.MeshModelDeserializer;
import breadbb.is_it_verity.client.sphere.SphereModelDeserializer;
import breadbb.is_it_verity.client.gdfaces.GdFaceRenderer;
import breadbb.is_it_verity.gdfaces.GdFaceBlocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;

@EventBusSubscriber(modid = Is_it_verity.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class Is_it_verityClient {
    @SubscribeEvent
    public static void registerLoaders(ModelEvent.RegisterGeometryLoaders event) {
        event.register("mesh", new MeshModelDeserializer());
        event.register("sphere", new SphereModelDeserializer());
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(GdFaceBlocks.BLOCK_ENTITY.get(), GdFaceRenderer::new);
    }
}
