package com.wangzan101.mika.ui.terminal;

import android.content.Context;
import android.graphics.Color;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewAssetLoader;
import com.wangzan101.mika.terminal.TerminalSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalWebView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"TERMINAL_URL", "", "createTerminalWebView", "Lcom/wangzan101/mika/ui/terminal/TerminalWebViewHandle;", "context", "Landroid/content/Context;", "session", "Lcom/wangzan101/mika/terminal/TerminalSession;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TerminalWebViewKt {
    private static final String TERMINAL_URL = "https://appassets.androidplatform.net/assets/terminal/index.html";

    public static final TerminalWebViewHandle createTerminalWebView(Context context, TerminalSession session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        final WebViewAssetLoader webViewAssetLoaderBuild = new WebViewAssetLoader.Builder().addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(context)).build();
        Intrinsics.checkNotNullExpressionValue(webViewAssetLoaderBuild, "build(...)");
        final WebView webView = new WebView(context);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(false);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(false);
        webView.getSettings().setSupportMultipleWindows(false);
        webView.getSettings().setSupportZoom(false);
        webView.getSettings().setBuiltInZoomControls(false);
        webView.getSettings().setDisplayZoomControls(false);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(true);
        webView.getSettings().setTextZoom(100);
        webView.getSettings().setLoadsImagesAutomatically(false);
        webView.setBackgroundColor(Color.rgb(16, 18, 16));
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setOverScrollMode(2);
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.wangzan101.mika.ui.terminal.TerminalWebViewKt$createTerminalWebView$view$1$1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                return true;
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(request, "request");
                return webViewAssetLoaderBuild.shouldInterceptRequest(request.getUrl());
            }
        });
        webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.wangzan101.mika.ui.terminal.TerminalWebViewKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return TerminalWebViewKt.createTerminalWebView$lambda$2$lambda$1(webView, view, motionEvent);
            }
        });
        TerminalBridge terminalBridge = new TerminalBridge(context, webView, session);
        webView.addJavascriptInterface(terminalBridge, "Bridge");
        webView.loadUrl(TERMINAL_URL);
        return new TerminalWebViewHandle(webView, terminalBridge);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createTerminalWebView$lambda$2$lambda$1(final WebView webView, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        view.requestFocus();
        webView.post(new Runnable() { // from class: com.wangzan101.mika.ui.terminal.TerminalWebViewKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                webView.evaluateJavascript("mikaFocus()", null);
            }
        });
        return false;
    }
}
