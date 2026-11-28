package com.wangzan101.mika.about;

import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.cap.web.BlobChunks;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.device.adb.ConnectCandidates;
import com.wangzan101.mika.core.device.shell.A11yLossRecord;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.HelperRestart;
import com.wangzan101.mika.core.device.shell.HelperRestoreReport;
import com.wangzan101.mika.core.device.shell.PairingChannelHealth;
import com.wangzan101.mika.core.device.shell.PairingDiscovery;
import com.wangzan101.mika.core.device.shell.PairingNotifyIssue;
import com.wangzan101.mika.core.device.shell.PhoneSetupFlow;
import com.wangzan101.mika.core.device.shell.RecoveryCapability;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.SetupInputs;
import com.wangzan101.mika.core.device.shell.SetupPhase;
import com.wangzan101.mika.core.device.shell.SetupStep;
import com.wangzan101.mika.core.device.shell.SetupSuspect;
import com.wangzan101.mika.core.device.shell.SetupView;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.selfcheck.DeviceFacts;
import com.wangzan101.mika.plugin.PluginManifest;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.ChatGptSignInFailureRecord;
import com.wangzan101.mika.settings.ProviderStore;
import java.net.URI;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Diagnostics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\n*\u00060\u000bj\u0002`\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0018\u0010\r\u001a\u00020\n*\u00060\u000bj\u0002`\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J \u0010\u000f\u001a\u00020\n*\u00060\u000bj\u0002`\f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0002J\u0017\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0002\u0010'J\u000e\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020*J\u000e\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/wangzan101/mika/about/Diagnostics;", "", "<init>", "()V", "HEADER", "", "render", "s", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot;", "phone", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "section", "name", "line", "key", "value", "step", "Lcom/wangzan101/mika/core/device/shell/SetupStep;", "shell", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", PluginManifest.KIND_CAPABILITY, "c", "Lcom/wangzan101/mika/core/device/shell/RecoveryCapability;", "consent", "r", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", InterfacesKt.DESCRIBED_ROLE, "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;", "host", ImagesContract.URL, "onOff", "b", "", BooleanUtils.YES, "importance", "i", "", "(Ljava/lang/Integer;)Ljava/lang/String;", "ago", "ms", "", "MAX_ERROR", "IP", "Lkotlin/text/Regex;", "IPV6", "PORT", "EMAIL", "SECRET_PAIR", "sanitize", "text", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Diagnostics {
    public static final String HEADER = "Mika 诊断信息 / Mika diagnostics";
    private static final int MAX_ERROR = 200;
    public static final Diagnostics INSTANCE = new Diagnostics();
    private static final Regex IP = new Regex("\\b\\d{1,3}(\\.\\d{1,3}){3}\\b(:\\d{1,5})?");
    private static final Regex IPV6 = new Regex("\\[?(?:\\b(?:[0-9A-Fa-f]{1,4}:){4,7}[0-9A-Fa-f]{1,4}\\b|[0-9A-Fa-f]{0,4}::[0-9A-Fa-f:]*[0-9A-Fa-f])(?:%\\w+)?\\]?(:\\d{1,5})?");
    private static final Regex PORT = new Regex("(?i)\\bport\\s*[=:]?\\s*\\d{2,5}\\b");
    private static final Regex EMAIL = new Regex("[A-Za-z0-9._%+\\-]+@[A-Za-z0-9.\\-]+\\.[A-Za-z]{2,}");
    private static final Regex SECRET_PAIR = new Regex("(?i)\\b(api[_-]?key|key|token|secret|password|passwd|authorization|cookie)\\b(\\s*[=:]\\s*)\\S+");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[HelperRestart.values().length];
            try {
                iArr[HelperRestart.Wireless.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HelperRestart.UsbCommand.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HelperRestart.Shizuku.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HelperRestart.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AccessibilityState.values().length];
            try {
                iArr2[AccessibilityState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AccessibilityState.EnabledNotRunning.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AccessibilityState.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[RecoveryCapability.values().length];
            try {
                iArr3[RecoveryCapability.Accessibility.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[RecoveryCapability.BatteryWhitelist.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[RecoveryCapability.RestoreAfterReboot.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[RecoveryCapability.AutoWirelessDebugging.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private Diagnostics() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:176:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x0294  */
    /* JADX WARN: Code duplicated, block: B:66:0x030a  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:99:0x03e6  */
    public final String render(DiagnosticsSnapshot s) {
        String str;
        String str2;
        String strRole;
        String strRole2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String detail;
        String str11;
        String strRole3;
        String str12;
        Intrinsics.checkNotNullParameter(s, "s");
        StringBuilder sb = new StringBuilder();
        sb.append("Mika 诊断信息 / Mika diagnostics\n");
        sb.append("generated: " + Instant.ofEpochMilli(s.getGeneratedAtMs()).truncatedTo(ChronoUnit.MINUTES)).append('\n');
        Diagnostics diagnostics = INSTANCE;
        diagnostics.section(sb, "App");
        diagnostics.line(sb, "version", s.getApp().getVersionName() + " (build " + s.getApp().getBuild() + ")");
        String installer = s.getApp().getInstaller();
        String str13 = EnvironmentCompat.MEDIA_UNKNOWN;
        if (installer == null) {
            installer = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        diagnostics.line(sb, "installer", installer);
        diagnostics.line(sb, "language", s.getApp().getLanguage());
        diagnostics.section(sb, "Device");
        DiagnosticsSnapshot.Device device = s.getDevice();
        diagnostics.line(sb, ProviderStore.USE_MODEL, StringsKt.startsWith(device.getModel(), device.getManufacturer(), true) ? device.getModel() : device.getManufacturer() + StringUtils.SPACE + device.getModel());
        diagnostics.line(sb, SystemPickers.SYSTEM_PACKAGE, device.getAndroidRelease() + " (SDK " + device.getSdk() + ")");
        String strJoinToString$default = CollectionsKt.joinToString$default(device.getAbis(), ", ", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() != 0) {
            str13 = strJoinToString$default;
        }
        diagnostics.line(sb, "abi", str13);
        diagnostics.line(sb, "arm64 sandbox", (device.getAbis().contains(DeviceFacts.ARM64) ? new StringBuilder("supported (") : new StringBuilder("not supported (")).append(device.getSandbox()).append(")").toString());
        diagnostics.section(sb, "Phone control");
        diagnostics.phone(sb, s);
        diagnostics.section(sb, "Recovery");
        DiagnosticsSnapshot.Recovery recovery = s.getRecovery();
        for (RecoveryCapability recoveryCapability : RecoveryCapability.getEntries()) {
            Diagnostics diagnostics2 = INSTANCE;
            diagnostics2.line(sb, diagnostics2.capability(recoveryCapability), diagnostics2.consent(recovery.getConsent(), recoveryCapability));
        }
        Diagnostics diagnostics3 = INSTANCE;
        diagnostics3.line(sb, "write secure settings", recovery.getWriteSecureSettings() ? "granted" : "not granted");
        Boolean ignoringBatteryOptimizations = recovery.getIgnoringBatteryOptimizations();
        if (Intrinsics.areEqual((Object) ignoringBatteryOptimizations, (Object) true)) {
            str = "unrestricted";
        } else if (Intrinsics.areEqual((Object) ignoringBatteryOptimizations, (Object) false)) {
            str = "restricted";
        } else {
            if (ignoringBatteryOptimizations != null) {
                throw new NoWhenBranchMatchedException();
            }
            str = BlobChunks.UNREADABLE;
        }
        diagnostics3.line(sb, "battery optimization", str);
        String lastRestore = recovery.getLastRestore();
        String str14 = ProviderStore.USE_NONE;
        if (lastRestore == null) {
            lastRestore = ProviderStore.USE_NONE;
        }
        diagnostics3.line(sb, "last reboot restore", lastRestore);
        HelperRestoreReport helperRestores = recovery.getHelperRestores();
        String str15 = "never";
        if (helperRestores != null) {
            String str16 = (helperRestores.getLastRestoredAtMs() > 0 ? diagnostics3.ago(s.getGeneratedAtMs() - helperRestores.getLastRestoredAtMs()) + ", " + helperRestores.getRecent() + " recently" : "never") + (helperRestores.getGaveUpAtMs() > 0 ? ", backed off " + diagnostics3.ago(s.getGeneratedAtMs() - helperRestores.getGaveUpAtMs()) : "");
            if (str16 != null) {
                str15 = str16;
            }
        }
        diagnostics3.line(sb, "restored by helper", str15);
        A11yLossRecord lastA11yLoss = recovery.getLastA11yLoss();
        if (lastA11yLoss != null) {
            String lowerCase = lastA11yLoss.getLoss().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str2 = lowerCase + StringUtils.SPACE + diagnostics3.ago(s.getGeneratedAtMs() - lastA11yLoss.getAtMs());
            if (str2 == null) {
                str2 = "ok";
            }
        } else {
            str2 = "ok";
        }
        diagnostics3.line(sb, "accessibility on start", str2);
        diagnostics3.section(sb, "Models");
        DiagnosticsSnapshot.Models models = s.getModels();
        diagnostics3.line(sb, "providers", models.getProviders().isEmpty() ? ProviderStore.USE_NONE : String.valueOf(models.getProviders().size()));
        for (DiagnosticsSnapshot.Provider provider : models.getProviders()) {
            String kind = provider.getKind();
            String strHost = INSTANCE.host(provider.getBaseUrl());
            Integer listedModels = provider.getListedModels();
            if (listedModels != null) {
                str12 = " (" + listedModels.intValue() + " models listed)";
                if (str12 == null) {
                    str12 = "";
                }
            } else {
                str12 = "";
            }
            sb.append("- " + kind + StringUtils.SPACE + strHost + str12).append('\n');
        }
        Diagnostics diagnostics4 = INSTANCE;
        DiagnosticsSnapshot.RoleModel main = models.getMain();
        if (main == null || (strRole = diagnostics4.role(main)) == null) {
            strRole = "not set";
        }
        diagnostics4.line(sb, "main", strRole);
        DiagnosticsSnapshot.RoleModel vision = models.getVision();
        String str17 = "off";
        if (vision == null || (strRole2 = diagnostics4.role(vision)) == null) {
            strRole2 = "off";
        }
        diagnostics4.line(sb, "vision", strRole2);
        DiagnosticsSnapshot.RoleModel light = models.getLight();
        if (light != null && (strRole3 = diagnostics4.role(light)) != null) {
            str17 = strRole3;
        }
        diagnostics4.line(sb, ModelCaller.ROLE_LIGHT, str17);
        diagnostics4.line(sb, "ChatGPT sign-in", diagnostics4.yes(models.getChatGptSignedIn()));
        ChatGptSignInFailureRecord chatGptLastFailure = models.getChatGptLastFailure();
        if (chatGptLastFailure != null) {
            String strAgo = diagnostics4.ago(s.getGeneratedAtMs() - chatGptLastFailure.getAtMs());
            String kind2 = chatGptLastFailure.getKind();
            String code = chatGptLastFailure.getCode();
            if (code != null) {
                str3 = "";
                str4 = " (code ";
                str10 = str4 + code + ")";
                if (str10 == null) {
                }
                detail = chatGptLastFailure.getDetail();
                if (StringsKt.isBlank(detail)) {
                    detail = null;
                }
                if (detail != null) {
                    str11 = " — " + StringsKt.take(detail, 200);
                } else {
                    str11 = null;
                }
                if (str11 == null) {
                    str11 = str3;
                }
                diagnostics4.line(sb, "ChatGPT last sign-in failure", strAgo + ": " + kind2 + str10 + str11);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            } else {
                str3 = "";
                str4 = " (code ";
            }
            str10 = str3;
            detail = chatGptLastFailure.getDetail();
            if (StringsKt.isBlank(detail)) {
                detail = null;
            }
            if (detail != null) {
                str11 = " — " + StringsKt.take(detail, 200);
            } else {
                str11 = null;
            }
            if (str11 == null) {
                str11 = str3;
            }
            diagnostics4.line(sb, "ChatGPT last sign-in failure", strAgo + ": " + kind2 + str10 + str11);
            Unit unit3 = Unit.INSTANCE;
            Unit unit4 = Unit.INSTANCE;
        } else {
            str3 = "";
            str4 = " (code ";
        }
        ChatGptSignInFailureRecord accountLastFailure = models.getAccountLastFailure();
        if (accountLastFailure != null) {
            String strAgo2 = diagnostics4.ago(s.getGeneratedAtMs() - accountLastFailure.getAtMs());
            String kind3 = accountLastFailure.getKind();
            String code2 = accountLastFailure.getCode();
            if (code2 == null || (str9 = str4 + code2 + ")") == null) {
                str9 = str3;
            }
            String detail2 = accountLastFailure.getDetail();
            if (StringsKt.isBlank(detail2)) {
                detail2 = null;
            }
            String str18 = detail2 != null ? " — " + StringsKt.take(detail2, 200) : null;
            if (str18 == null) {
                str18 = str3;
            }
            diagnostics4.line(sb, "account last sign-in failure", strAgo2 + ": " + kind3 + str9 + str18);
            Unit unit5 = Unit.INSTANCE;
            Unit unit6 = Unit.INSTANCE;
        }
        DiagnosticsSnapshot.Speech speech = s.getSpeech();
        if (speech != null) {
            diagnostics4.section(sb, "Speech");
            diagnostics4.line(sb, "speech to text", speech.getChoice());
            if (speech.getSystemAvailable()) {
                str8 = "present" + (speech.getOnDevice() ? ", on-device" : str3) + (speech.getSilent() ? ", marked no response" : str3);
            } else {
                str8 = ProviderStore.USE_NONE;
            }
            diagnostics4.line(sb, "built-in recognition", str8);
            String remembered = speech.getRemembered();
            if (remembered != null) {
                diagnostics4.line(sb, "recognition service used", remembered);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
            }
            String defaultService = speech.getDefaultService();
            diagnostics4.line(sb, "default recognition service", defaultService == null ? "not set" : defaultService);
            diagnostics4.line(sb, "recognition services", speech.getServices().isEmpty() ? ProviderStore.USE_NONE : String.valueOf(speech.getServices().size()));
            Iterator<T> it = speech.getServices().iterator();
            while (it.hasNext()) {
                sb.append("- " + ((String) it.next())).append('\n');
            }
            Unit unit9 = Unit.INSTANCE;
            Unit unit10 = Unit.INSTANCE;
        }
        INSTANCE.section(sb, "Recent runs");
        if (s.getRuns().isEmpty()) {
            sb.append(ProviderStore.USE_NONE).append('\n');
        }
        for (DiagnosticsSnapshot.Run run : s.getRuns()) {
            String strAgo3 = INSTANCE.ago(s.getGeneratedAtMs() - run.getStartedAtMs());
            String outcome = run.getOutcome();
            String failKind = run.getFailKind();
            if (failKind == null || (str5 = " (" + failKind + ")") == null) {
                str5 = str3;
            }
            String judged = run.getJudged();
            if (judged == null || (str6 = ", judged " + judged) == null) {
                str6 = str3;
            }
            int steps = run.getSteps();
            String model = run.getModel();
            if (model == null) {
                str7 = str3;
            } else {
                if (StringsKt.isBlank(model)) {
                    model = null;
                }
                if (model == null || (str7 = ", " + model) == null) {
                    str7 = str3;
                }
            }
            sb.append("- " + strAgo3 + ": " + outcome + str5 + str6 + ", " + steps + " steps" + str7).append('\n');
        }
        Diagnostics diagnostics5 = INSTANCE;
        diagnostics5.section(sb, "Update");
        diagnostics5.line(sb, "last check", s.getUpdate().getStatus());
        String latest = s.getUpdate().getLatest();
        if (latest != null) {
            str14 = latest;
        }
        diagnostics5.line(sb, "latest seen", str14);
        String available = s.getUpdate().getAvailable();
        if (available == null) {
            available = BooleanUtils.NO;
        }
        diagnostics5.line(sb, "update available", available);
        return sanitize(StringsKt.trimEnd((CharSequence) sb.toString()).toString() + StringUtils.LF);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0322  */
    /* JADX WARN: Code duplicated, block: B:102:0x032d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0330 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0332  */
    /* JADX WARN: Code duplicated, block: B:107:0x033e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0348  */
    /* JADX WARN: Code duplicated, block: B:114:0x0353  */
    /* JADX WARN: Code duplicated, block: B:118:0x0360  */
    /* JADX WARN: Code duplicated, block: B:122:0x036d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0379  */
    /* JADX WARN: Code duplicated, block: B:129:0x0386  */
    /* JADX WARN: Code duplicated, block: B:132:0x0392  */
    /* JADX WARN: Code duplicated, block: B:134:0x039a  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    /* JADX WARN: Code duplicated, block: B:88:0x028e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0291  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:99:0x031f  */
    private final void phone(StringBuilder sb, DiagnosticsSnapshot diagnosticsSnapshot) {
        String str;
        String str2;
        String strOnOff;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String strJoinToString$default;
        PairingNotifyIssue notifyIssue;
        Boolean wifiConnected;
        boolean zAreEqual;
        String str8;
        String str9;
        String lastError;
        String strTake;
        String helperHandoffRejection;
        String adbKey;
        String appCopies;
        String appsAfterTask;
        SetupInputs setup = diagnosticsSnapshot.getSetup();
        DiagnosticsSnapshot.Phone phone = diagnosticsSnapshot.getPhone();
        final SetupView setupViewView = PhoneSetupFlow.INSTANCE.view(setup);
        line(sb, "helper", shell(setup.getStatus()));
        int i = WhenMappings.$EnumSwitchMapping$0[setup.getRestart().ordinal()];
        if (i == 1) {
            str = "wireless debugging (paired)";
        } else if (i == 2) {
            str = "USB start command";
        } else if (i == 3) {
            str = "Shizuku";
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str = "not set up";
        }
        line(sb, "helper restart", str);
        SetupPhase phase = setupViewView.getPhase();
        SetupStep current = setupViewView.getCurrent();
        if (current != null) {
            str2 = ", current=" + INSTANCE.step(current);
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = "";
        }
        line(sb, "setup", "phase=" + phase + str2);
        line(sb, "steps", CollectionsKt.joinToString$default(SetupStep.getEntries(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.about.Diagnostics$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Diagnostics.phone$lambda$25(setupViewView, (SetupStep) obj);
            }
        }, 30, null));
        SetupSuspect suspect = setupViewView.getSuspect();
        if (suspect != null) {
            Diagnostics diagnostics = INSTANCE;
            diagnostics.line(sb, "suspect", diagnostics.step(suspect.getStep()) + (suspect.getUnreadable() ? " (switch unreadable)" : ""));
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.sortedWith(setup.getConfirmed(), new Comparator() { // from class: com.wangzan101.mika.about.Diagnostics$phone$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((SetupStep) t).ordinal()), Integer.valueOf(((SetupStep) t2).ordinal()));
            }
        }), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.about.Diagnostics$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Diagnostics.phone$lambda$28((SetupStep) obj);
            }
        }, 30, null);
        int length = strJoinToString$default2.length();
        String str10 = ProviderStore.USE_NONE;
        if (length == 0) {
            strJoinToString$default2 = ProviderStore.USE_NONE;
        }
        line(sb, "confirmed by user", strJoinToString$default2);
        if (setup.getAccessibilitySkipped()) {
            line(sb, "accessibility step", "skipped");
        }
        if (setup.getRepair()) {
            line(sb, "repair", BooleanUtils.YES);
        }
        line(sb, "developer options", onOff(setup.getDeveloperOptions()));
        if (setup.getDeveloperSettingsMissing()) {
            line(sb, "developer options page", "missing");
        }
        if (setup.getWirelessMissing()) {
            line(sb, "wireless debugging setting", "missing");
        }
        line(sb, "USB debugging", onOff(setup.getUsbDebugging()));
        Boolean wirelessDebuggingSetting = phone.getWirelessDebuggingSetting();
        if (wirelessDebuggingSetting == null || (strOnOff = onOff(wirelessDebuggingSetting.booleanValue())) == null) {
            strOnOff = BlobChunks.UNREADABLE;
        }
        line(sb, "wireless debugging", strOnOff);
        int i2 = WhenMappings.$EnumSwitchMapping$1[phone.getAccessibility().ordinal()];
        if (i2 == 1) {
            str3 = "on (bound)";
        } else if (i2 == 2) {
            str3 = "enabled, not bound";
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "off";
        }
        line(sb, "accessibility", str3);
        line(sb, "restricted settings", setup.getRestrictedSettings() ? "may block" : BooleanUtils.NO);
        PairingDiscovery discovery = setup.getDiscovery();
        if (discovery instanceof PairingDiscovery.Found) {
            str4 = "found";
        } else if (Intrinsics.areEqual(discovery, PairingDiscovery.Searching.INSTANCE)) {
            str4 = "searching";
        } else {
            if (!Intrinsics.areEqual(discovery, PairingDiscovery.Idle.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            str4 = "not found / not searching";
        }
        line(sb, "pairing service", str4);
        ConnectCandidates connect = phone.getConnect();
        if (connect != null) {
            str6 = "cached " + connect.getCache() + ", property " + connect.getProperty() + ", mDNS " + connect.getMdns() + " candidates; " + (connect.getScanned() ? "scan: " + connect.getScanOpen() + " open, " + connect.getScanAdb() + " adb; " : "scan: not run; ") + "manual: " + (connect.getManual() ? BooleanUtils.YES : BooleanUtils.NO) + "; " + (connect.getConnected() ? "connected" : "none connected");
            if (str6 == null) {
            }
            line(sb, "connect service", str6);
            if (setup.getNotificationsAllowed()) {
                str7 = "allowed";
            } else {
                str7 = "blocked";
            }
            line(sb, "notifications", str7);
            PairingChannelHealth pairingChannel = setup.getPairingChannel();
            if (phone.getPairingChannels().isEmpty()) {
                strJoinToString$default = "not created";
            } else {
                strJoinToString$default = CollectionsKt.joinToString$default(phone.getPairingChannels().entrySet(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.about.Diagnostics$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Diagnostics.phone$lambda$32((Map.Entry) obj);
                    }
                }, 30, null);
            }
            line(sb, "pairing channel", pairingChannel + " (" + strJoinToString$default + ")");
            notifyIssue = setupViewView.getNotifyIssue();
            if (notifyIssue != null) {
                INSTANCE.line(sb, "pairing notification issue", notifyIssue.name());
            }
            line(sb, "attention channel", importance(phone.getAttentionChannelImportance()));
            wifiConnected = phone.getWifiConnected();
            zAreEqual = Intrinsics.areEqual((Object) wifiConnected, (Object) true);
            str8 = EnvironmentCompat.MEDIA_UNKNOWN;
            if (zAreEqual) {
                str9 = str5;
            } else if (Intrinsics.areEqual((Object) wifiConnected, (Object) false)) {
                str9 = "not connected";
            } else {
                if (wifiConnected == null) {
                    throw new NoWhenBranchMatchedException();
                }
                str9 = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            line(sb, "Wi-Fi", str9);
            lastError = phone.getLastError();
            if (lastError == null) {
                strTake = ProviderStore.USE_NONE;
            } else {
                if (StringsKt.isBlank(lastError)) {
                    lastError = null;
                }
                if (lastError != null || (strTake = StringsKt.take(lastError, 200)) == null) {
                    strTake = ProviderStore.USE_NONE;
                }
            }
            line(sb, "last error", strTake);
            String helperLaunchStage = phone.getHelperLaunchStage();
            line(sb, "helper launch stage", helperLaunchStage != null ? helperLaunchStage : "not tried in this session");
            helperHandoffRejection = phone.getHelperHandoffRejection();
            if (helperHandoffRejection != null) {
                str10 = helperHandoffRejection;
            }
            line(sb, "helper handoff rejection", str10);
            adbKey = phone.getAdbKey();
            if (adbKey == null) {
                adbKey = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            line(sb, "adb key status", adbKey);
            appCopies = phone.getAppCopies();
            if (appCopies != null) {
                str8 = appCopies;
            }
            line(sb, "app copies", str8);
            appsAfterTask = phone.getAppsAfterTask();
            if (appsAfterTask != null) {
                INSTANCE.line(sb, "apps after task", appsAfterTask);
            }
        }
        str5 = "connected";
        str6 = "not tried in this session";
        line(sb, "connect service", str6);
        if (setup.getNotificationsAllowed()) {
            str7 = "allowed";
        } else {
            str7 = "blocked";
        }
        line(sb, "notifications", str7);
        PairingChannelHealth pairingChannel2 = setup.getPairingChannel();
        if (phone.getPairingChannels().isEmpty()) {
            strJoinToString$default = "not created";
        } else {
            strJoinToString$default = CollectionsKt.joinToString$default(phone.getPairingChannels().entrySet(), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.about.Diagnostics$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Diagnostics.phone$lambda$32((Map.Entry) obj);
                }
            }, 30, null);
        }
        line(sb, "pairing channel", pairingChannel2 + " (" + strJoinToString$default + ")");
        notifyIssue = setupViewView.getNotifyIssue();
        if (notifyIssue != null) {
            INSTANCE.line(sb, "pairing notification issue", notifyIssue.name());
        }
        line(sb, "attention channel", importance(phone.getAttentionChannelImportance()));
        wifiConnected = phone.getWifiConnected();
        zAreEqual = Intrinsics.areEqual((Object) wifiConnected, (Object) true);
        str8 = EnvironmentCompat.MEDIA_UNKNOWN;
        if (zAreEqual) {
            str9 = str5;
        } else if (Intrinsics.areEqual((Object) wifiConnected, (Object) false)) {
            str9 = "not connected";
        } else {
            if (wifiConnected == null) {
                throw new NoWhenBranchMatchedException();
            }
            str9 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        line(sb, "Wi-Fi", str9);
        lastError = phone.getLastError();
        if (lastError == null) {
            strTake = ProviderStore.USE_NONE;
        } else {
            if (StringsKt.isBlank(lastError)) {
                lastError = null;
            }
            if (lastError != null) {
                strTake = ProviderStore.USE_NONE;
            } else {
                strTake = ProviderStore.USE_NONE;
            }
        }
        line(sb, "last error", strTake);
        String helperLaunchStage2 = phone.getHelperLaunchStage();
        line(sb, "helper launch stage", helperLaunchStage2 != null ? helperLaunchStage2 : "not tried in this session");
        helperHandoffRejection = phone.getHelperHandoffRejection();
        if (helperHandoffRejection != null) {
            str10 = helperHandoffRejection;
        }
        line(sb, "helper handoff rejection", str10);
        adbKey = phone.getAdbKey();
        if (adbKey == null) {
            adbKey = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        line(sb, "adb key status", adbKey);
        appCopies = phone.getAppCopies();
        if (appCopies != null) {
            str8 = appCopies;
        }
        line(sb, "app copies", str8);
        appsAfterTask = phone.getAppsAfterTask();
        if (appsAfterTask != null) {
            INSTANCE.line(sb, "apps after task", appsAfterTask);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence phone$lambda$25(SetupView setupView, SetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.ordinal() + 1) + StringUtils.SPACE + setupView.getMarks().get(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence phone$lambda$28(SetupStep it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.step(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence phone$lambda$32(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + INSTANCE.importance((Integer) it.getValue());
    }

    private final void section(StringBuilder sb, String str) {
        sb.append('\n');
        sb.append("[" + str + "]").append('\n');
    }

    private final void line(StringBuilder sb, String str, String str2) {
        sb.append(str + ": " + str2).append('\n');
    }

    private final String step(SetupStep s) {
        return (s.ordinal() + 1) + StringUtils.SPACE + s.name();
    }

    private final String shell(BuiltinShellStatus s) {
        if (!(s instanceof BuiltinShellStatus.Failed)) {
            return s.toString();
        }
        BuiltinShellStatus.Failed failed = (BuiltinShellStatus.Failed) s;
        return "Failed (reason=" + failed.getReason() + ", fix=" + failed.getFix() + ")";
    }

    private final String capability(RecoveryCapability c) {
        int i = WhenMappings.$EnumSwitchMapping$2[c.ordinal()];
        if (i == 1) {
            return "auto accessibility";
        }
        if (i == 2) {
            return "battery whitelist";
        }
        if (i == 3) {
            return "restore after reboot";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "auto wireless debugging";
    }

    private final String consent(RecoveryConsent r, RecoveryCapability c) {
        return (r.wants(c) ? "on" : "off by user") + ", " + (r.isApplied(c) ? "applied" : "not applied");
    }

    private final String role(DiagnosticsSnapshot.RoleModel r) {
        return r.getModel() + " @ " + host(r.getBaseUrl());
    }

    public final String host(String url) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.INSTANCE;
            Diagnostics diagnostics = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str != null) {
            String str2 = StringsKt.isBlank(str) ? null : str;
            if (str2 != null) {
                return str2;
            }
        }
        return "(unparsed host)";
    }

    private final String onOff(boolean b) {
        return b ? "on" : "off";
    }

    private final String yes(boolean b) {
        return b ? BooleanUtils.YES : BooleanUtils.NO;
    }

    private final String importance(Integer i) {
        if (i == null) {
            return "not created";
        }
        if (i.intValue() == 0) {
            return "off";
        }
        if (i.intValue() == 1) {
            return "min";
        }
        if (i.intValue() == 2) {
            return "low";
        }
        if (i.intValue() == 3) {
            return "default";
        }
        if (i.intValue() == 4 || i.intValue() == 5) {
            return "high";
        }
        return String.valueOf(i);
    }

    public final String ago(long ms) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(ms / ((long) 60000), 0L);
        if (jCoerceAtLeast < 1) {
            return "just now";
        }
        if (jCoerceAtLeast < 60) {
            return jCoerceAtLeast + "m ago";
        }
        if (jCoerceAtLeast < 2880) {
            return (jCoerceAtLeast / ((long) 60)) + "h ago";
        }
        return (jCoerceAtLeast / ((long) CallPolicy.MAX_AUTO_ANSWER_PAUSE_MINUTES)) + "d ago";
    }

    public final String sanitize(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return Redactor.INSTANCE.pageData(SECRET_PAIR.replace(EMAIL.replace(PORT.replace(IPV6.replace(IP.replace(text, "<ip>"), "<ip>"), "port <n>"), "<email>"), new Function1() { // from class: com.wangzan101.mika.about.Diagnostics$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Diagnostics.sanitize$lambda$38((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sanitize$lambda$38(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return ((Object) m.getGroupValues().get(1)) + ((Object) m.getGroupValues().get(2)) + "***";
    }
}
