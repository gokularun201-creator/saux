package com.wangzan101.mika.cap.web;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewFeature;
import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.net.ProxyAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: WebProxy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebProxy;", "", "<init>", "()V", "TAG", "", "overridden", "", "mode", "Lcom/wangzan101/mika/cap/web/WebProxy$Mode;", "address", "Lcom/wangzan101/mika/core/net/ProxyAddress;", "supported", "rules", "", "apply", "", "context", "Landroid/content/Context;", "applyNow", "credentialsFor", "Lkotlin/Pair;", "host", "Mode", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebProxy {
    private static final String TAG = "MikaWebProxy";
    private static volatile boolean overridden;
    public static final WebProxy INSTANCE = new WebProxy();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WebProxy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebProxy$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "Applied", "Unsupported", "SocksWithCredentials", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        Off,
        Applied,
        Unsupported,
        SocksWithCredentials;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyNow$lambda$11$lambda$10() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyNow$lambda$6() {
    }

    private WebProxy() {
    }

    public final Mode mode(ProxyAddress address, boolean supported) {
        if (address == null) {
            return Mode.Off;
        }
        if (supported) {
            return (address.getSocks() && address.getHasCredentials()) ? Mode.SocksWithCredentials : Mode.Applied;
        }
        return Mode.Unsupported;
    }

    public final List<String> rules(ProxyAddress address) {
        Intrinsics.checkNotNullParameter(address, "address");
        String host = StringsKt.contains$default((CharSequence) address.getHost(), AbstractJsonLexerKt.COLON, false, 2, (Object) null) ? "[" + address.getHost() + "]" : address.getHost();
        return address.getSocks() ? CollectionsKt.listOf((Object[]) new String[]{"socks5://" + host + ":" + address.getPort(), "socks://" + host + ":" + address.getPort()}) : CollectionsKt.listOf("http://" + host + ":" + address.getPort());
    }

    public final boolean supported() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebProxy webProxy = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final Mode mode() {
        ProxyAddress proxyAddressCurrent = NetProxy.INSTANCE.getShared().current();
        WebProxy webProxy = INSTANCE;
        return webProxy.mode(proxyAddressCurrent, proxyAddressCurrent != null && webProxy.supported());
    }

    public final void apply(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final ProxyAddress proxyAddressCurrent = NetProxy.INSTANCE.getShared().current();
        if (proxyAddressCurrent != null || overridden) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebProxy$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    WebProxy.apply$lambda$4(proxyAddressCurrent);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void apply$lambda$4(ProxyAddress proxyAddress) {
        Object objM9749constructorimpl;
        WebProxy webProxy = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            webProxy.applyNow(proxyAddress);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "proxy override failed: " + thM9752exceptionOrNullimpl.getClass().getSimpleName());
        }
    }

    private final void applyNow(ProxyAddress address) {
        Object objM9749constructorimpl;
        if (supported()) {
            ProxyController proxyController = ProxyController.getInstance();
            Intrinsics.checkNotNullExpressionValue(proxyController, "getInstance(...)");
            if (mode(address, true) != Mode.Applied || address == null) {
                if (overridden) {
                    proxyController.clearProxyOverride(new Executor() { // from class: com.wangzan101.mika.cap.web.WebProxy$$ExternalSyntheticLambda0
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            runnable.run();
                        }
                    }, new Runnable() { // from class: com.wangzan101.mika.cap.web.WebProxy$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebProxy.applyNow$lambda$6();
                        }
                    });
                }
                overridden = false;
                return;
            }
            Iterator<String> it = rules(address).iterator();
            while (it.hasNext()) {
                ProxyConfig.Builder builderBypassSimpleHostnames = new ProxyConfig.Builder().addProxyRule(it.next()).bypassSimpleHostnames();
                Iterator<T> it2 = LocalHosts.INSTANCE.getBYPASS_RULES().iterator();
                while (it2.hasNext()) {
                    builderBypassSimpleHostnames.addBypassRule((String) it2.next());
                }
                ProxyConfig proxyConfigBuild = builderBypassSimpleHostnames.build();
                Intrinsics.checkNotNullExpressionValue(proxyConfigBuild, "build(...)");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    WebProxy webProxy = this;
                    proxyController.setProxyOverride(proxyConfigBuild, new Executor() { // from class: com.wangzan101.mika.cap.web.WebProxy$$ExternalSyntheticLambda2
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            runnable.run();
                        }
                    }, new Runnable() { // from class: com.wangzan101.mika.cap.web.WebProxy$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            WebProxy.applyNow$lambda$11$lambda$10();
                        }
                    });
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                    overridden = true;
                    return;
                }
            }
        }
    }

    public final Pair<String, String> credentialsFor(String host) {
        ProxyAddress proxyAddressCurrent = NetProxy.INSTANCE.getShared().current();
        if (proxyAddressCurrent == null || proxyAddressCurrent.getSocks() || !proxyAddressCurrent.getHasCredentials() || host == null || !StringsKt.equals(StringsKt.removeSurrounding(host, (CharSequence) "[", (CharSequence) "]"), proxyAddressCurrent.getHost(), true)) {
            return null;
        }
        return TuplesKt.to(proxyAddressCurrent.getUser(), proxyAddressCurrent.getPassword());
    }
}
