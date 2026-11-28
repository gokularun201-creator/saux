package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderServicesKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModelSetupProviderOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelListResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupProviderOpsKt$refresh$2$r$1", f = "ModelSetupProviderOps.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupProviderOpsKt$refresh$2$r$1 extends SuspendLambda implements Function1<Continuation<? super ModelListResult>, Object> {
    final /* synthetic */ Provider $p;
    final /* synthetic */ ModelSetupViewModel $this_refresh;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupProviderOpsKt$refresh$2$r$1(ModelSetupViewModel modelSetupViewModel, Provider provider, Continuation<? super ModelSetupProviderOpsKt$refresh$2$r$1> continuation) {
        super(1, continuation);
        this.$this_refresh = modelSetupViewModel;
        this.$p = provider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ModelSetupProviderOpsKt$refresh$2$r$1(this.$this_refresh, this.$p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ModelListResult> continuation) {
        return ((ModelSetupProviderOpsKt$refresh$2$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = ProviderServicesKt.listModels(this.$this_refresh.getStore(), this.$p, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
