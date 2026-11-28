package com.wangzan101.mika.voicecall;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: VoiceCallSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0017\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$checkMic$heard$1", f = "VoiceCallSession.kt", i = {}, l = {StatusLine.HTTP_TEMP_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
final class VoiceCallSession$checkMic$heard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super short[]>, Object> {
    int label;
    final /* synthetic */ VoiceCallSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoiceCallSession$checkMic$heard$1(VoiceCallSession voiceCallSession, Continuation<? super VoiceCallSession$checkMic$heard$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceCallSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceCallSession$checkMic$heard$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super short[]> continuation) {
        return ((VoiceCallSession$checkMic$heard$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:0: B:17:0x0056->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.channels.ChannelResult r6 = (kotlinx.coroutines.channels.ChannelResult) r6
            java.lang.Object r6 = r6.getHolder()
            goto L36
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
        L20:
            com.wangzan101.mika.voicecall.VoiceCallSession r6 = r5.this$0
            com.wangzan101.mika.voicecall.VoiceCallAudio r6 = com.wangzan101.mika.voicecall.VoiceCallSession.access$getAudio$p(r6)
            kotlinx.coroutines.channels.ReceiveChannel r6 = r6.getCaptureChunks()
            r1 = r5
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r5.label = r2
            java.lang.Object r6 = r6.mo11259receiveCatchingJP2dKIU(r1)
            if (r6 != r0) goto L36
            return r0
        L36:
            java.lang.Object r6 = kotlinx.coroutines.channels.ChannelResult.m11272getOrNullimpl(r6)
            short[] r6 = (short[]) r6
            if (r6 == 0) goto L69
            com.wangzan101.mika.voicecall.VoiceCallSession r1 = r5.this$0
            com.wangzan101.mika.voicecall.VoiceCallAudio r1 = com.wangzan101.mika.voicecall.VoiceCallSession.access$getAudio$p(r1)
            kotlinx.coroutines.flow.StateFlow r1 = r1.getMicSilenced()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L61
            int r1 = r6.length
            r3 = 0
        L56:
            if (r3 >= r1) goto L20
            short r4 = r6[r3]
            short r4 = (short) r4
            if (r4 != 0) goto L60
            int r3 = r3 + 1
            goto L56
        L60:
            return r6
        L61:
            com.wangzan101.mika.voicecall.VoiceCallSession$VoiceCallFailure r5 = new com.wangzan101.mika.voicecall.VoiceCallSession$VoiceCallFailure
            com.wangzan101.mika.voicecall.VoiceCallError r6 = com.wangzan101.mika.voicecall.VoiceCallError.MicSilent
            r5.<init>(r6)
            throw r5
        L69:
            com.wangzan101.mika.voicecall.VoiceCallSession$VoiceCallFailure r5 = new com.wangzan101.mika.voicecall.VoiceCallSession$VoiceCallFailure
            com.wangzan101.mika.voicecall.VoiceCallError r6 = com.wangzan101.mika.voicecall.VoiceCallError.MicSilent
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession$checkMic$heard$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
