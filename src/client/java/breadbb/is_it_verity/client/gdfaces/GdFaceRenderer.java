package breadbb.is_it_verity.client.gdfaces;

import breadbb.is_it_verity.gdfaces.GdFaceBlock;
import breadbb.is_it_verity.gdfaces.GdFaceBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.phys.Vec3;

public class GdFaceRenderer implements BlockEntityRenderer<GdFaceBlockEntity> {
    public GdFaceRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(GdFaceBlockEntity face, float partialTick, PoseStack pose, MultiBufferSource buffers,
            int light, int overlay) {
        var state = face.getBlockState();
        var level = face.getLevel();
        if (level == null || !state.getValue(GdFaceBlock.LOOKING)) {
            return;
        }
        var minecraft = Minecraft.getInstance();
        var viewer = minecraft.getCameraEntity();
        float weight = face.weight(level.getGameTime(), partialTick);
        pose.pushPose();
        if (viewer != null && weight > 0.0F) {
            Vec3 offset = viewer.getEyePosition(partialTick).subtract(Vec3.atCenterOf(face.getBlockPos()));
            double flat = Math.hypot(offset.x, offset.z);
            if (flat >= 1.0E-4 || Math.abs(offset.y) >= 1.0E-4) {
                var spin = Axis.YP.rotation((float) Math.atan2(offset.z, -offset.x) * weight);
                spin.mul(Axis.ZP.rotation((float) -Math.atan2(offset.y, flat) * weight));
                pose.rotateAround(spin, 0.5F, 0.5F, 0.5F);
            }
        }
        minecraft.getBlockRenderer().renderSingleBlock(state.setValue(GdFaceBlock.LOOKING, false),
                pose, buffers, light, overlay);
        pose.popPose();
    }
}
