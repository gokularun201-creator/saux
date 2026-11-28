package com.wangzan101.mika.calls.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallVoiceOpsKt;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallActionResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1", f = "CallVoiceProfilesScreen.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
final class CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1 extends SuspendLambda implements Function1<Continuation<? super CallActionResult>, Object> {
    final /* synthetic */ MutableState<Boolean> $adding$delegate;
    final /* synthetic */ VolcRealtimeCredentials $credentials;
    final /* synthetic */ CallVoiceProfile $profile;
    final /* synthetic */ CallRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1(CallRuntime callRuntime, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, MutableState<Boolean> mutableState, Continuation<? super CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1> continuation) {
        super(1, continuation);
        this.$runtime = callRuntime;
        this.$profile = callVoiceProfile;
        this.$credentials = volcRealtimeCredentials;
        this.$adding$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1(this.$runtime, this.$profile, this.$credentials, this.$adding$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return ((CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = CallVoiceOpsKt.saveVoiceProfile(this.$runtime, this.$profile, this.$credentials, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CallActionResult callActionResult = (CallActionResult) obj;
        if (callActionResult.getOk()) {
            CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$13(this.$adding$delegate, false);
        }
        return callActionResult;
    }
}
