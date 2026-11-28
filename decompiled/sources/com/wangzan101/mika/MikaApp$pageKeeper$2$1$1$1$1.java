package com.wangzan101.mika;

import android.util.Log;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$pageKeeper$2$1$1$1$1", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$pageKeeper$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ KeptPage $p;
    final /* synthetic */ KeptPageClose $reason;
    final /* synthetic */ String $runId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MikaApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$pageKeeper$2$1$1$1$1(MikaApp mikaApp, KeptPage keptPage, String str, KeptPageClose keptPageClose, Continuation<? super MikaApp$pageKeeper$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mikaApp;
        this.$p = keptPage;
        this.$runId = str;
        this.$reason = keptPageClose;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MikaApp$pageKeeper$2$1$1$1$1 mikaApp$pageKeeper$2$1$1$1$1 = new MikaApp$pageKeeper$2$1$1$1$1(this.this$0, this.$p, this.$runId, this.$reason, continuation);
        mikaApp$pageKeeper$2$1$1$1$1.L$0 = obj;
        return mikaApp$pageKeeper$2$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MikaApp$pageKeeper$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MikaApp mikaApp = this.this$0;
        KeptPage keptPage = this.$p;
        String str = this.$runId;
        final KeptPageClose keptPageClose = this.$reason;
        try {
            Result.Companion companion = Result.INSTANCE;
            mikaApp.getConversations().updateTurn(keptPage.getConversationId(), str, new Function1() { // from class: com.wangzan101.mika.MikaApp$pageKeeper$2$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return MikaApp$pageKeeper$2$1$1$1$1.invokeSuspend$lambda$1$lambda$0(keptPageClose, (Turn) obj2);
                }
            });
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaApp", "could not note the kept page closing", thM9752exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Turn invokeSuspend$lambda$1$lambda$0(KeptPageClose keptPageClose, Turn turn) {
        return turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : null, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : null, (16777213 & 64) != 0 ? turn.usedMemory : null, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : keptPageClose.getWire(), (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null);
    }
}
