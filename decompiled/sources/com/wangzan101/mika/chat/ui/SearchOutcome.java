package com.wangzan101.mika.chat.ui;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.chat.ConversationHit;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/ui/SearchOutcome;", "", SearchIntents.EXTRA_QUERY, "", "hits", "", "Lcom/wangzan101/mika/chat/ConversationHit;", "searching", "", "truncated", "<init>", "(Ljava/lang/String;Ljava/util/List;ZZ)V", "getQuery", "()Ljava/lang/String;", "getHits", "()Ljava/util/List;", "getSearching", "()Z", "getTruncated", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchOutcome {
    public static final int $stable = 8;
    private final List<ConversationHit> hits;
    private final String query;
    private final boolean searching;
    private final boolean truncated;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchOutcome copy$default(SearchOutcome searchOutcome, String str, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchOutcome.query;
        }
        if ((i & 2) != 0) {
            list = searchOutcome.hits;
        }
        if ((i & 4) != 0) {
            z = searchOutcome.searching;
        }
        if ((i & 8) != 0) {
            z2 = searchOutcome.truncated;
        }
        return searchOutcome.copy(str, list, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public final List<ConversationHit> component2() {
        return this.hits;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSearching() {
        return this.searching;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    public final SearchOutcome copy(String query, List<ConversationHit> hits, boolean searching, boolean truncated) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(hits, "hits");
        return new SearchOutcome(query, hits, searching, truncated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchOutcome)) {
            return false;
        }
        SearchOutcome searchOutcome = (SearchOutcome) other;
        return Intrinsics.areEqual(this.query, searchOutcome.query) && Intrinsics.areEqual(this.hits, searchOutcome.hits) && this.searching == searchOutcome.searching && this.truncated == searchOutcome.truncated;
    }

    public int hashCode() {
        return (((((this.query.hashCode() * 31) + this.hits.hashCode()) * 31) + Boolean.hashCode(this.searching)) * 31) + Boolean.hashCode(this.truncated);
    }

    public String toString() {
        return "SearchOutcome(query=" + this.query + ", hits=" + this.hits + ", searching=" + this.searching + ", truncated=" + this.truncated + ")";
    }

    public SearchOutcome(String query, List<ConversationHit> hits, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(hits, "hits");
        this.query = query;
        this.hits = hits;
        this.searching = z;
        this.truncated = z2;
    }

    public /* synthetic */ SearchOutcome(String str, List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, z, (i & 8) != 0 ? false : z2);
    }

    public final String getQuery() {
        return this.query;
    }

    public final List<ConversationHit> getHits() {
        return this.hits;
    }

    public final boolean getSearching() {
        return this.searching;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }
}
