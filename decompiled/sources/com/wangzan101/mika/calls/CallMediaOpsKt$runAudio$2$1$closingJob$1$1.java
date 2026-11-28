package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CallMediaOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallMediaOpsKt$runAudio$2$1$closingJob$1$1", f = "CallMediaOps.kt", i = {0}, l = {128}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class CallMediaOpsKt$runAudio$2$1$closingJob$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $closingAt;
    final /* synthetic */ CallRealtimeSession $session;
    final /* synthetic */ CallRuntime.Tracked $target;
    final /* synthetic */ CallRuntime $this_runAudio;
    final /* synthetic */ CallRuntime.Work $w;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallMediaOpsKt$runAudio$2$1$closingJob$1$1(long j, CallRuntime callRuntime, CallRuntime.Work work, CallRuntime.Tracked tracked, CallRealtimeSession callRealtimeSession, Continuation<? super CallMediaOpsKt$runAudio$2$1$closingJob$1$1> continuation) {
        super(2, continuation);
        this.$closingAt = j;
        this.$this_runAudio = callRuntime;
        this.$w = work;
        this.$target = tracked;
        this.$session = callRealtimeSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallMediaOpsKt$runAudio$2$1$closingJob$1$1 callMediaOpsKt$runAudio$2$1$closingJob$1$1 = new CallMediaOpsKt$runAudio$2$1$closingJob$1$1(this.$closingAt, this.$this_runAudio, this.$w, this.$target, this.$session, continuation);
        callMediaOpsKt$runAudio$2$1$closingJob$1$1.L$0 = obj;
        return callMediaOpsKt$runAudio$2$1$closingJob$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallMediaOpsKt$runAudio$2$1$closingJob$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = (CoroutineScope) this.L$0;
            this.label = 1;
            if (DelayKt.delay(this.$closingAt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CallRuntime.Work work = this.$this_runAudio.getWork();
        CallRuntime.Work work2 = this.$w;
        if (work == work2 && work2.getStopReason().getValue() == null && this.$w.getAiActive() && !this.$target.getSuppressed() && CallMediaOpsKt.sameActiveMuteTarget(this.$this_runAudio, this.$w, this.$target)) {
            CallRealtimeSession callRealtimeSession = this.$session;
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m9749constructorimpl(Boxing.boxBoolean(callRealtimeSession.sendGreeting(CallPolicy.CLOSING_LINE)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }
}
