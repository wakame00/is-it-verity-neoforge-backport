package breadbb.is_it_verity.client.custom;

import breadbb.is_it_verity.custom.PngVerity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public final class PngVerityItemRenderer extends BlockEntityWithoutLevelRenderer {
    public PngVerityItemRenderer(Minecraft minecraft) {
        super(minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack pose,
            MultiBufferSource buffers, int light, int overlay) {
        PngVerityRenderer.renderSphere(PngVerity.image(stack), pose, buffers, light, overlay);
    }
}
