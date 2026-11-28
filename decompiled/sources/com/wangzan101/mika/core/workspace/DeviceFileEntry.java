package com.wangzan101.mika.core.workspace;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceFileModels.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/workspace/DeviceFileEntry;", "", "name", "", "path", "isDirectory", "", "size", "", "modifiedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)V", "getName", "()Ljava/lang/String;", "getPath", "()Z", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModifiedAt", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Long;Ljava/lang/Long;)Lcom/wangzan101/mika/core/workspace/DeviceFileEntry;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceFileEntry {
    private final boolean isDirectory;
    private final Long modifiedAt;
    private final String name;
    private final String path;
    private final Long size;

    public static /* synthetic */ DeviceFileEntry copy$default(DeviceFileEntry deviceFileEntry, String str, String str2, boolean z, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deviceFileEntry.name;
        }
        if ((i & 2) != 0) {
            str2 = deviceFileEntry.path;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            z = deviceFileEntry.isDirectory;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            l = deviceFileEntry.size;
        }
        Long l3 = l;
        if ((i & 16) != 0) {
            l2 = deviceFileEntry.modifiedAt;
        }
        return deviceFileEntry.copy(str, str3, z2, l3, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDirectory() {
        return this.isDirectory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getModifiedAt() {
        return this.modifiedAt;
    }

    public final DeviceFileEntry copy(String name, String path, boolean isDirectory, Long size, Long modifiedAt) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        return new DeviceFileEntry(name, path, isDirectory, size, modifiedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFileEntry)) {
            return false;
        }
        DeviceFileEntry deviceFileEntry = (DeviceFileEntry) other;
        return Intrinsics.areEqual(this.name, deviceFileEntry.name) && Intrinsics.areEqual(this.path, deviceFileEntry.path) && this.isDirectory == deviceFileEntry.isDirectory && Intrinsics.areEqual(this.size, deviceFileEntry.size) && Intrinsics.areEqual(this.modifiedAt, deviceFileEntry.modifiedAt);
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.isDirectory)) * 31;
        Long l = this.size;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.modifiedAt;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "DeviceFileEntry(name=" + this.name + ", path=" + this.path + ", isDirectory=" + this.isDirectory + ", size=" + this.size + ", modifiedAt=" + this.modifiedAt + ")";
    }

    public DeviceFileEntry(String name, String path, boolean z, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        this.name = name;
        this.path = path;
        this.isDirectory = z;
        this.size = l;
        this.modifiedAt = l2;
    }

    public /* synthetic */ DeviceFileEntry(String str, String str2, boolean z, Long l, Long l2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2);
    }

    public final Long getModifiedAt() {
        return this.modifiedAt;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getSize() {
        return this.size;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }
}
