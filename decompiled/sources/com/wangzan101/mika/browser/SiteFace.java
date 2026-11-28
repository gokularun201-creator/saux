package com.wangzan101.mika.browser;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteLooks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/browser/SiteFace;", "", "host", "", "name", "initial", "color", "", "icon", "Ljava/io/File;", "iconAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/io/File;J)V", "getHost", "()Ljava/lang/String;", "getName", "getInitial", "getColor", "()J", "getIcon", "()Ljava/io/File;", "getIconAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SiteFace {
    public static final int $stable = 8;
    private final long color;
    private final String host;
    private final File icon;
    private final long iconAtMs;
    private final String initial;
    private final String name;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInitial() {
        return this.initial;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final File getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getIconAtMs() {
        return this.iconAtMs;
    }

    public final SiteFace copy(String host, String name, String initial, long color, File icon, long iconAtMs) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initial, "initial");
        return new SiteFace(host, name, initial, color, icon, iconAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteFace)) {
            return false;
        }
        SiteFace siteFace = (SiteFace) other;
        return Intrinsics.areEqual(this.host, siteFace.host) && Intrinsics.areEqual(this.name, siteFace.name) && Intrinsics.areEqual(this.initial, siteFace.initial) && this.color == siteFace.color && Intrinsics.areEqual(this.icon, siteFace.icon) && this.iconAtMs == siteFace.iconAtMs;
    }

    public int hashCode() {
        int iHashCode = ((((((this.host.hashCode() * 31) + this.name.hashCode()) * 31) + this.initial.hashCode()) * 31) + Long.hashCode(this.color)) * 31;
        File file = this.icon;
        return ((iHashCode + (file == null ? 0 : file.hashCode())) * 31) + Long.hashCode(this.iconAtMs);
    }

    public String toString() {
        return "SiteFace(host=" + this.host + ", name=" + this.name + ", initial=" + this.initial + ", color=" + this.color + ", icon=" + this.icon + ", iconAtMs=" + this.iconAtMs + ")";
    }

    public SiteFace(String host, String name, String initial, long j, File file, long j2) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.host = host;
        this.name = name;
        this.initial = initial;
        this.color = j;
        this.icon = file;
        this.iconAtMs = j2;
    }

    public final long getColor() {
        return this.color;
    }

    public final String getHost() {
        return this.host;
    }

    public final File getIcon() {
        return this.icon;
    }

    public final long getIconAtMs() {
        return this.iconAtMs;
    }

    public final String getInitial() {
        return this.initial;
    }

    public final String getName() {
        return this.name;
    }
}
