package com.wangzan101.mika.cap.web;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.takeover.HandoverActivity;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WebHandover.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u000234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001b2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0012\b\u0002\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010%J,\u0010&\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u001b2\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020#0!J*\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010+\u001a\u00020\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0015\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u000eH\u0000¢\u0006\u0002\b0J,\u00101\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u00065"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHandover;", "", "<init>", "()V", "main", "Landroid/os/Handler;", "CONFIRM_WAIT_MS", "", "loginOpen", "", "getLoginOpen", "()Z", "_session", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/cap/web/WebHandover$Session;", "session", "Lkotlinx/coroutines/flow/StateFlow;", "getSession", "()Lkotlinx/coroutines/flow/StateFlow;", "show", "context", "Landroid/content/Context;", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "home", "Lcom/wangzan101/mika/cap/web/WebHost;", HelperHandoff.KEY_REASON, "", "message", "waitKey", "", "taskId", "onAction", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/web/WebHandover$Action;", "", "currentKey", "Lkotlin/Function0;", "showLogin", "host", "onDone", "end", "Lcom/wangzan101/mika/takeover/HandoverActivity;", "loggedIn", "registry", "Lcom/wangzan101/mika/cap/web/SiteRegistry;", "restore", "s", "restore$app_release", "taskActions", "runKey", "Action", "Session", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebHandover {
    public static final int $stable;
    private static final long CONFIRM_WAIT_MS = 1500;
    private static final MutableStateFlow<Session> _session;
    private static final StateFlow<Session> session;
    public static final WebHandover INSTANCE = new WebHandover();
    private static final Handler main = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHandover$Action;", "", "<init>", "(Ljava/lang/String;I)V", "HandBack", "FinishedMyself", "Cancel", "PutAside", "Done", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Action {
        HandBack,
        FinishedMyself,
        Cancel,
        PutAside,
        Done;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Action> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Action.values().length];
            try {
                iArr[Action.HandBack.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Action.Done.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Action.FinishedMyself.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Action.Cancel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Action.PutAside.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private WebHandover() {
    }

    /* JADX INFO: compiled from: WebHandover.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BK\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R(\u0010!\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0016\"\u0004\b#\u0010$R(\u0010%\u001a\u0004\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010$R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebHandover$Session;", "", "tab", "Lcom/wangzan101/mika/cap/web/WebTab;", "home", "Lcom/wangzan101/mika/cap/web/WebHost;", HelperHandoff.KEY_REASON, "", "message", "waitKey", "", "onAction", "Lkotlin/Function1;", "Lcom/wangzan101/mika/cap/web/WebHandover$Action;", "", "<init>", "(Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/WebHost;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "getTab", "()Lcom/wangzan101/mika/cap/web/WebTab;", "getHome", "()Lcom/wangzan101/mika/cap/web/WebHost;", "getReason", "()Ljava/lang/String;", "getMessage", "getWaitKey", "()I", "getOnAction", "()Lkotlin/jvm/functions/Function1;", "value", "inputs", "getInputs", "setInputs$app_release", "(I)V", ImagesContract.URL, "getUrl", "setUrl$app_release", "(Ljava/lang/String;)V", TerminalActivity.EXTRA_TITLE, "getTitle", "setTitle$app_release", "loginMode", "", "getLoginMode", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Session {
        public static final int $stable = 8;
        private final WebHost home;
        private volatile int inputs;
        private final String message;
        private final Function1<Action, Unit> onAction;
        private final String reason;
        private final WebTab tab;
        private volatile String title;
        private volatile String url;
        private final int waitKey;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(WebTab tab, WebHost webHost, String str, String str2, int i, Function1<? super Action, Unit> onAction) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            Intrinsics.checkNotNullParameter(onAction, "onAction");
            this.tab = tab;
            this.home = webHost;
            this.reason = str;
            this.message = str2;
            this.waitKey = i;
            this.onAction = onAction;
        }

        public final WebTab getTab() {
            return this.tab;
        }

        public final WebHost getHome() {
            return this.home;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getMessage() {
            return this.message;
        }

        public final int getWaitKey() {
            return this.waitKey;
        }

        public final Function1<Action, Unit> getOnAction() {
            return this.onAction;
        }

        public final int getInputs() {
            return this.inputs;
        }

        public final void setInputs$app_release(int i) {
            this.inputs = i;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setUrl$app_release(String str) {
            this.url = str;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setTitle$app_release(String str) {
            this.title = str;
        }

        public final boolean getLoginMode() {
            return this.reason == null;
        }
    }

    static {
        MutableStateFlow<Session> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        _session = MutableStateFlow;
        session = FlowKt.asStateFlow(MutableStateFlow);
        $stable = 8;
    }

    public final boolean getLoginOpen() {
        Session value = _session.getValue();
        return value != null && value.getLoginMode();
    }

    public final StateFlow<Session> getSession() {
        return session;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean show$default(WebHandover webHandover, Context context, WebTab webTab, WebHost webHost, String str, String str2, int i, String str3, Function1 function1, Function0 function0, int i2, Object obj) {
        Function1 function1TaskActions;
        if ((i2 & 128) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            function1TaskActions = webHandover.taskActions(applicationContext, i, null);
        } else {
            function1TaskActions = function1;
        }
        return webHandover.show(context, webTab, webHost, str, str2, i, str3, function1TaskActions, (i2 & 256) != 0 ? null : function0);
    }

    public final boolean show(Context context, WebTab tab, WebHost home, String reason, String message, final int waitKey, String taskId, final Function1<? super Action, Unit> onAction, final Function0<Integer> currentKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(home, "home");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        MutableStateFlow<Session> mutableStateFlow = _session;
        if (mutableStateFlow.getValue() != null || tab.getCrashed() || tab.getDestroyed() || home.getClosed() || !Intrinsics.areEqual(tab.getOwnerTaskId(), taskId)) {
            return false;
        }
        mutableStateFlow.setValue(new Session(tab, home, reason, message, waitKey, new Function1() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebHandover.show$lambda$0(currentKey, waitKey, onAction, (WebHandover.Action) obj);
            }
        }));
        context.startActivity(WebTakeoverPage.INSTANCE.intent(context));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(Function0 function0, int i, Function1 function1, Action a) {
        Intrinsics.checkNotNullParameter(a, "a");
        Integer num = function0 != null ? (Integer) function0.invoke() : null;
        if (a == Action.Cancel || function0 == null || (num != null && num.intValue() == i)) {
            function1.invoke(a);
        } else {
            Log.i("MikaWebHandover", "ignored " + a + " for a past wait (" + i + ", now " + num + ")");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean showLogin$default(WebHandover webHandover, final Context context, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WebHandover.showLogin$lambda$1(context, (String) obj2);
                }
            };
        }
        return webHandover.showLogin(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$1(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebSites.INSTANCE.registry(context).markLoggedIn(it);
        return Unit.INSTANCE;
    }

    public final boolean showLogin(Context context, String host, final Function1<? super String, Unit> onDone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        MutableStateFlow<Session> mutableStateFlow = _session;
        if (mutableStateFlow.getValue() != null) {
            return false;
        }
        String str = "https://" + StringsKt.trimEnd(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) host).toString(), (CharSequence) "https://"), (CharSequence) "http://"), IOUtils.DIR_SEPARATOR_UNIX) + "/";
        if (WebUrlPolicy.INSTANCE.checkNavigable(str) != null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final WebTab webTab = new WebTab(applicationContext, "login", "settings", null, null, 24, null);
        webTab.getView().loadUrl(str);
        mutableStateFlow.setValue(new Session(webTab, null, null, null, -1, new Function1() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebHandover.showLogin$lambda$4(webTab, onDone, (WebHandover.Action) obj);
            }
        }));
        context.startActivity(WebTakeoverPage.INSTANCE.intent(context));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$4(WebTab webTab, final Function1 function1, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action != Action.Done) {
            end$default(INSTANCE, false, null, null, 7, null);
            return Unit.INSTANCE;
        }
        String url = webTab.getView().getUrl();
        if (url == null) {
            Session value = _session.getValue();
            url = value != null ? value.getUrl() : null;
        }
        final String strHost = url != null ? WebUrlPolicy.INSTANCE.host(url) : null;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        LoginProbe.INSTANCE.probe(webTab, new Function2() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WebHandover.showLogin$lambda$4$lambda$2(atomicBoolean, function1, (String) obj, (LoginState) obj2);
            }
        });
        main.postDelayed(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                WebHandover.showLogin$lambda$4$lambda$3(strHost, atomicBoolean, function1);
            }
        }, 1500L);
        return Unit.INSTANCE;
    }

    private static final void showLogin$lambda$4$finish(AtomicBoolean atomicBoolean, Function1<? super String, Unit> function1, String str, LoginState loginState) {
        if (atomicBoolean.compareAndSet(false, true)) {
            if (str != null && loginState != LoginState.SignedOut) {
                function1.invoke(str);
            }
            end$default(INSTANCE, false, null, null, 7, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLogin$lambda$4$lambda$2(AtomicBoolean atomicBoolean, Function1 function1, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        showLogin$lambda$4$finish(atomicBoolean, function1, host, state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLogin$lambda$4$lambda$3(String str, AtomicBoolean atomicBoolean, Function1 function1) {
        showLogin$lambda$4$finish(atomicBoolean, function1, str, LoginState.Unknown);
    }

    public static /* synthetic */ HandoverActivity end$default(WebHandover webHandover, boolean z, SiteRegistry siteRegistry, WebTab webTab, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            siteRegistry = null;
        }
        if ((i & 4) != 0) {
            webTab = null;
        }
        return webHandover.end(z, siteRegistry, webTab);
    }

    public final HandoverActivity end(final boolean loggedIn, final SiteRegistry registry, WebTab tab) {
        MutableStateFlow<Session> mutableStateFlow = _session;
        final Session value = mutableStateFlow.getValue();
        String str = null;
        if (value == null) {
            return null;
        }
        if ((tab != null && value.getTab() != tab) || !mutableStateFlow.compareAndSet(value, null)) {
            return null;
        }
        main.post(new Runnable() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WebHandover.end$lambda$6(value, loggedIn, registry);
            }
        });
        int inputs = value.getInputs();
        String title = value.getTitle();
        if (title == null || StringsKt.isBlank(title)) {
            title = null;
        }
        String url = value.getUrl();
        if (url != null && !StringsKt.isBlank(url)) {
            str = url;
        }
        return new HandoverActivity(inputs, title, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void end$lambda$6(Session session2, boolean z, final SiteRegistry siteRegistry) {
        INSTANCE.restore$app_release(session2);
        if (!z || siteRegistry == null) {
            return;
        }
        LoginProbe.INSTANCE.probe(session2.getTab(), new Function2() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WebHandover.end$lambda$6$lambda$5(siteRegistry, (String) obj, (LoginState) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit end$lambda$6$lambda$5(SiteRegistry siteRegistry, String host, LoginState state) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoginState.SignedIn) {
            siteRegistry.markLoggedIn(host);
        } else {
            Log.i("MikaWebHandover", "takeover on " + host + " handed back; sign-in not confirmed (" + state + "), not recorded");
        }
        return Unit.INSTANCE;
    }

    public final void restore$app_release(Session s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.getTab().getDestroyed()) {
            return;
        }
        WebHost home = s.getHome();
        if (home == null) {
            s.getTab().destroy();
            return;
        }
        if (s.getTab().getCrashed() || home.getClosed()) {
            ViewParent parent = s.getTab().getView().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(s.getTab().getView());
                return;
            }
            return;
        }
        WebHost.attach$default(home, s.getTab(), false, 2, null);
    }

    public final Function1<Action, Unit> taskActions(final Context context, final int waitKey, final String runKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Function1() { // from class: com.wangzan101.mika.cap.web.WebHandover$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebHandover.taskActions$lambda$9(context, waitKey, runKey, (WebHandover.Action) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit taskActions$lambda$9(Context context, int i, String str, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        int i2 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i2 == 1 || i2 == 2) {
            TaskService.INSTANCE.handBack(context, Integer.valueOf(i), str);
        } else if (i2 == 3) {
            TaskService.INSTANCE.finishedMyself(context, Integer.valueOf(i), str);
        } else if (i2 == 4) {
            TaskService.INSTANCE.cancel(context, str);
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            TaskService.INSTANCE.putAside(context, Integer.valueOf(i), str);
        }
        return Unit.INSTANCE;
    }
}
