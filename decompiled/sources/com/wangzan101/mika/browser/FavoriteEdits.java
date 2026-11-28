package com.wangzan101.mika.browser;

import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Favorites.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/browser/FavoriteEdits;", "", "pinned", "", "", "hidden", "", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "getPinned", "()Ljava/util/List;", "getHidden", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FavoriteEdits {
    public static final int $stable = 8;
    private final Set<String> hidden;
    private final List<String> pinned;

    /* JADX WARN: Multi-variable type inference failed */
    public FavoriteEdits() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteEdits copy$default(FavoriteEdits favoriteEdits, List list, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = favoriteEdits.pinned;
        }
        if ((i & 2) != 0) {
            set = favoriteEdits.hidden;
        }
        return favoriteEdits.copy(list, set);
    }

    public final List<String> component1() {
        return this.pinned;
    }

    public final Set<String> component2() {
        return this.hidden;
    }

    public final FavoriteEdits copy(List<String> pinned, Set<String> hidden) {
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(hidden, "hidden");
        return new FavoriteEdits(pinned, hidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FavoriteEdits)) {
            return false;
        }
        FavoriteEdits favoriteEdits = (FavoriteEdits) other;
        return Intrinsics.areEqual(this.pinned, favoriteEdits.pinned) && Intrinsics.areEqual(this.hidden, favoriteEdits.hidden);
    }

    public int hashCode() {
        return (this.pinned.hashCode() * 31) + this.hidden.hashCode();
    }

    public String toString() {
        return "FavoriteEdits(pinned=" + this.pinned + ", hidden=" + this.hidden + ")";
    }

    public FavoriteEdits(List<String> pinned, Set<String> hidden) {
        Intrinsics.checkNotNullParameter(pinned, "pinned");
        Intrinsics.checkNotNullParameter(hidden, "hidden");
        this.pinned = pinned;
        this.hidden = hidden;
    }

    public /* synthetic */ FavoriteEdits(List list, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? SetsKt.emptySet() : set);
    }

    public final Set<String> getHidden() {
        return this.hidden;
    }

    public final List<String> getPinned() {
        return this.pinned;
    }
}
