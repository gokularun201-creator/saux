package com.wangzan101.mika.voice;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.core.model.ModelError;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010!\u001a\u00020\"H\u0082@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/voice/DoubaoSpeech;", "Lcom/wangzan101/mika/voice/SpeechSession;", "recorder", "Lcom/wangzan101/mika/voice/StreamingRecorder;", "connect", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/voice/DoubaoSocket;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "connectTimeoutMs", "", "finalTimeoutMs", "<init>", "(Lcom/wangzan101/mika/voice/StreamingRecorder;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;JJ)V", "Lkotlin/jvm/functions/Function1;", "out", "Lcom/wangzan101/mika/voice/SessionEvents;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "work", "Lkotlinx/coroutines/Job;", "levels", "stopping", "released", "runSession", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "converting", "release", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubaoSpeech implements SpeechSession {
    public static final int $stable = 8;
    private final Function1<Continuation<? super DoubaoSocket>, Object> connect;
    private final long connectTimeoutMs;
    private final Flow<SpeechEvent> events;
    private final long finalTimeoutMs;
    private Job levels;
    private final boolean live;
    private final SessionEvents out;
    private final StreamingRecorder recorder;
    private boolean released;
    private final CoroutineScope scope;
    private Job stopping;
    private Job work;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$runSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech", f = "DoubaoSpeech.kt", i = {0}, l = {116}, m = "runSession", n = {"socket"}, s = {"L$0"})
    static final class C17921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17921(Continuation<? super C17921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DoubaoSpeech.this.runSession(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DoubaoSpeech(StreamingRecorder recorder, Function1<? super Continuation<? super DoubaoSocket>, ? extends Object> connect, CoroutineScope scope, long j, long j2) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(connect, "connect");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.recorder = recorder;
        this.connect = connect;
        this.scope = scope;
        this.connectTimeoutMs = j;
        this.finalTimeoutMs = j2;
        SessionEvents sessionEvents = new SessionEvents();
        this.out = sessionEvents;
        this.events = sessionEvents.getFlow();
        this.live = true;
        if (!recorder.start()) {
            sessionEvents.finish(new SpeechEvent.Failed(SpeechFailure.MicUnavailable.INSTANCE));
        } else {
            this.levels = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
            this.work = BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(null), 3, null);
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return SpeechSession.DefaultImpls.getUnlimited(this);
    }

    public /* synthetic */ DoubaoSpeech(StreamingRecorder streamingRecorder, Function1 function1, CoroutineScope coroutineScope, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(streamingRecorder, function1, (i & 4) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope, (i & 8) != 0 ? 10000L : j, (i & 16) != 0 ? 10000L : j2);
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.live;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$1, reason: invalid class name */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$1", f = "DoubaoSpeech.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DoubaoSpeech.this.new AnonymousClass1(continuation);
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
                StateFlow<Float> level = DoubaoSpeech.this.recorder.getLevel();
                final DoubaoSpeech doubaoSpeech = DoubaoSpeech.this;
                this.label = 1;
                if (level.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.DoubaoSpeech.1.1
                    public final Object emit(float f, Continuation<? super Unit> continuation) {
                        doubaoSpeech.out.send(new SpeechEvent.Level(f));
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

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$2, reason: invalid class name */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$2", f = "DoubaoSpeech.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DoubaoSpeech.this.new AnonymousClass2(continuation);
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
                if (DoubaoSpeech.this.runSession(this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[PHI: r13
  0x0071: PHI (r13v33 kotlinx.coroutines.Job) = 
  (r13v12 kotlinx.coroutines.Job)
  (r13v16 kotlinx.coroutines.Job)
  (r13v20 kotlinx.coroutines.Job)
  (r13v27 kotlinx.coroutines.Job)
  (r13v32 kotlinx.coroutines.Job)
  (r13v36 kotlinx.coroutines.Job)
 binds: [B:44:0x00a8, B:81:0x014e, B:52:0x00c7, B:70:0x012a, B:61:0x00ed, B:33:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.wangzan101.mika.voice.DoubaoSpeech$runSession$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final Object runSession(Continuation<? super Unit> continuation) throws Throwable {
        Ref.ObjectRef c17921;
        Ref.ObjectRef objectRef;
        DoubaoProtocol.ServiceError e;
        ModelError e2;
        DoubaoSocket doubaoSocket;
        Job job;
        DoubaoSocket doubaoSocket2;
        DoubaoSocket doubaoSocket3;
        DoubaoSocket doubaoSocket4;
        DoubaoSocket doubaoSocket5;
        DoubaoSocket doubaoSocket6;
        if (continuation instanceof C17921) {
            C17921 c17922 = (C17921) continuation;
            if ((c17922.label & Integer.MIN_VALUE) != 0) {
                c17922.label -= Integer.MIN_VALUE;
                c17921 = c17922;
            } else {
                c17921 = new C17921(continuation);
            }
        } else {
            c17921 = new C17921(continuation);
        }
        Object obj = c17921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17921.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                try {
                    C17932 c17932 = new C17932(objectRef2, null);
                    c17921.L$0 = objectRef2;
                    c17921.label = 1;
                    if (TimeoutKt.withTimeout(75000L, c17932, c17921) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef = objectRef2;
                    doubaoSocket6 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket6 != null) {
                        doubaoSocket6.close();
                    }
                    job = this.levels;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e3) {
                    objectRef = objectRef2;
                    e2 = e3;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    doubaoSocket5 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket5 != null) {
                        doubaoSocket5.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (DoubaoProtocol.ServiceError e4) {
                    objectRef = objectRef2;
                    e = e4;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Doubao ASR code " + e.getCode(), null, 2, null))));
                    doubaoSocket4 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket4 != null) {
                        doubaoSocket4.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    doubaoSocket3 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket3 != null) {
                        doubaoSocket3.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused2) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    doubaoSocket2 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket2 != null) {
                        doubaoSocket2.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception unused3) {
                    objectRef = objectRef2;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid Doubao ASR response", null, 2, null))));
                    doubaoSocket = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket != null) {
                        doubaoSocket.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    c17921 = objectRef2;
                    th = th;
                    DoubaoSocket doubaoSocket7 = (DoubaoSocket) c17921.element;
                    if (doubaoSocket7 != null) {
                        doubaoSocket7.close();
                    }
                    Job job2 = this.levels;
                    if (job2 != null) {
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                    }
                    this.recorder.cancel();
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) c17921.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    doubaoSocket6 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket6 != null) {
                        doubaoSocket6.close();
                    }
                    job = this.levels;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                } catch (ModelError e6) {
                    e2 = e6;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(e2)));
                    doubaoSocket5 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket5 != null) {
                        doubaoSocket5.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (DoubaoProtocol.ServiceError e7) {
                    e = e7;
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Doubao ASR code " + e.getCode(), null, 2, null))));
                    doubaoSocket4 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket4 != null) {
                        doubaoSocket4.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (IOException unused4) {
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    doubaoSocket3 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket3 != null) {
                        doubaoSocket3.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (TimeoutCancellationException unused5) {
                    this.out.finish(new SpeechEvent.Failed(SpeechFailure.Network.INSTANCE));
                    doubaoSocket2 = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket2 != null) {
                        doubaoSocket2.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Exception unused6) {
                    this.out.finish(new SpeechEvent.Failed(new SpeechFailure.Provider(new ModelError.BadResponse("Invalid Doubao ASR response", null, 2, null))));
                    doubaoSocket = (DoubaoSocket) objectRef.element;
                    if (doubaoSocket != null) {
                        doubaoSocket.close();
                    }
                    job = this.levels;
                    if (job != null) {
                    }
                    this.recorder.cancel();
                    return Unit.INSTANCE;
                }
            }
            this.recorder.cancel();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$runSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2", f = "DoubaoSpeech.kt", i = {1}, l = {117, 121, 125}, m = "invokeSuspend", n = {"connection"}, s = {"L$0"})
    static final class C17932 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<DoubaoSocket> $socket;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17932(Ref.ObjectRef<DoubaoSocket> objectRef, Continuation<? super C17932> continuation) {
            super(2, continuation);
            this.$socket = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DoubaoSpeech.this.new C17932(this.$socket, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17932) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0083  */
        /* JADX WARN: Code duplicated, block: B:23:0x008c  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:27:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:30:0x00d3 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, com.wangzan101.mika.voice.DoubaoSocket, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v6, types: [com.wangzan101.mika.voice.DoubaoSocket] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v4, types: [T] */
        /* JADX WARN: Type inference failed for: r4v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ?? r1;
            DoubaoProtocol.Response response;
            Ref.ObjectRef objectRef;
            String text;
            ?? r4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TimeoutKt.withTimeout(DoubaoSpeech.this.connectTimeoutMs, new DoubaoSpeech$runSession$2$connection$1(DoubaoSpeech.this, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    DoubaoSocket doubaoSocket = (DoubaoSocket) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r1 = doubaoSocket;
                    response = (DoubaoProtocol.Response) obj;
                    objectRef = new Ref.ObjectRef();
                    text = response.getText();
                    r4 = text;
                    if (text == null) {
                        r4 = "";
                    }
                    objectRef.element = r4;
                    if (response.getLast()) {
                        DoubaoSpeech.this.out.finish(new SpeechEvent.Final((String) objectRef.element));
                        return Unit.INSTANCE;
                    }
                    if (response.getText() != null) {
                        DoubaoSpeech.this.out.send(new SpeechEvent.Partial("", (String) objectRef.element));
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(DoubaoSpeech.this, r1, objectRef, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ?? r2 = (DoubaoSocket) obj;
            this.$socket.element = r2;
            r2.send(DoubaoProtocol.INSTANCE.initial());
            this.L$0 = r2;
            this.label = 2;
            obj = TimeoutKt.withTimeout(DoubaoSpeech.this.connectTimeoutMs, new DoubaoSpeech$runSession$2$first$1(r2, null), this);
            r1 = r2;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            response = (DoubaoProtocol.Response) obj;
            objectRef = new Ref.ObjectRef();
            text = response.getText();
            r4 = text;
            if (text == null) {
                r4 = "";
            }
            objectRef.element = r4;
            if (response.getLast()) {
                DoubaoSpeech.this.out.finish(new SpeechEvent.Final((String) objectRef.element));
                return Unit.INSTANCE;
            }
            if (response.getText() != null) {
                DoubaoSpeech.this.out.send(new SpeechEvent.Partial("", (String) objectRef.element));
            }
            this.L$0 = null;
            this.label = 3;
            if (CoroutineScopeKt.coroutineScope(new AnonymousClass1(DoubaoSpeech.this, r1, objectRef, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DoubaoSpeech.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1", f = "DoubaoSpeech.kt", i = {0}, l = {213, 169, 169}, m = "invokeSuspend", n = {"sender"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ DoubaoSocket $connection;
            final /* synthetic */ Ref.ObjectRef<String> $text;
            private /* synthetic */ Object L$0;
            boolean Z$0;
            int label;
            final /* synthetic */ DoubaoSpeech this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DoubaoSpeech doubaoSpeech, DoubaoSocket doubaoSocket, Ref.ObjectRef<String> objectRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = doubaoSpeech;
                this.$connection = doubaoSocket;
                this.$text = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$connection, this.$text, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00dd A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:32:0x00de  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Job jobLaunch$default;
                Job job;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        job = (Job) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th) {
                            Job job2 = job;
                            th = th;
                            jobLaunch$default = job2;
                            this.L$0 = th;
                            this.label = 3;
                            if (JobKt.cancelAndJoin(jobLaunch$default, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } else {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th2 = (Throwable) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            throw th2;
                        }
                        z = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    return Boxing.boxBoolean(z);
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DoubaoSpeech$runSession$2$1$result$1(this.$connection, this.$text, this.this$0, null), 3, null);
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DoubaoSpeech$runSession$2$1$sender$1(this.this$0, completableDeferredCompletableDeferred$default, this.$connection, null), 3, null);
                try {
                    DoubaoSpeech doubaoSpeech = this.this$0;
                    SelectImplementation selectImplementation = new SelectImplementation(getContext());
                    SelectImplementation selectImplementation2 = selectImplementation;
                    selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new DoubaoSpeech$runSession$2$1$finalText$1$1(null));
                    selectImplementation2.invoke((SelectClause1) completableDeferredCompletableDeferred$default.getOnAwait(), (Function2) new DoubaoSpeech$runSession$2$1$finalText$1$2(doubaoSpeech, deferredAsync$default, null));
                    this.L$0 = jobLaunch$default;
                    this.label = 1;
                    Object objDoSelect = selectImplementation.doSelect(this);
                    if (objDoSelect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunch$default;
                    obj = objDoSelect;
                } catch (Throwable th3) {
                    th = th3;
                    this.L$0 = th;
                    this.label = 3;
                    if (JobKt.cancelAndJoin(jobLaunch$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
                boolean zFinish = this.this$0.out.finish(new SpeechEvent.Final((String) obj));
                this.L$0 = null;
                this.Z$0 = zFinish;
                this.label = 2;
                if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zFinish;
                return Boxing.boxBoolean(z);
            }
        }
    }

    private final synchronized void converting() {
        if (!this.released) {
            this.released = true;
            this.out.send(SpeechEvent.Converting.INSTANCE);
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public synchronized void release() {
        if (!this.released && !this.out.getFinished() && !this.out.getCancelled()) {
            converting();
            Job job = this.levels;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.stopping = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17911(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.DoubaoSpeech$release$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DoubaoSpeech.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$release$1", f = "DoubaoSpeech.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17911(Continuation<? super C17911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DoubaoSpeech.this.new C17911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DoubaoSpeech.this.recorder.stop();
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
