package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/self/SelfFavorite;", "", "host", "", "loggedIn", "", "<init>", "(Ljava/lang/String;Z)V", "getHost", "()Ljava/lang/String;", "getLoggedIn", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SelfFavorite {
    private final String host;
    private final boolean loggedIn;

    public static /* synthetic */ SelfFavorite copy$default(SelfFavorite selfFavorite, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selfFavorite.host;
        }
        if ((i & 2) != 0) {
            z = selfFavorite.loggedIn;
        }
        return selfFavorite.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLoggedIn() {
        return this.loggedIn;
    }

    public final SelfFavorite copy(String host, boolean loggedIn) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new SelfFavorite(host, loggedIn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfFavorite)) {
            return false;
        }
        SelfFavorite selfFavorite = (SelfFavorite) other;
        return Intrinsics.areEqual(this.host, selfFavorite.host) && this.loggedIn == selfFavorite.loggedIn;
    }

    public int hashCode() {
        return (this.host.hashCode() * 31) + Boolean.hashCode(this.loggedIn);
    }

    public String toString() {
        return "SelfFavorite(host=" + this.host + ", loggedIn=" + this.loggedIn + ")";
    }

    public SelfFavorite(String host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.loggedIn = z;
    }

    public final String getHost() {
        return this.host;
    }

    public final boolean getLoggedIn() {
        return this.loggedIn;
    }
}
