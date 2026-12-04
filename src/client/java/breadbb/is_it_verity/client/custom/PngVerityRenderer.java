package breadbb.is_it_verity.client.custom;

import breadbb.is_it_verity.custom.PngVerityBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;

import java.util.ArrayList;
import java.util.List;

public final class PngVerityRenderer implements BlockEntityRenderer<PngVerityBlockEntity> {
    private static final int RINGS = 12;
    private static final int SEGMENTS = 24;
    private static final List<Vertex> VERTICES = sphere();

    private record Vertex(float x, float y, float z, float u, float v) {}

    public PngVerityRenderer(BlockEntityRendererProvider.Context context) {}

    @Override
    public void render(PngVerityBlockEntity verity, float partialTick, PoseStack pose,
            MultiBufferSource buffers, int light, int overlay) {
        renderSphere(verity.image(), pose, buffers, light, overlay);
    }

    static void renderSphere(String id, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        VertexConsumer vertices = buffers.getBuffer(RenderType.entityCutout(PngVerityTextures.get(id)));
        PoseStack.Pose transform = pose.last();
        for (Vertex vertex : VERTICES) {
            vertices.addVertex(transform, 0.5F + vertex.x() * 0.5F,
                    0.5F + vertex.y() * 0.5F, 0.5F + vertex.z() * 0.5F)
                    .setColor(255, 255, 255, 255)
                    .setUv(vertex.u(), vertex.v())
                    .setOverlay(overlay)
                    .setLight(light)
                    .setNormal(transform, vertex.x(), vertex.y(), vertex.z());
        }
    }

    private static List<Vertex> sphere() {
        var vertices = new ArrayList<Vertex>(RINGS * SEGMENTS * 4);
        for (int ring = 0; ring < RINGS; ring++) {
            for (int segment = 0; segment < SEGMENTS; segment++) {
                vertices.add(vertex(ring, segment));
                vertices.add(vertex(ring, segment + 1));
                vertices.add(vertex(ring + 1, segment + 1));
                vertices.add(vertex(ring + 1, segment));
            }
        }
        return List.copyOf(vertices);
    }

    private static Vertex vertex(int ring, int segment) {
        float v = (float) ring / RINGS;
        float longitude = (float) segment / SEGMENTS;
        double theta = Math.PI * v;
        double phi = 2 * Math.PI * longitude;
        double ringRadius = Math.sin(theta);
        return new Vertex((float) (ringRadius * Math.cos(phi)), (float) Math.cos(theta),
                (float) (ringRadius * Math.sin(phi)), 1.0F - longitude, v);
    }
}
