package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraft;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.learn.knowledge.AppRunInput;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.run.record.RunEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$draftApps$2$draft$1", f = "RunLearning.kt", i = {}, l = {199, 200}, m = "invokeSuspend", n = {}, s = {})
final class RunLearning$draftApps$2$draft$1 extends SuspendLambda implements Function1<Continuation<? super AppKnowledgeDraft>, Object> {
    final /* synthetic */ KnowledgeEntry $app;
    final /* synthetic */ AppKnowledgeDraft $current;
    final /* synthetic */ AppKnowledgeDrafter $drafter;
    final /* synthetic */ List<RunEvent> $events;
    final /* synthetic */ KnowledgeStore $knowledge;
    final /* synthetic */ AppRunInput $run;
    int label;
    final /* synthetic */ RunLearning this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RunLearning$draftApps$2$draft$1(RunLearning runLearning, AppKnowledgeDrafter appKnowledgeDrafter, AppRunInput appRunInput, KnowledgeEntry knowledgeEntry, KnowledgeStore knowledgeStore, AppKnowledgeDraft appKnowledgeDraft, List<? extends RunEvent> list, Continuation<? super RunLearning$draftApps$2$draft$1> continuation) {
        super(1, continuation);
        this.this$0 = runLearning;
        this.$drafter = appKnowledgeDrafter;
        this.$run = appRunInput;
        this.$app = knowledgeEntry;
        this.$knowledge = knowledgeStore;
        this.$current = appKnowledgeDraft;
        this.$events = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunLearning$draftApps$2$draft$1(this.this$0, this.$drafter, this.$run, this.$app, this.$knowledge, this.$current, this.$events, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AppKnowledgeDraft> continuation) {
        return ((RunLearning$draftApps$2$draft$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        }
        ResultKt.throwOnFailure(obj);
        Function1 function1 = this.this$0.yieldToForeground;
        this.label = 1;
        if (function1.invoke(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        AppKnowledgeDrafter appKnowledgeDrafter = this.$drafter;
        AppRunInput appRunInput = this.$run;
        KnowledgeEntry knowledgeEntry = this.$app;
        String strBuiltIn = this.$knowledge.builtIn(knowledgeEntry.getName());
        AppKnowledgeDraft appKnowledgeDraft = this.$current;
        String str = (String) this.this$0.ids.invoke();
        RunEvent runEvent = (RunEvent) CollectionsKt.lastOrNull((List) this.$events);
        long atMs = runEvent != null ? runEvent.getAtMs() : 0L;
        this.label = 2;
        obj = appKnowledgeDrafter.draft(appRunInput, knowledgeEntry, strBuiltIn, appKnowledgeDraft, str, atMs, this);
        return obj == coroutine_suspended ? coroutine_suspended : obj;
    }
}
