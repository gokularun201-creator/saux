package org.apache.commons.compress.compressors.zstandard;

import com.github.luben.zstd.ZstdOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.lang3.ArrayUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ZstdCompressorOutputStream extends CompressorOutputStream<ZstdOutputStream> {

    public static final class Builder extends AbstractStreamBuilder<ZstdCompressorOutputStream, Builder> {
        private int chainLog;
        private boolean checksum;
        private boolean closeFrameOnFlush;
        private byte[] dict;
        private int hashLog;
        private int jobSize;
        private int level = ZstdConstants.ZSTD_CLEVEL_DEFAULT;
        private int minMatch;
        private int overlapLog;
        private int searchLog;
        private int strategy;
        private int targetLength;
        private int windowLog;
        private int workers;

        @Override // org.apache.commons.io.function.IOSupplier
        public ZstdCompressorOutputStream get() throws IOException {
            return new ZstdCompressorOutputStream(this);
        }

        public Builder setChainLog(int i) {
            this.chainLog = i;
            return this;
        }

        public Builder setChecksum(boolean z) {
            this.checksum = z;
            return this;
        }

        public Builder setCloseFrameOnFlush(boolean z) {
            this.closeFrameOnFlush = z;
            return this;
        }

        public Builder setDict(byte[] bArr) {
            this.dict = bArr;
            return this;
        }

        public Builder setHashLog(int i) {
            this.hashLog = i;
            return this;
        }

        public Builder setJobSize(int i) {
            this.jobSize = i;
            return this;
        }

        public Builder setLevel(int i) {
            this.level = i;
            return this;
        }

        public Builder setMinMatch(int i) {
            this.minMatch = i;
            return this;
        }

        public Builder setOverlapLog(int i) {
            this.overlapLog = i;
            return this;
        }

        public Builder setSearchLog(int i) {
            this.searchLog = i;
            return this;
        }

        public Builder setStrategy(int i) {
            this.strategy = i;
            return this;
        }

        public Builder setTargetLength(int i) {
            this.targetLength = i;
            return this;
        }

        public Builder setWindowLog(int i) {
            this.windowLog = i;
            return this;
        }

        public Builder setWorkers(int i) {
            this.workers = i;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private static ZstdOutputStream toZstdOutputStream(Builder builder) throws IOException {
        ZstdOutputStream outputStream = builder.getOutputStream();
        if (!(outputStream instanceof ZstdOutputStream)) {
            return new ZstdOutputStream(outputStream).setChainLog(builder.chainLog).setChecksum(builder.checksum).setCloseFrameOnFlush(builder.closeFrameOnFlush).setDict(builder.dict != null ? builder.dict : ArrayUtils.EMPTY_BYTE_ARRAY).setHashLog(builder.hashLog).setJobSize(builder.jobSize).setLevel(builder.level).setMinMatch(builder.minMatch).setOverlapLog(builder.overlapLog).setSearchLog(builder.searchLog).setStrategy(builder.strategy).setTargetLength(builder.targetLength).setWindowLog(builder.windowLog).setWorkers(builder.workers);
        }
        return outputStream;
    }

    private ZstdCompressorOutputStream(Builder builder) throws IOException {
        super(toZstdOutputStream(builder));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ZstdCompressorOutputStream(OutputStream outputStream) throws IOException {
        this((Builder) builder().setOutputStream(outputStream));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public ZstdCompressorOutputStream(OutputStream outputStream, int i) throws IOException {
        this(((Builder) builder().setOutputStream(outputStream)).setLevel(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z) throws IOException {
        this(((Builder) builder().setOutputStream(outputStream)).setLevel(i).setCloseFrameOnFlush(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public ZstdCompressorOutputStream(OutputStream outputStream, int i, boolean z, boolean z2) throws IOException {
        this(((Builder) builder().setOutputStream(outputStream)).setLevel(i).setCloseFrameOnFlush(z).setChecksum(z2));
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}
