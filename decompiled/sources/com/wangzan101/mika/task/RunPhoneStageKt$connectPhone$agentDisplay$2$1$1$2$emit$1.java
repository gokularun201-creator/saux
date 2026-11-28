package com.wangzan101.mika.task;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2", f = "RunPhoneStage.kt", i = {0}, l = {149}, m = "emit", n = {"shown"}, s = {"Z$0"})
final class RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RunPhoneStageKt$connectPhone$agentDisplay$2$1$1.AnonymousClass2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1(RunPhoneStageKt$connectPhone$agentDisplay$2$1$1.AnonymousClass2<? super T> anonymousClass2, Continuation<? super RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Pair<Bitmap, Boolean>) null, (Continuation<? super Unit>) this);
    }
}
