package org.apache.commons.compress.archivers.zip;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.commons.io.Charsets;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ZipEncodingHelper {
    static final ZipEncoding ZIP_ENCODING_UTF_8 = getZipEncoding(StandardCharsets.UTF_8);

    public static ZipEncoding getZipEncoding(Charset charset) {
        return new NioZipEncoding(Charsets.toCharset(charset));
    }

    public static ZipEncoding getZipEncoding(String str) {
        return new NioZipEncoding(toSafeCharset(str));
    }

    static ByteBuffer growBufferBy(ByteBuffer byteBuffer, int i) {
        byteBuffer.limit(byteBuffer.position());
        byteBuffer.rewind();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.capacity() + i);
        byteBufferAllocate.put(byteBuffer);
        return byteBufferAllocate;
    }

    static boolean isUTF8(Charset charset) {
        return isUTF8Alias(Charsets.toCharset(charset).name());
    }

    private static boolean isUTF8Alias(final String str) {
        if (!StandardCharsets.UTF_8.name().equalsIgnoreCase(str)) {
            Stream<String> stream = StandardCharsets.UTF_8.aliases().stream();
            Objects.requireNonNull(str);
            if (!stream.anyMatch(new Predicate() { // from class: org.apache.commons.compress.archivers.zip.ZipEncodingHelper$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return str.equalsIgnoreCase((String) obj);
                }
            })) {
                return false;
            }
        }
        return true;
    }

    private static Charset toSafeCharset(String str) {
        try {
            return Charsets.toCharset(str);
        } catch (IllegalArgumentException | NullPointerException unused) {
            return Charset.defaultCharset();
        }
    }
}
