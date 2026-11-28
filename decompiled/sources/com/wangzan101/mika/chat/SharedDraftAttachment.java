package com.wangzan101.mika.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedDraftStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "", "fileName", "", "name", "size", "", "photo", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "getFileName", "()Ljava/lang/String;", "getName", "getSize", "()J", "getPhoto", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SharedDraftAttachment {
    public static final int $stable = 0;
    private final String fileName;
    private final String name;
    private final boolean photo;
    private final long size;

    public static /* synthetic */ SharedDraftAttachment copy$default(SharedDraftAttachment sharedDraftAttachment, String str, String str2, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sharedDraftAttachment.fileName;
        }
        if ((i & 2) != 0) {
            str2 = sharedDraftAttachment.name;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            j = sharedDraftAttachment.size;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = sharedDraftAttachment.photo;
        }
        return sharedDraftAttachment.copy(str, str3, j2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPhoto() {
        return this.photo;
    }

    public final SharedDraftAttachment copy(String fileName, String name, long size, boolean photo) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SharedDraftAttachment(fileName, name, size, photo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedDraftAttachment)) {
            return false;
        }
        SharedDraftAttachment sharedDraftAttachment = (SharedDraftAttachment) other;
        return Intrinsics.areEqual(this.fileName, sharedDraftAttachment.fileName) && Intrinsics.areEqual(this.name, sharedDraftAttachment.name) && this.size == sharedDraftAttachment.size && this.photo == sharedDraftAttachment.photo;
    }

    public int hashCode() {
        return (((((this.fileName.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Boolean.hashCode(this.photo);
    }

    public String toString() {
        return "SharedDraftAttachment(fileName=" + this.fileName + ", name=" + this.name + ", size=" + this.size + ", photo=" + this.photo + ")";
    }

    public SharedDraftAttachment(String fileName, String name, long j, boolean z) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.fileName = fileName;
        this.name = name;
        this.size = j;
        this.photo = z;
    }

    public /* synthetic */ SharedDraftAttachment(String str, String str2, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? true : z);
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getPhoto() {
        return this.photo;
    }

    public final long getSize() {
        return this.size;
    }
}
