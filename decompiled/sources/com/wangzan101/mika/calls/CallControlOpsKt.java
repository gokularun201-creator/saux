package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CallControlOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001a>\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\t\u001a\u001e\u0010\n\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\f\u001a\"\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000f\u001a.\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0080@¢\u0006\u0002\u0010\u0016\u001a&\u0010\u0017\u001a\u00020\u0018*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u001a\u001a\u00020\u0004*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0011H\u0000\u001a\u001e\u0010\u001c\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\f\u001a\u001e\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0002\u0010\f\u001a\u0012\u0010\u001e\u001a\u00020\u0001*\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u001f\u001a\u001c\u0010\u001e\u001a\u00020\u0001*\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\f¨\u0006!"}, d2 = {"dial", "Lcom/wangzan101/mika/calls/CallActionResult;", "Lcom/wangzan101/mika/calls/CallRuntime;", "number", "", "simId", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "ownerConversationId", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallTaskBrief;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "expectedCallId", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendDtmf", "digits", "(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCallDtmf", "Lcom/wangzan101/mika/calls/CallDtmfResult;", "target", "Lcom/wangzan101/mika/calls/CallRuntime$Tracked;", "owner", "Lcom/wangzan101/mika/calls/CallRuntime$Work;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Tracked;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallRuntime$Work;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordDtmfStatus", "", "message", "dtmfMessage", "result", ConversationCall.END_HANGUP, "cancelAutoAnswer", "takeover", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "callId", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallControlOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$sendCallDtmf$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt", f = "CallControlOps.kt", i = {0, 0, 0}, l = {95}, m = "sendCallDtmf", n = {"$this$sendCallDtmf", "target", "owner"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallControlOpsKt.sendCallDtmf(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$dial$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$dial$2", f = "CallControlOps.kt", i = {0, 0}, l = {30, 50}, m = "invokeSuspend", n = {"taskSnapshot", "normalized"}, s = {"L$0", "L$1"})
    static final class C08242 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $number;
        final /* synthetic */ String $ownerConversationId;
        final /* synthetic */ String $simId;
        final /* synthetic */ CallTaskBrief $task;
        final /* synthetic */ CallRuntime $this_dial;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08242(CallTaskBrief callTaskBrief, CallRuntime callRuntime, String str, String str2, String str3, Continuation<? super C08242> continuation) {
            super(1, continuation);
            this.$task = callTaskBrief;
            this.$this_dial = callRuntime;
            this.$number = str;
            this.$simId = str2;
            this.$ownerConversationId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08242(this.$task, this.$this_dial, this.$number, this.$simId, this.$ownerConversationId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08242) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallTaskBrief callTaskBriefValidatedSnapshot;
            String strOutgoingNumber;
            StateFlow<TaskState> state;
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    CallTaskBrief callTaskBrief = this.$task;
                    callTaskBriefValidatedSnapshot = callTaskBrief != null ? callTaskBrief.validatedSnapshot() : null;
                    String strPrerequisite$default = CallStateOpsKt.prerequisite$default(this.$this_dial, false, null, 3, null);
                    if (strPrerequisite$default != null) {
                        return CallStateOpsKt.report(this.$this_dial, strPrerequisite$default);
                    }
                    if (this.$this_dial.getLockedDial() != null) {
                        return CallStateOpsKt.report(this.$this_dial, "请先取消已安排的锁屏拨出");
                    }
                    strOutgoingNumber = CallPolicy.INSTANCE.outgoingNumber(this.$number);
                    if (strOutgoingNumber == null) {
                        return CallStateOpsKt.report(this.$this_dial, "仅支持普通号码，不支持紧急号码、短号或控制代码");
                    }
                    if (!Intrinsics.areEqual(CallStateOpsKt.isEmergency(this.$this_dial, strOutgoingNumber), Boxing.boxBoolean(false))) {
                        return CallStateOpsKt.report(this.$this_dial, "紧急号码或无法确认安全的号码不能拨打");
                    }
                    if (!CallStateOpsKt.liveCalls(this.$this_dial).isEmpty() || this.$this_dial.getWork() != null || !Intrinsics.areEqual(CallStateOpsKt.managedCallPresent(this.$this_dial), Boxing.boxBoolean(false))) {
                        return CallStateOpsKt.report(this.$this_dial, "已有通话或无法确认空闲，未拨号");
                    }
                    this.L$0 = callTaskBriefValidatedSnapshot;
                    this.L$1 = strOutgoingNumber;
                    this.label = 1;
                    if (CallStateOpsKt.readSims(this.$this_dial, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (IllegalArgumentException e) {
                    CallRuntime callRuntime = this.$this_dial;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "本次拨打交代无效";
                    }
                    return CallStateOpsKt.report(callRuntime, message);
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                strOutgoingNumber = (String) this.L$1;
                callTaskBriefValidatedSnapshot = (CallTaskBrief) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String str3 = strOutgoingNumber;
            CallTaskBrief callTaskBrief2 = callTaskBriefValidatedSnapshot;
            String strPrerequisite$default2 = CallStateOpsKt.prerequisite$default(this.$this_dial, false, null, 3, null);
            if (strPrerequisite$default2 != null) {
                return CallStateOpsKt.report(this.$this_dial, strPrerequisite$default2);
            }
            if (this.$this_dial.getLockedDial() != null) {
                return CallStateOpsKt.report(this.$this_dial, "请先取消已安排的锁屏拨出");
            }
            if (!CallStateOpsKt.liveCalls(this.$this_dial).isEmpty() || this.$this_dial.getWork() != null || !Intrinsics.areEqual(CallStateOpsKt.managedCallPresent(this.$this_dial), Boxing.boxBoolean(false))) {
                return CallStateOpsKt.report(this.$this_dial, "已有通话或无法确认空闲，未拨号");
            }
            CallConfig value = this.$this_dial.getSettings().getState().getValue();
            CallPolicy callPolicy = CallPolicy.INSTANCE;
            List<CallRuntime.CarrierSim> sims$app_release = this.$this_dial.getSims$app_release();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sims$app_release, 10));
            Iterator<T> it = sims$app_release.iterator();
            while (it.hasNext()) {
                arrayList.add(((CallRuntime.CarrierSim) it.next()).getInfo());
            }
            CallSim callSimChooseOutgoingSim = callPolicy.chooseOutgoingSim(arrayList, this.$simId, value.getDefaultOutgoingSimId());
            if (callSimChooseOutgoingSim == null) {
                CallRuntime callRuntime2 = this.$this_dial;
                if (this.$simId != null || value.getDefaultOutgoingSimId() == null) {
                    str2 = this.$this_dial.getSims$app_release().isEmpty() ? "没有可用于运营商通话的 SIM" : "请选择一张有效的 SIM，或明确选择系统默认 SIM";
                } else {
                    str2 = "保存的默认拨号 SIM 已不可用，请重新选择";
                }
                return CallStateOpsKt.report(callRuntime2, str2);
            }
            Object obj2 = null;
            for (Object obj3 : this.$this_dial.getSims$app_release()) {
                if (Intrinsics.areEqual(((CallRuntime.CarrierSim) obj3).getInfo().getId(), callSimChooseOutgoingSim.getId())) {
                    if (z) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    obj2 = obj3;
                    z = true;
                }
            }
            if (z) {
                CallRuntime.CarrierSim carrierSim = (CallRuntime.CarrierSim) obj2;
                String str4 = this.$ownerConversationId;
                if (str4 != null) {
                    TaskRun taskRunRun = this.$this_dial.getApp().getTaskState().run(str4);
                    state = taskRunRun != null ? taskRunRun.getState() : null;
                } else {
                    state = null;
                }
                String str5 = this.$ownerConversationId;
                if (str5 != null) {
                    String strDeskParent = this.$this_dial.getApp().getConversations().deskParent(str5);
                    if (strDeskParent != null) {
                        str5 = strDeskParent;
                    }
                    str = str5;
                } else {
                    str = null;
                }
                CallRuntime.Work work = new CallRuntime.Work(CallDirection.OUTGOING, value, null, false, str3, carrierSim, null, callTaskBrief2, null, state, str, 332, null);
                CallWorkRunKt.startWork(this.$this_dial, work);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                Object objAwaitResult = CallWorkRunKt.awaitResult(this.$this_dial, work, this);
                return objAwaitResult == coroutine_suspended ? coroutine_suspended : objAwaitResult;
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    public static final Object dial(CallRuntime callRuntime, String str, String str2, CallTaskBrief callTaskBrief, String str3, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08242(callTaskBrief, callRuntime, str, str2, str3, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$answer$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$answer$2", f = "CallControlOps.kt", i = {}, l = {71, 77}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $expectedCallId;
        final /* synthetic */ CallRuntime $this_answer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$this_answer = callRuntime;
            this.$expectedCallId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_answer, this.$expectedCallId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String strPrerequisite$default = CallStateOpsKt.prerequisite$default(this.$this_answer, false, null, 3, null);
            if (strPrerequisite$default != null) {
                return CallStateOpsKt.report(this.$this_answer, strPrerequisite$default);
            }
            CallRuntime.Tracked tracked = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(this.$this_answer));
            if (this.$expectedCallId != null) {
                if (!Intrinsics.areEqual(tracked != null ? tracked.getId() : null, this.$expectedCallId)) {
                    return CallStateOpsKt.report(this.$this_answer, CallRuntime.CALL_CHANGED);
                }
            }
            if (tracked == null || tracked.getDirection() != CallDirection.INCOMING || tracked.getPhase() != CallPhase.RINGING || tracked.getSuppressed() || !CallStateOpsKt.carrierCall(this.$this_answer, tracked.getCall())) {
                return CallStateOpsKt.report(this.$this_answer, "没有可接听的单路运营商来电");
            }
            CallRuntime.Work work = this.$this_answer.getWork();
            if (work != null) {
                CallRuntime callRuntime = this.$this_answer;
                if (work.getTrack() == tracked && work.getDirection() == CallDirection.INCOMING && work.getStopReason().getValue() == null) {
                    if (!work.getAnswerSent()) {
                        work.setManualAnswerRequested(true);
                        work.setAutoDelayEndsAt(null);
                        work.getSkipAutoDelay().complete(Unit.INSTANCE);
                        callRuntime.setDetail$app_release(callRuntime.getApp().getString(R.string.calls_notification_answer_preparing));
                        CallStateOpsKt.publish(callRuntime);
                    }
                    this.label = 1;
                    Object objAwaitResult = CallWorkRunKt.awaitResult(callRuntime, work, this);
                    return objAwaitResult == coroutine_suspended ? coroutine_suspended : objAwaitResult;
                }
                return CallStateOpsKt.report(callRuntime, "已有 AI 通话正在进行");
            }
            CallRuntime.Work work2 = new CallRuntime.Work(CallDirection.INCOMING, this.$this_answer.getSettings().getState().getValue(), tracked, false, null, null, this.$expectedCallId, null, null, null, null, 1976, null);
            CallWorkRunKt.startWork(this.$this_answer, work2);
            this.label = 2;
            Object objAwaitResult2 = CallWorkRunKt.awaitResult(this.$this_answer, work2, this);
            return objAwaitResult2 == coroutine_suspended ? coroutine_suspended : objAwaitResult2;
        }
    }

    public static final Object answer(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass2(callRuntime, str, null), continuation);
    }

    public static /* synthetic */ Object answer$default(CallRuntime callRuntime, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return answer(callRuntime, str, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$sendDtmf$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$sendDtmf$2", f = "CallControlOps.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class C08262 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $digits;
        final /* synthetic */ String $expectedCallId;
        final /* synthetic */ CallRuntime $this_sendDtmf;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08262(CallRuntime callRuntime, String str, String str2, Continuation<? super C08262> continuation) {
            super(1, continuation);
            this.$this_sendDtmf = callRuntime;
            this.$digits = str;
            this.$expectedCallId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08262(this.$this_sendDtmf, this.$digits, this.$expectedCallId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08262) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime.Tracked tracked = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(this.$this_sendDtmf));
                if (tracked != null) {
                    if (!Intrinsics.areEqual(tracked.getId(), this.$expectedCallId)) {
                        tracked = null;
                    }
                    CallRuntime.Tracked tracked2 = tracked;
                    if (tracked2 != null) {
                        this.label = 1;
                        obj = CallControlOpsKt.sendCallDtmf$default(this.$this_sendDtmf, tracked2, this.$digits, null, this, 4, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return this.$this_sendDtmf.fail$app_release(CallRuntime.CALL_CHANGED);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CallDtmfResult callDtmfResult = (CallDtmfResult) obj;
            return new CallActionResult(Intrinsics.areEqual(callDtmfResult.getStatus(), "submitted"), CallControlOpsKt.dtmfMessage(this.$this_sendDtmf, callDtmfResult));
        }
    }

    public static final Object sendDtmf(CallRuntime callRuntime, String str, String str2, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08262(callRuntime, str2, str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object sendCallDtmf(CallRuntime callRuntime, final CallRuntime.Tracked tracked, String str, CallRuntime.Work work, Continuation<? super CallDtmfResult> continuation) {
        AnonymousClass1 anonymousClass1;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objSend = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSend);
                CallDtmfExecutor dtmf = callRuntime.getDtmf();
                CallControlOpsKt$sendCallDtmf$result$1 callControlOpsKt$sendCallDtmf$result$1 = new CallControlOpsKt$sendCallDtmf$result$1(callRuntime, tracked, work);
                Function1<? super Character, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.calls.CallControlOpsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallControlOpsKt.sendCallDtmf$lambda$0(tracked, ((Character) obj).charValue());
                    }
                };
                Function0<Unit> function0 = new Function0() { // from class: com.wangzan101.mika.calls.CallControlOpsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallControlOpsKt.sendCallDtmf$lambda$1(tracked);
                    }
                };
                CallDtmfBudget dtmfBudget = work != null ? tracked.getDtmfBudget() : null;
                anonymousClass2.L$0 = callRuntime;
                anonymousClass2.L$1 = tracked;
                anonymousClass2.L$2 = work;
                anonymousClass2.label = 1;
                objSend = dtmf.send(str, callControlOpsKt$sendCallDtmf$result$1, function1, function0, dtmfBudget, anonymousClass2);
                if (objSend == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                work = (CallRuntime.Work) anonymousClass2.L$2;
                tracked = (CallRuntime.Tracked) anonymousClass2.L$1;
                callRuntime = (CallRuntime) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSend);
            }
            CallDtmfResult callDtmfResult = (CallDtmfResult) objSend;
            recordDtmfStatus(callRuntime, tracked, work, dtmfMessage(callRuntime, callDtmfResult));
            return callDtmfResult;
        } catch (CancellationException e) {
            recordDtmfStatus(callRuntime, tracked, work, "按键发送已停止");
            throw e;
        }
    }

    public static /* synthetic */ Object sendCallDtmf$default(CallRuntime callRuntime, CallRuntime.Tracked tracked, String str, CallRuntime.Work work, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            work = null;
        }
        return sendCallDtmf(callRuntime, tracked, str, work, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sendCallDtmf$owned(CallRuntime callRuntime, CallRuntime.Tracked tracked, CallRuntime.Work work) {
        return callRuntime.getSettings().getState().getValue().getEnabled() && callRuntime.getTracked$app_release().get(tracked.getCall()) == tracked && tracked.getPhase() == CallPhase.ACTIVE && CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(callRuntime)) == tracked && tracked.getService().tracks$app_release(tracked.getCall()) && CallStateOpsKt.carrierCall(callRuntime, tracked.getCall()) && (work == null || (callRuntime.getWork() == work && work.getTrack() == tracked && work.getBridging() && work.getStopReason().getValue() == null && !tracked.getSuppressed() && CallMediaOpsKt.sameActiveMuteTarget(callRuntime, work, tracked)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCallDtmf$lambda$0(CallRuntime.Tracked tracked, char c) {
        tracked.getCall().playDtmfTone(c);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendCallDtmf$lambda$1(CallRuntime.Tracked tracked) {
        tracked.getCall().stopDtmfTone();
        return Unit.INSTANCE;
    }

    public static final void recordDtmfStatus(CallRuntime callRuntime, CallRuntime.Tracked target, CallRuntime.Work work, String message) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(message, "message");
        if (work != null) {
            CallMediaOpsKt.appendTranscript(callRuntime, work.getTranscript(), "system", message);
        }
        if (callRuntime.getTracked$app_release().get(target.getCall()) == target && CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(callRuntime)) == target) {
            if (Intrinsics.areEqual(callRuntime.getLiveTranscriptCallId(), target.getId())) {
                CallMediaOpsKt.appendTranscript(callRuntime, callRuntime.getLiveTranscript$app_release(), "system", message);
            }
            if (target.getPhase() == CallPhase.ACTIVE) {
                callRuntime.setDetail$app_release(message);
            }
            CallStateOpsKt.publish(callRuntime);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x009a A[ORIG_RETURN, RETURN] */
    public static final String dtmfMessage(CallRuntime callRuntime, CallDtmfResult result) {
        Intrinsics.checkNotNullParameter(callRuntime, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        switch (result.getStatus()) {
            case "budget_exceeded":
                return "本通 AI 按键次数已达上限，可人工接管后使用键盘";
            case "partial":
                return "已提交 " + result.getSentDigits() + "/" + result.getRequestedDigits() + " 个按键，发送已中断";
            case "unavailable":
                return "通话或 AI 控制权已变化，已停止发送按键";
            case "invalid_digits":
                return "请输入 1 至 32 个按键，仅限 0–9、*、#";
            case "busy":
                return "正在发送按键，请稍后再试";
            case "submitted":
                return "已提交 " + result.getSentDigits() + " 个按键，等待对方响应";
            default:
                return "未能完成按键发送，请等待对方响应后再操作";
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$hangup$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$hangup$2", f = "CallControlOps.kt", i = {0, 1, 1}, l = {138, 145}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_CALL, NotificationCompat.CATEGORY_CALL, "endedMessage"}, s = {"L$0", "L$0", "L$1"})
    static final class C08252 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $expectedCallId;
        final /* synthetic */ CallRuntime $this_hangup;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08252(CallRuntime callRuntime, String str, Continuation<? super C08252> continuation) {
            super(1, continuation);
            this.$this_hangup = callRuntime;
            this.$expectedCallId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08252(this.$this_hangup, this.$expectedCallId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08252) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final CallRuntime.Tracked tracked;
            Object objM9749constructorimpl;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    tracked = (CallRuntime.Tracked) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$1;
                    tracked = (CallRuntime.Tracked) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return (!((Boolean) obj).booleanValue() || CallStateOpsKt.confirmedEnded(this.$this_hangup, tracked)) ? this.$this_hangup.ok$app_release(str) : CallStateOpsKt.report(this.$this_hangup, "Android 尚未确认通话结束，请查看系统电话界面");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$this_hangup.getSettings().getState().getValue().getEnabled() || !this.$this_hangup.getArmed()) {
                return CallStateOpsKt.report(this.$this_hangup, "AI 电话尚未准备好");
            }
            CallRuntime.Tracked tracked2 = (CallRuntime.Tracked) CollectionsKt.singleOrNull((List) CallStateOpsKt.liveCalls(this.$this_hangup));
            if (this.$expectedCallId != null) {
                if (!Intrinsics.areEqual(tracked2 != null ? tracked2.getId() : null, this.$expectedCallId)) {
                    return CallStateOpsKt.report(this.$this_hangup, CallRuntime.CALL_CHANGED);
                }
            }
            if (tracked2 == null || tracked2.getPhase() == CallPhase.DISCONNECTING || !CallStateOpsKt.carrierCall(this.$this_hangup, tracked2.getCall())) {
                return CallStateOpsKt.report(this.$this_hangup, "没有可挂断的单路运营商通话");
            }
            this.$this_hangup.getDtmf().cancelPending();
            tracked2.setSuppressed(true);
            CallRuntime.Work workCancelWork = CallWorkRunKt.cancelWork(this.$this_hangup, "用户挂断");
            this.L$0 = tracked2;
            this.label = 1;
            Object objAwaitCleanup = CallWorkRunKt.awaitCleanup(this.$this_hangup, workCancelWork, this);
            if (objAwaitCleanup == coroutine_suspended) {
                return coroutine_suspended;
            }
            tracked = tracked2;
            obj = objAwaitCleanup;
            String str2 = ((Boolean) obj).booleanValue() ? "Android 已确认通话结束" : "Android 已确认通话结束；音频恢复尚未确认";
            if (CallStateOpsKt.confirmedEnded(this.$this_hangup, tracked)) {
                return this.$this_hangup.ok$app_release(str2);
            }
            if (!CallStateOpsKt.isCurrentCall(this.$this_hangup, tracked, this.$expectedCallId) || tracked.getPhase() == CallPhase.DISCONNECTING) {
                return CallStateOpsKt.report(this.$this_hangup, CallRuntime.CALL_CHANGED);
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                if (tracked.getPhase() == CallPhase.RINGING) {
                    tracked.getCall().reject(false, null);
                } else {
                    tracked.getCall().disconnect();
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                return CallStateOpsKt.report(this.$this_hangup, "Android 未能发出挂断请求");
            }
            final CallRuntime callRuntime = this.$this_hangup;
            this.L$0 = tracked;
            this.L$1 = str2;
            this.label = 2;
            Object objWaitFor = CallWorkRunKt.waitFor(callRuntime, 5000L, new Function0() { // from class: com.wangzan101.mika.calls.CallControlOpsKt$hangup$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(CallStateOpsKt.confirmedEnded(callRuntime, tracked));
                }
            }, this);
            if (objWaitFor == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str2;
            obj = objWaitFor;
            if (((Boolean) obj).booleanValue()) {
            }
        }
    }

    public static final Object hangup(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08252(callRuntime, str, null), continuation);
    }

    public static /* synthetic */ Object hangup$default(CallRuntime callRuntime, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return hangup(callRuntime, str, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$cancelAutoAnswer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$cancelAutoAnswer$2", f = "CallControlOps.kt", i = {0}, l = {157}, m = "invokeSuspend", n = {"target"}, s = {"L$0"})
    static final class C08232 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $expectedCallId;
        final /* synthetic */ CallRuntime $this_cancelAutoAnswer;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08232(CallRuntime callRuntime, String str, Continuation<? super C08232> continuation) {
            super(1, continuation);
            this.$this_cancelAutoAnswer = callRuntime;
            this.$expectedCallId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08232(this.$this_cancelAutoAnswer, this.$expectedCallId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((C08232) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallRuntime.Tracked tracked;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime.Work work = this.$this_cancelAutoAnswer.getWork();
                CallRuntime.Tracked track = work != null ? work.getTrack() : null;
                if (work == null || track == null || !CallStateOpsKt.isPendingAutoAnswer(this.$this_cancelAutoAnswer, work, track) || !CallStateOpsKt.isCurrentCall(this.$this_cancelAutoAnswer, track, this.$expectedCallId)) {
                    return this.$this_cancelAutoAnswer.fail$app_release("没有可取消的这次自动接听");
                }
                CallRuntime.Work workCancelWork = CallWorkRunKt.cancelWork(this.$this_cancelAutoAnswer, "已取消本次 AI 接听");
                this.L$0 = track;
                this.label = 1;
                obj = CallWorkRunKt.awaitCleanup(this.$this_cancelAutoAnswer, workCancelWork, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tracked = track;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tracked = (CallRuntime.Tracked) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                return (CallStateOpsKt.isCurrentCall(this.$this_cancelAutoAnswer, tracked, this.$expectedCallId) && tracked.getPhase() == CallPhase.RINGING) ? this.$this_cancelAutoAnswer.ok$app_release("已取消 AI 接听，电话继续响铃") : this.$this_cancelAutoAnswer.ok$app_release("已取消本次 AI 接听");
            }
            return this.$this_cancelAutoAnswer.fail$app_release("已取消 AI 接听，清理尚未确认");
        }
    }

    public static final Object cancelAutoAnswer(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new C08232(callRuntime, str, null), continuation);
    }

    public static /* synthetic */ Object cancelAutoAnswer$default(CallRuntime callRuntime, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return cancelAutoAnswer(callRuntime, str, continuation);
    }

    public static final Object takeover(CallRuntime callRuntime, Continuation<? super CallActionResult> continuation) {
        return takeover(callRuntime, null, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallControlOpsKt$takeover$3, reason: invalid class name */
    /* JADX INFO: compiled from: CallControlOps.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallControlOpsKt$takeover$3", f = "CallControlOps.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
        final /* synthetic */ String $callId;
        final /* synthetic */ CallRuntime $this_takeover;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(CallRuntime callRuntime, String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$this_takeover = callRuntime;
            this.$callId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$this_takeover, this.$callId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super CallActionResult> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CallRuntime.Work work = this.$this_takeover.getWork();
                if (work == null || ((str = this.$callId) != null && !Intrinsics.areEqual(str, work.getId()))) {
                    return this.$this_takeover.fail$app_release("这次 AI 通话已结束");
                }
                this.$this_takeover.getDtmf().cancelPending();
                CallRuntime.Tracked track = work.getTrack();
                if (track != null) {
                    track.setSuppressed(true);
                }
                CallRuntime.Work workCancelWork = CallWorkRunKt.cancelWork(this.$this_takeover, work.getPendingRing() ? "已取消本次 AI 接听" : "已停止 AI，通话交给系统拨号器");
                this.label = 1;
                obj = CallWorkRunKt.awaitCleanup(this.$this_takeover, workCancelWork, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                return CallStateOpsKt.report(this.$this_takeover, "AI 已停止，通话音频恢复尚未确认，请查看系统电话界面");
            }
            CallRuntime callRuntime = this.$this_takeover;
            String detail = callRuntime.getDetail();
            if (detail == null) {
                detail = "已停止 AI";
            }
            return callRuntime.ok$app_release(detail);
        }
    }

    public static final Object takeover(CallRuntime callRuntime, String str, Continuation<? super CallActionResult> continuation) {
        return callRuntime.onMain$app_release(new AnonymousClass3(callRuntime, str, null), continuation);
    }
}
