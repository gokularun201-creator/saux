package org.apache.commons.compress.archivers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import org.apache.commons.compress.CompressFilterOutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ArchiveOutputStream<E extends ArchiveEntry> extends CompressFilterOutputStream<OutputStream> {
    static final int BYTE_MASK = 255;
    private long bytesWritten;
    private final byte[] oneByte;

    public boolean canWriteEntryData(ArchiveEntry archiveEntry) {
        return true;
    }

    public abstract void closeArchiveEntry() throws IOException;

    public abstract E createArchiveEntry(File file, String str) throws IOException;

    public abstract void putArchiveEntry(E e) throws IOException;

    public ArchiveOutputStream() {
        this.oneByte = new byte[1];
    }

    public ArchiveOutputStream(OutputStream outputStream) {
        super(outputStream);
        this.oneByte = new byte[1];
    }

    protected void checkFinished() throws IOException {
        if (isFinished()) {
            throw new IOException("Stream has already been finished.");
        }
    }

    protected void count(int i) {
        count(i);
    }

    protected void count(long j) {
        if (j != -1) {
            this.bytesWritten += j;
        }
    }

    public E createArchiveEntry(Path path, String str, LinkOption... linkOptionArr) throws IOException {
        return (E) createArchiveEntry(path.toFile(), str);
    }

    public long getBytesWritten() {
        return this.bytesWritten;
    }

    @Deprecated
    public int getCount() {
        return (int) this.bytesWritten;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, 1);
    }
}
