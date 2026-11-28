package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallWorkRun.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallWorkRunKt$runWork$session$1$connected$1", f = "CallWorkRun.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
final class CallWorkRunKt$runWork$session$1$connected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CallRealtimeSession>, Object> {
    final /* synthetic */ VolcRealtimeCredentials $credentials;
    final /* synthetic */ CallVoiceProfile $profile;
    final /* synthetic */ CallRealtimeProvider $provider;
    final /* synthetic */ String $systemPrompt;
    final /* synthetic */ CallRuntime.Work $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallWorkRunKt$runWork$session$1$connected$1(CallRealtimeProvider callRealtimeProvider, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, CallRuntime.Work work, Continuation<? super CallWorkRunKt$runWork$session$1$connected$1> continuation) {
        super(2, continuation);
        this.$provider = callRealtimeProvider;
        this.$profile = callVoiceProfile;
        this.$credentials = volcRealtimeCredentials;
        this.$systemPrompt = str;
        this.$w = work;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallWorkRunKt$runWork$session$1$connected$1(this.$provider, this.$profile, this.$credentials, this.$systemPrompt, this.$w, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CallRealtimeSession> continuation) {
        return ((CallWorkRunKt$runWork$session$1$connected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$provider.connect(this.$profile, this.$credentials, this.$systemPrompt, true, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$w.setSession((CallRealtimeSession) obj);
        return obj;
    }
}
