package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.model.ModelError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProviderSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/voice/SpeechEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.ProviderSpeech$release$1$result$1", f = "ProviderSpeech.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
final class ProviderSpeech$release$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SpeechEvent>, Object> {
    final /* synthetic */ byte[] $wav;
    int label;
    final /* synthetic */ ProviderSpeech this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProviderSpeech$release$1$result$1(ProviderSpeech providerSpeech, byte[] bArr, Continuation<? super ProviderSpeech$release$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = providerSpeech;
        this.$wav = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProviderSpeech$release$1$result$1(this.this$0, this.$wav, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SpeechEvent> continuation) {
        return ((ProviderSpeech$release$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = this.this$0.transcribe;
                byte[] bArr = this.$wav;
                this.label = 1;
                obj = function2.invoke(bArr, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new SpeechEvent.Final((String) obj);
        } catch (ModelError e) {
            return new SpeechEvent.Failed(new SpeechFailure.Provider(e));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "";
            }
            return new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse(message, e3)));
        }
    }
}
