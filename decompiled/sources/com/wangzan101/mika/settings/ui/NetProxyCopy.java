package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebProxy;
import com.wangzan101.mika.core.net.ProxyAddress;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.NetProxyStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetProxySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/settings/ui/NetProxyCopy;", "", "<init>", "()V", "TITLE", "", "getTITLE", "()Ljava/lang/String;", "SUMMARY", "getSUMMARY", "HINT", "getHINT", "INVALID", "getINVALID", "value", "proxy", "subtitle", LazyWebPort.UNAVAILABLE, "Lcom/wangzan101/mika/cap/web/WebProxy$Mode;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetProxyCopy {
    public static final int $stable = 0;
    public static final NetProxyCopy INSTANCE = new NetProxyCopy();

    private NetProxyCopy() {
    }

    public final String getTITLE() {
        return UiTextKt.tr(R.string.net_proxy, new Object[0]);
    }

    public final String getSUMMARY() {
        return UiTextKt.tr(R.string.net_proxy_summary, new Object[0]);
    }

    public final String getHINT() {
        return UiTextKt.tr(R.string.net_proxy_hint, new Object[0]);
    }

    public final String getINVALID() {
        return UiTextKt.tr(R.string.net_proxy_invalid, new Object[0]);
    }

    public final String value(String proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        String strDisplay = NetProxyStore.INSTANCE.display(proxy);
        if (strDisplay.length() == 0) {
            strDisplay = UiTextKt.tr(R.string.settings_not_set, new Object[0]);
        }
        return strDisplay;
    }

    public final String subtitle(String proxy, WebProxy.Mode browser) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ProxyAddress proxyAddress = ProxyAddress.INSTANCE.parse(proxy);
        if (proxyAddress != null && !proxyAddress.getForApp()) {
            return UiTextKt.tr(R.string.net_proxy_container_only, new Object[0]);
        }
        if (browser == WebProxy.Mode.Unsupported) {
            return UiTextKt.tr(R.string.net_proxy_browser_unsupported, new Object[0]);
        }
        return browser == WebProxy.Mode.SocksWithCredentials ? UiTextKt.tr(R.string.net_proxy_browser_socks_auth, new Object[0]) : UiTextKt.tr(R.string.net_proxy_row_sub, new Object[0]);
    }
}
