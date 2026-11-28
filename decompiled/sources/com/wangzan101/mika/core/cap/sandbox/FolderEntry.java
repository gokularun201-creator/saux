package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/FolderEntry;", "", "path", "", "name", "directory", "", "writable", "size", "", "displayLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Long;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getName", "getDirectory", "()Z", "getWritable", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDisplayLocation", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Long;Ljava/lang/String;)Lcom/wangzan101/mika/core/cap/sandbox/FolderEntry;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FolderEntry {
    private final boolean directory;
    private final String displayLocation;
    private final String name;
    private final String path;
    private final Long size;
    private final boolean writable;

    public static /* synthetic */ FolderEntry copy$default(FolderEntry folderEntry, String str, String str2, boolean z, boolean z2, Long l, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = folderEntry.path;
        }
        if ((i & 2) != 0) {
            str2 = folderEntry.name;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            z = folderEntry.directory;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = folderEntry.writable;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            l = folderEntry.size;
        }
        Long l2 = l;
        if ((i & 32) != 0) {
            str3 = folderEntry.displayLocation;
        }
        return folderEntry.copy(str, str4, z3, z4, l2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDirectory() {
        return this.directory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWritable() {
        return this.writable;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayLocation() {
        return this.displayLocation;
    }

    public final FolderEntry copy(String path, String name, boolean directory, boolean writable, Long size, String displayLocation) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        return new FolderEntry(path, name, directory, writable, size, displayLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderEntry)) {
            return false;
        }
        FolderEntry folderEntry = (FolderEntry) other;
        return Intrinsics.areEqual(this.path, folderEntry.path) && Intrinsics.areEqual(this.name, folderEntry.name) && this.directory == folderEntry.directory && this.writable == folderEntry.writable && Intrinsics.areEqual(this.size, folderEntry.size) && Intrinsics.areEqual(this.displayLocation, folderEntry.displayLocation);
    }

    public int hashCode() {
        int iHashCode = ((((((this.path.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.directory)) * 31) + Boolean.hashCode(this.writable)) * 31;
        Long l = this.size;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.displayLocation;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FolderEntry(path=" + this.path + ", name=" + this.name + ", directory=" + this.directory + ", writable=" + this.writable + ", size=" + this.size + ", displayLocation=" + this.displayLocation + ")";
    }

    public FolderEntry(String path, String name, boolean z, boolean z2, Long l, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        this.path = path;
        this.name = name;
        this.directory = z;
        this.writable = z2;
        this.size = l;
        this.displayLocation = str;
    }

    public /* synthetic */ FolderEntry(String str, String str2, boolean z, boolean z2, Long l, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : str3);
    }

    public final boolean getDirectory() {
        return this.directory;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getWritable() {
        return this.writable;
    }

    public final String getDisplayLocation() {
        return this.displayLocation;
    }

    public final Long getSize() {
        return this.size;
    }
}
