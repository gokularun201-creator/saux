package org.tukaani.xz;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
interface FilterDecoder extends FilterCoder {
    InputStream getInputStream(InputStream inputStream, ArrayCache arrayCache);

    int getMemoryUsage();
}
