package breadbb.is_it_verity.client.mesh;

import breadbb.is_it_verity.client.QuadEmitter;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;




public record MeshGeometry(String textureSlot, float[] triangles) {
	private static final int STRIDE = 24;

	public void emit(QuadEmitter emitter) {
		TextureAtlasSprite sprite = emitter.sprite(textureSlot);

		for (int offset = 0; offset + STRIDE <= triangles.length; offset += STRIDE) {
			corner(emitter, 0, offset);
			corner(emitter, 1, offset);
			corner(emitter, 2, offset + 8);
			corner(emitter, 3, offset + 16);

			emitter.emit(sprite);
		}
	}

	private void corner(QuadEmitter emitter, int index, int offset) {
		emitter.pos(index, triangles[offset], triangles[offset + 1], triangles[offset + 2])
				.normal(index, triangles[offset + 3], triangles[offset + 4], triangles[offset + 5])
				.uv(index, triangles[offset + 6], triangles[offset + 7]);
	}
}
