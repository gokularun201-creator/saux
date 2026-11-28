package com.wangzan101.mika.cap.web;

import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.web.ExternalLink;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PageKeeper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0093\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n*\u0001 \b\u0007\u0018\u0000 @2\u00020\u0001:\u0003>?@B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ \u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0010J\r\u0010,\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010-J\b\u0010.\u001a\u0004\u0018\u00010$J \u0010/\u001a\u0012\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u000101\u0018\u0001002\b\u00102\u001a\u0004\u0018\u000101J\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010504J\b\u00106\u001a\u000207H\u0016J \u00108\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\b\u0018\u0001002\b\u00109\u001a\u0004\u0018\u000101H\u0016J\u0010\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u000201H\u0016J\u0010\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageKeeper;", "Lcom/wangzan101/mika/cap/web/TabBudget$Member;", "context", "Landroid/content/Context;", "budget", "Lcom/wangzan101/mika/cap/web/TabBudget;", "clock", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/web/TabBudget;Lkotlin/jvm/functions/Function0;)V", "main", "Landroid/os/Handler;", "onClosed", "Lkotlin/Function2;", "Lcom/wangzan101/mika/cap/web/KeptPage;", "Lcom/wangzan101/mika/core/cap/web/KeptPageClose;", "", "getOnClosed", "()Lkotlin/jvm/functions/Function2;", "setOnClosed", "(Lkotlin/jvm/functions/Function2;)V", "slot", "Lcom/wangzan101/mika/cap/web/KeptPageSlot;", "Lcom/wangzan101/mika/cap/web/PageKeeper$Held;", "page", "Lkotlinx/coroutines/flow/StateFlow;", "getPage", "()Lkotlinx/coroutines/flow/StateFlow;", "expiry", "Ljava/lang/Runnable;", "memory", "com/wangzan101/mika/cap/web/PageKeeper$memory$1", "Lcom/wangzan101/mika/cap/web/PageKeeper$memory$1;", "keep", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "host", "Lcom/wangzan101/mika/cap/web/WebHost;", "origin", "Lcom/wangzan101/mika/cap/web/KeptOrigin;", AppAfterTask.CLOSE, "", HelperHandoff.KEY_REASON, "remainingMs", "()Ljava/lang/Long;", "keptTab", "recordFor", "Lkotlin/Pair;", "", "runId", "frames", "Lkotlinx/coroutines/flow/Flow;", "Landroid/graphics/Bitmap;", "tabCount", "", "oldestSpare", "except", "evictForBudget", "tabId", "release", "h", "Held", "Listener", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageKeeper implements TabBudget.Member {

    @Deprecated
    public static final long CHECK_MS = 60000;

    @Deprecated
    public static final long FRAME_MS = 500;

    @Deprecated
    public static final String TAG = "MikaPageKeeper";
    private final TabBudget budget;
    private final Context context;
    private final Runnable expiry;
    private final Handler main;
    private final PageKeeper$memory$1 memory;
    private volatile Function2<? super KeptPage, ? super KeptPageClose, Unit> onClosed;
    private final KeptPageSlot<Held> slot;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Override // com.wangzan101.mika.cap.web.TabBudget.Member
    public void evictForBudget(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // com.wangzan101.mika.cap.web.TabBudget.Member
    public Pair<String, Long> oldestSpare(String except) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r12v3, types: [com.wangzan101.mika.cap.web.PageKeeper$memory$1] */
    public PageKeeper(Context context, TabBudget budget, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(budget, "budget");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.context = context;
        this.budget = budget;
        this.main = new Handler(Looper.getMainLooper());
        this.onClosed = new Function2() { // from class: com.wangzan101.mika.cap.web.PageKeeper$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PageKeeper.onClosed$lambda$0((KeptPage) obj, (KeptPageClose) obj2);
            }
        };
        this.slot = new KeptPageSlot<>(clock, new PageKeeper$slot$1(this), new Function2() { // from class: com.wangzan101.mika.cap.web.PageKeeper$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PageKeeper.slot$lambda$1(this.f$0, (KeptPage) obj, (KeptPageClose) obj2);
            }
        }, 0L, 8, null);
        this.expiry = new Runnable() { // from class: com.wangzan101.mika.cap.web.PageKeeper$expiry$1
            @Override // java.lang.Runnable
            public void run() {
                Long lRemainingMs;
                if (this.this$0.slot.expireIfDue() || (lRemainingMs = this.this$0.slot.remainingMs()) == null) {
                    return;
                }
                this.this$0.main.postDelayed(this, RangesKt.coerceIn(lRemainingMs.longValue(), 1000L, 60000L));
            }
        };
        ?? r12 = new ComponentCallbacks2() { // from class: com.wangzan101.mika.cap.web.PageKeeper$memory$1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            }

            @Override // android.content.ComponentCallbacks
            @Deprecated(message = "Deprecated in Java")
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int level) {
                if (level == 15 || level >= 80) {
                    this.this$0.close(KeptPageClose.Memory);
                }
            }
        };
        this.memory = r12;
        context.getApplicationContext().registerComponentCallbacks((ComponentCallbacks) r12);
        budget.join(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageKeeper$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ PageKeeper(Context context, TabBudget tabBudget, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, tabBudget, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageKeeper$Held;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "host", "Lcom/wangzan101/mika/cap/web/WebHost;", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/WebHost;)V", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "getHost", "()Lcom/wangzan101/mika/cap/web/WebHost;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Held {
        public static final int $stable = 8;
        private final WebHost host;
        private final WebTab tab;

        public Held(WebTab tab, WebHost host) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(host, "host");
            this.tab = tab;
            this.host = host;
        }

        public final WebHost getHost() {
            return this.host;
        }

        public final WebTab getTab() {
            return this.tab;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClosed$lambda$0(KeptPage keptPage, KeptPageClose keptPageClose) {
        Intrinsics.checkNotNullParameter(keptPage, "<unused var>");
        Intrinsics.checkNotNullParameter(keptPageClose, "<unused var>");
        return Unit.INSTANCE;
    }

    public final Function2<KeptPage, KeptPageClose, Unit> getOnClosed() {
        return this.onClosed;
    }

    public final void setOnClosed(Function2<? super KeptPage, ? super KeptPageClose, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.onClosed = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit slot$lambda$1(PageKeeper pageKeeper, KeptPage p, KeptPageClose r) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(r, "r");
        Log.i(TAG, "kept page " + p.getId() + " closed: " + r.getWire());
        pageKeeper.main.removeCallbacks(pageKeeper.expiry);
        pageKeeper.onClosed.invoke(p, r);
        return Unit.INSTANCE;
    }

    public final StateFlow<KeptPage> getPage() {
        return this.slot.getPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageKeeper$Listener;", "Lcom/wangzan101/mika/cap/web/WebTab$Listener;", "id", "", "<init>", "(Lcom/wangzan101/mika/cap/web/PageKeeper;J)V", "getId", "()J", "onCrashed", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    final class Listener implements WebTab.Listener {
        private final long id;

        public Listener(long j) {
            this.id = j;
        }

        public final long getId() {
            return this.id;
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onCloseWindow(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onCloseWindow(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public boolean onCreateWindow(WebTab webTab, boolean z, Message message) {
            return WebTab.Listener.DefaultImpls.onCreateWindow(this, webTab, z, message);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onDialog(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onDialog(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onDownload(WebTab webTab, String str, String str2, String str3, String str4) {
            WebTab.Listener.DefaultImpls.onDownload(this, webTab, str, str2, str3, str4);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onExitFullscreen(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onExitFullscreen(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onExternalLink(WebTab webTab, ExternalLink externalLink) {
            WebTab.Listener.DefaultImpls.onExternalLink(this, webTab, externalLink);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public boolean onFileChooser(WebTab webTab, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return WebTab.Listener.DefaultImpls.onFileChooser(this, webTab, valueCallback, fileChooserParams);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public boolean onFullscreen(WebTab webTab, View view, WebChromeClient.CustomViewCallback customViewCallback) {
            return WebTab.Listener.DefaultImpls.onFullscreen(this, webTab, view, customViewCallback);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onGeolocationPermissionsHidePrompt(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onGeolocationPermissionsHidePrompt(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public boolean onGeolocationRequest(WebTab webTab, String str, GeolocationPermissions.Callback callback) {
            return WebTab.Listener.DefaultImpls.onGeolocationRequest(this, webTab, str, callback);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onIcon(WebTab webTab, Bitmap bitmap) {
            WebTab.Listener.DefaultImpls.onIcon(this, webTab, bitmap);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onPageChanged(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onPageChanged(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onPageFinished(WebTab webTab) {
            WebTab.Listener.DefaultImpls.onPageFinished(this, webTab);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public boolean onPermissionRequest(WebTab webTab, PermissionRequest permissionRequest) {
            return WebTab.Listener.DefaultImpls.onPermissionRequest(this, webTab, permissionRequest);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onPermissionRequestCanceled(WebTab webTab, PermissionRequest permissionRequest) {
            WebTab.Listener.DefaultImpls.onPermissionRequestCanceled(this, webTab, permissionRequest);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onPopupRefused(WebTab webTab, String str) {
            WebTab.Listener.DefaultImpls.onPopupRefused(this, webTab, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onCrashed$lambda$0(PageKeeper pageKeeper, Listener listener, WebTab webTab) {
            pageKeeper.slot.closeIf(listener.id, webTab.getReclaimed() ? KeptPageClose.Memory : KeptPageClose.Crashed);
        }

        @Override // com.wangzan101.mika.cap.web.WebTab.Listener
        public void onCrashed(final WebTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Handler handler = PageKeeper.this.main;
            final PageKeeper pageKeeper = PageKeeper.this;
            handler.post(new Runnable() { // from class: com.wangzan101.mika.cap.web.PageKeeper$Listener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PageKeeper.Listener.onCrashed$lambda$0(pageKeeper, this, tab);
                }
            });
        }
    }

    public final KeptPage keep(WebTab tab, WebHost host, KeptOrigin origin) {
        String strHost;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("PageKeeper.keep must run on the main thread".toString());
        }
        if (tab.getDestroyed() || tab.getCrashed() || host.getClosed()) {
            return null;
        }
        String url = tab.getView().getUrl();
        if (url == null || (strHost = WebUrlPolicy.INSTANCE.host(url)) == null) {
            strHost = url == null ? "" : url;
        }
        WebHost.attach$default(host, tab, false, 2, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            PageKeeper pageKeeper = this;
            WebTab.INSTANCE.cookieManager().flush();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        KeptPage keptPageKeep = this.slot.keep(new Held(tab, host), origin, strHost, url, tab.getView().getTitle());
        tab.setListener(new Listener(keptPageKeep.getId()));
        this.main.removeCallbacks(this.expiry);
        this.main.postDelayed(this.expiry, RangesKt.coerceIn(keptPageKeep.getClosesAt() - keptPageKeep.getKeptAt(), 1000L, 60000L));
        Log.i(TAG, "kept page " + keptPageKeep.getId() + " on " + strHost + " from conversation " + keptPageKeep.getConversationId());
        return keptPageKeep;
    }

    public final boolean close(final KeptPageClose reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            if (this.slot.getPage().getValue() == null) {
                return false;
            }
            this.main.post(new Runnable() { // from class: com.wangzan101.mika.cap.web.PageKeeper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PageKeeper.close$lambda$4(this.f$0, reason);
                }
            });
            return true;
        }
        return this.slot.close(reason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$4(PageKeeper pageKeeper, KeptPageClose keptPageClose) {
        pageKeeper.slot.close(keptPageClose);
    }

    public final Long remainingMs() {
        return this.slot.remainingMs();
    }

    public final WebTab keptTab() {
        Held heldHandle = this.slot.handle();
        if (heldHandle != null) {
            return heldHandle.getTab();
        }
        return null;
    }

    public final Pair<String, String> recordFor(String runId) {
        return this.slot.recordFor(runId);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.PageKeeper$frames$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.PageKeeper$frames$1", f = "PageKeeper.kt", i = {0, 1}, l = {123, 124}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class C10511 extends SuspendLambda implements Function2<FlowCollector<? super Bitmap>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C10511(Continuation<? super C10511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C10511 c10511 = PageKeeper.this.new C10511(continuation);
            c10511.L$0 = obj;
            return c10511;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Bitmap> flowCollector, Continuation<? super Unit> continuation) {
            return ((C10511) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x003d  */
        /* JADX WARN: Code duplicated, block: B:19:0x004a  */
        /* JADX WARN: Code duplicated, block: B:21:0x004d  */
        /* JADX WARN: Code duplicated, block: B:24:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x005f  */
        /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006d -> B:7:0x0015). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x005f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r7)
            L15:
                r7 = r1
                goto L2e
            L17:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1f:
                java.lang.Object r1 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L60
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            L2e:
                com.wangzan101.mika.cap.web.PageKeeper r1 = com.wangzan101.mika.cap.web.PageKeeper.this
                com.wangzan101.mika.cap.web.KeptPageSlot r1 = com.wangzan101.mika.cap.web.PageKeeper.access$getSlot$p(r1)
                java.lang.Object r1 = r1.handle()
                com.wangzan101.mika.cap.web.PageKeeper$Held r1 = (com.wangzan101.mika.cap.web.PageKeeper.Held) r1
                r4 = 0
                if (r1 == 0) goto L51
                com.wangzan101.mika.cap.web.WebHost r1 = r1.getHost()
                if (r1 == 0) goto L51
                boolean r5 = r1.getClosed()
                if (r5 != 0) goto L4a
                goto L4b
            L4a:
                r1 = r4
            L4b:
                if (r1 == 0) goto L51
                android.graphics.Bitmap r4 = r1.latestFrame()
            L51:
                r1 = r6
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r6.L$0 = r7
                r6.label = r3
                java.lang.Object r1 = r7.emit(r4, r1)
                if (r1 != r0) goto L5f
                return r0
            L5f:
                r1 = r7
            L60:
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.L$0 = r1
                r6.label = r2
                r4 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
                if (r7 != r0) goto L15
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.PageKeeper.C10511.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow<Bitmap> frames() {
        return FlowKt.flowOn(FlowKt.flow(new C10511(null)), Dispatchers.getIO());
    }

    @Override // com.wangzan101.mika.cap.web.TabBudget.Member
    public int tabCount() {
        return this.slot.getPage().getValue() != null ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release(final Held h) {
        Runnable runnable = new Runnable() { // from class: com.wangzan101.mika.cap.web.PageKeeper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PageKeeper.release$lambda$8(this.f$0, h);
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            runnable.run();
        } else {
            this.main.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void release$lambda$8(PageKeeper pageKeeper, Held held) {
        try {
            Result.Companion companion = Result.INSTANCE;
            WebTab.INSTANCE.cookieManager().flush();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            held.getTab().destroy();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            held.getHost().close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: compiled from: PageKeeper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/cap/web/PageKeeper$Companion;", "", "<init>", "()V", "TAG", "", "CHECK_MS", "", "FRAME_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
