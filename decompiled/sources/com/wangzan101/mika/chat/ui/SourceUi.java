package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SourceViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/chat/ui/SourceUi;", "", "legacyText", "", "entries", "", "Lcom/wangzan101/mika/chat/ui/SourceEntry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLegacyText", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SourceUi {
    public static final int $stable = 8;
    private final List<SourceEntry> entries;
    private final String legacyText;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SourceUi copy$default(SourceUi sourceUi, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sourceUi.legacyText;
        }
        if ((i & 2) != 0) {
            list = sourceUi.entries;
        }
        return sourceUi.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLegacyText() {
        return this.legacyText;
    }

    public final List<SourceEntry> component2() {
        return this.entries;
    }

    public final SourceUi copy(String legacyText, List<SourceEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new SourceUi(legacyText, entries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceUi)) {
            return false;
        }
        SourceUi sourceUi = (SourceUi) other;
        return Intrinsics.areEqual(this.legacyText, sourceUi.legacyText) && Intrinsics.areEqual(this.entries, sourceUi.entries);
    }

    public int hashCode() {
        String str = this.legacyText;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.entries.hashCode();
    }

    public String toString() {
        return "SourceUi(legacyText=" + this.legacyText + ", entries=" + this.entries + ")";
    }

    public SourceUi(String str, List<SourceEntry> entries) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.legacyText = str;
        this.entries = entries;
    }

    public final List<SourceEntry> getEntries() {
        return this.entries;
    }

    public final String getLegacyText() {
        return this.legacyText;
    }
}
