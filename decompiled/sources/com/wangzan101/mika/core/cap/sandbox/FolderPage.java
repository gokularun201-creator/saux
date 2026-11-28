package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/FolderPage;", "", "entries", "", "Lcom/wangzan101/mika/core/cap/sandbox/FolderEntry;", "truncated", "", "<init>", "(Ljava/util/List;Z)V", "getEntries", "()Ljava/util/List;", "getTruncated", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FolderPage {
    private final List<FolderEntry> entries;
    private final boolean truncated;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FolderPage copy$default(FolderPage folderPage, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = folderPage.entries;
        }
        if ((i & 2) != 0) {
            z = folderPage.truncated;
        }
        return folderPage.copy(list, z);
    }

    public final List<FolderEntry> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final FolderPage copy(List<FolderEntry> entries, boolean truncated) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new FolderPage(entries, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderPage)) {
            return false;
        }
        FolderPage folderPage = (FolderPage) other;
        return Intrinsics.areEqual(this.entries, folderPage.entries) && this.truncated == folderPage.truncated;
    }

    public int hashCode() {
        return (this.entries.hashCode() * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "FolderPage(entries=" + this.entries + ", truncated=" + this.truncated + ")";
    }

    public FolderPage(List<FolderEntry> entries, boolean z) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
        this.truncated = z;
    }

    public /* synthetic */ FolderPage(List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z);
    }

    public final List<FolderEntry> getEntries() {
        return this.entries;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }
}
