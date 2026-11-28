package com.wangzan101.mika.core.workspace;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/workspace/DeviceFileImport;", "", "path", "", "size", "", "<init>", "(Ljava/lang/String;J)V", "getPath", "()Ljava/lang/String;", "getSize", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceFileImport {
    private final String path;
    private final long size;

    public static /* synthetic */ DeviceFileImport copy$default(DeviceFileImport deviceFileImport, String str, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceFileImport.path;
        }
        if ((i & 2) != 0) {
            j = deviceFileImport.size;
        }
        return deviceFileImport.copy(str, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final DeviceFileImport copy(String path, long size) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new DeviceFileImport(path, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFileImport)) {
            return false;
        }
        DeviceFileImport deviceFileImport = (DeviceFileImport) other;
        return Intrinsics.areEqual(this.path, deviceFileImport.path) && this.size == deviceFileImport.size;
    }

    public int hashCode() {
        return (this.path.hashCode() * 31) + Long.hashCode(this.size);
    }

    public String toString() {
        return "DeviceFileImport(path=" + this.path + ", size=" + this.size + ")";
    }

    public DeviceFileImport(String path, long j) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.size = j;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getSize() {
        return this.size;
    }
}
