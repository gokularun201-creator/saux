package com.wangzan101.mika.browser;

import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.wangzan101.mika.cap.web.WebTab;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/browser/FilePickRequest;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "callback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "params", "Landroid/webkit/WebChromeClient$FileChooserParams;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)V", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "getCallback", "()Landroid/webkit/ValueCallback;", "getParams", "()Landroid/webkit/WebChromeClient$FileChooserParams;", "id", "", "getId", "()Ljava/lang/String;", "started", "", "getStarted", "()Z", "setStarted", "(Z)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilePickRequest {
    public static final int $stable = 8;
    private final ValueCallback<Uri[]> callback;
    private final String id;
    private final WebChromeClient.FileChooserParams params;
    private volatile boolean started;
    private final WebTab tab;

    public FilePickRequest(WebTab tab, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(params, "params");
        this.tab = tab;
        this.callback = callback;
        this.params = params;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.id = string;
    }

    public final ValueCallback<Uri[]> getCallback() {
        return this.callback;
    }

    public final WebChromeClient.FileChooserParams getParams() {
        return this.params;
    }

    public final WebTab getTab() {
        return this.tab;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getStarted() {
        return this.started;
    }

    public final void setStarted(boolean z) {
        this.started = z;
    }
}
