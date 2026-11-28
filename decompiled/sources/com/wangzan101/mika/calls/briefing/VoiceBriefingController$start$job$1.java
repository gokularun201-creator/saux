package com.wangzan101.mika.calls.briefing;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallPlaybackTruncation;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.ui.theme.MikaMotion;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1", f = "VoiceBriefingController.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5}, l = {130, 216, 216, 216, 216, 216}, m = "invokeSuspend", n = {"provider", "localAudio", "authorized", "cleanlyClosed", "audioFailure", "valid", "localAudio", "authorized", "cleanlyClosed", "audioFailure", "valid", "localAudio", "authorized", "cleanlyClosed", "failure", "audioFailure", "valid", "localAudio", "authorized", "cleanlyClosed", "failure", "audioFailure", "valid", "localAudio", "authorized", "cleanlyClosed", "failure", "audioFailure", "valid", "localAudio"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
final class VoiceBriefingController$start$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Boolean> $canContinue;
    final /* synthetic */ VolcRealtimeConfig $config;
    final /* synthetic */ VoiceBriefingConversation $conversation;
    final /* synthetic */ VolcRealtimeCredentials $credentials;
    final /* synthetic */ CallTaskBrief $initialBrief;
    final /* synthetic */ Function1<CallTaskBrief, Unit> $onAuthorized;
    final /* synthetic */ long $token;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ VoiceBriefingController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    VoiceBriefingController$start$job$1(VoiceBriefingController voiceBriefingController, long j, VoiceBriefingConversation voiceBriefingConversation, Function1<? super CallTaskBrief, Unit> function1, Function0<Boolean> function0, CallTaskBrief callTaskBrief, VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Continuation<? super VoiceBriefingController$start$job$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceBriefingController;
        this.$token = j;
        this.$conversation = voiceBriefingConversation;
        this.$onAuthorized = function1;
        this.$canContinue = function0;
        this.$initialBrief = callTaskBrief;
        this.$credentials = volcRealtimeCredentials;
        this.$config = volcRealtimeConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceBriefingController$start$job$1(this.this$0, this.$token, this.$conversation, this.$onAuthorized, this.$canContinue, this.$initialBrief, this.$credentials, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceBriefingController$start$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0383  */
    /* JADX WARN: Code duplicated, block: B:128:0x0439  */
    /* JADX WARN: Code duplicated, block: B:130:0x0456  */
    /* JADX WARN: Code duplicated, block: B:131:0x0459  */
    /* JADX WARN: Code duplicated, block: B:135:0x048e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x048f  */
    /* JADX WARN: Code duplicated, block: B:139:0x049a  */
    /* JADX WARN: Code duplicated, block: B:27:0x016a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0187  */
    /* JADX WARN: Code duplicated, block: B:30:0x018a  */
    /* JADX WARN: Code duplicated, block: B:34:0x01bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x020f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0212  */
    /* JADX WARN: Code duplicated, block: B:53:0x0248 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0249  */
    /* JADX WARN: Code duplicated, block: B:63:0x0275  */
    /* JADX WARN: Code duplicated, block: B:65:0x0292  */
    /* JADX WARN: Code duplicated, block: B:66:0x0295  */
    /* JADX WARN: Code duplicated, block: B:70:0x02cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ed A[Catch: all -> 0x0424, TryCatch #3 {all -> 0x0424, blocks: (B:60:0x0260, B:76:0x02e1, B:78:0x02ed), top: B:141:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x030a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0327  */
    /* JADX WARN: Code duplicated, block: B:88:0x032a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0360 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0361  */
    /* JADX WARN: Code duplicated, block: B:96:0x036e A[PHI: r0 r2 r4 r5 r6
  0x036e: PHI (r0v40 kotlin.jvm.functions.Function0) = (r0v34 kotlin.jvm.functions.Function0), (r0v37 kotlin.jvm.functions.Function0), (r0v55 kotlin.jvm.functions.Function0) binds: [B:95:0x036c, B:73:0x02d7, B:56:0x0254] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r2v18 java.util.concurrent.atomic.AtomicReference) = 
  (r2v12 java.util.concurrent.atomic.AtomicReference)
  (r2v15 java.util.concurrent.atomic.AtomicReference)
  (r2v27 java.util.concurrent.atomic.AtomicReference)
 binds: [B:95:0x036c, B:73:0x02d7, B:56:0x0254] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r4v27 java.lang.String) = (r4v21 java.lang.String), (r4v24 java.lang.String), (r4v36 java.lang.String) binds: [B:95:0x036c, B:73:0x02d7, B:56:0x0254] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r5v32 kotlin.jvm.internal.Ref$BooleanRef) = 
  (r5v26 kotlin.jvm.internal.Ref$BooleanRef)
  (r5v29 kotlin.jvm.internal.Ref$BooleanRef)
  (r5v39 kotlin.jvm.internal.Ref$BooleanRef)
 binds: [B:95:0x036c, B:73:0x02d7, B:56:0x0254] A[DONT_GENERATE, DONT_INLINE]
  0x036e: PHI (r6v31 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r6v25 kotlin.jvm.internal.Ref$ObjectRef)
  (r6v28 kotlin.jvm.internal.Ref$ObjectRef)
  (r6v41 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:95:0x036c, B:73:0x02d7, B:56:0x0254] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0425: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:125:0x0425 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        AtomicReference atomicReference;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        String str;
        String str2;
        final AtomicReference atomicReference2;
        Function0 function0;
        Ref.ObjectRef objectRef4;
        Ref.BooleanRef booleanRef3;
        VoiceBriefingFailure voiceBriefingFailure;
        Ref.ObjectRef objectRef5;
        Ref.BooleanRef booleanRef4;
        Ref.ObjectRef objectRef6;
        AtomicReference atomicReference3;
        Ref.ObjectRef objectRef7;
        String str3;
        String str4;
        String str5;
        String str6;
        Ref.ObjectRef objectRef8;
        String str7;
        String str8;
        String safeMessage;
        Ref.ObjectRef objectRef9;
        String str9;
        String str10;
        Ref.ObjectRef objectRef10;
        String str11;
        String str12;
        String str13;
        String str14;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    objectRef = new Ref.ObjectRef();
                    objectRef2 = new Ref.ObjectRef();
                    Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
                    booleanRef2 = new Ref.BooleanRef();
                    atomicReference2 = new AtomicReference(null);
                    final long j = this.$token;
                    final VoiceBriefingController voiceBriefingController = this.this$0;
                    final Function0<Boolean> function1 = this.$canContinue;
                    Function0 function2 = new Function0() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(VoiceBriefingController$start$job$1.invokeSuspend$lambda$0(atomicReference2, j, voiceBriefingController, function1));
                        }
                    };
                    try {
                        this.L$0 = objectRef;
                        this.L$1 = objectRef2;
                        this.L$2 = objectRef11;
                        this.L$3 = booleanRef2;
                        this.L$4 = atomicReference2;
                        this.L$5 = function2;
                        this.label = 1;
                        if (TimeoutKt.withTimeout(this.this$0.maxSessionMillis, new AnonymousClass1(this.$initialBrief, objectRef, this.this$0, this.$credentials, this.$config, function2, objectRef2, objectRef11, atomicReference2, this.$conversation, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        function0 = function2;
                        objectRef5 = objectRef2;
                        booleanRef4 = booleanRef2;
                        objectRef6 = objectRef11;
                        atomicReference = atomicReference2;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity = VoiceBriefingActivity.CLOSING;
                            str11 = (String) atomicReference.get();
                            if (str11 == null) {
                                str12 = null;
                            } else {
                                str12 = str11;
                            }
                            mutableStateFlow.setValue(VoiceBriefingState.copy$default(voiceBriefingState, voiceBriefingActivity, null, null, null, null, str12, 30, null));
                        }
                        this.L$0 = objectRef5;
                        this.L$1 = objectRef6;
                        this.L$2 = booleanRef4;
                        this.L$3 = atomicReference;
                        this.L$4 = function0;
                        this.L$5 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef4, objectRef5, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference;
                        objectRef10 = objectRef6;
                        if (this.this$0.audio == objectRef5.element) {
                            this.this$0.audio = null;
                        }
                        str13 = null;
                        if (this.$token == this.this$0.generation || this.this$0.closed) {
                            return Unit.INSTANCE;
                        }
                        CallTaskBrief callTaskBrief = (CallTaskBrief) objectRef10.element;
                        if (callTaskBrief != null && booleanRef4.element && str13 == null && JobKt.isActive(get$context()) && ((Boolean) function0.invoke()).booleanValue()) {
                            this.this$0.generation++;
                            this.this$0.mutable.setValue(VoiceBriefingState.copy$default((VoiceBriefingState) this.this$0.mutable.getValue(), VoiceBriefingActivity.AUTHORIZED, null, null, "", null, null, 54, null));
                            this.$onAuthorized.invoke(callTaskBrief.validatedSnapshot());
                        } else {
                            MutableStateFlow mutableStateFlow2 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState2 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity2 = VoiceBriefingActivity.IDLE;
                            String str15 = (String) atomicReference3.get();
                            if (str15 == null) {
                                if (str13 == null) {
                                    str13 = "语音交代已停止，未拨号";
                                }
                                str14 = str13;
                            } else {
                                str14 = str15;
                            }
                            mutableStateFlow2.setValue(VoiceBriefingState.copy$default(voiceBriefingState2, voiceBriefingActivity2, null, null, null, null, str14, 30, null));
                        }
                        return Unit.INSTANCE;
                    } catch (VoiceBriefingFailure e) {
                        voiceBriefingFailure = e;
                        function0 = function2;
                        objectRef4 = objectRef11;
                        booleanRef3 = booleanRef2;
                        safeMessage = voiceBriefingFailure.getSafeMessage();
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow3 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState3 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity3 = VoiceBriefingActivity.CLOSING;
                            str9 = (String) atomicReference2.get();
                            if (str9 == null) {
                                str10 = safeMessage;
                            } else {
                                str10 = str9;
                            }
                            mutableStateFlow3.setValue(VoiceBriefingState.copy$default(voiceBriefingState3, voiceBriefingActivity3, null, null, null, null, str10, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = safeMessage;
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 4;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef9 = objectRef2;
                        str3 = safeMessage;
                        if (this.this$0.audio == objectRef9.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (CancellationException unused) {
                        function0 = function2;
                        objectRef4 = objectRef11;
                        booleanRef3 = booleanRef2;
                        if (this.$token == this.this$0.generation) {
                            str6 = (String) atomicReference2.get();
                            if (str6 == null) {
                                str6 = "语音交代已到时限或已取消，未拨号";
                            }
                        } else {
                            str6 = null;
                        }
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow4 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState4 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity4 = VoiceBriefingActivity.CLOSING;
                            str7 = (String) atomicReference2.get();
                            if (str7 == null) {
                                str8 = str6;
                            } else {
                                str8 = str7;
                            }
                            mutableStateFlow4.setValue(VoiceBriefingState.copy$default(voiceBriefingState4, voiceBriefingActivity4, null, null, null, null, str8, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = str6;
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 3;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef8 = objectRef2;
                        str3 = str6;
                        if (this.this$0.audio == objectRef8.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (Exception unused2) {
                        function0 = function2;
                        objectRef4 = objectRef11;
                        booleanRef3 = booleanRef2;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow5 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState5 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity5 = VoiceBriefingActivity.CLOSING;
                            str4 = (String) atomicReference2.get();
                            if (str4 == null) {
                                str5 = "语音交代中断，未拨号；请检查权限或连接后重试";
                            } else {
                                str5 = str4;
                            }
                            mutableStateFlow5.setValue(VoiceBriefingState.copy$default(voiceBriefingState5, voiceBriefingActivity5, null, null, null, null, str5, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = "语音交代中断，未拨号；请检查权限或连接后重试";
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 5;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef7 = objectRef2;
                        str3 = "语音交代中断，未拨号；请检查权限或连接后重试";
                        if (this.this$0.audio == objectRef7.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (Throwable th) {
                        th = th;
                        atomicReference = atomicReference2;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow6 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState6 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity6 = VoiceBriefingActivity.CLOSING;
                            str = (String) atomicReference.get();
                            if (str == null) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            mutableStateFlow6.setValue(VoiceBriefingState.copy$default(voiceBriefingState6, voiceBriefingActivity6, null, null, null, null, str2, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = th;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef2, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef3 = objectRef2;
                        if (this.this$0.audio == objectRef3.element) {
                            this.this$0.audio = null;
                        }
                        throw th;
                    }
                    break;
                case 1:
                    Function0 function3 = (Function0) this.L$5;
                    atomicReference = (AtomicReference) this.L$4;
                    booleanRef2 = (Ref.BooleanRef) this.L$3;
                    objectRef6 = (Ref.ObjectRef) this.L$2;
                    Ref.ObjectRef objectRef12 = (Ref.ObjectRef) this.L$1;
                    objectRef = (Ref.ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        function0 = function3;
                        booleanRef4 = booleanRef2;
                        objectRef5 = objectRef12;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow7 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState7 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity7 = VoiceBriefingActivity.CLOSING;
                            str11 = (String) atomicReference.get();
                            if (str11 == null) {
                                str12 = null;
                            } else {
                                str12 = str11;
                            }
                            mutableStateFlow7.setValue(VoiceBriefingState.copy$default(voiceBriefingState7, voiceBriefingActivity7, null, null, null, null, str12, 30, null));
                        }
                        this.L$0 = objectRef5;
                        this.L$1 = objectRef6;
                        this.L$2 = booleanRef4;
                        this.L$3 = atomicReference;
                        this.L$4 = function0;
                        this.L$5 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef4, objectRef5, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference;
                        objectRef10 = objectRef6;
                        if (this.this$0.audio == objectRef5.element) {
                            this.this$0.audio = null;
                        }
                        str13 = null;
                        if (this.$token == this.this$0.generation) {
                            break;
                        }
                        return Unit.INSTANCE;
                    } catch (VoiceBriefingFailure e2) {
                        voiceBriefingFailure = e2;
                        function0 = function3;
                        objectRef2 = objectRef12;
                        atomicReference2 = atomicReference;
                        booleanRef3 = booleanRef2;
                        objectRef4 = objectRef6;
                        safeMessage = voiceBriefingFailure.getSafeMessage();
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow8 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState8 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity8 = VoiceBriefingActivity.CLOSING;
                            str9 = (String) atomicReference2.get();
                            if (str9 == null) {
                                str10 = safeMessage;
                            } else {
                                str10 = str9;
                            }
                            mutableStateFlow8.setValue(VoiceBriefingState.copy$default(voiceBriefingState8, voiceBriefingActivity8, null, null, null, null, str10, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = safeMessage;
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 4;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef9 = objectRef2;
                        str3 = safeMessage;
                        if (this.this$0.audio == objectRef9.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (CancellationException unused3) {
                        function0 = function3;
                        objectRef2 = objectRef12;
                        atomicReference2 = atomicReference;
                        booleanRef3 = booleanRef2;
                        objectRef4 = objectRef6;
                        if (this.$token == this.this$0.generation) {
                            str6 = (String) atomicReference2.get();
                            if (str6 == null) {
                                str6 = "语音交代已到时限或已取消，未拨号";
                            }
                        } else {
                            str6 = null;
                        }
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow9 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState9 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity9 = VoiceBriefingActivity.CLOSING;
                            str7 = (String) atomicReference2.get();
                            if (str7 == null) {
                                str8 = str6;
                            } else {
                                str8 = str7;
                            }
                            mutableStateFlow9.setValue(VoiceBriefingState.copy$default(voiceBriefingState9, voiceBriefingActivity9, null, null, null, null, str8, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = str6;
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 3;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef8 = objectRef2;
                        str3 = str6;
                        if (this.this$0.audio == objectRef8.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (Exception unused4) {
                        function0 = function3;
                        objectRef2 = objectRef12;
                        atomicReference2 = atomicReference;
                        booleanRef3 = booleanRef2;
                        objectRef4 = objectRef6;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow10 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState10 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity10 = VoiceBriefingActivity.CLOSING;
                            str4 = (String) atomicReference2.get();
                            if (str4 == null) {
                                str5 = "语音交代中断，未拨号；请检查权限或连接后重试";
                            } else {
                                str5 = str4;
                            }
                            mutableStateFlow10.setValue(VoiceBriefingState.copy$default(voiceBriefingState10, voiceBriefingActivity10, null, null, null, null, str5, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = objectRef4;
                        this.L$2 = booleanRef3;
                        this.L$3 = "语音交代中断，未拨号；请检查权限或连接后重试";
                        this.L$4 = atomicReference2;
                        this.L$5 = function0;
                        this.label = 5;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef3, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atomicReference3 = atomicReference2;
                        objectRef7 = objectRef2;
                        str3 = "语音交代中断，未拨号；请检查权限或连接后重试";
                        if (this.this$0.audio == objectRef7.element) {
                            this.this$0.audio = null;
                        }
                        str13 = str3;
                        booleanRef4 = booleanRef3;
                        objectRef10 = objectRef4;
                    } catch (Throwable th2) {
                        th = th2;
                        objectRef2 = objectRef12;
                        this.$conversation.cancel();
                        if (this.$token == this.this$0.generation) {
                            MutableStateFlow mutableStateFlow11 = this.this$0.mutable;
                            VoiceBriefingState voiceBriefingState11 = (VoiceBriefingState) this.this$0.mutable.getValue();
                            VoiceBriefingActivity voiceBriefingActivity11 = VoiceBriefingActivity.CLOSING;
                            str = (String) atomicReference.get();
                            if (str == null) {
                                str2 = null;
                            } else {
                                str2 = str;
                            }
                            mutableStateFlow11.setValue(VoiceBriefingState.copy$default(voiceBriefingState11, voiceBriefingActivity11, null, null, null, null, str2, 30, null));
                        }
                        this.L$0 = objectRef2;
                        this.L$1 = th;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 6;
                        if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass3(booleanRef2, objectRef2, objectRef, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef3 = objectRef2;
                        if (this.this$0.audio == objectRef3.element) {
                            this.this$0.audio = null;
                        }
                        throw th;
                    }
                    break;
                case 2:
                    function0 = (Function0) this.L$4;
                    atomicReference3 = (AtomicReference) this.L$3;
                    booleanRef4 = (Ref.BooleanRef) this.L$2;
                    objectRef10 = (Ref.ObjectRef) this.L$1;
                    objectRef5 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.audio == objectRef5.element) {
                        this.this$0.audio = null;
                    }
                    str13 = null;
                    if (this.$token == this.this$0.generation) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 3:
                    function0 = (Function0) this.L$5;
                    atomicReference3 = (AtomicReference) this.L$4;
                    str3 = (String) this.L$3;
                    booleanRef3 = (Ref.BooleanRef) this.L$2;
                    objectRef4 = (Ref.ObjectRef) this.L$1;
                    objectRef8 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.audio == objectRef8.element) {
                        this.this$0.audio = null;
                    }
                    str13 = str3;
                    booleanRef4 = booleanRef3;
                    objectRef10 = objectRef4;
                    if (this.$token == this.this$0.generation) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 4:
                    function0 = (Function0) this.L$5;
                    atomicReference3 = (AtomicReference) this.L$4;
                    str3 = (String) this.L$3;
                    booleanRef3 = (Ref.BooleanRef) this.L$2;
                    objectRef4 = (Ref.ObjectRef) this.L$1;
                    objectRef9 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.audio == objectRef9.element) {
                        this.this$0.audio = null;
                    }
                    str13 = str3;
                    booleanRef4 = booleanRef3;
                    objectRef10 = objectRef4;
                    if (this.$token == this.this$0.generation) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 5:
                    function0 = (Function0) this.L$5;
                    atomicReference3 = (AtomicReference) this.L$4;
                    str3 = (String) this.L$3;
                    booleanRef3 = (Ref.BooleanRef) this.L$2;
                    objectRef4 = (Ref.ObjectRef) this.L$1;
                    objectRef7 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.audio == objectRef7.element) {
                        this.this$0.audio = null;
                    }
                    str13 = str3;
                    booleanRef4 = booleanRef3;
                    objectRef10 = objectRef4;
                    if (this.$token == this.this$0.generation) {
                        break;
                    }
                    return Unit.INSTANCE;
                case 6:
                    th = (Throwable) this.L$1;
                    objectRef3 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.audio == objectRef3.element) {
                        this.this$0.audio = null;
                    }
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            th = th3;
            booleanRef2 = booleanRef;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invokeSuspend$lambda$0(AtomicReference atomicReference, long j, VoiceBriefingController voiceBriefingController, Function0 function0) {
        return atomicReference.get() == null && j == voiceBriefingController.generation && !voiceBriefingController.closed && voiceBriefingController.safeGate(function0);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceBriefingController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1", f = "VoiceBriefingController.kt", i = {}, l = {TarConstants.PREFIXLEN_XSTAR}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtomicReference<String> $audioFailure;
        final /* synthetic */ Ref.ObjectRef<CallTaskBrief> $authorized;
        final /* synthetic */ VolcRealtimeConfig $config;
        final /* synthetic */ VoiceBriefingConversation $conversation;
        final /* synthetic */ VolcRealtimeCredentials $credentials;
        final /* synthetic */ CallTaskBrief $initialBrief;
        final /* synthetic */ Ref.ObjectRef<VoiceBriefingAudio> $localAudio;
        final /* synthetic */ Ref.ObjectRef<VoiceBriefingConnection> $provider;
        final /* synthetic */ Function0<Boolean> $valid;
        int label;
        final /* synthetic */ VoiceBriefingController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CallTaskBrief callTaskBrief, Ref.ObjectRef<VoiceBriefingConnection> objectRef, VoiceBriefingController voiceBriefingController, VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Function0<Boolean> function0, Ref.ObjectRef<VoiceBriefingAudio> objectRef2, Ref.ObjectRef<CallTaskBrief> objectRef3, AtomicReference<String> atomicReference, VoiceBriefingConversation voiceBriefingConversation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$initialBrief = callTaskBrief;
            this.$provider = objectRef;
            this.this$0 = voiceBriefingController;
            this.$credentials = volcRealtimeCredentials;
            this.$config = volcRealtimeConfig;
            this.$valid = function0;
            this.$localAudio = objectRef2;
            this.$authorized = objectRef3;
            this.$audioFailure = atomicReference;
            this.$conversation = voiceBriefingConversation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$initialBrief, this.$provider, this.this$0, this.$credentials, this.$config, this.$valid, this.$localAudio, this.$authorized, this.$audioFailure, this.$conversation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceBriefingController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1", f = "VoiceBriefingController.kt", i = {0, 0, 1, 2}, l = {143, 146, TarConstants.PREFIXLEN, 198, 198}, m = "invokeSuspend", n = {"$this$coroutineScope", "watcher", "watcher", "watcher"}, s = {"L$0", "L$1", "L$0", "L$0"})
        static final class C01421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AtomicReference<String> $audioFailure;
            final /* synthetic */ Ref.ObjectRef<CallTaskBrief> $authorized;
            final /* synthetic */ VolcRealtimeConfig $config;
            final /* synthetic */ VoiceBriefingConversation $conversation;
            final /* synthetic */ VolcRealtimeCredentials $credentials;
            final /* synthetic */ CallTaskBrief $initialBrief;
            final /* synthetic */ Ref.ObjectRef<VoiceBriefingAudio> $localAudio;
            final /* synthetic */ Ref.ObjectRef<VoiceBriefingConnection> $provider;
            final /* synthetic */ Function0<Boolean> $valid;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ VoiceBriefingController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01421(CallTaskBrief callTaskBrief, Ref.ObjectRef<VoiceBriefingConnection> objectRef, VoiceBriefingController voiceBriefingController, VolcRealtimeCredentials volcRealtimeCredentials, VolcRealtimeConfig volcRealtimeConfig, Function0<Boolean> function0, Ref.ObjectRef<VoiceBriefingAudio> objectRef2, Ref.ObjectRef<CallTaskBrief> objectRef3, AtomicReference<String> atomicReference, VoiceBriefingConversation voiceBriefingConversation, Continuation<? super C01421> continuation) {
                super(2, continuation);
                this.$initialBrief = callTaskBrief;
                this.$provider = objectRef;
                this.this$0 = voiceBriefingController;
                this.$credentials = volcRealtimeCredentials;
                this.$config = volcRealtimeConfig;
                this.$valid = function0;
                this.$localAudio = objectRef2;
                this.$authorized = objectRef3;
                this.$audioFailure = atomicReference;
                this.$conversation = voiceBriefingConversation;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01421 c01421 = new C01421(this.$initialBrief, this.$provider, this.this$0, this.$credentials, this.$config, this.$valid, this.$localAudio, this.$authorized, this.$audioFailure, this.$conversation, continuation);
                c01421.L$0 = obj;
                return c01421;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:42:0x0183 A[Catch: all -> 0x005c, TryCatch #1 {all -> 0x005c, blocks: (B:14:0x0039, B:47:0x01fb, B:59:0x0228, B:60:0x022f, B:17:0x0043, B:40:0x0175, B:42:0x0183, B:44:0x0192, B:61:0x0230, B:62:0x0237, B:20:0x0054), top: B:77:0x0012 }] */
            /* JADX WARN: Code duplicated, block: B:44:0x0192 A[Catch: all -> 0x005c, TryCatch #1 {all -> 0x005c, blocks: (B:14:0x0039, B:47:0x01fb, B:59:0x0228, B:60:0x022f, B:17:0x0043, B:40:0x0175, B:42:0x0183, B:44:0x0192, B:61:0x0230, B:62:0x0237, B:20:0x0054), top: B:77:0x0012 }] */
            /* JADX WARN: Code duplicated, block: B:46:0x01fa A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:49:0x0201  */
            /* JADX WARN: Code duplicated, block: B:51:0x020c  */
            /* JADX WARN: Code duplicated, block: B:54:0x0217  */
            /* JADX WARN: Code duplicated, block: B:56:0x0224 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:59:0x0228 A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #1 {all -> 0x005c, blocks: (B:14:0x0039, B:47:0x01fb, B:59:0x0228, B:60:0x022f, B:17:0x0043, B:40:0x0175, B:42:0x0183, B:44:0x0192, B:61:0x0230, B:62:0x0237, B:20:0x0054), top: B:77:0x0012 }] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.Job] */
            /* JADX WARN: Type inference failed for: r2v12, types: [T] */
            /* JADX WARN: Type inference failed for: r2v16, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v26 */
            /* JADX WARN: Type inference failed for: r2v31 */
            /* JADX WARN: Type inference failed for: r2v8 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                final CoroutineScope coroutineScope;
                Job jobLaunch$default;
                String str;
                Ref.ObjectRef<VoiceBriefingConnection> objectRef;
                ?? r2;
                Job job;
                VoiceBriefingConnection voiceBriefingConnection;
                VoiceBriefingConnection voiceBriefingConnection2;
                VoiceBriefingAudio voiceBriefingAudio;
                VoiceBriefingAudio voiceBriefingAudio2;
                ?? r3 = VoiceBriefingConversation.PROMPT;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = (CoroutineScope) this.L$0;
                        jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceBriefingController$start$job$1$1$1$watcher$1(this.$valid, null), 3, null);
                        try {
                            CallTaskBrief callTaskBrief = this.$initialBrief;
                            if (callTaskBrief != null) {
                                str = "\n以下是主人已经填写的交代，只作本通上下文：\n目标：" + callTaskBrief.getGoal() + "\n必问：" + CollectionsKt.joinToString$default(callTaskBrief.getQuestions(), "；", null, null, 0, null, null, 62, null) + "\n背景：" + callTaskBrief.getContext() + "\n限制：" + callTaskBrief.getConstraints();
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                str = "";
                            }
                            String str2 = VoiceBriefingConversation.PROMPT + str;
                            objectRef = this.$provider;
                            Function3 function3 = this.this$0.connect;
                            VolcRealtimeCredentials volcRealtimeCredentials = this.$credentials;
                            VolcRealtimeConfig volcRealtimeConfigCopy$default = VolcRealtimeConfig.copy$default(this.$config, str2, null, null, false, false, null, null, 118, null);
                            this.L$0 = coroutineScope;
                            this.L$1 = jobLaunch$default;
                            this.L$2 = objectRef;
                            this.label = 1;
                            Object objInvoke = function3.invoke(volcRealtimeCredentials, volcRealtimeConfigCopy$default, this);
                            r2 = objInvoke;
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r3 = jobLaunch$default;
                            Job.DefaultImpls.cancel$default((Job) r3, (CancellationException) null, 1, (Object) null);
                            VoiceBriefingAudio voiceBriefingAudio3 = this.$localAudio.element;
                            if (voiceBriefingAudio3 != null) {
                                voiceBriefingAudio3.stopImmediately();
                            }
                            VoiceBriefingAudio voiceBriefingAudio4 = this.$localAudio.element;
                            if (voiceBriefingAudio4 == null) {
                                throw th;
                            }
                            this.L$0 = th;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            if (voiceBriefingAudio4.close(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } else {
                        if (i == 1) {
                            objectRef = (Ref.ObjectRef) this.L$2;
                            Job job2 = (Job) this.L$1;
                            coroutineScope = (CoroutineScope) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            jobLaunch$default = job2;
                            r2 = obj;
                        } else {
                            if (i == 2) {
                                job = (Job) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (this.$valid.invoke().booleanValue()) {
                                    voiceBriefingConnection = this.$provider.element;
                                    Intrinsics.checkNotNull(voiceBriefingConnection);
                                    if (voiceBriefingConnection.greet()) {
                                        this.this$0.mutable.setValue(VoiceBriefingState.copy$default((VoiceBriefingState) this.this$0.mutable.getValue(), VoiceBriefingActivity.LISTENING, null, null, null, null, null, 62, null));
                                        voiceBriefingConnection2 = this.$provider.element;
                                        Intrinsics.checkNotNull(voiceBriefingConnection2);
                                        this.L$0 = job;
                                        this.label = 3;
                                        if (FlowKt.firstOrNull(voiceBriefingConnection2.getEvents(), new AnonymousClass4(this.$valid, this.$localAudio, this.$provider, this.$authorized, this.$conversation, this.this$0, null), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        if (this.$authorized.element == null) {
                                            throw new VoiceBriefingFailure("语音连接已结束，未拨号");
                                        }
                                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                        voiceBriefingAudio = this.$localAudio.element;
                                        if (voiceBriefingAudio != null) {
                                            voiceBriefingAudio.stopImmediately();
                                        }
                                        voiceBriefingAudio2 = this.$localAudio.element;
                                        if (voiceBriefingAudio2 != null) {
                                            this.L$0 = null;
                                            this.label = 4;
                                            if (voiceBriefingAudio2.close(this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    }
                                }
                                throw new VoiceBriefingFailure("语音连接已中断，请重试");
                            }
                            if (i == 3) {
                                job = (Job) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                if (this.$authorized.element == null) {
                                    throw new VoiceBriefingFailure("语音连接已结束，未拨号");
                                }
                                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                voiceBriefingAudio = this.$localAudio.element;
                                if (voiceBriefingAudio != null) {
                                    voiceBriefingAudio.stopImmediately();
                                }
                                voiceBriefingAudio2 = this.$localAudio.element;
                                if (voiceBriefingAudio2 != null) {
                                    this.L$0 = null;
                                    this.label = 4;
                                    if (voiceBriefingAudio2.close(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 4) {
                                    if (i != 5) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    Throwable th2 = (Throwable) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                    throw th2;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    objectRef.element = r2;
                    if (!this.$valid.invoke().booleanValue()) {
                        throw new VoiceBriefingFailure("语音交代已停止，未拨号");
                    }
                    Ref.ObjectRef<VoiceBriefingAudio> objectRef2 = this.$localAudio;
                    ?? Invoke = this.this$0.newAudio.invoke();
                    this.this$0.audio = (VoiceBriefingAudio) Invoke;
                    objectRef2.element = Invoke;
                    VoiceBriefingAudio voiceBriefingAudio5 = this.$localAudio.element;
                    Intrinsics.checkNotNull(voiceBriefingAudio5);
                    VoiceBriefingAudio voiceBriefingAudio6 = voiceBriefingAudio5;
                    final Function0<Boolean> function0 = this.$valid;
                    final Ref.ObjectRef<VoiceBriefingConnection> objectRef3 = this.$provider;
                    Function1<? super byte[], Boolean> function1 = new Function1() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(VoiceBriefingController$start$job$1.AnonymousClass1.C01421.invokeSuspend$lambda$2(function0, objectRef3, (byte[]) obj2));
                        }
                    };
                    final AtomicReference<String> atomicReference = this.$audioFailure;
                    this.L$0 = jobLaunch$default;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 2;
                    if (voiceBriefingAudio6.start(coroutineScope, function0, function1, new Function1() { // from class: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VoiceBriefingController$start$job$1.AnonymousClass1.C01421.invokeSuspend$lambda$3(atomicReference, coroutineScope, (String) obj2);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = jobLaunch$default;
                    if (this.$valid.invoke().booleanValue()) {
                        voiceBriefingConnection = this.$provider.element;
                        Intrinsics.checkNotNull(voiceBriefingConnection);
                        if (voiceBriefingConnection.greet()) {
                            this.this$0.mutable.setValue(VoiceBriefingState.copy$default((VoiceBriefingState) this.this$0.mutable.getValue(), VoiceBriefingActivity.LISTENING, null, null, null, null, null, 62, null));
                            voiceBriefingConnection2 = this.$provider.element;
                            Intrinsics.checkNotNull(voiceBriefingConnection2);
                            this.L$0 = job;
                            this.label = 3;
                            if (FlowKt.firstOrNull(voiceBriefingConnection2.getEvents(), new AnonymousClass4(this.$valid, this.$localAudio, this.$provider, this.$authorized, this.$conversation, this.this$0, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (this.$authorized.element == null) {
                                throw new VoiceBriefingFailure("语音连接已结束，未拨号");
                            }
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            voiceBriefingAudio = this.$localAudio.element;
                            if (voiceBriefingAudio != null) {
                                voiceBriefingAudio.stopImmediately();
                            }
                            voiceBriefingAudio2 = this.$localAudio.element;
                            if (voiceBriefingAudio2 != null) {
                                this.L$0 = null;
                                this.label = 4;
                                if (voiceBriefingAudio2.close(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    throw new VoiceBriefingFailure("语音连接已中断，请重试");
                } catch (Throwable th3) {
                    th = th3;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$2(Function0 function0, Ref.ObjectRef objectRef, byte[] bArr) {
                if (((Boolean) function0.invoke()).booleanValue()) {
                    T t = objectRef.element;
                    Intrinsics.checkNotNull(t);
                    if (((VoiceBriefingConnection) t).send(bArr)) {
                        return true;
                    }
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$3(AtomicReference atomicReference, CoroutineScope coroutineScope, String str) {
                VoiceBriefingController$start$job$1$1$1$$ExternalSyntheticBackportWithForwarding0.m(atomicReference, null, str);
                CoroutineScopeKt.cancel(coroutineScope, new CancellationException("Local briefing audio ended"));
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: VoiceBriefingController.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$1$1$4", f = "VoiceBriefingController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass4 extends SuspendLambda implements Function2<VolcRealtimeEvent, Continuation<? super Boolean>, Object> {
                final /* synthetic */ Ref.ObjectRef<CallTaskBrief> $authorized;
                final /* synthetic */ VoiceBriefingConversation $conversation;
                final /* synthetic */ Ref.ObjectRef<VoiceBriefingAudio> $localAudio;
                final /* synthetic */ Ref.ObjectRef<VoiceBriefingConnection> $provider;
                final /* synthetic */ Function0<Boolean> $valid;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VoiceBriefingController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(Function0<Boolean> function0, Ref.ObjectRef<VoiceBriefingAudio> objectRef, Ref.ObjectRef<VoiceBriefingConnection> objectRef2, Ref.ObjectRef<CallTaskBrief> objectRef3, VoiceBriefingConversation voiceBriefingConversation, VoiceBriefingController voiceBriefingController, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.$valid = function0;
                    this.$localAudio = objectRef;
                    this.$provider = objectRef2;
                    this.$authorized = objectRef3;
                    this.$conversation = voiceBriefingConversation;
                    this.this$0 = voiceBriefingController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$valid, this.$localAudio, this.$provider, this.$authorized, this.$conversation, this.this$0, continuation);
                    anonymousClass4.L$0 = obj;
                    return anonymousClass4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(VolcRealtimeEvent volcRealtimeEvent, Continuation<? super Boolean> continuation) {
                    return ((AnonymousClass4) create(volcRealtimeEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [T, com.wangzan101.mika.calls.CallTaskBrief] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws VoiceBriefingFailure {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    VolcRealtimeEvent volcRealtimeEvent = (VolcRealtimeEvent) this.L$0;
                    if (!this.$valid.invoke().booleanValue()) {
                        throw new VoiceBriefingFailure("语音交代已停止，未拨号");
                    }
                    if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserSpeaking.INSTANCE) || Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantInterrupted.INSTANCE)) {
                        VoiceBriefingAudio voiceBriefingAudio = this.$localAudio.element;
                        Intrinsics.checkNotNull(voiceBriefingAudio);
                        long jInterrupt = voiceBriefingAudio.interrupt();
                        VoiceBriefingConnection voiceBriefingConnection = this.$provider.element;
                        Intrinsics.checkNotNull(voiceBriefingConnection);
                        CallPlaybackTruncation playbackTruncation = voiceBriefingConnection.getPlaybackTruncation();
                        if (playbackTruncation != null && !playbackTruncation.interrupt$app_release(jInterrupt)) {
                            throw new VoiceBriefingFailure("无法同步已播放的语音，未拨号");
                        }
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.Audio) {
                        VoiceBriefingAudio voiceBriefingAudio2 = this.$localAudio.element;
                        Intrinsics.checkNotNull(voiceBriefingAudio2);
                        voiceBriefingAudio2.enqueue(((VolcRealtimeEvent.Audio) volcRealtimeEvent).getPcm());
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.UserTranscript) {
                        VolcRealtimeEvent.UserTranscript userTranscript = (VolcRealtimeEvent.UserTranscript) volcRealtimeEvent;
                        this.$authorized.element = this.$conversation.accept(userTranscript);
                        this.this$0.mutable.setValue(VoiceBriefingState.copy$default((VoiceBriefingState) this.this$0.mutable.getValue(), null, null, this.$conversation.getOwnerTranscript(), userTranscript.isFinal() ? "" : userTranscript.getText(), null, null, 51, null));
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.AssistantTranscript) {
                        String str = ((VoiceBriefingState) this.this$0.mutable.getValue()).getAssistantTranscript() + ((VolcRealtimeEvent.AssistantTranscript) volcRealtimeEvent).getDelta();
                        if (str.length() <= 16384) {
                            this.this$0.mutable.setValue(VoiceBriefingState.copy$default((VoiceBriefingState) this.this$0.mutable.getValue(), null, null, null, null, str, null, 47, null));
                        } else {
                            throw new VoiceBriefingFailure("对话已达长度限制，请重新开始");
                        }
                    } else {
                        if ((volcRealtimeEvent instanceof VolcRealtimeEvent.Failed) || Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.Closed.INSTANCE)) {
                            throw new VoiceBriefingFailure("语音连接已结束，未拨号；请重新开始");
                        }
                        if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE)) {
                            if (!StringsKt.isBlank(((VoiceBriefingState) this.this$0.mutable.getValue()).getOwnerPartial())) {
                                throw new VoiceBriefingFailure("这句话未完整识别，未拨号；请重新完整交代");
                            }
                        } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE)) {
                            throw new VoiceBriefingFailure("本句未能完整识别，未拨号；请重新交代");
                        }
                    }
                    return Boxing.boxBoolean(this.$authorized.element != null);
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(new C01421(this.$initialBrief, this.$provider, this.this$0, this.$credentials, this.$config, this.$valid, this.$localAudio, this.$authorized, this.$audioFailure, this.$conversation, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceBriefingController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.VoiceBriefingController$start$job$1$3", f = "VoiceBriefingController.kt", i = {0, 1}, l = {218, MikaMotion.PAGE_MS}, m = "invokeSuspend", n = {"$this$withContext", "audioClosed"}, s = {"L$0", "Z$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $cleanlyClosed;
        final /* synthetic */ Ref.ObjectRef<VoiceBriefingAudio> $localAudio;
        final /* synthetic */ Ref.ObjectRef<VoiceBriefingConnection> $provider;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Ref.BooleanRef booleanRef, Ref.ObjectRef<VoiceBriefingAudio> objectRef, Ref.ObjectRef<VoiceBriefingConnection> objectRef2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$cleanlyClosed = booleanRef;
            this.$localAudio = objectRef;
            this.$provider = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$cleanlyClosed, this.$localAudio, this.$provider, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x007f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0080  */
        /* JADX WARN: Code duplicated, block: B:43:0x009f A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean zM9756isSuccessimpl;
            boolean z;
            Throwable th;
            Object objWithTimeout;
            Object objM9749constructorimpl2;
            Unit unit;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Ref.ObjectRef<VoiceBriefingAudio> objectRef = this.$localAudio;
                        Result.Companion companion = Result.INSTANCE;
                        VoiceBriefingAudio voiceBriefingAudio = objectRef.element;
                        if (voiceBriefingAudio != null) {
                            voiceBriefingAudio.stopImmediately();
                        }
                        VoiceBriefingAudio voiceBriefingAudio2 = objectRef.element;
                        if (voiceBriefingAudio2 != null) {
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (voiceBriefingAudio2.close(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            unit = null;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(unit);
                        zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
                        Ref.ObjectRef<VoiceBriefingConnection> objectRef2 = this.$provider;
                        Result.Companion companion2 = Result.INSTANCE;
                        VoiceBriefingController$start$job$1$3$providerClosed$1$1 voiceBriefingController$start$job$1$3$providerClosed$1$1 = new VoiceBriefingController$start$job$1$3$providerClosed$1$1(objectRef2, null);
                        this.L$0 = null;
                        this.Z$0 = zM9756isSuccessimpl;
                        this.label = 2;
                        objWithTimeout = TimeoutKt.withTimeout(4500L, voiceBriefingController$start$job$1$3$providerClosed$1$1, this);
                        if (objWithTimeout == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zM9756isSuccessimpl;
                        obj = objWithTimeout;
                        objM9749constructorimpl2 = Result.m9749constructorimpl((Unit) obj);
                        this.$cleanlyClosed.element = !z && Result.m9756isSuccessimpl(objM9749constructorimpl2);
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = this.Z$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objM9749constructorimpl2 = Result.m9749constructorimpl((Unit) obj);
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion3 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        this.$cleanlyClosed.element = !z && Result.m9756isSuccessimpl(objM9749constructorimpl2);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion4 = Result.INSTANCE;
                    VoiceBriefingController$start$job$1$3$providerClosed$1$1 voiceBriefingController$start$job$1$3$providerClosed$1$2 = new VoiceBriefingController$start$job$1$3$providerClosed$1$1(objectRef2, null);
                    this.L$0 = null;
                    this.Z$0 = zM9756isSuccessimpl;
                    this.label = 2;
                    objWithTimeout = TimeoutKt.withTimeout(4500L, voiceBriefingController$start$job$1$3$providerClosed$1$2, this);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z = zM9756isSuccessimpl;
                    obj = objWithTimeout;
                    objM9749constructorimpl2 = Result.m9749constructorimpl((Unit) obj);
                    this.$cleanlyClosed.element = !z && Result.m9756isSuccessimpl(objM9749constructorimpl2);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    z = zM9756isSuccessimpl;
                    th = th3;
                    Result.Companion companion5 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                unit = Unit.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(unit);
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
            zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
            Ref.ObjectRef<VoiceBriefingConnection> objectRef3 = this.$provider;
        }
    }
}
