package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/RecommendedTaskError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1", f = "RecommendedTasksScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecommendedTaskError>, Object> {
    final /* synthetic */ List<String> $order;
    final /* synthetic */ RecommendedTaskStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1(RecommendedTaskStore recommendedTaskStore, List<String> list, Continuation<? super RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1> continuation) {
        super(2, continuation);
        this.$store = recommendedTaskStore;
        this.$order = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1(this.$store, this.$order, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RecommendedTaskError> continuation) {
        return ((RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$store.reorder(this.$order);
    }
}
