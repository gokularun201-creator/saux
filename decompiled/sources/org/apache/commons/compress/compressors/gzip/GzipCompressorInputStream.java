package org.apache.commons.compress.compressors.gzip;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.UByte;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.apache.commons.compress.utils.ByteUtils;
import org.apache.commons.compress.utils.InputStreamStatistics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.build.AbstractStreamBuilder;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.input.BoundedInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class GzipCompressorInputStream extends CompressorInputStream implements InputStreamStatistics {
    private static final IOConsumer<GzipCompressorInputStream> NOOP = IOConsumer.noop();
    private final byte[] buf;
    private int bufUsed;
    private final BoundedInputStream countingStream;
    private final CRC32 crc;
    private final boolean decompressConcatenated;
    private boolean endReached;
    private final Charset fileNameCharset;
    private final InputStream in;
    private Inflater inflater;
    private final IOConsumer<GzipCompressorInputStream> onMemberEnd;
    private final IOConsumer<GzipCompressorInputStream> onMemberStart;
    private final byte[] oneByte;
    private GzipParameters parameters;

    public static class Builder extends AbstractStreamBuilder<GzipCompressorInputStream, Builder> {
        private boolean decompressConcatenated;
        private Charset fileNameCharset = GzipUtils.GZIP_ENCODING;
        private IOConsumer<GzipCompressorInputStream> onMemberEnd;
        private IOConsumer<GzipCompressorInputStream> onMemberStart;

        @Override // org.apache.commons.io.function.IOSupplier
        public GzipCompressorInputStream get() throws IOException {
            return new GzipCompressorInputStream(this);
        }

        public Builder setDecompressConcatenated(boolean z) {
            this.decompressConcatenated = z;
            return this;
        }

        public Builder setFileNameCharset(Charset charset) {
            this.fileNameCharset = charset;
            return this;
        }

        public Builder setOnMemberEnd(IOConsumer<GzipCompressorInputStream> iOConsumer) {
            this.onMemberEnd = iOConsumer;
            return this;
        }

        public Builder setOnMemberStart(IOConsumer<GzipCompressorInputStream> iOConsumer) {
            this.onMemberStart = iOConsumer;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static boolean matches(byte[] bArr, int i) {
        return i >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    private static byte[] readToNull(DataInput dataInput) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInput.readUnsignedByte();
                if (unsignedByte != 0) {
                    byteArrayOutputStream.write(unsignedByte);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private GzipCompressorInputStream(Builder builder) throws IOException {
        this.buf = new byte[8192];
        this.crc = new CRC32();
        this.inflater = new Inflater(true);
        this.oneByte = new byte[1];
        BoundedInputStream boundedInputStream = ((BoundedInputStream.Builder) BoundedInputStream.builder().setInputStream(builder.getInputStream())).get();
        this.countingStream = boundedInputStream;
        this.in = boundedInputStream.markSupported() ? boundedInputStream : new BufferedInputStream(boundedInputStream);
        this.decompressConcatenated = builder.decompressConcatenated;
        this.fileNameCharset = builder.fileNameCharset;
        this.onMemberStart = builder.onMemberStart != null ? builder.onMemberStart : NOOP;
        this.onMemberEnd = builder.onMemberEnd != null ? builder.onMemberEnd : NOOP;
        init(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GzipCompressorInputStream(InputStream inputStream) throws IOException {
        this((Builder) builder().setInputStream(inputStream));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public GzipCompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        this(((Builder) builder().setInputStream(inputStream)).setDecompressConcatenated(z));
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Inflater inflater = this.inflater;
        if (inflater != null) {
            inflater.end();
            this.inflater = null;
        }
        if (this.in != System.in) {
            this.in.close();
        }
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.countingStream.getCount();
    }

    public GzipParameters getMetaData() {
        return this.parameters;
    }

    private boolean init(boolean z) throws IOException {
        if (!z && !this.decompressConcatenated) {
            throw new IllegalStateException("Unexpected: isFirstMember and decompressConcatenated are both false.");
        }
        int i = this.in.read();
        if (i == -1 && !z) {
            return false;
        }
        if (i != 31 || this.in.read() != 139) {
            throw new IOException(z ? "Input is not in the .gz format." : "Unexpected data after a valid .gz stream.");
        }
        GzipParameters gzipParameters = new GzipParameters();
        this.parameters = gzipParameters;
        gzipParameters.setFileNameCharset(this.fileNameCharset);
        DataInputStream dataInputStream = new DataInputStream(this.in);
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte != 8) {
            throw new IOException("Unsupported compression method " + unsignedByte + " in the .gz header");
        }
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        if ((unsignedByte2 & 224) != 0) {
            throw new IOException("Reserved flags are set in the .gz header.");
        }
        this.parameters.setModificationTime(ByteUtils.fromLittleEndian((DataInput) dataInputStream, 4));
        int unsignedByte3 = dataInputStream.readUnsignedByte();
        if (unsignedByte3 == 2) {
            this.parameters.setCompressionLevel(9);
        } else if (unsignedByte3 == 4) {
            this.parameters.setCompressionLevel(1);
        } else {
            this.parameters.setCompressionLevel(-1);
        }
        this.parameters.setOperatingSystem(dataInputStream.readUnsignedByte());
        if ((unsignedByte2 & 4) != 0) {
            byte[] bArr = new byte[dataInputStream.readUnsignedByte() | (dataInputStream.readUnsignedByte() << 8)];
            dataInputStream.readFully(bArr);
            this.parameters.setExtraField(ExtraField.fromBytes(bArr));
        }
        if ((unsignedByte2 & 8) != 0) {
            this.parameters.setFileName(new String(readToNull(dataInputStream), this.parameters.getFileNameCharset()));
        }
        if ((unsignedByte2 & 16) != 0) {
            this.parameters.setComment(new String(readToNull(dataInputStream), this.parameters.getFileNameCharset()));
        }
        if ((unsignedByte2 & 2) != 0) {
            this.parameters.setHeaderCRC(true);
            dataInputStream.readShort();
        }
        this.inflater.reset();
        this.crc.reset();
        this.onMemberStart.accept(this);
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.oneByte, 0, 1) == -1) {
            return -1;
        }
        return this.oneByte[0] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (this.endReached) {
            return -1;
        }
        int i3 = 0;
        while (i2 > 0) {
            if (this.inflater.needsInput()) {
                this.in.mark(this.buf.length);
                int i4 = this.in.read(this.buf);
                this.bufUsed = i4;
                if (i4 == -1) {
                    throw new EOFException();
                }
                this.inflater.setInput(this.buf, 0, i4);
            }
            try {
                int iInflate = this.inflater.inflate(bArr, i, i2);
                this.crc.update(bArr, i, iInflate);
                i += iInflate;
                i2 -= iInflate;
                i3 += iInflate;
                count(iInflate);
                if (this.inflater.finished()) {
                    this.in.reset();
                    long remaining = this.bufUsed - this.inflater.getRemaining();
                    if (IOUtils.skip(this.in, remaining) != remaining) {
                        throw new IOException();
                    }
                    this.bufUsed = 0;
                    DataInputStream dataInputStream = new DataInputStream(this.in);
                    long jFromLittleEndian = ByteUtils.fromLittleEndian((DataInput) dataInputStream, 4);
                    if (jFromLittleEndian != this.crc.getValue()) {
                        throw new IOException("Gzip-compressed data is corrupt (CRC32 error).");
                    }
                    long jFromLittleEndian2 = ByteUtils.fromLittleEndian((DataInput) dataInputStream, 4);
                    if (jFromLittleEndian2 != (this.inflater.getBytesWritten() & 4294967295L)) {
                        throw new IOException("Gzip-compressed data is corrupt (uncompressed size mismatch).");
                    }
                    this.parameters.setTrailerCrc(jFromLittleEndian);
                    this.parameters.setTrailerISize(jFromLittleEndian2);
                    this.onMemberEnd.accept(this);
                    if (!this.decompressConcatenated || !init(false)) {
                        this.inflater.end();
                        this.inflater = null;
                        this.endReached = true;
                        if (i3 == 0) {
                            return -1;
                        }
                        return i3;
                    }
                }
            } catch (DataFormatException e) {
                throw new IOException("Gzip-compressed data is corrupt.", e);
            }
        }
        return i3;
    }
}
