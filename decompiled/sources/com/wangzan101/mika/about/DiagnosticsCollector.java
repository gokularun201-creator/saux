package com.wangzan101.mika.about;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreenKt;
import com.wangzan101.mika.cap.phone.a11y.AppCopyReader;
import com.wangzan101.mika.cap.phone.setup.DeveloperSettings;
import com.wangzan101.mika.cap.phone.setup.PairingChannel;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.cap.phone.shell.adb.AndroidAdb;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.device.adb.AdbIdentitySource;
import com.wangzan101.mika.core.device.adb.ConnectCandidates;
import com.wangzan101.mika.core.device.shell.PermissionCommands;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.RestoreOutcome;
import com.wangzan101.mika.core.device.shell.SetupInputs;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.proactive.LearnBuffer;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderAccountsKt;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.SystemStatus;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.AppsAfterTaskEnd;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.RecognizerService;
import com.wangzan101.mika.voice.ServiceMic;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechServiceMic;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.SystemCapability;
import com.wangzan101.mika.voice.SystemSpeech;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DiagnosticsCollector.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0002\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsCollector;", "", "<init>", "()V", "RECENT_RUNS", "", "collect", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "setup", "Lcom/wangzan101/mika/core/device/shell/SetupInputs;", "appCopies", "", KnowledgeIndex.APP, "Lcom/wangzan101/mika/MikaApp;", "phone", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "installer", "language", SandboxGroupKt.SANDBOX, "s", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "channel", "id", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Integer;", "adbKey", "wifi", "", "(Landroid/content/Context;)Ljava/lang/Boolean;", "models", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Models;", "speech", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Speech;", "runs", "", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Run;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticsCollector {
    public static final int $stable = 0;
    public static final DiagnosticsCollector INSTANCE = new DiagnosticsCollector();
    private static final int RECENT_RUNS = 3;

    /* JADX INFO: compiled from: DiagnosticsCollector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ServiceMic.values().length];
            try {
                iArr[ServiceMic.Granted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ServiceMic.Missing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ServiceMic.NotRequested.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ServiceMic.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DiagnosticsCollector() {
    }

    public static /* synthetic */ DiagnosticsSnapshot collect$default(DiagnosticsCollector diagnosticsCollector, Context context, SystemStatus systemStatus, SetupInputs setupInputs, int i, Object obj) {
        if ((i & 4) != 0) {
            setupInputs = null;
        }
        return diagnosticsCollector.collect(context, systemStatus, setupInputs);
    }

    public final DiagnosticsSnapshot collect(Context context, SystemStatus status, SetupInputs setup) {
        SetupInputs setupInputs;
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        MikaApp mikaApp = (MikaApp) applicationContext;
        MikaApp mikaApp2 = mikaApp;
        PhoneServices phoneServicesOf = PhoneServices.INSTANCE.of(mikaApp2);
        if (setup == null) {
            setupInputs = DiagnosticsCollectorKt.setupInputs(status, phoneServicesOf.getShellControl().getPairingDiscovery().getValue(), phoneServicesOf.getPairing().getRepairing().getValue().booleanValue(), (124 & 4) != 0 ? false : false, (124 & 8) != 0 ? SetsKt.emptySet() : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? 0L : 0L, (124 & 64) != 0 ? false : false);
        } else {
            setupInputs = setup;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        DiagnosticsSnapshot.App app = new DiagnosticsSnapshot.App(BuildConfig.VERSION_NAME, BuildConfig.GIT_HASH, installer(mikaApp2), language(mikaApp2));
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        int i = Build.VERSION.SDK_INT;
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        DiagnosticsSnapshot.Device device = new DiagnosticsSnapshot.Device(MANUFACTURER, MODEL, RELEASE, i, ArraysKt.toList(SUPPORTED_ABIS), sandbox(SandboxState.INSTANCE.get(mikaApp2).getStatus().getValue()));
        AccessibilityState accessibility = status.getAccessibility();
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            String string = Settings.Global.getString(mikaApp.getContentResolver(), DeveloperSettings.ADB_WIFI_ENABLED);
            objM9749constructorimpl = Result.m9749constructorimpl(string != null ? Boolean.valueOf(Intrinsics.areEqual(string, "1")) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Boolean bool = (Boolean) objM9749constructorimpl;
        ConnectCandidates lastConnectCandidates = phoneServicesOf.getShellManager().getLastConnectCandidates();
        List<String> ids = PairingChannel.INSTANCE.getIDS();
        ArrayList arrayList = new ArrayList();
        for (String str : ids) {
            Integer numChannel = INSTANCE.channel(mikaApp2, str);
            Pair pair = numChannel != null ? TuplesKt.to(str, Integer.valueOf(numChannel.intValue())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        DiagnosticsSnapshot.Phone phone = new DiagnosticsSnapshot.Phone(accessibility, bool, lastConnectCandidates, MapsKt.toMap(arrayList), channel(mikaApp2, TaskService.CHANNEL_ATTENTION), wifi(mikaApp2), phoneServicesOf.getShellManager().getEngine().getLastError(), appCopies(mikaApp, phoneServicesOf), adbKey(mikaApp2), AppsAfterTaskEnd.INSTANCE.getLastLine(), phoneServicesOf.getShellManager().getLastHelperLaunchStage(), phoneServicesOf.getHub().getLastHandoffRejection());
        RecoveryConsent value = phoneServicesOf.getRecoverySettings().getConsent().getValue();
        boolean z = mikaApp.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(((PowerManager) mikaApp.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(mikaApp.getPackageName())));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        Boolean bool2 = (Boolean) objM9749constructorimpl2;
        RestoreOutcome value2 = phoneServicesOf.getRecoverySettings().getLastRestore().getValue();
        DiagnosticsSnapshot.Recovery recovery = new DiagnosticsSnapshot.Recovery(value, z, bool2, value2 != null ? value2.name() : null, phoneServicesOf.getHub().getRestores().getValue(), phoneServicesOf.getRecoverySettings().getLastA11yLoss().getValue());
        DiagnosticsSnapshot.Models models = models(mikaApp);
        List<DiagnosticsSnapshot.Run> listRuns = runs(mikaApp);
        UpdateState value3 = mikaApp.getUpdates().getState().getValue();
        String strName = value3.getStatus().name();
        ReleaseInfo latest = value3.getLatest();
        String version = latest != null ? latest.getVersion() : null;
        ReleaseInfo update = value3.getUpdate();
        return new DiagnosticsSnapshot(jCurrentTimeMillis, app, device, setupInputs, phone, recovery, models, listRuns, new DiagnosticsSnapshot.Update(strName, version, update != null ? update.getVersion() : null), speech(mikaApp));
    }

    private final String appCopies(MikaApp app, PhoneServices phone) {
        Object objM9749constructorimpl;
        Bundle bundleAppCopyUsers;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            IMikaShell value = phone.getHub().getShell().getValue();
            if (value != null && (bundleAppCopyUsers = value.appCopyUsers()) != null && (string = bundleAppCopyUsers.getString(ShellService.KEY_COPY_SUMMARY)) != null) {
                AppCopyReader appCopyReader = AppCopyReader.INSTANCE;
                PackageManager packageManager = app.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                String packageName = app.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                List<AppCopy> list = appCopyReader.read(value, AndroidScreenKt.launchableApps(packageManager, packageName));
                objM9749constructorimpl = Result.m9749constructorimpl(string + "; " + (list != null ? Integer.valueOf(list.size()) : "?") + " app copies");
                return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final String installer(Context context) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            objM9749constructorimpl = Result.m9749constructorimpl(context.getPackageManager().getInstallSourceInfo(context.getPackageName()).getInstallingPackageName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (String) objM9749constructorimpl;
    }

    private final String language(Context context) {
        String languageTag;
        Locale locale;
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (locales.isEmpty()) {
            locales = null;
        }
        if (locales == null || (locale = locales.get(0)) == null || (languageTag = locale.toLanguageTag()) == null) {
            languageTag = "?";
        }
        return AppLanguage.INSTANCE.current(context).name() + " (" + languageTag + ")";
    }

    private final String sandbox(SandboxStatus s) {
        if (s instanceof SandboxStatus.Unsupported) {
            return "Unsupported: " + ((SandboxStatus.Unsupported) s).getReason();
        }
        if (s instanceof SandboxStatus.Installing) {
            return "Installing " + ((SandboxStatus.Installing) s).getPercent() + "%";
        }
        if (s instanceof SandboxStatus.Ready) {
            return "Ready";
        }
        if (s instanceof SandboxStatus.Broken) {
            return "Broken: " + ((SandboxStatus.Broken) s).getReason();
        }
        if (Intrinsics.areEqual(s, SandboxStatus.NotInstalled.INSTANCE)) {
            return "NotInstalled";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Integer channel(Context context, String id) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            NotificationChannel notificationChannel = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationChannel(id);
            objM9749constructorimpl = Result.m9749constructorimpl(notificationChannel != null ? Integer.valueOf(notificationChannel.getImportance()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final String adbKey(Context context) {
        Object objM9749constructorimpl;
        String str;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            AdbIdentitySource adbIdentitySourceIdentities = AndroidAdb.INSTANCE.identities(context);
            String strName = adbIdentitySourceIdentities.getState().name();
            String problem = adbIdentitySourceIdentities.getProblem();
            if (problem == null || (str = " (" + problem + ")") == null) {
                str = "";
            }
            objM9749constructorimpl = Result.m9749constructorimpl(strName + str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (String) objM9749constructorimpl;
    }

    private final Boolean wifi(Context context) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            Network[] allNetworks = connectivityManager.getAllNetworks();
            Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
            boolean z = false;
            for (Network network : allNetworks) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    z = true;
                    break;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (Boolean) objM9749constructorimpl;
    }

    private final DiagnosticsSnapshot.Models models(MikaApp app) {
        ProviderStore providers = app.getProviders();
        Provider providerChatGptProvider = ProviderAccountsKt.chatGptProvider(providers);
        List<Provider> value = providers.getProviders().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (Provider provider : value) {
            String strName = provider.getKind().name();
            String baseUrl = provider.getBaseUrl();
            List<ListedModel> models = provider.getModels();
            arrayList.add(new DiagnosticsSnapshot.Provider(strName, baseUrl, models != null ? Integer.valueOf(models.size()) : null));
        }
        return new DiagnosticsSnapshot.Models(arrayList, models$role(providers, ModelRole.Main), models$role(providers, ModelRole.Vision), models$role(providers, ModelRole.Light), providerChatGptProvider != null && ProviderKeysKt.hasKey(providers, providerChatGptProvider.getId()), app.getChatGptSignIn().getLastFailure(), app.getChatGptSignIn().getLastAccountFailure());
    }

    private static final DiagnosticsSnapshot.RoleModel models$role(ProviderStore providerStore, ModelRole modelRole) {
        ProviderConfig providerConfigConfigFor = ProviderModelFactoryKt.configFor(providerStore, modelRole);
        if (providerConfigConfigFor != null) {
            return new DiagnosticsSnapshot.RoleModel(providerConfigConfigFor.getModel(), providerConfigConfigFor.getBaseUrl());
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0133  */
    private final DiagnosticsSnapshot.Speech speech(MikaApp app) {
        Object objM9749constructorimpl;
        Object next;
        String str;
        String str2;
        String str3;
        String str4;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            SpeechSettings speech = app.getSpeech();
            SystemCapability systemCapabilityCapability = SystemSpeech.INSTANCE.capability(app, speech.getSystemSilent().getValue().booleanValue());
            SpeechChoice value = speech.getChoice().getValue();
            if (Intrinsics.areEqual(value, SpeechChoice.Auto.INSTANCE)) {
                str2 = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
            } else if (Intrinsics.areEqual(value, SpeechChoice.System.INSTANCE)) {
                str2 = "system";
            } else if (Intrinsics.areEqual(value, SpeechChoice.Off.INSTANCE)) {
                str2 = "off";
            } else if (value instanceof SpeechChoice.Doubao) {
                str2 = "doubao-asr-2.0 / " + ((SpeechChoice.Doubao) value).getResourceId();
            } else if (value instanceof SpeechChoice.FunAsr) {
                str2 = "funasr-ws @ " + Diagnostics.INSTANCE.host(((SpeechChoice.FunAsr) value).getUrl());
            } else if (value instanceof SpeechChoice.Bailian) {
                str2 = "bailian-asr / " + ((SpeechChoice.Bailian) value).getModel() + LearnBuffer.LINE_BREAK + ((SpeechChoice.Bailian) value).getRegion().name() + (((SpeechChoice.Bailian) value).getWorkspace().length() > 0 ? " / workspace" : "");
            } else {
                if (!(value instanceof SpeechChoice.Provider)) {
                    throw new NoWhenBranchMatchedException();
                }
                String model = ((SpeechChoice.Provider) value).getModel();
                Iterator<T> it = app.getProviders().getProviders().getValue().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((Provider) next).getId(), ((SpeechChoice.Provider) value).getProviderId()));
                Provider provider = (Provider) next;
                if (provider != null) {
                    str = " @ " + Diagnostics.INSTANCE.host(provider.getBaseUrl());
                    if (str == null) {
                        str = " (provider removed)";
                    }
                } else {
                    str = " (provider removed)";
                }
                str2 = model + str;
            }
            String str5 = str2;
            boolean available = systemCapabilityCapability.getAvailable();
            boolean onDevice = systemCapabilityCapability.getOnDevice();
            boolean zBooleanValue = speech.getSystemSilent().getValue().booleanValue();
            String systemService = speech.getSystemService();
            List<RecognizerService> listServices = SystemSpeech.INSTANCE.services(app);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listServices, 10));
            for (RecognizerService recognizerService : listServices) {
                int i = WhenMappings.$EnumSwitchMapping$0[SpeechServiceMic.INSTANCE.state(app, StringsKt.substringBefore$default(recognizerService.getComponent(), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)).ordinal()];
                if (i == 1) {
                    str3 = "granted";
                } else if (i == 2) {
                    str3 = "NOT granted";
                } else if (i == 3) {
                    str3 = "not requested";
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str3 = EnvironmentCompat.MEDIA_UNKNOWN;
                }
                String component = recognizerService.getComponent();
                String str6 = recognizerService.getOpen() ? "" : " (not exported)";
                String permission = recognizerService.getPermission();
                if (permission == null || (str4 = " needs " + permission) == null) {
                    str4 = "";
                }
                arrayList.add(component + str6 + str4 + ", its own mic permission: " + str3);
            }
            ArrayList arrayList2 = arrayList;
            ComponentName componentNameDefaultService = SpeechServiceMic.INSTANCE.defaultService(app);
            objM9749constructorimpl = Result.m9749constructorimpl(new DiagnosticsSnapshot.Speech(str5, available, onDevice, zBooleanValue, systemService, arrayList2, componentNameDefaultService != null ? componentNameDefaultService.flattenToShortString() : null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (DiagnosticsSnapshot.Speech) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final List<DiagnosticsSnapshot.Run> runs(MikaApp app) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DiagnosticsCollector diagnosticsCollector = this;
            RunStore runStore = new RunStore(app, 0, 2, null);
            List<RunSummary> listTake = CollectionsKt.take(runStore.list(), 6);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTake, 10)), 16));
            for (RunSummary runSummary : listTake) {
                Pair pair = TuplesKt.to(runSummary.getId(), runSummary.getModel());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            List<RunMetrics> listReversed = CollectionsKt.reversed(runStore.getMetrics().recent(3));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listReversed, 10));
            for (RunMetrics runMetrics : listReversed) {
                arrayList.add(new DiagnosticsSnapshot.Run(runMetrics.getStartedAtMs(), runMetrics.getOutcome(), runMetrics.getFailKind(), runMetrics.getJudged(), runMetrics.getSteps(), (String) linkedHashMap.get(runMetrics.getRunId())));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }
}
