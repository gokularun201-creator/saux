package com.wangzan101.mika.chat;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProjectDeleter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ProjectDeleter$delete$deletedIds$1", f = "ProjectDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ProjectDeleter$delete$deletedIds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ List<String> $memberIds;
    final /* synthetic */ String $projectId;
    int label;
    final /* synthetic */ ProjectDeleter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProjectDeleter$delete$deletedIds$1(List<String> list, ProjectDeleter projectDeleter, String str, Continuation<? super ProjectDeleter$delete$deletedIds$1> continuation) {
        super(2, continuation);
        this.$memberIds = list;
        this.this$0 = projectDeleter;
        this.$projectId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProjectDeleter$delete$deletedIds$1(this.$memberIds, this.this$0, this.$projectId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((ProjectDeleter$delete$deletedIds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<String> listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) this.$memberIds, (Iterable) this.this$0.memberConversationIds(this.$projectId)));
        for (String str : listDistinct) {
            this.this$0.forgetRemoteTasks.invoke(str);
            this.this$0.conversations.delete(str);
        }
        this.this$0.projects.delete(this.$projectId);
        return listDistinct;
    }
}
