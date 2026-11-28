package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.calls.CallPlaybackTruncation;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.voice.model.VoiceModelError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\n\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J4\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000b0\u0012H\u0096\u0001J\u0011\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J4\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000b0\u0012H\u0096\u0001J\u0019\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096\u0001J\u0019\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0096\u0001J\u0011\u0010!\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0001J\u0011\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\rH\u0096\u0001R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010$\u001a\u00020\u001c8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001c8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020\u001c8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010,8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/CategorizedRealtimeSession;", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "delegate", "<init>", "(Lcom/wangzan101/mika/calls/CallRealtimeSession;)V", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", AppAfterTask.CLOSE, "", "sendContext", "", "text", "", "sendCue", "ended", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "spoken", "sendGreeting", "sendNotice", "sendPcm16", "bytes", "", "byteCount", "", "sendToolResult", "callId", "result", "Lkotlinx/serialization/json/JsonObject;", "sendUserText", "setMuted", "muted", "inputChunkBytes", "getInputChunkBytes", "()I", "inputSampleRate", "getInputSampleRate", "outputSampleRate", "getOutputSampleRate", "playbackTruncation", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "getPlaybackTruncation", "()Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class CategorizedRealtimeSession implements CallRealtimeSession {
    private final CallRealtimeSession delegate;
    private final Flow<VolcRealtimeEvent> events;

    @Override // com.wangzan101.mika.calls.CallRealtimeSession, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputChunkBytes() {
        return this.delegate.getInputChunkBytes();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputSampleRate() {
        return this.delegate.getInputSampleRate();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getOutputSampleRate() {
        return this.delegate.getOutputSampleRate();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public CallPlaybackTruncation getPlaybackTruncation() {
        return this.delegate.getPlaybackTruncation();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendContext(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.sendContext(text);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendCue(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        return this.delegate.sendCue(text, ended);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendGreeting(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.sendGreeting(text);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendNotice(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        return this.delegate.sendNotice(text, ended);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendPcm16(byte[] bytes, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.delegate.sendPcm16(bytes, byteCount);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendToolResult(String callId, JsonObject result) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(result, "result");
        return this.delegate.sendToolResult(callId, result);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendUserText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.sendUserText(text);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean setMuted(boolean muted) {
        return this.delegate.setMuted(muted);
    }

    public CategorizedRealtimeSession(CallRealtimeSession delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        final Flow<VolcRealtimeEvent> events = delegate.getEvents();
        this.events = FlowKt.m11289catch(new Flow<VolcRealtimeEvent>() { // from class: com.wangzan101.mika.voice.model.adapters.CategorizedRealtimeSession$special$$inlined$map$1

            /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedRealtimeSession$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.model.adapters.CategorizedRealtimeSession$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.voice.model.adapters.CategorizedRealtimeSession$special$$inlined$map$1$2", f = "RealtimeAdapters.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                public final Object emit(Object obj, Continuation continuation) throws VoiceModelError {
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
                        VolcRealtimeEvent volcRealtimeEvent = (VolcRealtimeEvent) obj;
                        if (!(volcRealtimeEvent instanceof VolcRealtimeEvent.Failed)) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(volcRealtimeEvent, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            throw VoiceModelError.INSTANCE.from(((VolcRealtimeEvent.Failed) volcRealtimeEvent).getError());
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
            public Object collect(FlowCollector<? super VolcRealtimeEvent> flowCollector, Continuation continuation) {
                Object objCollect = events.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new CategorizedRealtimeSession$events$2(null));
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public Flow<VolcRealtimeEvent> getEvents() {
        return this.events;
    }
}
