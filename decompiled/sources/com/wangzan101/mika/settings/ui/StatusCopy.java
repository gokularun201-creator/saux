package com.wangzan101.mika.settings.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.BridgeProtocol;
import com.wangzan101.mika.core.agent.GoalChecklist;
import com.wangzan101.mika.core.agent.RunProgress;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.BuiltinShellFailure;
import com.wangzan101.mika.core.device.shell.BuiltinShellFix;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.AccessibilityState;
import com.wangzan101.mika.settings.ChannelLevel;
import com.wangzan101.mika.settings.ChannelRow;
import com.wangzan101.mika.settings.NotificationSummary;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.ui.components.ValueTone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StatusCopy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ&\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\u001bJ\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020$J\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010&\u001a\u00020'J\u000e\u0010:\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020;J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020;H\u0002J\u0010\u0010=\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020;H\u0002J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020;H\u0002J\u000e\u0010?\u001a\u00020@2\u0006\u0010\t\u001a\u00020\u001bJ\u0016\u0010A\u001a\u00020B2\u0006\u0010\t\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u0005J\u0016\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0013J\u000e\u0010G\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0013J\u0016\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0013J(\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u00052\u0006\u0010P\u001a\u00020Q2\u0006\u0010F\u001a\u00020\u0013H\u0002R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0011\u0010!\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u001eR\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u001eR\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u001eR\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u001eR\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u001eR\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u001eR\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u001eR\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u001eR\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u001eR\u0011\u0010J\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bK\u0010\u001eR\u0011\u0010L\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bM\u0010\u001e¨\u0006R"}, d2 = {"Lcom/wangzan101/mika/settings/ui/StatusCopy;", "", "<init>", "()V", "callingMcp", "", "connector", "calledMcp", NotificationCompat.CATEGORY_PROGRESS, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/agent/RunProgress;", "goals", "Lcom/wangzan101/mika/core/agent/GoalChecklist;", "paymentLines", "item", "amount", "address", "accessibilityUnavailable", PocketGuardManager.ENABLED, "", "accessibilityValue", "Lkotlin/Pair;", "Lcom/wangzan101/mika/ui/components/ValueTone;", "s", "Lcom/wangzan101/mika/settings/AccessibilityState;", "directFix", "Lcom/wangzan101/mika/settings/ui/Fix;", "Lcom/wangzan101/mika/settings/Problem;", "STOP_SUMMARIZING", "getSTOP_SUMMARIZING", "()Ljava/lang/String;", "NOTIFICATIONS", "getNOTIFICATIONS", "PROGRESS_CHANNEL", "getPROGRESS_CHANNEL", "notificationSummary", "Lcom/wangzan101/mika/settings/NotificationSummary;", "channelLevelValue", "row", "Lcom/wangzan101/mika/settings/ChannelRow;", "NOTIF_APP_SUBTITLE_ON", "getNOTIF_APP_SUBTITLE_ON", "NOTIF_APP_SUBTITLE_OFF", "getNOTIF_APP_SUBTITLE_OFF", "NOTIF_ATTENTION_WHEN", "getNOTIF_ATTENTION_WHEN", "NOTIF_RESULT_WHEN", "getNOTIF_RESULT_WHEN", "NOTIF_PROGRESS_WHEN", "getNOTIF_PROGRESS_WHEN", "NOTIF_FOOTER", "getNOTIF_FOOTER", "ATTENTION_CHANNEL", "getATTENTION_CHANNEL", "RESULT_CHANNEL", "getRESULT_CHANNEL", "HEADS_UP_ACTION", "getHEADS_UP_ACTION", "headsUpFix", "Lcom/wangzan101/mika/settings/Problem$AttentionLowered;", "headsUpTitle", "headsUpBody", "headsUpPath", "banner", "Lcom/wangzan101/mika/settings/ui/BannerCopy;", "explain", "Lcom/wangzan101/mika/settings/ui/Explanation;", "androidRelease", "sandboxCommand", "command", "network", "sandboxScript", "sandboxProgress", "text", "SANDBOX_ONLINE", "getSANDBOX_ONLINE", "RUNTIME_PREPARING", "getRUNTIME_PREPARING", "sandboxLine", "prefix", "max", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StatusCopy {
    public static final int $stable = 0;
    public static final StatusCopy INSTANCE = new StatusCopy();

    /* JADX INFO: compiled from: StatusCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AccessibilityState.values().length];
            try {
                iArr[AccessibilityState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccessibilityState.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccessibilityState.EnabledNotRunning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ChannelLevel.values().length];
            try {
                iArr2[ChannelLevel.Off.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ChannelLevel.HeadsUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ChannelLevel.Quiet.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private StatusCopy() {
    }

    public final String callingMcp(String connector) {
        Intrinsics.checkNotNullParameter(connector, "connector");
        return UiTextKt.tr(R.string.progress_calling_mcp, connector);
    }

    public final String calledMcp(String connector) {
        Intrinsics.checkNotNullParameter(connector, "connector");
        return UiTextKt.tr(R.string.progress_called_mcp, connector);
    }

    public final String progress(RunProgress p) {
        String strGoals;
        Intrinsics.checkNotNullParameter(p, "p");
        if (p instanceof RunProgress.Replay) {
            RunProgress.Replay replay = (RunProgress.Replay) p;
            return UiTextKt.tr(R.string.progress_replay, Integer.valueOf(replay.getStep()), Integer.valueOf(replay.getTotal()));
        }
        if (p instanceof RunProgress.Batch) {
            return UiTextKt.trPlural(R.plurals.progress_batch, ((RunProgress.Batch) p).getSteps(), new Object[0]);
        }
        if (p instanceof RunProgress.Task) {
            RunProgress.Task task = (RunProgress.Task) p;
            GoalChecklist goals = task.getGoals();
            return (goals == null || (strGoals = goals(goals)) == null) ? task.getDisplay() : strGoals;
        }
        if (p instanceof RunProgress.WaitingForApp) {
            return UiTextKt.tr(R.string.progress_waiting_app, ((RunProgress.WaitingForApp) p).getApp());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String goals(GoalChecklist goals) {
        Intrinsics.checkNotNullParameter(goals, "goals");
        return UiTextKt.tr(goals.getStale() ? R.string.chat_last_confirmed_goals : R.string.chat_confirmed_goals, Integer.valueOf(goals.getConfirmed().size()), Integer.valueOf(goals.getItems().size()));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    public final String paymentLines(String item, String amount, String address) {
        String strTr;
        String strTr2;
        String strTr3;
        String[] strArr = new String[3];
        if (item == null) {
            strTr = null;
        } else {
            if (StringsKt.isBlank(item)) {
                item = null;
            }
            if (item != null) {
                strTr = UiTextKt.tr(R.string.payment_item, item);
            } else {
                strTr = null;
            }
        }
        strArr[0] = strTr;
        if (amount == null) {
            strTr2 = null;
        } else {
            if (StringsKt.isBlank(amount)) {
                amount = null;
            }
            if (amount != null) {
                strTr2 = UiTextKt.tr(R.string.payment_amount, amount);
            } else {
                strTr2 = null;
            }
        }
        strArr[1] = strTr2;
        if (address == null) {
            strTr3 = null;
        } else {
            if (StringsKt.isBlank(address)) {
                address = null;
            }
            if (address != null) {
                strTr3 = UiTextKt.tr(R.string.payment_address, address);
            } else {
                strTr3 = null;
            }
        }
        strArr[2] = strTr3;
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
        return strJoinToString$default.length() != 0 ? strJoinToString$default : null;
    }

    public final String accessibilityUnavailable(boolean enabled) {
        return UiTextKt.tr(enabled ? R.string.task_a11y_not_running : R.string.task_no_a11y, new Object[0]);
    }

    public final Pair<String, ValueTone> accessibilityValue(AccessibilityState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int i = WhenMappings.$EnumSwitchMapping$0[s.ordinal()];
        if (i == 1) {
            return TuplesKt.to(UiTextKt.tr(R.string.state_on, new Object[0]), ValueTone.Ok);
        }
        if (i == 2) {
            return TuplesKt.to(UiTextKt.tr(R.string.state_off, new Object[0]), ValueTone.Bad);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return TuplesKt.to(UiTextKt.tr(R.string.state_not_running, new Object[0]), ValueTone.Bad);
    }

    public final Fix directFix(Problem p) {
        Intrinsics.checkNotNullParameter(p, "p");
        if (Intrinsics.areEqual(p, Problem.NotificationsOff.INSTANCE)) {
            return Fix.AllowNotifications;
        }
        if (p instanceof Problem.AttentionLowered) {
            return headsUpFix((Problem.AttentionLowered) p);
        }
        if (Intrinsics.areEqual(p, Problem.NoModel.INSTANCE)) {
            return Fix.AddModel;
        }
        if (!(p instanceof Problem.PhoneHelper)) {
            return null;
        }
        Problem.PhoneHelper phoneHelper = (Problem.PhoneHelper) p;
        if (PhoneSetupCopy.INSTANCE.canReconnect(phoneHelper.getStatus())) {
            return Fix.RetryPhoneHelper;
        }
        BuiltinShellStatus status = phoneHelper.getStatus();
        BuiltinShellStatus.Failed failed = status instanceof BuiltinShellStatus.Failed ? (BuiltinShellStatus.Failed) status : null;
        if ((failed != null ? failed.getReason() : null) != BuiltinShellFailure.ShizukuNotInstalled) {
            BuiltinShellStatus status2 = phoneHelper.getStatus();
            BuiltinShellStatus.Failed failed2 = status2 instanceof BuiltinShellStatus.Failed ? (BuiltinShellStatus.Failed) status2 : null;
            if ((failed2 != null ? failed2.getReason() : null) != BuiltinShellFailure.ShizukuPermissionNeeded) {
                BuiltinShellStatus status3 = phoneHelper.getStatus();
                BuiltinShellStatus.Failed failed3 = status3 instanceof BuiltinShellStatus.Failed ? (BuiltinShellStatus.Failed) status3 : null;
                return (failed3 != null ? failed3.getFix() : null) == BuiltinShellFix.OpenWirelessDebugging ? Fix.OpenWirelessDebugging : Fix.OpenPhoneSetup;
            }
        }
        return Fix.OpenPhoneOps;
    }

    public final String getSTOP_SUMMARIZING() {
        return UiTextKt.tr(R.string.stop_summarizing, new Object[0]);
    }

    public final String getNOTIFICATIONS() {
        return UiTextKt.tr(R.string.notifications_title, new Object[0]);
    }

    public final String getPROGRESS_CHANNEL() {
        return UiTextKt.tr(R.string.channel_progress, new Object[0]);
    }

    public final Pair<String, ValueTone> notificationSummary(NotificationSummary s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (Intrinsics.areEqual(s, NotificationSummary.Normal.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.notif_normal, new Object[0]), ValueTone.Ok);
        }
        if (s instanceof NotificationSummary.Lowered) {
            return TuplesKt.to(UiTextKt.trPlural(R.plurals.notif_lowered, ((NotificationSummary.Lowered) s).getCount(), new Object[0]), ValueTone.Warn);
        }
        if (Intrinsics.areEqual(s, NotificationSummary.AllOff.INSTANCE)) {
            return TuplesKt.to(UiTextKt.tr(R.string.state_turned_off, new Object[0]), ValueTone.Bad);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Pair<String, ValueTone> channelLevelValue(ChannelRow row) {
        Intrinsics.checkNotNullParameter(row, "row");
        int i = WhenMappings.$EnumSwitchMapping$1[row.getLevel().ordinal()];
        if (i == 1) {
            return TuplesKt.to(UiTextKt.tr(R.string.state_turned_off, new Object[0]), row.getWarn() ? ValueTone.Warn : ValueTone.Plain);
        }
        if (i == 2) {
            return TuplesKt.to(UiTextKt.tr(R.string.notif_heads_up, new Object[0]), ValueTone.Ok);
        }
        if (i == 3) {
            return TuplesKt.to(UiTextKt.tr(R.string.notif_quiet, new Object[0]), row.getWarn() ? ValueTone.Warn : ValueTone.Plain);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getNOTIF_APP_SUBTITLE_ON() {
        return UiTextKt.tr(R.string.notif_app_on, new Object[0]);
    }

    public final String getNOTIF_APP_SUBTITLE_OFF() {
        return UiTextKt.tr(R.string.notif_app_off, new Object[0]);
    }

    public final String getNOTIF_ATTENTION_WHEN() {
        return UiTextKt.tr(R.string.notif_attention_when, new Object[0]);
    }

    public final String getNOTIF_RESULT_WHEN() {
        return UiTextKt.tr(R.string.notif_result_when, new Object[0]);
    }

    public final String getNOTIF_PROGRESS_WHEN() {
        return UiTextKt.tr(R.string.notif_progress_when, new Object[0]);
    }

    public final String getNOTIF_FOOTER() {
        return UiTextKt.tr(R.string.notif_footer, new Object[0]);
    }

    public final String getATTENTION_CHANNEL() {
        return UiTextKt.tr(R.string.channel_attention, new Object[0]);
    }

    public final String getRESULT_CHANNEL() {
        return UiTextKt.tr(R.string.channel_result, new Object[0]);
    }

    public final String getHEADS_UP_ACTION() {
        return UiTextKt.tr(R.string.heads_up_action, new Object[0]);
    }

    public final Fix headsUpFix(Problem.AttentionLowered p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return p.getAttention() ? Fix.OpenAttentionChannel : Fix.OpenResultChannel;
    }

    private final String headsUpTitle(Problem.AttentionLowered p) {
        return UiTextKt.tr(R.string.heads_up_title, p.getAttention() ? getATTENTION_CHANNEL() : getRESULT_CHANNEL());
    }

    private final String headsUpBody(Problem.AttentionLowered p) {
        return UiTextKt.tr(R.string.heads_up_body, p.getAttention() ? UiTextKt.tr(R.string.heads_up_lead_attention, new Object[0]) : UiTextKt.tr(R.string.heads_up_lead_result, new Object[0]), (p.getAttention() && p.getResult()) ? UiTextKt.tr(R.string.heads_up_also, getRESULT_CHANNEL()) : "", getHEADS_UP_ACTION());
    }

    private final String headsUpPath(Problem.AttentionLowered p) {
        return UiTextKt.tr(R.string.heads_up_path, p.getAttention() ? getATTENTION_CHANNEL() : getRESULT_CHANNEL());
    }

    public final BannerCopy banner(Problem p) {
        BannerCopy bannerCopy;
        Intrinsics.checkNotNullParameter(p, "p");
        if (Intrinsics.areEqual(p, Problem.SystemTooOld.INSTANCE)) {
            return new BannerCopy(UiTextKt.tr(R.string.banner_too_old, new Object[0]), UiTextKt.tr(R.string.banner_too_old_detail, new Object[0]), UiTextKt.tr(R.string.learn_more, new Object[0]));
        }
        if (p instanceof Problem.PhoneHelper) {
            BuiltinShellStatus status = ((Problem.PhoneHelper) p).getStatus();
            if (Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE)) {
                return new BannerCopy(UiTextKt.tr(R.string.banner_not_paired, new Object[0]), UiTextKt.tr(R.string.banner_not_paired_detail, new Object[0]), UiTextKt.tr(R.string.chat_go_settings, new Object[0]));
            }
            if (Intrinsics.areEqual(status, BuiltinShellStatus.WirelessDebuggingOff.INSTANCE)) {
                return new BannerCopy(UiTextKt.tr(R.string.banner_wireless_off, new Object[0]), UiTextKt.tr(R.string.banner_wireless_off_detail, new Object[0]), UiTextKt.tr(R.string.heads_up_action, new Object[0]));
            }
            if (Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE)) {
                return new BannerCopy(UiTextKt.tr(R.string.banner_connecting, new Object[0]), UiTextKt.tr(R.string.banner_connecting_detail, new Object[0]), UiTextKt.tr(R.string.view, new Object[0]));
            }
            if (status instanceof BuiltinShellStatus.Failed) {
                BuiltinShellStatus.Failed failed = (BuiltinShellStatus.Failed) status;
                if (failed.getReason() == BuiltinShellFailure.NoWifi) {
                    return new BannerCopy(UiTextKt.tr(R.string.banner_paused, new Object[0]), PhoneSetupCopy.INSTANCE.getNO_WIFI_LINE(), UiTextKt.tr(R.string.view, new Object[0]));
                }
                if (failed.getReason() == BuiltinShellFailure.UsbHelperStopped) {
                    return new BannerCopy(PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getTitle(), PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getBody(), UiTextKt.tr(R.string.view, new Object[0]));
                }
                if (PhoneSetupCopy.INSTANCE.getROOT_FAILURES().contains(failed.getReason())) {
                    bannerCopy = new BannerCopy(PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getTitle(), PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getBody(), PhoneSetupCopy.INSTANCE.canReconnect(status) ? PhoneSetupCopy.INSTANCE.getRECONNECT() : UiTextKt.tr(R.string.view, new Object[0]));
                } else if (PhoneSetupCopy.INSTANCE.getSHIZUKU_FAILURES().contains(failed.getReason())) {
                    bannerCopy = new BannerCopy(PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getTitle(), PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getBody(), PhoneSetupCopy.INSTANCE.canReconnect(status) ? PhoneSetupCopy.INSTANCE.getRECONNECT() : UiTextKt.tr(R.string.fix_it, new Object[0]));
                } else {
                    if (failed.getReason() == BuiltinShellFailure.WifiNotAllowed) {
                        return new BannerCopy(PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getTitle(), PhoneSetupCopy.INSTANCE.getWIFI_NOT_ALLOWED_LINE(), UiTextKt.tr(R.string.heads_up_action, new Object[0]));
                    }
                    bannerCopy = new BannerCopy(UiTextKt.tr(R.string.banner_failed, new Object[0]), PhoneSetupCopy.INSTANCE.failure(failed.getReason()).getTitle(), PhoneSetupCopy.INSTANCE.canReconnect(status) ? PhoneSetupCopy.INSTANCE.getRECONNECT() : UiTextKt.tr(R.string.fix_it, new Object[0]));
                }
            } else {
                if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
                    throw new IllegalStateException("not a problem".toString());
                }
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (p instanceof Problem.Accessibility) {
                Problem.Accessibility accessibility = (Problem.Accessibility) p;
                int i = WhenMappings.$EnumSwitchMapping$0[accessibility.getState().ordinal()];
                if (i == 1) {
                    throw new IllegalStateException("not a problem".toString());
                }
                if (i == 2) {
                    return new BannerCopy(UiTextKt.tr(R.string.banner_a11y_off, new Object[0]), UiTextKt.tr(accessibility.getRestrictedSettings() ? R.string.banner_a11y_restricted_detail : R.string.banner_a11y_off_detail, new Object[0]), UiTextKt.tr(R.string.turn_on_go, new Object[0]));
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (accessibility.getUserLocked()) {
                    return new BannerCopy(UiTextKt.tr(R.string.banner_a11y_locked, new Object[0]), UiTextKt.tr(R.string.banner_a11y_locked_detail, new Object[0]), UiTextKt.tr(R.string.view, new Object[0]));
                }
                if (accessibility.getRestrictedSettings()) {
                    return new BannerCopy(UiTextKt.tr(R.string.banner_a11y_not_running, new Object[0]), UiTextKt.tr(R.string.banner_a11y_restricted_detail, new Object[0]), UiTextKt.tr(R.string.fix_it, new Object[0]));
                }
                return new BannerCopy(UiTextKt.tr(R.string.banner_a11y_not_running, new Object[0]), UiTextKt.tr(R.string.banner_a11y_not_running_detail, new Object[0]), UiTextKt.tr(R.string.fix_it, new Object[0]));
            }
            if (Intrinsics.areEqual(p, Problem.NoModel.INSTANCE)) {
                return new BannerCopy(UiTextKt.tr(R.string.banner_no_model, new Object[0]), UiTextKt.tr(R.string.banner_no_model_detail, new Object[0]), UiTextKt.tr(R.string.add, new Object[0]));
            }
            if (Intrinsics.areEqual(p, Problem.NotificationsOff.INSTANCE)) {
                return new BannerCopy(UiTextKt.tr(R.string.banner_notif_off, new Object[0]), UiTextKt.tr(R.string.banner_notif_off_detail, new Object[0]), UiTextKt.tr(R.string.allow, new Object[0]));
            }
            if (!(p instanceof Problem.AttentionLowered)) {
                if (Intrinsics.areEqual(p, Problem.FocusMayLeak.INSTANCE)) {
                    return new BannerCopy(UiTextKt.tr(R.string.banner_focus, new Object[0]), UiTextKt.tr(R.string.banner_focus_detail, new Object[0]), UiTextKt.tr(R.string.learn_more, new Object[0]));
                }
                throw new NoWhenBranchMatchedException();
            }
            Problem.AttentionLowered attentionLowered = (Problem.AttentionLowered) p;
            bannerCopy = new BannerCopy(headsUpTitle(attentionLowered), headsUpBody(attentionLowered) + StringUtils.LF + headsUpPath(attentionLowered), getHEADS_UP_ACTION());
        }
        return bannerCopy;
    }

    public final Explanation explain(Problem p, String androidRelease) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
        if (Intrinsics.areEqual(p, Problem.SystemTooOld.INSTANCE)) {
            return new Explanation(UiTextKt.tr(R.string.explain_too_old, new Object[0]), UiTextKt.tr(R.string.explain_too_old_body, androidRelease), null, null, null, 16, null);
        }
        if (p instanceof Problem.PhoneHelper) {
            return new Explanation(PhoneSetupCopy.INSTANCE.getTITLE(), PhoneSetupCopy.INSTANCE.getINTRO(), PhoneSetupCopy.INSTANCE.getDEGRADED_ACTION(), Fix.OpenPhoneSetup, null, 16, null);
        }
        if (!(p instanceof Problem.Accessibility)) {
            if (Intrinsics.areEqual(p, Problem.NoModel.INSTANCE)) {
                return new Explanation(UiTextKt.tr(R.string.explain_no_model, new Object[0]), UiTextKt.tr(R.string.explain_no_model_body, new Object[0]), UiTextKt.tr(R.string.add, new Object[0]), Fix.AddModel, null, 16, null);
            }
            if (Intrinsics.areEqual(p, Problem.FocusMayLeak.INSTANCE)) {
                return new Explanation(UiTextKt.tr(R.string.explain_focus, new Object[0]), UiTextKt.tr(R.string.explain_focus_body, androidRelease), null, null, null, 16, null);
            }
            if (p instanceof Problem.AttentionLowered) {
                Problem.AttentionLowered attentionLowered = (Problem.AttentionLowered) p;
                return new Explanation(headsUpTitle(attentionLowered), headsUpBody(attentionLowered) + "\n\n" + headsUpPath(attentionLowered), getHEADS_UP_ACTION(), headsUpFix(attentionLowered), null, 16, null);
            }
            if (!Intrinsics.areEqual(p, Problem.NotificationsOff.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            return new Explanation(UiTextKt.tr(R.string.explain_notif, new Object[0]), UiTextKt.tr(R.string.explain_notif_body, new Object[0]), UiTextKt.tr(R.string.allow, new Object[0]), Fix.AllowNotifications, null, 16, null);
        }
        Problem.Accessibility accessibility = (Problem.Accessibility) p;
        int i = WhenMappings.$EnumSwitchMapping$0[accessibility.getState().ordinal()];
        if (i == 1) {
            throw new IllegalStateException("not a problem".toString());
        }
        if (i == 2) {
            return new Explanation(UiTextKt.tr(R.string.explain_a11y_off, new Object[0]), UiTextKt.tr(accessibility.getRestrictedSettings() ? R.string.explain_a11y_restricted_off_body : R.string.explain_a11y_off_body, new Object[0]), UiTextKt.tr(R.string.chat_go_settings, new Object[0]), Fix.OpenAccessibility, accessibility.getRestrictedSettings() ? TuplesKt.to(PhoneSetupCopy.INSTANCE.getAPP_INFO(), Fix.OpenAppInfo) : null);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (accessibility.getUserLocked()) {
            return new Explanation(UiTextKt.tr(R.string.banner_a11y_locked, new Object[0]), UiTextKt.tr(R.string.banner_a11y_locked_detail, new Object[0]), null, null, null, 16, null);
        }
        if (accessibility.getRestrictedSettings()) {
            return new Explanation(UiTextKt.tr(R.string.banner_a11y_not_running, new Object[0]), UiTextKt.tr(R.string.explain_a11y_restricted_body, new Object[0]), PhoneSetupCopy.INSTANCE.getAPP_INFO(), Fix.OpenAppInfo, null, 16, null);
        }
        return new Explanation(UiTextKt.tr(R.string.banner_a11y_not_running, new Object[0]), UiTextKt.tr(R.string.explain_a11y_not_running_body, new Object[0]), UiTextKt.tr(R.string.chat_go_settings, new Object[0]), Fix.OpenAccessibility, null, 16, null);
    }

    public final String sandboxCommand(String command, boolean network) {
        Intrinsics.checkNotNullParameter(command, "command");
        return sandboxLine(UiTextKt.tr(R.string.sandbox_command_prefix, new Object[0]), command, 40, network);
    }

    public final String sandboxScript(boolean network) {
        String str;
        String strTr = UiTextKt.tr(R.string.sandbox_script, new Object[0]);
        if (network) {
            str = " · " + getSANDBOX_ONLINE();
        } else {
            str = "";
        }
        return strTr + str;
    }

    public final String sandboxProgress(String text, boolean network) {
        Intrinsics.checkNotNullParameter(text, "text");
        return sandboxLine("", text, 60, network);
    }

    public final String getSANDBOX_ONLINE() {
        return UiTextKt.tr(R.string.sandbox_online, new Object[0]);
    }

    public final String getRUNTIME_PREPARING() {
        return UiTextKt.tr(R.string.runtime_preparing, new Object[0]);
    }

    private final String sandboxLine(String prefix, String text, int max, boolean network) {
        String str;
        String strCleanProgress$app_release = BridgeProtocol.INSTANCE.cleanProgress$app_release(new Regex("\\s+").replace(text, StringUtils.SPACE));
        if (strCleanProgress$app_release.codePointCount(0, strCleanProgress$app_release.length()) > max) {
            String strSubstring = strCleanProgress$app_release.substring(0, strCleanProgress$app_release.offsetByCodePoints(0, max));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strCleanProgress$app_release = strSubstring + "…";
        }
        if (network) {
            str = " · " + getSANDBOX_ONLINE();
        } else {
            str = "";
        }
        return prefix + strCleanProgress$app_release + str;
    }
}
