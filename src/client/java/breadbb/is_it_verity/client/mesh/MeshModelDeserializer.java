package breadbb.is_it_verity.client.mesh;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;

import net.minecraft.util.GsonHelper;
import breadbb.is_it_verity.client.VerityGeometry;
import net.neoforged.neoforge.client.model.geometry.IGeometryLoader;


public class MeshModelDeserializer implements IGeometryLoader<VerityGeometry> {
	public static final String TEXTURE_SLOT = "skin";

	@Override
	public VerityGeometry read(JsonObject json, JsonDeserializationContext context) {
		JsonArray numbers = GsonHelper.getAsJsonArray(json, "mesh");
		float[] triangles = new float[numbers.size()];

		for (int index = 0; index < numbers.size(); index++) {
			triangles[index] = numbers.get(index).getAsFloat();
		}

        return new VerityGeometry(new MeshGeometry(TEXTURE_SLOT, triangles)::emit);
    }
}
