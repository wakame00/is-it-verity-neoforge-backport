package breadbb.is_it_verity.client;

import java.util.function.Consumer;
import java.util.function.Function;

import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.geometry.IGeometryBakingContext;
import net.minecraftforge.client.model.geometry.IUnbakedGeometry;

public record VerityGeometry(Consumer<QuadEmitter> geometry) implements IUnbakedGeometry<VerityGeometry> {
    @Override
    public BakedModel bake(IGeometryBakingContext context, ModelBaker baker,
            Function<Material, TextureAtlasSprite> sprites, ModelState state, ItemOverrides overrides, ResourceLocation modelLocation) {
        var model = new SimpleBakedModel.Builder(false, context.useBlockLight(),
                context.isGui3d(), context.getTransforms(), overrides);
        model.particle(sprites.apply(context.getMaterial("particle")));
        geometry.accept(new QuadEmitter(context, sprites, state.getRotation(), model));
        return model.build();
    }
}
