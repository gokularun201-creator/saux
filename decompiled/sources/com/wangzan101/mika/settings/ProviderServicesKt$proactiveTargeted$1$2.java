package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.usage.UsageSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderServices.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProviderServicesKt$proactiveTargeted$1$2 extends FunctionReferenceImpl implements Function2<UsageSource, Integer, Unit> {
    ProviderServicesKt$proactiveTargeted$1$2(Object obj) {
        super(2, obj, ProviderServicesKt.class, "checkProactiveRetry", "checkProactiveRetry(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/core/model/usage/UsageSource;I)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(UsageSource usageSource, Integer num) throws ModelError.ProactiveBudgetExceeded {
        invoke(usageSource, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(UsageSource p0, int i) throws ModelError.ProactiveBudgetExceeded {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ProviderServicesKt.checkProactiveRetry((ProviderStore) this.receiver, p0, i);
    }
}
