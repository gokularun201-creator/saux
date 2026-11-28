package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.State;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.SpeechFailure;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceHoldKt$rememberVoiceHold$3$1", f = "VoiceHold.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class VoiceHoldKt$rememberVoiceHold$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $onSend;
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ State<HoldToTalk.State> $state$delegate;
    final /* synthetic */ VoiceHold $vh;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VoiceHoldKt$rememberVoiceHold$3$1(Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, VoiceHold voiceHold, State<? extends HoldToTalk.State> state, Continuation<? super VoiceHoldKt$rememberVoiceHold$3$1> continuation) {
        super(2, continuation);
        this.$onSend = function1;
        this.$onText = function2;
        this.$vh = voiceHold;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceHoldKt$rememberVoiceHold$3$1(this.$onSend, this.$onText, this.$vh, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceHoldKt$rememberVoiceHold$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1<String, Unit> function1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            HoldToTalk.State stateRememberVoiceHold$lambda$9 = VoiceHoldKt.rememberVoiceHold$lambda$9(this.$state$delegate);
            if (stateRememberVoiceHold$lambda$9 instanceof HoldToTalk.State.Done) {
                HoldToTalk.State.Done done = (HoldToTalk.State.Done) stateRememberVoiceHold$lambda$9;
                if (!done.getSend() || (function1 = this.$onSend) == null) {
                    function1 = this.$onText;
                }
                function1.invoke(done.getText());
                this.$vh.getHold().reset();
            } else if (stateRememberVoiceHold$lambda$9 instanceof HoldToTalk.State.Problem) {
                SpeechFailure why = ((HoldToTalk.State.Problem) stateRememberVoiceHold$lambda$9).getWhy();
                if (why == null) {
                    this.$vh.setToast(VoiceCopy.INSTANCE.getNO_MATCH());
                } else if (why instanceof SpeechFailure.Unavailable) {
                    this.$vh.setSheet(new VoiceSheet.Unavailable(((SpeechFailure.Unavailable) why).getWhy()));
                } else if (why instanceof SpeechFailure.ServiceNoPermission) {
                    this.$vh.setSheet(new VoiceSheet.ServicePermission(((SpeechFailure.ServiceNoPermission) why).getService()));
                } else if (Intrinsics.areEqual(why, SpeechFailure.NoPermission.INSTANCE)) {
                    if (this.$vh.getEnsureMic$app_release().invoke().booleanValue()) {
                        this.$vh.setSheet(VoiceSheet.MicBlocked.INSTANCE);
                    }
                } else if (Intrinsics.areEqual(why, SpeechFailure.AudioError.INSTANCE)) {
                    this.$vh.setSheet(VoiceSheet.MicBlocked.INSTANCE);
                } else {
                    this.$vh.setToast(VoiceCopy.INSTANCE.failure(why));
                }
                this.$vh.getHold().reset();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
