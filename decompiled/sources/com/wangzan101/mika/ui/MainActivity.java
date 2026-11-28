package com.wangzan101.mika.ui;

import android.app.Application;
import android.app.ComponentCaller;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.LifecycleOwnerKt;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.MikaQuit;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.setup.DeveloperSettings;
import com.wangzan101.mika.cap.phone.setup.PairingNotifier;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftImportResult;
import com.wangzan101.mika.chat.SharedDraftImporter;
import com.wangzan101.mika.chat.ui.ShareContent;
import com.wangzan101.mika.chat.ui.ShareIntentsKt;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatusMonitor;
import com.wangzan101.mika.settings.ui.Fix;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.components.KeyboardDismissKt;
import com.wangzan101.mika.ui.theme.ThemeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okhttp3.internal.http.StatusLine;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0014J\u0012\u0010;\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010=H\u0014J\u0010\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0014J\u0010\u0010A\u001a\u0002082\u0006\u0010B\u001a\u00020=H\u0014J\b\u0010C\u001a\u000208H\u0002J\u0018\u0010D\u001a\u0002082\u0006\u0010?\u001a\u00020@2\u0006\u0010E\u001a\u00020\u000fH\u0002J\b\u0010G\u001a\u000208H\u0014J\b\u0010H\u001a\u000208H\u0014J\b\u0010I\u001a\u000208H\u0014J\b\u0010J\u001a\u000208H\u0014J\u0010\u0010O\u001a\u0002082\u0006\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020@H\u0002J\b\u0010S\u001a\u000208H\u0002J\u0010\u0010T\u001a\u0002082\u0006\u0010U\u001a\u00020\u0007H\u0002J\u0016\u0010V\u001a\u0002082\f\u0010W\u001a\b\u0012\u0004\u0012\u00020@04H\u0002J\u0010\u0010X\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010Y\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0002J\u0010\u0010Z\u001a\u0002082\u0006\u0010?\u001a\u00020@H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R/\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u0017\u0010\n\"\u0004\b\u0018\u0010\fR+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u000e\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R/\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0006\u001a\u0004\u0018\u00010&8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u000e\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u000704X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u000706X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/ui/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "monitor", "Lcom/wangzan101/mika/settings/SystemStatusMonitor;", "<set-?>", "", "requestedConversation", "getRequestedConversation", "()Ljava/lang/String;", "setRequestedConversation", "(Ljava/lang/String;)V", "requestedConversation$delegate", "Landroidx/compose/runtime/MutableState;", "", "requestedCalls", "getRequestedCalls", "()Z", "setRequestedCalls", "(Z)V", "requestedCalls$delegate", "requestedCallHistoryId", "getRequestedCallHistoryId", "setRequestedCallHistoryId", "requestedCallHistoryId$delegate", "", "voiceCallSignal", "getVoiceCallSignal", "()I", "setVoiceCallSignal", "(I)V", "voiceCallSignal$delegate", "Landroidx/compose/runtime/MutableIntState;", "openTeach", "getOpenTeach", "setOpenTeach", "openTeach$delegate", "Lcom/wangzan101/mika/ui/SharedDraftRequest;", "requestedSharedDraft", "getRequestedSharedDraft", "()Lcom/wangzan101/mika/ui/SharedDraftRequest;", "setRequestedSharedDraft", "(Lcom/wangzan101/mika/ui/SharedDraftRequest;)V", "requestedSharedDraft$delegate", "shareJob", "Lkotlinx/coroutines/Job;", "shareSerial", "", "shareInCurrent", "shareHandled", "verifiedShareUris", "", "notificationPermission", "Landroidx/activity/result/ActivityResultLauncher;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onSaveInstanceState", "outState", "rejectShare", "receiveShare", "inCurrentConversation", "updateWatch", "onStart", "onResume", "onStop", "onDestroy", "phone", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "getPhone", "()Lcom/wangzan101/mika/cap/phone/PhoneServices;", "perform", "fix", "Lcom/wangzan101/mika/settings/ui/Fix;", "appNotificationSettings", "openNotificationSettings", "openChannelSettings", "channelId", "openFirst", "intents", AbstractCircuitBreaker.PROPERTY_NAME, "takeTeach", "takeVoiceCall", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final String EXTRA_CALL_HISTORY_ID = "call_history_id";
    public static final String EXTRA_OPEN_CALLS = "open_calls";
    public static final String EXTRA_OPEN_CONVERSATION = "open_conversation";
    public static final String EXTRA_OPEN_TEACH = "open_teach";
    public static final String EXTRA_OPEN_VOICE_CALL = "open_voice_call";
    public static final String EXTRA_TEACH_GOAL = "teach_goal";
    private static final String STATE_SHARE_HANDLED = "share_handled";
    private static final String STATE_SHARE_IN_CURRENT = "share_in_current";
    private static final String STATE_VERIFIED_SHARE_URIS = "verified_share_uris";
    private static final String TAG = "MikaMain";
    private static volatile boolean foreground;
    private SystemStatusMonitor monitor;
    private boolean shareHandled;
    private boolean shareInCurrent;
    private Job shareJob;
    private long shareSerial;
    private Job updateWatch;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: requestedConversation$delegate, reason: from kotlin metadata */
    private final MutableState requestedConversation = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: requestedCalls$delegate, reason: from kotlin metadata */
    private final MutableState requestedCalls = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: requestedCallHistoryId$delegate, reason: from kotlin metadata */
    private final MutableState requestedCallHistoryId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: voiceCallSignal$delegate, reason: from kotlin metadata */
    private final MutableIntState voiceCallSignal = SnapshotIntStateKt.mutableIntStateOf(0);

    /* JADX INFO: renamed from: openTeach$delegate, reason: from kotlin metadata */
    private final MutableState openTeach = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* JADX INFO: renamed from: requestedSharedDraft$delegate, reason: from kotlin metadata */
    private final MutableState requestedSharedDraft = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    private List<String> verifiedShareUris = CollectionsKt.emptyList();
    private final ActivityResultLauncher<String> notificationPermission = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.wangzan101.mika.ui.MainActivity$$ExternalSyntheticLambda0
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            MainActivity.notificationPermission$lambda$0(this.f$0, ((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Fix.values().length];
            try {
                iArr[Fix.OpenAccessibility.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Fix.OpenAppInfo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Fix.AllowNotifications.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Fix.OpenAttentionChannel.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Fix.OpenResultChannel.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Fix.OpenProgressChannel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Fix.OpenLiveTaskSettings.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Fix.OpenPairingChannel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Fix.AddModel.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Fix.OpenPhoneSetup.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Fix.OpenPhoneOps.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Fix.RepairPhoneHelper.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Fix.RetryPhoneHelper.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Fix.UnpairPhoneHelper.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Fix.OpenAboutPhone.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[Fix.OpenDeveloperOptions.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[Fix.OpenUsbDebugging.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[Fix.OpenWirelessDebugging.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[Fix.OpenWifi.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final String getRequestedConversation() {
        return (String) this.requestedConversation.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestedConversation(String str) {
        this.requestedConversation.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getRequestedCalls() {
        return ((Boolean) this.requestedCalls.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestedCalls(boolean z) {
        this.requestedCalls.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final String getRequestedCallHistoryId() {
        return (String) this.requestedCallHistoryId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestedCallHistoryId(String str) {
        this.requestedCallHistoryId.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getVoiceCallSignal() {
        return this.voiceCallSignal.getIntValue();
    }

    private final void setVoiceCallSignal(int i) {
        this.voiceCallSignal.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getOpenTeach() {
        return ((Boolean) this.openTeach.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOpenTeach(boolean z) {
        this.openTeach.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final SharedDraftRequest getRequestedSharedDraft() {
        return (SharedDraftRequest) this.requestedSharedDraft.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRequestedSharedDraft(SharedDraftRequest sharedDraftRequest) {
        this.requestedSharedDraft.setValue(sharedDraftRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notificationPermission$lambda$0(MainActivity mainActivity, boolean z) {
        if (!z && !mainActivity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS")) {
            mainActivity.openNotificationSettings();
        }
        SystemStatusMonitor systemStatusMonitor = mainActivity.monitor;
        if (systemStatusMonitor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitor");
            systemStatusMonitor = null;
        }
        systemStatusMonitor.refresh();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(AppLanguage.INSTANCE.wrap(newBase));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        MainActivity mainActivity = this;
        EdgeToEdge.enable$default(mainActivity, null, null, 3, null);
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application).getChat().cancelPendingSharedDraft();
        }
        setRequestedConversation(getIntent().getStringExtra(EXTRA_OPEN_CONVERSATION));
        setRequestedCalls(getIntent().getBooleanExtra(EXTRA_OPEN_CALLS, false));
        setRequestedCallHistoryId(getIntent().getStringExtra(EXTRA_CALL_HISTORY_ID));
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        takeVoiceCall(intent);
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        takeTeach(intent2);
        this.shareInCurrent = savedInstanceState != null ? savedInstanceState.getBoolean(STATE_SHARE_IN_CURRENT, false) : false;
        this.shareHandled = savedInstanceState != null ? savedInstanceState.getBoolean(STATE_SHARE_HANDLED, false) : false;
        ArrayList<String> stringArrayList = savedInstanceState != null ? savedInstanceState.getStringArrayList(STATE_VERIFIED_SHARE_URIS) : null;
        if (stringArrayList == null) {
            stringArrayList = CollectionsKt.emptyList();
        }
        this.verifiedShareUris = stringArrayList;
        if (!this.shareHandled) {
            if (savedInstanceState != null) {
                Intent intent3 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                if (ShareIntentsKt.isShareIntent(intent3)) {
                    Intent intent4 = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent4, "getIntent(...)");
                    receiveShare(intent4, this.shareInCurrent);
                }
            } else {
                Intent intent5 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent5, "getIntent(...)");
                receiveShare(intent5, this.shareInCurrent);
            }
        }
        MainActivity mainActivity2 = this;
        this.monitor = new SystemStatusMonitor(mainActivity2, PhoneServices.INSTANCE.of(mainActivity2).getShellControl());
        final ProviderStore providerStore = ProviderStore.INSTANCE.get(mainActivity2);
        ComponentActivityKt.setContent$default(mainActivity, null, ComposableLambdaKt.composableLambdaInstance(986015589, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(986015589, i, -1, "com.wangzan101.mika.ui.MainActivity.onCreate.<anonymous> (MainActivity.kt:200)");
                }
                boolean zAppearanceDark = ThemeKt.appearanceDark(composer, 0);
                Boolean boolValueOf = Boolean.valueOf(zAppearanceDark);
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(MainActivity.this) | composer.changed(zAppearanceDark);
                MainActivity mainActivity3 = MainActivity.this;
                MainActivity$onCreate$1$1$1 mainActivity$onCreate$1$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || mainActivity$onCreate$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivity$onCreate$1$1$1RememberedValue = new MainActivity$onCreate$1$1$1(mainActivity3, zAppearanceDark, null);
                    composer.updateRememberedValue(mainActivity$onCreate$1$1$1RememberedValue);
                }
                composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivity$onCreate$1$1$1RememberedValue, composer, 0);
                boolean zAnimationsOff = ThemeKt.animationsOff(MainActivity.this);
                final ProviderStore providerStore2 = providerStore;
                final MainActivity mainActivity4 = MainActivity.this;
                ThemeKt.MikaTheme(zAppearanceDark, null, zAnimationsOff, ComposableLambdaKt.rememberComposableLambda(1021064398, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.MainActivity.onCreate.1.2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivity$onCreate$1$2$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: MainActivity.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C02841 implements Function2<Composer, Integer, Unit> {
                        final /* synthetic */ ProviderStore $store;
                        final /* synthetic */ MainActivity this$0;

                        C02841(ProviderStore providerStore, MainActivity mainActivity) {
                            this.$store = providerStore;
                            this.this$0 = mainActivity;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer, int i) {
                            if ((i & 3) == 2 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1456972662, i, -1, "com.wangzan101.mika.ui.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:205)");
                            }
                            ProviderStore providerStore = this.$store;
                            SystemStatusMonitor systemStatusMonitor = this.this$0.monitor;
                            if (systemStatusMonitor == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("monitor");
                                systemStatusMonitor = null;
                            }
                            MainActivity mainActivity = this.this$0;
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance = composer.changedInstance(mainActivity);
                            MainActivity$onCreate$1$2$1$1$1 mainActivity$onCreate$1$2$1$1$1RememberedValue = composer.rememberedValue();
                            if (zChangedInstance || mainActivity$onCreate$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                mainActivity$onCreate$1$2$1$1$1RememberedValue = new MainActivity$onCreate$1$2$1$1$1(mainActivity);
                                composer.updateRememberedValue(mainActivity$onCreate$1$2$1$1$1RememberedValue);
                            }
                            composer.endReplaceGroup();
                            Function1 function1 = (Function1) ((KFunction) mainActivity$onCreate$1$2$1$1$1RememberedValue);
                            String requestedConversation = this.this$0.getRequestedConversation();
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance2 = composer.changedInstance(this.this$0);
                            final MainActivity mainActivity2 = this.this$0;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivity$onCreate$1$2$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivity.AnonymousClass1.AnonymousClass2.C02841.invoke$lambda$2$lambda$1(mainActivity2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            boolean requestedCalls = this.this$0.getRequestedCalls();
                            String requestedCallHistoryId = this.this$0.getRequestedCallHistoryId();
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance3 = composer.changedInstance(this.this$0);
                            final MainActivity mainActivity3 = this.this$0;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivity$onCreate$1$2$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivity.AnonymousClass1.AnonymousClass2.C02841.invoke$lambda$4$lambda$3(mainActivity3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            Function0 function2 = (Function0) objRememberedValue2;
                            composer.endReplaceGroup();
                            int voiceCallSignal = this.this$0.getVoiceCallSignal();
                            SharedDraftRequest requestedSharedDraft = this.this$0.getRequestedSharedDraft();
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance4 = composer.changedInstance(this.this$0);
                            final MainActivity mainActivity4 = this.this$0;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function2() { // from class: com.wangzan101.mika.ui.MainActivity$onCreate$1$2$1$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MainActivity.AnonymousClass1.AnonymousClass2.C02841.invoke$lambda$6$lambda$5(mainActivity4, ((Boolean) obj).booleanValue(), (SharedDraft) obj2);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            Function2 function3 = (Function2) objRememberedValue3;
                            composer.endReplaceGroup();
                            boolean openTeach = this.this$0.getOpenTeach();
                            composer.startReplaceGroup(5004770);
                            boolean zChangedInstance5 = composer.changedInstance(this.this$0);
                            final MainActivity mainActivity5 = this.this$0;
                            Object objRememberedValue4 = composer.rememberedValue();
                            if (zChangedInstance5 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivity$onCreate$1$2$1$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return MainActivity.AnonymousClass1.AnonymousClass2.C02841.invoke$lambda$8$lambda$7(mainActivity5);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue4);
                            }
                            composer.endReplaceGroup();
                            MainActivityKt.MikaRoot(providerStore, systemStatusMonitor, function1, requestedConversation, function0, requestedCalls, requestedCallHistoryId, function2, voiceCallSignal, requestedSharedDraft, function3, openTeach, (Function0) objRememberedValue4, composer, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(MainActivity mainActivity) {
                            mainActivity.setRequestedConversation(null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$4$lambda$3(MainActivity mainActivity) {
                            mainActivity.setRequestedCalls(false);
                            mainActivity.setRequestedCallHistoryId(null);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$6$lambda$5(MainActivity mainActivity, boolean z, SharedDraft draft) {
                            Intrinsics.checkNotNullParameter(draft, "draft");
                            mainActivity.setRequestedSharedDraft(null);
                            mainActivity.shareHandled = true;
                            MainActivity mainActivity2 = mainActivity;
                            mainActivity.setIntent(new Intent(mainActivity2, (Class<?>) MainActivity.class));
                            if (!z) {
                                Application application = mainActivity.getApplication();
                                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                ((MikaApp) application).getSharedDrafts().discard(draft.getAttachments());
                                Toast.makeText(mainActivity2, R.string.share_draft_failed, 0).show();
                            }
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$8$lambda$7(MainActivity mainActivity) {
                            mainActivity.setOpenTeach(false);
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(Composer composer2, int i2) {
                        if ((i2 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1021064398, i2, -1, "com.wangzan101.mika.ui.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:204)");
                        }
                        KeyboardDismissKt.KeyboardDismissArea(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ComposableLambdaKt.rememberComposableLambda(-1456972662, true, new C02841(providerStore2, mainActivity4), composer2, 54), composer2, 54, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3072, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), 1, null);
        com.wangzan101.mika.settings.GoogleAuthUi.checkAndPromptGoogleAuth(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (Build.VERSION.SDK_INT >= 35) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MainActivity mainActivity = this;
                objM9749constructorimpl = Result.m9749constructorimpl(getCurrentCaller());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            setIntent(intent, (ComponentCaller) objM9749constructorimpl);
        } else {
            setIntent(intent);
        }
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        MikaApp mikaApp = (MikaApp) application;
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        setRequestedConversation(intent.getStringExtra(EXTRA_OPEN_CONVERSATION));
        setRequestedCalls(intent.getBooleanExtra(EXTRA_OPEN_CALLS, false));
        setRequestedCallHistoryId(intent.getStringExtra(EXTRA_CALL_HISTORY_ID));
        if (getRequestedConversation() != null || intent.getBooleanExtra(EXTRA_OPEN_TEACH, false)) {
            mikaApp.getChat().cancelPendingSharedDraft();
        }
        takeVoiceCall(intent);
        takeTeach(intent);
        SharedDraftRequest requestedSharedDraft = getRequestedSharedDraft();
        if (requestedSharedDraft != null) {
            mikaApp.getSharedDrafts().discard(requestedSharedDraft.getDraft().getAttachments());
        }
        setRequestedSharedDraft(null);
        this.shareInCurrent = true;
        this.shareHandled = false;
        this.verifiedShareUris = CollectionsKt.emptyList();
        receiveShare(intent, true);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(STATE_SHARE_IN_CURRENT, this.shareInCurrent);
        outState.putBoolean(STATE_SHARE_HANDLED, this.shareHandled);
        if (this.shareHandled || this.verifiedShareUris.isEmpty()) {
            return;
        }
        outState.putStringArrayList(STATE_VERIFIED_SHARE_URIS, new ArrayList<>(this.verifiedShareUris));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rejectShare() {
        this.shareHandled = true;
        MainActivity mainActivity = this;
        setIntent(new Intent(mainActivity, (Class<?>) MainActivity.class));
        Toast.makeText(mainActivity, R.string.share_draft_failed, 0).show();
    }

    private final void receiveShare(Intent intent, boolean inCurrentConversation) {
        ShareContent share = ShareIntentsKt.readShare(intent);
        if (share == null) {
            return;
        }
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (Intrinsics.areEqual(share, ShareContent.Rejected.INSTANCE)) {
            rejectShare();
            return;
        }
        if (share instanceof ShareContent.Text) {
            SharedDraft sharedDraft = new SharedDraft("", ((ShareContent.Text) share).getText(), null, 4, null);
            long j = this.shareSerial + 1;
            this.shareSerial = j;
            setRequestedSharedDraft(new SharedDraftRequest(sharedDraft, j, inCurrentConversation, null, 0, 24, null));
            return;
        }
        if (!(share instanceof ShareContent.Files)) {
            throw new NoWhenBranchMatchedException();
        }
        ShareContent.Files files = (ShareContent.Files) share;
        List<Uri> uris = files.getUris();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(uris, 10));
        Iterator<T> it = uris.iterator();
        while (it.hasNext()) {
            arrayList.add(((Uri) it.next()).toString());
        }
        ArrayList arrayList2 = arrayList;
        if (!Intrinsics.areEqual(this.verifiedShareUris, arrayList2)) {
            List<Uri> uris2 = files.getUris();
            if (!(uris2 instanceof Collection) || !uris2.isEmpty()) {
                Iterator<T> it2 = uris2.iterator();
                while (it2.hasNext()) {
                    if (!ShareIntentsKt.shareCanRead(this, intent, (Uri) it2.next(), files.getClipUris())) {
                        rejectShare();
                        return;
                    }
                }
            }
        }
        this.verifiedShareUris = arrayList2;
        this.shareJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C17842(share, inCurrentConversation, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivity$receiveShare$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivity$receiveShare$2", f = "MainActivity.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
    static final class C17842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ShareContent $content;
        final /* synthetic */ boolean $inCurrentConversation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17842(ShareContent shareContent, boolean z, Continuation<? super C17842> continuation) {
            super(2, continuation);
            this.$content = shareContent;
            this.$inCurrentConversation = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new C17842(this.$content, this.$inCurrentConversation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity mainActivity = MainActivity.this;
                MainActivity mainActivity2 = mainActivity;
                Application application = mainActivity.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                this.label = 1;
                obj = new SharedDraftImporter(mainActivity2, ((MikaApp) application).getSharedDrafts()).attachments(((ShareContent.Files) this.$content).getText(), ((ShareContent.Files) this.$content).getUris(), ((ShareContent.Files) this.$content).getType(), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SharedDraftImportResult sharedDraftImportResult = (SharedDraftImportResult) obj;
            if (sharedDraftImportResult == null) {
                MainActivity.this.rejectShare();
            } else {
                MainActivity mainActivity3 = MainActivity.this;
                SharedDraft draft = sharedDraftImportResult.getDraft();
                MainActivity.this.shareSerial++;
                mainActivity3.setRequestedSharedDraft(new SharedDraftRequest(draft, MainActivity.this.shareSerial, this.$inCurrentConversation, sharedDraftImportResult.getFailures(), ((ShareContent.Files) this.$content).getOverLimit()));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        MikaQuit.INSTANCE.resume(this);
        SystemStatusMonitor systemStatusMonitor = this.monitor;
        if (systemStatusMonitor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitor");
            systemStatusMonitor = null;
        }
        systemStatusMonitor.start();
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        MikaApp mikaApp = (MikaApp) application;
        this.updateWatch = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C17831(mikaApp.getUpdates().autoCheckInBackground(), mikaApp, null), 3, null);
        Application application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        ((MikaApp) application2).getMcp().ensureRunning();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivity$onStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivity$onStart$1", f = "MainActivity.kt", i = {}, l = {306, StatusLine.HTTP_TEMP_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
    static final class C17831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MikaApp $app;
        final /* synthetic */ Job $check;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17831(Job job, MikaApp mikaApp, Continuation<? super C17831> continuation) {
            super(2, continuation);
            this.$check = job;
            this.$app = mikaApp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17831(this.$check, this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$check.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.label = 2;
            if (this.$app.getAutomaticUpdates$app_release().watch(this.$app.getUpdates().getState(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        foreground = true;
        SystemStatusMonitor systemStatusMonitor = this.monitor;
        if (systemStatusMonitor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitor");
            systemStatusMonitor = null;
        }
        systemStatusMonitor.refresh();
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        ((MikaApp) application).autoArchiveNow();
    }

    @Override // android.app.Activity
    protected void onStop() {
        Job job = this.updateWatch;
        SystemStatusMonitor systemStatusMonitor = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        SystemStatusMonitor systemStatusMonitor2 = this.monitor;
        if (systemStatusMonitor2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitor");
        } else {
            systemStatusMonitor = systemStatusMonitor2;
        }
        systemStatusMonitor.stop();
        foreground = false;
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Job job = this.shareJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        SharedDraftRequest requestedSharedDraft = getRequestedSharedDraft();
        if (requestedSharedDraft != null) {
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application).getSharedDrafts().discard(requestedSharedDraft.getDraft().getAttachments());
        }
        setRequestedSharedDraft(null);
        if (isFinishing()) {
            Application application2 = getApplication();
            Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application2).getChat().cancelPendingSharedDraft();
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneServices getPhone() {
        return PhoneServices.INSTANCE.of(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void perform(Fix fix) {
        switch (WhenMappings.$EnumSwitchMapping$0[fix.ordinal()]) {
            case 1:
                PermissionDisclosure.showAccessibilityDisclosure(this, new Runnable() {
                    @Override
                    public void run() {
                        open(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                    }
                });
                return;
            case 2:
                open(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, getPackageName(), null)));
                return;
            case 3:
                if (Build.VERSION.SDK_INT < 33 || checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
                    openNotificationSettings();
                    return;
                } else {
                    this.notificationPermission.launch("android.permission.POST_NOTIFICATIONS");
                    return;
                }
            case 4:
                openChannelSettings(TaskService.CHANNEL_ATTENTION);
                return;
            case 5:
                openChannelSettings(TaskService.CHANNEL_RESULT);
                return;
            case 6:
                openChannelSettings(TaskService.CHANNEL_PROGRESS);
                return;
            case 7:
                if (Build.VERSION.SDK_INT >= 36) {
                    try {
                        startActivity(new Intent("android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName()));
                        return;
                    } catch (ActivityNotFoundException unused) {
                        openNotificationSettings();
                        return;
                    }
                }
                openNotificationSettings();
                return;
            case 8:
                openChannelSettings(PairingNotifier.INSTANCE.ensureChannel(this).getId());
                return;
            case 9:
            case 10:
            case 11:
            case 12:
                return;
            case 13:
                BuildersKt__Builders_commonKt.launch$default(getPhone().getPairing().getScope(), null, null, new AnonymousClass2(null), 3, null);
                return;
            case 14:
                BuildersKt__Builders_commonKt.launch$default(getPhone().getPairing().getScope(), null, null, new AnonymousClass3(null), 3, null);
                return;
            case 15:
                openFirst(DeveloperSettings.INSTANCE.aboutPhone());
                return;
            case 16:
                openFirst(DeveloperSettings.INSTANCE.developerOptionsPage());
                return;
            case 17:
                openFirst(DeveloperSettings.INSTANCE.usbDebuggingPage());
                return;
            case 18:
                openFirst(DeveloperSettings.INSTANCE.wirelessDebuggingPage());
                return;
            case 19:
                openFirst(DeveloperSettings.INSTANCE.wifiPage());
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivity$perform$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivity$perform$2", f = "MainActivity.kt", i = {}, l = {367}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity.this.getPhone().getSharedShell().reconnect();
                this.label = 1;
                if (MainActivity.this.getPhone().getShellControl().retry(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.MainActivity$perform$3, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.MainActivity$perform$3", f = "MainActivity.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MainActivity.this.getPhone().getRecovery().unpair(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final Intent appNotificationSettings() {
        Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    private final void openNotificationSettings() {
        open(appNotificationSettings());
    }

    private final void openChannelSettings(String channelId) {
        Intent intentPutExtra = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", getPackageName()).putExtra("android.provider.extra.CHANNEL_ID", channelId);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        MainActivityKt.firstThatStarts(CollectionsKt.listOf((Object[]) new Intent[]{intentPutExtra, appNotificationSettings()}), new Function1() { // from class: com.wangzan101.mika.ui.MainActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MainActivity.openChannelSettings$lambda$6(this.f$0, (Intent) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean openChannelSettings$lambda$6(MainActivity mainActivity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.resolveActivity(mainActivity.getPackageManager()) == null) {
            return false;
        }
        try {
            mainActivity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    private final void openFirst(List<? extends Intent> intents) {
        Object next;
        Iterator<T> it = intents.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Intent) next).resolveActivity(getPackageManager()) == null);
        Intent intent = (Intent) next;
        if (intent == null) {
            intent = (Intent) CollectionsKt.last((List) intents);
        }
        open(intent);
    }

    private final void open(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Log.w(TAG, "no activity for " + intent.getAction(), e);
        }
    }

    private final void takeTeach(Intent intent) {
        if (intent.getBooleanExtra(EXTRA_OPEN_TEACH, false)) {
            setOpenTeach(true);
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            ((MikaApp) application).getTeach().prefill(intent.getStringExtra(EXTRA_TEACH_GOAL));
            intent.removeExtra(EXTRA_OPEN_TEACH);
        }
    }

    private final void takeVoiceCall(Intent intent) {
        if (intent.getBooleanExtra(EXTRA_OPEN_VOICE_CALL, false)) {
            setVoiceCallSignal(getVoiceCallSignal() + 1);
            intent.removeExtra(EXTRA_OPEN_VOICE_CALL);
        }
    }

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/ui/MainActivity$Companion;", "", "<init>", "()V", "EXTRA_OPEN_CONVERSATION", "", "EXTRA_OPEN_CALLS", "EXTRA_CALL_HISTORY_ID", "EXTRA_OPEN_TEACH", "EXTRA_TEACH_GOAL", "EXTRA_OPEN_VOICE_CALL", "STATE_SHARE_IN_CURRENT", "STATE_SHARE_HANDLED", "STATE_VERIFIED_SHARE_URIS", "TAG", "foreground", "", "getForeground", "()Z", "setForeground", "(Z)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getForeground() {
            return MainActivity.foreground;
        }

        public final void setForeground(boolean z) {
            MainActivity.foreground = z;
        }
    }
}
