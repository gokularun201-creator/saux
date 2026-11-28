package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1", f = "RecommendedTasksScreen.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
final class RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $resetError$delegate;
    final /* synthetic */ RecommendedTaskStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1(RecommendedTaskStore recommendedTaskStore, MutableState<Boolean> mutableState, Continuation<? super RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1> continuation) {
        super(2, continuation);
        this.$store = recommendedTaskStore;
        this.$resetError$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1(this.$store, this.$resetError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new RecommendedTasksScreenKt$RecommendedTasksScreen$7$1$1$1$error$1(this.$store, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        RecommendedTasksScreenKt.RecommendedTasksScreen$lambda$22(this.$resetError$delegate, ((RecommendedTaskError) obj) != null);
        return Unit.INSTANCE;
    }
}
