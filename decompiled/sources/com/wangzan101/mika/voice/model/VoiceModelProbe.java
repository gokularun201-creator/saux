package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.voice.SpeechEvent;
import com.wangzan101.mika.voice.SpeechSession;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: VoiceModelProbe.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012\"\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0016\u001a\u00020\u0006J\u001e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u001eJ\f\u0010\u001f\u001a\u00020\u0019*\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R,\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelProbe;", "", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "startStt", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "Lcom/wangzan101/mika/voice/SpeechSession;", "synthesize", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/model/TtsRequest;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/model/TtsResponse;", "connectRealtime", "Lkotlin/Function2;", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function2;", "connection", "", "ref", "verifyStt", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/model/VoiceProbeState;", "verifyTts", "request", "(Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyRealtimeConnection", "(Lcom/wangzan101/mika/voice/model/VoiceModelRef;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toState", "Lcom/wangzan101/mika/voice/SpeechEvent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelProbe {
    public static final int $stable = 8;
    private final Function2<VoiceModelRef, Continuation<? super Unit>, Object> connectRealtime;
    private final VoiceModelEnvironment environment;
    private final Function1<VoiceModelRef, SpeechSession> startStt;
    private final Function3<VoiceModelRef, TtsRequest, Continuation<? super TtsResponse>, Object> synthesize;

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceModelProbe(VoiceModelEnvironment environment, Function1<? super VoiceModelRef, ? extends SpeechSession> startStt, Function3<? super VoiceModelRef, ? super TtsRequest, ? super Continuation<? super TtsResponse>, ? extends Object> synthesize, Function2<? super VoiceModelRef, ? super Continuation<? super Unit>, ? extends Object> connectRealtime) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(startStt, "startStt");
        Intrinsics.checkNotNullParameter(synthesize, "synthesize");
        Intrinsics.checkNotNullParameter(connectRealtime, "connectRealtime");
        this.environment = environment;
        this.startStt = startStt;
        this.synthesize = synthesize;
        this.connectRealtime = connectRealtime;
    }

    public final String connection(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(ref, "ref");
        VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
        if (value.getError() != null) {
            throw new VoiceModelError.IncompleteConfig("Voice catalog is not readable");
        }
        Iterator<T> it = value.getModels().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VoiceModel voiceModel = (VoiceModel) next;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), ref.getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), ref.getModelId())) {
                break;
            }
        }
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 == null) {
            throw new VoiceModelError.IncompleteConfig("Voice model is not registered");
        }
        if (!voiceModel2.getCapabilities().contains(ref.getCapability())) {
            throw new VoiceModelError.Unsupported(ref.getCapability(), null, 2, null);
        }
        for (Object obj2 : value.getServices()) {
            if (Intrinsics.areEqual(((VoiceService) obj2).getId(), ref.getServiceId())) {
                obj = obj2;
                break;
            }
        }
        VoiceService voiceService = (VoiceService) obj;
        if (voiceService == null) {
            throw new VoiceModelError.IncompleteConfig("Voice service is not registered");
        }
        return this.environment.getAccountResolver().configurationFingerprint(voiceService, voiceModel2);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.VoiceModelProbe$verifyStt$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceModelProbe.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/voice/model/VoiceProbeState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.model.VoiceModelProbe$verifyStt$1", f = "VoiceModelProbe.kt", i = {1, 1}, l = {49, 53}, m = "invokeSuspend", n = {"$this$flow", "session"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super VoiceProbeState>, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceModelRef $ref;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VoiceModelRef voiceModelRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ref = voiceModelRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = VoiceModelProbe.this.new AnonymousClass1(this.$ref, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super VoiceProbeState> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SpeechSession speechSession;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                speechSession = (SpeechSession) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        speechSession.release();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        speechSession.release();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            final FlowCollector flowCollector = (FlowCollector) this.L$0;
            try {
                SpeechSession speechSession2 = (SpeechSession) VoiceModelProbe.this.startStt.invoke(this.$ref);
                try {
                    Flow<SpeechEvent> events = speechSession2.getEvents();
                    final VoiceModelProbe voiceModelProbe = VoiceModelProbe.this;
                    this.L$0 = flowCollector;
                    this.L$1 = speechSession2;
                    this.label = 2;
                    if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.model.VoiceModelProbe.verifyStt.1.1
                        public final Object emit(SpeechEvent speechEvent, Continuation<? super Unit> continuation) {
                            Object objEmit = flowCollector.emit(voiceModelProbe.toState(speechEvent), continuation);
                            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((SpeechEvent) obj2, (Continuation<? super Unit>) continuation);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    speechSession = speechSession2;
                    Result.Companion companion5 = Result.INSTANCE;
                    speechSession.release();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th = th4;
                    speechSession = speechSession2;
                    Result.Companion companion6 = Result.INSTANCE;
                    speechSession.release();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    throw th;
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                this.label = 1;
                if (flowCollector.emit(new VoiceProbeState.Failed(VoiceModelError.INSTANCE.from(e2)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
    }

    public final Flow<VoiceProbeState> verifyStt(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return FlowKt.flow(new AnonymousClass1(ref, null));
    }

    public final Object verifyTts(VoiceModelRef voiceModelRef, TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) {
        return this.synthesize.invoke(voiceModelRef, ttsRequest, continuation);
    }

    public final Object verifyRealtimeConnection(VoiceModelRef voiceModelRef, Continuation<? super Unit> continuation) {
        Object objInvoke = this.connectRealtime.invoke(voiceModelRef, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VoiceProbeState toState(SpeechEvent speechEvent) {
        if (speechEvent instanceof SpeechEvent.Level) {
            return VoiceProbeState.Capturing.INSTANCE;
        }
        if (speechEvent instanceof SpeechEvent.Partial) {
            SpeechEvent.Partial partial = (SpeechEvent.Partial) speechEvent;
            return new VoiceProbeState.Transcribing(partial.getStable() + partial.getTail());
        }
        if (Intrinsics.areEqual(speechEvent, SpeechEvent.Converting.INSTANCE)) {
            return new VoiceProbeState.Transcribing("");
        }
        if (speechEvent instanceof SpeechEvent.Final) {
            return new VoiceProbeState.Verified(((SpeechEvent.Final) speechEvent).getText());
        }
        if (speechEvent instanceof SpeechEvent.Failed) {
            return new VoiceProbeState.Failed(VoiceModelProbeKt.toError(((SpeechEvent.Failed) speechEvent).getWhy()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
