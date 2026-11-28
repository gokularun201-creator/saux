package org.apache.commons.compress.compressors;

import java.io.OutputStream;
import org.apache.commons.compress.CompressFilterOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CompressorOutputStream<T extends OutputStream> extends CompressFilterOutputStream<T> {
    public CompressorOutputStream() {
    }

    public CompressorOutputStream(T t) {
        super(t);
    }
}
