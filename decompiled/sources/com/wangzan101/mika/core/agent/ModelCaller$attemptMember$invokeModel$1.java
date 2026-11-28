package com.wangzan101.mika.core.agent;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {0, 0, 0, 0, 0, 3}, l = {334, 335, 336, 337}, m = "attemptMember$invokeModel", n = {"this$0", "$onText", "$using", "sent", "$specs", "$onText"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
final class ModelCaller$attemptMember$invokeModel$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;

    ModelCaller$attemptMember$invokeModel$1(Continuation<? super ModelCaller$attemptMember$invokeModel$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ModelCaller.attemptMember$invokeModel(null, null, null, null, null, this);
    }
}
