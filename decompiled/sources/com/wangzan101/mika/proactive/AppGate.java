package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.device.access.AppAccessState;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlockedApps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/proactive/AppGate;", "", "known", "", "blocked", "", "", "<init>", "(ZLjava/util/Set;)V", "getKnown", "()Z", "getBlocked", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppGate {
    private final Set<String> blocked;
    private final boolean known;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppGate copy$default(AppGate appGate, boolean z, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            z = appGate.known;
        }
        if ((i & 2) != 0) {
            set = appGate.blocked;
        }
        return appGate.copy(z, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getKnown() {
        return this.known;
    }

    public final Set<String> component2() {
        return this.blocked;
    }

    public final AppGate copy(boolean known, Set<String> blocked) {
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        return new AppGate(known, blocked);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGate)) {
            return false;
        }
        AppGate appGate = (AppGate) other;
        return this.known == appGate.known && Intrinsics.areEqual(this.blocked, appGate.blocked);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.known) * 31) + this.blocked.hashCode();
    }

    public String toString() {
        return "AppGate(known=" + this.known + ", blocked=" + this.blocked + ")";
    }

    /* JADX INFO: compiled from: BlockedApps.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/proactive/AppGate$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/proactive/AppGate;", "state", "Lcom/wangzan101/mika/core/device/access/AppAccessState;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AppGate of(AppAccessState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new AppGate(state.getAvailable(), state.getBlocked());
        }
    }

    public AppGate(boolean z, Set<String> blocked) {
        Intrinsics.checkNotNullParameter(blocked, "blocked");
        this.known = z;
        this.blocked = blocked;
    }

    public final Set<String> getBlocked() {
        return this.blocked;
    }

    public final boolean getKnown() {
        return this.known;
    }
}
