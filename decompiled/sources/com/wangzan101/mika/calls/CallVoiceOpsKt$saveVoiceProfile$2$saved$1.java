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

/* JADX INFO: compiled from: CallVoiceOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallVoiceOpsKt$saveVoiceProfile$2$saved$1", f = "CallVoiceOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceOpsKt$saveVoiceProfile$2$saved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CallVoiceProfile>, Object> {
    final /* synthetic */ VolcRealtimeCredentials $credentials;
    final /* synthetic */ CallVoiceProfile $profile;
    final /* synthetic */ CallRuntime $this_saveVoiceProfile;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceOpsKt$saveVoiceProfile$2$saved$1(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, Continuation<? super CallVoiceOpsKt$saveVoiceProfile$2$saved$1> continuation) {
        super(2, continuation);
        this.$this_saveVoiceProfile = callRuntime;
        this.$profile = callVoiceProfile;
        this.$credentials = volcRealtimeCredentials;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallVoiceOpsKt$saveVoiceProfile$2$saved$1(this.$this_saveVoiceProfile, this.$profile, this.$credentials, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CallVoiceProfile> continuation) {
        return ((CallVoiceOpsKt$saveVoiceProfile$2$saved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$this_saveVoiceProfile.getVoiceProfiles().save(this.$profile, this.$credentials);
    }
}
