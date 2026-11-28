package com.wangzan101.mika.core.self;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/self/SelfBrowserState;", "", "pageOpen", "", "host", "", TerminalActivity.EXTRA_TITLE, ImagesContract.URL, "loaned", "multiTab", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getPageOpen", "()Z", "getHost", "()Ljava/lang/String;", "getTitle", "getUrl", "getLoaned", "getMultiTab", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfBrowserState {
    private final String host;
    private final boolean loaned;
    private final boolean multiTab;
    private final boolean pageOpen;
    private final String title;
    private final String url;

    public SelfBrowserState() {
        this(false, null, null, null, false, false, 63, null);
    }

    public static /* synthetic */ SelfBrowserState copy$default(SelfBrowserState selfBrowserState, boolean z, String str, String str2, String str3, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = selfBrowserState.pageOpen;
        }
        if ((i & 2) != 0) {
            str = selfBrowserState.host;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = selfBrowserState.title;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = selfBrowserState.url;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            z2 = selfBrowserState.loaned;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            z3 = selfBrowserState.multiTab;
        }
        return selfBrowserState.copy(z, str4, str5, str6, z4, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPageOpen() {
        return this.pageOpen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLoaned() {
        return this.loaned;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getMultiTab() {
        return this.multiTab;
    }

    public final SelfBrowserState copy(boolean pageOpen, String host, String title, String url, boolean loaned, boolean multiTab) {
        return new SelfBrowserState(pageOpen, host, title, url, loaned, multiTab);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfBrowserState)) {
            return false;
        }
        SelfBrowserState selfBrowserState = (SelfBrowserState) other;
        return this.pageOpen == selfBrowserState.pageOpen && Intrinsics.areEqual(this.host, selfBrowserState.host) && Intrinsics.areEqual(this.title, selfBrowserState.title) && Intrinsics.areEqual(this.url, selfBrowserState.url) && this.loaned == selfBrowserState.loaned && this.multiTab == selfBrowserState.multiTab;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.pageOpen) * 31;
        String str = this.host;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.loaned)) * 31) + Boolean.hashCode(this.multiTab);
    }

    public String toString() {
        return "SelfBrowserState(pageOpen=" + this.pageOpen + ", host=" + this.host + ", title=" + this.title + ", url=" + this.url + ", loaned=" + this.loaned + ", multiTab=" + this.multiTab + ")";
    }

    public SelfBrowserState(boolean z, String str, String str2, String str3, boolean z2, boolean z3) {
        this.pageOpen = z;
        this.host = str;
        this.title = str2;
        this.url = str3;
        this.loaned = z2;
        this.multiTab = z3;
    }

    public /* synthetic */ SelfBrowserState(boolean z, String str, String str2, String str3, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3);
    }

    public final boolean getPageOpen() {
        return this.pageOpen;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getLoaned() {
        return this.loaned;
    }

    public final boolean getMultiTab() {
        return this.multiTab;
    }
}
