package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/export/DirectoryExportSink;", "Lcom/wangzan101/mika/core/export/ExportSink;", "root", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/OutputStream;", "path", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DirectoryExportSink implements ExportSink {
    private final File root;

    public DirectoryExportSink(File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
    }

    @Override // com.wangzan101.mika.core.export.ExportSink
    public OutputStream open(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(this.root, ExportNames.INSTANCE.entryPath(path));
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        return new FileOutputStream(file);
    }
}
