package com.wangzan101.mika.calls;

import com.wangzan101.mika.shell.IMikaShell;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: CallWorkRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallRealtimeSession;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$runWork$session$1", f = "CallWorkRun.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
final class CallWorkRunKt$runWork$session$1 extends SuspendLambda implements Function1<Continuation<? super CallRealtimeSession>, Object> {
    final /* synthetic */ VolcRealtimeCredentials $credentials;
    final /* synthetic */ IMikaShell $helper;
    final /* synthetic */ CallVoiceProfile $profile;
    final /* synthetic */ CallRealtimeProvider $provider;
    final /* synthetic */ String $systemPrompt;
    final /* synthetic */ CallRuntime $this_runWork;
    final /* synthetic */ CallRuntime.Work $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallWorkRunKt$runWork$session$1(CallRuntime callRuntime, CallRuntime.Work work, IMikaShell iMikaShell, CallRealtimeProvider callRealtimeProvider, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, Continuation<? super CallWorkRunKt$runWork$session$1> continuation) {
        super(1, continuation);
        this.$this_runWork = callRuntime;
        this.$w = work;
        this.$helper = iMikaShell;
        this.$provider = callRealtimeProvider;
        this.$profile = callVoiceProfile;
        this.$credentials = volcRealtimeCredentials;
        this.$systemPrompt = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallWorkRunKt$runWork$session$1(this.$this_runWork, this.$w, this.$helper, this.$provider, this.$profile, this.$credentials, this.$systemPrompt, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallRealtimeSession> continuation) {
        return ((CallWorkRunKt$runWork$session$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CallRuntime.CallProblem {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CallMediaOpsKt.validateSessionTarget(this.$this_runWork, this.$w, this.$helper);
            this.$w.setMediaStage(CallRuntime.MediaStage.VOLC_CONNECT);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(5000L, new CallWorkRunKt$runWork$session$1$connected$1(this.$provider, this.$profile, this.$credentials, this.$systemPrompt, this.$w, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CallRealtimeSession callRealtimeSession = (CallRealtimeSession) obj;
        if (callRealtimeSession == null) {
            throw new CallRuntime.CallProblem("实时语音连接超时，未由 AI 接管");
        }
        if (!callRealtimeSession.setMuted(true)) {
            throw new CallRuntime.CallProblem("实时语音服务未进入就绪状态");
        }
        CallMediaOpsKt.validateSessionTarget(this.$this_runWork, this.$w, this.$helper);
        return callRealtimeSession;
    }
}
