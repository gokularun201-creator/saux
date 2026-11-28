package com.wangzan101.mika.ui.terminal;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.terminal.TerminalSession;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: TerminalWebView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0011\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0017H\u0007J\u0006\u0010\u001e\u001a\u00020\u0014J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/ui/terminal/TerminalBridge;", "", "context", "Landroid/content/Context;", "view", "Landroid/webkit/WebView;", "session", "Lcom/wangzan101/mika/terminal/TerminalSession;", "<init>", "(Landroid/content/Context;Landroid/webkit/WebView;Lcom/wangzan101/mika/terminal/TerminalSession;)V", "main", "Landroid/os/Handler;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "writes", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "ready", "", AppsAfterTask.KEY_CLOSED, "", "write", "base64", "", "resize", "cols", "", "rows", "copy", "text", AppAfterTask.CLOSE, "feed", "bytes", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TerminalBridge {
    public static final int $stable = 8;
    private volatile boolean closed;
    private final Context context;
    private final Handler main;
    private volatile boolean ready;
    private final CoroutineScope scope;
    private final TerminalSession session;
    private final WebView view;
    private final ExecutorService writes;

    public TerminalBridge(Context context, WebView view, TerminalSession session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(session, "session");
        this.context = context;
        this.view = view;
        this.session = session;
        this.main = new Handler(Looper.getMainLooper());
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.writes = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.wangzan101.mika.ui.terminal.TerminalBridge$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TerminalBridge.writes$lambda$0(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread writes$lambda$0(Runnable runnable) {
        return new Thread(runnable, "mika-terminal-input");
    }

    @JavascriptInterface
    public final void ready() {
        this.main.post(new Runnable() { // from class: com.wangzan101.mika.ui.terminal.TerminalBridge$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                TerminalBridge.ready$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ready$lambda$1(TerminalBridge terminalBridge) {
        if (terminalBridge.closed || terminalBridge.ready) {
            return;
        }
        terminalBridge.ready = true;
        byte[] bArrSnapshot = terminalBridge.session.snapshot();
        int i = 0;
        while (i < bArrSnapshot.length) {
            int iMin = Math.min(65536, bArrSnapshot.length - i) + i;
            terminalBridge.feed(ArraysKt.copyOfRange(bArrSnapshot, i, iMin));
            i = iMin;
        }
        BuildersKt__Builders_commonKt.launch$default(terminalBridge.scope, null, null, new TerminalBridge$ready$1$1(terminalBridge, null), 3, null);
    }

    @JavascriptInterface
    public final void write(String base64) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(base64, "base64");
        if (this.closed) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TerminalBridge terminalBridge = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Base64.decode(base64, 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        final byte[] bArr = (byte[]) objM9749constructorimpl;
        if (bArr == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            TerminalBridge terminalBridge2 = this;
            this.writes.execute(new Runnable() { // from class: com.wangzan101.mika.ui.terminal.TerminalBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    TerminalBridge.write$lambda$5$lambda$4(this.f$0, bArr);
                }
            });
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void write$lambda$5$lambda$4(TerminalBridge terminalBridge, byte[] bArr) {
        if (terminalBridge.closed) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            terminalBridge.session.writeBytes(bArr);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JavascriptInterface
    public final void resize(int cols, int rows) {
        if (this.closed) {
            return;
        }
        this.session.resize(cols, rows);
    }

    @JavascriptInterface
    public final void copy(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.main.post(new Runnable() { // from class: com.wangzan101.mika.ui.terminal.TerminalBridge$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                TerminalBridge.copy$lambda$6(this.f$0, text);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copy$lambda$6(TerminalBridge terminalBridge, String str) {
        ClipboardManager clipboardManager = (ClipboardManager) terminalBridge.context.getSystemService(ClipboardManager.class);
        if (clipboardManager == null) {
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText("terminal", str));
        Toast.makeText(terminalBridge.context, UiTextKt.tr(R.string.terminal_copied, new Object[0]), 0).show();
    }

    public final void close() {
        this.closed = true;
        this.ready = false;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.writes.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void feed(byte[] bytes) {
        if (this.closed || bytes.length == 0) {
            return;
        }
        this.view.evaluateJavascript("mikaWrite('" + Base64.encodeToString(bytes, 2) + "')", null);
    }
}
