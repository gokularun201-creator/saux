package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfSite;", "", "host", "", "loggedIn", "", "challenged", "<init>", "(Ljava/lang/String;ZZ)V", "getHost", "()Ljava/lang/String;", "getLoggedIn", "()Z", "getChallenged", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfSite {
    private final boolean challenged;
    private final String host;
    private final boolean loggedIn;

    public static /* synthetic */ SelfSite copy$default(SelfSite selfSite, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selfSite.host;
        }
        if ((i & 2) != 0) {
            z = selfSite.loggedIn;
        }
        if ((i & 4) != 0) {
            z2 = selfSite.challenged;
        }
        return selfSite.copy(str, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLoggedIn() {
        return this.loggedIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getChallenged() {
        return this.challenged;
    }

    public final SelfSite copy(String host, boolean loggedIn, boolean challenged) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new SelfSite(host, loggedIn, challenged);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfSite)) {
            return false;
        }
        SelfSite selfSite = (SelfSite) other;
        return Intrinsics.areEqual(this.host, selfSite.host) && this.loggedIn == selfSite.loggedIn && this.challenged == selfSite.challenged;
    }

    public int hashCode() {
        return (((this.host.hashCode() * 31) + Boolean.hashCode(this.loggedIn)) * 31) + Boolean.hashCode(this.challenged);
    }

    public String toString() {
        return "SelfSite(host=" + this.host + ", loggedIn=" + this.loggedIn + ", challenged=" + this.challenged + ")";
    }

    public SelfSite(String host, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.loggedIn = z;
        this.challenged = z2;
    }

    public /* synthetic */ SelfSite(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? false : z2);
    }

    public final boolean getChallenged() {
        return this.challenged;
    }

    public final String getHost() {
        return this.host;
    }

    public final boolean getLoggedIn() {
        return this.loggedIn;
    }
}
