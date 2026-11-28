package com.wangzan101.mika.wechat;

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

/* JADX INFO: compiled from: WechatRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0005*\u0001\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0011\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/wechat/WechatNetwork;", "", "context", "Landroid/content/Context;", "changed", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "manager", "Landroid/net/ConnectivityManager;", "kotlin.jvm.PlatformType", "started", "", "callback", "com/wangzan101/mika/wechat/WechatNetwork$callback$1", "Lcom/wangzan101/mika/wechat/WechatNetwork$callback$1;", RootControl.KEY_START, "stop", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class WechatNetwork {
    private final WechatNetwork$callback$1 callback;
    private final Function0<Unit> changed;
    private final ConnectivityManager manager;
    private boolean started;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.wangzan101.mika.wechat.WechatNetwork$callback$1] */
    public WechatNetwork(Context context, Function0<Unit> changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(changed, "changed");
        this.changed = changed;
        this.manager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        this.callback = new ConnectivityManager.NetworkCallback() { // from class: com.wangzan101.mika.wechat.WechatNetwork$callback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                this.this$0.changed.invoke();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                this.this$0.changed.invoke();
            }
        };
    }

    public final synchronized void start() {
        Object objM9749constructorimpl;
        if (this.started) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WechatNetwork wechatNetwork = this;
            this.manager.registerDefaultNetworkCallback(this.callback);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
            this.started = true;
        }
    }

    public final synchronized void stop() {
        if (this.started) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WechatNetwork wechatNetwork = this;
                this.manager.unregisterNetworkCallback(this.callback);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            this.started = false;
        }
    }
}
