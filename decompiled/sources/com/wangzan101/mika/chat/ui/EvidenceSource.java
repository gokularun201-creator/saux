package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatEvidence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/ui/EvidenceSource;", "", "place", "", "screenshots", "", "", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPlace", "()Ljava/lang/String;", "getScreenshots", "()Ljava/util/List;", "getItems", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EvidenceSource {
    public static final int $stable = 8;
    private final List<String> items;
    private final String place;
    private final List<Integer> screenshots;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EvidenceSource copy$default(EvidenceSource evidenceSource, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = evidenceSource.place;
        }
        if ((i & 2) != 0) {
            list = evidenceSource.screenshots;
        }
        if ((i & 4) != 0) {
            list2 = evidenceSource.items;
        }
        return evidenceSource.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlace() {
        return this.place;
    }

    public final List<Integer> component2() {
        return this.screenshots;
    }

    public final List<String> component3() {
        return this.items;
    }

    public final EvidenceSource copy(String place, List<Integer> screenshots, List<String> items) {
        Intrinsics.checkNotNullParameter(screenshots, "screenshots");
        Intrinsics.checkNotNullParameter(items, "items");
        return new EvidenceSource(place, screenshots, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvidenceSource)) {
            return false;
        }
        EvidenceSource evidenceSource = (EvidenceSource) other;
        return Intrinsics.areEqual(this.place, evidenceSource.place) && Intrinsics.areEqual(this.screenshots, evidenceSource.screenshots) && Intrinsics.areEqual(this.items, evidenceSource.items);
    }

    public int hashCode() {
        String str = this.place;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.screenshots.hashCode()) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "EvidenceSource(place=" + this.place + ", screenshots=" + this.screenshots + ", items=" + this.items + ")";
    }

    public EvidenceSource(String str, List<Integer> screenshots, List<String> items) {
        Intrinsics.checkNotNullParameter(screenshots, "screenshots");
        Intrinsics.checkNotNullParameter(items, "items");
        this.place = str;
        this.screenshots = screenshots;
        this.items = items;
    }

    public /* synthetic */ EvidenceSource(String str, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<String> getItems() {
        return this.items;
    }

    public final String getPlace() {
        return this.place;
    }

    public final List<Integer> getScreenshots() {
        return this.screenshots;
    }
}
