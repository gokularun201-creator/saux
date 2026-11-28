package com.wangzan101.mika.calls;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bv\b\u0087\b\u0018\u00002\u00020\u0001B«\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0018\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u00102\u001a\u00020\u0003\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b4\u00105J\b\u0010h\u001a\u00020\tH\u0016J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\u0005HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0011HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010GJ\u0010\u0010t\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010JJ\u000b\u0010u\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\u000f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0018HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u0003HÆ\u0003J\t\u0010~\u001a\u00020\u0003HÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010GJ\n\u0010\u008d\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J´\u0003\u0010\u008f\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u00102\u001a\u00020\u00032\n\b\u0002\u00103\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0003\u0010\u0090\u0001J\u0015\u0010\u0091\u0001\u001a\u00020\u00032\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b>\u0010=R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00107R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bB\u0010=R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00107R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010H\u001a\u0004\bF\u0010GR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010K\u001a\u0004\bI\u0010JR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bL\u0010=R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00107R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0018¢\u0006\b\n\u0000\u001a\u0004\bR\u0010NR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00107R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00107R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00107R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00107R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00107R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00107R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u00107R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u00107R\u0013\u0010'\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b[\u0010=R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u00107R\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u00107R\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u00107R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u00107R\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u00107R\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u00107R\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u00107R\u0013\u0010/\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bc\u0010=R\u0013\u00100\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bd\u0010=R\u0015\u00101\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010H\u001a\u0004\be\u0010GR\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u00107R\u0013\u00103\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bg\u0010=¨\u0006\u0094\u0001"}, d2 = {"Lcom/wangzan101/mika/calls/CallRuntimeState;", "", "prepared", "", "phase", "Lcom/wangzan101/mika/calls/CallPhase;", "direction", "Lcom/wangzan101/mika/calls/CallDirection;", "callId", "", "number", "aiActive", "voiceStage", "Lcom/wangzan101/mika/calls/CallVoiceStage;", "detail", "pendingAutoAnswer", "autoAnswerStage", "Lcom/wangzan101/mika/calls/CallAutoAnswerStage;", "autoAnswerRemainingSeconds", "", "autoAnswerPauseRemainingSeconds", "", "autoAnswerBlockedReason", "liveTranscript", "", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", "activeTask", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "historyWriteFailed", "simOptions", "Lcom/wangzan101/mika/calls/CallSim;", "shellConnected", "notificationsAvailable", "audioReady", "serviceReady", "deviceReady", "manualReady", "dialReady", "autoAnswerReady", "audioDetail", "canAnswer", "canHangUp", "canTakeOver", "canSendDtmf", "dtmfBusy", "backgroundStandbyRunning", "backgroundStandbyStarting", "backgroundStandbyBlockedReason", "lockedDialRequestId", "lockedDialRemainingSeconds", "lockedDialPreparing", "lockedDialDetail", "<init>", "(ZLcom/wangzan101/mika/calls/CallPhase;Lcom/wangzan101/mika/calls/CallDirection;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/calls/CallVoiceStage;Ljava/lang/String;ZLcom/wangzan101/mika/calls/CallAutoAnswerStage;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/calls/CallTaskBrief;ZLjava/util/List;ZZZZZZZZLjava/lang/String;ZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)V", "getPrepared", "()Z", "getPhase", "()Lcom/wangzan101/mika/calls/CallPhase;", "getDirection", "()Lcom/wangzan101/mika/calls/CallDirection;", "getCallId", "()Ljava/lang/String;", "getNumber", "getAiActive", "getVoiceStage", "()Lcom/wangzan101/mika/calls/CallVoiceStage;", "getDetail", "getPendingAutoAnswer", "getAutoAnswerStage", "()Lcom/wangzan101/mika/calls/CallAutoAnswerStage;", "getAutoAnswerRemainingSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAutoAnswerPauseRemainingSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAutoAnswerBlockedReason", "getLiveTranscript", "()Ljava/util/List;", "getActiveTask", "()Lcom/wangzan101/mika/calls/CallTaskBrief;", "getHistoryWriteFailed", "getSimOptions", "getShellConnected", "getNotificationsAvailable", "getAudioReady", "getServiceReady", "getDeviceReady", "getManualReady", "getDialReady", "getAutoAnswerReady", "getAudioDetail", "getCanAnswer", "getCanHangUp", "getCanTakeOver", "getCanSendDtmf", "getDtmfBusy", "getBackgroundStandbyRunning", "getBackgroundStandbyStarting", "getBackgroundStandbyBlockedReason", "getLockedDialRequestId", "getLockedDialRemainingSeconds", "getLockedDialPreparing", "getLockedDialDetail", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "copy", "(ZLcom/wangzan101/mika/calls/CallPhase;Lcom/wangzan101/mika/calls/CallDirection;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/calls/CallVoiceStage;Ljava/lang/String;ZLcom/wangzan101/mika/calls/CallAutoAnswerStage;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/calls/CallTaskBrief;ZLjava/util/List;ZZZZZZZZLjava/lang/String;ZZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)Lcom/wangzan101/mika/calls/CallRuntimeState;", "equals", "other", "hashCode", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallRuntimeState {
    public static final int $stable = 8;
    private final CallTaskBrief activeTask;
    private final boolean aiActive;
    private final String audioDetail;
    private final boolean audioReady;
    private final String autoAnswerBlockedReason;
    private final Long autoAnswerPauseRemainingSeconds;
    private final boolean autoAnswerReady;
    private final Integer autoAnswerRemainingSeconds;
    private final CallAutoAnswerStage autoAnswerStage;
    private final String backgroundStandbyBlockedReason;
    private final boolean backgroundStandbyRunning;
    private final boolean backgroundStandbyStarting;
    private final String callId;
    private final boolean canAnswer;
    private final boolean canHangUp;
    private final boolean canSendDtmf;
    private final boolean canTakeOver;
    private final String detail;
    private final boolean deviceReady;
    private final boolean dialReady;
    private final CallDirection direction;
    private final boolean dtmfBusy;
    private final boolean historyWriteFailed;
    private final List<CallTranscriptLine> liveTranscript;
    private final String lockedDialDetail;
    private final boolean lockedDialPreparing;
    private final Integer lockedDialRemainingSeconds;
    private final String lockedDialRequestId;
    private final boolean manualReady;
    private final boolean notificationsAvailable;
    private final String number;
    private final boolean pendingAutoAnswer;
    private final CallPhase phase;
    private final boolean prepared;
    private final boolean serviceReady;
    private final boolean shellConnected;
    private final List<CallSim> simOptions;
    private final CallVoiceStage voiceStage;

    public CallRuntimeState() {
        this(false, null, null, null, null, false, null, null, false, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, false, null, null, null, false, null, -1, 63, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPrepared() {
        return this.prepared;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CallAutoAnswerStage getAutoAnswerStage() {
        return this.autoAnswerStage;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getAutoAnswerRemainingSeconds() {
        return this.autoAnswerRemainingSeconds;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getAutoAnswerPauseRemainingSeconds() {
        return this.autoAnswerPauseRemainingSeconds;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAutoAnswerBlockedReason() {
        return this.autoAnswerBlockedReason;
    }

    public final List<CallTranscriptLine> component14() {
        return this.liveTranscript;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final CallTaskBrief getActiveTask() {
        return this.activeTask;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getHistoryWriteFailed() {
        return this.historyWriteFailed;
    }

    public final List<CallSim> component17() {
        return this.simOptions;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShellConnected() {
        return this.shellConnected;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getNotificationsAvailable() {
        return this.notificationsAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CallPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getAudioReady() {
        return this.audioReady;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getServiceReady() {
        return this.serviceReady;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getDeviceReady() {
        return this.deviceReady;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getManualReady() {
        return this.manualReady;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getDialReady() {
        return this.dialReady;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getAutoAnswerReady() {
        return this.autoAnswerReady;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getAudioDetail() {
        return this.audioDetail;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getCanAnswer() {
        return this.canAnswer;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getCanHangUp() {
        return this.canHangUp;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getCanTakeOver() {
        return this.canTakeOver;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CallDirection getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final boolean getCanSendDtmf() {
        return this.canSendDtmf;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final boolean getDtmfBusy() {
        return this.dtmfBusy;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final boolean getBackgroundStandbyRunning() {
        return this.backgroundStandbyRunning;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final boolean getBackgroundStandbyStarting() {
        return this.backgroundStandbyStarting;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getBackgroundStandbyBlockedReason() {
        return this.backgroundStandbyBlockedReason;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getLockedDialRequestId() {
        return this.lockedDialRequestId;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Integer getLockedDialRemainingSeconds() {
        return this.lockedDialRemainingSeconds;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final boolean getLockedDialPreparing() {
        return this.lockedDialPreparing;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getLockedDialDetail() {
        return this.lockedDialDetail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAiActive() {
        return this.aiActive;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CallVoiceStage getVoiceStage() {
        return this.voiceStage;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPendingAutoAnswer() {
        return this.pendingAutoAnswer;
    }

    public final CallRuntimeState copy(boolean prepared, CallPhase phase, CallDirection direction, String callId, String number, boolean aiActive, CallVoiceStage voiceStage, String detail, boolean pendingAutoAnswer, CallAutoAnswerStage autoAnswerStage, Integer autoAnswerRemainingSeconds, Long autoAnswerPauseRemainingSeconds, String autoAnswerBlockedReason, List<CallTranscriptLine> liveTranscript, CallTaskBrief activeTask, boolean historyWriteFailed, List<CallSim> simOptions, boolean shellConnected, boolean notificationsAvailable, boolean audioReady, boolean serviceReady, boolean deviceReady, boolean manualReady, boolean dialReady, boolean autoAnswerReady, String audioDetail, boolean canAnswer, boolean canHangUp, boolean canTakeOver, boolean canSendDtmf, boolean dtmfBusy, boolean backgroundStandbyRunning, boolean backgroundStandbyStarting, String backgroundStandbyBlockedReason, String lockedDialRequestId, Integer lockedDialRemainingSeconds, boolean lockedDialPreparing, String lockedDialDetail) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(autoAnswerStage, "autoAnswerStage");
        Intrinsics.checkNotNullParameter(liveTranscript, "liveTranscript");
        Intrinsics.checkNotNullParameter(simOptions, "simOptions");
        return new CallRuntimeState(prepared, phase, direction, callId, number, aiActive, voiceStage, detail, pendingAutoAnswer, autoAnswerStage, autoAnswerRemainingSeconds, autoAnswerPauseRemainingSeconds, autoAnswerBlockedReason, liveTranscript, activeTask, historyWriteFailed, simOptions, shellConnected, notificationsAvailable, audioReady, serviceReady, deviceReady, manualReady, dialReady, autoAnswerReady, audioDetail, canAnswer, canHangUp, canTakeOver, canSendDtmf, dtmfBusy, backgroundStandbyRunning, backgroundStandbyStarting, backgroundStandbyBlockedReason, lockedDialRequestId, lockedDialRemainingSeconds, lockedDialPreparing, lockedDialDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallRuntimeState)) {
            return false;
        }
        CallRuntimeState callRuntimeState = (CallRuntimeState) other;
        return this.prepared == callRuntimeState.prepared && this.phase == callRuntimeState.phase && this.direction == callRuntimeState.direction && Intrinsics.areEqual(this.callId, callRuntimeState.callId) && Intrinsics.areEqual(this.number, callRuntimeState.number) && this.aiActive == callRuntimeState.aiActive && this.voiceStage == callRuntimeState.voiceStage && Intrinsics.areEqual(this.detail, callRuntimeState.detail) && this.pendingAutoAnswer == callRuntimeState.pendingAutoAnswer && this.autoAnswerStage == callRuntimeState.autoAnswerStage && Intrinsics.areEqual(this.autoAnswerRemainingSeconds, callRuntimeState.autoAnswerRemainingSeconds) && Intrinsics.areEqual(this.autoAnswerPauseRemainingSeconds, callRuntimeState.autoAnswerPauseRemainingSeconds) && Intrinsics.areEqual(this.autoAnswerBlockedReason, callRuntimeState.autoAnswerBlockedReason) && Intrinsics.areEqual(this.liveTranscript, callRuntimeState.liveTranscript) && Intrinsics.areEqual(this.activeTask, callRuntimeState.activeTask) && this.historyWriteFailed == callRuntimeState.historyWriteFailed && Intrinsics.areEqual(this.simOptions, callRuntimeState.simOptions) && this.shellConnected == callRuntimeState.shellConnected && this.notificationsAvailable == callRuntimeState.notificationsAvailable && this.audioReady == callRuntimeState.audioReady && this.serviceReady == callRuntimeState.serviceReady && this.deviceReady == callRuntimeState.deviceReady && this.manualReady == callRuntimeState.manualReady && this.dialReady == callRuntimeState.dialReady && this.autoAnswerReady == callRuntimeState.autoAnswerReady && Intrinsics.areEqual(this.audioDetail, callRuntimeState.audioDetail) && this.canAnswer == callRuntimeState.canAnswer && this.canHangUp == callRuntimeState.canHangUp && this.canTakeOver == callRuntimeState.canTakeOver && this.canSendDtmf == callRuntimeState.canSendDtmf && this.dtmfBusy == callRuntimeState.dtmfBusy && this.backgroundStandbyRunning == callRuntimeState.backgroundStandbyRunning && this.backgroundStandbyStarting == callRuntimeState.backgroundStandbyStarting && Intrinsics.areEqual(this.backgroundStandbyBlockedReason, callRuntimeState.backgroundStandbyBlockedReason) && Intrinsics.areEqual(this.lockedDialRequestId, callRuntimeState.lockedDialRequestId) && Intrinsics.areEqual(this.lockedDialRemainingSeconds, callRuntimeState.lockedDialRemainingSeconds) && this.lockedDialPreparing == callRuntimeState.lockedDialPreparing && Intrinsics.areEqual(this.lockedDialDetail, callRuntimeState.lockedDialDetail);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.prepared) * 31) + this.phase.hashCode()) * 31;
        CallDirection callDirection = this.direction;
        int iHashCode2 = (iHashCode + (callDirection == null ? 0 : callDirection.hashCode())) * 31;
        String str = this.callId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.number;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.aiActive)) * 31;
        CallVoiceStage callVoiceStage = this.voiceStage;
        int iHashCode5 = (iHashCode4 + (callVoiceStage == null ? 0 : callVoiceStage.hashCode())) * 31;
        String str3 = this.detail;
        int iHashCode6 = (((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.pendingAutoAnswer)) * 31) + this.autoAnswerStage.hashCode()) * 31;
        Integer num = this.autoAnswerRemainingSeconds;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.autoAnswerPauseRemainingSeconds;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.autoAnswerBlockedReason;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.liveTranscript.hashCode()) * 31;
        CallTaskBrief callTaskBrief = this.activeTask;
        int iHashCode10 = (((((((((((((((((((((iHashCode9 + (callTaskBrief == null ? 0 : callTaskBrief.hashCode())) * 31) + Boolean.hashCode(this.historyWriteFailed)) * 31) + this.simOptions.hashCode()) * 31) + Boolean.hashCode(this.shellConnected)) * 31) + Boolean.hashCode(this.notificationsAvailable)) * 31) + Boolean.hashCode(this.audioReady)) * 31) + Boolean.hashCode(this.serviceReady)) * 31) + Boolean.hashCode(this.deviceReady)) * 31) + Boolean.hashCode(this.manualReady)) * 31) + Boolean.hashCode(this.dialReady)) * 31) + Boolean.hashCode(this.autoAnswerReady)) * 31;
        String str5 = this.audioDetail;
        int iHashCode11 = (((((((((((((((iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.canAnswer)) * 31) + Boolean.hashCode(this.canHangUp)) * 31) + Boolean.hashCode(this.canTakeOver)) * 31) + Boolean.hashCode(this.canSendDtmf)) * 31) + Boolean.hashCode(this.dtmfBusy)) * 31) + Boolean.hashCode(this.backgroundStandbyRunning)) * 31) + Boolean.hashCode(this.backgroundStandbyStarting)) * 31;
        String str6 = this.backgroundStandbyBlockedReason;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.lockedDialRequestId;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num2 = this.lockedDialRemainingSeconds;
        int iHashCode14 = (((iHashCode13 + (num2 == null ? 0 : num2.hashCode())) * 31) + Boolean.hashCode(this.lockedDialPreparing)) * 31;
        String str8 = this.lockedDialDetail;
        return iHashCode14 + (str8 != null ? str8.hashCode() : 0);
    }

    public CallRuntimeState(boolean z, CallPhase phase, CallDirection callDirection, String str, String str2, boolean z2, CallVoiceStage callVoiceStage, String str3, boolean z3, CallAutoAnswerStage autoAnswerStage, Integer num, Long l, String str4, List<CallTranscriptLine> liveTranscript, CallTaskBrief callTaskBrief, boolean z4, List<CallSim> simOptions, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str5, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, String str6, String str7, Integer num2, boolean z20, String str8) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(autoAnswerStage, "autoAnswerStage");
        Intrinsics.checkNotNullParameter(liveTranscript, "liveTranscript");
        Intrinsics.checkNotNullParameter(simOptions, "simOptions");
        this.prepared = z;
        this.phase = phase;
        this.direction = callDirection;
        this.callId = str;
        this.number = str2;
        this.aiActive = z2;
        this.voiceStage = callVoiceStage;
        this.detail = str3;
        this.pendingAutoAnswer = z3;
        this.autoAnswerStage = autoAnswerStage;
        this.autoAnswerRemainingSeconds = num;
        this.autoAnswerPauseRemainingSeconds = l;
        this.autoAnswerBlockedReason = str4;
        this.liveTranscript = liveTranscript;
        this.activeTask = callTaskBrief;
        this.historyWriteFailed = z4;
        this.simOptions = simOptions;
        this.shellConnected = z5;
        this.notificationsAvailable = z6;
        this.audioReady = z7;
        this.serviceReady = z8;
        this.deviceReady = z9;
        this.manualReady = z10;
        this.dialReady = z11;
        this.autoAnswerReady = z12;
        this.audioDetail = str5;
        this.canAnswer = z13;
        this.canHangUp = z14;
        this.canTakeOver = z15;
        this.canSendDtmf = z16;
        this.dtmfBusy = z17;
        this.backgroundStandbyRunning = z18;
        this.backgroundStandbyStarting = z19;
        this.backgroundStandbyBlockedReason = str6;
        this.lockedDialRequestId = str7;
        this.lockedDialRemainingSeconds = num2;
        this.lockedDialPreparing = z20;
        this.lockedDialDetail = str8;
    }

    public final boolean getPrepared() {
        return this.prepared;
    }

    public /* synthetic */ CallRuntimeState(boolean z, CallPhase callPhase, CallDirection callDirection, String str, String str2, boolean z2, CallVoiceStage callVoiceStage, String str3, boolean z3, CallAutoAnswerStage callAutoAnswerStage, Integer num, Long l, String str4, List list, CallTaskBrief callTaskBrief, boolean z4, List list2, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str5, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, String str6, String str7, Integer num2, boolean z20, String str8, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? CallPhase.IDLE : callPhase, (i & 4) != 0 ? null : callDirection, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : callVoiceStage, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? CallAutoAnswerStage.OFF : callAutoAnswerStage, (i & 1024) != 0 ? null : num, (i & 2048) != 0 ? null : l, (i & 4096) != 0 ? null : str4, (i & 8192) != 0 ? CollectionsKt.emptyList() : list, (i & 16384) != 0 ? null : callTaskBrief, (i & 32768) != 0 ? false : z4, (i & 65536) != 0 ? CollectionsKt.emptyList() : list2, (i & 131072) != 0 ? false : z5, (i & 262144) != 0 ? false : z6, (i & 524288) != 0 ? false : z7, (i & 1048576) != 0 ? false : z8, (i & 2097152) != 0 ? false : z9, (i & 4194304) != 0 ? false : z10, (i & 8388608) != 0 ? false : z11, (i & 16777216) != 0 ? false : z12, (i & 33554432) != 0 ? null : str5, (i & 67108864) != 0 ? false : z13, (i & 134217728) != 0 ? false : z14, (i & 268435456) != 0 ? false : z15, (i & 536870912) != 0 ? false : z16, (i & 1073741824) != 0 ? false : z17, (i & Integer.MIN_VALUE) != 0 ? false : z18, (i2 & 1) != 0 ? false : z19, (i2 & 2) != 0 ? null : str6, (i2 & 4) != 0 ? null : str7, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? false : z20, (i2 & 32) != 0 ? null : str8);
    }

    public final CallPhase getPhase() {
        return this.phase;
    }

    public final CallDirection getDirection() {
        return this.direction;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final String getNumber() {
        return this.number;
    }

    public final boolean getAiActive() {
        return this.aiActive;
    }

    public final CallVoiceStage getVoiceStage() {
        return this.voiceStage;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final boolean getPendingAutoAnswer() {
        return this.pendingAutoAnswer;
    }

    public final CallAutoAnswerStage getAutoAnswerStage() {
        return this.autoAnswerStage;
    }

    public final Integer getAutoAnswerRemainingSeconds() {
        return this.autoAnswerRemainingSeconds;
    }

    public final Long getAutoAnswerPauseRemainingSeconds() {
        return this.autoAnswerPauseRemainingSeconds;
    }

    public final String getAutoAnswerBlockedReason() {
        return this.autoAnswerBlockedReason;
    }

    public final List<CallTranscriptLine> getLiveTranscript() {
        return this.liveTranscript;
    }

    public final CallTaskBrief getActiveTask() {
        return this.activeTask;
    }

    public final boolean getHistoryWriteFailed() {
        return this.historyWriteFailed;
    }

    public final List<CallSim> getSimOptions() {
        return this.simOptions;
    }

    public final boolean getShellConnected() {
        return this.shellConnected;
    }

    public final boolean getNotificationsAvailable() {
        return this.notificationsAvailable;
    }

    public final boolean getAudioReady() {
        return this.audioReady;
    }

    public final boolean getServiceReady() {
        return this.serviceReady;
    }

    public final boolean getDeviceReady() {
        return this.deviceReady;
    }

    public final boolean getManualReady() {
        return this.manualReady;
    }

    public final boolean getDialReady() {
        return this.dialReady;
    }

    public final boolean getAutoAnswerReady() {
        return this.autoAnswerReady;
    }

    public final String getAudioDetail() {
        return this.audioDetail;
    }

    public final boolean getCanAnswer() {
        return this.canAnswer;
    }

    public final boolean getCanHangUp() {
        return this.canHangUp;
    }

    public final boolean getCanTakeOver() {
        return this.canTakeOver;
    }

    public final boolean getCanSendDtmf() {
        return this.canSendDtmf;
    }

    public final boolean getDtmfBusy() {
        return this.dtmfBusy;
    }

    public final boolean getBackgroundStandbyRunning() {
        return this.backgroundStandbyRunning;
    }

    public final boolean getBackgroundStandbyStarting() {
        return this.backgroundStandbyStarting;
    }

    public final String getBackgroundStandbyBlockedReason() {
        return this.backgroundStandbyBlockedReason;
    }

    public final String getLockedDialRequestId() {
        return this.lockedDialRequestId;
    }

    public final Integer getLockedDialRemainingSeconds() {
        return this.lockedDialRemainingSeconds;
    }

    public final boolean getLockedDialPreparing() {
        return this.lockedDialPreparing;
    }

    public final String getLockedDialDetail() {
        return this.lockedDialDetail;
    }

    public String toString() {
        return "CallRuntimeState(prepared=" + this.prepared + ", phase=" + this.phase + ", direction=" + this.direction + ", aiActive=" + this.aiActive + ", pendingAutoAnswer=" + this.pendingAutoAnswer + ")";
    }
}
