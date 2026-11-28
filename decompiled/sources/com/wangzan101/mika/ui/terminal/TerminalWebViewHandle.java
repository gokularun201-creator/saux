package com.wangzan101.mika.ui.terminal;

import android.webkit.WebView;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalWebView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\r\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/ui/terminal/TerminalWebViewHandle;", "", "view", "Landroid/webkit/WebView;", "bridge", "Lcom/wangzan101/mika/ui/terminal/TerminalBridge;", "<init>", "(Landroid/webkit/WebView;Lcom/wangzan101/mika/ui/terminal/TerminalBridge;)V", "getView", "()Landroid/webkit/WebView;", "focus", "", "copyAll", AppAfterTask.CLOSE, "close$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalWebViewHandle {
    public static final int $stable = 8;
    private final TerminalBridge bridge;
    private final WebView view;

    public TerminalWebViewHandle(WebView view, TerminalBridge bridge) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.view = view;
        this.bridge = bridge;
    }

    public final WebView getView() {
        return this.view;
    }

    public final void focus() {
        this.view.requestFocus();
        this.view.evaluateJavascript("mikaFocus()", null);
    }

    public final void copyAll() {
        this.view.evaluateJavascript("mikaCopyAll()", null);
    }

    public final void close$app_release() {
        this.bridge.close();
        try {
            Result.Companion companion = Result.INSTANCE;
            TerminalWebViewHandle terminalWebViewHandle = this;
            this.view.destroy();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
