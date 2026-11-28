package com.wangzan101.mika.voicecall;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskLinesKt;
import com.wangzan101.mika.core.frontdesk.DeskReport;
import com.wangzan101.mika.frontdesk.DeskNotifier;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VoiceCallCopy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f\u001a\u000e\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u000e\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"voiceCallErrorText", "", "error", "Lcom/wangzan101/mika/voicecall/VoiceCallError;", "voiceCallEndText", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/voicecall/EndReason;", "idleMinutes", "", "VOICECALL_IDLE_CUE", "voiceCallStatusText", "state", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "deskReportSpeech", "report", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "typedDeskResult", "result", "Lkotlinx/serialization/json/JsonObject;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallCopyKt {
    public static final String VOICECALL_IDLE_CUE = "The call has been quiet for a while. In one short sentence, ask whether the user is still there and say you will hang up soon if you hear nothing. Do not call any tool.";

    /* JADX INFO: compiled from: VoiceCallCopy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[VoiceCallError.values().length];
            try {
                iArr[VoiceCallError.Auth.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VoiceCallError.ConnectTimeout.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VoiceCallError.Disconnected.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VoiceCallError.RateLimited.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VoiceCallError.Provider.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VoiceCallError.MicSilent.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VoiceCallError.AudioFocus.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VoiceCallError.Playback.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VoiceCallError.Busy.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EndReason.values().length];
            try {
                iArr2[EndReason.Hangup.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EndReason.Notification.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EndReason.IncomingCall.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EndReason.Idle.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EndReason.Background.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final String voiceCallErrorText(VoiceCallError error) {
        int i;
        Intrinsics.checkNotNullParameter(error, "error");
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
                i = R.string.voicecall_error_auth;
                break;
            case 2:
                i = R.string.voicecall_error_timeout;
                break;
            case 3:
                i = R.string.voicecall_error_disconnected;
                break;
            case 4:
                i = R.string.voicecall_error_rate_limited;
                break;
            case 5:
                i = R.string.voicecall_error_provider;
                break;
            case 6:
                i = R.string.voicecall_error_mic_silent;
                break;
            case 7:
                i = R.string.voicecall_error_audio_focus;
                break;
            case 8:
                i = R.string.voicecall_error_playback;
                break;
            case 9:
                i = R.string.voicecall_error_busy;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public static final String voiceCallEndText(EndReason reason, int i) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i2 = WhenMappings.$EnumSwitchMapping$1[reason.ordinal()];
        if (i2 == 1) {
            return UiTextKt.tr(R.string.voicecall_ended_hangup, new Object[0]);
        }
        if (i2 == 2) {
            return UiTextKt.tr(R.string.voicecall_ended_notification, new Object[0]);
        }
        if (i2 == 3) {
            return UiTextKt.tr(R.string.voicecall_ended_incoming, new Object[0]);
        }
        if (i2 == 4) {
            return UiTextKt.tr(R.string.voicecall_ended_idle, Integer.valueOf(i));
        }
        if (i2 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(R.string.voicecall_ended_background, new Object[0]);
    }

    public static /* synthetic */ String voiceCallEndText$default(EndReason endReason, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return voiceCallEndText(endReason, i);
    }

    public static final String voiceCallStatusText(VoiceCallState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Intrinsics.areEqual(state, VoiceCallState.Connecting.INSTANCE)) {
            return UiTextKt.tr(R.string.voicecall_status_connecting, new Object[0]);
        }
        if (Intrinsics.areEqual(state, VoiceCallState.MicCheck.INSTANCE)) {
            return UiTextKt.tr(R.string.voicecall_status_mic_check, new Object[0]);
        }
        if (state instanceof VoiceCallState.Active) {
            return UiTextKt.tr(R.string.voicecall_status_active, new Object[0]);
        }
        if (state instanceof VoiceCallState.Ended) {
            VoiceCallState.Ended ended = (VoiceCallState.Ended) state;
            return voiceCallEndText(ended.getReason(), ended.getIdleMinutes());
        }
        if (state instanceof VoiceCallState.Failed) {
            return voiceCallErrorText(((VoiceCallState.Failed) state).getError());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String deskReportSpeech(DeskReport report) {
        Intrinsics.checkNotNullParameter(report, "report");
        return UiTextKt.tr(R.string.voicecall_desk_report, report.getTitle(), StringsKt.take(DeskNotifier.INSTANCE.line(report.getEvent()), DeskLinesKt.DESK_RESULT_MAX_CHARS));
    }

    public static final String typedDeskResult(JsonObject result) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = result.get(NotificationCompat.CATEGORY_STATUS);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String content = jsonPrimitive != null ? jsonPrimitive.getContent() : null;
        if (content != null && ((iHashCode = content.hashCode()) == -1897185151 ? content.equals("started") : iHashCode == -985818912 ? content.equals("already_dispatched") : !(iHashCode != -948696717 || !content.equals("queued")))) {
            return UiTextKt.tr(R.string.voicecall_task_running, new Object[0]);
        }
        return UiTextKt.tr(R.string.voicecall_task_failed, new Object[0]);
    }
}
