package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartPageModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/browser/RecentItem;", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, "subtitle", "host", "search", "", "openedAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getHost", "getSearch", "()Z", "getOpenedAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecentItem {
    public static final int $stable = 0;
    private final String host;
    private final long openedAtMs;
    private final boolean search;
    private final String subtitle;
    private final String title;
    private final String url;

    public static /* synthetic */ RecentItem copy$default(RecentItem recentItem, String str, String str2, String str3, String str4, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recentItem.url;
        }
        if ((i & 2) != 0) {
            str2 = recentItem.title;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = recentItem.subtitle;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = recentItem.host;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            z = recentItem.search;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            j = recentItem.openedAtMs;
        }
        return recentItem.copy(str, str5, str6, str7, z2, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    public final RecentItem copy(String url, String title, String subtitle, String host, boolean search, long openedAtMs) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new RecentItem(url, title, subtitle, host, search, openedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentItem)) {
            return false;
        }
        RecentItem recentItem = (RecentItem) other;
        return Intrinsics.areEqual(this.url, recentItem.url) && Intrinsics.areEqual(this.title, recentItem.title) && Intrinsics.areEqual(this.subtitle, recentItem.subtitle) && Intrinsics.areEqual(this.host, recentItem.host) && this.search == recentItem.search && this.openedAtMs == recentItem.openedAtMs;
    }

    public int hashCode() {
        int iHashCode = ((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31;
        String str = this.host;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.search)) * 31) + Long.hashCode(this.openedAtMs);
    }

    public String toString() {
        return "RecentItem(url=" + this.url + ", title=" + this.title + ", subtitle=" + this.subtitle + ", host=" + this.host + ", search=" + this.search + ", openedAtMs=" + this.openedAtMs + ")";
    }

    public RecentItem(String url, String title, String subtitle, String str, boolean z, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.url = url;
        this.title = title;
        this.subtitle = subtitle;
        this.host = str;
        this.search = z;
        this.openedAtMs = j;
    }

    public final String getHost() {
        return this.host;
    }

    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    public final boolean getSearch() {
        return this.search;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
