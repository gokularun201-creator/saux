package org.apache.commons.compress.compressors.lzma;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.tukaani.xz.LZMA2Options;
import org.tukaani.xz.LZMAOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class LZMACompressorOutputStream extends CompressorOutputStream<LZMAOutputStream> {
    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    public static class Builder extends AbstractStreamBuilder<LZMACompressorOutputStream, Builder> {
        private LZMA2Options lzma2Options = new LZMA2Options();

        @Override // org.apache.commons.io.function.IOSupplier
        public LZMACompressorOutputStream get() throws IOException {
            return new LZMACompressorOutputStream(this);
        }

        public Builder setLzma2Options(LZMA2Options lZMA2Options) {
            if (lZMA2Options == null) {
                lZMA2Options = new LZMA2Options();
            }
            this.lzma2Options = lZMA2Options;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    private LZMACompressorOutputStream(Builder builder) throws IOException {
        super(new LZMAOutputStream(builder.getOutputStream(), builder.lzma2Options, -1L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LZMACompressorOutputStream(OutputStream outputStream) throws IOException {
        this((Builder) builder().setOutputStream(outputStream));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.compress.CompressFilterOutputStream
    public void finish() throws IOException {
        ((LZMAOutputStream) out()).finish();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}
