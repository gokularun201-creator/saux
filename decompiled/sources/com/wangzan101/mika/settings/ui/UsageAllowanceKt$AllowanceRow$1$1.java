package com.wangzan101.mika.settings.ui;

import android.util.Log;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.usage.AllowanceSource;
import com.wangzan101.mika.core.model.usage.ProviderAllowance;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.time.Instant;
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

/* JADX INFO: compiled from: UsageAllowance.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageAllowanceKt$AllowanceRow$1$1", f = "UsageAllowance.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class UsageAllowanceKt$AllowanceRow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $loading$delegate;
    final /* synthetic */ Provider $provider;
    final /* synthetic */ long $revision;
    final /* synthetic */ AllowanceSource $source;
    final /* synthetic */ ProviderStore $store;
    final /* synthetic */ MutableState<Instant> $updated$delegate;
    final /* synthetic */ MutableState<ProviderAllowance> $value$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageAllowanceKt$AllowanceRow$1$1(AllowanceSource allowanceSource, ProviderStore providerStore, Provider provider, long j, MutableState<ProviderAllowance> mutableState, MutableState<Instant> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super UsageAllowanceKt$AllowanceRow$1$1> continuation) {
        super(2, continuation);
        this.$source = allowanceSource;
        this.$store = providerStore;
        this.$provider = provider;
        this.$revision = j;
        this.$value$delegate = mutableState;
        this.$updated$delegate = mutableState2;
        this.$loading$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageAllowanceKt$AllowanceRow$1$1(this.$source, this.$store, this.$provider, this.$revision, this.$value$delegate, this.$updated$delegate, this.$loading$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UsageAllowanceKt$AllowanceRow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ProviderAllowance providerAllowance = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new UsageAllowanceKt$AllowanceRow$1$1$result$1(this.$store, this.$provider, this.$revision, this.$source, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            providerAllowance = (ProviderAllowance) obj;
        } catch (ModelError e) {
            Log.w("MikaAllowance", "查询服务商额度失败（" + this.$source.name() + "，" + e.getClass().getSimpleName() + "）");
        } catch (IllegalArgumentException unused) {
            Log.w("MikaAllowance", "服务商额度请求无效（" + this.$source.name() + "）");
        }
        if (ProviderKeysKt.matchesAllowanceConnection(this.$store, this.$provider, this.$revision)) {
            this.$value$delegate.setValue(providerAllowance);
            if (providerAllowance != null) {
                this.$updated$delegate.setValue(Instant.now());
            }
            UsageAllowanceKt.AllowanceRow$lambda$17(this.$loading$delegate, false);
        }
        return Unit.INSTANCE;
    }
}
