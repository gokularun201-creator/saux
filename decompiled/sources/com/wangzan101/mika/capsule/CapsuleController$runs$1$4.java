package com.wangzan101.mika.capsule;

import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.TaskRun;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/capsule/CapsuleRun;", "list", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$runs$1$4", f = "CapsuleController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class CapsuleController$runs$1$4 extends SuspendLambda implements Function3<List<? extends CapsuleRun>, Integer, Continuation<? super List<? extends CapsuleRun>>, Object> {
    final /* synthetic */ List<TaskRun> $all;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CapsuleController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CapsuleController$runs$1$4(List<TaskRun> list, CapsuleController capsuleController, Continuation<? super CapsuleController$runs$1$4> continuation) {
        super(3, continuation);
        this.$all = list;
        this.this$0 = capsuleController;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends CapsuleRun> list, Integer num, Continuation<? super List<? extends CapsuleRun>> continuation) {
        return invoke((List<CapsuleRun>) list, num.intValue(), (Continuation<? super List<CapsuleRun>>) continuation);
    }

    public final Object invoke(List<CapsuleRun> list, int i, Continuation<? super List<CapsuleRun>> continuation) {
        CapsuleController$runs$1$4 capsuleController$runs$1$4 = new CapsuleController$runs$1$4(this.$all, this.this$0, continuation);
        capsuleController$runs$1$4.L$0 = list;
        return capsuleController$runs$1$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Takeover takeover;
        int iAhead;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<CapsuleRun> list = (List) this.L$0;
        List<TaskRun> list2 = this.$all;
        CapsuleController capsuleController = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CapsuleRun capsuleRunCopy : list) {
            Iterator<T> it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskRun) next).getKey(), capsuleRunCopy.getKey()));
            TaskRun taskRun = (TaskRun) next;
            if (taskRun != null && (takeover = taskRun.getTakeover()) != null && (iAhead = capsuleController.getTakeoverQueue().ahead(takeover)) >= 0) {
                capsuleRunCopy = capsuleRunCopy.copy((1023 & 1) != 0 ? capsuleRunCopy.key : null, (1023 & 2) != 0 ? capsuleRunCopy.conversationId : null, (1023 & 4) != 0 ? capsuleRunCopy.state : null, (1023 & 8) != 0 ? capsuleRunCopy.stage : null, (1023 & 16) != 0 ? capsuleRunCopy.goal : null, (1023 & 32) != 0 ? capsuleRunCopy.exchange : null, (1023 & 64) != 0 ? capsuleRunCopy.queueAhead : iAhead, (1023 & 128) != 0 ? capsuleRunCopy.queueBehind : capsuleController.getTakeoverQueue().behind(takeover), (1023 & 256) != 0 ? capsuleRunCopy.runId : null, (1023 & 512) != 0 ? capsuleRunCopy.onScreen : false, (1023 & 1024) != 0 ? capsuleRunCopy.steers : null);
            }
            arrayList.add(capsuleRunCopy);
        }
        return arrayList;
    }
}
