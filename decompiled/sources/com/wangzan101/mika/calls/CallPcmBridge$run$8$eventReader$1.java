package com.wangzan101.mika.calls;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1", f = "CallPcmBridge.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
final class CallPcmBridge$run$8$eventReader$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $$this$coroutineScope;
    final /* synthetic */ StringBuilder $assistantText;
    final /* synthetic */ Function2<CallFarewellFence, Continuation<? super Boolean>, Object> $awaitFarewellDrain;
    final /* synthetic */ Function0<Boolean> $commitFarewell;
    final /* synthetic */ CallMediaCounters $counters;
    final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $desk;
    final /* synthetic */ CallFarewellPlayback $farewell;
    final /* synthetic */ Ref.ObjectRef<Job> $farewellWaiter;
    final /* synthetic */ CompletableDeferred<Unit> $finished;
    final /* synthetic */ Job $input;
    final /* synthetic */ Function2<String, String, Unit> $onFinalTranscript;
    final /* synthetic */ Function1<CallVoiceStage, Unit> $onStage;
    final /* synthetic */ Function2<String, String, Unit> $onTranscript;
    final /* synthetic */ CallPlaybackQueue $playbackQueue;
    final /* synthetic */ Function1<Continuation<? super Long>, Object> $playedOutputFrames;
    final /* synthetic */ Function2<String, Continuation<? super CallDtmfResult>, Object> $sendDtmf;
    final /* synthetic */ CallRealtimeSession $session;
    final /* synthetic */ Ref.ObjectRef<CallVoiceStage> $stage;
    final /* synthetic */ Ref.ObjectRef<Job> $toolJob;
    final /* synthetic */ Mutex $writerLock;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CallPcmBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallPcmBridge$run$8$eventReader$1(CallRealtimeSession callRealtimeSession, Job job, CallMediaCounters callMediaCounters, Ref.ObjectRef<CallVoiceStage> objectRef, CallPlaybackQueue callPlaybackQueue, CallFarewellPlayback callFarewellPlayback, Function1<? super Continuation<? super Long>, ? extends Object> function1, CallPcmBridge callPcmBridge, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, StringBuilder sb, Ref.ObjectRef<Job> objectRef2, Function1<? super CallVoiceStage, Unit> function4, Ref.ObjectRef<Job> objectRef3, Mutex mutex, CoroutineScope coroutineScope, Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function5, Function0<Boolean> function0, CompletableDeferred<Unit> completableDeferred, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function6, Function2<? super String, ? super Continuation<? super CallDtmfResult>, ? extends Object> function7, Continuation<? super CallPcmBridge$run$8$eventReader$1> continuation) {
        super(2, continuation);
        this.$session = callRealtimeSession;
        this.$input = job;
        this.$counters = callMediaCounters;
        this.$stage = objectRef;
        this.$playbackQueue = callPlaybackQueue;
        this.$farewell = callFarewellPlayback;
        this.$playedOutputFrames = function1;
        this.this$0 = callPcmBridge;
        this.$onTranscript = function2;
        this.$onFinalTranscript = function3;
        this.$assistantText = sb;
        this.$toolJob = objectRef2;
        this.$onStage = function4;
        this.$farewellWaiter = objectRef3;
        this.$writerLock = mutex;
        this.$$this$coroutineScope = coroutineScope;
        this.$awaitFarewellDrain = function5;
        this.$commitFarewell = function0;
        this.$finished = completableDeferred;
        this.$desk = function6;
        this.$sendDtmf = function7;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CallPcmBridge$run$8$eventReader$1 callPcmBridge$run$8$eventReader$1 = new CallPcmBridge$run$8$eventReader$1(this.$session, this.$input, this.$counters, this.$stage, this.$playbackQueue, this.$farewell, this.$playedOutputFrames, this.this$0, this.$onTranscript, this.$onFinalTranscript, this.$assistantText, this.$toolJob, this.$onStage, this.$farewellWaiter, this.$writerLock, this.$$this$coroutineScope, this.$awaitFarewellDrain, this.$commitFarewell, this.$finished, this.$desk, this.$sendDtmf, continuation);
        callPcmBridge$run$8$eventReader$1.L$0 = obj;
        return callPcmBridge$run$8$eventReader$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallPcmBridge$run$8$eventReader$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                this.label = 1;
                if (this.$session.getEvents().collect(new AnonymousClass1(this.$counters, this.$stage, this.$playbackQueue, this.$farewell, this.$session, this.$playedOutputFrames, this.this$0, this.$onTranscript, this.$onFinalTranscript, this.$assistantText, coroutineScope, this.$toolJob, this.$onStage, this.$farewellWaiter, this.$writerLock, this.$$this$coroutineScope, this.$awaitFarewellDrain, this.$commitFarewell, this.$finished, this.$desk, this.$sendDtmf), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new CallMediaFailure("实时语音连接已断开，电话由系统处理");
        } catch (Throwable th) {
            Job.DefaultImpls.cancel$default(this.$input, (CancellationException) null, 1, (Object) null);
            CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText$default(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, false, 8, null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallPcmBridge.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ CoroutineScope $$this$coroutineScope;
        final /* synthetic */ CoroutineScope $$this$launch;
        final /* synthetic */ StringBuilder $assistantText;
        final /* synthetic */ Function2<CallFarewellFence, Continuation<? super Boolean>, Object> $awaitFarewellDrain;
        final /* synthetic */ Function0<Boolean> $commitFarewell;
        final /* synthetic */ CallMediaCounters $counters;
        final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $desk;
        final /* synthetic */ CallFarewellPlayback $farewell;
        final /* synthetic */ Ref.ObjectRef<Job> $farewellWaiter;
        final /* synthetic */ CompletableDeferred<Unit> $finished;
        final /* synthetic */ Function2<String, String, Unit> $onFinalTranscript;
        final /* synthetic */ Function1<CallVoiceStage, Unit> $onStage;
        final /* synthetic */ Function2<String, String, Unit> $onTranscript;
        final /* synthetic */ CallPlaybackQueue $playbackQueue;
        final /* synthetic */ Function1<Continuation<? super Long>, Object> $playedOutputFrames;
        final /* synthetic */ Function2<String, Continuation<? super CallDtmfResult>, Object> $sendDtmf;
        final /* synthetic */ CallRealtimeSession $session;
        final /* synthetic */ Ref.ObjectRef<CallVoiceStage> $stage;
        final /* synthetic */ Ref.ObjectRef<Job> $toolJob;
        final /* synthetic */ Mutex $writerLock;
        final /* synthetic */ CallPcmBridge this$0;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(CallMediaCounters callMediaCounters, Ref.ObjectRef<CallVoiceStage> objectRef, CallPlaybackQueue callPlaybackQueue, CallFarewellPlayback callFarewellPlayback, CallRealtimeSession callRealtimeSession, Function1<? super Continuation<? super Long>, ? extends Object> function1, CallPcmBridge callPcmBridge, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function3, StringBuilder sb, CoroutineScope coroutineScope, Ref.ObjectRef<Job> objectRef2, Function1<? super CallVoiceStage, Unit> function4, Ref.ObjectRef<Job> objectRef3, Mutex mutex, CoroutineScope coroutineScope2, Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function5, Function0<Boolean> function0, CompletableDeferred<Unit> completableDeferred, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function6, Function2<? super String, ? super Continuation<? super CallDtmfResult>, ? extends Object> function7) {
            this.$counters = callMediaCounters;
            this.$stage = objectRef;
            this.$playbackQueue = callPlaybackQueue;
            this.$farewell = callFarewellPlayback;
            this.$session = callRealtimeSession;
            this.$playedOutputFrames = function1;
            this.this$0 = callPcmBridge;
            this.$onTranscript = function2;
            this.$onFinalTranscript = function3;
            this.$assistantText = sb;
            this.$$this$launch = coroutineScope;
            this.$toolJob = objectRef2;
            this.$onStage = function4;
            this.$farewellWaiter = objectRef3;
            this.$writerLock = mutex;
            this.$$this$coroutineScope = coroutineScope2;
            this.$awaitFarewellDrain = function5;
            this.$commitFarewell = function0;
            this.$finished = completableDeferred;
            this.$desk = function6;
            this.$sendDtmf = function7;
        }

        /* JADX WARN: Code duplicated, block: B:135:0x02fd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:138:0x0306  */
        /* JADX WARN: Code duplicated, block: B:140:0x031f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:141:0x0320  */
        /* JADX WARN: Code duplicated, block: B:144:0x032c  */
        /* JADX WARN: Code duplicated, block: B:145:0x032e  */
        /* JADX WARN: Code duplicated, block: B:146:0x0330 A[PHI: r4 r11
  0x0330: PHI (r4v25 com.wangzan101.mika.calls.CallPlaybackTruncation) = (r4v24 com.wangzan101.mika.calls.CallPlaybackTruncation), (r4v27 com.wangzan101.mika.calls.CallPlaybackTruncation) binds: [B:137:0x0304, B:145:0x032e] A[DONT_GENERATE, DONT_INLINE]
  0x0330: PHI (r11v9 long) = (r11v8 long), (r11v10 long) binds: [B:137:0x0304, B:145:0x032e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:148:0x0334  */
        /* JADX WARN: Code duplicated, block: B:150:0x033b  */
        /* JADX WARN: Code duplicated, block: B:155:0x034a  */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object emit(VolcRealtimeEvent volcRealtimeEvent, Continuation<? super Unit> continuation) throws VolcRealtimeException, CallMediaFailure {
            CallPcmBridge$run$8$eventReader$1$1$emit$1 callPcmBridge$run$8$eventReader$1$1$emit$1;
            CallPlaybackTruncation callPlaybackTruncation;
            long jLongValue;
            JsonPrimitive jsonPrimitive;
            CallPlaybackTruncation callPlaybackTruncation2;
            long j;
            if (continuation instanceof CallPcmBridge$run$8$eventReader$1$1$emit$1) {
                callPcmBridge$run$8$eventReader$1$1$emit$1 = (CallPcmBridge$run$8$eventReader$1$1$emit$1) continuation;
                if ((callPcmBridge$run$8$eventReader$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    callPcmBridge$run$8$eventReader$1$1$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    callPcmBridge$run$8$eventReader$1$1$emit$1 = new CallPcmBridge$run$8$eventReader$1$1$emit$1(this, continuation);
                }
            } else {
                callPcmBridge$run$8$eventReader$1$1$emit$1 = new CallPcmBridge$run$8$eventReader$1$1$emit$1(this, continuation);
            }
            Object objInvoke = callPcmBridge$run$8$eventReader$1$1$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = callPcmBridge$run$8$eventReader$1$1$emit$1.label;
            boolean z = false;
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                CallMediaCounters callMediaCounters = this.$counters;
                if (callMediaCounters != null) {
                    callMediaCounters.eventReceived(volcRealtimeEvent);
                }
                T t = (T) CallVoiceStage.INSTANCE.after(this.$stage.element, volcRealtimeEvent);
                if (t == this.$stage.element) {
                    t = null;
                }
                if (t != null) {
                    Ref.ObjectRef<CallVoiceStage> objectRef = this.$stage;
                    Function1<CallVoiceStage, Unit> function1 = this.$onStage;
                    objectRef.element = t;
                    function1.invoke(t);
                }
                if (volcRealtimeEvent instanceof VolcRealtimeEvent.Audio) {
                    VolcRealtimeEvent.Audio audio = (VolcRealtimeEvent.Audio) volcRealtimeEvent;
                    Integer numOffer = this.$playbackQueue.offer(audio.getPcm());
                    if (numOffer == null) {
                        CallMediaCounters callMediaCounters2 = this.$counters;
                        if (callMediaCounters2 != null) {
                            callMediaCounters2.outputRejected();
                        }
                        throw new CallMediaFailure("通话待播音频积压超过安全上限，已交还系统");
                    }
                    CallPcmBridge.AnonymousClass8.invokeSuspend$cancelFarewellWaiter(this.$farewellWaiter);
                    this.$farewell.audio(audio.getPcm().length);
                    CallMediaCounters callMediaCounters3 = this.$counters;
                    if (callMediaCounters3 != null) {
                        callMediaCounters3.outputQueued(numOffer.intValue());
                    }
                } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserSpeaking.INSTANCE) || Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantInterrupted.INSTANCE)) {
                    CallPcmBridge.AnonymousClass8.invokeSuspend$cancelFarewellWaiter(this.$farewellWaiter);
                    this.$farewell.cancelCandidate();
                    if (this.$farewell.getHasPlaybackSinceFlush()) {
                        this.$playbackQueue.invalidate();
                        CallPlaybackTruncation playbackTruncation = this.$session.getPlaybackTruncation();
                        callPlaybackTruncation = (playbackTruncation == null || !playbackTruncation.getHasAudio$app_release()) ? null : playbackTruncation;
                        if (callPlaybackTruncation != null) {
                            Function1<Continuation<? super Long>, Object> function2 = this.$playedOutputFrames;
                            callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
                            callPcmBridge$run$8$eventReader$1$1$emit$1.label = 1;
                            objInvoke = function2.invoke(callPcmBridge$run$8$eventReader$1$1$emit$1);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            jLongValue = 0;
                        }
                        Function1 function3 = this.this$0.interruptPlayback;
                        callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
                        callPcmBridge$run$8$eventReader$1$1$emit$1.J$0 = jLongValue;
                        callPcmBridge$run$8$eventReader$1$1$emit$1.label = 2;
                        objInvoke = function3.invoke(callPcmBridge$run$8$eventReader$1$1$emit$1);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objInvoke).booleanValue()) {
                            CallPcmBridge$run$8$eventReader$1$1$cleared$1 callPcmBridge$run$8$eventReader$1$1$cleared$1 = new CallPcmBridge$run$8$eventReader$1$1$cleared$1(this.$writerLock, this.this$0, null);
                            callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
                            callPcmBridge$run$8$eventReader$1$1$emit$1.J$0 = jLongValue;
                            callPcmBridge$run$8$eventReader$1$1$emit$1.label = 3;
                            objInvoke = TimeoutKt.withTimeoutOrNull(750L, callPcmBridge$run$8$eventReader$1$1$cleared$1, callPcmBridge$run$8$eventReader$1$1$emit$1);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            callPlaybackTruncation2 = callPlaybackTruncation;
                            j = jLongValue;
                            if (Intrinsics.areEqual(objInvoke, Boxing.boxBoolean(true))) {
                                z = true;
                            } else {
                                jLongValue = j;
                                callPlaybackTruncation = callPlaybackTruncation2;
                                callPlaybackTruncation2 = callPlaybackTruncation;
                                j = jLongValue;
                            }
                        } else {
                            callPlaybackTruncation2 = callPlaybackTruncation;
                            j = jLongValue;
                        }
                        if (z) {
                            throw new CallMediaFailure("通话音频无法及时停止，已交还系统");
                        }
                        this.$farewell.afterPairedFlush();
                        if (callPlaybackTruncation2 != null) {
                            throw new CallMediaFailure("无法同步已播放的电话音频，已交还系统");
                        }
                    }
                    CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText$default(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, false, 8, null);
                } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.UserTranscript) {
                    VolcRealtimeEvent.UserTranscript userTranscript = (VolcRealtimeEvent.UserTranscript) volcRealtimeEvent;
                    if (userTranscript.isCurrentTurn()) {
                        CallPcmBridge.AnonymousClass8.invokeSuspend$cancelFarewellWaiter(this.$farewellWaiter);
                    }
                    if (userTranscript.isFinal()) {
                        if (userTranscript.isCurrentTurn()) {
                            CallFarewellPlayback callFarewellPlayback = this.$farewell;
                            String text = userTranscript.getText();
                            if (userTranscript.isCompleteFinal() && !userTranscript.getHasUnresolvedPriorTurn()) {
                                z = true;
                            }
                            callFarewellPlayback.callerFinal(text, z);
                        }
                        this.$onTranscript.invoke("caller", userTranscript.getText());
                        this.$onFinalTranscript.invoke("caller", userTranscript.getText());
                    } else if (userTranscript.isCurrentTurn()) {
                        this.$farewell.cancelCandidate();
                    }
                } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantAudioStarted.INSTANCE)) {
                    CallPcmBridge.AnonymousClass8.invokeSuspend$cancelFarewellWaiter(this.$farewellWaiter);
                    this.$farewell.audioStarted();
                } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantAudioEnded.INSTANCE)) {
                    this.$farewell.audioEnded();
                    CallPcmBridge.AnonymousClass8.invokeSuspend$checkFarewell(this.$toolJob, this.$farewell, this.$farewellWaiter, this.$$this$coroutineScope, this.$awaitFarewellDrain, this.$commitFarewell, this.$finished);
                } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.AssistantTranscript) {
                    int length = 600 - this.$assistantText.length();
                    if (length > 0) {
                        this.$assistantText.append(StringsKt.take(((VolcRealtimeEvent.AssistantTranscript) volcRealtimeEvent).getDelta(), length));
                    }
                } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantTextEnded.INSTANCE)) {
                    CallFarewellPlayback callFarewellPlayback2 = this.$farewell;
                    String string = this.$assistantText.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    callFarewellPlayback2.assistantFinal(string);
                    CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, true);
                    CallPcmBridge.AnonymousClass8.invokeSuspend$checkFarewell(this.$toolJob, this.$farewell, this.$farewellWaiter, this.$$this$coroutineScope, this.$awaitFarewellDrain, this.$commitFarewell, this.$finished);
                } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.FunctionCall) {
                    CallPcmBridge.AnonymousClass8.invokeSuspend$cancelFarewellWaiter(this.$farewellWaiter);
                    this.$farewell.cancelCandidate();
                    VolcRealtimeEvent.FunctionCall functionCall = (VolcRealtimeEvent.FunctionCall) volcRealtimeEvent;
                    if (CallPcmBridgeKt.callToolRoute(functionCall.getName()) == CallToolRoute.Desk) {
                        BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, null, null, new AnonymousClass3(this.$desk, volcRealtimeEvent, this.$session, null), 3, null);
                        return Unit.INSTANCE;
                    }
                    JsonElement jsonElement = (JsonElement) functionCall.getArguments().get((Object) "digits");
                    String content = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive.getContent();
                    if (content == null) {
                        content = "";
                    }
                    String str = content;
                    String str2 = str;
                    if (str2.length() == 0 || str.length() > 32) {
                        emit$reply(this.$session, volcRealtimeEvent, CallDtmfResult.Companion.rejected$default(CallDtmfResult.INSTANCE, "invalid_digits", 0, 2, null));
                        break;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < str2.length()) {
                            if (!StringsKt.contains$default((CharSequence) "0123456789*#", str2.charAt(i2), false, 2, (Object) null)) {
                                emit$reply(this.$session, volcRealtimeEvent, CallDtmfResult.Companion.rejected$default(CallDtmfResult.INSTANCE, "invalid_digits", 0, 2, null));
                                break;
                            }
                            i2++;
                        } else {
                            Job job = this.$toolJob.element;
                            if (job == null || !job.isActive()) {
                                this.$toolJob.element = (T) BuildersKt__Builders_commonKt.launch$default(this.$$this$launch, null, null, new AnonymousClass5(this.$sendDtmf, str, this.$farewell, this.$session, volcRealtimeEvent, null), 3, null);
                                break;
                            }
                            emit$reply(this.$session, volcRealtimeEvent, CallDtmfResult.INSTANCE.rejected("busy", str.length()));
                            break;
                        }
                    }
                } else {
                    if (volcRealtimeEvent instanceof VolcRealtimeEvent.Failed) {
                        throw ((VolcRealtimeEvent.Failed) volcRealtimeEvent).getError();
                    }
                    if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.Closed.INSTANCE)) {
                        throw new CallMediaFailure("实时语音会话已结束，电话由系统处理");
                    }
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                callPlaybackTruncation = (CallPlaybackTruncation) callPcmBridge$run$8$eventReader$1$1$emit$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i == 2) {
                    long j2 = callPcmBridge$run$8$eventReader$1$1$emit$1.J$0;
                    CallPlaybackTruncation callPlaybackTruncation3 = (CallPlaybackTruncation) callPcmBridge$run$8$eventReader$1$1$emit$1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    jLongValue = j2;
                    callPlaybackTruncation = callPlaybackTruncation3;
                    if (((Boolean) objInvoke).booleanValue()) {
                        CallPcmBridge$run$8$eventReader$1$1$cleared$1 callPcmBridge$run$8$eventReader$1$1$cleared$2 = new CallPcmBridge$run$8$eventReader$1$1$cleared$1(this.$writerLock, this.this$0, null);
                        callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
                        callPcmBridge$run$8$eventReader$1$1$emit$1.J$0 = jLongValue;
                        callPcmBridge$run$8$eventReader$1$1$emit$1.label = 3;
                        objInvoke = TimeoutKt.withTimeoutOrNull(750L, callPcmBridge$run$8$eventReader$1$1$cleared$2, callPcmBridge$run$8$eventReader$1$1$emit$1);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        callPlaybackTruncation2 = callPlaybackTruncation;
                        j = jLongValue;
                    } else {
                        callPlaybackTruncation2 = callPlaybackTruncation;
                        j = jLongValue;
                    }
                    if (z) {
                        throw new CallMediaFailure("通话音频无法及时停止，已交还系统");
                    }
                    this.$farewell.afterPairedFlush();
                    if (callPlaybackTruncation2 != null && !callPlaybackTruncation2.interrupt$app_release(j)) {
                        throw new CallMediaFailure("无法同步已播放的电话音频，已交还系统");
                    }
                    CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText$default(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, false, 8, null);
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = callPcmBridge$run$8$eventReader$1$1$emit$1.J$0;
                callPlaybackTruncation2 = (CallPlaybackTruncation) callPcmBridge$run$8$eventReader$1$1$emit$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            if (Intrinsics.areEqual(objInvoke, Boxing.boxBoolean(true))) {
                z = true;
            } else {
                jLongValue = j;
                callPlaybackTruncation = callPlaybackTruncation2;
                callPlaybackTruncation2 = callPlaybackTruncation;
                j = jLongValue;
            }
            if (z) {
                throw new CallMediaFailure("通话音频无法及时停止，已交还系统");
            }
            this.$farewell.afterPairedFlush();
            if (callPlaybackTruncation2 != null) {
                throw new CallMediaFailure("无法同步已播放的电话音频，已交还系统");
            }
            CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText$default(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, false, 8, null);
            return Unit.INSTANCE;
            jLongValue = ((Number) objInvoke).longValue();
            Function1 function4 = this.this$0.interruptPlayback;
            callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
            callPcmBridge$run$8$eventReader$1$1$emit$1.J$0 = jLongValue;
            callPcmBridge$run$8$eventReader$1$1$emit$1.label = 2;
            objInvoke = function4.invoke(callPcmBridge$run$8$eventReader$1$1$emit$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objInvoke).booleanValue()) {
                CallPcmBridge$run$8$eventReader$1$1$cleared$1 callPcmBridge$run$8$eventReader$1$1$cleared$3 = new CallPcmBridge$run$8$eventReader$1$1$cleared$1(this.$writerLock, this.this$0, null);
                callPcmBridge$run$8$eventReader$1$1$emit$1.L$0 = callPlaybackTruncation;
                callPcmBridge$run$8$eventReader$1$1$emit$1.J$0 = jLongValue;
                callPcmBridge$run$8$eventReader$1$1$emit$1.label = 3;
                objInvoke = TimeoutKt.withTimeoutOrNull(750L, callPcmBridge$run$8$eventReader$1$1$cleared$3, callPcmBridge$run$8$eventReader$1$1$emit$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                callPlaybackTruncation2 = callPlaybackTruncation;
                j = jLongValue;
                if (Intrinsics.areEqual(objInvoke, Boxing.boxBoolean(true))) {
                    z = true;
                } else {
                    jLongValue = j;
                    callPlaybackTruncation = callPlaybackTruncation2;
                    callPlaybackTruncation2 = callPlaybackTruncation;
                    j = jLongValue;
                }
            } else {
                callPlaybackTruncation2 = callPlaybackTruncation;
                j = jLongValue;
            }
            if (z) {
                throw new CallMediaFailure("通话音频无法及时停止，已交还系统");
            }
            this.$farewell.afterPairedFlush();
            if (callPlaybackTruncation2 != null) {
                throw new CallMediaFailure("无法同步已播放的电话音频，已交还系统");
            }
            CallPcmBridge.AnonymousClass8.invokeSuspend$flushAssistantText$default(this.$assistantText, this.$onTranscript, this.$onFinalTranscript, false, 8, null);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((VolcRealtimeEvent) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: CallPcmBridge.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1$3", f = "CallPcmBridge.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function3<String, JsonObject, Continuation<? super JsonObject>, Object> $desk;
            final /* synthetic */ VolcRealtimeEvent $event;
            final /* synthetic */ CallRealtimeSession $session;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3, VolcRealtimeEvent volcRealtimeEvent, CallRealtimeSession callRealtimeSession, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$desk = function3;
                this.$event = volcRealtimeEvent;
                this.$session = callRealtimeSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$desk, this.$event, this.$session, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: CancellationException -> 0x0011, Exception -> 0x004e, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0011, Exception -> 0x004e, blocks: (B:5:0x000d, B:17:0x003b, B:19:0x003f, B:12:0x001e, B:14:0x0022), top: B:29:0x0009 }] */
            /* JADX WARN: Code duplicated, block: B:24:0x006c  */
            /* JADX WARN: Code duplicated, block: B:26:0x006f  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws CallMediaFailure {
                JsonObject jsonObjectBuild;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function3<String, JsonObject, Continuation<? super JsonObject>, Object> function3 = this.$desk;
                        if (function3 != null) {
                            String name = ((VolcRealtimeEvent.FunctionCall) this.$event).getName();
                            JsonObject arguments = ((VolcRealtimeEvent.FunctionCall) this.$event).getArguments();
                            this.label = 1;
                            obj = function3.invoke(name, arguments, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "unsupported");
                            jsonObjectBuild = jsonObjectBuilder.build();
                        }
                        if (this.$session.sendToolResult(((VolcRealtimeEvent.FunctionCall) this.$event).getCallId(), jsonObjectBuild)) {
                            throw new CallMediaFailure("电话前台结果无法回传，已交还系统");
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    jsonObjectBuild = (JsonObject) obj;
                    if (jsonObjectBuild == null) {
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder2, NotificationCompat.CATEGORY_STATUS, "unsupported");
                        jsonObjectBuild = jsonObjectBuilder2.build();
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, NotificationCompat.CATEGORY_STATUS, "failed");
                    jsonObjectBuild = jsonObjectBuilder3.build();
                }
                if (this.$session.sendToolResult(((VolcRealtimeEvent.FunctionCall) this.$event).getCallId(), jsonObjectBuild)) {
                    throw new CallMediaFailure("电话前台结果无法回传，已交还系统");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void emit$reply(CallRealtimeSession callRealtimeSession, VolcRealtimeEvent volcRealtimeEvent, CallDtmfResult callDtmfResult) throws CallMediaFailure {
            String callId = ((VolcRealtimeEvent.FunctionCall) volcRealtimeEvent).getCallId();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, callDtmfResult.getStatus());
            JsonElementBuildersKt.put(jsonObjectBuilder, "sent_digits", Integer.valueOf(callDtmfResult.getSentDigits()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "requested_digits", Integer.valueOf(callDtmfResult.getRequestedDigits()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "remote_confirmed", (Boolean) false);
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_NEXT, "Wait for the next phone prompt; never retry uncertain or partial input automatically.");
            Unit unit = Unit.INSTANCE;
            if (!callRealtimeSession.sendToolResult(callId, jsonObjectBuilder.build())) {
                throw new CallMediaFailure("电话按键结果无法回传，已交还系统");
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: CallPcmBridge.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1$5", f = "CallPcmBridge.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $digits;
            final /* synthetic */ VolcRealtimeEvent $event;
            final /* synthetic */ CallFarewellPlayback $farewell;
            final /* synthetic */ Function2<String, Continuation<? super CallDtmfResult>, Object> $sendDtmf;
            final /* synthetic */ CallRealtimeSession $session;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass5(Function2<? super String, ? super Continuation<? super CallDtmfResult>, ? extends Object> function2, String str, CallFarewellPlayback callFarewellPlayback, CallRealtimeSession callRealtimeSession, VolcRealtimeEvent volcRealtimeEvent, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$sendDtmf = function2;
                this.$digits = str;
                this.$farewell = callFarewellPlayback;
                this.$session = callRealtimeSession;
                this.$event = volcRealtimeEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$sendDtmf, this.$digits, this.$farewell, this.$session, this.$event, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws CallMediaFailure {
                CallDtmfResult callDtmfResultRejected;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<String, Continuation<? super CallDtmfResult>, Object> function2 = this.$sendDtmf;
                        String str = this.$digits;
                        this.label = 1;
                        obj = function2.invoke(str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    callDtmfResultRejected = (CallDtmfResult) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    callDtmfResultRejected = CallDtmfResult.INSTANCE.rejected("execution_uncertain", this.$digits.length());
                }
                AnonymousClass1.emit$reply(this.$session, this.$event, callDtmfResultRejected);
                this.$farewell.cancelCandidate();
                return Unit.INSTANCE;
            }
        }
    }
}
