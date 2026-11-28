package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.agent.DeskTurn;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u009e\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00162\u001a\b\u0002\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00162\u001e\b\u0002\u0010\u0018\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072$\b\u0002\u0010\u001a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d2$\b\u0002\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0\u00072,\b\u0002\u0010\"\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010#H\u0086@¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/calls/CallPcmBridge;", "", "capture", "Ljava/io/InputStream;", "playback", "Ljava/io/OutputStream;", "interruptPlayback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "run", "", "session", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "greeting", "", "counters", "Lcom/wangzan101/mika/calls/CallMediaCounters;", "onTranscript", "Lkotlin/Function2;", "onFinalTranscript", "playedOutputFrames", "", "awaitFarewellDrain", "Lcom/wangzan101/mika/calls/CallFarewellFence;", "commitFarewell", "Lkotlin/Function0;", "sendDtmf", "Lcom/wangzan101/mika/calls/CallDtmfResult;", "onStage", "Lcom/wangzan101/mika/calls/CallVoiceStage;", DeskTurn.STATUS, "Lkotlin/Function3;", "Lkotlinx/serialization/json/JsonObject;", "(Lcom/wangzan101/mika/calls/CallRealtimeSession;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallMediaCounters;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallPcmBridge {
    public static final int $stable = 8;
    private final InputStream capture;
    private final Function1<Continuation<? super Boolean>, Object> interruptPlayback;
    private final OutputStream playback;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$1() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallPcmBridge(InputStream capture, OutputStream playback, Function1<? super Continuation<? super Boolean>, ? extends Object> interruptPlayback) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(playback, "playback");
        Intrinsics.checkNotNullParameter(interruptPlayback, "interruptPlayback");
        this.capture = capture;
        this.playback = playback;
        this.interruptPlayback = interruptPlayback;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$3, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$3", f = "CallPcmBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Long> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxLong(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/calls/CallFarewellFence;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$4", f = "CallPcmBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CallFarewellFence, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CallFarewellFence callFarewellFence, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass4) create(callFarewellFence, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$6, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/calls/CallDtmfResult;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$6", f = "CallPcmBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<String, Continuation<? super CallDtmfResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super CallDtmfResult> continuation) {
            return ((AnonymousClass6) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CallDtmfResult.INSTANCE.rejected("unavailable", ((String) this.L$0).length());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$2(CallVoiceStage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$8, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8", f = "CallPcmBridge.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {224, 225}, m = "invokeSuspend", n = {"$this$coroutineScope", "playbackQueue", "toolJob", "farewellWaiter", "output", "eventReader", "$this$coroutineScope", "playbackQueue", "toolJob", "farewellWaiter", "output", "eventReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CallFarewellFence, Continuation<? super Boolean>, Object> $awaitFarewellDrain;
        final /* synthetic */ Function0<Boolean> $commitFarewell;
        final /* synthetic */ CallMediaCounters $counters;
        final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $desk;
        final /* synthetic */ String $greeting;
        final /* synthetic */ Function2<String, String, Unit> $onFinalTranscript;
        final /* synthetic */ Function1<CallVoiceStage, Unit> $onStage;
        final /* synthetic */ Function2<String, String, Unit> $onTranscript;
        final /* synthetic */ Function1<Continuation<? super Long>, Object> $playedOutputFrames;
        final /* synthetic */ Function2<String, Continuation<? super CallDtmfResult>, Object> $sendDtmf;
        final /* synthetic */ CallRealtimeSession $session;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ CallPcmBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass8(CallRealtimeSession callRealtimeSession, String str, CallMediaCounters callMediaCounters, CallPcmBridge callPcmBridge, Function1<? super Continuation<? super Long>, ? extends Object> function1, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, Function1<? super CallVoiceStage, Unit> function4, Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function5, Function0<Boolean> function0, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function6, Function2<? super String, ? super Continuation<? super CallDtmfResult>, ? extends Object> function7, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$session = callRealtimeSession;
            this.$greeting = str;
            this.$counters = callMediaCounters;
            this.this$0 = callPcmBridge;
            this.$playedOutputFrames = function1;
            this.$onTranscript = function2;
            this.$onFinalTranscript = function3;
            this.$onStage = function4;
            this.$awaitFarewellDrain = function5;
            this.$commitFarewell = function0;
            this.$desk = function6;
            this.$sendDtmf = function7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = new AnonymousClass8(this.$session, this.$greeting, this.$counters, this.this$0, this.$playedOutputFrames, this.$onTranscript, this.$onFinalTranscript, this.$onStage, this.$awaitFarewellDrain, this.$commitFarewell, this.$desk, this.$sendDtmf, continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:46:0x01a3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:50:0x01ae A[Catch: all -> 0x022b, TryCatch #7 {all -> 0x022b, blocks: (B:48:0x01a5, B:50:0x01ae, B:52:0x01b6, B:79:0x0216, B:81:0x021f, B:83:0x0227, B:84:0x022a), top: B:121:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:81:0x021f A[Catch: all -> 0x022b, TryCatch #7 {all -> 0x022b, blocks: (B:48:0x01a5, B:50:0x01ae, B:52:0x01b6, B:79:0x0216, B:81:0x021f, B:83:0x0227, B:84:0x022a), top: B:121:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:82:0x0225  */
        /* JADX WARN: Code duplicated, block: B:89:0x0236  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Not initialized variable reg: 8, insn: 0x022e: MOVE (r11 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:86:0x022c */
        /* JADX WARN: Type inference failed for: r6v0, types: [T, com.wangzan101.mika.calls.CallVoiceStage] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Job job;
            CallPlaybackQueue callPlaybackQueue;
            CallPlaybackQueue callPlaybackQueue2;
            CallPlaybackQueue callPlaybackQueue3;
            Job job2;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            CallPlaybackQueue callPlaybackQueue4;
            Job job3;
            Job job4;
            Ref.ObjectRef objectRef3;
            Object obj2;
            CoroutineScope coroutineScope;
            Job job5;
            CallPlaybackQueue callPlaybackQueue5;
            Job job6;
            int i;
            CancellationException cancellationException;
            Job job7;
            Job job8;
            int i2;
            CancellationException cancellationException2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            int i4 = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                    objectRef4.element = CallVoiceStage.Listening;
                    CallPlaybackQueue callPlaybackQueue6 = new CallPlaybackQueue(0, i4, defaultConstructorMarker);
                    Mutex mutexMutex$default = MutexKt.Mutex$default(false, 1, null);
                    StringBuilder sb = new StringBuilder();
                    CallFarewellPlayback callFarewellPlayback = new CallFarewellPlayback();
                    CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                    Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getIO(), null, new CallPcmBridge$run$8$output$1(callPlaybackQueue6, mutexMutex$default, this.$counters, this.this$0, null), 2, null);
                    try {
                        if (this.$session.setMuted(false)) {
                            if (!StringsKt.isBlank(this.$greeting)) {
                                try {
                                    if (!this.$session.sendGreeting(this.$greeting)) {
                                        callPlaybackQueue3 = callPlaybackQueue6;
                                        job2 = jobLaunch$default;
                                        throw new CallMediaFailure("语音服务未接受本次通话的开场白");
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    callPlaybackQueue2 = callPlaybackQueue6;
                                    job = jobLaunch$default;
                                }
                                th = th;
                                callPlaybackQueue2 = callPlaybackQueue3;
                                job = job2;
                            }
                            try {
                                Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new CallPcmBridge$run$8$eventReader$1(this.$session, BuildersKt__Builders_commonKt.launch$default(coroutineScope2, Dispatchers.getIO(), null, new CallPcmBridge$run$8$input$1(this.$session, this.$counters, this.this$0, null), 2, null), this.$counters, objectRef4, callPlaybackQueue6, callFarewellPlayback, this.$playedOutputFrames, this.this$0, this.$onTranscript, this.$onFinalTranscript, sb, objectRef5, this.$onStage, objectRef6, mutexMutex$default, coroutineScope2, this.$awaitFarewellDrain, this.$commitFarewell, completableDeferredCompletableDeferred$default, this.$desk, this.$sendDtmf, null), 3, null);
                                try {
                                    AnonymousClass8 anonymousClass8 = this;
                                    this.L$0 = coroutineScope2;
                                    callPlaybackQueue4 = callPlaybackQueue6;
                                    try {
                                        this.L$1 = callPlaybackQueue4;
                                        objectRef2 = objectRef5;
                                        try {
                                            this.L$2 = objectRef2;
                                            objectRef = objectRef6;
                                            try {
                                                this.L$3 = objectRef;
                                                job3 = jobLaunch$default;
                                                try {
                                                    this.L$4 = job3;
                                                    this.L$5 = jobLaunch$default2;
                                                    this.label = 1;
                                                    obj2 = coroutine_suspended;
                                                    if (completableDeferredCompletableDeferred$default.await(anonymousClass8) == obj2) {
                                                        return obj2;
                                                    }
                                                    coroutineScope = coroutineScope2;
                                                    job4 = jobLaunch$default2;
                                                    job5 = job3;
                                                    objectRef3 = objectRef2;
                                                    this.L$0 = coroutineScope;
                                                    this.L$1 = callPlaybackQueue4;
                                                    this.L$2 = objectRef3;
                                                    this.L$3 = objectRef;
                                                    this.L$4 = job5;
                                                    this.L$5 = job4;
                                                    this.label = 2;
                                                    if (JobKt.cancelAndJoin(job4, this) == obj2) {
                                                        return obj2;
                                                    }
                                                    callPlaybackQueue5 = callPlaybackQueue4;
                                                    job7 = job5;
                                                    invokeSuspend$cancelFarewellWaiter(objectRef);
                                                    job8 = (Job) objectRef3.element;
                                                    if (job8 != null) {
                                                        i2 = 1;
                                                        cancellationException2 = null;
                                                        Job.DefaultImpls.cancel$default(job8, (CancellationException) null, 1, (Object) null);
                                                    } else {
                                                        i2 = 1;
                                                        cancellationException2 = null;
                                                    }
                                                    Job.DefaultImpls.cancel$default(job4, cancellationException2, i2, (Object) cancellationException2);
                                                    callPlaybackQueue5.close();
                                                    Job.DefaultImpls.cancel$default(job7, cancellationException2, i2, (Object) cancellationException2);
                                                    CallPcmBridge callPcmBridge = this.this$0;
                                                    Result.Companion companion = Result.INSTANCE;
                                                    callPcmBridge.capture.close();
                                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                                    CallPcmBridge callPcmBridge2 = this.this$0;
                                                    Result.Companion companion2 = Result.INSTANCE;
                                                    callPcmBridge2.playback.close();
                                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                                    return Unit.INSTANCE;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    job4 = jobLaunch$default2;
                                                    objectRef3 = objectRef2;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                job3 = jobLaunch$default;
                                                job4 = jobLaunch$default2;
                                                objectRef3 = objectRef2;
                                                invokeSuspend$cancelFarewellWaiter(objectRef);
                                                job6 = (Job) objectRef3.element;
                                                if (job6 != null) {
                                                    i = 1;
                                                    cancellationException = null;
                                                    Job.DefaultImpls.cancel$default(job6, (CancellationException) null, 1, (Object) null);
                                                } else {
                                                    i = 1;
                                                    cancellationException = null;
                                                }
                                                Job.DefaultImpls.cancel$default(job4, cancellationException, i, (Object) cancellationException);
                                                throw th;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            objectRef = objectRef6;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        objectRef = objectRef6;
                                        objectRef2 = objectRef5;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    objectRef = objectRef6;
                                    objectRef2 = objectRef5;
                                    callPlaybackQueue4 = callPlaybackQueue6;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                callPlaybackQueue3 = callPlaybackQueue6;
                                job2 = jobLaunch$default;
                            }
                        } else {
                            callPlaybackQueue3 = callPlaybackQueue6;
                            job2 = jobLaunch$default;
                            try {
                                throw new CallMediaFailure("语音服务未接受本次通话的开场白");
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        callPlaybackQueue2 = callPlaybackQueue6;
                        job = jobLaunch$default;
                    }
                    callPlaybackQueue2.close();
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    CallPcmBridge callPcmBridge3 = this.this$0;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        callPcmBridge3.capture.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th11) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th11));
                    }
                    CallPcmBridge callPcmBridge4 = this.this$0;
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        callPcmBridge4.playback.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        throw th;
                    } catch (Throwable th12) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th12));
                        throw th;
                    }
                }
                if (i3 == 1) {
                    job4 = (Job) this.L$5;
                    Job job9 = (Job) this.L$4;
                    Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$3;
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$2;
                    CallPlaybackQueue callPlaybackQueue7 = (CallPlaybackQueue) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        job5 = job9;
                        objectRef = objectRef7;
                        objectRef3 = objectRef8;
                        callPlaybackQueue4 = callPlaybackQueue7;
                        obj2 = coroutine_suspended;
                        try {
                            this.L$0 = coroutineScope;
                            this.L$1 = callPlaybackQueue4;
                            this.L$2 = objectRef3;
                            this.L$3 = objectRef;
                            this.L$4 = job5;
                            this.L$5 = job4;
                            this.label = 2;
                            if (JobKt.cancelAndJoin(job4, this) == obj2) {
                                return obj2;
                            }
                            callPlaybackQueue5 = callPlaybackQueue4;
                            job7 = job5;
                            invokeSuspend$cancelFarewellWaiter(objectRef);
                            job8 = (Job) objectRef3.element;
                            if (job8 != null) {
                                i2 = 1;
                                cancellationException2 = null;
                                Job.DefaultImpls.cancel$default(job8, (CancellationException) null, 1, (Object) null);
                            } else {
                                i2 = 1;
                                cancellationException2 = null;
                            }
                            Job.DefaultImpls.cancel$default(job4, cancellationException2, i2, (Object) cancellationException2);
                            callPlaybackQueue5.close();
                            Job.DefaultImpls.cancel$default(job7, cancellationException2, i2, (Object) cancellationException2);
                            CallPcmBridge callPcmBridge5 = this.this$0;
                            Result.Companion companion7 = Result.INSTANCE;
                            callPcmBridge5.capture.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            CallPcmBridge callPcmBridge6 = this.this$0;
                            Result.Companion companion8 = Result.INSTANCE;
                            callPcmBridge6.playback.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        } catch (Throwable th13) {
                            th = th13;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        objectRef = objectRef7;
                        objectRef3 = objectRef8;
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job4 = (Job) this.L$5;
                    Job job10 = (Job) this.L$4;
                    objectRef = (Ref.ObjectRef) this.L$3;
                    objectRef3 = (Ref.ObjectRef) this.L$2;
                    callPlaybackQueue5 = (CallPlaybackQueue) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        job7 = job10;
                        invokeSuspend$cancelFarewellWaiter(objectRef);
                        job8 = (Job) objectRef3.element;
                        if (job8 != null) {
                            i2 = 1;
                            cancellationException2 = null;
                            Job.DefaultImpls.cancel$default(job8, (CancellationException) null, 1, (Object) null);
                        } else {
                            i2 = 1;
                            cancellationException2 = null;
                        }
                        Job.DefaultImpls.cancel$default(job4, cancellationException2, i2, (Object) cancellationException2);
                        callPlaybackQueue5.close();
                        Job.DefaultImpls.cancel$default(job7, cancellationException2, i2, (Object) cancellationException2);
                        CallPcmBridge callPcmBridge7 = this.this$0;
                        try {
                            Result.Companion companion9 = Result.INSTANCE;
                            callPcmBridge7.capture.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th15) {
                            Result.Companion companion10 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th15));
                        }
                        CallPcmBridge callPcmBridge8 = this.this$0;
                        try {
                            Result.Companion companion11 = Result.INSTANCE;
                            callPcmBridge8.playback.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th16) {
                            Result.Companion companion12 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th16));
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th17) {
                        th = th17;
                    }
                }
                invokeSuspend$cancelFarewellWaiter(objectRef);
                job6 = (Job) objectRef3.element;
                if (job6 != null) {
                    i = 1;
                    cancellationException = null;
                    Job.DefaultImpls.cancel$default(job6, (CancellationException) null, 1, (Object) null);
                } else {
                    i = 1;
                    cancellationException = null;
                }
                Job.DefaultImpls.cancel$default(job4, cancellationException, i, (Object) cancellationException);
                throw th;
            } catch (Throwable th18) {
                th = th18;
                job = 2;
                callPlaybackQueue2 = callPlaybackQueue;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$cancelFarewellWaiter(Ref.ObjectRef<Job> objectRef) {
            Job job = objectRef.element;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            objectRef.element = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlinx.coroutines.Job] */
        public static final void invokeSuspend$checkFarewell(Ref.ObjectRef<Job> objectRef, CallFarewellPlayback callFarewellPlayback, Ref.ObjectRef<Job> objectRef2, CoroutineScope coroutineScope, Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function2, Function0<Boolean> function0, CompletableDeferred<Unit> completableDeferred) {
            CallFarewellFence callFarewellFenceTakeFence;
            Job job = objectRef.element;
            if ((job == null || !job.isActive()) && (callFarewellFenceTakeFence = callFarewellPlayback.takeFence()) != null) {
                objectRef2.element = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallPcmBridge$run$8$checkFarewell$1(function2, callFarewellFenceTakeFence, function0, completableDeferred, null), 3, null);
            }
        }

        static /* synthetic */ void invokeSuspend$flushAssistantText$default(StringBuilder sb, Function2 function2, Function2 function3, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            invokeSuspend$flushAssistantText(sb, function2, function3, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$flushAssistantText(StringBuilder sb, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, boolean z) {
            if (!StringsKt.isBlank(sb)) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                function2.invoke("assistant", string);
                if (z) {
                    function3.invoke("assistant", string);
                }
            }
            StringsKt.clear(sb);
        }
    }

    public final Object run(CallRealtimeSession callRealtimeSession, String str, CallMediaCounters callMediaCounters, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, Function1<? super Continuation<? super Long>, ? extends Object> function1, Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function4, Function0<Boolean> function0, Function2<? super String, ? super Continuation<? super CallDtmfResult>, ? extends Object> function5, Function1<? super CallVoiceStage, Unit> function6, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function7, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass8(callRealtimeSession, str, callMediaCounters, this, function1, function2, function3, function6, function4, function0, function7, function5, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }
}
