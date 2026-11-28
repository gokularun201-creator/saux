package com.wangzan101.mika.voicecall.ui;

import com.wangzan101.mika.voicecall.VoiceCallAudioRoute;
import com.wangzan101.mika.voicecall.VoiceCallState;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$VoiceCallHost$5$1", f = "VoiceCallController.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallControllerKt$VoiceCallHost$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceCallHolder $call;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallControllerKt$VoiceCallHost$5$1(VoiceCallHolder voiceCallHolder, Continuation<? super VoiceCallControllerKt$VoiceCallHost$5$1> continuation) {
        super(2, continuation);
        this.$call = voiceCallHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallControllerKt$VoiceCallHost$5$1(this.$call, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallControllerKt$VoiceCallHost$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VoiceCallHolder voiceCallHolder = this.$call;
            if (voiceCallHolder == null) {
                return Unit.INSTANCE;
            }
            StateFlow<VoiceCallState> state = voiceCallHolder.getSession().getState();
            final VoiceCallHolder voiceCallHolder2 = this.$call;
            this.label = 1;
            if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$VoiceCallHost$5$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((VoiceCallState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(VoiceCallState voiceCallState, Continuation<? super Unit> continuation) {
                    if (voiceCallState instanceof VoiceCallState.Active) {
                        VoiceCallAudioRoute.begin$default(voiceCallHolder2.getAudioRoute(), null, 1, null);
                        voiceCallHolder2.getTranscript().onConnected(((VoiceCallState.Active) voiceCallState).getStartedAt());
                    } else if (voiceCallState instanceof VoiceCallState.Failed) {
                        voiceCallHolder2.getAudioRoute().end();
                    } else if (voiceCallState instanceof VoiceCallState.Ended) {
                        voiceCallHolder2.getAudioRoute().end();
                        Object objClose = voiceCallHolder2.getTranscript().close(((VoiceCallState.Ended) voiceCallState).getReason().getWire(), continuation);
                        return objClose == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objClose : Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
