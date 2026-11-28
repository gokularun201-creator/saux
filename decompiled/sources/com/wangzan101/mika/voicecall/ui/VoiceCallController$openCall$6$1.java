package com.wangzan101.mika.voicecall.ui;

import com.wangzan101.mika.voicecall.VoiceCallCopyKt;
import com.wangzan101.mika.voicecall.VoiceCallFeed;
import com.wangzan101.mika.voicecall.VoiceCallSession;
import com.wangzan101.mika.voicecall.VoiceCallTranscript;
import com.wangzan101.mika.voicecall.VoiceDeskBridge;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$6$1", f = "VoiceCallController.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallController$openCall$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceDeskBridge $bridge;
    final /* synthetic */ VoiceCallFeed $feed;
    final /* synthetic */ Ref.ObjectRef<VoiceCallSession> $session;
    final /* synthetic */ String $text;
    final /* synthetic */ VoiceCallTranscript $transcript;
    int label;
    final /* synthetic */ VoiceCallController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallController$openCall$6$1(VoiceDeskBridge voiceDeskBridge, String str, VoiceCallController voiceCallController, VoiceCallTranscript voiceCallTranscript, Ref.ObjectRef<VoiceCallSession> objectRef, VoiceCallFeed voiceCallFeed, Continuation<? super VoiceCallController$openCall$6$1> continuation) {
        super(2, continuation);
        this.$bridge = voiceDeskBridge;
        this.$text = str;
        this.this$0 = voiceCallController;
        this.$transcript = voiceCallTranscript;
        this.$session = objectRef;
        this.$feed = voiceCallFeed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallController$openCall$6$1(this.$bridge, this.$text, this.this$0, this.$transcript, this.$session, this.$feed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallController$openCall$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VoiceCallSession voiceCallSession;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$bridge.dispatchTyped(this.$text, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        JsonObject jsonObject = (JsonObject) obj;
        String strStartedTask = this.this$0.startedTask(jsonObject);
        if (strStartedTask != null) {
            this.$transcript.onTask(strStartedTask);
        }
        String strTypedDeskResult = VoiceCallCopyKt.typedDeskResult(jsonObject);
        VoiceCallTranscript voiceCallTranscript = this.$transcript;
        VoiceCallFeed voiceCallFeed = this.$feed;
        voiceCallTranscript.onAssistant(strTypedDeskResult);
        voiceCallFeed.onAssistant(strTypedDeskResult, true);
        if (this.$session.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("session");
            voiceCallSession = null;
        } else {
            voiceCallSession = this.$session.element;
        }
        voiceCallSession.onLocalReply();
        return Unit.INSTANCE;
    }
}
