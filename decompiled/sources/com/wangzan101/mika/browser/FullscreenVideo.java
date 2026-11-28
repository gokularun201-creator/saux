package com.wangzan101.mika.browser;

import android.view.View;
import android.webkit.WebChromeClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserBrowser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/browser/FullscreenVideo;", "", "view", "Landroid/view/View;", "callback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "<init>", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "getView", "()Landroid/view/View;", "getCallback", "()Landroid/webkit/WebChromeClient$CustomViewCallback;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullscreenVideo {
    public static final int $stable = 8;
    private final WebChromeClient.CustomViewCallback callback;
    private final View view;

    public FullscreenVideo(View view, WebChromeClient.CustomViewCallback callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.view = view;
        this.callback = callback;
    }

    public final WebChromeClient.CustomViewCallback getCallback() {
        return this.callback;
    }

    public final View getView() {
        return this.view;
    }
}
