package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallVoiceBriefingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1", f = "CallVoiceBriefingHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VolcRealtimeCredentials>, Object> {
    final /* synthetic */ CallVoiceProfile $capturedProfile;
    final /* synthetic */ CallRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, Continuation<? super CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1> continuation) {
        super(2, continuation);
        this.$runtime = callRuntime;
        this.$capturedProfile = callVoiceProfile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1(this.$runtime, this.$capturedProfile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VolcRealtimeCredentials> continuation) {
        return ((CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1$credentials$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$runtime.getVoiceProfiles().credentials(this.$capturedProfile.getId());
    }
}
