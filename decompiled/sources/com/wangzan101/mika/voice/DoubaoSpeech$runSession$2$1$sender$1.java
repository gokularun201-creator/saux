package com.wangzan101.mika.voice;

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
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: DoubaoSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1$sender$1", f = "DoubaoSpeech.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {149, TarConstants.LF_OFFSET, 160}, m = "invokeSuspend", n = {"buffer", "nextPacketNanos", "size", "buffer", "nextPacketNanos", "chunk", "offset"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$3", "I$0"})
final class DoubaoSpeech$runSession$2$1$sender$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Unit> $audioEnded;
    final /* synthetic */ DoubaoSocket $connection;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DoubaoSpeech this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoubaoSpeech$runSession$2$1$sender$1(DoubaoSpeech doubaoSpeech, CompletableDeferred<Unit> completableDeferred, DoubaoSocket doubaoSocket, Continuation<? super DoubaoSpeech$runSession$2$1$sender$1> continuation) {
        super(2, continuation);
        this.this$0 = doubaoSpeech;
        this.$audioEnded = completableDeferred;
        this.$connection = doubaoSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoubaoSpeech$runSession$2$1$sender$1(this.this$0, this.$audioEnded, this.$connection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DoubaoSpeech$runSession$2$1$sender$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:21:0x0095  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c1 A[LOOP:0: B:19:0x0092->B:28:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0088 -> B:19:0x0092). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00be -> B:27:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x007f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.DoubaoSpeech$runSession$2$1$sender$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object invokeSuspend$sendAudio(Ref.LongRef longRef, DoubaoSocket doubaoSocket, short[] sArr, boolean z, Continuation<? super Unit> continuation) {
        DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1 doubaoSpeech$runSession$2$1$sender$1$sendAudio$1;
        if (continuation instanceof DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1) {
            doubaoSpeech$runSession$2$1$sender$1$sendAudio$1 = (DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1) continuation;
            if ((doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.label & Integer.MIN_VALUE) != 0) {
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.label -= Integer.MIN_VALUE;
            } else {
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1 = new DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1(continuation);
            }
        } else {
            doubaoSpeech$runSession$2$1$sender$1$sendAudio$1 = new DoubaoSpeech$runSession$2$1$sender$1$sendAudio$1(continuation);
        }
        Object obj = doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jNanoTime = longRef.element - System.nanoTime();
            if (jNanoTime > 0) {
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$0 = longRef;
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$1 = doubaoSocket;
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$2 = sArr;
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.Z$0 = z;
                doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.label = 1;
                if (DelayKt.delay((jNanoTime + ((long) 999999)) / ((long) 1000000), doubaoSpeech$runSession$2$1$sender$1$sendAudio$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.Z$0;
            short[] sArr2 = (short[]) doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$2;
            DoubaoSocket doubaoSocket2 = (DoubaoSocket) doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$1;
            Ref.LongRef longRef2 = (Ref.LongRef) doubaoSpeech$runSession$2$1$sender$1$sendAudio$1.L$0;
            ResultKt.throwOnFailure(obj);
            z = z2;
            longRef = longRef2;
            sArr = sArr2;
            doubaoSocket = doubaoSocket2;
        }
        doubaoSocket.send(DoubaoProtocol.INSTANCE.audio(sArr, z));
        longRef.element = System.nanoTime() + 200000000;
        return Unit.INSTANCE;
    }
}
