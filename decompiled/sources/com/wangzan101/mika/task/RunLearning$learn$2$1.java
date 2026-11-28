package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraft;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.skills.SkillResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$learn$2$1", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunLearning$learn$2$1 extends SuspendLambda implements Function1<Continuation<? super AppKnowledgeDraft>, Object> {
    final /* synthetic */ String $name;
    final /* synthetic */ SkillResult $trial;
    int label;
    final /* synthetic */ RunLearning this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunLearning$learn$2$1(RunLearning runLearning, String str, SkillResult skillResult, Continuation<? super RunLearning$learn$2$1> continuation) {
        super(1, continuation);
        this.this$0 = runLearning;
        this.$name = str;
        this.$trial = skillResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunLearning$learn$2$1(this.this$0, this.$name, this.$trial, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AppKnowledgeDraft> continuation) {
        return ((RunLearning$learn$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AppKnowledgeDraftStore appKnowledgeDraftStore = this.this$0.appDrafts;
        if (appKnowledgeDraftStore != null) {
            return appKnowledgeDraftStore.recordTrial(this.$name, this.$trial == SkillResult.verified);
        }
        return null;
    }
}
