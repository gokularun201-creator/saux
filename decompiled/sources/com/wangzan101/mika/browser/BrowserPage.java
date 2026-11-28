package com.wangzan101.mika.browser;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/browser/BrowserPage;", "", ImagesContract.URL, "", TerminalActivity.EXTRA_TITLE, NotificationCompat.CATEGORY_PROGRESS, "", "loading", "", "canBack", "canForward", "desktop", "loginFor", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZZZLjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getProgress", "()I", "getLoading", "()Z", "getCanBack", "getCanForward", "getDesktop", "getLoginFor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BrowserPage {
    public static final int $stable = 0;
    private final boolean canBack;
    private final boolean canForward;
    private final boolean desktop;
    private final boolean loading;
    private final String loginFor;
    private final int progress;
    private final String title;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanBack() {
        return this.canBack;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCanForward() {
        return this.canForward;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDesktop() {
        return this.desktop;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLoginFor() {
        return this.loginFor;
    }

    public final BrowserPage copy(String url, String title, int progress, boolean loading, boolean canBack, boolean canForward, boolean desktop, String loginFor) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        return new BrowserPage(url, title, progress, loading, canBack, canForward, desktop, loginFor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserPage)) {
            return false;
        }
        BrowserPage browserPage = (BrowserPage) other;
        return Intrinsics.areEqual(this.url, browserPage.url) && Intrinsics.areEqual(this.title, browserPage.title) && this.progress == browserPage.progress && this.loading == browserPage.loading && this.canBack == browserPage.canBack && this.canForward == browserPage.canForward && this.desktop == browserPage.desktop && Intrinsics.areEqual(this.loginFor, browserPage.loginFor);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.canBack)) * 31) + Boolean.hashCode(this.canForward)) * 31) + Boolean.hashCode(this.desktop)) * 31;
        String str = this.loginFor;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BrowserPage(url=" + this.url + ", title=" + this.title + ", progress=" + this.progress + ", loading=" + this.loading + ", canBack=" + this.canBack + ", canForward=" + this.canForward + ", desktop=" + this.desktop + ", loginFor=" + this.loginFor + ")";
    }

    public BrowserPage(String url, String title, int i, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.url = url;
        this.title = title;
        this.progress = i;
        this.loading = z;
        this.canBack = z2;
        this.canForward = z3;
        this.desktop = z4;
        this.loginFor = str;
    }

    public /* synthetic */ BrowserPage(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, z, z2, z3, (i2 & 64) != 0 ? false : z4, (i2 & 128) != 0 ? null : str3);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final boolean getCanBack() {
        return this.canBack;
    }

    public final boolean getCanForward() {
        return this.canForward;
    }

    public final boolean getDesktop() {
        return this.desktop;
    }

    public final String getLoginFor() {
        return this.loginFor;
    }
}
