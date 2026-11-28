package com.wangzan101.mika.calls;

import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.provider.ContactsContract;
import android.telecom.Call;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.voice.cascade.CallUse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: CallStateOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\u0010\f\u001a)\u0010\r\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\u0010\u000f\u001a\u001e\u0010\u0010\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0000\u001a\u001c\u0010\u0014\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0000\u001a\f\u0010\u0017\u001a\u00020\u000b*\u00020\u0002H\u0000\u001a\u0016\u0010\u0018\u001a\u00020\u000b*\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0000\u001a\u001a\u0010\u001a\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u001c\u001a\u0017\u0010\u001d\u001a\r\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u001f0\u001e*\u00020\u0002H\u0000\u001a\u0014\u0010 \u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0012H\u0000\u001a\u0013\u0010!\u001a\u0004\u0018\u00010\u000b*\u00020\u0002H\u0000¢\u0006\u0002\u0010\"\u001a\u001b\u0010#\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0006H\u0000¢\u0006\u0002\u0010$\u001a\u0014\u0010%\u001a\u00020\u000b*\u00020\u00022\u0006\u0010&\u001a\u00020'H\u0000\u001a\u001c\u0010(\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0012H\u0000\u001a\u0012\u0010*\u001a\u00020\u0001*\u00020\u0002H\u0080@¢\u0006\u0002\u0010+\u001a\u001b\u0010,\u001a\u0004\u0018\u00010-*\u00020\u00022\u0006\u0010.\u001a\u00020/H\u0000¢\u0006\u0002\u00100\u001a\u0014\u00101\u001a\u00020\u0006*\u00020\u00022\u0006\u0010&\u001a\u00020\u0012H\u0000¨\u00062"}, d2 = {"publish", "", "Lcom/wangzan101/mika/calls/CallRuntime;", "report", "Lcom/wangzan101/mika/calls/CallActionResult;", "message", "", "autoAnswerBlocker", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "notificationReady", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallConfig;Ljava/lang/Boolean;)Ljava/lang/String;", "prerequisite", "ignoreWork", "(Lcom/wangzan101/mika/calls/CallRuntime;ZLjava/lang/Boolean;)Ljava/lang/String;", "isCurrentCall", "target", "Lcom/wangzan101/mika/calls/CallRuntime$Tracked;", "expectedCallId", "isPendingAutoAnswer", "w", "Lcom/wangzan101/mika/calls/CallRuntime$Work;", "hasContactsAccess", "confirmedStranger", "t", "isUnsavedNumber", "number", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "liveCalls", "", "Lkotlin/jvm/internal/EnhancedNullability;", "confirmedEnded", "managedCallPresent", "(Lcom/wangzan101/mika/calls/CallRuntime;)Ljava/lang/Boolean;", "isEmergency", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;)Ljava/lang/Boolean;", "carrierCall", NotificationCompat.CATEGORY_CALL, "Landroid/telecom/Call;", "matchesOutgoing", "tracked", "readSims", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscription", "", "handle", "Landroid/telecom/PhoneAccountHandle;", "(Lcom/wangzan101/mika/calls/CallRuntime;Landroid/telecom/PhoneAccountHandle;)Ljava/lang/Integer;", "callEndMessage", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallStateOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStateOpsKt$readSims$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallStateOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStateOpsKt", f = "CallStateOps.kt", i = {}, l = {226}, m = "readSims", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallStateOpsKt.readSims(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0191  */
    /* JADX WARN: Code duplicated, block: B:236:0x031a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0416  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0177  */
    public static final void publish(CallRuntime callRuntime) {
        Integer numValueOf;
        Long lValueOf;
        String str;
        CallAutoAnswerStage callAutoAnswerStage;
        CallPhase phase;
        CallDirection callDirection;
        String str2;
        CallVoiceStage voiceStage;
        boolean z;
        LockedDialGate.Ticket ticket;
        CallTaskBinding taskBinding;
        String standbyStartError;
        Long autoDelayEndsAt;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        callRuntime.getDtmf().invalidate();
        CallConfig value = callRuntime.getSettings().getState().getValue();
        boolean enabled = value.getEnabled();
        List<CallRuntime.Tracked> listLiveCalls = enabled ? liveCalls(callRuntime) : CollectionsKt.emptyList();
        CallRuntime.Tracked tracked = (CallRuntime.Tracked) CollectionsKt.firstOrNull((List) listLiveCalls);
        CallRuntime.Tracked tracked2 = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) listLiveCalls);
        String id = tracked2 != null ? tracked2.getId() : null;
        if (!Intrinsics.areEqual(id, callRuntime.getLiveTranscriptCallId())) {
            callRuntime.setLiveTranscriptCallId$app_release(id);
            callRuntime.getLiveTranscript$app_release().clear();
        }
        CallRuntime.Work work = callRuntime.getWork();
        if (!enabled) {
            work = null;
        }
        boolean z2 = enabled && callRuntime.getNotifications().ready();
        boolean z3 = tracked != null && work != null && isPendingAutoAnswer(callRuntime, work, tracked) && listLiveCalls.size() == 1;
        if (work == null || (autoDelayEndsAt = work.getAutoDelayEndsAt()) == null) {
            numValueOf = null;
        } else {
            autoDelayEndsAt.longValue();
            if (!z3) {
                autoDelayEndsAt = null;
            }
            if (autoDelayEndsAt != null) {
                Long lValueOf2 = Long.valueOf(autoDelayEndsAt.longValue() - SystemClock.elapsedRealtime());
                if (lValueOf2.longValue() <= 0) {
                    lValueOf2 = null;
                }
                if (lValueOf2 != null) {
                    numValueOf = Integer.valueOf((int) ((lValueOf2.longValue() + ((long) 999)) / ((long) 1000)));
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
        }
        if (enabled && value.getAutoAnswer()) {
            Long lValueOf3 = Long.valueOf(CallPolicy.INSTANCE.autoAnswerPauseRemainingMs(value, System.currentTimeMillis()));
            if (lValueOf3.longValue() <= 0) {
                lValueOf3 = null;
            }
            if (lValueOf3 != null) {
                lValueOf = Long.valueOf(((lValueOf3.longValue() - 1) / 1000) + 1);
            } else {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        boolean z4 = enabled && value.getAutoAnswer() && CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), false, 2, null);
        String strAutoAnswerBlocker = (enabled && value.getAutoAnswer()) ? autoAnswerBlocker(callRuntime, value, Boolean.valueOf(z2)) : null;
        if (enabled && value.getAutoAnswer()) {
            if (!CallStandbyOpsKt.userUnlocked(callRuntime)) {
                standbyStartError = "手机重启后须先由机主解锁";
            } else if (!z4) {
                standbyStartError = "请允许后台待命通知";
            } else if (strAutoAnswerBlocker != null) {
                str = strAutoAnswerBlocker;
            } else if (lValueOf != null) {
                standbyStartError = "自动接听已暂停";
            } else if ((callRuntime.getStandbyStarting() && callRuntime.getStandbyIncomingRequested()) || CallStandbyOpsKt.isIncomingStandbyRunning(callRuntime)) {
                str = null;
            } else {
                standbyStartError = callRuntime.getStandbyStartError();
                if (standbyStartError == null) {
                    standbyStartError = "请在电话页面启动后台待命";
                }
            }
            str = standbyStartError;
        } else {
            str = null;
        }
        if (!enabled || !value.getAutoAnswer()) {
            strAutoAnswerBlocker = null;
        } else if (strAutoAnswerBlocker == null) {
            if (CallStandbyOpsKt.canAutomaticallyAnswerHere(callRuntime)) {
                strAutoAnswerBlocker = null;
            } else {
                strAutoAnswerBlocker = str == null ? "后台待命正在启动" : str;
            }
        }
        if (numValueOf != null) {
            callAutoAnswerStage = CallAutoAnswerStage.COUNTDOWN;
        } else if (z3) {
            callAutoAnswerStage = CallAutoAnswerStage.PREPARING;
        } else if (work != null && work.getAutomatic() && work.getAnswerSent() && work.getStopReason().getValue() == null && !work.getAiActive()) {
            callAutoAnswerStage = CallAutoAnswerStage.ANSWERING;
        } else if (!enabled || !value.getAutoAnswer()) {
            callAutoAnswerStage = CallAutoAnswerStage.OFF;
        } else if (lValueOf != null) {
            callAutoAnswerStage = CallAutoAnswerStage.PAUSED;
        } else if (strAutoAnswerBlocker != null) {
            callAutoAnswerStage = CallAutoAnswerStage.BLOCKED;
        } else if (!listLiveCalls.isEmpty() || work != null || callRuntime.getUnobservedManagedCall()) {
            callAutoAnswerStage = CallAutoAnswerStage.BUSY;
        } else {
            callAutoAnswerStage = CallAutoAnswerStage.STANDBY;
        }
        CallAutoAnswerStage callAutoAnswerStage2 = callAutoAnswerStage;
        CallVoiceProfile callVoiceProfileActiveVoiceProfile = CallVoiceOpsKt.activeVoiceProfile(callRuntime);
        boolean z5 = callVoiceProfileActiveVoiceProfile.getCredentialsConfigured() && callVoiceProfileActiveVoiceProfile.getConnectionTested();
        boolean z6 = enabled && callRuntime.getArmed() && callRuntime.getShell() != null && callRuntime.getAudioReady();
        boolean z7 = z6 && z5 && prerequisite(callRuntime, true, Boolean.valueOf(z2)) == null;
        boolean z8 = z7 && !callRuntime.getSims$app_release().isEmpty();
        boolean z9 = z7 && value.getAudioVerified() && CallStandbyService.Companion.notificationsAvailable$app_release$default(CallStandbyService.INSTANCE, callRuntime.getApp(), false, 2, null) && value.getHasIncomingSelection() && (value.getIncomingScope() != IncomingScope.STRANGERS || hasContactsAccess(callRuntime)) && !(value.getIncomingScope() == IncomingScope.TYPES && ScreenAccessibility.INSTANCE.getInstance().getValue() == null);
        MutableStateFlow<CallRuntimeState> mutable$app_release = callRuntime.getMutable$app_release();
        boolean z10 = enabled && callRuntime.getArmed() && !callRuntime.getConfiguring();
        if (tracked == null || (phase = tracked.getPhase()) == null) {
            if ((work != null ? work.getDirection() : null) == CallDirection.OUTGOING) {
                phase = CallPhase.DIALING;
            } else {
                phase = (enabled && callRuntime.getUnobservedManagedCall()) ? CallPhase.UNKNOWN : CallPhase.IDLE;
            }
        }
        CallPhase callPhase = phase;
        if (tracked != null && (direction = tracked.getDirection()) != null) {
            callDirection = direction;
        } else if (work != null) {
            CallDirection direction = work.getDirection();
            callDirection = direction;
        } else {
            callDirection = null;
        }
        CallRuntime.Tracked tracked3 = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) listLiveCalls);
        String id2 = tracked3 != null ? tracked3.getId() : null;
        if (tracked != null && (requestedNumber = tracked.getNumber()) != null) {
            str2 = requestedNumber;
        } else if (work != null) {
            String requestedNumber = work.getRequestedNumber();
            str2 = requestedNumber;
        } else {
            str2 = null;
        }
        boolean z11 = work != null && work.getAiActive();
        if (work == null) {
            voiceStage = null;
        } else {
            CallRuntime.Work work2 = work.getAiActive() ? work : null;
            if (work2 != null) {
                voiceStage = work2.getVoiceStage();
            } else {
                voiceStage = null;
            }
        }
        String detail = (enabled && callRuntime.getUnobservedManagedCall() && tracked == null) ? "Android 正在通话，但 Mika 尚未收到该通话的回调" : callRuntime.getDetail();
        String str3 = callAutoAnswerStage2 == CallAutoAnswerStage.BLOCKED ? strAutoAnswerBlocker : null;
        List list = CollectionsKt.toList(callRuntime.getLiveTranscript$app_release());
        CallTaskBrief callTaskBriefVisibleFor = (tracked2 == null || (taskBinding = tracked2.getTaskBinding()) == null) ? null : taskBinding.visibleFor(tracked2.getCall(), tracked2.getService().tracks$app_release(tracked2.getCall()), carrierCall(callRuntime, tracked2.getCall()));
        boolean zBooleanValue = callRuntime.getRecords().getWriteFailed().getValue().booleanValue();
        List<CallRuntime.CarrierSim> sims$app_release = callRuntime.getSims$app_release();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sims$app_release, 10));
        Iterator<T> it = sims$app_release.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallRuntime.CarrierSim) it.next()).getInfo());
        }
        ArrayList arrayList2 = arrayList;
        boolean z12 = callRuntime.getShell() != null;
        boolean z13 = enabled && callRuntime.getAudioReady();
        String audioDetail = callRuntime.getAudioDetail();
        if (enabled) {
            if ((tracked != null ? tracked.getPhase() : null) == CallPhase.RINGING && tracked.getDirection() == CallDirection.INCOMING && !tracked.getSuppressed() && listLiveCalls.size() == 1 && ((work == null || (work.getTrack() == tracked && !work.getAnswerSent() && work.getStopReason().getValue() == null)) && prerequisite(callRuntime, true, Boolean.valueOf(z2)) == null && carrierCall(callRuntime, tracked.getCall()))) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z14 = enabled && callRuntime.getArmed() && tracked != null && tracked.getPhase() != CallPhase.DISCONNECTING && listLiveCalls.size() == 1 && carrierCall(callRuntime, tracked.getCall());
        boolean z15 = work != null && work.getStopReason().getValue() == null;
        boolean z16 = enabled && tracked != null && tracked.getPhase() == CallPhase.ACTIVE && listLiveCalls.size() == 1 && tracked.getService().tracks$app_release(tracked.getCall()) && carrierCall(callRuntime, tracked.getCall());
        boolean busy = callRuntime.getDtmf().getBusy();
        boolean zIsIncomingStandbyRunning = CallStandbyOpsKt.isIncomingStandbyRunning(callRuntime);
        boolean z17 = callRuntime.getStandbyStarting() && callRuntime.getStandbyIncomingRequested();
        CallRuntime.PendingLockedDial lockedDial = callRuntime.getLockedDial();
        String id3 = (lockedDial == null || (ticket = lockedDial.getTicket()) == null) ? null : ticket.getId();
        CallRuntime.PendingLockedDial lockedDial2 = callRuntime.getLockedDial();
        Integer numValueOf2 = lockedDial2 != null ? Integer.valueOf(CallLockedDialKt.remainingSeconds(callRuntime, lockedDial2)) : null;
        CallRuntime.PendingLockedDial lockedDial3 = callRuntime.getLockedDial();
        mutable$app_release.setValue(new CallRuntimeState(z10, callPhase, callDirection, id2, str2, z11, voiceStage, detail, z3, callAutoAnswerStage2, numValueOf, lValueOf, str3, list, callTaskBriefVisibleFor, zBooleanValue, arrayList2, z12, z2, z13, z5, z6, z7, z8, z9, audioDetail, z, z14, z15, z16, busy, zIsIncomingStandbyRunning, z17, str, id3, numValueOf2, lockedDial3 != null && lockedDial3.getClaimed(), callRuntime.getLockedDialDetail()));
        MutableStateFlow<Long> changes$app_release = callRuntime.getChanges$app_release();
        changes$app_release.setValue(Long.valueOf(changes$app_release.getValue().longValue() + 1));
    }

    public static final CallActionResult report(CallRuntime callRuntime, String message) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        callRuntime.setDetail$app_release(message);
        publish(callRuntime);
        return callRuntime.fail$app_release(message);
    }

    public static /* synthetic */ String autoAnswerBlocker$default(CallRuntime callRuntime, CallConfig callConfig, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return autoAnswerBlocker(callRuntime, callConfig, bool);
    }

    public static final String autoAnswerBlocker(CallRuntime callRuntime, CallConfig config, Boolean bool) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.getAudioVerified()) {
            return "请先确认当前模式的双向通话音频";
        }
        if (config.getIncomingScope() == IncomingScope.STRANGERS && !hasContactsAccess(callRuntime)) {
            return callRuntime.getApp().getString(R.string.calls_strangers_note);
        }
        if (!config.getHasIncomingSelection()) {
            return config.getIncomingScope() == IncomingScope.TYPES ? callRuntime.getApp().getString(R.string.calls_pick_types) : "自动接听名单为空";
        }
        if (config.getIncomingScope() == IncomingScope.TYPES && ScreenAccessibility.INSTANCE.getInstance().getValue() == null) {
            return callRuntime.getApp().getString(R.string.calls_type_accessibility);
        }
        String strPrerequisite = prerequisite(callRuntime, true, bool);
        if (strPrerequisite != null) {
            return strPrerequisite;
        }
        if (callRuntime.getAudioReady()) {
            return null;
        }
        String audioDetail = callRuntime.getAudioDetail();
        return audioDetail == null ? "设备通话音频尚未准备好" : audioDetail;
    }

    public static /* synthetic */ String prerequisite$default(CallRuntime callRuntime, boolean z, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        return prerequisite(callRuntime, z, bool);
    }

    public static final String prerequisite(CallRuntime callRuntime, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (!callRuntime.getSettings().getState().getValue().getEnabled()) {
            return "AI 电话已关闭";
        }
        if (callRuntime.getConfiguring()) {
            return "AI 电话正在配置";
        }
        if (!callRuntime.getArmed() || !callRuntime.getAccess().hasPhonePermissions()) {
            return "请先准备 AI 电话";
        }
        if (callRuntime.getShell() == null) {
            return "Mika 内置助手未连接";
        }
        if (callRuntime.getStandardCalls$app_release() && callRuntime.getCascade$app_release().blocker(CallUse.Phone) != null) {
            return "请先在语音设置里选好通话的听写、朗读和思考模型";
        }
        if (!CallVoiceOpsKt.activeVoiceProfile(callRuntime).getCredentialsConfigured()) {
            return "请先配置实时语音凭据";
        }
        if (!CallVoiceOpsKt.activeVoiceProfile(callRuntime).getConnectionTested()) {
            return "请先测试实时语音连接";
        }
        if (!(bool != null ? bool.booleanValue() : callRuntime.getNotifications().ready())) {
            return "请允许 AI 电话通知，以便取消或接管";
        }
        if (!z) {
            CallRuntime.Work work = callRuntime.getWork();
            if ((work != null ? work.getDirection() : null) == CallDirection.OUTGOING) {
                return "已在处理另一通电话";
            }
        }
        return null;
    }

    public static final boolean isCurrentCall(CallRuntime callRuntime, CallRuntime.Tracked target, String str) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        return CollectionsKt.singleOrNull((List) liveCalls(callRuntime)) == target && (str == null || Intrinsics.areEqual(target.getId(), str));
    }

    public static final boolean isPendingAutoAnswer(CallRuntime callRuntime, CallRuntime.Work w, CallRuntime.Tracked target) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(target, "target");
        return w.getAutomatic() && w.getTrack() == target && target.getPhase() == CallPhase.RINGING && !target.getSuppressed() && !w.getAnswerSent() && w.getStopReason().getValue() == null;
    }

    public static final boolean hasContactsAccess(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return callRuntime.getApp().checkSelfPermission("android.permission.READ_CONTACTS") == 0;
    }

    public static final boolean confirmedStranger(CallRuntime callRuntime, CallRuntime.Tracked tracked) {
        String contactDisplayName;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        return (tracked != null ? tracked.getUnsavedNumber() : null) != null && Intrinsics.areEqual(tracked.getUnsavedNumber(), tracked.getNumber()) && hasContactsAccess(callRuntime) && (Build.VERSION.SDK_INT < 30 || (contactDisplayName = tracked.getCall().getDetails().getContactDisplayName()) == null || StringsKt.isBlank(contactDisplayName));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStateOpsKt$isUnsavedNumber$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallStateOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStateOpsKt$isUnsavedNumber$2", f = "CallStateOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $number;
        final /* synthetic */ CallRuntime $this_isUnsavedNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_isUnsavedNumber = callRuntime;
            this.$number = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_isUnsavedNumber, this.$number, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            if (!CallStateOpsKt.hasContactsAccess(this.$this_isUnsavedNumber)) {
                return Boxing.boxBoolean(false);
            }
            try {
                Cursor cursorQuery = this.$this_isUnsavedNumber.getApp().getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.ENTERPRISE_CONTENT_FILTER_URI, Uri.encode(this.$number)), new String[]{"_id"}, null, null, null);
                if (cursorQuery != null) {
                    Cursor cursor = cursorQuery;
                    try {
                        boolean z2 = !cursor.moveToFirst();
                        CloseableKt.closeFinally(cursor, null);
                        if (z2) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(cursor, th);
                            throw th2;
                        }
                    }
                }
            } catch (RuntimeException unused) {
            }
            return Boxing.boxBoolean(z);
        }
    }

    public static final Object isUnsavedNumber(CallRuntime callRuntime, String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(callRuntime, str, null), continuation);
    }

    public static final List<CallRuntime.Tracked> liveCalls(CallRuntime callRuntime) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Collection<CallRuntime.Tracked> collectionValues = callRuntime.getTracked$app_release().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((CallRuntime.Tracked) obj).getCall().getState() != 7) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean confirmedEnded(CallRuntime callRuntime, CallRuntime.Tracked t) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(t, "t");
        return t.getCall().getState() == 7 || (!callRuntime.getTracked$app_release().containsKey(t.getCall()) && Intrinsics.areEqual((Object) managedCallPresent(callRuntime), (Object) false));
    }

    public static final Boolean managedCallPresent(CallRuntime callRuntime) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            TelecomManager telecom$app_release = callRuntime.getTelecom$app_release();
            objM9749constructorimpl = Result.m9749constructorimpl(telecom$app_release != null ? Boolean.valueOf(telecom$app_release.isInManagedCall()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public static final Boolean isEmergency(CallRuntime callRuntime, String number) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(number, "number");
        try {
            Result.Companion companion = Result.INSTANCE;
            TelephonyManager telephony$app_release = callRuntime.getTelephony$app_release();
            objM9749constructorimpl = Result.m9749constructorimpl(telephony$app_release != null ? Boolean.valueOf(telephony$app_release.isEmergencyNumber(number)) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public static final boolean carrierCall(CallRuntime callRuntime, Call call) {
        String strIncomingNumber;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(call, "call");
        Call.Details details = call.getDetails();
        if (details == null || details.getVideoState() != 0 || (details.getCallProperties() & 3397) != 0 || call.getParent() != null) {
            return false;
        }
        List<Call> children = call.getChildren();
        Intrinsics.checkNotNullExpressionValue(children, "getChildren(...)");
        if (!children.isEmpty()) {
            return false;
        }
        Uri handle = details.getHandle();
        if (handle == null) {
            strIncomingNumber = null;
        } else if (!Intrinsics.areEqual(handle.getScheme(), "tel") || (strIncomingNumber = CallPolicy.INSTANCE.incomingNumber(handle.getSchemeSpecificPart())) == null) {
            return false;
        }
        PhoneAccountHandle accountHandle = details.getAccountHandle();
        if (accountHandle == null || subscription(callRuntime, accountHandle) == null) {
            return false;
        }
        return strIncomingNumber == null || Intrinsics.areEqual((Object) isEmergency(callRuntime, strIncomingNumber), (Object) false);
    }

    public static final boolean matchesOutgoing(CallRuntime callRuntime, CallRuntime.Work w, CallRuntime.Tracked tracked) {
        Object objM9749constructorimpl;
        Bundle intentExtras;
        PhoneAccountHandle handle;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(w, "w");
        Intrinsics.checkNotNullParameter(tracked, "tracked");
        OutgoingCallMatch outgoingCallMatch = OutgoingCallMatch.INSTANCE;
        String requestedNumber = w.getRequestedNumber();
        String number = tracked.getNumber();
        CallDirection direction = tracked.getDirection();
        CallRuntime.CarrierSim sim = w.getSim();
        boolean z = false;
        if (sim != null && (handle = sim.getHandle()) != null) {
            Call.Details details = tracked.getCall().getDetails();
            if (Intrinsics.areEqual(handle, details != null ? details.getAccountHandle() : null)) {
                z = true;
            }
        }
        String id = w.getId();
        try {
            Result.Companion companion = Result.INSTANCE;
            Call.Details details2 = tracked.getCall().getDetails();
            objM9749constructorimpl = Result.m9749constructorimpl((details2 == null || (intentExtras = details2.getIntentExtras()) == null) ? null : intentExtras.getString(CallRuntime.TOKEN));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return outgoingCallMatch.matches(requestedNumber, number, direction, z, id, (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallStateOpsKt$readSims$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallStateOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/calls/CallRuntime$CarrierSim;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallStateOpsKt$readSims$2", f = "CallStateOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CallRuntime.CarrierSim>>, Object> {
        final /* synthetic */ CallRuntime $this_readSims;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08552(CallRuntime callRuntime, Continuation<? super C08552> continuation) {
            super(2, continuation);
            this.$this_readSims = callRuntime;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08552 c08552 = new C08552(this.$this_readSims, continuation);
            c08552.L$0 = obj;
            return c08552;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CallRuntime.CarrierSim>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<CallRuntime.CarrierSim>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<CallRuntime.CarrierSim>> continuation) {
            return ((C08552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x009f A[Catch: all -> 0x0106, TryCatch #0 {all -> 0x0106, blocks: (B:5:0x0010, B:7:0x0018, B:42:0x0101, B:8:0x001e, B:9:0x0046, B:11:0x004c, B:13:0x005c, B:15:0x0062, B:18:0x0069, B:20:0x0082, B:22:0x0088, B:24:0x0090, B:28:0x009a, B:32:0x00b8, B:31:0x009f, B:34:0x00c8, B:35:0x00cd, B:36:0x00df, B:38:0x00e5, B:40:0x00fa, B:41:0x00fe), top: B:52:0x0010 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            ArrayList arrayListEmptyList;
            SubscriptionInfo activeSubscriptionInfo;
            String str;
            String string;
            String strTake;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CallRuntime callRuntime = this.$this_readSims;
            try {
                Result.Companion companion = Result.INSTANCE;
                TelecomManager telecom$app_release = callRuntime.getTelecom$app_release();
                if (telecom$app_release == null) {
                    arrayListEmptyList = CollectionsKt.emptyList();
                } else {
                    PhoneAccountHandle defaultOutgoingPhoneAccount = telecom$app_release.getDefaultOutgoingPhoneAccount("tel");
                    SubscriptionManager subscriptionManager = (SubscriptionManager) callRuntime.getApp().getSystemService(SubscriptionManager.class);
                    List<PhoneAccountHandle> callCapablePhoneAccounts = telecom$app_release.getCallCapablePhoneAccounts();
                    Intrinsics.checkNotNullExpressionValue(callCapablePhoneAccounts, "getCallCapablePhoneAccounts(...)");
                    ArrayList arrayList = new ArrayList();
                    for (PhoneAccountHandle phoneAccountHandle : callCapablePhoneAccounts) {
                        Intrinsics.checkNotNull(phoneAccountHandle);
                        Integer numSubscription = CallStateOpsKt.subscription(callRuntime, phoneAccountHandle);
                        Object carrierSim = null;
                        if (numSubscription != null) {
                            int iIntValue = numSubscription.intValue();
                            if (subscriptionManager != null && (activeSubscriptionInfo = subscriptionManager.getActiveSubscriptionInfo(iIntValue)) != null) {
                                String str2 = "sim-" + iIntValue;
                                CharSequence displayName = activeSubscriptionInfo.getDisplayName();
                                if (displayName == null || (string = displayName.toString()) == null || (strTake = StringsKt.take(string, 80)) == null) {
                                    str = "SIM " + (activeSubscriptionInfo.getSimSlotIndex() + 1);
                                } else {
                                    String str3 = strTake;
                                    if (!StringsKt.isBlank(str3)) {
                                        carrierSim = str3;
                                    }
                                    str = (String) carrierSim;
                                    if (str == null) {
                                        str = "SIM " + (activeSubscriptionInfo.getSimSlotIndex() + 1);
                                    }
                                }
                                carrierSim = new CallRuntime.CarrierSim(new CallSim(str2, str, Intrinsics.areEqual(phoneAccountHandle, defaultOutgoingPhoneAccount)), phoneAccountHandle);
                            }
                        }
                        if (carrierSim != null) {
                            arrayList.add(carrierSim);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        if (hashSet.add(((CallRuntime.CarrierSim) obj2).getInfo().getId())) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayListEmptyList = arrayList2;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(arrayListEmptyList);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9755isFailureimpl(objM9749constructorimpl) ? CollectionsKt.emptyList() : objM9749constructorimpl;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object readSims(CallRuntime callRuntime, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        List<CallRuntime.CarrierSim> listEmptyList;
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
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            if (callRuntime.getAccess().hasPhonePermissions()) {
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C08552 c08552 = new C08552(callRuntime, null);
                anonymousClass1.L$0 = callRuntime;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, c08552, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            callRuntime.setSims$app_release(listEmptyList);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        callRuntime = (CallRuntime) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objWithContext);
        listEmptyList = (List) objWithContext;
        callRuntime.setSims$app_release(listEmptyList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    public static final Integer subscription(CallRuntime callRuntime, PhoneAccountHandle handle) {
        Object objM9749constructorimpl;
        Integer numValueOf;
        TelephonyManager telephonyManagerCreateForPhoneAccountHandle;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(handle, "handle");
        try {
            Result.Companion companion = Result.INSTANCE;
            TelephonyManager telephony$app_release = callRuntime.getTelephony$app_release();
            if (telephony$app_release == null || (telephonyManagerCreateForPhoneAccountHandle = telephony$app_release.createForPhoneAccountHandle(handle)) == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(telephonyManagerCreateForPhoneAccountHandle.getSubscriptionId());
                if (numValueOf.intValue() < 0) {
                    numValueOf = null;
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public static final String callEndMessage(CallRuntime callRuntime, CallRuntime.Tracked call) {
        DisconnectCause disconnectCause;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(call, "call");
        Call.Details details = call.getCall().getDetails();
        Integer numValueOf = (details == null || (disconnectCause = details.getDisconnectCause()) == null) ? null : Integer.valueOf(disconnectCause.getCode());
        if (numValueOf != null && numValueOf.intValue() == 7) {
            return "对方占线，通话已结束";
        }
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 8)) {
            return "Android 报告通话失败";
        }
        return (numValueOf != null && numValueOf.intValue() == 5) ? "来电未接" : "通话已结束";
    }
}
