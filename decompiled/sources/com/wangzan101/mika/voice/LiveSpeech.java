package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.model.ModelError;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0001,B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020(H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001dX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/voice/LiveSpeech;", "Lcom/wangzan101/mika/voice/SpeechSession;", "recorder", "Lcom/wangzan101/mika/voice/StreamingRecorder;", "protocol", "Lcom/wangzan101/mika/voice/LiveAsrProtocol;", "connect", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/voice/LiveAsrSocket;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "connectTimeoutMs", "", "finalTimeoutMs", "packetSamples", "", "<init>", "(Lcom/wangzan101/mika/voice/StreamingRecorder;Lcom/wangzan101/mika/voice/LiveAsrProtocol;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;JJI)V", "Lkotlin/jvm/functions/Function1;", "out", "Lcom/wangzan101/mika/voice/SessionEvents;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "unlimited", "getUnlimited", "work", "Lkotlinx/coroutines/Job;", "levels", "stopping", "released", "runSession", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "cancel", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveSpeech implements SpeechSession {
    public static final int PACKET_SAMPLES = 1600;
    private final Function1<Continuation<? super LiveAsrSocket>, Object> connect;
    private final long connectTimeoutMs;
    private final Flow<SpeechEvent> events;
    private final long finalTimeoutMs;
    private Job levels;
    private final boolean live;
    private final SessionEvents out;
    private final int packetSamples;
    private final LiveAsrProtocol protocol;
    private final StreamingRecorder recorder;
    private boolean released;
    private final CoroutineScope scope;
    private Job stopping;
    private final boolean unlimited;
    private Job work;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveSpeech$runSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech", f = "LiveAsr.kt", i = {0, 0, 1, 1, 1, 1, 2}, l = {193, 198, 208}, m = "runSession", n = {"socket", "$this$runSession_u24lambda_u240", "socket", "$this$runSession_u24lambda_u240", "connection", "text", "socket"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C17951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17951(Continuation<? super C17951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LiveSpeech.this.runSession(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveSpeech(StreamingRecorder recorder, LiveAsrProtocol protocol, Function1<? super Continuation<? super LiveAsrSocket>, ? extends Object> connect, CoroutineScope scope, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(connect, "connect");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.recorder = recorder;
        this.protocol = protocol;
        this.connect = connect;
        this.scope = scope;
        this.connectTimeoutMs = j;
        this.finalTimeoutMs = j2;
        this.packetSamples = i;
        SessionEvents sessionEvents = new SessionEvents();
        this.out = sessionEvents;
        this.events = sessionEvents.getFlow();
        this.live = true;
        this.unlimited = true;
        if (!recorder.start()) {
            sessionEvents.finish(new SpeechEvent.Failed(SpeechFailure.MicUnavailable.INSTANCE));
        } else {
            this.levels = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
            this.work = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(null), 3, null);
        }
    }

    public /* synthetic */ LiveSpeech(StreamingRecorder streamingRecorder, LiveAsrProtocol liveAsrProtocol, Function1 function1, CoroutineScope coroutineScope, long j, long j2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(streamingRecorder, liveAsrProtocol, function1, (i2 & 8) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope, (i2 & 16) != 0 ? 10000L : j, (i2 & 32) != 0 ? 10000L : j2, (i2 & 64) != 0 ? 1600 : i);
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.live;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return this.unlimited;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveSpeech$1, reason: invalid class name */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$1", f = "LiveAsr.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveSpeech.this.new AnonymousClass1(continuation);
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
                StateFlow<Float> level = LiveSpeech.this.recorder.getLevel();
                final LiveSpeech liveSpeech = LiveSpeech.this;
                this.label = 1;
                if (level.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.LiveSpeech.1.1
                    public final Object emit(float f, Continuation<? super Unit> continuation) {
                        liveSpeech.out.send(new SpeechEvent.Level(f));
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

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveSpeech$2, reason: invalid class name */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$2", f = "LiveAsr.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveSpeech.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (LiveSpeech.this.runSession(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cc A[Catch: all -> 0x0038, TryCatch #9 {all -> 0x0038, blocks: (B:14:0x0033, B:71:0x0128, B:99:0x0198, B:108:0x01c0, B:110:0x01cc, B:112:0x01f3, B:111:0x01d4, B:121:0x0215, B:82:0x014b, B:90:0x0176, B:123:0x0217), top: B:143:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d4 A[Catch: all -> 0x0038, TryCatch #9 {all -> 0x0038, blocks: (B:14:0x0033, B:71:0x0128, B:99:0x0198, B:108:0x01c0, B:110:0x01cc, B:112:0x01f3, B:111:0x01d4, B:121:0x0215, B:82:0x014b, B:90:0x0176, B:123:0x0217), top: B:143:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0208  */
    /* JADX WARN: Code duplicated, block: B:126:0x022d  */
    /* JADX WARN: Code duplicated, block: B:134:0x023f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0246  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db A[Catch: all -> 0x0088, Exception -> 0x008c, IOException -> 0x008f, ModelError -> 0x0092, LiveAsrError -> 0x0096, CancellationException -> 0x009a, TimeoutCancellationException -> 0x009e, LOOP:0: B:60:0x00d5->B:62:0x00db, LOOP_END, TryCatch #8 {ModelError -> 0x0092, LiveAsrError -> 0x0096, IOException -> 0x008f, TimeoutCancellationException -> 0x009e, CancellationException -> 0x009a, Exception -> 0x008c, all -> 0x0088, blocks: (B:67:0x010f, B:41:0x0084, B:59:0x00c5, B:60:0x00d5, B:62:0x00db, B:63:0x00e5), top: B:146:0x0084 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x013a A[PHI: r14
  0x013a: PHI (r14v52 kotlinx.coroutines.Job) = 
  (r14v22 kotlinx.coroutines.Job)
  (r14v27 kotlinx.coroutines.Job)
  (r14v31 kotlinx.coroutines.Job)
  (r14v42 kotlinx.coroutines.Job)
  (r14v50 kotlinx.coroutines.Job)
  (r14v57 kotlinx.coroutines.Job)
 binds: [B:87:0x0172, B:128:0x0232, B:95:0x0191, B:117:0x020d, B:104:0x01b8, B:76:0x0138] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:85:0x016d  */
    /* JADX WARN: Code duplicated, block: B:93:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.wangzan101.mika.voice.LiveAsrUpdate$Text] */
    /* JADX WARN: Type inference failed for: r14v11, types: [T, com.wangzan101.mika.voice.LiveAsrSocket, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.wangzan101.mika.voice.LiveAsrSocket] */
    public final Object runSession(Continuation<? super Unit> continuation) throws Throwable {
        C17951 c17951;
        LiveAsrSocket liveAsrSocket;
        Job job;
        Ref.ObjectRef objectRef;
        LiveAsrError e;
        ModelError e2;
        Ref.ObjectRef objectRef2;
        LiveSpeech liveSpeech;
        ?? r14;
        Iterator it;
        Ref.ObjectRef objectRef3;
        long j;
        LiveSpeech$runSession$2$2 liveSpeech$runSession$2$2;
        Ref.ObjectRef objectRef4;
        ?? r3;
        LiveSpeech liveSpeech2;
        LiveAsrSocket liveAsrSocket2;
        Job job2;
        LiveAsrSocket liveAsrSocket3;
        LiveAsrSocket liveAsrSocket4;
        ModelError.BadResponse badResponse;
        LiveAsrSocket liveAsrSocket5;
        LiveAsrSocket liveAsrSocket6;
        LiveAsrSocket liveAsrSocket7;
        ?? r0 = "";
        if (continuation instanceof C17951) {
            c17951 = (C17951) continuation;
            if ((c17951.label & Integer.MIN_VALUE) != 0) {
                c17951.label -= Integer.MIN_VALUE;
            } else {
                c17951 = new C17951(continuation);
            }
        } else {
            c17951 = new C17951(continuation);
        }
        Object objCoroutineScope = c17951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17951.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCoroutineScope);
                Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                try {
                    LiveSpeech liveSpeech3 = this;
                    long j2 = this.connectTimeoutMs;
                    LiveSpeech$runSession$2$connection$1 liveSpeech$runSession$2$connection$1 = new LiveSpeech$runSession$2$connection$1(this, null);
                    c17951.L$0 = objectRef5;
                    c17951.L$1 = this;
                    c17951.label = 1;
                    Object objWithTimeout = TimeoutKt.withTimeout(j2, liveSpeech$runSession$2$connection$1, c17951);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef5;
                    objCoroutineScope = objWithTimeout;
                    liveSpeech = this;
                    r14 = (LiveAsrSocket) objCoroutineScope;
                    objectRef2.element = r14;
                    it = liveSpeech.protocol.opening().iterator();
                    while (it.hasNext()) {
                        r14.sendText((String) it.next());
                    }
                    objectRef3 = new Ref.ObjectRef();
                    objectRef3.element = new LiveAsrUpdate.Text("", "");
                    j = liveSpeech.connectTimeoutMs;
                    liveSpeech$runSession$2$2 = new LiveSpeech$runSession$2$2(liveSpeech, r14, objectRef3, null);
                    c17951.L$0 = objectRef2;
                    c17951.L$1 = liveSpeech;
                    c17951.L$2 = r14;
                    c17951.L$3 = objectRef3;
                    c17951.label = 2;
                    if (TimeoutKt.withTimeout(j, liveSpeech$runSession$2$2, c17951) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef4 = objectRef3;
                    LiveSpeech liveSpeech4 = liveSpeech;
                    r3 = r14;
                    liveSpeech2 = liveSpeech4;
                    LiveSpeech$runSession$2$3 liveSpeech$runSession$2$3 = new LiveSpeech$runSession$2$3(liveSpeech2, r3, objectRef4, null);
                    c17951.L$0 = objectRef2;
                    c17951.L$1 = null;
                    c17951.L$2 = null;
                    c17951.L$3 = null;
                    c17951.label = 3;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(liveSpeech$runSession$2$3, c17951);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    ((Boolean) objCoroutineScope).booleanValue();
                    liveAsrSocket7 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket7 != null) {
                        liveAsrSocket7.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e3) {
                    objectRef = objectRef5;
                    e2 = e3;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    liveAsrSocket6 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket6 != null) {
                        liveAsrSocket6.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (LiveAsrError e4) {
                    objectRef = objectRef5;
                    e = e4;
                    SessionEvents sessionEvents = this.out;
                    if (e.getAuth()) {
                        badResponse = new ModelError.Auth();
                    } else {
                        badResponse = new ModelError.BadResponse("ASR error " + e.getCode(), null, 2, null);
                    }
                    sessionEvents.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(badResponse)));
                    liveAsrSocket5 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket5 != null) {
                        liveAsrSocket5.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused) {
                    objectRef = objectRef5;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket4 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket4 != null) {
                        liveAsrSocket4.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused2) {
                    objectRef = objectRef5;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket3 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket3 != null) {
                        liveAsrSocket3.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception unused3) {
                    objectRef = objectRef5;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid ASR response", null, 2, null))));
                    liveAsrSocket2 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket2 != null) {
                        liveAsrSocket2.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    r0 = objectRef5;
                    th = th;
                    liveAsrSocket = (LiveAsrSocket) r0.element;
                    if (liveAsrSocket != null) {
                        liveAsrSocket.close();
                    }
                    job = this.levels;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.recorder.cancel();
                    throw th;
                }
            } else if (i == 1) {
                liveSpeech = (LiveSpeech) c17951.L$1;
                objectRef2 = (Ref.ObjectRef) c17951.L$0;
                try {
                    ResultKt.throwOnFailure(objCoroutineScope);
                    r14 = (LiveAsrSocket) objCoroutineScope;
                    objectRef2.element = r14;
                    it = liveSpeech.protocol.opening().iterator();
                    while (it.hasNext()) {
                        r14.sendText((String) it.next());
                    }
                    objectRef3 = new Ref.ObjectRef();
                    objectRef3.element = new LiveAsrUpdate.Text("", "");
                    j = liveSpeech.connectTimeoutMs;
                    liveSpeech$runSession$2$2 = new LiveSpeech$runSession$2$2(liveSpeech, r14, objectRef3, null);
                    c17951.L$0 = objectRef2;
                    c17951.L$1 = liveSpeech;
                    c17951.L$2 = r14;
                    c17951.L$3 = objectRef3;
                    c17951.label = 2;
                    if (TimeoutKt.withTimeout(j, liveSpeech$runSession$2$2, c17951) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef4 = objectRef3;
                    LiveSpeech liveSpeech5 = liveSpeech;
                    r3 = r14;
                    liveSpeech2 = liveSpeech5;
                    LiveSpeech$runSession$2$3 liveSpeech$runSession$2$4 = new LiveSpeech$runSession$2$3(liveSpeech2, r3, objectRef4, null);
                    c17951.L$0 = objectRef2;
                    c17951.L$1 = null;
                    c17951.L$2 = null;
                    c17951.L$3 = null;
                    c17951.label = 3;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(liveSpeech$runSession$2$4, c17951);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    ((Boolean) objCoroutineScope).booleanValue();
                    liveAsrSocket7 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket7 != null) {
                        liveAsrSocket7.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e6) {
                    e2 = e6;
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    liveAsrSocket6 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket6 != null) {
                        liveAsrSocket6.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (LiveAsrError e7) {
                    e = e7;
                    objectRef = objectRef2;
                    SessionEvents sessionEvents2 = this.out;
                    if (e.getAuth()) {
                        badResponse = new ModelError.Auth();
                    } else {
                        badResponse = new ModelError.BadResponse("ASR error " + e.getCode(), null, 2, null);
                    }
                    sessionEvents2.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(badResponse)));
                    liveAsrSocket5 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket5 != null) {
                        liveAsrSocket5.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused4) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket4 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket4 != null) {
                        liveAsrSocket4.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused5) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket3 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket3 != null) {
                        liveAsrSocket3.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Exception unused6) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid ASR response", null, 2, null))));
                    liveAsrSocket2 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket2 != null) {
                        liveAsrSocket2.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    r0 = objectRef2;
                    liveAsrSocket = (LiveAsrSocket) r0.element;
                    if (liveAsrSocket != null) {
                        liveAsrSocket.close();
                    }
                    job = this.levels;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.recorder.cancel();
                    throw th;
                }
            } else if (i == 2) {
                objectRef4 = (Ref.ObjectRef) c17951.L$3;
                LiveAsrSocket liveAsrSocket8 = (LiveAsrSocket) c17951.L$2;
                LiveSpeech liveSpeech6 = (LiveSpeech) c17951.L$1;
                Ref.ObjectRef objectRef6 = (Ref.ObjectRef) c17951.L$0;
                try {
                    ResultKt.throwOnFailure(objCoroutineScope);
                    liveSpeech2 = liveSpeech6;
                    objectRef2 = objectRef6;
                    r3 = liveAsrSocket8;
                    LiveSpeech$runSession$2$3 liveSpeech$runSession$2$5 = new LiveSpeech$runSession$2$3(liveSpeech2, r3, objectRef4, null);
                    c17951.L$0 = objectRef2;
                    c17951.L$1 = null;
                    c17951.L$2 = null;
                    c17951.L$3 = null;
                    c17951.label = 3;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(liveSpeech$runSession$2$5, c17951);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    ((Boolean) objCoroutineScope).booleanValue();
                    liveAsrSocket7 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket7 != null) {
                        liveAsrSocket7.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e9) {
                    e2 = e9;
                    objectRef = objectRef6;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    liveAsrSocket6 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket6 != null) {
                        liveAsrSocket6.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (LiveAsrError e10) {
                    e = e10;
                    objectRef = objectRef6;
                    SessionEvents sessionEvents3 = this.out;
                    if (e.getAuth()) {
                        badResponse = new ModelError.Auth();
                    } else {
                        badResponse = new ModelError.BadResponse("ASR error " + e.getCode(), null, 2, null);
                    }
                    sessionEvents3.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(badResponse)));
                    liveAsrSocket5 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket5 != null) {
                        liveAsrSocket5.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused7) {
                    objectRef = objectRef6;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket4 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket4 != null) {
                        liveAsrSocket4.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused8) {
                    objectRef = objectRef6;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket3 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket3 != null) {
                        liveAsrSocket3.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Exception unused9) {
                    objectRef = objectRef6;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid ASR response", null, 2, null))));
                    liveAsrSocket2 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket2 != null) {
                        liveAsrSocket2.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    r0 = objectRef6;
                    liveAsrSocket = (LiveAsrSocket) r0.element;
                    if (liveAsrSocket != null) {
                        liveAsrSocket.close();
                    }
                    job = this.levels;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.recorder.cancel();
                    throw th;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) c17951.L$0;
                try {
                    ResultKt.throwOnFailure(objCoroutineScope);
                    ((Boolean) objCoroutineScope).booleanValue();
                    liveAsrSocket7 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket7 != null) {
                        liveAsrSocket7.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e12) {
                    e2 = e12;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    liveAsrSocket6 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket6 != null) {
                        liveAsrSocket6.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (LiveAsrError e13) {
                    e = e13;
                    SessionEvents sessionEvents4 = this.out;
                    if (e.getAuth()) {
                        badResponse = new ModelError.Auth();
                    } else {
                        badResponse = new ModelError.BadResponse("ASR error " + e.getCode(), null, 2, null);
                    }
                    sessionEvents4.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(badResponse)));
                    liveAsrSocket5 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket5 != null) {
                        liveAsrSocket5.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused10) {
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket4 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket4 != null) {
                        liveAsrSocket4.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused11) {
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    liveAsrSocket3 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket3 != null) {
                        liveAsrSocket3.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e14) {
                    throw e14;
                } catch (Exception unused12) {
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid ASR response", null, 2, null))));
                    liveAsrSocket2 = (LiveAsrSocket) objectRef.element;
                    if (liveAsrSocket2 != null) {
                        liveAsrSocket2.close();
                    }
                    job2 = this.levels;
                    if (job2 != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                }
            }
            this.recorder.cancel();
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public synchronized void release() {
        if (!this.released && !this.out.getFinished() && !this.out.getCancelled()) {
            this.released = true;
            this.out.send(SpeechEvent.Converting.INSTANCE);
            Job job = this.levels;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.stopping = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17941(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.LiveSpeech$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$release$1", f = "LiveAsr.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17941(Continuation<? super C17941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveSpeech.this.new C17941(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LiveSpeech.this.recorder.stop();
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public synchronized void cancel() {
        if (this.out.cancel()) {
            Job job = this.work;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            Job job2 = this.levels;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            Job job3 = this.stopping;
            if (job3 != null) {
                Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
            }
            this.recorder.cancel();
        }
    }
}
