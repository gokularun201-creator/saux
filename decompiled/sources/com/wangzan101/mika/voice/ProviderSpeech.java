package com.wangzan101.mika.voice;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ProviderSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&BV\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00121\u0010\u0004\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020$H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R;\u0010\u0004\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/voice/ProviderSpeech;", "Lcom/wangzan101/mika/voice/SpeechSession;", "recorder", "Lcom/wangzan101/mika/voice/Recorder;", TranscribeCapabilityKt.TRANSCRIBE, "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "wav", "Lkotlin/coroutines/Continuation;", "", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/voice/Recorder;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CoroutineScope;J)V", "Lkotlin/jvm/functions/Function2;", "out", "Lcom/wangzan101/mika/voice/SessionEvents;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "levels", "Lkotlinx/coroutines/Job;", "work", "released", "release", "", "cancel", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderSpeech implements SpeechSession {
    public static final int MIN_MS = 500;
    public static final long TRANSCRIBE_TIMEOUT_MS = 30000;
    private final Flow<SpeechEvent> events;
    private Job levels;
    private final boolean live;
    private final SessionEvents out;
    private final Recorder recorder;
    private boolean released;
    private final CoroutineScope scope;
    private final long timeoutMs;
    private final Function2<byte[], Continuation<? super String>, Object> transcribe;
    private Job work;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public ProviderSpeech(Recorder recorder, Function2<? super byte[], ? super Continuation<? super String>, ? extends Object> transcribe, CoroutineScope scope, long j) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(transcribe, "transcribe");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.recorder = recorder;
        this.transcribe = transcribe;
        this.scope = scope;
        this.timeoutMs = j;
        SessionEvents sessionEvents = new SessionEvents();
        this.out = sessionEvents;
        this.events = sessionEvents.getFlow();
        if (recorder.start()) {
            this.levels = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
        } else {
            sessionEvents.finish(new SpeechEvent.Failed(SpeechFailure.MicUnavailable.INSTANCE));
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return SpeechSession.DefaultImpls.getUnlimited(this);
    }

    public /* synthetic */ ProviderSpeech(Recorder recorder, Function2 function2, CoroutineScope coroutineScope, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(recorder, function2, (i & 4) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope, (i & 8) != 0 ? 30000L : j);
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ProviderSpeech$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProviderSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ProviderSpeech$1", f = "ProviderSpeech.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderSpeech.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Float> level = ProviderSpeech.this.recorder.getLevel();
                final ProviderSpeech providerSpeech = ProviderSpeech.this;
                this.label = 1;
                if (level.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.ProviderSpeech.1.1
                    public final Object emit(float f, Continuation<? super Unit> continuation) {
                        providerSpeech.out.send(new SpeechEvent.Level(f));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).floatValue(), (Continuation<? super Unit>) continuation);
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

    @Override // com.wangzan101.mika.voice.SpeechSession
    public synchronized void release() {
        if (!this.released && !this.out.getFinished() && !this.out.getCancelled()) {
            this.released = true;
            Job job = this.levels;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.work = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17971(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ProviderSpeech$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProviderSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ProviderSpeech$release$1", f = "ProviderSpeech.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class C17971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17971(Continuation<? super C17971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProviderSpeech.this.new C17971(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                short[] sArrStop = ProviderSpeech.this.recorder.stop();
                if (sArrStop.length < 8000) {
                    ProviderSpeech.this.out.finish(new SpeechEvent.Final(""));
                    return Unit.INSTANCE;
                }
                ProviderSpeech.this.out.send(SpeechEvent.Converting.INSTANCE);
                byte[] bArrEncode$default = Wav.encode$default(Wav.INSTANCE, sArrStop, 0, 2, null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(ProviderSpeech.this.timeoutMs, new ProviderSpeech$release$1$result$1(ProviderSpeech.this, bArrEncode$default, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SpeechEvent.Failed failed = (SpeechEvent) obj;
            if (failed == null) {
                failed = new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE);
            }
            ProviderSpeech.this.out.finish(failed);
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public synchronized void cancel() {
        if (this.out.cancel()) {
            Job job = this.levels;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Job job2 = this.work;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.recorder.cancel();
        }
    }
}
