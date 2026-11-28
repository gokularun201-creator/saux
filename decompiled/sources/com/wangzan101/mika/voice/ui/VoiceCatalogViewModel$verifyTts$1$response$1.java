package com.wangzan101.mika.voice.ui;

import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceCatalogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/TtsResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceCatalogViewModel$verifyTts$1$response$1", f = "VoiceCatalogViewModel.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCatalogViewModel$verifyTts$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TtsResponse>, Object> {
    final /* synthetic */ VoiceModelRef $ref;
    final /* synthetic */ TtsRequest $request;
    int label;
    final /* synthetic */ VoiceCatalogViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCatalogViewModel$verifyTts$1$response$1(VoiceCatalogViewModel voiceCatalogViewModel, VoiceModelRef voiceModelRef, TtsRequest ttsRequest, Continuation<? super VoiceCatalogViewModel$verifyTts$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceCatalogViewModel;
        this.$ref = voiceModelRef;
        this.$request = ttsRequest;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCatalogViewModel$verifyTts$1$response$1(this.this$0, this.$ref, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TtsResponse> continuation) {
        return ((VoiceCatalogViewModel$verifyTts$1$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.probe.verifyTts(this.$ref, this.$request, this);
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
