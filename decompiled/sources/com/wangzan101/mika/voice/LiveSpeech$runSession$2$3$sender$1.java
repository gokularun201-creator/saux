package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$runSession$2$3$sender$1", f = "LiveAsr.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {233, 239, 242}, m = "invokeSuspend", n = {"buffer", HelperHandoff.KEY_NEXT, "size", "buffer", HelperHandoff.KEY_NEXT, "chunk", "offset"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$3", "I$0"})
final class LiveSpeech$runSession$2$3$sender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $audioEnded;
    final /* synthetic */ LiveAsrSocket $connection;
    final /* synthetic */ LiveSpeech $this_run;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveSpeech$runSession$2$3$sender$1(LiveSpeech liveSpeech, LiveAsrSocket liveAsrSocket, CompletableDeferred<Unit> completableDeferred, Continuation<? super LiveSpeech$runSession$2$3$sender$1> continuation) {
        super(2, continuation);
        this.$this_run = liveSpeech;
        this.$connection = liveAsrSocket;
        this.$audioEnded = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveSpeech$runSession$2$3$sender$1(this.$this_run, this.$connection, this.$audioEnded, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LiveSpeech$runSession$2$3$sender$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x008e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0097  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9 A[LOOP:1: B:20:0x00a3->B:29:0x00e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:34:0x0115 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0097 -> B:20:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e1 -> B:28:0x00e7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x00e9
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.LiveSpeech$runSession$2$3$sender$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object invokeSuspend$send(Ref.LongRef longRef, LiveAsrSocket liveAsrSocket, short[] sArr, LiveSpeech liveSpeech, int i, Continuation<? super Unit> continuation) {
        LiveSpeech$runSession$2$3$sender$1$send$1 liveSpeech$runSession$2$3$sender$1$send$1;
        LiveAsrSocket liveAsrSocket2;
        short[] sArr2;
        LiveSpeech liveSpeech2;
        int i2;
        LiveSpeech liveSpeech3;
        Ref.LongRef longRef2 = longRef;
        if (continuation instanceof LiveSpeech$runSession$2$3$sender$1$send$1) {
            liveSpeech$runSession$2$3$sender$1$send$1 = (LiveSpeech$runSession$2$3$sender$1$send$1) continuation;
            if ((liveSpeech$runSession$2$3$sender$1$send$1.label & Integer.MIN_VALUE) != 0) {
                liveSpeech$runSession$2$3$sender$1$send$1.label -= Integer.MIN_VALUE;
            } else {
                liveSpeech$runSession$2$3$sender$1$send$1 = new LiveSpeech$runSession$2$3$sender$1$send$1(continuation);
            }
        } else {
            liveSpeech$runSession$2$3$sender$1$send$1 = new LiveSpeech$runSession$2$3$sender$1$send$1(continuation);
        }
        Object obj = liveSpeech$runSession$2$3$sender$1$send$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = liveSpeech$runSession$2$3$sender$1$send$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            long jNanoTime = longRef2.element - System.nanoTime();
            if (jNanoTime > 0) {
                long j = (jNanoTime + ((long) 999999)) / ((long) 1000000);
                liveSpeech$runSession$2$3$sender$1$send$1.L$0 = longRef2;
                liveAsrSocket2 = liveAsrSocket;
                liveSpeech$runSession$2$3$sender$1$send$1.L$1 = liveAsrSocket2;
                sArr2 = sArr;
                liveSpeech$runSession$2$3$sender$1$send$1.L$2 = sArr2;
                liveSpeech2 = liveSpeech;
                liveSpeech$runSession$2$3$sender$1$send$1.L$3 = liveSpeech2;
                i2 = i;
                liveSpeech$runSession$2$3$sender$1$send$1.I$0 = i2;
                liveSpeech$runSession$2$3$sender$1$send$1.label = 1;
                if (DelayKt.delay(j, liveSpeech$runSession$2$3$sender$1$send$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                liveAsrSocket2 = liveAsrSocket;
                sArr2 = sArr;
                liveSpeech2 = liveSpeech;
                i2 = i;
            }
            liveSpeech3 = liveSpeech2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = liveSpeech$runSession$2$3$sender$1$send$1.I$0;
            liveSpeech3 = (LiveSpeech) liveSpeech$runSession$2$3$sender$1$send$1.L$3;
            sArr2 = (short[]) liveSpeech$runSession$2$3$sender$1$send$1.L$2;
            LiveAsrSocket liveAsrSocket3 = (LiveAsrSocket) liveSpeech$runSession$2$3$sender$1$send$1.L$1;
            Ref.LongRef longRef3 = (Ref.LongRef) liveSpeech$runSession$2$3$sender$1$send$1.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i4;
            longRef2 = longRef3;
            liveAsrSocket2 = liveAsrSocket3;
        }
        liveAsrSocket2.sendAudio(LiveAsrKt.pcmBytes(sArr2, i2));
        longRef2.element = System.nanoTime() + (liveSpeech3.protocol.getPacketGapMs() * ((long) 1000000));
        return Unit.INSTANCE;
    }
}
