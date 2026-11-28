package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageBookmarks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/browser/PageBookmark;", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, "addedAtMs", "", "edited", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getAddedAtMs", "()J", "getEdited", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageBookmark {
    public static final int $stable = 0;
    private final long addedAtMs;
    private final boolean edited;
    private final String title;
    private final String url;

    public static /* synthetic */ PageBookmark copy$default(PageBookmark pageBookmark, String str, String str2, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageBookmark.url;
        }
        if ((i & 2) != 0) {
            str2 = pageBookmark.title;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            j = pageBookmark.addedAtMs;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = pageBookmark.edited;
        }
        return pageBookmark.copy(str, str3, j2, z);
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
    public final long getAddedAtMs() {
        return this.addedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEdited() {
        return this.edited;
    }

    public final PageBookmark copy(String url, String title, long addedAtMs, boolean edited) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PageBookmark(url, title, addedAtMs, edited);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageBookmark)) {
            return false;
        }
        PageBookmark pageBookmark = (PageBookmark) other;
        return Intrinsics.areEqual(this.url, pageBookmark.url) && Intrinsics.areEqual(this.title, pageBookmark.title) && this.addedAtMs == pageBookmark.addedAtMs && this.edited == pageBookmark.edited;
    }

    public int hashCode() {
        return (((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.addedAtMs)) * 31) + Boolean.hashCode(this.edited);
    }

    public String toString() {
        return "PageBookmark(url=" + this.url + ", title=" + this.title + ", addedAtMs=" + this.addedAtMs + ", edited=" + this.edited + ")";
    }

    public PageBookmark(String url, String title, long j, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.url = url;
        this.title = title;
        this.addedAtMs = j;
        this.edited = z;
    }

    public /* synthetic */ PageBookmark(String str, String str2, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? false : z);
    }

    public final long getAddedAtMs() {
        return this.addedAtMs;
    }

    public final boolean getEdited() {
        return this.edited;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }
}
