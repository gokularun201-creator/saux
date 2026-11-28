package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "order", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1", f = "RecommendedTasksScreen.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
final class RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Boolean>, Object> {
    final /* synthetic */ MutableState<RecommendedTaskError> $reorderError$delegate;
    final /* synthetic */ RecommendedTaskStore $store;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(RecommendedTaskStore recommendedTaskStore, MutableState<RecommendedTaskError> mutableState, Continuation<? super RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1> continuation) {
        super(2, continuation);
        this.$store = recommendedTaskStore;
        this.$reorderError$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1 recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1 = new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1(this.$store, this.$reorderError$delegate, continuation);
        recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1.L$0 = obj;
        return recommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Boolean> continuation) {
        return invoke2((List<String>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super Boolean> continuation) {
        return ((RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new RecommendedTasksScreenKt$RecommendedTasksScreen$reorder$3$1$error$1(this.$store, list, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RecommendedTaskError recommendedTaskError = (RecommendedTaskError) obj;
        this.$reorderError$delegate.setValue(recommendedTaskError);
        return Boxing.boxBoolean(recommendedTaskError == null);
    }
}
