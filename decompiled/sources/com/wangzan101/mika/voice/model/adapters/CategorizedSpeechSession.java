package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.voice.SpeechEvent;
import com.wangzan101.mika.voice.SpeechFailure;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.VoiceModelError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/CategorizedSpeechSession;", "Lcom/wangzan101/mika/voice/SpeechSession;", "delegate", "<init>", "(Lcom/wangzan101/mika/voice/SpeechSession;)V", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "unlimited", "getUnlimited", "release", "", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CategorizedSpeechSession implements SpeechSession {
    private final SpeechSession delegate;
    private final Flow<SpeechEvent> events;

    public CategorizedSpeechSession(SpeechSession delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        final Flow<SpeechEvent> events = delegate.getEvents();
        this.events = FlowKt.m11289catch(new Flow<SpeechEvent>() { // from class: com.wangzan101.mika.voice.model.adapters.CategorizedSpeechSession$special$$inlined$map$1

            /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedSpeechSession$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedSpeechSession$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.CategorizedSpeechSession$special$$inlined$map$1$2", f = "SttAdapters.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        SpeechEvent.Failed failed = (SpeechEvent) obj;
                        if (failed instanceof SpeechEvent.Failed) {
                            SpeechEvent.Failed failed2 = (SpeechEvent.Failed) failed;
                            if (failed2.getWhy() instanceof SpeechFailure.Provider) {
                                failed = new SpeechEvent.Failed(new SpeechFailure.Provider(VoiceModelError.INSTANCE.from(((SpeechFailure.Provider) failed2.getWhy()).getError())));
                            }
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(failed, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SpeechEvent> flowCollector, Continuation continuation) {
                Object objCollect = events.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new CategorizedSpeechSession$events$2(null));
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.delegate.getLive();
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return this.delegate.getUnlimited();
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void release() {
        this.delegate.release();
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void cancel() {
        this.delegate.cancel();
    }
}
