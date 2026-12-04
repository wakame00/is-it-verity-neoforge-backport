package breadbb.is_it_verity.client.sphere;

import java.util.ArrayList;
import java.util.List;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.minecraft.util.GsonHelper;
import breadbb.is_it_verity.client.VerityGeometry;
import net.minecraftforge.client.model.geometry.IGeometryLoader;


public class SphereModelDeserializer implements IGeometryLoader<VerityGeometry> {
	public static final String TEXTURE_SLOT = "sphere";
	public static final String HORN_SLOT = "horn";
	public static final String EYE_SLOT = "eye";

	private static final int DEFAULT_RINGS = 12;
	private static final int DEFAULT_SEGMENTS = 24;
	private static final float DEFAULT_RADIUS = 0.5F;
	private static final float DEFAULT_OUTLINE = 0.0F;
	private static final float DEFAULT_TILT = 25.0F;
	private static final float DEFAULT_LENGTH = 0.15F;
	private static final float DEFAULT_WIDTH = 0.1F;
	private static final int DEFAULT_COLOR = 0xFFFFFFFF;
	private static final float DEFAULT_SIZE = 0.12F;
	private static final float DEFAULT_SINK = 1.0F;

	@Override
	public VerityGeometry read(JsonObject json, JsonDeserializationContext context) {
		int rings = Math.max(2, json.has("rings") ? json.get("rings").getAsInt() : DEFAULT_RINGS);
		int segments = Math.max(3, json.has("segments") ? json.get("segments").getAsInt() : DEFAULT_SEGMENTS);
		float radius = net.minecraft.util.Mth.clamp(json.has("radius") ? json.get("radius").getAsFloat() : DEFAULT_RADIUS,
				0.05F, 0.5F);
		float outline = net.minecraft.util.Mth.clamp(json.has("outline") ? json.get("outline").getAsFloat() : DEFAULT_OUTLINE,
				0.0F, radius * 0.5F);
        return new VerityGeometry(new SphereGeometry(TEXTURE_SLOT, HORN_SLOT, rings, segments, radius,
                outline, horns(json), eyes(json))::emit);
    }

	private static List<SphereGeometry.Horn> horns(JsonObject json) {
		List<SphereGeometry.Horn> horns = new ArrayList<>();

		if (!json.has("horns")) {
			return List.copyOf(horns);
		}

		for (JsonElement element : GsonHelper.getAsJsonArray(json, "horns")) {
			JsonObject horn = element.getAsJsonObject();
			float tilt = GsonHelper.getAsFloat(horn, "tilt", DEFAULT_TILT);
			float width = net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(horn, "width", DEFAULT_WIDTH), 0.01F, 0.5F);

			horns.add(new SphereGeometry.Horn(
					GsonHelper.getAsFloat(horn, "around", 0.0F),
					tilt,
					GsonHelper.getAsFloat(horn, "aim", tilt),
					net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(horn, "length", DEFAULT_LENGTH), 0.0F, 0.5F),
					width,
					net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(horn, "thickness", width), 0.01F, 0.5F),
					net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(horn, "taper", 0.0F), 0.0F, 0.95F),
					colour(GsonHelper.getAsString(horn, "color", ""))
			));
		}

		return List.copyOf(horns);
	}

	private static List<SphereGeometry.Eye> eyes(JsonObject json) {
		List<SphereGeometry.Eye> eyes = new ArrayList<>();

		if (!json.has("eyes")) {
			return List.copyOf(eyes);
		}

		for (JsonElement element : GsonHelper.getAsJsonArray(json, "eyes")) {
			JsonObject eye = element.getAsJsonObject();

			eyes.add(new SphereGeometry.Eye(
					GsonHelper.getAsFloat(eye, "around", 0.0F),
					GsonHelper.getAsFloat(eye, "tilt", 0.0F),
					net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(eye, "size", DEFAULT_SIZE), 0.01F, 0.5F),
					net.minecraft.util.Mth.clamp(GsonHelper.getAsFloat(eye, "sink", DEFAULT_SINK), 0.0F, 1.5F),
					GsonHelper.getAsString(eye, "texture", EYE_SLOT)
			));
		}

		return List.copyOf(eyes);
	}

	private static int colour(String value) {
		if (value.isEmpty()) {
			return DEFAULT_COLOR;
		}

		return 0xFF000000 | Integer.parseInt(value.startsWith("#") ? value.substring(1) : value, 16);
	}
}
