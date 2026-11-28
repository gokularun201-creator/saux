package com.wangzan101.mika.about;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Releases.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\rHÆ\u0003Jp\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0011¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/about/ReleaseInfo;", "", "version", "", "name", "notes", "date", "pageUrl", "apkUrl", "apkSize", "", "apkDigest", "apkListKnown", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Z)V", "getVersion", "()Ljava/lang/String;", "getName", "getNotes", "getDate", "getPageUrl", "getApkUrl", "getApkSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getApkDigest", "getApkListKnown", "()Z", "downloadUrl", "getDownloadUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Z)Lcom/wangzan101/mika/about/ReleaseInfo;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReleaseInfo {
    public static final int $stable = 0;
    private final String apkDigest;
    private final boolean apkListKnown;
    private final Long apkSize;
    private final String apkUrl;
    private final String date;
    private final String name;
    private final String notes;
    private final String pageUrl;
    private final String version;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPageUrl() {
        return this.pageUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApkUrl() {
        return this.apkUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getApkSize() {
        return this.apkSize;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getApkDigest() {
        return this.apkDigest;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getApkListKnown() {
        return this.apkListKnown;
    }

    public final ReleaseInfo copy(String version, String name, String notes, String date, String pageUrl, String apkUrl, Long apkSize, String apkDigest, boolean apkListKnown) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        return new ReleaseInfo(version, name, notes, date, pageUrl, apkUrl, apkSize, apkDigest, apkListKnown);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReleaseInfo)) {
            return false;
        }
        ReleaseInfo releaseInfo = (ReleaseInfo) other;
        return Intrinsics.areEqual(this.version, releaseInfo.version) && Intrinsics.areEqual(this.name, releaseInfo.name) && Intrinsics.areEqual(this.notes, releaseInfo.notes) && Intrinsics.areEqual(this.date, releaseInfo.date) && Intrinsics.areEqual(this.pageUrl, releaseInfo.pageUrl) && Intrinsics.areEqual(this.apkUrl, releaseInfo.apkUrl) && Intrinsics.areEqual(this.apkSize, releaseInfo.apkSize) && Intrinsics.areEqual(this.apkDigest, releaseInfo.apkDigest) && this.apkListKnown == releaseInfo.apkListKnown;
    }

    public int hashCode() {
        int iHashCode = ((((this.version.hashCode() * 31) + this.name.hashCode()) * 31) + this.notes.hashCode()) * 31;
        String str = this.date;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.pageUrl.hashCode()) * 31;
        String str2 = this.apkUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.apkSize;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.apkDigest;
        return ((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.apkListKnown);
    }

    public String toString() {
        return "ReleaseInfo(version=" + this.version + ", name=" + this.name + ", notes=" + this.notes + ", date=" + this.date + ", pageUrl=" + this.pageUrl + ", apkUrl=" + this.apkUrl + ", apkSize=" + this.apkSize + ", apkDigest=" + this.apkDigest + ", apkListKnown=" + this.apkListKnown + ")";
    }

    public ReleaseInfo(String version, String name, String notes, String str, String pageUrl, String str2, Long l, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        this.version = version;
        this.name = name;
        this.notes = notes;
        this.date = str;
        this.pageUrl = pageUrl;
        this.apkUrl = str2;
        this.apkSize = l;
        this.apkDigest = str3;
        this.apkListKnown = z;
    }

    public /* synthetic */ ReleaseInfo(String str, String str2, String str3, String str4, String str5, String str6, Long l, String str7, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? false : z);
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final String getApkUrl() {
        return this.apkUrl;
    }

    public final Long getApkSize() {
        return this.apkSize;
    }

    public final String getApkDigest() {
        return this.apkDigest;
    }

    public final boolean getApkListKnown() {
        return this.apkListKnown;
    }

    public final String getDownloadUrl() {
        String str = this.apkUrl;
        return str == null ? this.pageUrl : str;
    }
}
