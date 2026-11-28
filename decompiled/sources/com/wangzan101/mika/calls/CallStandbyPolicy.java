package com.wangzan101.mika.calls;

import com.wangzan101.mika.pocket.PocketGuardManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CallStandbyPolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005J\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005J&\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/calls/CallStandbyPolicy;", "", "<init>", "()V", "foregroundOutgoing", "", "userUnlocked", PocketGuardManager.ENABLED, "lockedPending", "workDirection", "Lcom/wangzan101/mika/calls/CallDirection;", "acceptsStart", "incomingAuthorized", "explicitRequest", "outgoingWork", "optedIn", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "interactiveForeground", "visible", "interactive", "keyguardShowing", "allowsAutomaticAnswer", "serviceRunning", "notificationsAllowed", "activeWakeBudgetMs", "", "maxCallSeconds", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallStandbyPolicy {
    public static final int $stable = 0;
    public static final CallStandbyPolicy INSTANCE = new CallStandbyPolicy();

    public final boolean acceptsStart(boolean incomingAuthorized, boolean explicitRequest, boolean outgoingWork) {
        return incomingAuthorized || (explicitRequest && outgoingWork);
    }

    public final boolean allowsAutomaticAnswer(boolean userUnlocked, boolean interactiveForeground, boolean serviceRunning, boolean notificationsAllowed) {
        return userUnlocked && (interactiveForeground || (serviceRunning && notificationsAllowed));
    }

    public final boolean interactiveForeground(boolean visible, boolean interactive, boolean keyguardShowing) {
        return visible && interactive && !keyguardShowing;
    }

    private CallStandbyPolicy() {
    }

    public final boolean foregroundOutgoing(boolean userUnlocked, boolean enabled, boolean lockedPending, CallDirection workDirection) {
        return userUnlocked && enabled && (lockedPending || workDirection == CallDirection.OUTGOING);
    }

    public final boolean optedIn(CallConfig config, boolean userUnlocked) {
        Intrinsics.checkNotNullParameter(config, "config");
        return userUnlocked && config.getEnabled() && config.getAutoAnswer() && config.getAudioVerified() && config.getCredentialsConfigured();
    }

    public final long activeWakeBudgetMs(int maxCallSeconds) {
        return (((long) (maxCallSeconds > 0 ? RangesKt.coerceIn(maxCallSeconds, 15, 600) : 600)) * 1000) + 10000;
    }
}
