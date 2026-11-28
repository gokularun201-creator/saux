package org.apache.commons.compress.compressors.xz;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.tukaani.xz.LZMA2Options;
import org.tukaani.xz.XZOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class XZCompressorOutputStream extends CompressorOutputStream<XZOutputStream> {

    public static class Builder extends AbstractStreamBuilder<XZCompressorOutputStream, Builder> {
        private LZMA2Options lzma2Options = new LZMA2Options();

        @Override // org.apache.commons.io.function.IOSupplier
        public XZCompressorOutputStream get() throws IOException {
            return new XZCompressorOutputStream(this);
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

    private XZCompressorOutputStream(Builder builder) throws IOException {
        super(new XZOutputStream(builder.getOutputStream(), builder.lzma2Options));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XZCompressorOutputStream(OutputStream outputStream) throws IOException {
        this((Builder) builder().setOutputStream(outputStream));
    }

    @Deprecated
    public XZCompressorOutputStream(OutputStream outputStream, int i) throws IOException {
        super(new XZOutputStream(outputStream, new LZMA2Options(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.apache.commons.compress.CompressFilterOutputStream
    public void finish() throws IOException {
        ((XZOutputStream) out()).finish();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}
