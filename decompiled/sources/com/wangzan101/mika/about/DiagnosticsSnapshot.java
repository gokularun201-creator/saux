package com.wangzan101.mika.about;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.device.adb.ConnectCandidates;
import com.wangzan101.mika.core.device.shell.A11yLossRecord;
import com.wangzan101.mika.core.device.shell.HelperRestoreReport;
import com.wangzan101.mika.core.device.shell.RecoveryConsent;
import com.wangzan101.mika.core.device.shell.SetupInputs;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.ChatGptSignInFailureRecord;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.java.util.jar.Pack200;

/* JADX INFO: compiled from: Diagnostics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\n?@ABCDEFGHBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\rHÆ\u0003J\t\u00103\u001a\u00020\u000fHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0014HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0016HÆ\u0003Ju\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020>HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006I"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot;", "", "generatedAtMs", "", KnowledgeIndex.APP, "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$App;", "device", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Device;", "setup", "Lcom/wangzan101/mika/core/device/shell/SetupInputs;", "phone", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Phone;", "recovery", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Recovery;", "models", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Models;", "runs", "", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Run;", "update", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Update;", "speech", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Speech;", "<init>", "(JLcom/wangzan101/mika/about/DiagnosticsSnapshot$App;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Device;Lcom/wangzan101/mika/core/device/shell/SetupInputs;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Phone;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Recovery;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Models;Ljava/util/List;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Update;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Speech;)V", "getGeneratedAtMs", "()J", "getApp", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$App;", "getDevice", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Device;", "getSetup", "()Lcom/wangzan101/mika/core/device/shell/SetupInputs;", "getPhone", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Phone;", "getRecovery", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Recovery;", "getModels", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Models;", "getRuns", "()Ljava/util/List;", "getUpdate", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Update;", "getSpeech", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Speech;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "App", "Device", "Phone", "Recovery", "Models", "Provider", "RoleModel", "Run", "Update", "Speech", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DiagnosticsSnapshot {
    public static final int $stable = 8;
    private final App app;
    private final Device device;
    private final long generatedAtMs;
    private final Models models;
    private final Phone phone;
    private final Recovery recovery;
    private final List<Run> runs;
    private final SetupInputs setup;
    private final Speech speech;
    private final Update update;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getGeneratedAtMs() {
        return this.generatedAtMs;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Speech getSpeech() {
        return this.speech;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final App getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Device getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SetupInputs getSetup() {
        return this.setup;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Phone getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Recovery getRecovery() {
        return this.recovery;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Models getModels() {
        return this.models;
    }

    public final List<Run> component8() {
        return this.runs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Update getUpdate() {
        return this.update;
    }

    public final DiagnosticsSnapshot copy(long generatedAtMs, App app, Device device, SetupInputs setup, Phone phone, Recovery recovery, Models models, List<Run> runs, Update update, Speech speech) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(setup, "setup");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(update, "update");
        return new DiagnosticsSnapshot(generatedAtMs, app, device, setup, phone, recovery, models, runs, update, speech);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticsSnapshot)) {
            return false;
        }
        DiagnosticsSnapshot diagnosticsSnapshot = (DiagnosticsSnapshot) other;
        return this.generatedAtMs == diagnosticsSnapshot.generatedAtMs && Intrinsics.areEqual(this.app, diagnosticsSnapshot.app) && Intrinsics.areEqual(this.device, diagnosticsSnapshot.device) && Intrinsics.areEqual(this.setup, diagnosticsSnapshot.setup) && Intrinsics.areEqual(this.phone, diagnosticsSnapshot.phone) && Intrinsics.areEqual(this.recovery, diagnosticsSnapshot.recovery) && Intrinsics.areEqual(this.models, diagnosticsSnapshot.models) && Intrinsics.areEqual(this.runs, diagnosticsSnapshot.runs) && Intrinsics.areEqual(this.update, diagnosticsSnapshot.update) && Intrinsics.areEqual(this.speech, diagnosticsSnapshot.speech);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((Long.hashCode(this.generatedAtMs) * 31) + this.app.hashCode()) * 31) + this.device.hashCode()) * 31) + this.setup.hashCode()) * 31) + this.phone.hashCode()) * 31) + this.recovery.hashCode()) * 31) + this.models.hashCode()) * 31) + this.runs.hashCode()) * 31) + this.update.hashCode()) * 31;
        Speech speech = this.speech;
        return iHashCode + (speech == null ? 0 : speech.hashCode());
    }

    public String toString() {
        return "DiagnosticsSnapshot(generatedAtMs=" + this.generatedAtMs + ", app=" + this.app + ", device=" + this.device + ", setup=" + this.setup + ", phone=" + this.phone + ", recovery=" + this.recovery + ", models=" + this.models + ", runs=" + this.runs + ", update=" + this.update + ", speech=" + this.speech + ")";
    }

    public DiagnosticsSnapshot(long j, App app, Device device, SetupInputs setup, Phone phone, Recovery recovery, Models models, List<Run> runs, Update update, Speech speech) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(setup, "setup");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(recovery, "recovery");
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(update, "update");
        this.generatedAtMs = j;
        this.app = app;
        this.device = device;
        this.setup = setup;
        this.phone = phone;
        this.recovery = recovery;
        this.models = models;
        this.runs = runs;
        this.update = update;
        this.speech = speech;
    }

    public /* synthetic */ DiagnosticsSnapshot(long j, App app, Device device, SetupInputs setupInputs, Phone phone, Recovery recovery, Models models, List list, Update update, Speech speech, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, app, device, setupInputs, phone, recovery, models, list, update, (i & 512) != 0 ? null : speech);
    }

    public final long getGeneratedAtMs() {
        return this.generatedAtMs;
    }

    public final App getApp() {
        return this.app;
    }

    public final Device getDevice() {
        return this.device;
    }

    public final SetupInputs getSetup() {
        return this.setup;
    }

    public final Phone getPhone() {
        return this.phone;
    }

    public final Recovery getRecovery() {
        return this.recovery;
    }

    public final Models getModels() {
        return this.models;
    }

    public final List<Run> getRuns() {
        return this.runs;
    }

    public final Update getUpdate() {
        return this.update;
    }

    public final Speech getSpeech() {
        return this.speech;
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$App;", "", "versionName", "", "build", "installer", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersionName", "()Ljava/lang/String;", "getBuild", "getInstaller", "getLanguage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class App {
        public static final int $stable = 0;
        private final String build;
        private final String installer;
        private final String language;
        private final String versionName;

        public static /* synthetic */ App copy$default(App app, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = app.versionName;
            }
            if ((i & 2) != 0) {
                str2 = app.build;
            }
            if ((i & 4) != 0) {
                str3 = app.installer;
            }
            if ((i & 8) != 0) {
                str4 = app.language;
            }
            return app.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBuild() {
            return this.build;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getInstaller() {
            return this.installer;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        public final App copy(String versionName, String build, String installer, String language) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(build, "build");
            Intrinsics.checkNotNullParameter(language, "language");
            return new App(versionName, build, installer, language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof App)) {
                return false;
            }
            App app = (App) other;
            return Intrinsics.areEqual(this.versionName, app.versionName) && Intrinsics.areEqual(this.build, app.build) && Intrinsics.areEqual(this.installer, app.installer) && Intrinsics.areEqual(this.language, app.language);
        }

        public int hashCode() {
            int iHashCode = ((this.versionName.hashCode() * 31) + this.build.hashCode()) * 31;
            String str = this.installer;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "App(versionName=" + this.versionName + ", build=" + this.build + ", installer=" + this.installer + ", language=" + this.language + ")";
        }

        public App(String versionName, String build, String str, String language) {
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(build, "build");
            Intrinsics.checkNotNullParameter(language, "language");
            this.versionName = versionName;
            this.build = build;
            this.installer = str;
            this.language = language;
        }

        public final String getBuild() {
            return this.build;
        }

        public final String getInstaller() {
            return this.installer;
        }

        public final String getLanguage() {
            return this.language;
        }

        public final String getVersionName() {
            return this.versionName;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Device;", "", "manufacturer", "", ProviderStore.USE_MODEL, "androidRelease", "sdk", "", "abis", "", SandboxGroupKt.SANDBOX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getAndroidRelease", "getSdk", "()I", "getAbis", "()Ljava/util/List;", "getSandbox", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Device {
        public static final int $stable = 8;
        private final List<String> abis;
        private final String androidRelease;
        private final String manufacturer;
        private final String model;
        private final String sandbox;
        private final int sdk;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Device copy$default(Device device, String str, String str2, String str3, int i, List list, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = device.manufacturer;
            }
            if ((i2 & 2) != 0) {
                str2 = device.model;
            }
            String str5 = str2;
            if ((i2 & 4) != 0) {
                str3 = device.androidRelease;
            }
            String str6 = str3;
            if ((i2 & 8) != 0) {
                i = device.sdk;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                list = device.abis;
            }
            List list2 = list;
            if ((i2 & 32) != 0) {
                str4 = device.sandbox;
            }
            return device.copy(str, str5, str6, i3, list2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getManufacturer() {
            return this.manufacturer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAndroidRelease() {
            return this.androidRelease;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSdk() {
            return this.sdk;
        }

        public final List<String> component5() {
            return this.abis;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSandbox() {
            return this.sandbox;
        }

        public final Device copy(String manufacturer, String model, String androidRelease, int sdk, List<String> abis, String sandbox) {
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
            Intrinsics.checkNotNullParameter(abis, "abis");
            Intrinsics.checkNotNullParameter(sandbox, "sandbox");
            return new Device(manufacturer, model, androidRelease, sdk, abis, sandbox);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Device)) {
                return false;
            }
            Device device = (Device) other;
            return Intrinsics.areEqual(this.manufacturer, device.manufacturer) && Intrinsics.areEqual(this.model, device.model) && Intrinsics.areEqual(this.androidRelease, device.androidRelease) && this.sdk == device.sdk && Intrinsics.areEqual(this.abis, device.abis) && Intrinsics.areEqual(this.sandbox, device.sandbox);
        }

        public int hashCode() {
            return (((((((((this.manufacturer.hashCode() * 31) + this.model.hashCode()) * 31) + this.androidRelease.hashCode()) * 31) + Integer.hashCode(this.sdk)) * 31) + this.abis.hashCode()) * 31) + this.sandbox.hashCode();
        }

        public String toString() {
            return "Device(manufacturer=" + this.manufacturer + ", model=" + this.model + ", androidRelease=" + this.androidRelease + ", sdk=" + this.sdk + ", abis=" + this.abis + ", sandbox=" + this.sandbox + ")";
        }

        public Device(String manufacturer, String model, String androidRelease, int i, List<String> abis, String sandbox) {
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
            Intrinsics.checkNotNullParameter(abis, "abis");
            Intrinsics.checkNotNullParameter(sandbox, "sandbox");
            this.manufacturer = manufacturer;
            this.model = model;
            this.androidRelease = androidRelease;
            this.sdk = i;
            this.abis = abis;
            this.sandbox = sandbox;
        }

        public final String getManufacturer() {
            return this.manufacturer;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getAndroidRelease() {
            return this.androidRelease;
        }

        public final int getSdk() {
            return this.sdk;
        }

        public final List<String> getAbis() {
            return this.abis;
        }

        public final String getSandbox() {
            return this.sandbox;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\nHÆ\u0003J¦\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00052\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u000bHÖ\u0001J\t\u0010;\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Phone;", "", "accessibility", "Lcom/wangzan101/mika/settings/AccessibilityState;", "wirelessDebuggingSetting", "", "connect", "Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "pairingChannels", "", "", "", "attentionChannelImportance", "wifiConnected", "lastError", "appCopies", "adbKey", "appsAfterTask", "helperLaunchStage", "helperHandoffRejection", "<init>", "(Lcom/wangzan101/mika/settings/AccessibilityState;Ljava/lang/Boolean;Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Lcom/wangzan101/mika/settings/AccessibilityState;", "getWirelessDebuggingSetting", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConnect", "()Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "getPairingChannels", "()Ljava/util/Map;", "getAttentionChannelImportance", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWifiConnected", "getLastError", "()Ljava/lang/String;", "getAppCopies", "getAdbKey", "getAppsAfterTask", "getHelperLaunchStage", "getHelperHandoffRejection", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lcom/wangzan101/mika/settings/AccessibilityState;Ljava/lang/Boolean;Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Phone;", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Phone {
        public static final int $stable = 8;
        private final AccessibilityState accessibility;
        private final String adbKey;
        private final String appCopies;
        private final String appsAfterTask;
        private final Integer attentionChannelImportance;
        private final ConnectCandidates connect;
        private final String helperHandoffRejection;
        private final String helperLaunchStage;
        private final String lastError;
        private final Map<String, Integer> pairingChannels;
        private final Boolean wifiConnected;
        private final Boolean wirelessDebuggingSetting;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessibilityState getAccessibility() {
            return this.accessibility;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getAppsAfterTask() {
            return this.appsAfterTask;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getHelperLaunchStage() {
            return this.helperLaunchStage;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getHelperHandoffRejection() {
            return this.helperHandoffRejection;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getWirelessDebuggingSetting() {
            return this.wirelessDebuggingSetting;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ConnectCandidates getConnect() {
            return this.connect;
        }

        public final Map<String, Integer> component4() {
            return this.pairingChannels;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Integer getAttentionChannelImportance() {
            return this.attentionChannelImportance;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getWifiConnected() {
            return this.wifiConnected;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLastError() {
            return this.lastError;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getAppCopies() {
            return this.appCopies;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getAdbKey() {
            return this.adbKey;
        }

        public final Phone copy(AccessibilityState accessibility, Boolean wirelessDebuggingSetting, ConnectCandidates connect, Map<String, Integer> pairingChannels, Integer attentionChannelImportance, Boolean wifiConnected, String lastError, String appCopies, String adbKey, String appsAfterTask, String helperLaunchStage, String helperHandoffRejection) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(pairingChannels, "pairingChannels");
            return new Phone(accessibility, wirelessDebuggingSetting, connect, pairingChannels, attentionChannelImportance, wifiConnected, lastError, appCopies, adbKey, appsAfterTask, helperLaunchStage, helperHandoffRejection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Phone)) {
                return false;
            }
            Phone phone = (Phone) other;
            return this.accessibility == phone.accessibility && Intrinsics.areEqual(this.wirelessDebuggingSetting, phone.wirelessDebuggingSetting) && Intrinsics.areEqual(this.connect, phone.connect) && Intrinsics.areEqual(this.pairingChannels, phone.pairingChannels) && Intrinsics.areEqual(this.attentionChannelImportance, phone.attentionChannelImportance) && Intrinsics.areEqual(this.wifiConnected, phone.wifiConnected) && Intrinsics.areEqual(this.lastError, phone.lastError) && Intrinsics.areEqual(this.appCopies, phone.appCopies) && Intrinsics.areEqual(this.adbKey, phone.adbKey) && Intrinsics.areEqual(this.appsAfterTask, phone.appsAfterTask) && Intrinsics.areEqual(this.helperLaunchStage, phone.helperLaunchStage) && Intrinsics.areEqual(this.helperHandoffRejection, phone.helperHandoffRejection);
        }

        public int hashCode() {
            int iHashCode = this.accessibility.hashCode() * 31;
            Boolean bool = this.wirelessDebuggingSetting;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            ConnectCandidates connectCandidates = this.connect;
            int iHashCode3 = (((iHashCode2 + (connectCandidates == null ? 0 : connectCandidates.hashCode())) * 31) + this.pairingChannels.hashCode()) * 31;
            Integer num = this.attentionChannelImportance;
            int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Boolean bool2 = this.wifiConnected;
            int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str = this.lastError;
            int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.appCopies;
            int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.adbKey;
            int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.appsAfterTask;
            int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.helperLaunchStage;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.helperHandoffRejection;
            return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            return "Phone(accessibility=" + this.accessibility + ", wirelessDebuggingSetting=" + this.wirelessDebuggingSetting + ", connect=" + this.connect + ", pairingChannels=" + this.pairingChannels + ", attentionChannelImportance=" + this.attentionChannelImportance + ", wifiConnected=" + this.wifiConnected + ", lastError=" + this.lastError + ", appCopies=" + this.appCopies + ", adbKey=" + this.adbKey + ", appsAfterTask=" + this.appsAfterTask + ", helperLaunchStage=" + this.helperLaunchStage + ", helperHandoffRejection=" + this.helperHandoffRejection + ")";
        }

        public Phone(AccessibilityState accessibility, Boolean bool, ConnectCandidates connectCandidates, Map<String, Integer> pairingChannels, Integer num, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(pairingChannels, "pairingChannels");
            this.accessibility = accessibility;
            this.wirelessDebuggingSetting = bool;
            this.connect = connectCandidates;
            this.pairingChannels = pairingChannels;
            this.attentionChannelImportance = num;
            this.wifiConnected = bool2;
            this.lastError = str;
            this.appCopies = str2;
            this.adbKey = str3;
            this.appsAfterTask = str4;
            this.helperLaunchStage = str5;
            this.helperHandoffRejection = str6;
        }

        public /* synthetic */ Phone(AccessibilityState accessibilityState, Boolean bool, ConnectCandidates connectCandidates, Map map, Integer num, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(accessibilityState, bool, connectCandidates, map, num, bool2, str, (i & 128) != 0 ? null : str2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6);
        }

        public final AccessibilityState getAccessibility() {
            return this.accessibility;
        }

        public final Boolean getWirelessDebuggingSetting() {
            return this.wirelessDebuggingSetting;
        }

        public final ConnectCandidates getConnect() {
            return this.connect;
        }

        public final Map<String, Integer> getPairingChannels() {
            return this.pairingChannels;
        }

        public final Integer getAttentionChannelImportance() {
            return this.attentionChannelImportance;
        }

        public final Boolean getWifiConnected() {
            return this.wifiConnected;
        }

        public final String getLastError() {
            return this.lastError;
        }

        public final String getAppCopies() {
            return this.appCopies;
        }

        public final String getAdbKey() {
            return this.adbKey;
        }

        public final String getAppsAfterTask() {
            return this.appsAfterTask;
        }

        public final String getHelperLaunchStage() {
            return this.helperLaunchStage;
        }

        public final String getHelperHandoffRejection() {
            return this.helperHandoffRejection;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003JR\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Recovery;", "", "consent", "Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "writeSecureSettings", "", "ignoringBatteryOptimizations", "lastRestore", "", "helperRestores", "Lcom/wangzan101/mika/core/device/shell/HelperRestoreReport;", "lastA11yLoss", "Lcom/wangzan101/mika/core/device/shell/A11yLossRecord;", "<init>", "(Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;ZLjava/lang/Boolean;Ljava/lang/String;Lcom/wangzan101/mika/core/device/shell/HelperRestoreReport;Lcom/wangzan101/mika/core/device/shell/A11yLossRecord;)V", "getConsent", "()Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;", "getWriteSecureSettings", "()Z", "getIgnoringBatteryOptimizations", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastRestore", "()Ljava/lang/String;", "getHelperRestores", "()Lcom/wangzan101/mika/core/device/shell/HelperRestoreReport;", "getLastA11yLoss", "()Lcom/wangzan101/mika/core/device/shell/A11yLossRecord;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/wangzan101/mika/core/device/shell/RecoveryConsent;ZLjava/lang/Boolean;Ljava/lang/String;Lcom/wangzan101/mika/core/device/shell/HelperRestoreReport;Lcom/wangzan101/mika/core/device/shell/A11yLossRecord;)Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Recovery;", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Recovery {
        public static final int $stable = 8;
        private final RecoveryConsent consent;
        private final HelperRestoreReport helperRestores;
        private final Boolean ignoringBatteryOptimizations;
        private final A11yLossRecord lastA11yLoss;
        private final String lastRestore;
        private final boolean writeSecureSettings;

        public static /* synthetic */ Recovery copy$default(Recovery recovery, RecoveryConsent recoveryConsent, boolean z, Boolean bool, String str, HelperRestoreReport helperRestoreReport, A11yLossRecord a11yLossRecord, int i, Object obj) {
            if ((i & 1) != 0) {
                recoveryConsent = recovery.consent;
            }
            if ((i & 2) != 0) {
                z = recovery.writeSecureSettings;
            }
            boolean z2 = z;
            if ((i & 4) != 0) {
                bool = recovery.ignoringBatteryOptimizations;
            }
            Boolean bool2 = bool;
            if ((i & 8) != 0) {
                str = recovery.lastRestore;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                helperRestoreReport = recovery.helperRestores;
            }
            HelperRestoreReport helperRestoreReport2 = helperRestoreReport;
            if ((i & 32) != 0) {
                a11yLossRecord = recovery.lastA11yLoss;
            }
            return recovery.copy(recoveryConsent, z2, bool2, str2, helperRestoreReport2, a11yLossRecord);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RecoveryConsent getConsent() {
            return this.consent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWriteSecureSettings() {
            return this.writeSecureSettings;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getIgnoringBatteryOptimizations() {
            return this.ignoringBatteryOptimizations;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLastRestore() {
            return this.lastRestore;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final HelperRestoreReport getHelperRestores() {
            return this.helperRestores;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final A11yLossRecord getLastA11yLoss() {
            return this.lastA11yLoss;
        }

        public final Recovery copy(RecoveryConsent consent, boolean writeSecureSettings, Boolean ignoringBatteryOptimizations, String lastRestore, HelperRestoreReport helperRestores, A11yLossRecord lastA11yLoss) {
            Intrinsics.checkNotNullParameter(consent, "consent");
            return new Recovery(consent, writeSecureSettings, ignoringBatteryOptimizations, lastRestore, helperRestores, lastA11yLoss);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recovery)) {
                return false;
            }
            Recovery recovery = (Recovery) other;
            return Intrinsics.areEqual(this.consent, recovery.consent) && this.writeSecureSettings == recovery.writeSecureSettings && Intrinsics.areEqual(this.ignoringBatteryOptimizations, recovery.ignoringBatteryOptimizations) && Intrinsics.areEqual(this.lastRestore, recovery.lastRestore) && Intrinsics.areEqual(this.helperRestores, recovery.helperRestores) && Intrinsics.areEqual(this.lastA11yLoss, recovery.lastA11yLoss);
        }

        public int hashCode() {
            int iHashCode = ((this.consent.hashCode() * 31) + Boolean.hashCode(this.writeSecureSettings)) * 31;
            Boolean bool = this.ignoringBatteryOptimizations;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.lastRestore;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            HelperRestoreReport helperRestoreReport = this.helperRestores;
            int iHashCode4 = (iHashCode3 + (helperRestoreReport == null ? 0 : helperRestoreReport.hashCode())) * 31;
            A11yLossRecord a11yLossRecord = this.lastA11yLoss;
            return iHashCode4 + (a11yLossRecord != null ? a11yLossRecord.hashCode() : 0);
        }

        public String toString() {
            return "Recovery(consent=" + this.consent + ", writeSecureSettings=" + this.writeSecureSettings + ", ignoringBatteryOptimizations=" + this.ignoringBatteryOptimizations + ", lastRestore=" + this.lastRestore + ", helperRestores=" + this.helperRestores + ", lastA11yLoss=" + this.lastA11yLoss + ")";
        }

        public Recovery(RecoveryConsent consent, boolean z, Boolean bool, String str, HelperRestoreReport helperRestoreReport, A11yLossRecord a11yLossRecord) {
            Intrinsics.checkNotNullParameter(consent, "consent");
            this.consent = consent;
            this.writeSecureSettings = z;
            this.ignoringBatteryOptimizations = bool;
            this.lastRestore = str;
            this.helperRestores = helperRestoreReport;
            this.lastA11yLoss = a11yLossRecord;
        }

        public /* synthetic */ Recovery(RecoveryConsent recoveryConsent, boolean z, Boolean bool, String str, HelperRestoreReport helperRestoreReport, A11yLossRecord a11yLossRecord, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(recoveryConsent, z, bool, str, (i & 16) != 0 ? null : helperRestoreReport, (i & 32) != 0 ? null : a11yLossRecord);
        }

        public final RecoveryConsent getConsent() {
            return this.consent;
        }

        public final boolean getWriteSecureSettings() {
            return this.writeSecureSettings;
        }

        public final Boolean getIgnoringBatteryOptimizations() {
            return this.ignoringBatteryOptimizations;
        }

        public final String getLastRestore() {
            return this.lastRestore;
        }

        public final HelperRestoreReport getHelperRestores() {
            return this.helperRestores;
        }

        public final A11yLossRecord getLastA11yLoss() {
            return this.lastA11yLoss;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\fHÆ\u0003J_\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Models;", "", "providers", "", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Provider;", "main", "Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;", "vision", ModelCaller.ROLE_LIGHT, "chatGptSignedIn", "", "chatGptLastFailure", "Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;", "accountLastFailure", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;ZLcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;)V", "getProviders", "()Ljava/util/List;", "getMain", "()Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;", "getVision", "getLight", "getChatGptSignedIn", "()Z", "getChatGptLastFailure", "()Lcom/wangzan101/mika/settings/ChatGptSignInFailureRecord;", "getAccountLastFailure", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Models {
        public static final int $stable = 8;
        private final ChatGptSignInFailureRecord accountLastFailure;
        private final ChatGptSignInFailureRecord chatGptLastFailure;
        private final boolean chatGptSignedIn;
        private final RoleModel light;
        private final RoleModel main;
        private final List<Provider> providers;
        private final RoleModel vision;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Models copy$default(Models models, List list, RoleModel roleModel, RoleModel roleModel2, RoleModel roleModel3, boolean z, ChatGptSignInFailureRecord chatGptSignInFailureRecord, ChatGptSignInFailureRecord chatGptSignInFailureRecord2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = models.providers;
            }
            if ((i & 2) != 0) {
                roleModel = models.main;
            }
            RoleModel roleModel4 = roleModel;
            if ((i & 4) != 0) {
                roleModel2 = models.vision;
            }
            RoleModel roleModel5 = roleModel2;
            if ((i & 8) != 0) {
                roleModel3 = models.light;
            }
            RoleModel roleModel6 = roleModel3;
            if ((i & 16) != 0) {
                z = models.chatGptSignedIn;
            }
            boolean z2 = z;
            if ((i & 32) != 0) {
                chatGptSignInFailureRecord = models.chatGptLastFailure;
            }
            ChatGptSignInFailureRecord chatGptSignInFailureRecord3 = chatGptSignInFailureRecord;
            if ((i & 64) != 0) {
                chatGptSignInFailureRecord2 = models.accountLastFailure;
            }
            return models.copy(list, roleModel4, roleModel5, roleModel6, z2, chatGptSignInFailureRecord3, chatGptSignInFailureRecord2);
        }

        public final List<Provider> component1() {
            return this.providers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RoleModel getMain() {
            return this.main;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RoleModel getVision() {
            return this.vision;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final RoleModel getLight() {
            return this.light;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getChatGptSignedIn() {
            return this.chatGptSignedIn;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final ChatGptSignInFailureRecord getChatGptLastFailure() {
            return this.chatGptLastFailure;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final ChatGptSignInFailureRecord getAccountLastFailure() {
            return this.accountLastFailure;
        }

        public final Models copy(List<Provider> providers, RoleModel main, RoleModel vision, RoleModel light, boolean chatGptSignedIn, ChatGptSignInFailureRecord chatGptLastFailure, ChatGptSignInFailureRecord accountLastFailure) {
            Intrinsics.checkNotNullParameter(providers, "providers");
            return new Models(providers, main, vision, light, chatGptSignedIn, chatGptLastFailure, accountLastFailure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Models)) {
                return false;
            }
            Models models = (Models) other;
            return Intrinsics.areEqual(this.providers, models.providers) && Intrinsics.areEqual(this.main, models.main) && Intrinsics.areEqual(this.vision, models.vision) && Intrinsics.areEqual(this.light, models.light) && this.chatGptSignedIn == models.chatGptSignedIn && Intrinsics.areEqual(this.chatGptLastFailure, models.chatGptLastFailure) && Intrinsics.areEqual(this.accountLastFailure, models.accountLastFailure);
        }

        public int hashCode() {
            int iHashCode = this.providers.hashCode() * 31;
            RoleModel roleModel = this.main;
            int iHashCode2 = (iHashCode + (roleModel == null ? 0 : roleModel.hashCode())) * 31;
            RoleModel roleModel2 = this.vision;
            int iHashCode3 = (iHashCode2 + (roleModel2 == null ? 0 : roleModel2.hashCode())) * 31;
            RoleModel roleModel3 = this.light;
            int iHashCode4 = (((iHashCode3 + (roleModel3 == null ? 0 : roleModel3.hashCode())) * 31) + Boolean.hashCode(this.chatGptSignedIn)) * 31;
            ChatGptSignInFailureRecord chatGptSignInFailureRecord = this.chatGptLastFailure;
            int iHashCode5 = (iHashCode4 + (chatGptSignInFailureRecord == null ? 0 : chatGptSignInFailureRecord.hashCode())) * 31;
            ChatGptSignInFailureRecord chatGptSignInFailureRecord2 = this.accountLastFailure;
            return iHashCode5 + (chatGptSignInFailureRecord2 != null ? chatGptSignInFailureRecord2.hashCode() : 0);
        }

        public String toString() {
            return "Models(providers=" + this.providers + ", main=" + this.main + ", vision=" + this.vision + ", light=" + this.light + ", chatGptSignedIn=" + this.chatGptSignedIn + ", chatGptLastFailure=" + this.chatGptLastFailure + ", accountLastFailure=" + this.accountLastFailure + ")";
        }

        public Models(List<Provider> providers, RoleModel roleModel, RoleModel roleModel2, RoleModel roleModel3, boolean z, ChatGptSignInFailureRecord chatGptSignInFailureRecord, ChatGptSignInFailureRecord chatGptSignInFailureRecord2) {
            Intrinsics.checkNotNullParameter(providers, "providers");
            this.providers = providers;
            this.main = roleModel;
            this.vision = roleModel2;
            this.light = roleModel3;
            this.chatGptSignedIn = z;
            this.chatGptLastFailure = chatGptSignInFailureRecord;
            this.accountLastFailure = chatGptSignInFailureRecord2;
        }

        public /* synthetic */ Models(List list, RoleModel roleModel, RoleModel roleModel2, RoleModel roleModel3, boolean z, ChatGptSignInFailureRecord chatGptSignInFailureRecord, ChatGptSignInFailureRecord chatGptSignInFailureRecord2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, roleModel, roleModel2, roleModel3, z, (i & 32) != 0 ? null : chatGptSignInFailureRecord, (i & 64) != 0 ? null : chatGptSignInFailureRecord2);
        }

        public final List<Provider> getProviders() {
            return this.providers;
        }

        public final RoleModel getMain() {
            return this.main;
        }

        public final RoleModel getVision() {
            return this.vision;
        }

        public final RoleModel getLight() {
            return this.light;
        }

        public final boolean getChatGptSignedIn() {
            return this.chatGptSignedIn;
        }

        public final ChatGptSignInFailureRecord getChatGptLastFailure() {
            return this.chatGptLastFailure;
        }

        public final ChatGptSignInFailureRecord getAccountLastFailure() {
            return this.accountLastFailure;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Provider;", "", "kind", "", "baseUrl", "listedModels", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getKind", "()Ljava/lang/String;", "getBaseUrl", "getListedModels", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Provider;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Provider {
        public static final int $stable = 0;
        private final String baseUrl;
        private final String kind;
        private final Integer listedModels;

        public static /* synthetic */ Provider copy$default(Provider provider, String str, String str2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                str = provider.kind;
            }
            if ((i & 2) != 0) {
                str2 = provider.baseUrl;
            }
            if ((i & 4) != 0) {
                num = provider.listedModels;
            }
            return provider.copy(str, str2, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getListedModels() {
            return this.listedModels;
        }

        public final Provider copy(String kind, String baseUrl, Integer listedModels) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new Provider(kind, baseUrl, listedModels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.areEqual(this.kind, provider.kind) && Intrinsics.areEqual(this.baseUrl, provider.baseUrl) && Intrinsics.areEqual(this.listedModels, provider.listedModels);
        }

        public int hashCode() {
            int iHashCode = ((this.kind.hashCode() * 31) + this.baseUrl.hashCode()) * 31;
            Integer num = this.listedModels;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Provider(kind=" + this.kind + ", baseUrl=" + this.baseUrl + ", listedModels=" + this.listedModels + ")";
        }

        public Provider(String kind, String baseUrl, Integer num) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            this.kind = kind;
            this.baseUrl = baseUrl;
            this.listedModels = num;
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getKind() {
            return this.kind;
        }

        public final Integer getListedModels() {
            return this.listedModels;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$RoleModel;", "", ProviderStore.USE_MODEL, "", "baseUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getBaseUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RoleModel {
        public static final int $stable = 0;
        private final String baseUrl;
        private final String model;

        public static /* synthetic */ RoleModel copy$default(RoleModel roleModel, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = roleModel.model;
            }
            if ((i & 2) != 0) {
                str2 = roleModel.baseUrl;
            }
            return roleModel.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final RoleModel copy(String model, String baseUrl) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return new RoleModel(model, baseUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoleModel)) {
                return false;
            }
            RoleModel roleModel = (RoleModel) other;
            return Intrinsics.areEqual(this.model, roleModel.model) && Intrinsics.areEqual(this.baseUrl, roleModel.baseUrl);
        }

        public int hashCode() {
            return (this.model.hashCode() * 31) + this.baseUrl.hashCode();
        }

        public String toString() {
            return "RoleModel(model=" + this.model + ", baseUrl=" + this.baseUrl + ")";
        }

        public RoleModel(String model, String baseUrl) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            this.model = model;
            this.baseUrl = baseUrl;
        }

        public final String getBaseUrl() {
            return this.baseUrl;
        }

        public final String getModel() {
            return this.model;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Run;", "", "startedAtMs", "", "outcome", "", "failKind", "judged", "steps", "", ProviderStore.USE_MODEL, "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getStartedAtMs", "()J", "getOutcome", "()Ljava/lang/String;", "getFailKind", "getJudged", "getSteps", "()I", "getModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Run {
        public static final int $stable = 0;
        private final String failKind;
        private final String judged;
        private final String model;
        private final String outcome;
        private final long startedAtMs;
        private final int steps;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartedAtMs() {
            return this.startedAtMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOutcome() {
            return this.outcome;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFailKind() {
            return this.failKind;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getJudged() {
            return this.judged;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSteps() {
            return this.steps;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        public final Run copy(long startedAtMs, String outcome, String failKind, String judged, int steps, String model) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            return new Run(startedAtMs, outcome, failKind, judged, steps, model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Run)) {
                return false;
            }
            Run run = (Run) other;
            return this.startedAtMs == run.startedAtMs && Intrinsics.areEqual(this.outcome, run.outcome) && Intrinsics.areEqual(this.failKind, run.failKind) && Intrinsics.areEqual(this.judged, run.judged) && this.steps == run.steps && Intrinsics.areEqual(this.model, run.model);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.startedAtMs) * 31) + this.outcome.hashCode()) * 31;
            String str = this.failKind;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.judged;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.steps)) * 31;
            String str3 = this.model;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Run(startedAtMs=" + this.startedAtMs + ", outcome=" + this.outcome + ", failKind=" + this.failKind + ", judged=" + this.judged + ", steps=" + this.steps + ", model=" + this.model + ")";
        }

        public Run(long j, String outcome, String str, String str2, int i, String str3) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            this.startedAtMs = j;
            this.outcome = outcome;
            this.failKind = str;
            this.judged = str2;
            this.steps = i;
            this.model = str3;
        }

        public final String getFailKind() {
            return this.failKind;
        }

        public final String getJudged() {
            return this.judged;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getOutcome() {
            return this.outcome;
        }

        public final long getStartedAtMs() {
            return this.startedAtMs;
        }

        public final int getSteps() {
            return this.steps;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Update;", "", NotificationCompat.CATEGORY_STATUS, "", Pack200.Packer.LATEST, "available", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getLatest", "getAvailable", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Update {
        public static final int $stable = 0;
        private final String available;
        private final String latest;
        private final String status;

        public static /* synthetic */ Update copy$default(Update update, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = update.status;
            }
            if ((i & 2) != 0) {
                str2 = update.latest;
            }
            if ((i & 4) != 0) {
                str3 = update.available;
            }
            return update.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLatest() {
            return this.latest;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAvailable() {
            return this.available;
        }

        public final Update copy(String status, String latest, String available) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new Update(status, latest, available);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Update)) {
                return false;
            }
            Update update = (Update) other;
            return Intrinsics.areEqual(this.status, update.status) && Intrinsics.areEqual(this.latest, update.latest) && Intrinsics.areEqual(this.available, update.available);
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            String str = this.latest;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.available;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Update(status=" + this.status + ", latest=" + this.latest + ", available=" + this.available + ")";
        }

        public Update(String status, String str, String str2) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.latest = str;
            this.available = str2;
        }

        public final String getAvailable() {
            return this.available;
        }

        public final String getLatest() {
            return this.latest;
        }

        public final String getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: Diagnostics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/about/DiagnosticsSnapshot$Speech;", "", "choice", "", "systemAvailable", "", "onDevice", NotificationCompat.GROUP_KEY_SILENT, "remembered", "services", "", "defaultService", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getChoice", "()Ljava/lang/String;", "getSystemAvailable", "()Z", "getOnDevice", "getSilent", "getRemembered", "getServices", "()Ljava/util/List;", "getDefaultService", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Speech {
        public static final int $stable = 8;
        private final String choice;
        private final String defaultService;
        private final boolean onDevice;
        private final String remembered;
        private final List<String> services;
        private final boolean silent;
        private final boolean systemAvailable;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Speech copy$default(Speech speech, String str, boolean z, boolean z2, boolean z3, String str2, List list, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = speech.choice;
            }
            if ((i & 2) != 0) {
                z = speech.systemAvailable;
            }
            boolean z4 = z;
            if ((i & 4) != 0) {
                z2 = speech.onDevice;
            }
            boolean z5 = z2;
            if ((i & 8) != 0) {
                z3 = speech.silent;
            }
            boolean z6 = z3;
            if ((i & 16) != 0) {
                str2 = speech.remembered;
            }
            String str4 = str2;
            if ((i & 32) != 0) {
                list = speech.services;
            }
            List list2 = list;
            if ((i & 64) != 0) {
                str3 = speech.defaultService;
            }
            return speech.copy(str, z4, z5, z6, str4, list2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChoice() {
            return this.choice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSystemAvailable() {
            return this.systemAvailable;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getOnDevice() {
            return this.onDevice;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSilent() {
            return this.silent;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRemembered() {
            return this.remembered;
        }

        public final List<String> component6() {
            return this.services;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDefaultService() {
            return this.defaultService;
        }

        public final Speech copy(String choice, boolean systemAvailable, boolean onDevice, boolean silent, String remembered, List<String> services, String defaultService) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(services, "services");
            return new Speech(choice, systemAvailable, onDevice, silent, remembered, services, defaultService);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Speech)) {
                return false;
            }
            Speech speech = (Speech) other;
            return Intrinsics.areEqual(this.choice, speech.choice) && this.systemAvailable == speech.systemAvailable && this.onDevice == speech.onDevice && this.silent == speech.silent && Intrinsics.areEqual(this.remembered, speech.remembered) && Intrinsics.areEqual(this.services, speech.services) && Intrinsics.areEqual(this.defaultService, speech.defaultService);
        }

        public int hashCode() {
            int iHashCode = ((((((this.choice.hashCode() * 31) + Boolean.hashCode(this.systemAvailable)) * 31) + Boolean.hashCode(this.onDevice)) * 31) + Boolean.hashCode(this.silent)) * 31;
            String str = this.remembered;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.services.hashCode()) * 31;
            String str2 = this.defaultService;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Speech(choice=" + this.choice + ", systemAvailable=" + this.systemAvailable + ", onDevice=" + this.onDevice + ", silent=" + this.silent + ", remembered=" + this.remembered + ", services=" + this.services + ", defaultService=" + this.defaultService + ")";
        }

        public Speech(String choice, boolean z, boolean z2, boolean z3, String str, List<String> services, String str2) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            Intrinsics.checkNotNullParameter(services, "services");
            this.choice = choice;
            this.systemAvailable = z;
            this.onDevice = z2;
            this.silent = z3;
            this.remembered = str;
            this.services = services;
            this.defaultService = str2;
        }

        public /* synthetic */ Speech(String str, boolean z, boolean z2, boolean z3, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, z2, z3, str2, list, (i & 64) != 0 ? null : str3);
        }

        public final String getChoice() {
            return this.choice;
        }

        public final boolean getSystemAvailable() {
            return this.systemAvailable;
        }

        public final boolean getOnDevice() {
            return this.onDevice;
        }

        public final boolean getSilent() {
            return this.silent;
        }

        public final String getRemembered() {
            return this.remembered;
        }

        public final List<String> getServices() {
            return this.services;
        }

        public final String getDefaultService() {
            return this.defaultService;
        }
    }
}
