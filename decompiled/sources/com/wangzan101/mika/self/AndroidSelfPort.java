package com.wangzan101.mika.self;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.webkit.WebViewCompat;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.browser.BrowserFavorites;
import com.wangzan101.mika.browser.BrowserPage;
import com.wangzan101.mika.browser.FavoriteSite;
import com.wangzan101.mika.browser.PageLoans;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.cap.web.WebUrlPolicy;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.self.SelfBrowserState;
import com.wangzan101.mika.core.self.SelfConsent;
import com.wangzan101.mika.core.self.SelfFavorite;
import com.wangzan101.mika.core.self.SelfPort;
import com.wangzan101.mika.core.self.SelfResult;
import com.wangzan101.mika.core.self.SelfScreen;
import com.wangzan101.mika.core.self.SelfSite;
import com.wangzan101.mika.core.self.SelfStatus;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnection;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.settings.SystemStatusMonitor;
import com.wangzan101.mika.settings.WebSearchSettings;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TriggerRuntime;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AndroidSelfPort.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 I2\u00020\u0001:\u0001IB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u0013J \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u0017J(\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\rJ\b\u0010\"\u001a\u00020!H\u0002J(\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001d2\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0096@¢\u0006\u0002\u0010\rJ\u0016\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u001fJ\u000e\u00100\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\rJ&\u00101\u001a\b\u0012\u0004\u0012\u0002020,2\u0006\u00103\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010\u0005H\u0096@¢\u0006\u0002\u0010\u0017J\"\u00104\u001a\u0002052\u0006\u0010$\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u00106\u001a\u00020\u001dH\u0016J\u0018\u00107\u001a\u0002052\u0006\u0010/\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u001dH\u0016JX\u00108\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010<\u001a\u00020\u001d2\b\b\u0002\u0010%\u001a\u00020\u001dH\u0002J\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020DH\u0002J\u0010\u0010E\u001a\u00020\u00052\u0006\u0010C\u001a\u00020FH\u0002J\u0010\u0010G\u001a\u00020\u00052\u0006\u0010C\u001a\u00020HH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/wangzan101/mika/self/AndroidSelfPort;", "Lcom/wangzan101/mika/core/self/SelfPort;", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", TerminalActivity.EXTRA_CONVERSATION, "", "runKey", "<init>", "(Lcom/wangzan101/mika/MikaApp;Ljava/lang/String;Ljava/lang/String;)V", "nextId", "Ljava/util/concurrent/atomic/AtomicInteger;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/self/SelfStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openScreen", "Lcom/wangzan101/mika/core/self/SelfResult;", "screen", "Lcom/wangzan101/mika/core/self/SelfScreen;", AppsAfterTask.KEY_NOTE, "(Lcom/wangzan101/mika/core/self/SelfScreen;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openFile", "path", "name", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notify", TerminalActivity.EXTRA_TITLE, "body", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/self/SelfScreen;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copy", "", "text", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "browserState", "Lcom/wangzan101/mika/core/self/SelfBrowserState;", "browserStateNow", "openInBrowser", ImagesContract.URL, "show", HelperHandoff.KEY_REASON, "(Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchInBrowser", SearchIntents.EXTRA_QUERY, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sites", "", "Lcom/wangzan101/mika/core/self/SelfSite;", "loginSite", "host", "confirmLogin", "favorites", "Lcom/wangzan101/mika/core/self/SelfFavorite;", "op", "browserConsent", "Lcom/wangzan101/mika/core/self/SelfConsent;", "replaces", "loginConsent", "post", "file", "Lcom/wangzan101/mika/self/SelfFileRequest;", "loginHost", "newTab", "ensureChannel", "", "nm", "Landroid/app/NotificationManager;", "screenLabel", "shellName", "s", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "stateName", "Lcom/wangzan101/mika/core/agent/TaskState;", "sandboxName", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSelfPort implements SelfPort {

    @Deprecated
    public static final String CHANNEL = "mika_self";
    private final MikaApp app;
    private final String conversationId;
    private final AtomicInteger nextId;
    private final String runKey;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelfScreen.values().length];
            try {
                iArr[SelfScreen.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelfScreen.Settings.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelfScreen.Memory.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelfScreen.Plans.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelfScreen.Browser.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelfScreen.Models.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SelfScreen.Usage.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SelfScreen.Screens.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SelfScreen.About.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$searchInBrowser$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort", f = "AndroidSelfPort.kt", i = {0}, l = {194, 198}, m = "searchInBrowser", n = {"show"}, s = {"Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSelfPort.this.searchInBrowser(null, false, this);
        }
    }

    public AndroidSelfPort(MikaApp app, String conversationId, String runKey) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        this.app = app;
        this.conversationId = conversationId;
        this.runKey = runKey;
        this.nextId = new AtomicInteger(1000);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$status$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$status$2", f = "AndroidSelfPort.kt", i = {0, 0, 0, 0, 0}, l = {VoiceCallTone.TONE_MS}, m = "invokeSuspend", n = {"$this$withContext", "flags", "system", "config", "operate"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C16032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfStatus>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$status$2$WhenMappings */
        /* JADX INFO: compiled from: AndroidSelfPort.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccessibilityState.values().length];
                try {
                    iArr[AccessibilityState.On.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccessibilityState.EnabledNotRunning.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AccessibilityState.Off.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C16032(Continuation<? super C16032> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16032 c16032 = AndroidSelfPort.this.new C16032(continuation);
            c16032.L$0 = obj;
            return c16032;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfStatus> continuation) {
            return ((C16032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FeatureFlags featureFlags;
            ProviderConfig providerConfig;
            Object objWithContext;
            ProviderConfig providerConfig2;
            boolean z;
            SystemStatus systemStatus;
            Object next;
            String str;
            Object objM9749constructorimpl;
            int i;
            int i2;
            StateFlow<TaskState> state;
            TaskState value;
            String title;
            StateFlow<TaskState> state2;
            String url;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                featureFlags = FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app);
                boolean zSelfOperate = featureFlags.selfOperate();
                SystemStatusMonitor systemStatusMonitor = new SystemStatusMonitor(AndroidSelfPort.this.app, PhoneServices.INSTANCE.of(AndroidSelfPort.this.app).getShellControl());
                systemStatusMonitor.refresh();
                SystemStatus value2 = systemStatusMonitor.getStatus().getValue();
                String main = AndroidSelfPort.this.app.getProviders().getRoles().getValue().getMain();
                if (main != null) {
                    Iterator<T> it = AndroidSelfPort.this.app.getProviders().getConfigs().getValue().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ProviderConfig) next).getId(), main));
                    providerConfig = (ProviderConfig) next;
                } else {
                    providerConfig = null;
                }
                this.L$0 = coroutineScope;
                this.L$1 = featureFlags;
                this.L$2 = value2;
                this.L$3 = providerConfig;
                this.Z$0 = zSelfOperate;
                this.label = 1;
                objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AndroidSelfPort$status$2$page$1(null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                providerConfig2 = providerConfig;
                z = zSelfOperate;
                systemStatus = value2;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = this.Z$0;
                ProviderConfig providerConfig3 = (ProviderConfig) this.L$3;
                systemStatus = (SystemStatus) this.L$2;
                featureFlags = (FeatureFlags) this.L$1;
                ResultKt.throwOnFailure(obj);
                z = z2;
                providerConfig2 = providerConfig3;
                objWithContext = obj;
            }
            BrowserPage browserPage = (BrowserPage) objWithContext;
            String strHost = (browserPage == null || (url = browserPage.getUrl()) == null) ? null : WebUrlPolicy.INSTANCE.host(url);
            TaskRun taskRunRun = AndroidSelfPort.this.app.getTaskState().run(AndroidSelfPort.this.conversationId);
            TaskState value3 = (taskRunRun == null || (state2 = taskRunRun.getState()) == null) ? null : state2.getValue();
            TaskState.Running running = value3 instanceof TaskState.Running ? (TaskState.Running) value3 : null;
            int i4 = Build.VERSION.SDK_INT;
            boolean zSelfConfig = featureFlags.selfConfig();
            boolean zBooleanValue = AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue();
            String strDisplayName = providerConfig2 != null ? ProviderConnection.INSTANCE.displayName(providerConfig2) : null;
            int i5 = WhenMappings.$EnumSwitchMapping$0[systemStatus.getAccessibility().ordinal()];
            if (i5 == 1) {
                str = "on";
            } else if (i5 == 2) {
                str = "enabled_not_running";
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "off";
            }
            String str2 = str;
            String strShellName = AndroidSelfPort.this.shellName(systemStatus.getBuiltinShell());
            boolean notificationsAllowed = systemStatus.getNotificationsAllowed();
            AndroidSelfPort androidSelfPort = AndroidSelfPort.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                PowerManager powerManager = (PowerManager) androidSelfPort.app.getSystemService(PowerManager.class);
                objM9749constructorimpl = Result.m9749constructorimpl(powerManager != null ? Boxing.boxBoolean(powerManager.isIgnoringBatteryOptimizations(androidSelfPort.app.getPackageName())) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Boolean bool = (Boolean) objM9749constructorimpl;
            boolean z3 = WebViewCompat.getCurrentWebViewPackage(AndroidSelfPort.this.app) != null;
            boolean z4 = WebSearchSettings.INSTANCE.get(AndroidSelfPort.this.app).service() != null;
            String str3 = z ? strHost : null;
            String str4 = (browserPage == null || (title = browserPage.getTitle()) == null || !z) ? null : title;
            int i6 = AndroidSelfPort.this.app.getPageKeeper().getPage().getValue() != null ? 1 : 0;
            String strStateName = (taskRunRun == null || (state = taskRunRun.getState()) == null || (value = state.getValue()) == null) ? null : AndroidSelfPort.this.stateName(value);
            Integer numBoxInt = running != null ? Boxing.boxInt(running.getStep()) : null;
            List<TaskRun> value4 = AndroidSelfPort.this.app.getTaskState().getRuns().getValue();
            AndroidSelfPort androidSelfPort2 = AndroidSelfPort.this;
            if ((value4 instanceof Collection) && value4.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it2 = value4.iterator();
                int i7 = 0;
                while (it2.hasNext()) {
                    if (!Intrinsics.areEqual(((TaskRun) it2.next()).getConversationId(), androidSelfPort2.conversationId) && (i7 = i7 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = i7;
            }
            List<TriggerDefinition> list = TriggerRuntime.INSTANCE.list(AndroidSelfPort.this.app);
            AndroidSelfPort androidSelfPort3 = AndroidSelfPort.this;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it3 = list.iterator();
                int i8 = 0;
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(((TriggerDefinition) it3.next()).getThreadId(), androidSelfPort3.conversationId) && (i8 = i8 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i2 = i8;
            }
            ReleaseInfo update = AndroidSelfPort.this.app.getUpdates().getState().getValue().getUpdate();
            String version = update != null ? update.getVersion() : null;
            AndroidSelfPort androidSelfPort4 = AndroidSelfPort.this;
            String strSandboxName = androidSelfPort4.sandboxName(androidSelfPort4.app.getSandboxState().getStatus().getValue());
            boolean z5 = AndroidSelfPort.this.app.getMcp().getSettings().getEnabled().getValue().booleanValue() || AndroidSelfPort.this.app.getMcp().getUsb().getEnabled().getValue().booleanValue();
            List<McpServerConfig> value5 = AndroidSelfPort.this.app.getMcpServers().getServers().getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value5, 10));
            Iterator<T> it4 = value5.iterator();
            while (it4.hasNext()) {
                arrayList.add(((McpServerConfig) it4.next()).getName());
            }
            return new SelfStatus(BuildConfig.VERSION_NAME, BuildConfig.GIT_HASH, true, i4, z, zSelfConfig, zBooleanValue, strDisplayName, str2, strShellName, notificationsAllowed, bool, z3, z4, str3, str4, i6, strStateName, numBoxInt, i, i2, version, strSandboxName, z5, arrayList, AndroidSelfPort.this.app.getMcp().getRelaySettings().getConfig().getValue().getEnabled());
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object status(Continuation<? super SelfStatus> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16032(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$openScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$openScreen$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        final /* synthetic */ String $note;
        final /* synthetic */ SelfScreen $screen;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16012(SelfScreen selfScreen, String str, Continuation<? super C16012> continuation) {
            super(2, continuation);
            this.$screen = selfScreen;
            this.$note = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C16012(this.$screen, this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C16012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                if (AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue()) {
                    SelfUi.requestOpen$default(AndroidSelfPort.this.app.getSelfUi(), this.$screen, null, null, null, false, false, this.$note, 62, null);
                    return new SelfResult(true, false, true, false, true, null, 42, null);
                }
                AndroidSelfPort androidSelfPort = AndroidSelfPort.this;
                String string = androidSelfPort.app.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = AndroidSelfPort.this.app.getString(R.string.self_screen_notice, new Object[]{AndroidSelfPort.this.screenLabel(this.$screen)});
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean zPost$default = AndroidSelfPort.post$default(androidSelfPort, string, string2, this.$screen, null, null, null, false, false, 240, null);
                return new SelfResult(zPost$default, false, false, zPost$default, false, zPost$default ? null : "notifications_off", 6, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object openScreen(SelfScreen selfScreen, String str, Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C16012(selfScreen, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$openFile$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$openFile$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15992 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15992(String str, String str2, Continuation<? super C15992> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$name = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C15992(this.$path, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C15992) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                SelfFileRequest selfFileRequest = new SelfFileRequest(AndroidSelfPort.this.conversationId, this.$path, this.$name);
                if (AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue()) {
                    SelfUi.requestOpen$default(AndroidSelfPort.this.app.getSelfUi(), null, selfFileRequest, null, null, false, false, null, 125, null);
                    return new SelfResult(true, false, true, false, true, null, 42, null);
                }
                AndroidSelfPort androidSelfPort = AndroidSelfPort.this;
                String string = androidSelfPort.app.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = AndroidSelfPort.this.app.getString(R.string.self_file_notice);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean zPost$default = AndroidSelfPort.post$default(androidSelfPort, string, string2, null, selfFileRequest, null, null, false, false, 240, null);
                return new SelfResult(zPost$default, false, false, zPost$default, false, zPost$default ? null : "notifications_off", 6, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object openFile(String str, String str2, Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15992(str, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$notify$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$notify$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15982 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        final /* synthetic */ String $body;
        final /* synthetic */ SelfScreen $screen;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15982(String str, String str2, SelfScreen selfScreen, Continuation<? super C15982> continuation) {
            super(2, continuation);
            this.$title = str;
            this.$body = str2;
            this.$screen = selfScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C15982(this.$title, this.$body, this.$screen, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C15982) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                boolean zPost$default = AndroidSelfPort.post$default(AndroidSelfPort.this, this.$title, this.$body, this.$screen, null, null, null, false, false, 240, null);
                return new SelfResult(zPost$default, false, false, zPost$default, AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue(), zPost$default ? null : "notifications_off", 6, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object notify(String str, String str2, SelfScreen selfScreen, Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15982(str, str2, selfScreen, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$copy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$copy$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15952 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15952(String str, Continuation<? super C15952> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15952 c15952 = AndroidSelfPort.this.new C15952(this.$text, continuation);
            c15952.L$0 = obj;
            return c15952;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15952) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ClipboardManager clipboardManager = (ClipboardManager) AndroidSelfPort.this.app.getSystemService(ClipboardManager.class);
                if (clipboardManager == null) {
                    return Boxing.boxBoolean(false);
                }
                String str = this.$text;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Saux", str));
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(true));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object copy(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15952(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$browserState$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfBrowserState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$browserState$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfBrowserState>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfBrowserState> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return !FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate() ? new SelfBrowserState(false, null, null, null, false, false, 63, null) : AndroidSelfPort.this.browserStateNow();
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object browserState(Continuation<? super SelfBrowserState> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SelfBrowserState browserStateNow() {
        PageLoans<WebTab> loans;
        String url;
        StateFlow<BrowserPage> page;
        UserBrowser userBrowserExisting = UserBrowser.INSTANCE.existing();
        PageLoans.Loan<WebTab> current = null;
        BrowserPage value = (userBrowserExisting == null || (page = userBrowserExisting.getPage()) == null) ? null : page.getValue();
        boolean z = value != null;
        String strHost = (value == null || (url = value.getUrl()) == null) ? null : WebUrlPolicy.INSTANCE.host(url);
        String title = value != null ? value.getTitle() : null;
        String url2 = value != null ? value.getUrl() : null;
        if (userBrowserExisting != null && (loans = userBrowserExisting.getLoans()) != null) {
            current = loans.getCurrent();
        }
        return new SelfBrowserState(z, strHost, title, url2, current != null, true);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$openInBrowser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$openInBrowser$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        final /* synthetic */ String $reason;
        final /* synthetic */ boolean $show;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C16002(boolean z, String str, String str2, Continuation<? super C16002> continuation) {
            super(2, continuation);
            this.$show = z;
            this.$url = str;
            this.$reason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C16002(this.$show, this.$url, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C16002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                SelfBrowserState selfBrowserStateBrowserStateNow = AndroidSelfPort.this.browserStateNow();
                if (selfBrowserStateBrowserStateNow.getLoaned()) {
                    return new SelfResult(false, false, false, false, false, "page_in_use", 30, null);
                }
                if (!this.$show && !selfBrowserStateBrowserStateNow.getMultiTab()) {
                    return new SelfResult(false, false, false, false, false, SystemActionResult.NOT_SUPPORTED, 30, null);
                }
                if (AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue()) {
                    SelfUi.requestOpen$default(AndroidSelfPort.this.app.getSelfUi(), null, null, this.$url, null, selfBrowserStateBrowserStateNow.getMultiTab(), this.$show, this.$reason, 11, null);
                    return new SelfResult(true, false, true, false, true, null, 42, null);
                }
                AndroidSelfPort androidSelfPort = AndroidSelfPort.this;
                String string = androidSelfPort.app.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                MikaApp mikaApp = AndroidSelfPort.this.app;
                int i = R.string.self_browser_notice;
                String strHost = WebUrlPolicy.INSTANCE.host(this.$url);
                if (strHost == null) {
                    strHost = this.$url;
                }
                String string2 = mikaApp.getString(i, new Object[]{strHost});
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean zPost$default = AndroidSelfPort.post$default(androidSelfPort, string, string2, SelfScreen.Browser, null, this.$url, null, selfBrowserStateBrowserStateNow.getMultiTab(), this.$show, 32, null);
                return new SelfResult(zPost$default, false, false, zPost$default, false, zPost$default ? null : "notifications_off", 6, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object openInBrowser(String str, boolean z, String str2, Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C16002(z, str, str2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object searchInBrowser(String str, boolean z, Continuation<? super SelfResult> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                z = anonymousClass1.Z$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
        }
        ResultKt.throwOnFailure(objWithContext);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AndroidSelfPort$searchInBrowser$url$1 androidSelfPort$searchInBrowser$url$1 = new AndroidSelfPort$searchInBrowser$url$1(this, str, null);
        anonymousClass1.Z$0 = z;
        anonymousClass1.label = 1;
        objWithContext = BuildersKt.withContext(main, androidSelfPort$searchInBrowser$url$1, anonymousClass1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        anonymousClass1.label = 2;
        objWithContext = openInBrowser((String) objWithContext, z, null, anonymousClass1);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$sites$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/self/SelfSite;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$sites$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C16022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SelfSite>>, Object> {
        int label;

        C16022(Continuation<? super C16022> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C16022(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SelfSite>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<SelfSite>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SelfSite>> continuation) {
            return ((C16022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return CollectionsKt.emptyList();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<SiteEntry> listTake = CollectionsKt.take(AndroidSelfPort.this.app.getWebSites().list(), 200);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                for (SiteEntry siteEntry : listTake) {
                    arrayList.add(new SelfSite(siteEntry.getHost(), siteEntry.getLoggedInByUser(), siteEntry.challenged(jCurrentTimeMillis)));
                }
                return arrayList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object sites(Continuation<? super List<SelfSite>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C16022(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$loginSite$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$loginSite$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        final /* synthetic */ String $host;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15972(String str, Continuation<? super C15972> continuation) {
            super(2, continuation);
            this.$host = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C15972(this.$host, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C15972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                UserBrowser userBrowserOf = UserBrowser.INSTANCE.of(AndroidSelfPort.this.app);
                if (userBrowserOf.getLoans().getCurrent() != null) {
                    return new SelfResult(false, false, false, false, false, "page_in_use", 30, null);
                }
                if (AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue()) {
                    String strOpenFavorite = userBrowserOf.openFavorite(new FavoriteSite(this.$host, false));
                    if (strOpenFavorite == null) {
                        SelfUi.requestOpen$default(AndroidSelfPort.this.app.getSelfUi(), SelfScreen.Browser, null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
                        return new SelfResult(true, false, true, false, true, null, 42, null);
                    }
                    return new SelfResult(false, false, false, false, false, strOpenFavorite, 30, null);
                }
                AndroidSelfPort androidSelfPort = AndroidSelfPort.this;
                String string = androidSelfPort.app.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = AndroidSelfPort.this.app.getString(R.string.self_browser_notice, new Object[]{this.$host});
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean zPost$default = AndroidSelfPort.post$default(androidSelfPort, string, string2, SelfScreen.Browser, null, null, this.$host, false, false, 208, null);
                return new SelfResult(zPost$default, false, false, zPost$default, false, zPost$default ? null : "notifications_off", 6, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object loginSite(String str, Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15972(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$confirmLogin$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/self/SelfResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$confirmLogin$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15942 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SelfResult>, Object> {
        int label;

        C15942(Continuation<? super C15942> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C15942(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SelfResult> continuation) {
            return ((C15942) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return new SelfResult(false, false, false, false, false, "not_enabled", 30, null);
                }
                UserBrowser userBrowserOf = UserBrowser.INSTANCE.of(AndroidSelfPort.this.app);
                if (userBrowserOf.loginHost() == null) {
                    return new SelfResult(false, false, false, false, false, "not_in_login", 30, null);
                }
                userBrowserOf.confirmLogin();
                return new SelfResult(true, false, false, false, AndroidSelfPort.this.app.getForeground().getVisible().getValue().booleanValue(), null, 46, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object confirmLogin(Continuation<? super SelfResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15942(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.self.AndroidSelfPort$favorites$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/self/SelfFavorite;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.self.AndroidSelfPort$favorites$2", f = "AndroidSelfPort.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SelfFavorite>>, Object> {
        final /* synthetic */ String $host;
        final /* synthetic */ String $op;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15962(String str, String str2, Continuation<? super C15962> continuation) {
            super(2, continuation);
            this.$op = str;
            this.$host = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidSelfPort.this.new C15962(this.$op, this.$host, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SelfFavorite>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<SelfFavorite>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SelfFavorite>> continuation) {
            return ((C15962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!FeatureFlags.INSTANCE.get(AndroidSelfPort.this.app).selfOperate()) {
                    return CollectionsKt.emptyList();
                }
                UserBrowser userBrowserOf = UserBrowser.INSTANCE.of(AndroidSelfPort.this.app);
                String str2 = this.$op;
                if (Intrinsics.areEqual(str2, "add")) {
                    String str3 = this.$host;
                    if (str3 != null) {
                        userBrowserOf.getFavorites().add(str3);
                    }
                } else if (Intrinsics.areEqual(str2, "remove") && (str = this.$host) != null) {
                    userBrowserOf.getFavorites().remove(str);
                }
                List<FavoriteSite> listCombine = BrowserFavorites.INSTANCE.combine(userBrowserOf.getFavorites().getEdits().getValue(), AndroidSelfPort.this.app.getWebSites().list(), 50);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listCombine, 10));
                for (FavoriteSite favoriteSite : listCombine) {
                    arrayList.add(new SelfFavorite(favoriteSite.getHost(), favoriteSite.getLoggedIn()));
                }
                return arrayList;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public Object favorites(String str, String str2, Continuation<? super List<SelfFavorite>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C15962(str, str2, null), continuation);
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public SelfConsent browserConsent(String url, String query, boolean replaces) {
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        if (query != null) {
            string = this.app.getString(R.string.self_consent_search, new Object[]{query});
        } else {
            string = this.app.getString(R.string.self_consent_open, new Object[]{url});
        }
        Intrinsics.checkNotNull(string);
        if (replaces) {
            string = string + StringUtils.LF + this.app.getString(R.string.self_consent_replace);
        }
        String string2 = this.app.getString(R.string.self_consent_allow);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.app.getString(R.string.self_consent_deny);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new SelfConsent(string, string2, string3);
    }

    @Override // com.wangzan101.mika.core.self.SelfPort
    public SelfConsent loginConsent(String host, boolean replaces) {
        Intrinsics.checkNotNullParameter(host, "host");
        String string = this.app.getString(R.string.self_consent_login, new Object[]{host});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (replaces) {
            string = string + StringUtils.LF + this.app.getString(R.string.self_consent_replace);
        }
        String string2 = this.app.getString(R.string.self_consent_allow);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.app.getString(R.string.self_consent_deny);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new SelfConsent(string, string2, string3);
    }

    static /* synthetic */ boolean post$default(AndroidSelfPort androidSelfPort, String str, String str2, SelfScreen selfScreen, SelfFileRequest selfFileRequest, String str3, String str4, boolean z, boolean z2, int i, Object obj) {
        return androidSelfPort.post(str, str2, selfScreen, selfFileRequest, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? false : z, (i & 128) != 0 ? true : z2);
    }

    private final boolean post(String title, String body, SelfScreen screen, SelfFileRequest file, String url, String loginHost, boolean newTab, boolean show) {
        NotificationManager notificationManager;
        Object objM9749constructorimpl;
        if (!NotificationManagerCompat.from(this.app).areNotificationsEnabled() || (notificationManager = (NotificationManager) this.app.getSystemService(NotificationManager.class)) == null) {
            return false;
        }
        ensureChannel(notificationManager);
        Intent intent = new Intent(this.app, (Class<?>) SelfNotificationActivity.class);
        intent.addFlags(268435456);
        if (screen != null) {
            intent.putExtra(SelfIntents.EXTRA_SCREEN, screen.getWire());
        }
        if (file != null) {
            intent.putExtra(SelfIntents.EXTRA_FILE, file.getPath());
            intent.putExtra(SelfIntents.EXTRA_FILE_CONVERSATION, file.getConversationId());
            String name = file.getName();
            if (name != null) {
                intent.putExtra(SelfIntents.EXTRA_FILE_NAME, name);
            }
        }
        if (url != null) {
            intent.putExtra(SelfIntents.EXTRA_URL, url);
        }
        if (loginHost != null) {
            intent.putExtra(SelfIntents.EXTRA_LOGIN_HOST, loginHost);
        }
        if (newTab) {
            intent.putExtra(SelfIntents.EXTRA_NEW_TAB, true);
        }
        if (!show) {
            intent.putExtra(SelfIntents.EXTRA_SHOW, false);
        }
        PendingIntent activity = PendingIntent.getActivity(this.app, this.nextId.incrementAndGet(), intent, 201326592);
        String str = body;
        Notification notificationBuild = new NotificationCompat.Builder(this.app, CHANNEL).setSmallIcon(R.drawable.ic_notification).setContentTitle(title).setContentText(str).setStyle(new NotificationCompat.BigTextStyle().bigText(str)).setAutoCancel(true).setContentIntent(activity).addAction(R.drawable.ic_notification, this.app.getString(R.string.self_notify_open), activity).setPriority(0).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidSelfPort androidSelfPort = this;
            NotificationManagerCompat.from(this.app).notify(this.nextId.incrementAndGet(), notificationBuild);
            objM9749constructorimpl = Result.m9749constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final void ensureChannel(NotificationManager nm) {
        if (nm.getNotificationChannel(CHANNEL) != null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, this.app.getString(R.string.self_notify_channel), 3);
        notificationChannel.setDescription(this.app.getString(R.string.self_notify_channel_desc));
        nm.createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String screenLabel(SelfScreen screen) {
        switch (WhenMappings.$EnumSwitchMapping$0[screen.ordinal()]) {
            case 1:
                String string = this.app.getString(R.string.app_name);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = this.app.getString(R.string.settings_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = this.app.getString(R.string.settings_memory_data);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = this.app.getString(R.string.drawer_plans);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = this.app.getString(R.string.drawer_browser);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = this.app.getString(R.string.settings_model);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = this.app.getString(R.string.usage_title);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = this.app.getString(R.string.screens_title);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            case 9:
                String string9 = this.app.getString(R.string.settings_about);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shellName(BuiltinShellStatus s) {
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Running.INSTANCE)) {
            return "running";
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.Connecting.INSTANCE)) {
            return "connecting";
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return "not_paired";
        }
        if (Intrinsics.areEqual(s, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
            return "wireless_debugging_off";
        }
        if (s instanceof BuiltinShellStatus.Failed) {
            return "failed";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String stateName(TaskState s) {
        if (Intrinsics.areEqual(s, TaskState.Idle.INSTANCE)) {
            return ConversationCall.END_IDLE;
        }
        if (s instanceof TaskState.Running) {
            return "running";
        }
        if (s instanceof TaskState.Held) {
            return "held";
        }
        if (s instanceof TaskState.WaitingTakeover) {
            return "waiting_takeover";
        }
        if (s instanceof TaskState.WaitingInput) {
            return "waiting_input";
        }
        if (s instanceof TaskState.WaitingConfirmation) {
            return "waiting_confirmation";
        }
        if (s instanceof TaskState.Succeeded) {
            return "done";
        }
        if (s instanceof TaskState.Failed) {
            return "failed";
        }
        if (s instanceof TaskState.Cancelled) {
            return RemoteStatus.CANCELLED;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String sandboxName(SandboxStatus s) {
        if (s instanceof SandboxStatus.Ready) {
            return ((SandboxStatus.Ready) s).getNetwork() ? "ready (network)" : "ready";
        }
        if (s instanceof SandboxStatus.Installing) {
            return "installing";
        }
        if (s instanceof SandboxStatus.Broken) {
            return "broken";
        }
        if (Intrinsics.areEqual(s, SandboxStatus.NotInstalled.INSTANCE)) {
            return "not_installed";
        }
        if (s instanceof SandboxStatus.Unsupported) {
            return "unsupported";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: AndroidSelfPort.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/self/AndroidSelfPort$Companion;", "", "<init>", "()V", "CHANNEL", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
