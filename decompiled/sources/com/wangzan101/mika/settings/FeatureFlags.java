package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.capsule.CapsuleCardScale;
import com.wangzan101.mika.capsule.CapsuleDock;
import com.wangzan101.mika.capsule.CapsuleIdleOpacity;
import com.wangzan101.mika.capsule.CapsuleMode;
import com.wangzan101.mika.capsule.DockSide;
import com.wangzan101.mika.chat.AutoArchive;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.cap.phone.OperatingPace;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.model.usage.ProactiveBudget;
import com.wangzan101.mika.core.model.usage.TokenBudgetLimits;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008a\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0014J\r\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u001bJ\r\u0010\u001c\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001f\u001a\u00020\u0014J\u000e\u0010 \u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010!\u001a\u00020\u0014J\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0014J\u0006\u0010&\u001a\u00020\u0014J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0014J\r\u0010,\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010-J\u0015\u0010.\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020#J\u0015\u00101\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010/J\u0006\u00102\u001a\u00020\fJ\u000e\u00103\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u00104\u001a\u00020\fJ\u000e\u00105\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\f\u00106\u001a\b\u0012\u0004\u0012\u00020\f07J\u0006\u00108\u001a\u00020\fJ\u000e\u00109\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020;J\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020;0?J\u001a\u0010A\u001a\u00020\t2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020;0?J\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020;0?2\u0006\u0010D\u001a\u00020@H\u0002J\u0006\u0010E\u001a\u00020FJ\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F07J\u000e\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020FJ\u0006\u0010J\u001a\u00020KJ\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K07J\u000e\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020KJ\u0006\u0010O\u001a\u00020PJ\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P07J\u000e\u0010R\u001a\u00020\t2\u0006\u0010S\u001a\u00020PJ\u0006\u0010T\u001a\u00020\fJ\u000e\u0010U\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010V\u001a\u00020\fJ\u000e\u0010W\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010X\u001a\u00020\fJ\u000e\u0010Y\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010Z\u001a\u00020\fJ\u000e\u0010[\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010\\\u001a\u00020\fJ\u000e\u0010]\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010^\u001a\u00020\u0014J\u000e\u0010_\u001a\u00020\t2\u0006\u0010`\u001a\u00020\u0014J\u0006\u0010a\u001a\u00020\fJ\u000e\u0010b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\f07J\u0006\u0010d\u001a\u00020\fJ\u000e\u0010e\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\u0006\u0010f\u001a\u00020gJ\u000e\u0010h\u001a\u00020\t2\u0006\u0010I\u001a\u00020gJ\u0006\u0010i\u001a\u00020\tJ\u0006\u0010j\u001a\u00020\fJ\u000e\u0010k\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\f\u0010l\u001a\b\u0012\u0004\u0012\u00020\f07J\u0006\u0010m\u001a\u00020\fJ\u000e\u0010n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\f07J$\u0010p\u001a\b\u0012\u0004\u0012\u00020\f072\u0006\u0010q\u001a\u00020@2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\f0sH\u0002J\f\u0010t\u001a\b\u0012\u0004\u0012\u00020g07J\u0006\u0010u\u001a\u00020vJ\u000e\u0010w\u001a\u00020\t2\u0006\u0010x\u001a\u00020vJ\f\u0010y\u001a\b\u0012\u0004\u0012\u00020v07J\u0006\u0010z\u001a\u00020{J\u000e\u0010|\u001a\u00020\t2\u0006\u0010}\u001a\u00020{J\f\u0010~\u001a\b\u0012\u0004\u0012\u00020{07J\u0006\u0010\u007f\u001a\u00020\fJ\u000f\u0010\u0080\u0001\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\f07J\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\t2\b\u0010\u0085\u0001\u001a\u00030\u0083\u0001J\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\t2\b\u0010\u0089\u0001\u001a\u00030\u0087\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008b\u0001"}, d2 = {"Lcom/wangzan101/mika/settings/FeatureFlags;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "scheduledQuietHours", "Lcom/wangzan101/mika/settings/ScheduledQuietHours;", "setScheduledQuietHours", "", "hours", "personalStart", "", "setPersonalStart", "on", "speedFlags", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "setSpeed", "flags", "parallelMax", "", "setParallelMax", "max", "taskStepLimit", "()Ljava/lang/Integer;", "setTaskStepLimit", "limit", "(Ljava/lang/Integer;)V", "triggerRunMinutes", "setTriggerRunMinutes", "minutes", "sandboxBudgetMinutes", "setSandboxBudgetMinutes", "attachmentMaxMb", "attachmentMaxBytes", "", "setAttachmentMaxMb", "mb", "workspaceMaxGb", "workspaceMaxBytes", "attachmentLimits", "Lcom/wangzan101/mika/cap/sandbox/AttachmentLimits;", "setWorkspaceMaxGb", "gb", "taskTokenBudget", "()Ljava/lang/Long;", "setTaskTokenBudget", "(Ljava/lang/Long;)V", "proactiveDailyTokenBudget", "setProactiveDailyTokenBudget", "keepScreenOn", "setKeepScreenOn", "showTaskCost", "setShowTaskCost", "showTaskCostChanges", "Lkotlinx/coroutines/flow/Flow;", "muteTarget", "setMuteTarget", "operatingPace", "Lcom/wangzan101/mika/core/cap/phone/OperatingPace;", "setOperatingPace", "pace", "appPaceOverrides", "", "", "setAppPaceOverrides", "overrides", "parseAppPaceOverrides", "json", "themeMode", "Lcom/wangzan101/mika/settings/ThemeMode;", "themeModeChanges", "setThemeMode", "mode", "themeAccent", "Lcom/wangzan101/mika/settings/ThemeAccent;", "themeAccentChanges", "setThemeAccent", "accent", "skin", "Lcom/wangzan101/mika/settings/SkinSpec;", "skinChanges", "setSkin", "spec", "selfConfig", "setSelfConfig", "selfOperate", "setSelfOperate", "pipOperate", "setPipOperate", "externalSchedule", "setExternalSchedule", "deviceFiles", "setDeviceFiles", "autoArchiveDays", "setAutoArchiveDays", "days", "proactive", "setProactive", "proactiveChanges", FeatureFlags.PERSONA, "setPersona", "capsuleMode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "setCapsuleMode", "toggleCapsule", "capsuleHideAtEdge", "setCapsuleHideAtEdge", "capsuleHideAtEdgeChanges", "capsuleHideFullscreen", "setCapsuleHideFullscreen", "capsuleHideFullscreenChanges", "booleanChanges", "prefKey", "value", "Lkotlin/Function0;", "capsuleModeChanges", "capsuleIdleOpacity", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "setCapsuleIdleOpacity", "opacity", "capsuleIdleOpacityChanges", "capsuleCardScale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "setCapsuleCardScale", "scale", "capsuleCardScaleChanges", "quitRequested", "setQuitRequested", "quitChanges", "capsuleDock", "Lcom/wangzan101/mika/capsule/CapsuleDock;", "setCapsuleDock", "dock", "capsuleCardFraction", "", "setCapsuleCardFraction", "fraction", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeatureFlags {
    private static final String APP_PACE_OVERRIDES = "app_pace_overrides";
    private static final String ATTACHMENT_FILE_LIMIT = "attachment_file_limit_mb";
    private static final String AUTO_ARCHIVE_DAYS = "auto_archive_days";
    private static final String CAPSULE_CARD_HEIGHT = "capsule_card_height";
    private static final String CAPSULE_CARD_SCALE = "capsule_card_scale";
    private static final String CAPSULE_HEIGHT = "capsule_height";
    private static final String CAPSULE_HIDE_AT_EDGE = "capsule_hide_at_edge";
    private static final String CAPSULE_HIDE_FULLSCREEN = "capsule_hide_fullscreen";
    private static final String CAPSULE_IDLE_OPACITY = "capsule_idle_opacity";
    private static final String CAPSULE_MODE = "capsule_mode";
    private static final String CAPSULE_RESUME_MODE = "capsule_resume_mode";
    private static final String CAPSULE_SIDE = "capsule_side";
    private static final String DEVICE_FILES = "device_files";
    private static final String EXTERNAL_SCHEDULE = "external_schedule";
    private static final String KEEP_SCREEN_ON = "keep_screen_on";
    public static final int MAX_TASK_STEP_LIMIT = 500;
    private static final String MUTE_TARGET = "mute_target";
    private static final String OPERATING_PACE = "operating_pace";
    private static final String PARALLEL_MAX = "parallel_max";
    private static final String PERSONA = "persona";
    private static final String PERSONAL_START = "personal_start";
    private static final String PIP_OPERATE = "pip_operate";
    public static final String PREFS = "feature_flags";
    private static final String PROACTIVE = "proactive";
    private static final String PROACTIVE_DAILY_TOKEN_BUDGET = "proactive_daily_token_budget";
    private static final String QUIT_REQUESTED = "quit_requested";
    private static final String SANDBOX_BUDGET_LIMIT = "sandbox_budget_limit_minutes";
    private static final String SCHEDULED_QUIET_HOURS = "scheduled_quiet_hours";
    private static final String SELF_CONFIG = "self_config";
    private static final String SELF_OPERATE = "self_operate";
    private static final String SHOW_TASK_COST = "show_task_cost";
    private static final String SPEED_FLAGS = "speed_flags";
    private static final String TASK_STEP_LIMIT = "task_step_limit";
    private static final String TASK_TOKEN_BUDGET = "task_token_budget";
    private static final String THEME_ACCENT = "theme_accent";
    private static final String THEME_MODE = "theme_mode";
    private static final String TRIGGER_RUN_LIMIT = "trigger_run_limit_minutes";
    private static final String WORKSPACE_LIMIT = "workspace_limit_gb";
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<Integer> TRIGGER_RUN_MINUTES = CollectionsKt.listOf((Object[]) new Integer[]{15, 30, 60, 120});
    private static final List<Integer> SANDBOX_BUDGET_MINUTES = CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 120, 240});
    private static final int DEFAULT_SANDBOX_BUDGET_MINUTES = 30;
    private static final List<Integer> ATTACHMENT_FILE_LIMIT_MB = CollectionsKt.listOf((Object[]) new Integer[]{200, 512, 1024, 2048});
    private static final int DEFAULT_ATTACHMENT_FILE_LIMIT_MB = 200;
    private static final List<Integer> WORKSPACE_LIMIT_GB = CollectionsKt.listOf((Object[]) new Integer[]{4, 8, 16, 32});
    private static final int DEFAULT_WORKSPACE_LIMIT_GB = 4;
    private static final List<Pair<String, Function1<SpeedFlags, SpeedFlags>>> SPEED_UPGRADES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("speed_defaults_applied_v2", new Function1() { // from class: com.wangzan101.mika.settings.FeatureFlags$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$27((SpeedFlags) obj);
        }
    }), TuplesKt.to("speed_defaults_applied_v3", new Function1() { // from class: com.wangzan101.mika.settings.FeatureFlags$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$28((SpeedFlags) obj);
        }
    }), TuplesKt.to("speed_defaults_applied_v4", new Function1() { // from class: com.wangzan101.mika.settings.FeatureFlags$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$29((SpeedFlags) obj);
        }
    }), TuplesKt.to("speed_defaults_applied_v5", new Function1() { // from class: com.wangzan101.mika.settings.FeatureFlags$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$30((SpeedFlags) obj);
        }
    })});
    private static final String SKIN_VERSION = "skin_version";
    private static final String SKIN_SCRIM = "skin_scrim";
    private static final String SKIN_BLUR = "skin_blur";
    private static final String SKIN_FOCUS = "skin_focus";
    private static final String SKIN_ACCENT_FOLLOW = "skin_accent_follow";
    private static final String SKIN_HUE = "skin_hue";
    private static final Set<String> SKIN_KEYS = SetsKt.setOf((Object[]) new String[]{SKIN_VERSION, SKIN_SCRIM, SKIN_BLUR, SKIN_FOCUS, SKIN_ACCENT_FOLLOW, SKIN_HUE});

    public FeatureFlags(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    public final ScheduledQuietHours scheduledQuietHours() {
        Object objM9749constructorimpl;
        String string = this.prefs.getString(SCHEDULED_QUIET_HOURS, null);
        List listSplit$default = string != null ? StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null) : null;
        if (listSplit$default == null || listSplit$default.size() != 3) {
            return ScheduledQuietHours.INSTANCE.getDEFAULT();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FeatureFlags featureFlags = this;
            boolean booleanStrict = StringsKt.toBooleanStrict((String) listSplit$default.get(0));
            LocalTime localTime = LocalTime.parse((CharSequence) listSplit$default.get(1));
            Intrinsics.checkNotNullExpressionValue(localTime, "parse(...)");
            LocalTime localTime2 = LocalTime.parse((CharSequence) listSplit$default.get(2));
            Intrinsics.checkNotNullExpressionValue(localTime2, "parse(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(new ScheduledQuietHours(booleanStrict, localTime, localTime2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        ScheduledQuietHours scheduledQuietHours = ScheduledQuietHours.INSTANCE.getDEFAULT();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = scheduledQuietHours;
        }
        return (ScheduledQuietHours) objM9749constructorimpl;
    }

    public final void setScheduledQuietHours(ScheduledQuietHours hours) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        this.prefs.edit().putString(SCHEDULED_QUIET_HOURS, hours.getEnabled() + "," + hours.getStart() + "," + hours.getEnd()).apply();
    }

    public final boolean personalStart() {
        return this.prefs.getBoolean(PERSONAL_START, false);
    }

    public final void setPersonalStart(boolean on) {
        this.prefs.edit().putBoolean(PERSONAL_START, on).apply();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    public final SpeedFlags speedFlags() {
        Object objM9749constructorimpl;
        SpeedFlags off;
        String string = this.prefs.getString(SPEED_FLAGS, null);
        if (string != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FeatureFlags featureFlags = this;
                objM9749constructorimpl = Result.m9749constructorimpl(SpeedFlags.INSTANCE.parse(string));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            off = (SpeedFlags) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (off == null) {
                off = SpeedFlags.INSTANCE.getOFF();
            }
        } else {
            off = SpeedFlags.INSTANCE.getOFF();
        }
        List<Pair<String, Function1<SpeedFlags, SpeedFlags>>> list = SPEED_UPGRADES;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.prefs.getBoolean((String) ((Pair) obj).component1(), false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return off;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            off = (SpeedFlags) ((Function1) ((Pair) it.next()).component2()).invoke(off);
        }
        setSpeed(off);
        return off;
    }

    public final void setSpeed(SpeedFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        SharedPreferences.Editor editorPutString = this.prefs.edit().putString(SPEED_FLAGS, flags.describe());
        Iterator<T> it = SPEED_UPGRADES.iterator();
        while (it.hasNext()) {
            editorPutString.putBoolean((String) ((Pair) it.next()).component1(), true);
        }
        editorPutString.commit();
    }

    public final int parallelMax() {
        return this.prefs.getInt(PARALLEL_MAX, 2);
    }

    public final void setParallelMax(int max) {
        this.prefs.edit().putInt(PARALLEL_MAX, max).commit();
    }

    public final Integer taskStepLimit() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(TASK_STEP_LIMIT, 0));
        int iIntValue = numValueOf.intValue();
        if (1 > iIntValue || iIntValue >= 501) {
            return null;
        }
        return numValueOf;
    }

    public final void setTaskStepLimit(Integer limit) {
        this.prefs.edit().putInt(TASK_STEP_LIMIT, RangesKt.coerceIn(limit != null ? limit.intValue() : 0, 0, 500)).commit();
    }

    public final Integer triggerRunMinutes() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(TRIGGER_RUN_LIMIT, 0));
        if (TRIGGER_RUN_MINUTES.contains(Integer.valueOf(numValueOf.intValue()))) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    public final void setTriggerRunMinutes(Integer minutes) {
        int iIntValue;
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (minutes != null) {
            if (!TRIGGER_RUN_MINUTES.contains(Integer.valueOf(minutes.intValue()))) {
                minutes = null;
            }
            if (minutes != null) {
                iIntValue = minutes.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        editorEdit.putInt(TRIGGER_RUN_LIMIT, iIntValue).commit();
    }

    public final int sandboxBudgetMinutes() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(SANDBOX_BUDGET_LIMIT, 0));
        if (!SANDBOX_BUDGET_MINUTES.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_SANDBOX_BUDGET_MINUTES;
    }

    public final void setSandboxBudgetMinutes(int minutes) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Integer numValueOf = Integer.valueOf(minutes);
        if (!SANDBOX_BUDGET_MINUTES.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        editorEdit.putInt(SANDBOX_BUDGET_LIMIT, numValueOf != null ? numValueOf.intValue() : 0).commit();
    }

    public final int attachmentMaxMb() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(ATTACHMENT_FILE_LIMIT, 0));
        if (!ATTACHMENT_FILE_LIMIT_MB.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_ATTACHMENT_FILE_LIMIT_MB;
    }

    public final long attachmentMaxBytes() {
        return ((long) attachmentMaxMb()) << 20;
    }

    public final void setAttachmentMaxMb(int mb) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Integer numValueOf = Integer.valueOf(mb);
        if (!ATTACHMENT_FILE_LIMIT_MB.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        editorEdit.putInt(ATTACHMENT_FILE_LIMIT, numValueOf != null ? numValueOf.intValue() : 0).commit();
    }

    public final int workspaceMaxGb() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(WORKSPACE_LIMIT, 0));
        if (!WORKSPACE_LIMIT_GB.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_WORKSPACE_LIMIT_GB;
    }

    public final long workspaceMaxBytes() {
        return ((long) workspaceMaxGb()) << 30;
    }

    public final AttachmentLimits attachmentLimits() {
        return new AttachmentLimits(attachmentMaxBytes(), workspaceMaxBytes());
    }

    public final void setWorkspaceMaxGb(int gb) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Integer numValueOf = Integer.valueOf(gb);
        if (!WORKSPACE_LIMIT_GB.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        editorEdit.putInt(WORKSPACE_LIMIT, numValueOf != null ? numValueOf.intValue() : 0).commit();
    }

    public final Long taskTokenBudget() {
        Long lValueOf = Long.valueOf(this.prefs.getLong(TASK_TOKEN_BUDGET, 0L));
        if (TokenBudgetLimits.INSTANCE.valid(lValueOf.longValue())) {
            return lValueOf;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public final void setTaskTokenBudget(Long limit) {
        long jLongValue;
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (limit == null) {
            jLongValue = 0;
        } else {
            if (!TokenBudgetLimits.INSTANCE.valid(limit.longValue())) {
                limit = null;
            }
            if (limit != null) {
                jLongValue = limit.longValue();
            } else {
                jLongValue = 0;
            }
        }
        editorEdit.putLong(TASK_TOKEN_BUDGET, jLongValue).commit();
    }

    public final long proactiveDailyTokenBudget() {
        return ProactiveBudget.INSTANCE.limitOf(Long.valueOf(this.prefs.getLong(PROACTIVE_DAILY_TOKEN_BUDGET, 0L)));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public final void setProactiveDailyTokenBudget(Long limit) {
        long jLongValue;
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        if (limit == null) {
            jLongValue = 0;
        } else {
            if (!TokenBudgetLimits.INSTANCE.valid(limit.longValue())) {
                limit = null;
            }
            if (limit != null) {
                jLongValue = limit.longValue();
            } else {
                jLongValue = 0;
            }
        }
        editorEdit.putLong(PROACTIVE_DAILY_TOKEN_BUDGET, jLongValue).commit();
    }

    public final boolean keepScreenOn() {
        return this.prefs.getBoolean("keep_screen_on", true);
    }

    public final void setKeepScreenOn(boolean on) {
        this.prefs.edit().putBoolean("keep_screen_on", on).commit();
    }

    public final boolean showTaskCost() {
        return this.prefs.getBoolean(SHOW_TASK_COST, false);
    }

    public final void setShowTaskCost(boolean on) {
        this.prefs.edit().putBoolean(SHOW_TASK_COST, on).apply();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$showTaskCostChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$showTaskCostChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {158, 159}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16351 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16351(Continuation<? super C16351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16351 c16351 = FeatureFlags.this.new C16351(continuation);
            c16351.L$0 = obj;
            return c16351;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C16351) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$showTaskCostChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16351.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(Boxing.boxBoolean(FeatureFlags.this.showTaskCost()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$showTaskCostChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16351.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == -1707877499 && str.equals(FeatureFlags.SHOW_TASK_COST))) {
                producerScope.mo11252trySendJP2dKIU(Boolean.valueOf(featureFlags.showTaskCost()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<Boolean> showTaskCostChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16351(null)));
    }

    public final boolean muteTarget() {
        return this.prefs.getBoolean(MUTE_TARGET, true);
    }

    public final void setMuteTarget(boolean on) {
        this.prefs.edit().putBoolean(MUTE_TARGET, on).commit();
    }

    public final OperatingPace operatingPace() {
        OperatingPace operatingPace = OperatingPace.INSTANCE.parse(this.prefs.getString("operating_pace", null));
        return operatingPace == null ? OperatingPace.INSTANCE.getDEFAULT() : operatingPace;
    }

    public final void setOperatingPace(OperatingPace pace) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        this.prefs.edit().putString("operating_pace", pace.name()).commit();
    }

    public final Map<String, OperatingPace> appPaceOverrides() {
        Object objM9749constructorimpl;
        String string = this.prefs.getString(APP_PACE_OVERRIDES, null);
        if (string != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FeatureFlags featureFlags = this;
                objM9749constructorimpl = Result.m9749constructorimpl(parseAppPaceOverrides(string));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Map<String, OperatingPace> map = (Map) objM9749constructorimpl;
            if (map != null) {
                return map;
            }
        }
        List<String> listCarefulApps = GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null).carefulApps();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listCarefulApps, 10)), 16));
        for (Object obj : listCarefulApps) {
            linkedHashMap.put(obj, OperatingPace.HUMAN);
        }
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        setAppPaceOverrides(linkedHashMap2);
        return linkedHashMap2;
    }

    public final void setAppPaceOverrides(Map<String, ? extends OperatingPace> overrides) {
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        Set setEntrySet = MapsKt.toSortedMap(overrides).entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        this.prefs.edit().putString(APP_PACE_OVERRIDES, CollectionsKt.joinToString$default(setEntrySet, null, "{", "}", 0, null, new Function1() { // from class: com.wangzan101.mika.settings.FeatureFlags$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeatureFlags.setAppPaceOverrides$lambda$19((Map.Entry) obj);
            }
        }, 25, null)).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence setAppPaceOverrides$lambda$19(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        OperatingPace operatingPace = (OperatingPace) entry.getValue();
        Intrinsics.checkNotNull(str);
        return "\"" + StringsKt.replace$default(StringsKt.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null) + "\":\"" + operatingPace.name() + "\"";
    }

    private final Map<String, OperatingPace> parseAppPaceOverrides(String json) {
        JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(json);
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
        for (Map.Entry<String, JsonElement> entry : ((JsonObject) toJsonElement).entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            OperatingPace.Companion companion = OperatingPace.INSTANCE;
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            OperatingPace operatingPace = companion.parse(((JsonPrimitive) value).getContent());
            if (operatingPace != null) {
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final ThemeMode themeMode() {
        return ThemeMode.INSTANCE.parse(this.prefs.getString(THEME_MODE, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$themeModeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/settings/ThemeMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$themeModeChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {218, 219}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16381 extends SuspendLambda implements Function2<ProducerScope<? super ThemeMode>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16381(Continuation<? super C16381> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16381 c16381 = FeatureFlags.this.new C16381(continuation);
            c16381.L$0 = obj;
            return c16381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super ThemeMode> producerScope, Continuation<? super Unit> continuation) {
            return ((C16381) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$themeModeChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16381.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.themeMode(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$themeModeChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16381.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == 549040729 && str.equals(FeatureFlags.THEME_MODE))) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.themeMode());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<ThemeMode> themeModeChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16381(null)));
    }

    public final void setThemeMode(ThemeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.prefs.edit().putString(THEME_MODE, mode.name()).commit();
    }

    public final ThemeAccent themeAccent() {
        return ThemeAccent.INSTANCE.parse(this.prefs.getString(THEME_ACCENT, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$themeAccentChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/settings/ThemeAccent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$themeAccentChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {235, 236}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16371 extends SuspendLambda implements Function2<ProducerScope<? super ThemeAccent>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16371(Continuation<? super C16371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16371 c16371 = FeatureFlags.this.new C16371(continuation);
            c16371.L$0 = obj;
            return c16371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super ThemeAccent> producerScope, Continuation<? super Unit> continuation) {
            return ((C16371) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$themeAccentChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16371.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.themeAccent(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$themeAccentChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16371.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == -1007495168 && str.equals(FeatureFlags.THEME_ACCENT))) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.themeAccent());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<ThemeAccent> themeAccentChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16371(null)));
    }

    public final void setThemeAccent(ThemeAccent accent) {
        Intrinsics.checkNotNullParameter(accent, "accent");
        this.prefs.edit().putString(THEME_ACCENT, accent.name()).commit();
    }

    public final SkinSpec skin() {
        return new SkinSpec(this.prefs.getLong(SKIN_VERSION, 0L), RangesKt.coerceIn(this.prefs.getInt(SKIN_SCRIM, 82), 75, 92), SkinBlur.INSTANCE.parse(this.prefs.getString(SKIN_BLUR, null)), RangesKt.coerceIn(this.prefs.getFloat(SKIN_FOCUS, 0.0f), -1.0f, 1.0f), this.prefs.getBoolean(SKIN_ACCENT_FOLLOW, true), this.prefs.contains(SKIN_HUE) ? Float.valueOf(this.prefs.getFloat(SKIN_HUE, 0.0f)) : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$skinChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/settings/SkinSpec;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$skinChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {BZip2Constants.MAX_ALPHA_SIZE, 259}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16361 extends SuspendLambda implements Function2<ProducerScope<? super SkinSpec>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16361(Continuation<? super C16361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16361 c16361 = FeatureFlags.this.new C16361(continuation);
            c16361.L$0 = obj;
            return c16361;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super SkinSpec> producerScope, Continuation<? super Unit> continuation) {
            return ((C16361) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$skinChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16361.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.skin(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$skinChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16361.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || FeatureFlags.SKIN_KEYS.contains(str)) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.skin());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<SkinSpec> skinChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16361(null)));
    }

    public final void setSkin(SkinSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        SharedPreferences.Editor editorPutBoolean = this.prefs.edit().putLong(SKIN_VERSION, spec.getVersion()).putInt(SKIN_SCRIM, RangesKt.coerceIn(spec.getScrim(), 75, 92)).putString(SKIN_BLUR, spec.getBlur().name()).putFloat(SKIN_FOCUS, RangesKt.coerceIn(spec.getFocus(), -1.0f, 1.0f)).putBoolean(SKIN_ACCENT_FOLLOW, spec.getAccentFromImage());
        if (spec.getHue() == null) {
            editorPutBoolean.remove(SKIN_HUE);
        } else {
            editorPutBoolean.putFloat(SKIN_HUE, spec.getHue().floatValue());
        }
        editorPutBoolean.commit();
    }

    public final boolean selfConfig() {
        return this.prefs.getBoolean(SELF_CONFIG, false);
    }

    public final void setSelfConfig(boolean on) {
        this.prefs.edit().putBoolean(SELF_CONFIG, on).commit();
    }

    public final boolean selfOperate() {
        return this.prefs.getBoolean(SELF_OPERATE, false);
    }

    public final void setSelfOperate(boolean on) {
        this.prefs.edit().putBoolean(SELF_OPERATE, on).commit();
    }

    public final boolean pipOperate() {
        return this.prefs.getBoolean(PIP_OPERATE, false);
    }

    public final void setPipOperate(boolean on) {
        this.prefs.edit().putBoolean(PIP_OPERATE, on).commit();
    }

    public final boolean externalSchedule() {
        return this.prefs.getBoolean(EXTERNAL_SCHEDULE, false);
    }

    public final void setExternalSchedule(boolean on) {
        this.prefs.edit().putBoolean(EXTERNAL_SCHEDULE, on).commit();
    }

    public final boolean deviceFiles() {
        return this.prefs.getBoolean("device_files", false);
    }

    public final void setDeviceFiles(boolean on) {
        this.prefs.edit().putBoolean("device_files", on).commit();
    }

    public final int autoArchiveDays() {
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(AUTO_ARCHIVE_DAYS, 0));
        if (!AutoArchive.INSTANCE.getDAYS().contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final void setAutoArchiveDays(int days) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        Integer numValueOf = Integer.valueOf(days);
        if (!AutoArchive.INSTANCE.getDAYS().contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        editorEdit.putInt(AUTO_ARCHIVE_DAYS, numValueOf != null ? numValueOf.intValue() : 0).commit();
    }

    public final boolean proactive() {
        return this.prefs.getBoolean("proactive", false);
    }

    public final void setProactive(boolean on) {
        this.prefs.edit().putBoolean("proactive", on).commit();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$proactiveChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$proactiveChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {340, 341}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16331 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16331(Continuation<? super C16331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16331 c16331 = FeatureFlags.this.new C16331(continuation);
            c16331.L$0 = obj;
            return c16331;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C16331) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$proactiveChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16331.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(Boxing.boxBoolean(FeatureFlags.this.proactive()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$proactiveChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16331.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == -1153844237 && str.equals("proactive"))) {
                producerScope.mo11252trySendJP2dKIU(Boolean.valueOf(featureFlags.proactive()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<Boolean> proactiveChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16331(null)));
    }

    public final boolean persona() {
        return this.prefs.getBoolean(PERSONA, true);
    }

    public final void setPersona(boolean on) {
        this.prefs.edit().putBoolean(PERSONA, on).commit();
    }

    public final CapsuleMode capsuleMode() {
        return CapsuleMode.INSTANCE.parse(this.prefs.getString(CAPSULE_MODE, null));
    }

    public final void setCapsuleMode(CapsuleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        CapsuleMode capsuleMode = capsuleMode();
        SharedPreferences.Editor editorPutString = this.prefs.edit().putString(CAPSULE_MODE, mode.name());
        if (mode == CapsuleMode.Off) {
            mode = capsuleMode;
        }
        if (mode != CapsuleMode.Off) {
            editorPutString.putString(CAPSULE_RESUME_MODE, mode.name());
        }
        editorPutString.commit();
    }

    public final void toggleCapsule() {
        CapsuleMode capsuleMode;
        CapsuleMode capsuleMode2 = CapsuleMode.INSTANCE.parse(this.prefs.getString(CAPSULE_RESUME_MODE, null));
        if (capsuleMode() == CapsuleMode.Off) {
            capsuleMode = capsuleMode2 != CapsuleMode.Off ? capsuleMode2 : null;
            if (capsuleMode == null) {
                capsuleMode = CapsuleMode.Always;
            }
        } else {
            capsuleMode = CapsuleMode.Off;
        }
        setCapsuleMode(capsuleMode);
    }

    public final boolean capsuleHideAtEdge() {
        return this.prefs.getBoolean(CAPSULE_HIDE_AT_EDGE, false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$capsuleHideAtEdgeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C16291 extends FunctionReferenceImpl implements Function0<Boolean> {
        C16291(Object obj) {
            super(0, obj, FeatureFlags.class, "capsuleHideAtEdge", "capsuleHideAtEdge()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((FeatureFlags) this.receiver).capsuleHideAtEdge());
        }
    }

    public final void setCapsuleHideAtEdge(boolean on) {
        this.prefs.edit().putBoolean(CAPSULE_HIDE_AT_EDGE, on).commit();
    }

    public final Flow<Boolean> capsuleHideAtEdgeChanges() {
        return booleanChanges(CAPSULE_HIDE_AT_EDGE, new C16291(this));
    }

    public final boolean capsuleHideFullscreen() {
        return this.prefs.getBoolean(CAPSULE_HIDE_FULLSCREEN, false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$capsuleHideFullscreenChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C16301 extends FunctionReferenceImpl implements Function0<Boolean> {
        C16301(Object obj) {
            super(0, obj, FeatureFlags.class, "capsuleHideFullscreen", "capsuleHideFullscreen()Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(((FeatureFlags) this.receiver).capsuleHideFullscreen());
        }
    }

    public final void setCapsuleHideFullscreen(boolean on) {
        this.prefs.edit().putBoolean(CAPSULE_HIDE_FULLSCREEN, on).commit();
    }

    public final Flow<Boolean> capsuleHideFullscreenChanges() {
        return booleanChanges(CAPSULE_HIDE_FULLSCREEN, new C16301(this));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$booleanChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$booleanChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {380, 381}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $prefKey;
        final /* synthetic */ Function0<Boolean> $value;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function0<Boolean> function0, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$value = function0;
            this.$prefKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FeatureFlags.this.new AnonymousClass1(this.$value, this.$prefKey, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final String str = this.$prefKey;
                final Function0<Boolean> function0 = this.$value;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$booleanChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                        FeatureFlags.AnonymousClass1.invokeSuspend$lambda$0(str, producerScope2, function0, sharedPreferences, str2);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(this.$value.invoke(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$booleanChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.AnonymousClass1.invokeSuspend$lambda$1(featureFlags, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(String str, ProducerScope producerScope, Function0 function0, SharedPreferences sharedPreferences, String str2) {
            if (str2 == null || Intrinsics.areEqual(str2, str)) {
                producerScope.mo11252trySendJP2dKIU(function0.invoke());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    private final Flow<Boolean> booleanChanges(String prefKey, Function0<Boolean> value) {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new AnonymousClass1(value, prefKey, null)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$capsuleModeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/capsule/CapsuleMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$capsuleModeChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {391, 392}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16321 extends SuspendLambda implements Function2<ProducerScope<? super CapsuleMode>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16321(Continuation<? super C16321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16321 c16321 = FeatureFlags.this.new C16321(continuation);
            c16321.L$0 = obj;
            return c16321;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super CapsuleMode> producerScope, Continuation<? super Unit> continuation) {
            return ((C16321) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleModeChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16321.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.capsuleMode(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleModeChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16321.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == 1544287349 && str.equals(FeatureFlags.CAPSULE_MODE))) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.capsuleMode());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<CapsuleMode> capsuleModeChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16321(null)));
    }

    public final CapsuleIdleOpacity capsuleIdleOpacity() {
        return CapsuleIdleOpacity.INSTANCE.parse(this.prefs.getInt(CAPSULE_IDLE_OPACITY, CapsuleIdleOpacity.INSTANCE.getDEFAULT().getPercent()));
    }

    public final void setCapsuleIdleOpacity(CapsuleIdleOpacity opacity) {
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        this.prefs.edit().putInt(CAPSULE_IDLE_OPACITY, opacity.getPercent()).commit();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$capsuleIdleOpacityChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$capsuleIdleOpacityChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {407, 408}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16311 extends SuspendLambda implements Function2<ProducerScope<? super CapsuleIdleOpacity>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16311(Continuation<? super C16311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16311 c16311 = FeatureFlags.this.new C16311(continuation);
            c16311.L$0 = obj;
            return c16311;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super CapsuleIdleOpacity> producerScope, Continuation<? super Unit> continuation) {
            return ((C16311) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleIdleOpacityChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16311.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.capsuleIdleOpacity(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleIdleOpacityChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16311.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == 2094502770 && str.equals(FeatureFlags.CAPSULE_IDLE_OPACITY))) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.capsuleIdleOpacity());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<CapsuleIdleOpacity> capsuleIdleOpacityChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16311(null)));
    }

    public final CapsuleCardScale capsuleCardScale() {
        return CapsuleCardScale.INSTANCE.parse(this.prefs.getInt(CAPSULE_CARD_SCALE, CapsuleCardScale.INSTANCE.getDEFAULT().getPercent()));
    }

    public final void setCapsuleCardScale(CapsuleCardScale scale) {
        Intrinsics.checkNotNullParameter(scale, "scale");
        this.prefs.edit().putInt(CAPSULE_CARD_SCALE, scale.getPercent()).commit();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$capsuleCardScaleChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$capsuleCardScaleChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {423, 424}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16281 extends SuspendLambda implements Function2<ProducerScope<? super CapsuleCardScale>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16281(Continuation<? super C16281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16281 c16281 = FeatureFlags.this.new C16281(continuation);
            c16281.L$0 = obj;
            return c16281;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super CapsuleCardScale> producerScope, Continuation<? super Unit> continuation) {
            return ((C16281) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleCardScaleChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16281.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(FeatureFlags.this.capsuleCardScale(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$capsuleCardScaleChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16281.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == 15413421 && str.equals(FeatureFlags.CAPSULE_CARD_SCALE))) {
                producerScope.mo11252trySendJP2dKIU(featureFlags.capsuleCardScale());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<CapsuleCardScale> capsuleCardScaleChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16281(null)));
    }

    public final boolean quitRequested() {
        return this.prefs.getBoolean(QUIT_REQUESTED, false);
    }

    public final void setQuitRequested(boolean on) {
        this.prefs.edit().putBoolean(QUIT_REQUESTED, on).commit();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.FeatureFlags$quitChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.FeatureFlags$quitChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {443, 444}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C16341 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C16341(Continuation<? super C16341> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C16341 c16341 = FeatureFlags.this.new C16341(continuation);
            c16341.L$0 = obj;
            return c16341;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C16341) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            final SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope2 = (ProducerScope) this.L$0;
                final FeatureFlags featureFlags = FeatureFlags.this;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.settings.FeatureFlags$quitChanges$1$$ExternalSyntheticLambda0
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                        FeatureFlags.C16341.invokeSuspend$lambda$0(producerScope2, featureFlags, sharedPreferences, str);
                    }
                };
                FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener2);
                this.L$0 = producerScope2;
                this.L$1 = onSharedPreferenceChangeListener2;
                this.label = 1;
                if (producerScope2.send(Boxing.boxBoolean(FeatureFlags.this.quitRequested()), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                producerScope = producerScope2;
                onSharedPreferenceChangeListener = onSharedPreferenceChangeListener2;
            } else {
                if (i == 1) {
                    onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    producerScope = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            final FeatureFlags featureFlags2 = FeatureFlags.this;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (ProduceKt.awaitClose(producerScope, new Function0() { // from class: com.wangzan101.mika.settings.FeatureFlags$quitChanges$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FeatureFlags.C16341.invokeSuspend$lambda$1(featureFlags2, onSharedPreferenceChangeListener);
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(ProducerScope producerScope, FeatureFlags featureFlags, SharedPreferences sharedPreferences, String str) {
            if (str == null || (str.hashCode() == 618880382 && str.equals(FeatureFlags.QUIT_REQUESTED))) {
                producerScope.mo11252trySendJP2dKIU(Boolean.valueOf(featureFlags.quitRequested()));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags featureFlags, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
            featureFlags.prefs.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<Boolean> quitChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C16341(null)));
    }

    public final CapsuleDock capsuleDock() {
        return new CapsuleDock(Intrinsics.areEqual(this.prefs.getString(CAPSULE_SIDE, null), "Left") ? DockSide.Left : DockSide.Right, RangesKt.coerceIn(this.prefs.getFloat(CAPSULE_HEIGHT, 0.0f), 0.0f, 1.0f));
    }

    public final void setCapsuleDock(CapsuleDock dock) {
        Intrinsics.checkNotNullParameter(dock, "dock");
        this.prefs.edit().putString(CAPSULE_SIDE, dock.getSide().name()).putFloat(CAPSULE_HEIGHT, dock.getFraction()).apply();
    }

    public final float capsuleCardFraction() {
        return RangesKt.coerceIn(this.prefs.getFloat(CAPSULE_CARD_HEIGHT, 0.5f), 0.0f, 1.0f);
    }

    public final void setCapsuleCardFraction(float fraction) {
        this.prefs.edit().putFloat(CAPSULE_CARD_HEIGHT, RangesKt.coerceIn(fraction, 0.0f, 1.0f)).apply();
    }

    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R,\u0010\u001b\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/wangzan101/mika/settings/FeatureFlags$Companion;", "", "<init>", "()V", "PREFS", "", "SCHEDULED_QUIET_HOURS", "MAX_TASK_STEP_LIMIT", "", "TRIGGER_RUN_MINUTES", "", "getTRIGGER_RUN_MINUTES", "()Ljava/util/List;", "SANDBOX_BUDGET_MINUTES", "getSANDBOX_BUDGET_MINUTES", "DEFAULT_SANDBOX_BUDGET_MINUTES", "getDEFAULT_SANDBOX_BUDGET_MINUTES", "()I", "ATTACHMENT_FILE_LIMIT_MB", "getATTACHMENT_FILE_LIMIT_MB", "DEFAULT_ATTACHMENT_FILE_LIMIT_MB", "getDEFAULT_ATTACHMENT_FILE_LIMIT_MB", "WORKSPACE_LIMIT_GB", "getWORKSPACE_LIMIT_GB", "DEFAULT_WORKSPACE_LIMIT_GB", "getDEFAULT_WORKSPACE_LIMIT_GB", "SPEED_FLAGS", "SPEED_UPGRADES", "Lkotlin/Pair;", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "PARALLEL_MAX", "TASK_STEP_LIMIT", "TRIGGER_RUN_LIMIT", "SANDBOX_BUDGET_LIMIT", "ATTACHMENT_FILE_LIMIT", "WORKSPACE_LIMIT", "TASK_TOKEN_BUDGET", "PROACTIVE_DAILY_TOKEN_BUDGET", "KEEP_SCREEN_ON", "SHOW_TASK_COST", "MUTE_TARGET", "OPERATING_PACE", "APP_PACE_OVERRIDES", "AUTO_ARCHIVE_DAYS", "SELF_CONFIG", "SELF_OPERATE", "DEVICE_FILES", "PIP_OPERATE", "EXTERNAL_SCHEDULE", "PROACTIVE", "PERSONA", "THEME_MODE", "PERSONAL_START", "THEME_ACCENT", "SKIN_VERSION", "SKIN_SCRIM", "SKIN_BLUR", "SKIN_FOCUS", "SKIN_ACCENT_FOLLOW", "SKIN_HUE", "SKIN_KEYS", "", "CAPSULE_MODE", "CAPSULE_RESUME_MODE", "CAPSULE_HIDE_AT_EDGE", "CAPSULE_HIDE_FULLSCREEN", "CAPSULE_IDLE_OPACITY", "CAPSULE_CARD_SCALE", "QUIT_REQUESTED", "CAPSULE_SIDE", "CAPSULE_HEIGHT", "CAPSULE_CARD_HEIGHT", "get", "Lcom/wangzan101/mika/settings/FeatureFlags;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Integer> getTRIGGER_RUN_MINUTES() {
            return FeatureFlags.TRIGGER_RUN_MINUTES;
        }

        public final List<Integer> getSANDBOX_BUDGET_MINUTES() {
            return FeatureFlags.SANDBOX_BUDGET_MINUTES;
        }

        public final int getDEFAULT_SANDBOX_BUDGET_MINUTES() {
            return FeatureFlags.DEFAULT_SANDBOX_BUDGET_MINUTES;
        }

        public final List<Integer> getATTACHMENT_FILE_LIMIT_MB() {
            return FeatureFlags.ATTACHMENT_FILE_LIMIT_MB;
        }

        public final int getDEFAULT_ATTACHMENT_FILE_LIMIT_MB() {
            return FeatureFlags.DEFAULT_ATTACHMENT_FILE_LIMIT_MB;
        }

        public final List<Integer> getWORKSPACE_LIMIT_GB() {
            return FeatureFlags.WORKSPACE_LIMIT_GB;
        }

        public final int getDEFAULT_WORKSPACE_LIMIT_GB() {
            return FeatureFlags.DEFAULT_WORKSPACE_LIMIT_GB;
        }

        public final FeatureFlags get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FeatureFlags.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new FeatureFlags(sharedPreferences);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$27(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((380 & 1) != 0 ? f.inlineScreen : true, (380 & 2) != 0 ? f.batchSteps : true, (380 & 4) != 0 ? f.replay : false, (380 & 8) != 0 ? f.deepLinks : false, (380 & 16) != 0 ? f.lightSteps : false, (380 & 32) != 0 ? f.parallelTasks : false, (380 & 64) != 0 ? f.structuredCompaction : false, (380 & 128) != 0 ? f.adaptiveVision : true, (380 & 256) != 0 ? f.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$28(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((380 & 1) != 0 ? f.inlineScreen : false, (380 & 2) != 0 ? f.batchSteps : false, (380 & 4) != 0 ? f.replay : true, (380 & 8) != 0 ? f.deepLinks : false, (380 & 16) != 0 ? f.lightSteps : false, (380 & 32) != 0 ? f.parallelTasks : false, (380 & 64) != 0 ? f.structuredCompaction : false, (380 & 128) != 0 ? f.adaptiveVision : false, (380 & 256) != 0 ? f.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$29(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((380 & 1) != 0 ? f.inlineScreen : false, (380 & 2) != 0 ? f.batchSteps : false, (380 & 4) != 0 ? f.replay : false, (380 & 8) != 0 ? f.deepLinks : false, (380 & 16) != 0 ? f.lightSteps : true, (380 & 32) != 0 ? f.parallelTasks : false, (380 & 64) != 0 ? f.structuredCompaction : false, (380 & 128) != 0 ? f.adaptiveVision : false, (380 & 256) != 0 ? f.tablesAtBirth : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$30(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((380 & 1) != 0 ? f.inlineScreen : false, (380 & 2) != 0 ? f.batchSteps : false, (380 & 4) != 0 ? f.replay : false, (380 & 8) != 0 ? f.deepLinks : false, (380 & 16) != 0 ? f.lightSteps : false, (380 & 32) != 0 ? f.parallelTasks : false, (380 & 64) != 0 ? f.structuredCompaction : false, (380 & 128) != 0 ? f.adaptiveVision : false, (380 & 256) != 0 ? f.tablesAtBirth : true);
    }
}
