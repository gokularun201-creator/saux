package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachRoute.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/RouteApp;", "", "packageName", "", "label", LazyWebPort.UNAVAILABLE, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getPackageName", "()Ljava/lang/String;", "getLabel", "getBrowser", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RouteApp {
    private final boolean browser;
    private final String label;
    private final String packageName;

    public static /* synthetic */ RouteApp copy$default(RouteApp routeApp, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = routeApp.packageName;
        }
        if ((i & 2) != 0) {
            str2 = routeApp.label;
        }
        if ((i & 4) != 0) {
            z = routeApp.browser;
        }
        return routeApp.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getBrowser() {
        return this.browser;
    }

    public final RouteApp copy(String packageName, String label, boolean browser) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        return new RouteApp(packageName, label, browser);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteApp)) {
            return false;
        }
        RouteApp routeApp = (RouteApp) other;
        return Intrinsics.areEqual(this.packageName, routeApp.packageName) && Intrinsics.areEqual(this.label, routeApp.label) && this.browser == routeApp.browser;
    }

    public int hashCode() {
        return (((this.packageName.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.browser);
    }

    public String toString() {
        return "RouteApp(packageName=" + this.packageName + ", label=" + this.label + ", browser=" + this.browser + ")";
    }

    public RouteApp(String packageName, String label, boolean z) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        this.packageName = packageName;
        this.label = label;
        this.browser = z;
    }

    public final boolean getBrowser() {
        return this.browser;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
