package com.wangzan101.mika.cap.web;

import android.content.Context;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import androidx.webkit.WebViewAssetLoader;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.takeover.HandoverActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebStack.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 V2\u00020\u0001:\u0002UVB=\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00052\b\u00103\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010<\u001a\u0002012\u0006\u0010*\u001a\u00020+J\u000e\u0010=\u001a\u00020(2\u0006\u0010*\u001a\u00020+J\u0016\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020+2\u0006\u0010@\u001a\u00020+J\u000e\u0010A\u001a\u0002012\u0006\u0010*\u001a\u00020+JD\u0010B\u001a\u0002012\u0006\u0010C\u001a\u00020\u00052\b\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010E\u001a\u00020F2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020(0H2\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010F0!J\u0010\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u000201J\u0006\u0010S\u001a\u00020(J\u0010\u0010T\u001a\u0002012\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u00104\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00105\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u00108\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b9\u00107R\u0011\u0010:\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b;\u00107R(\u0010N\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020F\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006W"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebStack;", "", "context", "Landroid/content/Context;", "taskId", "", "host", "Lcom/wangzan101/mika/cap/web/WebHost;", "pool", "Lcom/wangzan101/mika/cap/web/WebTabPool;", VoiceVendors.F_WORKSPACE, "Lcom/wangzan101/mika/cap/web/WebStack$Workspace;", "keeper", "Lcom/wangzan101/mika/cap/web/PageKeeper;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/wangzan101/mika/cap/web/WebHost;Lcom/wangzan101/mika/cap/web/WebTabPool;Lcom/wangzan101/mika/cap/web/WebStack$Workspace;Lcom/wangzan101/mika/cap/web/PageKeeper;)V", "getTaskId", "()Ljava/lang/String;", "getHost", "()Lcom/wangzan101/mika/cap/web/WebHost;", "getPool", "()Lcom/wangzan101/mika/cap/web/WebTabPool;", "transfers", "Lkotlinx/coroutines/CoroutineScope;", "files", "Lcom/wangzan101/mika/cap/web/WebFiles;", "getFiles", "()Lcom/wangzan101/mika/cap/web/WebFiles;", "screen", "Lcom/wangzan101/mika/cap/web/WebScreen;", "getScreen", "()Lcom/wangzan101/mika/cap/web/WebScreen;", "keepOrigin", "Lkotlin/Function0;", "Lcom/wangzan101/mika/cap/web/KeptOrigin;", "getKeepOrigin", "()Lkotlin/jvm/functions/Function0;", "setKeepOrigin", "(Lkotlin/jvm/functions/Function0;)V", "onDownload", "", "f", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", ImagesContract.URL, "ua", "cd", "mime", "sameOrigin", "", "a", "b", "handedTab", "handedOver", "getHandedOver", "()Z", "hasVisibleTab", "getHasVisibleTab", "onBorrowedTab", "getOnBorrowedTab", "borrow", "giveBack", "swapBorrowed", "prev", HelperHandoff.KEY_NEXT, "adopt", "showForTakeover", HelperHandoff.KEY_REASON, "message", "waitKey", "", "actions", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/web/WebHandover$Action;", "currentKey", "returnFromTakeover", "Lcom/wangzan101/mika/takeover/HandoverActivity;", "loggedIn", "borrowedTouches", "getBorrowedTouches", "()Lkotlin/jvm/functions/Function1;", "setBorrowedTouches", "(Lkotlin/jvm/functions/Function1;)V", AppAfterTask.CLOSE, "handOff", "Workspace", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebStack {
    private static final String TAG = "MikaWebStack";
    private volatile Function1<? super WebTab, Integer> borrowedTouches;
    private final Context context;
    private final WebFiles files;
    private volatile WebTab handedTab;
    private final WebHost host;
    private volatile Function0<KeptOrigin> keepOrigin;
    private final PageKeeper keeper;
    private final WebTabPool pool;
    private final WebScreen screen;
    private final String taskId;
    private final CoroutineScope transfers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ WebStack(Context context, String str, WebHost webHost, WebTabPool webTabPool, Workspace workspace, PageKeeper pageKeeper, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, webHost, webTabPool, workspace, pageKeeper);
    }

    private WebStack(Context context, String str, WebHost webHost, WebTabPool webTabPool, Workspace workspace, final PageKeeper pageKeeper) {
        this.context = context;
        this.taskId = str;
        this.host = webHost;
        this.pool = webTabPool;
        this.keeper = pageKeeper;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.transfers = CoroutineScope;
        final WebFiles webFiles = workspace != null ? new WebFiles(context, workspace.getDir(), new WebDownloads(workspace.getDir(), workspace.getGate(), workspace.getTree(), NetProxy.client$default(NetProxy.INSTANCE.getShared(), null, 1, null), new Function1() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebStack.files$lambda$1$lambda$0((String) obj);
            }
        }, CoroutineScope, 0L, 0L, 0, 0L, 0L, null, null, 8128, null), workspace.getGate(), CoroutineScope, 0L, 32, null) : null;
        this.files = webFiles;
        this.screen = new WebScreen(webTabPool, str, webHost, WebStack$screen$1.INSTANCE, webFiles, pageKeeper != null ? new Function0() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebStack.screen$lambda$3$lambda$2(pageKeeper);
            }
        } : null);
        if (webFiles != null) {
            webTabPool.setDownloadHandler(new Function5() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return WebStack.lambda$5$lambda$4(this.f$0, webFiles, (WebTab) obj, (String) obj2, (String) obj3, (String) obj4, (String) obj5);
                }
            });
        }
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final WebHost getHost() {
        return this.host;
    }

    public final WebTabPool getPool() {
        return this.pool;
    }

    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebStack$Workspace;", "", "dir", "Ljava/io/File;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;)V", "getDir", "()Ljava/io/File;", "getGate", "()Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "getTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Workspace {
        public static final int $stable = 8;
        private final File dir;
        private final WorkspaceFileGate gate;
        private final SandboxTree tree;

        public Workspace(File dir, WorkspaceFileGate gate, SandboxTree tree) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(gate, "gate");
            Intrinsics.checkNotNullParameter(tree, "tree");
            this.dir = dir;
            this.gate = gate;
            this.tree = tree;
        }

        public final File getDir() {
            return this.dir;
        }

        public final WorkspaceFileGate getGate() {
            return this.gate;
        }

        public final SandboxTree getTree() {
            return this.tree;
        }
    }

    public final WebFiles getFiles() {
        return this.files;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String files$lambda$1$lambda$0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return WebTab.INSTANCE.cookieManager().getCookie(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KeptPage screen$lambda$3$lambda$2(PageKeeper pageKeeper) {
        return pageKeeper.getPage().getValue();
    }

    public final WebScreen getScreen() {
        return this.screen;
    }

    public final Function0<KeptOrigin> getKeepOrigin() {
        return this.keepOrigin;
    }

    public final void setKeepOrigin(Function0<KeptOrigin> function0) {
        this.keepOrigin = function0;
    }

    static final Unit lambda$5$lambda$4(WebStack webStack, WebFiles webFiles, WebTab tab, String url, String ua, String str, String str2) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ua, "ua");
        webStack.onDownload(webFiles, tab, url, ua, str, str2);
        return Unit.INSTANCE;
    }

    private final void onDownload(WebFiles f, final WebTab tab, final String url, final String ua, final String cd, final String mime) {
        final WebDownloads downloads = f.getDownloads();
        WebStack$onDownload$pageName$1 webStack$onDownload$pageName$1 = new WebStack$onDownload$pageName$1(this, tab, url, null);
        if (StringsKt.startsWith(url, "http://", true) || StringsKt.startsWith(url, "https://", true)) {
            final String url2 = tab.getView().getUrl();
            final WebStack$onDownload$viaPage$1 webStack$onDownload$viaPage$1 = !sameOrigin(url, url2) ? null : new WebStack$onDownload$viaPage$1(this, tab, url, null);
            downloads.withPageName(webStack$onDownload$pageName$1, new Function1() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.onDownload$lambda$6(downloads, url, ua, cd, mime, url2, webStack$onDownload$viaPage$1, (String) obj);
                }
            });
        } else if (StringsKt.startsWith(url, "blob:", true)) {
            downloads.withPageName(webStack$onDownload$pageName$1, new Function1() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.onDownload$lambda$7(downloads, url, cd, mime, this, tab, (String) obj);
                }
            });
        } else if (StringsKt.startsWith(url, "data:", true)) {
            downloads.withPageName(webStack$onDownload$pageName$1, new Function1() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WebStack.onDownload$lambda$8(downloads, url, cd, (String) obj);
                }
            });
        } else {
            Log.i(TAG, "download with an unsupported address ignored");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$6(WebDownloads webDownloads, String str, String str2, String str3, String str4, String str5, Function2 function2, String str6) {
        webDownloads.start(str, str2, str3, str4, str5, str6, function2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$7(WebDownloads webDownloads, String str, String str2, String str3, WebStack webStack, WebTab webTab, String str4) {
        webDownloads.startFrom(str, str2, str3, str4, new WebStack$onDownload$2$1(webStack, webTab, str, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDownload$lambda$8(WebDownloads webDownloads, String str, String str2, String str3) {
        webDownloads.dataUrl(str, str2, str3);
        return Unit.INSTANCE;
    }

    private static final String sameOrigin$origin(String str) {
        HttpUrl httpUrl;
        if (str == null || (httpUrl = HttpUrl.INSTANCE.parse(str)) == null) {
            return null;
        }
        return httpUrl.scheme() + "://" + httpUrl.host() + ":" + httpUrl.port();
    }

    private final boolean sameOrigin(String a, String b) {
        String strSameOrigin$origin = sameOrigin$origin(a);
        if (strSameOrigin$origin == null) {
            return false;
        }
        return Intrinsics.areEqual(strSameOrigin$origin, sameOrigin$origin(b));
    }

    public final boolean getHandedOver() {
        return this.handedTab != null;
    }

    public final boolean getHasVisibleTab() {
        return this.pool.current(this.taskId) != null;
    }

    public final boolean getOnBorrowedTab() {
        WebTab webTabCurrent = this.pool.current(this.taskId);
        return webTabCurrent != null && this.pool.isExternal(webTabCurrent.getId());
    }

    public final boolean borrow(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        boolean zAttachExternal = this.pool.attachExternal(this.taskId, tab);
        if (zAttachExternal) {
            Log.i(TAG, "task " + this.taskId + " borrowed tab " + tab.getId());
        }
        return zAttachExternal;
    }

    public final void giveBack(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (this.pool.detachExternal(tab.getId())) {
            Log.i(TAG, "task " + this.taskId + " returned tab " + tab.getId());
        }
    }

    public final void swapBorrowed(WebTab prev, WebTab next) {
        Intrinsics.checkNotNullParameter(prev, "prev");
        Intrinsics.checkNotNullParameter(next, "next");
        boolean z = this.pool.current(this.taskId) == prev;
        giveBack(prev);
        if (z || this.pool.current(this.taskId) == null) {
            borrow(next);
        }
    }

    public final boolean adopt(WebTab tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        boolean z = this.pool.current(this.taskId) == tab;
        giveBack(tab);
        boolean zAdopt = this.pool.adopt(this.taskId, tab, z);
        if (zAdopt) {
            Log.i(TAG, "task " + this.taskId + " adopted tab " + tab.getId());
        }
        return zAdopt;
    }

    public final boolean showForTakeover(String reason, String message, int waitKey, Function1<? super WebHandover.Action, Unit> actions, Function0<Integer> currentKey) {
        boolean zShow;
        String url;
        String strHost;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(currentKey, "currentKey");
        WebTab webTabCurrent = this.pool.current(this.taskId);
        if (webTabCurrent == null) {
            return false;
        }
        this.pool.lock(webTabCurrent.getId());
        if (this.pool.isExternal(webTabCurrent.getId())) {
            zShow = !webTabCurrent.getDestroyed();
        } else {
            zShow = WebHandover.INSTANCE.show(this.context, webTabCurrent, this.host, reason, message, waitKey, this.taskId, actions, currentKey);
        }
        if (zShow) {
            this.handedTab = webTabCurrent;
        } else {
            this.pool.unlock(webTabCurrent.getId());
        }
        if (zShow && SiteRegistry.INSTANCE.getCHALLENGE_KINDS().contains(reason) && (url = webTabCurrent.getView().getUrl()) != null) {
            if (!StringsKt.startsWith$default(url, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
                url = null;
            }
            if (url != null && (strHost = WebUrlPolicy.INSTANCE.host(url)) != null) {
                WebSites.INSTANCE.registry(this.context).challenged(strHost, reason);
            }
        }
        return zShow;
    }

    public final HandoverActivity returnFromTakeover(boolean loggedIn) {
        WebTab webTab = this.handedTab;
        if (webTab == null) {
            return null;
        }
        this.handedTab = null;
        if (this.pool.isExternal(webTab.getId())) {
            this.pool.unlock(webTab.getId());
            if (loggedIn && !webTab.getDestroyed()) {
                LoginProbe.INSTANCE.probe(webTab, new Function2() { // from class: com.wangzan101.mika.cap.web.WebStack$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WebStack.returnFromTakeover$lambda$15(this.f$0, (String) obj, (LoginState) obj2);
                    }
                });
            }
            Function1<? super WebTab, Integer> function1 = this.borrowedTouches;
            int iIntValue = function1 != null ? function1.invoke(webTab).intValue() : 0;
            String title = webTab.getView().getTitle();
            return new HandoverActivity(iIntValue, (title == null || StringsKt.isBlank(title)) ? null : title, null, 4, null);
        }
        HandoverActivity handoverActivityEnd = WebHandover.INSTANCE.end(loggedIn, WebSites.INSTANCE.registry(this.context), webTab);
        this.pool.unlock(webTab.getId());
        return handoverActivityEnd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit returnFromTakeover$lambda$15(WebStack webStack, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoginState.SignedIn) {
            WebSites.INSTANCE.registry(webStack.context).markLoggedIn(host);
        }
        return Unit.INSTANCE;
    }

    public final Function1<WebTab, Integer> getBorrowedTouches() {
        return this.borrowedTouches;
    }

    public final void setBorrowedTouches(Function1<? super WebTab, Integer> function1) {
        this.borrowedTouches = function1;
    }

    public final void close() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Unit unit;
        boolean z = false;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebStack webStack = this;
            objM9749constructorimpl = Result.m9749constructorimpl(returnFromTakeover(false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(TAG, "takeover not returned cleanly", thM9752exceptionOrNullimpl);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            WebStack webStack2 = this;
            WebTabPool webTabPool = this.pool;
            String str = this.taskId;
            WebScreen.KeepMark keepMark = this.screen.getKeepMark();
            objM9749constructorimpl2 = Result.m9749constructorimpl(webTabPool.closeKeeping(str, keepMark != null ? keepMark.getTabId() : null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
        if (thM9752exceptionOrNullimpl2 != null) {
            Log.w(TAG, "kept page not released", thM9752exceptionOrNullimpl2);
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        WebTab webTab = (WebTab) objM9749constructorimpl2;
        try {
            Result.Companion companion5 = Result.INSTANCE;
            WebStack webStack3 = this;
            this.pool.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
        if (webTab != null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                WebStack webStack4 = this;
                objM9749constructorimpl3 = Result.m9749constructorimpl(Boolean.valueOf(handOff(webTab)));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
            Throwable thM9752exceptionOrNullimpl3 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
            if (thM9752exceptionOrNullimpl3 != null) {
                Log.w(TAG, "kept page not handed off", thM9752exceptionOrNullimpl3);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                objM9749constructorimpl3 = false;
            }
            if (((Boolean) objM9749constructorimpl3).booleanValue()) {
                z = true;
            }
        }
        if (webTab != null && !z) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                WebStack webStack5 = this;
                webTab.destroy();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th5));
            }
        }
        if (!z) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                WebStack webStack6 = this;
                this.host.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th6));
            }
        }
        try {
            Result.Companion companion13 = Result.INSTANCE;
            WebStack webStack7 = this;
            WebFiles webFiles = this.files;
            if (webFiles != null) {
                webFiles.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th7));
        }
        CoroutineScopeKt.cancel$default(this.transfers, null, 1, null);
    }

    private final boolean handOff(WebTab tab) {
        Function0<KeptOrigin> function0;
        KeptOrigin keptOriginInvoke;
        PageKeeper pageKeeper = this.keeper;
        return (pageKeeper == null || (function0 = this.keepOrigin) == null || (keptOriginInvoke = function0.invoke()) == null || pageKeeper.keep(tab, this.host, keptOriginInvoke) == null) ? false : true;
    }

    /* JADX INFO: compiled from: WebStack.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0002\b\u0014JV\u0010\u0015\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebStack$Companion;", "", "<init>", "()V", "TAG", "", "childPort", "Lcom/wangzan101/mika/cap/web/LazyWebPort;", "context", "Landroid/content/Context;", "childId", "widthPx", "", "heightPx", "densityDpi", "resources", "Lcom/wangzan101/mika/core/run/ResourceScope;", "assetLoaders", "", "Landroidx/webkit/WebViewAssetLoader;", "childPort$app_release", "create", "Lcom/wangzan101/mika/cap/web/WebStack;", "taskId", VoiceVendors.F_WORKSPACE, "Lcom/wangzan101/mika/cap/web/WebStack$Workspace;", "keeper", "Lcom/wangzan101/mika/cap/web/PageKeeper;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LazyWebPort childPort$app_release(Context context, String childId, int widthPx, int heightPx, int densityDpi, ResourceScope resources, List<WebViewAssetLoader> assetLoaders) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(childId, "childId");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(assetLoaders, "assetLoaders");
            return new LazyWebPort(new WebStack$Companion$childPort$1(resources, context, childId, widthPx, heightPx, densityDpi, assetLoaders, null));
        }

        public final WebStack create(Context context, String taskId, int widthPx, int heightPx, int densityDpi, List<WebViewAssetLoader> assetLoaders, Workspace workspace, PageKeeper keeper) throws Exception {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(assetLoaders, "assetLoaders");
            WebHost webHost = new WebHost(context, widthPx, heightPx, densityDpi);
            try {
                WebTabPool webTabPool = new WebTabPool(context, webHost, 0, null, assetLoaders, WebSites.INSTANCE.registry(context), null, 76, null);
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new WebStack(applicationContext, taskId, webHost, webTabPool, workspace, keeper, null);
            } catch (Exception e) {
                webHost.close();
                throw e;
            }
        }
    }
}
