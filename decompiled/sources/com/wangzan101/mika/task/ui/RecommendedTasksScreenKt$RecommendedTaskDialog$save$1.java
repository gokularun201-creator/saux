package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.settings.RecommendedTaskError;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RecommendedTasksScreenKt$RecommendedTaskDialog$save$1", f = "RecommendedTasksScreen.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
final class RecommendedTasksScreenKt$RecommendedTaskDialog$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<RecommendedTaskError> $error$delegate;
    final /* synthetic */ boolean $fillInToSave;
    final /* synthetic */ RecommendedTask $initial;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ String $promptToSave;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ RecommendedTaskStore $store;
    final /* synthetic */ String $titleToSave;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendedTasksScreenKt$RecommendedTaskDialog$save$1(Function0<Unit> function0, RecommendedTask recommendedTask, RecommendedTaskStore recommendedTaskStore, String str, String str2, boolean z, MutableState<Boolean> mutableState, MutableState<RecommendedTaskError> mutableState2, Continuation<? super RecommendedTasksScreenKt$RecommendedTaskDialog$save$1> continuation) {
        super(2, continuation);
        this.$onDismiss = function0;
        this.$initial = recommendedTask;
        this.$store = recommendedTaskStore;
        this.$titleToSave = str;
        this.$promptToSave = str2;
        this.$fillInToSave = z;
        this.$saving$delegate = mutableState;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendedTasksScreenKt$RecommendedTaskDialog$save$1(this.$onDismiss, this.$initial, this.$store, this.$titleToSave, this.$promptToSave, this.$fillInToSave, this.$saving$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendedTasksScreenKt$RecommendedTaskDialog$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new RecommendedTasksScreenKt$RecommendedTaskDialog$save$1$result$1(this.$initial, this.$store, this.$titleToSave, this.$promptToSave, this.$fillInToSave, null), this);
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
        RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$65(this.$saving$delegate, false);
        if (recommendedTaskError != null) {
            RecommendedTasksScreenKt.RecommendedTaskDialog$lambda$62(this.$error$delegate, recommendedTaskError);
        } else {
            this.$onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }
}
