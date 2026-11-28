package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraft;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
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
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$draftApps$2$current$1", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunLearning$draftApps$2$current$1 extends SuspendLambda implements Function1<Continuation<? super AppKnowledgeDraft>, Object> {
    final /* synthetic */ KnowledgeEntry $app;
    final /* synthetic */ AppKnowledgeDraftStore $drafts;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunLearning$draftApps$2$current$1(AppKnowledgeDraftStore appKnowledgeDraftStore, KnowledgeEntry knowledgeEntry, Continuation<? super RunLearning$draftApps$2$current$1> continuation) {
        super(1, continuation);
        this.$drafts = appKnowledgeDraftStore;
        this.$app = knowledgeEntry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunLearning$draftApps$2$current$1(this.$drafts, this.$app, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AppKnowledgeDraft> continuation) {
        return ((RunLearning$draftApps$2$current$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$drafts.inUse(this.$app.getName());
    }
}
