package com.wangzan101.mika.browser;

import com.google.android.gms.actions.SearchIntents;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/browser/FindState;", "", "active", "", SearchIntents.EXTRA_QUERY, "", "matches", "", "index", "<init>", "(ZLjava/lang/String;II)V", "getActive", "()Z", "getQuery", "()Ljava/lang/String;", "getMatches", "()I", "getIndex", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FindState {
    public static final int $stable = 0;
    private final boolean active;
    private final int index;
    private final int matches;
    private final String query;

    public FindState() {
        this(false, null, 0, 0, 15, null);
    }

    public static /* synthetic */ FindState copy$default(FindState findState, boolean z, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = findState.active;
        }
        if ((i3 & 2) != 0) {
            str = findState.query;
        }
        if ((i3 & 4) != 0) {
            i = findState.matches;
        }
        if ((i3 & 8) != 0) {
            i2 = findState.index;
        }
        return findState.copy(z, str, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMatches() {
        return this.matches;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public final FindState copy(boolean active, String query, int matches, int index) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new FindState(active, query, matches, index);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FindState)) {
            return false;
        }
        FindState findState = (FindState) other;
        return this.active == findState.active && Intrinsics.areEqual(this.query, findState.query) && this.matches == findState.matches && this.index == findState.index;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.active) * 31) + this.query.hashCode()) * 31) + Integer.hashCode(this.matches)) * 31) + Integer.hashCode(this.index);
    }

    public String toString() {
        return "FindState(active=" + this.active + ", query=" + this.query + ", matches=" + this.matches + ", index=" + this.index + ")";
    }

    public FindState(boolean z, String query, int i, int i2) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.active = z;
        this.query = query;
        this.matches = i;
        this.index = i2;
    }

    public /* synthetic */ FindState(boolean z, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final boolean getActive() {
        return this.active;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getMatches() {
        return this.matches;
    }

    public final String getQuery() {
        return this.query;
    }
}
