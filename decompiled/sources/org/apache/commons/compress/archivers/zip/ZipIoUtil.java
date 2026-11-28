package org.apache.commons.compress.archivers.zip;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes5.dex */
final class ZipIoUtil {
    static void writeAll(FileChannel fileChannel, ByteBuffer byteBuffer, long j) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int iRemaining = byteBuffer.remaining();
            int iWrite = fileChannel.write(byteBuffer, j);
            if (iWrite == 0) {
                Thread.yield();
            } else {
                if (iWrite < 0) {
                    throw new IOException("Failed to write all bytes in the buffer for channel=" + fileChannel + ", length=" + iRemaining + ", written=" + iWrite);
                }
                j += (long) iWrite;
            }
        }
    }

    static void writeAll(WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) throws IOException {
        while (byteBuffer.hasRemaining()) {
            int iRemaining = byteBuffer.remaining();
            int iWrite = writableByteChannel.write(byteBuffer);
            if (iWrite == 0) {
                Thread.yield();
            } else if (iWrite < 0) {
                throw new IOException("Failed to write all bytes in the buffer for channel=" + writableByteChannel + ", length=" + iRemaining + ", written=" + iWrite);
            }
        }
    }

    private ZipIoUtil() {
    }
}
