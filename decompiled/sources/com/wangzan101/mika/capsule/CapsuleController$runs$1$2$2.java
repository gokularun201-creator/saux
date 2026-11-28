package com.wangzan101.mika.capsule;

import com.wangzan101.mika.task.SteerNote;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "c", "steers", "", "Lcom/wangzan101/mika/task/SteerNote;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$runs$1$2$2", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleController$runs$1$2$2 extends SuspendLambda implements Function3<CapsuleRun, List<? extends SteerNote>, Continuation<? super CapsuleRun>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    CapsuleController$runs$1$2$2(Continuation<? super CapsuleController$runs$1$2$2> continuation) {
        super(3, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CapsuleRun capsuleRun, List<SteerNote> list, Continuation<? super CapsuleRun> continuation) {
        CapsuleController$runs$1$2$2 capsuleController$runs$1$2$2 = new CapsuleController$runs$1$2$2(continuation);
        capsuleController$runs$1$2$2.L$0 = capsuleRun;
        capsuleController$runs$1$2$2.L$1 = list;
        return capsuleController$runs$1$2$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CapsuleRun capsuleRun, List<? extends SteerNote> list, Continuation<? super CapsuleRun> continuation) {
        return invoke2(capsuleRun, (List<SteerNote>) list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CapsuleRun capsuleRun = (CapsuleRun) this.L$0;
        return capsuleRun.copy((1023 & 1) != 0 ? capsuleRun.key : null, (1023 & 2) != 0 ? capsuleRun.conversationId : null, (1023 & 4) != 0 ? capsuleRun.state : null, (1023 & 8) != 0 ? capsuleRun.stage : null, (1023 & 16) != 0 ? capsuleRun.goal : null, (1023 & 32) != 0 ? capsuleRun.exchange : null, (1023 & 64) != 0 ? capsuleRun.queueAhead : 0, (1023 & 128) != 0 ? capsuleRun.queueBehind : 0, (1023 & 256) != 0 ? capsuleRun.runId : null, (1023 & 512) != 0 ? capsuleRun.onScreen : false, (1023 & 1024) != 0 ? capsuleRun.steers : (List) this.L$1);
    }
}
