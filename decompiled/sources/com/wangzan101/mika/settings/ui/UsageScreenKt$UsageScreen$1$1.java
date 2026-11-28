package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.core.model.usage.UsageReport;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageScreenKt$UsageScreen$1$1", f = "UsageScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UsageScreenKt$UsageScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<UsageReport> $report$delegate;
    final /* synthetic */ MutableState<String> $selected$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageScreenKt$UsageScreen$1$1(State<UsageReport> state, MutableState<String> mutableState, Continuation<? super UsageScreenKt$UsageScreen$1$1> continuation) {
        super(2, continuation);
        this.$report$delegate = state;
        this.$selected$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageScreenKt$UsageScreen$1$1(this.$report$delegate, this.$selected$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UsageScreenKt$UsageScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UsageReport usageReportUsageScreen$lambda$23 = UsageScreenKt.UsageScreen$lambda$23(this.$report$delegate);
            if (usageReportUsageScreen$lambda$23 == null) {
                return Unit.INSTANCE;
            }
            String strUsageScreen$lambda$17 = UsageScreenKt.UsageScreen$lambda$17(this.$selected$delegate);
            if ((strUsageScreen$lambda$17 != null ? usageReportUsageScreen$lambda$23.provider(strUsageScreen$lambda$17) : null) == null) {
                this.$selected$delegate.setValue(null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
