package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.usage.UsageSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderModelFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProviderModelFactoryKt$groupModelFor$members$2$model$1 extends FunctionReferenceImpl implements Function1<UsageSource, Unit> {
    ProviderModelFactoryKt$groupModelFor$members$2$model$1(Object obj) {
        super(1, obj, ProviderModelFactoryKt.class, "checkDailyBudget", "checkDailyBudget(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/usage/UsageSource;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UsageSource usageSource) throws ModelError.DailyBudgetExceeded {
        invoke2(usageSource);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UsageSource p0) throws ModelError.DailyBudgetExceeded {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ProviderModelFactoryKt.checkDailyBudget((ProviderStore) this.receiver, p0);
    }
}
