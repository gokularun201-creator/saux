package com.wangzan101.mika.task.ui;

import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/RecommendedTaskError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1", f = "RecommendedTasksScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RecommendedTaskError>, Object> {
    final /* synthetic */ boolean $fillInToSave;
    final /* synthetic */ RecommendedTask $initial;
    final /* synthetic */ String $promptToSave;
    final /* synthetic */ RecommendedTaskStore $store;
    final /* synthetic */ String $titleToSave;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1(RecommendedTask recommendedTask, RecommendedTaskStore recommendedTaskStore, String str, String str2, boolean z, Continuation<? super RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1> continuation) {
        super(2, continuation);
        this.$initial = recommendedTask;
        this.$store = recommendedTaskStore;
        this.$titleToSave = str;
        this.$promptToSave = str2;
        this.$fillInToSave = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1(this.$initial, this.$store, this.$titleToSave, this.$promptToSave, this.$fillInToSave, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super RecommendedTaskError> continuation) {
        return ((RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecommendedTask recommendedTask = this.$initial;
        return recommendedTask == null ? this.$store.add(this.$titleToSave, this.$promptToSave, this.$fillInToSave) : this.$store.update(recommendedTask.getId(), this.$titleToSave, this.$promptToSave, Boxing.boxBoolean(this.$fillInToSave));
    }
}
