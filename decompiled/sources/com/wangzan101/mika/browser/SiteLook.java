package com.wangzan101.mika.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteLooks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/browser/SiteLook;", "", "name", "", "rank", "", "iconAtMs", "", "<init>", "(Ljava/lang/String;ILjava/lang/Long;)V", "getName", "()Ljava/lang/String;", "getRank", "()I", "getIconAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/Long;)Lcom/wangzan101/mika/browser/SiteLook;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SiteLook {
    public static final int $stable = 0;
    private final Long iconAtMs;
    private final String name;
    private final int rank;

    public static /* synthetic */ SiteLook copy$default(SiteLook siteLook, String str, int i, Long l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = siteLook.name;
        }
        if ((i2 & 2) != 0) {
            i = siteLook.rank;
        }
        if ((i2 & 4) != 0) {
            l = siteLook.iconAtMs;
        }
        return siteLook.copy(str, i, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getIconAtMs() {
        return this.iconAtMs;
    }

    public final SiteLook copy(String name, int rank, Long iconAtMs) {
        return new SiteLook(name, rank, iconAtMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteLook)) {
            return false;
        }
        SiteLook siteLook = (SiteLook) other;
        return Intrinsics.areEqual(this.name, siteLook.name) && this.rank == siteLook.rank && Intrinsics.areEqual(this.iconAtMs, siteLook.iconAtMs);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.rank)) * 31;
        Long l = this.iconAtMs;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "SiteLook(name=" + this.name + ", rank=" + this.rank + ", iconAtMs=" + this.iconAtMs + ")";
    }

    public SiteLook(String str, int i, Long l) {
        this.name = str;
        this.rank = i;
        this.iconAtMs = l;
    }

    public final Long getIconAtMs() {
        return this.iconAtMs;
    }

    public final String getName() {
        return this.name;
    }

    public final int getRank() {
        return this.rank;
    }
}
