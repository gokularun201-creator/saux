package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.usage.AllowanceSource;
import com.wangzan101.mika.core.model.usage.ProviderAllowance;
import com.wangzan101.mika.core.model.usage.ProviderAllowanceClient;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UsageAllowance.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/usage/ProviderAllowance;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.UsageAllowanceKt$AllowanceRow$1$1$result$1", f = "UsageAllowance.kt", i = {}, l = {DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {}, s = {})
final class UsageAllowanceKt$AllowanceRow$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProviderAllowance>, Object> {
    final /* synthetic */ Provider $provider;
    final /* synthetic */ long $revision;
    final /* synthetic */ AllowanceSource $source;
    final /* synthetic */ ProviderStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageAllowanceKt$AllowanceRow$1$1$result$1(ProviderStore providerStore, Provider provider, long j, AllowanceSource allowanceSource, Continuation<? super UsageAllowanceKt$AllowanceRow$1$1$result$1> continuation) {
        super(2, continuation);
        this.$store = providerStore;
        this.$provider = provider;
        this.$revision = j;
        this.$source = allowanceSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageAllowanceKt$AllowanceRow$1$1$result$1(this.$store, this.$provider, this.$revision, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProviderAllowance> continuation) {
        return ((UsageAllowanceKt$AllowanceRow$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError.Auth, ModelError.RateLimited, ModelError.Server, ModelError.BadResponse {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strAllowanceKey = ProviderKeysKt.allowanceKey(this.$store, this.$provider, this.$revision);
            if (strAllowanceKey == null) {
                return null;
            }
            if (StringsKt.isBlank(strAllowanceKey)) {
                strAllowanceKey = null;
            }
            if (strAllowanceKey == null) {
                return null;
            }
            AllowanceSource allowanceSource = this.$source;
            ProviderAllowanceClient allowanceClient = UsageAllowanceKt.getAllowanceClient();
            this.label = 1;
            obj = allowanceClient.query(allowanceSource, strAllowanceKey, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return (ProviderAllowance) obj;
    }
}
