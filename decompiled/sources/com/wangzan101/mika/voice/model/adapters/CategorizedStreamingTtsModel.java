package com.wangzan101.mika.voice.model.adapters;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.model.StreamingTtsModel;
import com.wangzan101.mika.core.model.TtsAudioPart;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: TtsAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/CategorizedStreamingTtsModel;", "Lcom/wangzan101/mika/core/model/StreamingTtsModel;", "delegate", "<init>", "(Lcom/wangzan101/mika/core/model/StreamingTtsModel;)V", "name", "", "getName", "()Ljava/lang/String;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamAudio", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CategorizedStreamingTtsModel implements StreamingTtsModel {
    private final StreamingTtsModel delegate;

    public CategorizedStreamingTtsModel(StreamingTtsModel delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public String getName() {
        return this.delegate.getName();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedStreamingTtsModel$synthesize$2, reason: invalid class name */
    /* JADX INFO: compiled from: TtsAdapters.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/TtsResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.CategorizedStreamingTtsModel$synthesize$2", f = "TtsAdapters.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super TtsResponse>, Object> {
        final /* synthetic */ TtsRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TtsRequest ttsRequest, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$request = ttsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return CategorizedStreamingTtsModel.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TtsResponse> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CategorizedStreamingTtsModel.this.delegate.synthesize(this.$request, this);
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

    @Override // com.wangzan101.mika.core.model.TtsModel
    public TtsCapabilities getCapabilities() {
        return this.delegate.getCapabilities();
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) {
        return TtsAdaptersKt.categorizedCall(new AnonymousClass2(ttsRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedStreamingTtsModel$streamAudio$1, reason: invalid class name */
    /* JADX INFO: compiled from: TtsAdapters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;", "error", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.CategorizedStreamingTtsModel$streamAudio$1", f = "TtsAdapters.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super TtsAudioPart>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super TtsAudioPart> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = th;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            if (th instanceof CancellationException) {
                throw th;
            }
            throw VoiceModelError.INSTANCE.from(th);
        }
    }

    @Override // com.wangzan101.mika.core.model.StreamingTtsModel
    public Flow<TtsAudioPart> streamAudio(TtsRequest request) throws VoiceModelError {
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            return FlowKt.m11289catch(this.delegate.streamAudio(request), new AnonymousClass1(null));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            throw VoiceModelError.INSTANCE.from(th);
        }
    }
}
