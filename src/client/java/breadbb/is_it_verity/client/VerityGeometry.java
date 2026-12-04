package breadbb.is_it_verity.client;

import java.util.function.Consumer;

import net.minecraft.client.resources.model.QuadCollection;
import net.minecraft.client.resources.model.UnbakedGeometry;
import net.neoforged.neoforge.client.model.AbstractUnbakedModel;
import net.neoforged.neoforge.client.model.StandardModelParameters;

public final class VerityGeometry extends AbstractUnbakedModel {
    private final Consumer<QuadEmitter> geometry;

    public VerityGeometry(StandardModelParameters parameters, Consumer<QuadEmitter> geometry) {
        super(parameters);
        this.geometry = geometry;
    }

    @Override
    public Boolean ambientOcclusion() {
        return Boolean.TRUE.equals(super.ambientOcclusion());
    }

    @Override
    public UnbakedGeometry geometry() {
        return (slots, baker, state, name) -> {
            var model = new QuadCollection.Builder();
            geometry.accept(new QuadEmitter(slots, baker, name, state.transformation(), model));
            return model.build();
        };
    }
}
