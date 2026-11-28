package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.usage.UsageSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderServices.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProviderServicesKt$proactiveTargeted$1$1 extends FunctionReferenceImpl implements Function1<UsageSource, Unit> {
    ProviderServicesKt$proactiveTargeted$1$1(Object obj) {
        super(1, obj, ProviderServicesKt.class, "checkProactiveBudget", "checkProactiveBudget(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/usage/UsageSource;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UsageSource usageSource) throws ModelError.ProactiveBudgetExceeded {
        invoke2(usageSource);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UsageSource p0) throws ModelError.ProactiveBudgetExceeded {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ProviderServicesKt.checkProactiveBudget((ProviderStore) this.receiver, p0);
    }
}
