package com.wangzan101.mika.ui;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateHolderKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateState;
import com.wangzan101.mika.about.ui.AboutCopy;
import com.wangzan101.mika.browser.FavoriteSite;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.calls.CallVoiceOpsKt;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.ui.AttachFiles;
import com.wangzan101.mika.chat.ui.ChatTarget;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.self.SelfScreen;
import com.wangzan101.mika.frontdesk.DeskPersonasKt;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.memory.MemoryOpen;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.self.SelfFileRequest;
import com.wangzan101.mika.self.SelfUiRequest;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.Prerequisites;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RoleChoices;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.settings.SystemStatusMonitor;
import com.wangzan101.mika.settings.ui.Fix;
import com.wangzan101.mika.settings.ui.LanguagePromptDialogKt;
import com.wangzan101.mika.setup.ui.Onboarding;
import com.wangzan101.mika.setup.ui.OnboardingState;
import com.wangzan101.mika.setup.ui.OnboardingStep;
import com.wangzan101.mika.task.TaskCenterStateKt;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.voicecall.VoiceCallService;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.ui.VoiceCallBarKt;
import com.wangzan101.mika.voicecall.ui.VoiceCallController;
import com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt;
import com.wangzan101.mika.voicecall.ui.VoiceCallDeps;
import com.wangzan101.mika.voicecall.ui.VoiceCallGateStage;
import com.wangzan101.mika.voicecall.ui.VoiceCallHolder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a0\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\b0\rH\u0000\u001a«\u0001\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010 2\u0006\u0010\"\u001a\u00020\b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010$\u001a\f\u0010%\u001a\u00020&*\u00020'H\u0002¨\u0006(²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010+\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\f\u00102\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\f\u00104\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u000206X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u000208X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020\bX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010>X\u008a\u0084\u0002²\u0006\n\u0010?\u001a\u00020\bX\u008a\u0084\u0002²\u0006\u0010\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u000bX\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020\bX\u008a\u008e\u0002²\u0006\f\u0010C\u001a\u0004\u0018\u00010DX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u0004\u0018\u00010FX\u008a\u0084\u0002²\u0006\f\u0010G\u001a\u0004\u0018\u00010HX\u008a\u0084\u0002²\u0006\f\u0010I\u001a\u0004\u0018\u00010>X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\bX\u008a\u0084\u0002²\u0006\u0010\u0010K\u001a\b\u0012\u0004\u0012\u00020L0\u000bX\u008a\u0084\u0002²\u0006\f\u0010M\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\f\u0010N\u001a\u0004\u0018\u00010OX\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"openInBrowser", "", "context", "Landroid/content/Context;", ImagesContract.URL, "", "openInSystemBrowser", "firstThatStarts", "", ExifInterface.GPS_DIRECTION_TRUE, "candidates", "", RootControl.KEY_START, "Lkotlin/Function1;", "MikaRoot", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "monitor", "Lcom/wangzan101/mika/settings/SystemStatusMonitor;", "activityFix", "Lcom/wangzan101/mika/settings/ui/Fix;", "requestedConversation", "onConversationOpened", "Lkotlin/Function0;", "requestedCalls", "requestedCallHistoryId", "onCallsOpened", "voiceCallSignal", "", "sharedDraft", "Lcom/wangzan101/mika/ui/SharedDraftRequest;", "onSharedDraftOpened", "Lkotlin/Function2;", "Lcom/wangzan101/mika/chat/SharedDraft;", "openTeach", "onTeachOpened", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/settings/SystemStatusMonitor;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;ILcom/wangzan101/mika/ui/SharedDraftRequest;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "route", "Lcom/wangzan101/mika/ui/Route;", "Lcom/wangzan101/mika/core/self/SelfScreen;", "app_release", "focusedCallHistoryId", "filesFromDrawer", "filesConversation", "setupRepair", OnboardingState.PREFS, "Lcom/wangzan101/mika/setup/ui/OnboardingStep;", "openPhoneOps", "runId", "reportRunId", "playbackScreenshotId", "sourceRunId", "sourceLegacyText", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "roles", "Lcom/wangzan101/mika/settings/RoleChoices;", "localVoiceCall", "updateState", "Lcom/wangzan101/mika/about/UpdateState;", "autoUpdate", "readyUpdate", "Lcom/wangzan101/mika/about/ReleaseInfo;", "mirrorEnabled", "mirrors", "Lcom/wangzan101/mika/about/UpdateMirror;", "browserReturn", "selfRequest", "Lcom/wangzan101/mika/self/SelfUiRequest;", "openMemory", "Lcom/wangzan101/mika/memory/MemoryOpen;", "phoneSetupNeed", "Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;", "installUpdate", "autonomous", "sites", "Lcom/wangzan101/mika/cap/web/SiteEntry;", "routeCount", "vm", "Lcom/wangzan101/mika/memory/ui/MemoryViewModel;", "showLanguagePrompt"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MainActivityKt {

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[Fix.values().length];
            try {
                iArr[Fix.AddModel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Fix.OpenPhoneSetup.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Fix.RepairPhoneHelper.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Fix.OpenPhoneOps.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OnboardingStep.values().length];
            try {
                iArr2[OnboardingStep.Welcome.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OnboardingStep.Model.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OnboardingStep.Phone.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[SelfScreen.values().length];
            try {
                iArr3[SelfScreen.Chat.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SelfScreen.Settings.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SelfScreen.Memory.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SelfScreen.Plans.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SelfScreen.Browser.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SelfScreen.Models.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[SelfScreen.Usage.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[SelfScreen.Screens.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[SelfScreen.About.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$123(ProviderStore providerStore, SystemStatusMonitor systemStatusMonitor, Function1 function1, String str, Function0 function0, boolean z, String str2, Function0 function2, int i, SharedDraftRequest sharedDraftRequest, Function2 function3, boolean z2, Function0 function4, int i2, int i3, Composer composer, int i4) {
        MikaRoot(providerStore, systemStatusMonitor, function1, str, function0, z, str2, function2, i, sharedDraftRequest, function3, z2, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3));
        return Unit.INSTANCE;
    }

    public static final void openInBrowser(Context context, String url) {
        Function1<String, Boolean> open;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if ((StringsKt.startsWith(url, "https://", true) || StringsKt.startsWith(url, "http://", true)) && (open = InAppLinks.INSTANCE.getOpen()) != null && open.invoke(url).booleanValue()) {
            return;
        }
        openInSystemBrowser(context, url);
    }

    public static final void openInSystemBrowser(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addCategory("android.intent.category.BROWSABLE"));
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(context, AboutCopy.INSTANCE.getNO_BROWSER(), 0).show();
        }
    }

    public static final <T> boolean firstThatStarts(List<? extends T> candidates, Function1<? super T, Boolean> start) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(start, "start");
        List<? extends T> list = candidates;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (start.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:177:0x052e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0560  */
    /* JADX WARN: Code duplicated, block: B:185:0x0663  */
    /* JADX WARN: Code duplicated, block: B:188:0x068c  */
    /* JADX WARN: Code duplicated, block: B:189:0x068f  */
    /* JADX WARN: Code duplicated, block: B:192:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:193:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:200:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:203:0x0719  */
    /* JADX WARN: Code duplicated, block: B:204:0x071b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0725  */
    /* JADX WARN: Code duplicated, block: B:208:0x0727  */
    /* JADX WARN: Code duplicated, block: B:211:0x0737  */
    /* JADX WARN: Code duplicated, block: B:212:0x0739  */
    /* JADX WARN: Code duplicated, block: B:219:0x0754  */
    /* JADX WARN: Code duplicated, block: B:222:0x079e  */
    /* JADX WARN: Code duplicated, block: B:223:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:228:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:231:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:232:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:237:0x081b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0842  */
    /* JADX WARN: Code duplicated, block: B:241:0x084b  */
    /* JADX WARN: Code duplicated, block: B:246:0x0876  */
    /* JADX WARN: Code duplicated, block: B:249:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:252:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:255:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:260:0x0922  */
    /* JADX WARN: Code duplicated, block: B:263:0x0946  */
    /* JADX WARN: Code duplicated, block: B:264:0x0948  */
    /* JADX WARN: Code duplicated, block: B:267:0x0954  */
    /* JADX WARN: Code duplicated, block: B:268:0x0956  */
    /* JADX WARN: Code duplicated, block: B:273:0x0966  */
    /* JADX WARN: Code duplicated, block: B:276:0x0990  */
    /* JADX WARN: Code duplicated, block: B:279:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:280:0x09b2  */
    /* JADX WARN: Code duplicated, block: B:287:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:292:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:297:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:303:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:306:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:309:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:310:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:315:0x0b57  */
    /* JADX WARN: Code duplicated, block: B:325:0x0bb0  */
    /* JADX WARN: Code duplicated, block: B:328:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:329:0x0be7  */
    /* JADX WARN: Code duplicated, block: B:332:0x0c2f  */
    /* JADX WARN: Code duplicated, block: B:335:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:336:0x0c3f  */
    /* JADX WARN: Code duplicated, block: B:341:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:346:0x0d44  */
    /* JADX WARN: Code duplicated, block: B:351:0x0d67  */
    /* JADX WARN: Code duplicated, block: B:356:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:361:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:370:0x0e00  */
    /* JADX WARN: Code duplicated, block: B:375:0x0e27  */
    /* JADX WARN: Code duplicated, block: B:379:0x0e3d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void MikaRoot(final ProviderStore providerStore, final SystemStatusMonitor systemStatusMonitor, final Function1<? super Fix, Unit> function1, final String str, final Function0<Unit> function0, final boolean z, final String str2, final Function0<Unit> function2, final int i, final SharedDraftRequest sharedDraftRequest, final Function2<? super Boolean, ? super SharedDraft, Unit> function3, final boolean z2, final Function0<Unit> function4, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        State state;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        Object objRememberedValue3;
        int i6;
        boolean z3;
        boolean z4;
        boolean z5;
        MainActivityKt$MikaRoot$3$1 mainActivityKt$MikaRoot$3$1RememberedValue;
        boolean z6;
        final NavStack navStack;
        Composer composer2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        MainActivityKt$MikaRoot$4$1 mainActivityKt$MikaRoot$4$1RememberedValue;
        boolean z11;
        boolean z12;
        MainActivityKt$MikaRoot$5$1 mainActivityKt$MikaRoot$5$1RememberedValue;
        Object objRememberedValue4;
        final MutableState mutableState;
        boolean zChanged2;
        Object objRememberedValue5;
        State stateCollectAsState;
        SelfUiRequest selfUiRequestMikaRoot$lambda$90;
        Long lValueOf;
        boolean zChanged3;
        MainActivityKt$MikaRoot$7$1 mainActivityKt$MikaRoot$7$1RememberedValue;
        Object objRememberedValue6;
        Object objRememberedValue7;
        Object objRememberedValue8;
        PhoneSetupPrompt phoneSetupPrompt;
        State stateCollectAsState2;
        boolean zChanged4;
        MainActivityKt$MikaRoot$8$1 mainActivityKt$MikaRoot$8$1RememberedValue;
        boolean z13;
        boolean z14;
        boolean z15;
        MainActivityKt$MikaRoot$9$1 mainActivityKt$MikaRoot$9$1RememberedValue;
        Object objRememberedValue9;
        OnboardingState onboardingState;
        boolean z16;
        boolean zChanged5;
        MainActivityKt$MikaRoot$10$1 mainActivityKt$MikaRoot$10$1RememberedValue;
        State state2;
        PhoneSetupPrompt phoneSetupPrompt2;
        char c;
        boolean zChanged6;
        Object objRememberedValue10;
        boolean zChanged7;
        Object objRememberedValue11;
        VoiceCallHolder voiceCallHolderLiveCall;
        boolean z17;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM3335constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        Modifier.Companion companionConsumeWindowInsets;
        int currentCompositeKeyHash2;
        Function0<ComposeUiNode> constructor2;
        Composer composerM3335constructorimpl2;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2;
        final NavStack navStack2;
        Composer composer3;
        boolean zChanged8;
        Object objRememberedValue12;
        boolean zChanged9;
        Object objRememberedValue13;
        boolean zChanged10;
        Object objRememberedValue14;
        boolean zChangedInstance2;
        Object objRememberedValue15;
        final MutableState mutableState2;
        boolean zChanged11;
        Object objRememberedValue16;
        boolean zChanged12;
        Object objRememberedValue17;
        Composer composerStartRestartGroup = composer.startRestartGroup(2090035555);
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(providerStore) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(systemStatusMonitor) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(str) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function0) ? 16384 : 8192;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(z) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(str2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 67108864 : 33554432;
        }
        if ((i2 & LZMA2Options.DICT_SIZE_MAX) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(sharedDraftRequest) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerStartRestartGroup.changedInstance(function3) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        int i7 = i5;
        if ((i4 & 306783379) == 306783378 && (i7 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2090035555, i4, i7, "com.wangzan101.mika.ui.MikaRoot (MainActivity.kt:491)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue18;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = Boolean.valueOf(FeatureFlags.INSTANCE.get(context).personalStart());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            boolean zBooleanValue = ((Boolean) objRememberedValue19).booleanValue();
            composerStartRestartGroup.endReplaceGroup();
            final NavStack navStackRememberNavStack = NavigationKt.rememberNavStack((zBooleanValue && str == null) ? Route.Personal : Route.Chat, composerStartRestartGroup, 0, 0);
            Object[] objArr = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$5$lambda$4();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState4 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue20, composerStartRestartGroup, 3072, 6);
            Object[] objArr2 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue21 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$9$lambda$8();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState5 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue21, composerStartRestartGroup, 3072, 6);
            Object[] objArr3 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$13$lambda$12();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState6 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr3, (Saver) null, (String) null, (Function0) objRememberedValue22, composerStartRestartGroup, 3072, 6);
            Object[] objArr4 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue23 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue23 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$17$lambda$16();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue23);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState7 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr4, (Saver) null, (String) null, (Function0) objRememberedValue23, composerStartRestartGroup, 3072, 6);
            Object[] objArr5 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue24 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue24 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$21$lambda$20();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue24);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState8 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr5, (Saver) null, (String) null, (Function0) objRememberedValue24, composerStartRestartGroup, 3072, 6);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged13 = composerStartRestartGroup.changed(navStackRememberNavStack) | composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changed(mutableState8) | ((i4 & 896) == 256);
            Object objRememberedValue25 = composerStartRestartGroup.rememberedValue();
            if (zChanged13 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue25 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$25$lambda$24(navStackRememberNavStack, function1, mutableState6, mutableState8, (Fix) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue25);
            }
            Function1 function5 = (Function1) objRememberedValue25;
            composerStartRestartGroup.endReplaceGroup();
            Object[] objArr6 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue26 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue26 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$27$lambda$26();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue26);
            }
            composerStartRestartGroup.endReplaceGroup();
            final MutableState mutableState9 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr6, (Saver) null, (String) null, (Function0) objRememberedValue26, composerStartRestartGroup, 3072, 6);
            Object[] objArr7 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue27 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue27 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$31$lambda$30();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue27);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState10 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr7, (Saver) null, (String) null, (Function0) objRememberedValue27, composerStartRestartGroup, 3072, 6);
            Object[] objArr8 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue28 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue28 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$35$lambda$34();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue28);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState11 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr8, (Saver) null, (String) null, (Function0) objRememberedValue28, composerStartRestartGroup, 3072, 6);
            Object[] objArr9 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue29 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue29 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$39$lambda$38();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue29);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState12 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr9, (Saver) null, (String) null, (Function0) objRememberedValue29, composerStartRestartGroup, 3072, 6);
            Object[] objArr10 = new Object[0];
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue30 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue30 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$43$lambda$42();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue30);
            }
            composerStartRestartGroup.endReplaceGroup();
            MutableState mutableState13 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr10, (Saver) null, (String) null, (Function0) objRememberedValue30, composerStartRestartGroup, 3072, 6);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(systemStatusMonitor.getStatus(), null, composerStartRestartGroup, 0, 1);
            Prerequisites.Check check = Prerequisites.INSTANCE.check(MikaRoot$lambda$46(stateCollectAsState3), MikaRoot$lambda$47(SnapshotStateKt.collectAsState(providerStore.getRoles(), null, composerStartRestartGroup, 0, 1)).getHasMain());
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            final MikaApp mikaApp = (MikaApp) applicationContext;
            boolean zPersona = FeatureFlags.INSTANCE.get(context).persona();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue31 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue31 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue31);
            }
            MutableIntState mutableIntState = (MutableIntState) objRememberedValue31;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue32 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue32 = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue32).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue33 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue33 = StateFlowKt.MutableStateFlow(true);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue33);
            }
            final MutableStateFlow mutableStateFlow = (MutableStateFlow) objRememberedValue33;
            composerStartRestartGroup.endReplaceGroup();
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(mutableStateFlow);
            Object objRememberedValue34 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                state = stateCollectAsState3;
            } else {
                state = stateCollectAsState3;
                if (objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                }
                composerStartRestartGroup.endReplaceGroup();
                LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) objRememberedValue34, composerStartRestartGroup, 6, 2);
                Lifecycle.Event event2 = Lifecycle.Event.ON_PAUSE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChangedInstance = composerStartRestartGroup.changedInstance(mutableStateFlow);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$55$lambda$54(mutableStateFlow);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                LifecycleEffectKt.LifecycleEventEffect(event2, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(mikaApp);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new VoiceCallDeps(context, coroutineScope, mikaApp.getScope(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$56(mikaApp);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$57(mikaApp, (String) obj);
                        }
                    }, mutableStateFlow, mikaApp.getDesks(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$58(mikaApp);
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$59(mikaApp);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$60(context, (String) obj);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$61(context, (String) obj);
                        }
                    }, new MainActivityKt$MikaRoot$voiceCallDeps$1$7(context, null), new MainActivityKt$MikaRoot$voiceCallDeps$1$8(context, null), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(MainActivityKt.MikaRoot$lambda$72$lambda$62(context, (VoiceCallSession) obj));
                        }
                    }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeskPersonasKt.deskPersona(mikaApp);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$64(mikaApp, navStackRememberNavStack, (String) obj);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$65(navStackRememberNavStack, mutableState9, (String) obj);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$66(context, (String) obj);
                        }
                    }, new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$67(mikaApp, navStackRememberNavStack, (String) obj, (String) obj2);
                        }
                    }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$69(mikaApp, (String) obj);
                        }
                    }, TaskCenterStateKt.screenConversations(mikaApp.getTaskState(), mikaApp.getScope()), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$72$lambda$71(mikaApp, (String) obj);
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                VoiceCallController voiceCallControllerRememberVoiceCallController = VoiceCallControllerKt.rememberVoiceCallController((VoiceCallDeps) objRememberedValue2, composerStartRestartGroup, 0);
                State stateCollectAsState4 = SnapshotStateKt.collectAsState(mikaApp.getUpdates().getState(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState5 = SnapshotStateKt.collectAsState(mikaApp.getAutomaticUpdates$app_release().getEnabled(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState6 = SnapshotStateKt.collectAsState(mikaApp.getAutomaticUpdates$app_release().getReady(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState7 = SnapshotStateKt.collectAsState(mikaApp.getUpdateMirrors().getEnabled(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState8 = SnapshotStateKt.collectAsState(mikaApp.getUpdateMirrors().getMirrors(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                    objRememberedValue3 = compositionScopedCoroutineScopeCanceller2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                i6 = i4 & 7168;
                if (i6 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean zChanged14 = z3 | composerStartRestartGroup.changed(navStackRememberNavStack) | composerStartRestartGroup.changedInstance(mikaApp);
                if ((i4 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = zChanged14 | z4;
                mainActivityKt$MikaRoot$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z5 || mainActivityKt$MikaRoot$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    z6 = false;
                    navStack = navStackRememberNavStack;
                    composer2 = composerStartRestartGroup;
                    mainActivityKt$MikaRoot$3$1RememberedValue = new MainActivityKt$MikaRoot$3$1(str, navStackRememberNavStack, mikaApp, function0, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$3$1RememberedValue);
                } else {
                    navStack = navStackRememberNavStack;
                    z6 = false;
                    composer2 = composerStartRestartGroup;
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$3$1RememberedValue, composer2, (i4 >> 9) & 14);
                Boolean boolValueOf = Boolean.valueOf(z);
                composer2.startReplaceGroup(-1224400529);
                if ((i4 & 458752) == 131072) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
                if ((i4 & 3670016) == 1048576) {
                    z8 = true;
                } else {
                    z8 = z6;
                }
                boolean zChanged15 = z8 | z7 | composer2.changed(navStack);
                if ((i4 & 29360128) == 8388608) {
                    z9 = true;
                } else {
                    z9 = z6;
                }
                z10 = zChanged15 | z9;
                mainActivityKt$MikaRoot$4$1RememberedValue = composer2.rememberedValue();
                if (z10 || mainActivityKt$MikaRoot$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$4$1RememberedValue = new MainActivityKt$MikaRoot$4$1(z, str2, navStack, function2, mutableState3, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$4$1RememberedValue);
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf, str2, (Function2) mainActivityKt$MikaRoot$4$1RememberedValue, composer2, (i4 >> 15) & WebSocketProtocol.PAYLOAD_SHORT);
                composer2.startReplaceGroup(-1224400529);
                boolean zChangedInstance4 = composer2.changedInstance(sharedDraftRequest) | composer2.changedInstance(mikaApp) | composer2.changed(navStack);
                if ((i7 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = z6;
                }
                z12 = zChangedInstance4 | z11;
                mainActivityKt$MikaRoot$5$1RememberedValue = composer2.rememberedValue();
                if (z12 || mainActivityKt$MikaRoot$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$5$1RememberedValue = new MainActivityKt$MikaRoot$5$1(sharedDraftRequest, mikaApp, navStack, function3, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$5$1RememberedValue);
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(sharedDraftRequest, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$5$1RememberedValue, composer2, (i4 >> 27) & 14);
                composer2.startReplaceGroup(1849434622);
                objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                mutableState = (MutableState) objRememberedValue4;
                composer2.endReplaceGroup();
                Unit unit = Unit.INSTANCE;
                composer2.startReplaceGroup(-1746271574);
                zChanged2 = composer2.changed(navStack) | composer2.changedInstance(context);
                objRememberedValue5 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$89$lambda$88(mutableState, navStack, context, (DisposableEffectScope) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                composer2.endReplaceGroup();
                EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composer2, 6);
                boolean z18 = z6;
                stateCollectAsState = SnapshotStateKt.collectAsState(mikaApp.getSelfUi().getRequest(), null, composer2, z18 ? 1 : 0, 1);
                selfUiRequestMikaRoot$lambda$90 = MikaRoot$lambda$90(stateCollectAsState);
                if (selfUiRequestMikaRoot$lambda$90 != null) {
                    lValueOf = Long.valueOf(selfUiRequestMikaRoot$lambda$90.getId());
                } else {
                    lValueOf = null;
                }
                composer2.startReplaceGroup(-1224400529);
                zChanged3 = composer2.changed(stateCollectAsState) | composer2.changed(navStack) | composer2.changedInstance(context) | composer2.changedInstance(mikaApp);
                mainActivityKt$MikaRoot$7$1RememberedValue = composer2.rememberedValue();
                if (zChanged3 || mainActivityKt$MikaRoot$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$7$1RememberedValue = new MainActivityKt$MikaRoot$7$1(navStack, mikaApp, stateCollectAsState, context, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$7$1RememberedValue);
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$7$1RememberedValue, composer2, z18 ? 1 : 0);
                composer2.startReplaceGroup(1849434622);
                objRememberedValue6 = composer2.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = Build.VERSION.RELEASE;
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                String str3 = (String) objRememberedValue6;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1849434622);
                objRememberedValue7 = composer2.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = MemoryRuntime.INSTANCE.of(context);
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                MemoryRuntime memoryRuntime = (MemoryRuntime) objRememberedValue7;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(1849434622);
                objRememberedValue8 = composer2.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = PhoneServices.INSTANCE.of(context).getSetupPrompt();
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                phoneSetupPrompt = (PhoneSetupPrompt) objRememberedValue8;
                composer2.endReplaceGroup();
                stateCollectAsState2 = SnapshotStateKt.collectAsState(memoryRuntime.getOpenRequest(), null, composer2, z18 ? 1 : 0, 1);
                MemoryOpen memoryOpenMikaRoot$lambda$95 = MikaRoot$lambda$95(stateCollectAsState2);
                composer2.startReplaceGroup(-1633490746);
                zChanged4 = composer2.changed(stateCollectAsState2) | composer2.changed(navStack);
                mainActivityKt$MikaRoot$8$1RememberedValue = composer2.rememberedValue();
                if (zChanged4 || mainActivityKt$MikaRoot$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$8$1RememberedValue = new MainActivityKt$MikaRoot$8$1(navStack, stateCollectAsState2, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$8$1RememberedValue);
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(memoryOpenMikaRoot$lambda$95, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$8$1RememberedValue, composer2, 0);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                composer2.startReplaceGroup(-1746271574);
                if ((i7 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zChanged16 = composer2.changed(navStack) | z13;
                if ((i7 & 896) == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zChanged16 | z14;
                mainActivityKt$MikaRoot$9$1RememberedValue = composer2.rememberedValue();
                if (z15 || mainActivityKt$MikaRoot$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    mainActivityKt$MikaRoot$9$1RememberedValue = new MainActivityKt$MikaRoot$9$1(z2, navStack, function4, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$9$1RememberedValue);
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$9$1RememberedValue, composer2, (i7 >> 3) & 14);
                composer2.startReplaceGroup(1849434622);
                objRememberedValue9 = composer2.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new OnboardingState(context);
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                onboardingState = (OnboardingState) objRememberedValue9;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
                composer2.startReplaceGroup(-1224400529);
                boolean zChanged17 = composer2.changed(mutableState7);
                if (i6 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zChanged5 = zChanged17 | z16 | composer2.changed(navStack) | composer2.changedInstance(providerStore) | composer2.changedInstance(onboardingState) | composer2.changed(state) | composer2.changedInstance(phoneSetupPrompt);
                mainActivityKt$MikaRoot$10$1RememberedValue = composer2.rememberedValue();
                if (!zChanged5 || mainActivityKt$MikaRoot$10$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    state2 = state;
                    phoneSetupPrompt2 = phoneSetupPrompt;
                    c = 2;
                    mainActivityKt$MikaRoot$10$1RememberedValue = new MainActivityKt$MikaRoot$10$1(str, navStack, mutableState7, providerStore, onboardingState, phoneSetupPrompt2, state2, r57, null);
                    composer2.updateRememberedValue(mainActivityKt$MikaRoot$10$1RememberedValue);
                } else {
                    phoneSetupPrompt2 = phoneSetupPrompt;
                    state2 = state;
                    c = 2;
                }
                composer2.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$10$1RememberedValue, composer2, 6);
                State stateCollectAsState9 = SnapshotStateKt.collectAsState(phoneSetupPrompt2.getNeeded(), null, composer2, 0, 1);
                boolean canGoBack = navStack.getCanGoBack();
                composer2.startReplaceGroup(5004770);
                zChanged6 = composer2.changed(navStack);
                objRememberedValue10 = composer2.rememberedValue();
                if (zChanged6 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$102$lambda$101(navStack);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                composer2.endReplaceGroup();
                BackHandlerKt.BackHandler(canGoBack, (Function0) objRememberedValue10, composer2, 0, 0);
                composer2.startReplaceGroup(5004770);
                zChanged7 = composer2.changed(navStack);
                objRememberedValue11 = composer2.rememberedValue();
                if (zChanged7 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$104$lambda$103(navStack);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                Function0 function6 = (Function0) objRememberedValue11;
                composer2.endReplaceGroup();
                SaveableStateHolder saveableStateHolderRememberSaveableStateHolder = SaveableStateHolderKt.rememberSaveableStateHolder(composer2, 0);
                Route[] routeArr = new Route[5];
                routeArr[0] = Route.Chat;
                routeArr[1] = Route.Personal;
                routeArr[c] = Route.Plans;
                routeArr[3] = Route.Memory;
                routeArr[4] = Route.Browser;
                boolean zContains = SetsKt.setOf((Object[]) routeArr).contains(navStack.getCurrent());
                voiceCallHolderLiveCall = VoiceCallBarKt.liveCall(voiceCallControllerRememberVoiceCallController, composer2, 0);
                if (voiceCallHolderLiveCall != null || navStack.getCurrent() == Route.VoiceCall) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                composer2.startReplaceGroup(-1209381752);
                if (!z17 && voiceCallHolderLiveCall != null) {
                    composer2.startReplaceGroup(5004770);
                    boolean zChanged18 = composer2.changed(navStack);
                    Object objRememberedValue35 = composer2.rememberedValue();
                    if (zChanged18 || objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue35 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.MikaRoot$lambda$108$lambda$106$lambda$105(navStack);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue35);
                    }
                    composer2.endReplaceGroup();
                    VoiceCallBarKt.VoiceCallBar(voiceCallHolderLiveCall, (Function0) objRememberedValue35, composer2, 0);
                }
                composer2.endReplaceGroup();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                composer2.startReplaceGroup(-1209377283);
                if (z17) {
                    companionConsumeWindowInsets = WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer2, 6));
                } else {
                    companionConsumeWindowInsets = Modifier.INSTANCE;
                }
                composer2.endReplaceGroup();
                Modifier modifierThen = modifierFillMaxWidth$default.then(companionConsumeWindowInsets);
                ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierThen);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
                Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                navStack2 = navStack;
                MainActivityKt$MikaRoot$12$2$1 mainActivityKt$MikaRoot$12$2$1 = new MainActivityKt$MikaRoot$12$2$1(navStack, zContains, mikaApp, r3, check, function5, phoneSetupPrompt2, mutableState7, mutableState6, providerStore, onboardingState, state2, saveableStateHolderRememberSaveableStateHolder, voiceCallControllerRememberVoiceCallController, function6, mutableState11, mutableState9, stateCollectAsState6, stateCollectAsState5, stateCollectAsState4, memoryRuntime, coroutineScope, stateCollectAsState9, mutableIntState, str3, zPersona, mutableState4, mutableState5, mutableState8, coroutineScope2, stateCollectAsState7, stateCollectAsState8, mutableState, mutableState10, mutableState12, mutableState13, mutableState3);
                composer3 = composer2;
                AdaptiveWindowKt.AdaptiveWindow(zContains, ComposableLambdaKt.rememberComposableLambda(132712403, true, mainActivityKt$MikaRoot$12$2$1, composer3, 54), composer3, 48, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                int iMikaRoot$lambda$49 = i + MikaRoot$lambda$49(mutableIntState);
                composer3.startReplaceGroup(5004770);
                zChanged8 = composer3.changed(navStack2);
                objRememberedValue12 = composer3.rememberedValue();
                if (zChanged8 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$110$lambda$109(navStack2, (VoiceCallGateStage) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue12);
                }
                Function1 function7 = (Function1) objRememberedValue12;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(5004770);
                zChanged9 = composer3.changed(navStack2);
                objRememberedValue13 = composer3.rememberedValue();
                if (zChanged9 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$112$lambda$111(navStack2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                }
                Function0 function8 = (Function0) objRememberedValue13;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(5004770);
                zChanged10 = composer3.changed(navStack2);
                objRememberedValue14 = composer3.rememberedValue();
                if (zChanged10 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$114$lambda$113(navStack2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue14);
                }
                composer3.endReplaceGroup();
                VoiceCallControllerKt.VoiceCallHost(voiceCallControllerRememberVoiceCallController, iMikaRoot$lambda$49, function7, function8, (Function0) objRememberedValue14, composer3, 0);
                Object[] objArr11 = new Object[0];
                composer3.startReplaceGroup(5004770);
                zChangedInstance2 = composer3.changedInstance(context);
                objRememberedValue15 = composer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$116$lambda$115(context);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue15);
                }
                composer3.endReplaceGroup();
                mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr11, (Saver) null, (String) null, (Function0) objRememberedValue15, composer3, 0, 6);
                if (MikaRoot$lambda$117(mutableState2) && MikaRoot$lambda$18(mutableState7) == null) {
                    AppLanguage appLanguageCurrent = AppLanguage.INSTANCE.current(context);
                    composer3.startReplaceGroup(-1633490746);
                    zChanged11 = composer3.changed(mutableState2) | composer3.changedInstance(context);
                    objRememberedValue16 = composer3.rememberedValue();
                    if (zChanged11 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return MainActivityKt.MikaRoot$lambda$120$lambda$119(context, mutableState2, (AppLanguage) obj);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue16);
                    }
                    Function1 function9 = (Function1) objRememberedValue16;
                    composer3.endReplaceGroup();
                    composer3.startReplaceGroup(-1633490746);
                    zChanged12 = composer3.changed(mutableState2) | composer3.changedInstance(context);
                    objRememberedValue17 = composer3.rememberedValue();
                    if (zChanged12 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.MikaRoot$lambda$122$lambda$121(context, mutableState2);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue17);
                    }
                    composer3.endReplaceGroup();
                    LanguagePromptDialogKt.LanguagePromptDialog(appLanguageCurrent, function9, (Function0) objRememberedValue17, composer3, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            objRememberedValue34 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivityKt.MikaRoot$lambda$53$lambda$52(mutableStateFlow);
                }
            };
            composerStartRestartGroup.updateRememberedValue(objRememberedValue34);
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) objRememberedValue34, composerStartRestartGroup, 6, 2);
            Lifecycle.Event event3 = Lifecycle.Event.ON_PAUSE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChangedInstance = composerStartRestartGroup.changedInstance(mutableStateFlow);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$55$lambda$54(mutableStateFlow);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$55$lambda$54(mutableStateFlow);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleEventEffect(event3, null, (Function0) objRememberedValue, composerStartRestartGroup, 6, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(mikaApp);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new VoiceCallDeps(context, coroutineScope, mikaApp.getScope(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$56(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$57(mikaApp, (String) obj);
                    }
                }, mutableStateFlow, mikaApp.getDesks(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$58(mikaApp);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$59(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$60(context, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$61(context, (String) obj);
                    }
                }, new MainActivityKt$MikaRoot$voiceCallDeps$1$7(context, null), new MainActivityKt$MikaRoot$voiceCallDeps$1$8(context, null), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(MainActivityKt.MikaRoot$lambda$72$lambda$62(context, (VoiceCallSession) obj));
                    }
                }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeskPersonasKt.deskPersona(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$64(mikaApp, navStackRememberNavStack, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$65(navStackRememberNavStack, mutableState9, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$66(context, (String) obj);
                    }
                }, new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$67(mikaApp, navStackRememberNavStack, (String) obj, (String) obj2);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$69(mikaApp, (String) obj);
                    }
                }, TaskCenterStateKt.screenConversations(mikaApp.getTaskState(), mikaApp.getScope()), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$71(mikaApp, (String) obj);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new VoiceCallDeps(context, coroutineScope, mikaApp.getScope(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$56(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$57(mikaApp, (String) obj);
                    }
                }, mutableStateFlow, mikaApp.getDesks(), new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$58(mikaApp);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$59(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$60(context, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$61(context, (String) obj);
                    }
                }, new MainActivityKt$MikaRoot$voiceCallDeps$1$7(context, null), new MainActivityKt$MikaRoot$voiceCallDeps$1$8(context, null), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(MainActivityKt.MikaRoot$lambda$72$lambda$62(context, (VoiceCallSession) obj));
                    }
                }, new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeskPersonasKt.deskPersona(mikaApp);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$64(mikaApp, navStackRememberNavStack, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$65(navStackRememberNavStack, mutableState9, (String) obj);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$66(context, (String) obj);
                    }
                }, new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$67(mikaApp, navStackRememberNavStack, (String) obj, (String) obj2);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$69(mikaApp, (String) obj);
                    }
                }, TaskCenterStateKt.screenConversations(mikaApp.getTaskState(), mikaApp.getScope()), new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$72$lambda$71(mikaApp, (String) obj);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            VoiceCallController voiceCallControllerRememberVoiceCallController2 = VoiceCallControllerKt.rememberVoiceCallController((VoiceCallDeps) objRememberedValue2, composerStartRestartGroup, 0);
            State stateCollectAsState10 = SnapshotStateKt.collectAsState(mikaApp.getUpdates().getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState11 = SnapshotStateKt.collectAsState(mikaApp.getAutomaticUpdates$app_release().getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState12 = SnapshotStateKt.collectAsState(mikaApp.getAutomaticUpdates$app_release().getReady(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState13 = SnapshotStateKt.collectAsState(mikaApp.getUpdateMirrors().getEnabled(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState14 = SnapshotStateKt.collectAsState(mikaApp.getUpdateMirrors().getMirrors(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue3 = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue3).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            i6 = i4 & 7168;
            if (i6 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zChanged19 = z3 | composerStartRestartGroup.changed(navStackRememberNavStack) | composerStartRestartGroup.changedInstance(mikaApp);
            if ((i4 & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = zChanged19 | z4;
            mainActivityKt$MikaRoot$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5) {
                z6 = false;
                navStack = navStackRememberNavStack;
                composer2 = composerStartRestartGroup;
                mainActivityKt$MikaRoot$3$1RememberedValue = new MainActivityKt$MikaRoot$3$1(str, navStackRememberNavStack, mikaApp, function0, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$3$1RememberedValue);
            } else {
                z6 = false;
                navStack = navStackRememberNavStack;
                composer2 = composerStartRestartGroup;
                mainActivityKt$MikaRoot$3$1RememberedValue = new MainActivityKt$MikaRoot$3$1(str, navStackRememberNavStack, mikaApp, function0, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$3$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$3$1RememberedValue, composer2, (i4 >> 9) & 14);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            composer2.startReplaceGroup(-1224400529);
            if ((i4 & 458752) == 131072) {
                z7 = true;
            } else {
                z7 = z6;
            }
            if ((i4 & 3670016) == 1048576) {
                z8 = true;
            } else {
                z8 = z6;
            }
            boolean zChanged110 = z8 | z7 | composer2.changed(navStack);
            if ((i4 & 29360128) == 8388608) {
                z9 = true;
            } else {
                z9 = z6;
            }
            z10 = zChanged110 | z9;
            mainActivityKt$MikaRoot$4$1RememberedValue = composer2.rememberedValue();
            if (z10) {
                mainActivityKt$MikaRoot$4$1RememberedValue = new MainActivityKt$MikaRoot$4$1(z, str2, navStack, function2, mutableState3, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$4$1RememberedValue);
            } else {
                mainActivityKt$MikaRoot$4$1RememberedValue = new MainActivityKt$MikaRoot$4$1(z, str2, navStack, function2, mutableState3, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$4$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf3, str2, (Function2) mainActivityKt$MikaRoot$4$1RememberedValue, composer2, (i4 >> 15) & WebSocketProtocol.PAYLOAD_SHORT);
            composer2.startReplaceGroup(-1224400529);
            boolean zChangedInstance5 = composer2.changedInstance(sharedDraftRequest) | composer2.changedInstance(mikaApp) | composer2.changed(navStack);
            if ((i7 & 14) == 4) {
                z11 = true;
            } else {
                z11 = z6;
            }
            z12 = zChangedInstance5 | z11;
            mainActivityKt$MikaRoot$5$1RememberedValue = composer2.rememberedValue();
            if (z12) {
                mainActivityKt$MikaRoot$5$1RememberedValue = new MainActivityKt$MikaRoot$5$1(sharedDraftRequest, mikaApp, navStack, function3, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$5$1RememberedValue);
            } else {
                mainActivityKt$MikaRoot$5$1RememberedValue = new MainActivityKt$MikaRoot$5$1(sharedDraftRequest, mikaApp, navStack, function3, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$5$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(sharedDraftRequest, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$5$1RememberedValue, composer2, (i4 >> 27) & 14);
            composer2.startReplaceGroup(1849434622);
            objRememberedValue4 = composer2.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z6), null, 2, null);
                composer2.updateRememberedValue(objRememberedValue4);
            }
            mutableState = (MutableState) objRememberedValue4;
            composer2.endReplaceGroup();
            Unit unit3 = Unit.INSTANCE;
            composer2.startReplaceGroup(-1746271574);
            zChanged2 = composer2.changed(navStack) | composer2.changedInstance(context);
            objRememberedValue5 = composer2.rememberedValue();
            if (zChanged2) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$89$lambda$88(mutableState, navStack, context, (DisposableEffectScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$89$lambda$88(mutableState, navStack, context, (DisposableEffectScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            }
            composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit3, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composer2, 6);
            boolean z19 = z6;
            stateCollectAsState = SnapshotStateKt.collectAsState(mikaApp.getSelfUi().getRequest(), null, composer2, z19 ? 1 : 0, 1);
            selfUiRequestMikaRoot$lambda$90 = MikaRoot$lambda$90(stateCollectAsState);
            if (selfUiRequestMikaRoot$lambda$90 != null) {
                lValueOf = Long.valueOf(selfUiRequestMikaRoot$lambda$90.getId());
            } else {
                lValueOf = null;
            }
            composer2.startReplaceGroup(-1224400529);
            zChanged3 = composer2.changed(stateCollectAsState) | composer2.changed(navStack) | composer2.changedInstance(context) | composer2.changedInstance(mikaApp);
            mainActivityKt$MikaRoot$7$1RememberedValue = composer2.rememberedValue();
            if (zChanged3) {
                mainActivityKt$MikaRoot$7$1RememberedValue = new MainActivityKt$MikaRoot$7$1(navStack, mikaApp, stateCollectAsState, context, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$7$1RememberedValue);
            } else {
                mainActivityKt$MikaRoot$7$1RememberedValue = new MainActivityKt$MikaRoot$7$1(navStack, mikaApp, stateCollectAsState, context, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$7$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$7$1RememberedValue, composer2, z19 ? 1 : 0);
            composer2.startReplaceGroup(1849434622);
            objRememberedValue6 = composer2.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = Build.VERSION.RELEASE;
                composer2.updateRememberedValue(objRememberedValue6);
            }
            String str4 = (String) objRememberedValue6;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1849434622);
            objRememberedValue7 = composer2.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = MemoryRuntime.INSTANCE.of(context);
                composer2.updateRememberedValue(objRememberedValue7);
            }
            MemoryRuntime memoryRuntime2 = (MemoryRuntime) objRememberedValue7;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1849434622);
            objRememberedValue8 = composer2.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = PhoneServices.INSTANCE.of(context).getSetupPrompt();
                composer2.updateRememberedValue(objRememberedValue8);
            }
            phoneSetupPrompt = (PhoneSetupPrompt) objRememberedValue8;
            composer2.endReplaceGroup();
            stateCollectAsState2 = SnapshotStateKt.collectAsState(memoryRuntime2.getOpenRequest(), null, composer2, z19 ? 1 : 0, 1);
            MemoryOpen memoryOpenMikaRoot$lambda$96 = MikaRoot$lambda$95(stateCollectAsState2);
            composer2.startReplaceGroup(-1633490746);
            zChanged4 = composer2.changed(stateCollectAsState2) | composer2.changed(navStack);
            mainActivityKt$MikaRoot$8$1RememberedValue = composer2.rememberedValue();
            if (zChanged4) {
                mainActivityKt$MikaRoot$8$1RememberedValue = new MainActivityKt$MikaRoot$8$1(navStack, stateCollectAsState2, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$8$1RememberedValue);
            } else {
                mainActivityKt$MikaRoot$8$1RememberedValue = new MainActivityKt$MikaRoot$8$1(navStack, stateCollectAsState2, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$8$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(memoryOpenMikaRoot$lambda$96, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$8$1RememberedValue, composer2, 0);
            Boolean boolValueOf4 = Boolean.valueOf(z2);
            composer2.startReplaceGroup(-1746271574);
            if ((i7 & 112) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zChanged111 = composer2.changed(navStack) | z13;
            if ((i7 & 896) == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zChanged111 | z14;
            mainActivityKt$MikaRoot$9$1RememberedValue = composer2.rememberedValue();
            if (z15) {
                mainActivityKt$MikaRoot$9$1RememberedValue = new MainActivityKt$MikaRoot$9$1(z2, navStack, function4, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$9$1RememberedValue);
            } else {
                mainActivityKt$MikaRoot$9$1RememberedValue = new MainActivityKt$MikaRoot$9$1(z2, navStack, function4, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$9$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$9$1RememberedValue, composer2, (i7 >> 3) & 14);
            composer2.startReplaceGroup(1849434622);
            objRememberedValue9 = composer2.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new OnboardingState(context);
                composer2.updateRememberedValue(objRememberedValue9);
            }
            onboardingState = (OnboardingState) objRememberedValue9;
            composer2.endReplaceGroup();
            Unit unit4 = Unit.INSTANCE;
            composer2.startReplaceGroup(-1224400529);
            boolean zChanged112 = composer2.changed(mutableState7);
            if (i6 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            zChanged5 = zChanged112 | z16 | composer2.changed(navStack) | composer2.changedInstance(providerStore) | composer2.changedInstance(onboardingState) | composer2.changed(state) | composer2.changedInstance(phoneSetupPrompt);
            mainActivityKt$MikaRoot$10$1RememberedValue = composer2.rememberedValue();
            if (zChanged5) {
                state2 = state;
                phoneSetupPrompt2 = phoneSetupPrompt;
                c = 2;
                mainActivityKt$MikaRoot$10$1RememberedValue = new MainActivityKt$MikaRoot$10$1(str, navStack, mutableState7, providerStore, onboardingState, phoneSetupPrompt2, state2, r57, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$10$1RememberedValue);
            } else {
                state2 = state;
                phoneSetupPrompt2 = phoneSetupPrompt;
                c = 2;
                mainActivityKt$MikaRoot$10$1RememberedValue = new MainActivityKt$MikaRoot$10$1(str, navStack, mutableState7, providerStore, onboardingState, phoneSetupPrompt2, state2, r57, null);
                composer2.updateRememberedValue(mainActivityKt$MikaRoot$10$1RememberedValue);
            }
            composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$MikaRoot$10$1RememberedValue, composer2, 6);
            State stateCollectAsState15 = SnapshotStateKt.collectAsState(phoneSetupPrompt2.getNeeded(), null, composer2, 0, 1);
            boolean canGoBack2 = navStack.getCanGoBack();
            composer2.startReplaceGroup(5004770);
            zChanged6 = composer2.changed(navStack);
            objRememberedValue10 = composer2.rememberedValue();
            if (zChanged6) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$102$lambda$101(navStack);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue10);
            } else {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$102$lambda$101(navStack);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue10);
            }
            composer2.endReplaceGroup();
            BackHandlerKt.BackHandler(canGoBack2, (Function0) objRememberedValue10, composer2, 0, 0);
            composer2.startReplaceGroup(5004770);
            zChanged7 = composer2.changed(navStack);
            objRememberedValue11 = composer2.rememberedValue();
            if (zChanged7) {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$104$lambda$103(navStack);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue11);
            } else {
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$104$lambda$103(navStack);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue11);
            }
            Function0 function10 = (Function0) objRememberedValue11;
            composer2.endReplaceGroup();
            SaveableStateHolder saveableStateHolderRememberSaveableStateHolder2 = SaveableStateHolderKt.rememberSaveableStateHolder(composer2, 0);
            Route[] routeArr2 = new Route[5];
            routeArr2[0] = Route.Chat;
            routeArr2[1] = Route.Personal;
            routeArr2[c] = Route.Plans;
            routeArr2[3] = Route.Memory;
            routeArr2[4] = Route.Browser;
            boolean zContains2 = SetsKt.setOf((Object[]) routeArr2).contains(navStack.getCurrent());
            voiceCallHolderLiveCall = VoiceCallBarKt.liveCall(voiceCallControllerRememberVoiceCallController2, composer2, 0);
            if (voiceCallHolderLiveCall != null) {
                z17 = false;
            } else {
                z17 = false;
            }
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting()) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            composer2.startReplaceGroup(-1209381752);
            if (!z17) {
            }
            composer2.endReplaceGroup();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            composer2.startReplaceGroup(-1209377283);
            if (z17) {
                companionConsumeWindowInsets = WindowInsetsPaddingKt.consumeWindowInsets(Modifier.INSTANCE, WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composer2, 6));
            } else {
                companionConsumeWindowInsets = Modifier.INSTANCE;
            }
            composer2.endReplaceGroup();
            Modifier modifierThen2 = modifierFillMaxWidth$default2.then(companionConsumeWindowInsets);
            ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierThen2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer2);
            Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl2.getInserting()) {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            } else {
                composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            navStack2 = navStack;
            MainActivityKt$MikaRoot$12$2$1 mainActivityKt$MikaRoot$12$2$2 = new MainActivityKt$MikaRoot$12$2$1(navStack, zContains2, mikaApp, r3, check, function5, phoneSetupPrompt2, mutableState7, mutableState6, providerStore, onboardingState, state2, saveableStateHolderRememberSaveableStateHolder2, voiceCallControllerRememberVoiceCallController2, function10, mutableState11, mutableState9, stateCollectAsState12, stateCollectAsState11, stateCollectAsState10, memoryRuntime2, coroutineScope, stateCollectAsState15, mutableIntState, str4, zPersona, mutableState4, mutableState5, mutableState8, coroutineScope3, stateCollectAsState13, stateCollectAsState14, mutableState, mutableState10, mutableState12, mutableState13, mutableState3);
            composer3 = composer2;
            AdaptiveWindowKt.AdaptiveWindow(zContains2, ComposableLambdaKt.rememberComposableLambda(132712403, true, mainActivityKt$MikaRoot$12$2$2, composer3, 54), composer3, 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            int iMikaRoot$lambda$410 = i + MikaRoot$lambda$49(mutableIntState);
            composer3.startReplaceGroup(5004770);
            zChanged8 = composer3.changed(navStack2);
            objRememberedValue12 = composer3.rememberedValue();
            if (zChanged8) {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$110$lambda$109(navStack2, (VoiceCallGateStage) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue12);
            } else {
                objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.MikaRoot$lambda$110$lambda$109(navStack2, (VoiceCallGateStage) obj);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue12);
            }
            Function1 function11 = (Function1) objRememberedValue12;
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(5004770);
            zChanged9 = composer3.changed(navStack2);
            objRememberedValue13 = composer3.rememberedValue();
            if (zChanged9) {
                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$112$lambda$111(navStack2);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue13);
            } else {
                objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$112$lambda$111(navStack2);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue13);
            }
            Function0 function12 = (Function0) objRememberedValue13;
            composer3.endReplaceGroup();
            composer3.startReplaceGroup(5004770);
            zChanged10 = composer3.changed(navStack2);
            objRememberedValue14 = composer3.rememberedValue();
            if (zChanged10) {
                objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$114$lambda$113(navStack2);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue14);
            } else {
                objRememberedValue14 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$114$lambda$113(navStack2);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue14);
            }
            composer3.endReplaceGroup();
            VoiceCallControllerKt.VoiceCallHost(voiceCallControllerRememberVoiceCallController2, iMikaRoot$lambda$410, function11, function12, (Function0) objRememberedValue14, composer3, 0);
            Object[] objArr12 = new Object[0];
            composer3.startReplaceGroup(5004770);
            zChangedInstance2 = composer3.changedInstance(context);
            objRememberedValue15 = composer3.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$116$lambda$115(context);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue15);
            } else {
                objRememberedValue15 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.MikaRoot$lambda$116$lambda$115(context);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue15);
            }
            composer3.endReplaceGroup();
            mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr12, (Saver) null, (String) null, (Function0) objRememberedValue15, composer3, 0, 6);
            if (MikaRoot$lambda$117(mutableState2)) {
                AppLanguage appLanguageCurrent2 = AppLanguage.INSTANCE.current(context);
                composer3.startReplaceGroup(-1633490746);
                zChanged11 = composer3.changed(mutableState2) | composer3.changedInstance(context);
                objRememberedValue16 = composer3.rememberedValue();
                if (zChanged11) {
                    objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$120$lambda$119(context, mutableState2, (AppLanguage) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue16);
                } else {
                    objRememberedValue16 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.MikaRoot$lambda$120$lambda$119(context, mutableState2, (AppLanguage) obj);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue16);
                }
                Function1 function13 = (Function1) objRememberedValue16;
                composer3.endReplaceGroup();
                composer3.startReplaceGroup(-1633490746);
                zChanged12 = composer3.changed(mutableState2) | composer3.changedInstance(context);
                objRememberedValue17 = composer3.rememberedValue();
                if (zChanged12) {
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$122$lambda$121(context, mutableState2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue17);
                } else {
                    objRememberedValue17 = new Function0() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.MikaRoot$lambda$122$lambda$121(context, mutableState2);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue17);
                }
                composer3.endReplaceGroup();
                LanguagePromptDialogKt.LanguagePromptDialog(appLanguageCurrent2, function13, (Function0) objRememberedValue17, composer3, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.MikaRoot$lambda$123(providerStore, systemStatusMonitor, function1, str, function0, z, str2, function2, i, sharedDraftRequest, function3, z2, function4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$1(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$5$lambda$4() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$9$lambda$8() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$13$lambda$12() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MikaRoot$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$17$lambda$16() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OnboardingStep MikaRoot$lambda$18(MutableState<OnboardingStep> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$21$lambda$20() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$25$lambda$24(NavStack navStack, Function1 function1, MutableState mutableState, MutableState mutableState2, Fix fix) {
        Intrinsics.checkNotNullParameter(fix, "fix");
        int i = WhenMappings.$EnumSwitchMapping$0[fix.ordinal()];
        if (i == 1) {
            navStack.push(Route.Models);
        } else if (i == 2 || i == 3) {
            MikaRoot$lambda$15(mutableState, fix == Fix.RepairPhoneHelper);
            navStack.push(Route.PhoneSetup);
        } else if (i == 4) {
            MikaRoot$lambda$23(mutableState2, true);
            navStack.push(Route.Settings);
        } else {
            function1.invoke(fix);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$27$lambda$26() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$28(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$31$lambda$30() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$35$lambda$34() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer MikaRoot$lambda$36(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$39$lambda$38() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$40(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$43$lambda$42() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$44(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MikaRoot$lambda$49(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$53$lambda$52(MutableStateFlow mutableStateFlow) {
        mutableStateFlow.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$55$lambda$54(MutableStateFlow mutableStateFlow) {
        mutableStateFlow.setValue(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallVoiceProfile MikaRoot$lambda$72$lambda$56(MikaApp mikaApp) {
        return CallVoiceOpsKt.activeVoiceProfile(mikaApp.getCalls());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VolcRealtimeCredentials MikaRoot$lambda$72$lambda$57(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return mikaApp.getCalls().getVoiceProfiles().credentials(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$72$lambda$58(MikaApp mikaApp) {
        return mikaApp.getChat().getUi().getValue().getConversationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$72$lambda$59(MikaApp mikaApp) {
        return mikaApp.getChat().claimConversation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$72$lambda$60(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConversationStore.INSTANCE.shared(context).deskParent(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List MikaRoot$lambda$72$lambda$61(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConversationStore.INSTANCE.shared(context).turns(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$72$lambda$62(Context context, VoiceCallSession it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return VoiceCallService.INSTANCE.attach(context, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$72$lambda$64(MikaApp mikaApp, NavStack navStack, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        mikaApp.getChat().openConversation(id);
        navStack.reset();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$72$lambda$65(NavStack navStack, MutableState mutableState, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        mutableState.setValue(id);
        navStack.push(Route.Run);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Flow MikaRoot$lambda$72$lambda$66(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConversationStore.INSTANCE.shared(context).observeCalls(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$72$lambda$67(MikaApp mikaApp, NavStack navStack, String id, String callId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callId, "callId");
        mikaApp.getChat().openConversationAt(id, new ChatTarget.Call(callId));
        navStack.reset();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String MikaRoot$lambda$72$lambda$69(MikaApp mikaApp, String id) {
        Object next;
        StateFlow<String> runId;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = mikaApp.getTaskState().getRuns().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), id));
        TaskRun taskRun = (TaskRun) next;
        if (taskRun == null || (runId = taskRun.getRunId()) == null) {
            return null;
        }
        return runId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow MikaRoot$lambda$72$lambda$71(MikaApp mikaApp, String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = mikaApp.getTaskState().getRuns().getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), id));
        TaskRun taskRun = (TaskRun) next;
        if (taskRun != null) {
            return taskRun.getFrames();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object MikaRoot$openSelfFile(Context context, SelfFileRequest selfFileRequest, Continuation<? super Unit> continuation) {
        MainActivityKt$MikaRoot$openSelfFile$1 mainActivityKt$MikaRoot$openSelfFile$1;
        if (continuation instanceof MainActivityKt$MikaRoot$openSelfFile$1) {
            mainActivityKt$MikaRoot$openSelfFile$1 = (MainActivityKt$MikaRoot$openSelfFile$1) continuation;
            if ((mainActivityKt$MikaRoot$openSelfFile$1.label & Integer.MIN_VALUE) != 0) {
                mainActivityKt$MikaRoot$openSelfFile$1.label -= Integer.MIN_VALUE;
            } else {
                mainActivityKt$MikaRoot$openSelfFile$1 = new MainActivityKt$MikaRoot$openSelfFile$1(continuation);
            }
        } else {
            mainActivityKt$MikaRoot$openSelfFile$1 = new MainActivityKt$MikaRoot$openSelfFile$1(continuation);
        }
        Object objOpenSent = mainActivityKt$MikaRoot$openSelfFile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = mainActivityKt$MikaRoot$openSelfFile$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOpenSent);
            AttachFiles attachFiles = AttachFiles.INSTANCE;
            String conversationId = selfFileRequest.getConversationId();
            String path = selfFileRequest.getPath();
            mainActivityKt$MikaRoot$openSelfFile$1.L$0 = context;
            mainActivityKt$MikaRoot$openSelfFile$1.label = 1;
            objOpenSent = attachFiles.openSent(context, conversationId, path, mainActivityKt$MikaRoot$openSelfFile$1);
            if (objOpenSent == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = (Context) mainActivityKt$MikaRoot$openSelfFile$1.L$0;
            ResultKt.throwOnFailure(objOpenSent);
        }
        if (!((Boolean) objOpenSent).booleanValue()) {
            Toast.makeText(context, R.string.self_file_failed, 0).show();
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void MikaRoot$openSelfUrl$default(NavStack navStack, Context context, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = true;
        }
        MikaRoot$openSelfUrl(navStack, context, str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$openSelfUrl(NavStack navStack, Context context, String str, boolean z, boolean z2) {
        navStack.push(Route.Browser);
        UserBrowser userBrowserOf = UserBrowser.INSTANCE.of(context);
        if ((z ? userBrowserOf.openInNewTab(str, z2) : userBrowserOf.open(str)) != null) {
            Toast.makeText(context, R.string.self_browser_failed, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$openSelfLogin(NavStack navStack, Context context, String str) {
        navStack.push(Route.Browser);
        if (UserBrowser.INSTANCE.of(context).openFavorite(new FavoriteSite(str, false)) != null) {
            Toast.makeText(context, R.string.self_browser_failed, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$84(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$lambda$85(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult MikaRoot$lambda$89$lambda$88(final MutableState mutableState, final NavStack navStack, final Context context, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Function1<? super String, Boolean> function1 = new Function1() { // from class: com.wangzan101.mika.ui.MainActivityKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MainActivityKt.MikaRoot$lambda$89$lambda$88$lambda$86(mutableState, navStack, context, (String) obj));
            }
        };
        InAppLinks.INSTANCE.setOpen(function1);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.ui.MainActivityKt$MikaRoot$lambda$89$lambda$88$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if (InAppLinks.INSTANCE.getOpen() == function1) {
                    InAppLinks.INSTANCE.setOpen(null);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$89$lambda$88$lambda$86(MutableState mutableState, NavStack navStack, Context context, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MikaRoot$lambda$85(mutableState, true);
        MikaRoot$openSelfUrl$default(navStack, context, url, true, false, 16, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Onboarding.Inputs MikaRoot$onboardingInputs(ProviderStore providerStore, OnboardingState onboardingState, PhoneSetupPrompt phoneSetupPrompt, State<SystemStatus> state) {
        return new Onboarding.Inputs(providerStore.getRoles().getValue().getHasMain(), onboardingState.modelSetupDone(), !Intrinsics.areEqual(MikaRoot$lambda$46(state).getBuiltinShell(), BuiltinShellStatus.Running.INSTANCE) && MikaRoot$lambda$46(state).getSdkInt() >= 31, phoneSetupPrompt.guideSeen());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MikaRoot$goOnboarding(NavStack navStack, MutableState<OnboardingStep> mutableState, MutableState<Boolean> mutableState2, OnboardingStep onboardingStep) {
        mutableState.setValue(onboardingStep);
        int i = onboardingStep == null ? -1 : WhenMappings.$EnumSwitchMapping$1[onboardingStep.ordinal()];
        if (i == -1) {
            navStack.reset();
            return;
        }
        if (i == 1) {
            navStack.show(Route.Welcome);
            return;
        }
        if (i == 2) {
            navStack.show(Route.ModelSetup);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            MikaRoot$lambda$15(mutableState2, false);
            navStack.show(Route.PhoneSetup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$102$lambda$101(NavStack navStack) {
        navStack.back();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$104$lambda$103(NavStack navStack) {
        navStack.back();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$108$lambda$106$lambda$105(NavStack navStack) {
        navStack.bringToTop(Route.VoiceCall);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$112$lambda$111(NavStack navStack) {
        navStack.bringToTop(Route.VoiceCall);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$114$lambda$113(NavStack navStack) {
        navStack.leave(Route.VoiceCall);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$110$lambda$109(NavStack navStack, VoiceCallGateStage gate) {
        Intrinsics.checkNotNullParameter(gate, "gate");
        navStack.push(gate == VoiceCallGateStage.NeedListenSpeak ? Route.CallMode : Route.Calls);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState MikaRoot$lambda$116$lambda$115(Context context) {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(!AppLanguage.INSTANCE.hasPrompted(context)), null, 2, null);
    }

    private static final boolean MikaRoot$lambda$117(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MikaRoot$lambda$118(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$120$lambda$119(Context context, MutableState mutableState, AppLanguage lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        MikaRoot$lambda$118(mutableState, false);
        AppLanguage.INSTANCE.markPrompted(context);
        AppLanguage.INSTANCE.set(context, lang);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MikaRoot$lambda$122$lambda$121(Context context, MutableState mutableState) {
        MikaRoot$lambda$118(mutableState, false);
        AppLanguage.INSTANCE.markPrompted(context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route route(SelfScreen selfScreen) {
        switch (WhenMappings.$EnumSwitchMapping$2[selfScreen.ordinal()]) {
            case 1:
                return Route.Chat;
            case 2:
                return Route.Settings;
            case 3:
                return Route.Memory;
            case 4:
                return Route.Plans;
            case 5:
                return Route.Browser;
            case 6:
                return Route.Models;
            case 7:
                return Route.Usage;
            case 8:
                return Route.Screens;
            case 9:
                return Route.About;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SystemStatus MikaRoot$lambda$46(State<SystemStatus> state) {
        return state.getValue();
    }

    private static final RoleChoices MikaRoot$lambda$47(State<RoleChoices> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateState MikaRoot$lambda$73(State<UpdateState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$74(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReleaseInfo MikaRoot$lambda$75(State<ReleaseInfo> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean MikaRoot$lambda$76(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<UpdateMirror> MikaRoot$lambda$77(State<? extends List<UpdateMirror>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfUiRequest MikaRoot$lambda$90(State<SelfUiRequest> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemoryOpen MikaRoot$lambda$95(State<MemoryOpen> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneSetupPrompt.Need MikaRoot$lambda$100(State<PhoneSetupPrompt.Need> state) {
        return state.getValue();
    }
}
