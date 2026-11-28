package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecentPages.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/browser/RecentPage;", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, "openedAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getOpenedAtMs", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecentPage {
    public static final int $stable = 0;
    private final long openedAtMs;
    private final String title;
    private final String url;

    public static /* synthetic */ RecentPage copy$default(RecentPage recentPage, String str, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = recentPage.url;
        }
        if ((i & 2) != 0) {
            str2 = recentPage.title;
        }
        if ((i & 4) != 0) {
            j = recentPage.openedAtMs;
        }
        return recentPage.copy(str, str2, j);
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
    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    public final RecentPage copy(String url, String title, long openedAtMs) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RecentPage(url, title, openedAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecentPage)) {
            return false;
        }
        RecentPage recentPage = (RecentPage) other;
        return Intrinsics.areEqual(this.url, recentPage.url) && Intrinsics.areEqual(this.title, recentPage.title) && this.openedAtMs == recentPage.openedAtMs;
    }

    public int hashCode() {
        return (((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.openedAtMs);
    }

    public String toString() {
        return "RecentPage(url=" + this.url + ", title=" + this.title + ", openedAtMs=" + this.openedAtMs + ")";
    }

    public RecentPage(String url, String title, long j) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.url = url;
        this.title = title;
        this.openedAtMs = j;
    }

    public final long getOpenedAtMs() {
        return this.openedAtMs;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
