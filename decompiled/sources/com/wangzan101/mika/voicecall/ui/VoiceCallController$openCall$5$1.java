package com.wangzan101.mika.voicecall.ui;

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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.ui.VoiceCallController$openCall$5$1", f = "VoiceCallController.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallController$openCall$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ VoiceDeskBridge $bridge;
    final /* synthetic */ String $callId;
    final /* synthetic */ String $name;
    final /* synthetic */ VoiceCallTranscript $transcript;
    int label;
    final /* synthetic */ VoiceCallController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallController$openCall$5$1(VoiceDeskBridge voiceDeskBridge, String str, String str2, JsonObject jsonObject, VoiceCallController voiceCallController, VoiceCallTranscript voiceCallTranscript, Continuation<? super VoiceCallController$openCall$5$1> continuation) {
        super(2, continuation);
        this.$bridge = voiceDeskBridge;
        this.$callId = str;
        this.$name = str2;
        this.$args = jsonObject;
        this.this$0 = voiceCallController;
        this.$transcript = voiceCallTranscript;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallController$openCall$5$1(this.$bridge, this.$callId, this.$name, this.$args, this.this$0, this.$transcript, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VoiceCallController$openCall$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$bridge.onFunctionCall(this.$callId, this.$name, this.$args, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strStartedTask = this.this$0.startedTask((JsonObject) obj);
        if (strStartedTask != null) {
            this.$transcript.onTask(strStartedTask);
        }
        return Unit.INSTANCE;
    }
}
