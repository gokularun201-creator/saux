package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunMetricsStore;
import java.util.List;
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

/* JADX INFO: compiled from: RunMetricsUi.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "", "Lcom/wangzan101/mika/core/run/record/RunMetrics;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsScreen$all$2$1", f = "RunMetricsUi.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
final class RunMetricsUiKt$RunStatsScreen$all$2$1 extends SuspendLambda implements Function2<ProduceStateScope<List<? extends RunMetrics>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunMetricsStore $store;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunMetricsUiKt$RunStatsScreen$all$2$1(RunMetricsStore runMetricsStore, Continuation<? super RunMetricsUiKt$RunStatsScreen$all$2$1> continuation) {
        super(2, continuation);
        this.$store = runMetricsStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunMetricsUiKt$RunStatsScreen$all$2$1 runMetricsUiKt$RunStatsScreen$all$2$1 = new RunMetricsUiKt$RunStatsScreen$all$2$1(this.$store, continuation);
        runMetricsUiKt$RunStatsScreen$all$2$1.L$0 = obj;
        return runMetricsUiKt$RunStatsScreen$all$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<List<RunMetrics>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((RunMetricsUiKt$RunStatsScreen$all$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<List<? extends RunMetrics>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<List<RunMetrics>>) produceStateScope, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsScreen$all$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunMetricsUi.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.ui.RunMetricsUiKt$RunStatsScreen$all$2$1$1", f = "RunMetricsUi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RunMetrics>>, Object> {
        final /* synthetic */ RunMetricsStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RunMetricsStore runMetricsStore, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$store = runMetricsStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$store, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends RunMetrics>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<RunMetrics>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<RunMetrics>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$store.all();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$store, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
