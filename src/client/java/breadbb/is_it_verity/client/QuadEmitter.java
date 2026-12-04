package breadbb.is_it_verity.client;

import java.util.Arrays;

import org.joml.Vector3f;
import com.mojang.math.Transformation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.TextureSlots;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.QuadCollection;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.client.model.pipeline.QuadBakingVertexConsumer;

public final class QuadEmitter {
    private final TextureSlots slots;
    private final ModelBaker bakerContext;
    private final ModelDebugName modelName;
    private final Transformation rotation;
    private final QuadCollection.Builder model;
    private final QuadBakingVertexConsumer baker = new QuadBakingVertexConsumer();
    private final Vector3f[] positions = new Vector3f[4];
    private final Vector3f[] normals = new Vector3f[4];
    private final float[] u = new float[4];
    private final float[] v = new float[4];
    private final int[] colors = new int[4];

    public QuadEmitter(TextureSlots slots, ModelBaker bakerContext, ModelDebugName modelName,
            Transformation rotation, QuadCollection.Builder model) {
        this.slots = slots;
        this.bakerContext = bakerContext;
        this.modelName = modelName;
        this.rotation = rotation;
        this.model = model;
        Arrays.fill(colors, -1);
        // Vanilla shades baked quads by cardinal direction, creating hard bands on curved surfaces.
        baker.setShade(false);
        baker.setHasAmbientOcclusion(false);
    }

    public TextureAtlasSprite sprite(String slot) {
        return bakerContext.sprites().resolveSlot(slots, slot, modelName);
    }

    public TextureAtlasSprite sprite(String slot, TextureAtlasSprite fallback) {
        return slots.getMaterial(slot) != null ? sprite(slot) : fallback;
    }

    public QuadEmitter pos(int index, float x, float y, float z) {
        positions[index] = new Vector3f(x, y, z);
        return this;
    }

    public QuadEmitter normal(int index, float x, float y, float z) {
        normals[index] = new Vector3f(x, y, z);
        return this;
    }

    public QuadEmitter uv(int index, float x, float y) {
        u[index] = x;
        v[index] = y;
        return this;
    }

    public void color(int first, int second, int third, int fourth) {
        colors[0] = first;
        colors[1] = second;
        colors[2] = third;
        colors[3] = fourth;
    }

    public void emit(TextureAtlasSprite sprite) {
        baker.setSprite(sprite);
        Vector3f averageNormal = new Vector3f();
        for (int index = 0; index < 4; index++) {
            Vector3f pos = positions[index].sub(0.5F, 0.5F, 0.5F);
            rotation.getMatrix().transformPosition(pos);
            pos.add(0.5F, 0.5F, 0.5F);
            Vector3f normal = normals[index];
            rotation.getMatrix().transformDirection(normal);
            averageNormal.add(normal);
            int color = colors[index];
            baker.addVertex(pos.x, pos.y, pos.z)
                    .setNormal(normal.x, normal.y, normal.z)
                    .setColor(color >> 16 & 255, color >> 8 & 255, color & 255, color >>> 24)
                    .setUv(sprite.getU(u[index]), sprite.getV(v[index]));
        }
        baker.setDirection(Direction.getApproximateNearest(averageNormal.x, averageNormal.y, averageNormal.z));
        model.addUnculledFace(baker.bakeQuad());
        Arrays.fill(colors, -1);
    }
}
