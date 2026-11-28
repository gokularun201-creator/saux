package org.apache.commons.compress.compressors.gzip;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import org.apache.commons.compress.compressors.CompressorOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class GzipCompressorOutputStream extends CompressorOutputStream<OutputStream> {
    private final CRC32 crc;
    private final byte[] deflateBuffer;
    private final Deflater deflater;

    public GzipCompressorOutputStream(OutputStream outputStream) throws IOException {
        this(outputStream, new GzipParameters());
    }

    public GzipCompressorOutputStream(OutputStream outputStream, GzipParameters gzipParameters) throws IOException {
        super(outputStream);
        this.crc = new CRC32();
        Deflater deflater = new Deflater(gzipParameters.getCompressionLevel(), true);
        this.deflater = deflater;
        deflater.setStrategy(gzipParameters.getDeflateStrategy());
        this.deflateBuffer = new byte[gzipParameters.getBufferSize()];
        writeMemberHeader(gzipParameters);
    }

    @Override // org.apache.commons.compress.CompressFilterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (isClosed()) {
            return;
        }
        try {
            finish();
        } finally {
            this.deflater.end();
            super.close();
        }
    }

    private void deflate() throws IOException {
        Deflater deflater = this.deflater;
        byte[] bArr = this.deflateBuffer;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            this.out.write(this.deflateBuffer, 0, iDeflate);
        }
    }

    @Override // org.apache.commons.compress.CompressFilterOutputStream
    public void finish() throws IOException {
        if (this.deflater.finished()) {
            return;
        }
        this.deflater.finish();
        while (!this.deflater.finished()) {
            deflate();
        }
        writeMemberTrailer();
        this.deflater.reset();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        checkOpen();
        if (this.deflater.finished()) {
            throw new IOException("Cannot write more data, the end of the compressed data stream has been reached.");
        }
        if (i2 > 0) {
            this.deflater.setInput(bArr, i, i2);
            while (!this.deflater.needsInput()) {
                deflate();
            }
            this.crc.update(bArr, i, i2);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) (i & 255)}, 0, 1);
    }

    private void writeC(String str, Charset charset) throws IOException {
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            this.out.write(bytes);
            this.out.write(0);
            this.crc.update(bytes);
            this.crc.update(0);
        }
    }

    private void writeMemberHeader(GzipParameters gzipParameters) throws IOException {
        String fileName = gzipParameters.getFileName();
        String comment = gzipParameters.getComment();
        byte[] byteArray = gzipParameters.getExtraField() != null ? gzipParameters.getExtraField().toByteArray() : null;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.put((byte) 31);
        byteBufferAllocate.put((byte) -117);
        byteBufferAllocate.put((byte) 8);
        byteBufferAllocate.put((byte) ((byteArray != null ? 4 : 0) | (fileName != null ? 8 : 0) | (comment != null ? 16 : 0) | (gzipParameters.getHeaderCRC() ? 2 : 0)));
        byteBufferAllocate.putInt((int) gzipParameters.getModificationInstant().getEpochSecond());
        int compressionLevel = gzipParameters.getCompressionLevel();
        if (compressionLevel == 9) {
            byteBufferAllocate.put((byte) 2);
        } else if (compressionLevel == 1) {
            byteBufferAllocate.put((byte) 4);
        } else {
            byteBufferAllocate.put((byte) 0);
        }
        byteBufferAllocate.put((byte) gzipParameters.getOperatingSystem());
        this.out.write(byteBufferAllocate.array());
        this.crc.update(byteBufferAllocate.array());
        if (byteArray != null) {
            this.out.write(byteArray.length & 255);
            this.out.write((byteArray.length >>> 8) & 255);
            this.out.write(byteArray);
            this.crc.update(byteArray.length & 255);
            this.crc.update((byteArray.length >>> 8) & 255);
            this.crc.update(byteArray);
        }
        writeC(fileName, gzipParameters.getFileNameCharset());
        writeC(comment, gzipParameters.getFileNameCharset());
        if (gzipParameters.getHeaderCRC()) {
            int value = (int) this.crc.getValue();
            this.out.write(value & 255);
            this.out.write(((65535 & value) >>> 8) & 255);
        }
        this.crc.reset();
    }

    private void writeMemberTrailer() throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt((int) this.crc.getValue());
        byteBufferAllocate.putInt(this.deflater.getTotalIn());
        this.out.write(byteBufferAllocate.array());
    }
}
