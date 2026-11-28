package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
abstract class RandomAccessOutputStream extends OutputStream {
    abstract long position() throws IOException;

    abstract void writeAll(byte[] bArr, int i, int i2, long j) throws IOException;

    RandomAccessOutputStream() {
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    void writeAll(byte[] bArr, long j) throws IOException {
        writeAll(bArr, 0, bArr.length, j);
    }
}
