package com.wangzan101.mika.voice.model.adapters;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.model.StreamingTtsModel;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: TtsAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a!\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0006H\u0002¢\u0006\u0002\u0010\u0007\u001a2\u0010\b\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\tH\u0082@¢\u0006\u0002\u0010\f\u001a\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\"\u0014\u0010\r\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"categorized", "Lcom/wangzan101/mika/core/model/TtsModel;", "delegate", "categorizedCreation", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "categorizedCall", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ttsHttp", "Lokhttp3/OkHttpClient;", "getTtsHttp", "()Lokhttp3/OkHttpClient;", "ttsBinding", "Lcom/wangzan101/mika/voice/model/TtsBinding;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "protocol", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TtsAdaptersKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.TtsAdaptersKt$categorizedCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: TtsAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.TtsAdaptersKt", f = "TtsAdapters.kt", i = {}, l = {75}, m = "categorizedCall", n = {}, s = {})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TtsAdaptersKt.categorizedCall(null, this);
        }
    }

    public static final TtsModel categorized(TtsModel delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return delegate instanceof StreamingTtsModel ? new CategorizedStreamingTtsModel((StreamingTtsModel) delegate) : new CategorizedTtsModel(delegate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T categorizedCreation(Function0<? extends T> function0) throws VoiceModelError {
        try {
            return function0.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object categorizedCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws VoiceModelError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                anonymousClass1.label = 1;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient getTtsHttp() {
        return ProviderStore.INSTANCE.getModelHttp().newBuilder().readTimeout(120L, TimeUnit.SECONDS).build();
    }

    public static final TtsBinding ttsBinding(ResolvedVoiceModel resolvedVoiceModel, TtsProtocol protocol) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(resolvedVoiceModel, "<this>");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        TtsBinding tts = resolvedVoiceModel.getModel().getTts();
        if (tts == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.TTS, null, 2, null);
        }
        if (tts.getProtocol() == protocol) {
            return tts;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.TTS, tts.getProtocol().name());
    }
}
