package com.wangzan101.mika.calls;

import android.os.SystemClock;
import android.telecom.Call;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CallTelecomEvents.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u001c\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¨\u0006\u0011"}, d2 = {"onCallAdded", "", "Lcom/wangzan101/mika/calls/CallRuntime;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/calls/MikaInCallService;", NotificationCompat.CATEGORY_CALL, "Landroid/telecom/Call;", "onCallChanged", "onCallerLabelEvent", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "maybeStartAutoAnswer", "onCallRemoved", "onTelecomMuteChanged", "muted", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallTelecomEventsKt {
    public static final void onCallAdded(CallRuntime callRuntime, MikaInCallService service, Call call) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(call, "call");
        callRuntime.setUnobservedManagedCall$app_release(false);
        LinkedHashMap<Call, CallRuntime.Tracked> tracked$app_release = callRuntime.getTracked$app_release();
        if (tracked$app_release.get(call) == null) {
            tracked$app_release.put(call, new CallRuntime.Tracked(call, service));
        }
        onCallChanged(callRuntime, service, call);
    }

    public static final void onCallChanged(CallRuntime callRuntime, MikaInCallService service, Call call) {
        CallRuntime.PendingLockedDial lockedDial;
        CallRuntime.Work work;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(call, "call");
        CallRuntime.Tracked tracked = callRuntime.getTracked$app_release().get(call);
        if (tracked != null) {
            if (tracked.getService() != service) {
                tracked = null;
            }
            if (tracked == null) {
                return;
            }
            if (call.getState() == 7) {
                tracked.getTaskBinding().end();
            }
            if (tracked.getPhase() == CallPhase.RINGING && tracked.getInitialRingPolicy() == null) {
                tracked.setInitialRingPolicy(callRuntime.getSettings().getState().getValue());
                tracked.setRingObservedAt(SystemClock.elapsedRealtime());
                tracked.setRingUptime(SystemClock.uptimeMillis());
                tracked.setRingObservedWallMs(System.currentTimeMillis());
                if (callRuntime.getAutoPauseWriting() || !CallStandbyOpsKt.canAutomaticallyAnswerHere(callRuntime)) {
                    tracked.setAutoTried(true);
                }
            }
            List<CallRuntime.Tracked> listLiveCalls = CallStateOpsKt.liveCalls(callRuntime);
            if (!listLiveCalls.isEmpty() && (lockedDial = callRuntime.getLockedDial()) != null) {
                CallRuntime.Work work2 = callRuntime.getWork();
                CallRuntime.PendingLockedDial pendingLockedDial = ((work2 != null ? work2.getLockedDialTicket() : null) == lockedDial.getTicket() && (work = callRuntime.getWork()) != null && work.getPlaced()) ? null : lockedDial;
                if (pendingLockedDial != null) {
                    CallLockedDialKt.finishLockedDial$default(callRuntime, pendingLockedDial, "检测到另一通电话，未执行锁屏拨出", false, 4, null);
                }
            }
            if (listLiveCalls.size() > 1) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLiveCalls) {
                    if (((CallRuntime.Tracked) obj).getPhase() == CallPhase.RINGING) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((CallRuntime.Tracked) it.next()).setAutoTried(true);
                }
            }
            CallRuntime.Work work3 = callRuntime.getWork();
            if (work3 != null) {
                if (work3.getTrack() == null && work3.getPlaced() && CallStateOpsKt.matchesOutgoing(callRuntime, work3, tracked)) {
                    work3.setTrack(tracked);
                    tracked.getTaskBinding().bind(work3.getTask());
                }
                CallRuntime.Tracked track = work3.getTrack();
                if (track == tracked && work3.getDirection() == CallDirection.OUTGOING && SetsKt.setOf((Object[]) new Integer[]{1, 9, 4}).contains(Integer.valueOf(call.getState()))) {
                    if (work3.getLockedDialTicket() != null) {
                        callRuntime.setLockedDialDetail$app_release("Android 已确认锁屏拨出");
                    }
                    work3.getResult().complete(callRuntime.ok$app_release("Android 已确认拨号；是否接通请查看实时状态"));
                }
                if (listLiveCalls.size() > 1) {
                    CallWorkRunKt.cancelWork(callRuntime, "检测到多路通话，已交还系统拨号器");
                } else if (track == tracked && CallRuntime.INSTANCE.disconnected(call)) {
                    CallWorkRunKt.cancelWork(callRuntime, CallStateOpsKt.callEndMessage(callRuntime, tracked));
                } else if (track == tracked && work3.getDirection() == CallDirection.INCOMING && !work3.getAnswerSent() && tracked.getPhase() != CallPhase.RINGING) {
                    CallWorkRunKt.cancelWork(callRuntime, (tracked.getPhase() == CallPhase.ACTIVE || tracked.getPhase() == CallPhase.CONNECTING || tracked.getPhase() == CallPhase.HOLDING) ? "已由系统电话处理，AI 未介入" : "来电不再响铃，AI 未接听");
                } else if (track == tracked && work3.getDirection() == CallDirection.INCOMING && !work3.getAnswerSent() && (tracked.getDirection() != CallDirection.INCOMING || !CallStateOpsKt.carrierCall(callRuntime, tracked.getCall()))) {
                    CallWorkRunKt.cancelWork(callRuntime, "来电已变化，AI 未接听");
                } else if (track == tracked && work3.getAutomatic() && !work3.getAnswerSent() && !CallPolicy.callerAllowed$default(CallPolicy.INSTANCE, callRuntime.getSettings().getState().getValue(), tracked.getNumber(), 0L, tracked.getType(), CallStateOpsKt.confirmedStranger(callRuntime, tracked), 4, null)) {
                    CallWorkRunKt.cancelWork(callRuntime, "来电已不符合自动接听规则");
                } else if (track == tracked && tracked.getPhase() != CallPhase.ACTIVE && work3.getBridging()) {
                    CallWorkRunKt.cancelWork(callRuntime, "通话已切换，AI 音频已停止");
                }
            }
            CallStateOpsKt.publish(callRuntime);
            maybeStartAutoAnswer(callRuntime);
        }
    }

    public static final void onCallerLabelEvent(CallRuntime callRuntime, ScreenAccessibility service, AccessibilityEvent event) {
        CallRuntime.Tracked tracked;
        CallConfig initialRingPolicy;
        boolean z;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(event, "event");
        if (callRuntime.getTracked$app_release().isEmpty()) {
            return;
        }
        CallConfig value = callRuntime.getSettings().getState().getValue();
        if (value.getEnabled() && value.getAutoAnswer() && value.getIncomingScope() == IncomingScope.TYPES) {
            int eventType = event.getEventType();
            if ((eventType == 32 || eventType == 64 || eventType == 2048) && (tracked = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(callRuntime))) != null && (initialRingPolicy = tracked.getInitialRingPolicy()) != null && initialRingPolicy.getEnabled() && initialRingPolicy.getAutoAnswer() && initialRingPolicy.getIncomingScope() == IncomingScope.TYPES && tracked.getPhase() == CallPhase.RINGING && tracked.getDirection() == CallDirection.INCOMING && !tracked.getSuppressed() && event.getEventTime() >= tracked.getRingUptime() && tracked.getNumber() != null && CallStateOpsKt.carrierCall(callRuntime, tracked.getCall()) && !CallPolicy.INSTANCE.isBypassed(value, tracked.getNumber()) && !CallPolicy.INSTANCE.isBypassed(initialRingPolicy, tracked.getNumber())) {
                CallRuntime.Work work = callRuntime.getWork();
                if ((work == null || !work.getAutomatic() || work.getTrack() != tracked || work.getAnswerSent()) && (tracked.getAutoTried() || SystemClock.elapsedRealtime() - tracked.getRingObservedAt() > 8000)) {
                    return;
                }
                try {
                    if (tracked.getLabelService() != service) {
                        tracked.setLabelService(service);
                        tracked.setEvidence(new IncomingTypeEvidence());
                    }
                    IncomingCallLabels labelReader = tracked.getLabelReader();
                    if (labelReader == null) {
                        labelReader = new IncomingCallLabels(callRuntime.getApp());
                        tracked.setLabelReader(labelReader);
                    }
                    z = labelReader.read(service, event, tracked.getNumber(), tracked.getEvidence());
                } catch (RuntimeException unused) {
                    z = false;
                }
                if (z) {
                    onCallChanged(callRuntime, tracked.getService(), tracked.getCall());
                }
            }
        }
    }

    public static final void maybeStartAutoAnswer(CallRuntime callRuntime) {
        CallRuntime.Tracked tracked;
        CallConfig initialRingPolicy;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        if (callRuntime.getWork() != null || callRuntime.getLockedDial() != null || callRuntime.getAutoPauseWriting() || !CallStandbyOpsKt.canAutomaticallyAnswerHere(callRuntime) || (tracked = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(callRuntime))) == null || (initialRingPolicy = tracked.getInitialRingPolicy()) == null || tracked.getPhase() != CallPhase.RINGING || tracked.getDirection() != CallDirection.INCOMING || tracked.getSuppressed() || tracked.getAutoTried()) {
            return;
        }
        CallConfig value = callRuntime.getSettings().getState().getValue();
        boolean z = initialRingPolicy.getIncomingScope() == IncomingScope.STRANGERS || value.getIncomingScope() == IncomingScope.STRANGERS;
        if (CallPolicy.canStartAutoAnswer$default(CallPolicy.INSTANCE, initialRingPolicy, value, tracked.getNumber(), SystemClock.elapsedRealtime() - tracked.getRingObservedAt(), 0L, tracked.getRingObservedWallMs(), tracked.getType(), z, 16, null) && CallStateOpsKt.autoAnswerBlocker$default(callRuntime, value, null, 2, null) == null && tracked.getService().tracks$app_release(tracked.getCall()) && CallStateOpsKt.carrierCall(callRuntime, tracked.getCall())) {
            if (z && !CallStateOpsKt.confirmedStranger(callRuntime, tracked)) {
                String number = tracked.getNumber();
                if (number == null || Intrinsics.areEqual(tracked.getLookupNumber(), number) || !CallStateOpsKt.hasContactsAccess(callRuntime)) {
                    return;
                }
                Job contactLookup = tracked.getContactLookup();
                if (contactLookup != null) {
                    Job.DefaultImpls.cancel$default(contactLookup, (CancellationException) null, 1, (Object) null);
                }
                tracked.setLookupNumber(number);
                tracked.setUnsavedNumber(null);
                tracked.setContactLookup(BuildersKt__Builders_commonKt.launch$default(callRuntime.getScope(), null, null, new AnonymousClass1(callRuntime, number, tracked, null), 3, null));
                return;
            }
            tracked.setAutoTried(true);
            CallWorkRunKt.startWork(callRuntime, new CallRuntime.Work(CallDirection.INCOMING, value, tracked, true, null, null, null, null, null, null, null, 2032, null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallTelecomEventsKt$maybeStartAutoAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallTelecomEvents.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallTelecomEventsKt$maybeStartAutoAnswer$1", f = "CallTelecomEvents.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $number;
        final /* synthetic */ CallRuntime.Tracked $t;
        final /* synthetic */ CallRuntime $this_maybeStartAutoAnswer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CallRuntime callRuntime, String str, CallRuntime.Tracked tracked, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_maybeStartAutoAnswer = callRuntime;
            this.$number = str;
            this.$t = tracked;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_maybeStartAutoAnswer, this.$number, this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CallStateOpsKt.isUnsavedNumber(this.$this_maybeStartAutoAnswer, this.$number, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                CallRuntime.Tracked tracked = this.$this_maybeStartAutoAnswer.getTracked$app_release().get(this.$t.getCall());
                CallRuntime.Tracked tracked2 = this.$t;
                if (tracked == tracked2 && Intrinsics.areEqual(tracked2.getNumber(), this.$number)) {
                    this.$t.setUnsavedNumber(this.$number);
                    CallTelecomEventsKt.maybeStartAutoAnswer(this.$this_maybeStartAutoAnswer);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static final void onCallRemoved(CallRuntime callRuntime, MikaInCallService service, Call call) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(call, "call");
        CallRuntime.Tracked tracked = callRuntime.getTracked$app_release().get(call);
        if (tracked != null) {
            if (tracked.getService() != service) {
                tracked = null;
            }
            if (tracked == null) {
                return;
            }
            tracked.getTaskBinding().end();
            Job contactLookup = tracked.getContactLookup();
            if (contactLookup != null) {
                Job.DefaultImpls.cancel$default(contactLookup, (CancellationException) null, 1, (Object) null);
            }
            callRuntime.getTracked$app_release().remove(call);
            CallRuntime.Work work = callRuntime.getWork();
            if ((work != null ? work.getTrack() : null) == tracked) {
                CallWorkRunKt.cancelWork(callRuntime, CallStateOpsKt.confirmedEnded(callRuntime, tracked) ? CallStateOpsKt.callEndMessage(callRuntime, tracked) : "Android 通话状态已断开，电话由系统处理");
            }
            CallStateOpsKt.publish(callRuntime);
        }
    }

    public static final void onTelecomMuteChanged(CallRuntime callRuntime, MikaInCallService service, boolean z) {
        TelecomMuteLease muteLease;
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(service, "service");
        CallRuntime.Work work = callRuntime.getWork();
        if (work == null) {
            return;
        }
        CallRuntime.Tracked track = work.getTrack();
        if ((track != null ? track.getService() : null) == service && (muteLease = work.getMuteLease()) != null && muteLease.observeTelecomMute(z)) {
            CallWorkRunKt.cancelWork(callRuntime, "系统通话静音已解除，AI 已交还通话");
        }
    }
}
