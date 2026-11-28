package com.wangzan101.mika.mcp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RelayNetwork.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u000e\u001a\u00020\u0006J\u0006\u0010\u000f\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/mcp/RelayNetwork;", "", "context", "Landroid/content/Context;", "changed", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "connectivity", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "callback", "Landroid/net/ConnectivityManager$NetworkCallback;", RootControl.KEY_START, "stop", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelayNetwork {
    public static final int $stable = 8;
    private ConnectivityManager.NetworkCallback callback;
    private final Function0<Unit> changed;
    private final ConnectivityManager connectivity;

    public RelayNetwork(Context context, Function0<Unit> changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(changed, "changed");
        this.changed = changed;
        this.connectivity = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
    }

    public final synchronized void start() {
        if (this.callback != null) {
            return;
        }
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.wangzan101.mika.mcp.RelayNetwork$start$observer$1
            private Network current;
            private boolean initialized;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                boolean z = this.initialized && !Intrinsics.areEqual(this.current, network);
                this.initialized = true;
                this.current = network;
                if (z) {
                    this.this$0.changed.invoke();
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                if (Intrinsics.areEqual(this.current, network)) {
                    this.current = null;
                    this.this$0.changed.invoke();
                }
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            RelayNetwork relayNetwork = this;
            this.connectivity.registerDefaultNetworkCallback(networkCallback);
            this.callback = networkCallback;
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void stop() {
        Object objM9749constructorimpl;
        ConnectivityManager.NetworkCallback networkCallback = this.callback;
        if (networkCallback != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                RelayNetwork relayNetwork = this;
                this.connectivity.unregisterNetworkCallback(networkCallback);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.callback = null;
    }
}
