package com.wangzan101.mika.selfcheck.ui;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.selfcheck.Advice;
import com.wangzan101.mika.core.selfcheck.CheckResult;
import com.wangzan101.mika.core.selfcheck.CheckStatus;
import com.wangzan101.mika.core.selfcheck.SelfCheck;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelfCheckScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/selfcheck/ui/SelfCheckCopy;", "", "<init>", "()V", "name", "", "c", "Lcom/wangzan101/mika/core/selfcheck/SelfCheck;", NotificationCompat.CATEGORY_STATUS, "s", "Lcom/wangzan101/mika/core/selfcheck/CheckStatus;", "line", "r", "Lcom/wangzan101/mika/core/selfcheck/CheckResult;", "advice", "a", "Lcom/wangzan101/mika/core/selfcheck/Advice;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelfCheckCopy {
    public static final int $stable = 0;
    public static final SelfCheckCopy INSTANCE = new SelfCheckCopy();

    /* JADX INFO: compiled from: SelfCheckScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SelfCheck.values().length];
            try {
                iArr[SelfCheck.DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelfCheck.PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelfCheck.HELPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SelfCheck.VIRTUAL_DISPLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SelfCheck.APP_LAUNCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SelfCheck.SCREEN_READING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SelfCheck.ACTIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SelfCheck.STAYS_ALIVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SelfCheck.MAIN_SCREEN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SelfCheck.BROWSER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SelfCheck.SANDBOX.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SelfCheck.APP_COPIES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CheckStatus.values().length];
            try {
                iArr2[CheckStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CheckStatus.Running.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CheckStatus.Pass.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CheckStatus.Partial.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CheckStatus.Fail.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CheckStatus.Skipped.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Advice.values().length];
            try {
                iArr3[Advice.PhoneTooOld.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[Advice.NoWirelessDebugging.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[Advice.PhoneControlUnavailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[Advice.TurnOnAccessibility.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[Advice.RestartAccessibility.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[Advice.AllowNotifications.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[Advice.AllowBattery.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[Advice.SetUpPhoneControl.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[Advice.DisplayFailed.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[Advice.FocusShared.ordinal()] = 10;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[Advice.LaunchFailed.ordinal()] = 11;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[Advice.OpenedOnMainScreen.ordinal()] = 12;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[Advice.SettingsInUse.ordinal()] = 13;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[Advice.ReadFailed.ordinal()] = 14;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[Advice.BlankFrames.ordinal()] = 15;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[Advice.ActionFailed.ordinal()] = 16;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[Advice.FramesStopped.ordinal()] = 17;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[Advice.MainScreenChanged.ordinal()] = 18;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[Advice.NoWebView.ordinal()] = 19;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[Advice.WebFailed.ordinal()] = 20;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[Advice.SandboxUnsupported.ordinal()] = 21;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr3[Advice.SandboxNotPrepared.ordinal()] = 22;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr3[Advice.SandboxFailed.ordinal()] = 23;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr3[Advice.TimedOut.ordinal()] = 24;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr3[Advice.Error.ordinal()] = 25;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr3[Advice.OutOfTime.ordinal()] = 26;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr3[Advice.Cancelled.ordinal()] = 27;
            } catch (NoSuchFieldError unused45) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private SelfCheckCopy() {
    }

    public final String name(SelfCheck c) {
        int i;
        Intrinsics.checkNotNullParameter(c, "c");
        switch (WhenMappings.$EnumSwitchMapping$0[c.ordinal()]) {
            case 1:
                i = R.string.selfcheck_check_device;
                break;
            case 2:
                i = R.string.selfcheck_check_permissions;
                break;
            case 3:
                i = R.string.selfcheck_check_helper;
                break;
            case 4:
                i = R.string.selfcheck_check_display;
                break;
            case 5:
                i = R.string.selfcheck_check_launch;
                break;
            case 6:
                i = R.string.selfcheck_check_reading;
                break;
            case 7:
                i = R.string.selfcheck_check_actions;
                break;
            case 8:
                i = R.string.selfcheck_check_alive;
                break;
            case 9:
                i = R.string.selfcheck_check_main;
                break;
            case 10:
                i = R.string.selfcheck_check_browser;
                break;
            case 11:
                i = R.string.selfcheck_check_sandbox;
                break;
            case 12:
                i = R.string.selfcheck_check_copies;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String status(CheckStatus s) {
        int i;
        Intrinsics.checkNotNullParameter(s, "s");
        switch (WhenMappings.$EnumSwitchMapping$1[s.ordinal()]) {
            case 1:
                i = R.string.selfcheck_status_pending;
                break;
            case 2:
                i = R.string.selfcheck_status_running;
                break;
            case 3:
                i = R.string.selfcheck_status_pass;
                break;
            case 4:
                i = R.string.selfcheck_status_partial;
                break;
            case 5:
                i = R.string.selfcheck_status_fail;
                break;
            case 6:
                i = R.string.selfcheck_status_skipped;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String line(CheckResult r) {
        int i;
        Intrinsics.checkNotNullParameter(r, "r");
        SelfCheck blockedBy = r.getBlockedBy();
        if (blockedBy != null) {
            return UiTextKt.tr(R.string.selfcheck_line_needs, INSTANCE.name(blockedBy));
        }
        Advice advice = r.getAdvice();
        if (advice != null) {
            return INSTANCE.advice(advice);
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[r.getStatus().ordinal()];
        if (i2 == 1) {
            i = R.string.selfcheck_line_pending;
        } else if (i2 == 2) {
            i = R.string.selfcheck_line_running;
        } else if (i2 == 3) {
            i = R.string.selfcheck_line_pass;
        } else {
            i = R.string.selfcheck_line_other;
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String advice(Advice a) {
        int i;
        Intrinsics.checkNotNullParameter(a, "a");
        switch (WhenMappings.$EnumSwitchMapping$2[a.ordinal()]) {
            case 1:
                i = R.string.selfcheck_advice_too_old;
                break;
            case 2:
                i = R.string.selfcheck_advice_no_wireless;
                break;
            case 3:
                i = R.string.selfcheck_advice_phone_unavailable;
                break;
            case 4:
                i = R.string.selfcheck_advice_a11y_off;
                break;
            case 5:
                i = R.string.selfcheck_advice_a11y_restart;
                break;
            case 6:
                i = R.string.selfcheck_advice_notifications;
                break;
            case 7:
                i = R.string.selfcheck_advice_battery;
                break;
            case 8:
                i = R.string.selfcheck_advice_setup;
                break;
            case 9:
                i = R.string.selfcheck_advice_display;
                break;
            case 10:
                i = R.string.selfcheck_advice_focus;
                break;
            case 11:
                i = R.string.selfcheck_advice_launch;
                break;
            case 12:
                i = R.string.selfcheck_advice_on_main;
                break;
            case 13:
                i = R.string.selfcheck_advice_settings_in_use;
                break;
            case 14:
                i = R.string.selfcheck_advice_read;
                break;
            case 15:
                i = R.string.selfcheck_advice_blank;
                break;
            case 16:
                i = R.string.selfcheck_advice_action;
                break;
            case 17:
                i = R.string.selfcheck_advice_frames;
                break;
            case 18:
                i = R.string.selfcheck_advice_main;
                break;
            case 19:
                i = R.string.selfcheck_advice_no_webview;
                break;
            case 20:
                i = R.string.selfcheck_advice_web;
                break;
            case 21:
                i = R.string.selfcheck_advice_sandbox_unsupported;
                break;
            case 22:
                i = R.string.selfcheck_advice_sandbox_not_prepared;
                break;
            case 23:
                i = R.string.selfcheck_advice_sandbox_failed;
                break;
            case 24:
                i = R.string.selfcheck_advice_timeout;
                break;
            case 25:
                i = R.string.selfcheck_advice_error;
                break;
            case 26:
                i = R.string.selfcheck_advice_out_of_time;
                break;
            case 27:
                i = R.string.selfcheck_advice_cancelled;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }
}
