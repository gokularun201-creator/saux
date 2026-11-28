package com.wangzan101.mika.self;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.self.SelfScreen;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/self/SelfUiRequest;", "", "id", "", "screen", "Lcom/wangzan101/mika/core/self/SelfScreen;", "file", "Lcom/wangzan101/mika/self/SelfFileRequest;", ImagesContract.URL, "", "loginHost", "newTab", "", "show", AppsAfterTask.KEY_NOTE, "atMs", "<init>", "(JLcom/wangzan101/mika/core/self/SelfScreen;Lcom/wangzan101/mika/self/SelfFileRequest;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;J)V", "getId", "()J", "getScreen", "()Lcom/wangzan101/mika/core/self/SelfScreen;", "getFile", "()Lcom/wangzan101/mika/self/SelfFileRequest;", "getUrl", "()Ljava/lang/String;", "getLoginHost", "getNewTab", "()Z", "getShow", "getNote", "getAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfUiRequest {
    public static final int $stable = 0;
    private final long atMs;
    private final SelfFileRequest file;
    private final long id;
    private final String loginHost;
    private final boolean newTab;
    private final String note;
    private final SelfScreen screen;
    private final boolean show;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SelfScreen getScreen() {
        return this.screen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SelfFileRequest getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLoginHost() {
        return this.loginHost;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getNewTab() {
        return this.newTab;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShow() {
        return this.show;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getAtMs() {
        return this.atMs;
    }

    public final SelfUiRequest copy(long id, SelfScreen screen, SelfFileRequest file, String url, String loginHost, boolean newTab, boolean show, String note, long atMs) {
        return new SelfUiRequest(id, screen, file, url, loginHost, newTab, show, note, atMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfUiRequest)) {
            return false;
        }
        SelfUiRequest selfUiRequest = (SelfUiRequest) other;
        return this.id == selfUiRequest.id && this.screen == selfUiRequest.screen && Intrinsics.areEqual(this.file, selfUiRequest.file) && Intrinsics.areEqual(this.url, selfUiRequest.url) && Intrinsics.areEqual(this.loginHost, selfUiRequest.loginHost) && this.newTab == selfUiRequest.newTab && this.show == selfUiRequest.show && Intrinsics.areEqual(this.note, selfUiRequest.note) && this.atMs == selfUiRequest.atMs;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        SelfScreen selfScreen = this.screen;
        int iHashCode2 = (iHashCode + (selfScreen == null ? 0 : selfScreen.hashCode())) * 31;
        SelfFileRequest selfFileRequest = this.file;
        int iHashCode3 = (iHashCode2 + (selfFileRequest == null ? 0 : selfFileRequest.hashCode())) * 31;
        String str = this.url;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.loginHost;
        int iHashCode5 = (((((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.newTab)) * 31) + Boolean.hashCode(this.show)) * 31;
        String str3 = this.note;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.atMs);
    }

    public String toString() {
        return "SelfUiRequest(id=" + this.id + ", screen=" + this.screen + ", file=" + this.file + ", url=" + this.url + ", loginHost=" + this.loginHost + ", newTab=" + this.newTab + ", show=" + this.show + ", note=" + this.note + ", atMs=" + this.atMs + ")";
    }

    public SelfUiRequest(long j, SelfScreen selfScreen, SelfFileRequest selfFileRequest, String str, String str2, boolean z, boolean z2, String str3, long j2) {
        this.id = j;
        this.screen = selfScreen;
        this.file = selfFileRequest;
        this.url = str;
        this.loginHost = str2;
        this.newTab = z;
        this.show = z2;
        this.note = str3;
        this.atMs = j2;
    }

    public final long getId() {
        return this.id;
    }

    public final SelfScreen getScreen() {
        return this.screen;
    }

    public final SelfFileRequest getFile() {
        return this.file;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getLoginHost() {
        return this.loginHost;
    }

    public final boolean getNewTab() {
        return this.newTab;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getNote() {
        return this.note;
    }

    public /* synthetic */ SelfUiRequest(long j, SelfScreen selfScreen, SelfFileRequest selfFileRequest, String str, String str2, boolean z, boolean z2, String str3, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : selfScreen, (i & 4) != 0 ? null : selfFileRequest, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? System.currentTimeMillis() : j2);
    }

    public final long getAtMs() {
        return this.atMs;
    }
}
