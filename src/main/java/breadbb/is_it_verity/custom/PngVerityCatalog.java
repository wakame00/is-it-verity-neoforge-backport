package breadbb.is_it_verity.custom;

import com.mojang.logging.LogUtils;
import io.netty.handler.codec.DecoderException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.slf4j.Logger;
import breadbb.is_it_verity.Is_it_verity;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

public record PngVerityCatalog(List<Entry> entries) implements CustomPacketPayload {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final Pattern ID = Pattern.compile("[a-z0-9_-]{1,48}");
    private static final int MAX_IMAGES = 64;
    private static final int MAX_IMAGE_BYTES = 256 * 1024;
    private static final int MAX_TOTAL_BYTES = 768 * 1024;
    private static final int MAX_DIMENSION = 512;
    private static final byte[] PNG_SIGNATURE = {(byte) 137, 80, 78, 71, 13, 10, 26, 10};

    public static final Type<PngVerityCatalog> TYPE = new Type<>(Is_it_verity.id("png_verity_catalog"));
    public static final StreamCodec<FriendlyByteBuf, PngVerityCatalog> CODEC =
            StreamCodec.of((buffer, catalog) -> catalog.encode(buffer), PngVerityCatalog::decode);

    public record Entry(String id, byte[] image) {}

    public PngVerityCatalog {
        entries = List.copyOf(entries);
    }

    @Override
    public Type<PngVerityCatalog> type() {
        return TYPE;
    }

    public static boolean isId(String id) {
        return ID.matcher(id).matches();
    }

    private static boolean hasValidHeader(byte[] image) {
        if (image.length < 33 || !Arrays.equals(PNG_SIGNATURE, 0, 8, image, 0, 8)) {
            return false;
        }
        ByteBuffer header = ByteBuffer.wrap(image);
        int width = header.getInt(16);
        int height = header.getInt(20);
        return header.getInt(8) == 13 && header.getInt(12) == 0x49484452
                && width > 0 && width <= MAX_DIMENSION && height > 0 && height <= MAX_DIMENSION;
    }

    public static PngVerityCatalog load(Path directory) {
        List<Entry> entries = new ArrayList<>();
        int remaining = MAX_TOTAL_BYTES;
        try {
            Files.createDirectories(directory);
            try (var files = Files.list(directory)) {
                var candidates = files.filter(path -> Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS))
                        .filter(path -> path.getFileName().toString().endsWith(".png"))
                        .sorted().iterator();
                while (candidates.hasNext() && entries.size() < MAX_IMAGES && remaining > 0) {
                    Path path = candidates.next();
                    String name = path.getFileName().toString();
                    String id = name.substring(0, name.length() - 4);
                    if (!isId(id)) {
                        LOGGER.warn("Skipping Verity PNG with unsupported name: {}", name);
                        continue;
                    }
                    try (var input = Files.newInputStream(path, LinkOption.NOFOLLOW_LINKS)) {
                        byte[] image = input.readNBytes(Math.min(MAX_IMAGE_BYTES, remaining) + 1);
                        if (image.length > MAX_IMAGE_BYTES || image.length > remaining || !hasValidHeader(image)
                                || ImageIO.read(new ByteArrayInputStream(image)) == null) {
                            LOGGER.warn("Skipping invalid or oversized Verity PNG: {}", name);
                            continue;
                        }
                        entries.add(new Entry(id, image));
                        remaining -= image.length;
                    } catch (IOException | RuntimeException error) {
                        LOGGER.warn("Could not load Verity PNG {}", name, error);
                    }
                }
                if (candidates.hasNext()) {
                    LOGGER.warn("The Verity PNG catalog reached its file count or size limit");
                }
            }
        } catch (IOException error) {
            LOGGER.warn("Could not scan Verity PNG folder {}", directory, error);
        }
        LOGGER.info("Loaded {} custom Verity PNGs", entries.size());
        return new PngVerityCatalog(entries);
    }

    private void encode(FriendlyByteBuf buffer) {
        buffer.writeVarInt(entries.size());
        for (Entry entry : entries) {
            buffer.writeUtf(entry.id(), 48);
            buffer.writeByteArray(entry.image());
        }
    }

    private static PngVerityCatalog decode(FriendlyByteBuf buffer) {
        int count = buffer.readVarInt();
        if (count < 0 || count > MAX_IMAGES) {
            throw new DecoderException("Invalid custom Verity catalog size");
        }
        int remaining = MAX_TOTAL_BYTES;
        List<Entry> entries = new ArrayList<>(count);
        var seen = new HashSet<String>();
        for (int index = 0; index < count; index++) {
            String id = buffer.readUtf(48);
            byte[] image = buffer.readByteArray(Math.min(MAX_IMAGE_BYTES, remaining));
            if (!isId(id) || !seen.add(id) || !hasValidHeader(image)) {
                throw new DecoderException("Invalid custom Verity entry");
            }
            entries.add(new Entry(id, image));
            remaining -= image.length;
        }
        return new PngVerityCatalog(entries);
    }
}
