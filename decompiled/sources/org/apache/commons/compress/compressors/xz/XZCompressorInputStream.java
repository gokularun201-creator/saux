package org.apache.commons.compress.compressors.xz;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.input.BoundedInputStream;
import org.tukaani.xz.MemoryLimitException;
import org.tukaani.xz.SingleXZInputStream;
import org.tukaani.xz.XZ;
import org.tukaani.xz.XZInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class XZCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private final BoundedInputStream countingStream;
    private final InputStream in;

    public static class Builder extends AbstractStreamBuilder<XZCompressorInputStream, Builder> {
        private boolean decompressConcatenated;
        private int memoryLimitKiB = -1;

        @Override // org.apache.commons.io.function.IOSupplier
        public XZCompressorInputStream get() throws IOException {
            return new XZCompressorInputStream(this);
        }

        public Builder setDecompressConcatenated(boolean z) {
            this.decompressConcatenated = z;
            return this;
        }

        public Builder setMemoryLimitKiB(int i) {
            this.memoryLimitKiB = i;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static boolean matches(byte[] bArr, int i) {
        if (i < XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i2 = 0; i2 < XZ.HEADER_MAGIC.length; i2++) {
            if (bArr[i2] != XZ.HEADER_MAGIC[i2]) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private XZCompressorInputStream(Builder builder) throws IOException {
        BoundedInputStream boundedInputStream = ((BoundedInputStream.Builder) BoundedInputStream.builder().setInputStream(builder.getInputStream())).get();
        this.countingStream = boundedInputStream;
        if (builder.decompressConcatenated) {
            this.in = new XZInputStream(boundedInputStream, builder.memoryLimitKiB);
        } else {
            this.in = new SingleXZInputStream(boundedInputStream, builder.memoryLimitKiB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XZCompressorInputStream(InputStream inputStream) throws IOException {
        this((Builder) builder().setInputStream(inputStream));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public XZCompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        this(((Builder) builder().setInputStream(inputStream)).setDecompressConcatenated(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public XZCompressorInputStream(InputStream inputStream, boolean z, int i) throws IOException {
        this(((Builder) builder().setInputStream(inputStream)).setDecompressConcatenated(z).setMemoryLimitKiB(i));
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.countingStream.getCount();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = this.in.read();
            int i2 = -1;
            if (i != -1) {
                i2 = 1;
            }
            count(i2);
            return i;
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), (Throwable) e);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        try {
            int i3 = this.in.read(bArr, i, i2);
            count(i3);
            return i3;
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), (Throwable) e);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return IOUtils.skip(this.in, j);
        } catch (MemoryLimitException e) {
            throw new org.apache.commons.compress.MemoryLimitException(e.getMemoryNeeded(), e.getMemoryLimit(), (Throwable) e);
        }
    }
}
