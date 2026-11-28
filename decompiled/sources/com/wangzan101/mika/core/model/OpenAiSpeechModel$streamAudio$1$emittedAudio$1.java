package com.wangzan101.mika.core.model;

import com.wangzan101.mika.BuildConfig;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import okhttp3.Response;

/* JADX INFO: compiled from: OpenAiSpeechModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lokhttp3/Response;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$streamAudio$1$emittedAudio$1", f = "OpenAiSpeechModel.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
final class OpenAiSpeechModel$streamAudio$1$emittedAudio$1 extends SuspendLambda implements Function2<Response, Continuation<? super Boolean>, Object> {
    final /* synthetic */ ProducerScope<TtsAudioPart> $$this$channelFlow;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OpenAiSpeechModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OpenAiSpeechModel$streamAudio$1$emittedAudio$1(OpenAiSpeechModel openAiSpeechModel, ProducerScope<? super TtsAudioPart> producerScope, Continuation<? super OpenAiSpeechModel$streamAudio$1$emittedAudio$1> continuation) {
        super(2, continuation);
        this.this$0 = openAiSpeechModel;
        this.$$this$channelFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenAiSpeechModel$streamAudio$1$emittedAudio$1 openAiSpeechModel$streamAudio$1$emittedAudio$1 = new OpenAiSpeechModel$streamAudio$1$emittedAudio$1(this.this$0, this.$$this$channelFlow, continuation);
        openAiSpeechModel$streamAudio$1$emittedAudio$1.L$0 = obj;
        return openAiSpeechModel$streamAudio$1$emittedAudio$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Response response, Continuation<? super Boolean> continuation) {
        return ((OpenAiSpeechModel$streamAudio$1$emittedAudio$1) create(response, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$streamAudio$1$emittedAudio$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/model/TtsAudioPart;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$streamAudio$1$emittedAudio$1$1", f = "OpenAiSpeechModel.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<TtsAudioPart, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProducerScope<TtsAudioPart> $$this$channelFlow;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(ProducerScope<? super TtsAudioPart> producerScope, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$channelFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$channelFlow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TtsAudioPart ttsAudioPart, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ttsAudioPart, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TtsAudioPart ttsAudioPart = (TtsAudioPart) this.L$0;
                this.label = 1;
                if (this.$$this$channelFlow.send(ttsAudioPart, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError, IOException, TtsError.BadAudio {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Response response = (Response) this.L$0;
            this.label = 1;
            obj = this.this$0.readPlayback(response, new AnonymousClass1(this.$$this$channelFlow, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
