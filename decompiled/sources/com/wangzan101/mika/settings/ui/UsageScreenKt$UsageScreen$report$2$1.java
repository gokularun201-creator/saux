package com.wangzan101.mika.settings.ui;

import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.State;
import com.wangzan101.mika.core.model.usage.UsageLedger;
import com.wangzan101.mika.core.model.usage.UsageQuery;
import com.wangzan101.mika.core.model.usage.UsageRange;
import com.wangzan101.mika.core.model.usage.UsageReport;
import com.wangzan101.mika.core.model.usage.UsageSnapshot;
import com.wangzan101.mika.settings.Provider;
import java.time.Instant;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UsageScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/core/model/usage/UsageReport;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageScreenKt$UsageScreen$report$2$1", f = "UsageScreen.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
final class UsageScreenKt$UsageScreen$report$2$1 extends SuspendLambda implements Function2<ProduceStateScope<UsageReport>, Continuation<? super Unit>, Object> {
    final /* synthetic */ UsageLedger $ledger;
    final /* synthetic */ State<List<Provider>> $live$delegate;
    final /* synthetic */ UsageRange $range;
    final /* synthetic */ ZoneId $zone;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    UsageScreenKt$UsageScreen$report$2$1(UsageLedger usageLedger, UsageRange usageRange, ZoneId zoneId, State<? extends List<Provider>> state, Continuation<? super UsageScreenKt$UsageScreen$report$2$1> continuation) {
        super(2, continuation);
        this.$ledger = usageLedger;
        this.$range = usageRange;
        this.$zone = zoneId;
        this.$live$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UsageScreenKt$UsageScreen$report$2$1 usageScreenKt$UsageScreen$report$2$1 = new UsageScreenKt$UsageScreen$report$2$1(this.$ledger, this.$range, this.$zone, this.$live$delegate, continuation);
        usageScreenKt$UsageScreen$report$2$1.L$0 = obj;
        return usageScreenKt$UsageScreen$report$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<UsageReport> produceStateScope, Continuation<? super Unit> continuation) {
        return ((UsageScreenKt$UsageScreen$report$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.UsageScreenKt$UsageScreen$report$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsageScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/usage/UsageReport;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageScreenKt$UsageScreen$report$2$1$1", f = "UsageScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UsageReport>, Object> {
        final /* synthetic */ UsageLedger $ledger;
        final /* synthetic */ State<List<Provider>> $live$delegate;
        final /* synthetic */ UsageRange $range;
        final /* synthetic */ ZoneId $zone;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(UsageLedger usageLedger, UsageRange usageRange, ZoneId zoneId, State<? extends List<Provider>> state, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ledger = usageLedger;
            this.$range = usageRange;
            this.$zone = zoneId;
            this.$live$delegate = state;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ledger, this.$range, this.$zone, this.$live$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UsageReport> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UsageQuery usageQuery = UsageQuery.INSTANCE;
            UsageSnapshot usageSnapshotSnapshot = this.$ledger.snapshot();
            UsageRange usageRange = this.$range;
            Instant instantNow = Instant.now();
            Intrinsics.checkNotNullExpressionValue(instantNow, "now(...)");
            ZoneId zoneId = this.$zone;
            Intrinsics.checkNotNull(zoneId);
            List<Provider> listUsageScreen$lambda$20 = UsageScreenKt.UsageScreen$lambda$20(this.$live$delegate);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listUsageScreen$lambda$20, 10)), 16));
            for (Provider provider : listUsageScreen$lambda$20) {
                Pair pair = TuplesKt.to(provider.getId(), provider.getName());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return usageQuery.report(usageSnapshotSnapshot, usageRange, instantNow, zoneId, linkedHashMap);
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
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass1(this.$ledger, this.$range, this.$zone, this.$live$delegate, null), this);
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
