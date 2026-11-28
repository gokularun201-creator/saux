package com.wangzan101.mika.browser;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartPageModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/browser/Suggestion;", "", TerminalActivity.EXTRA_TITLE, "", "subtitle", ImagesContract.URL, "search", "", "host", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getUrl", "getSearch", "()Z", "getHost", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Suggestion {
    public static final int $stable = 0;
    private final String host;
    private final boolean search;
    private final String subtitle;
    private final String title;
    private final String url;

    public static /* synthetic */ Suggestion copy$default(Suggestion suggestion, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = suggestion.title;
        }
        if ((i & 2) != 0) {
            str2 = suggestion.subtitle;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = suggestion.url;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            z = suggestion.search;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str4 = suggestion.host;
        }
        return suggestion.copy(str, str5, str6, z2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    public final Suggestion copy(String title, String subtitle, String url, boolean search, String host) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(url, "url");
        return new Suggestion(title, subtitle, url, search, host);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) other;
        return Intrinsics.areEqual(this.title, suggestion.title) && Intrinsics.areEqual(this.subtitle, suggestion.subtitle) && Intrinsics.areEqual(this.url, suggestion.url) && this.search == suggestion.search && Intrinsics.areEqual(this.host, suggestion.host);
    }

    public int hashCode() {
        int iHashCode = ((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.url.hashCode()) * 31) + Boolean.hashCode(this.search)) * 31;
        String str = this.host;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Suggestion(title=" + this.title + ", subtitle=" + this.subtitle + ", url=" + this.url + ", search=" + this.search + ", host=" + this.host + ")";
    }

    public Suggestion(String title, String subtitle, String url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(url, "url");
        this.title = title;
        this.subtitle = subtitle;
        this.url = url;
        this.search = z;
        this.host = str;
    }

    public final String getHost() {
        return this.host;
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
