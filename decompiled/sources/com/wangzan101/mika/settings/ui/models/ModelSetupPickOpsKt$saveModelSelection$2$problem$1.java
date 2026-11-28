package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConnectionsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSetupPickOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupPickOpsKt$saveModelSelection$2$problem$1", f = "ModelSetupPickOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupPickOpsKt$saveModelSelection$2$problem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $name;
    final /* synthetic */ String $providerId;
    final /* synthetic */ Function2<Provider, String, String> $save;
    final /* synthetic */ ModelSetupViewModel $this_saveModelSelection;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelSetupPickOpsKt$saveModelSelection$2$problem$1(ModelSetupViewModel modelSetupViewModel, String str, Function2<? super Provider, ? super String, String> function2, String str2, Continuation<? super ModelSetupPickOpsKt$saveModelSelection$2$problem$1> continuation) {
        super(2, continuation);
        this.$this_saveModelSelection = modelSetupViewModel;
        this.$providerId = str;
        this.$save = function2;
        this.$name = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupPickOpsKt$saveModelSelection$2$problem$1(this.$this_saveModelSelection, this.$providerId, this.$save, this.$name, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((ModelSetupPickOpsKt$saveModelSelection$2$problem$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Provider provider = this.$this_saveModelSelection.getStore().provider(this.$providerId);
        if (provider == null) {
            return UiTextKt.tr(R.string.model_context_save_failed, new Object[0]);
        }
        String strInvoke = this.$save.invoke(provider, this.$name);
        if (strInvoke == null) {
            List<ListedModel> models = provider.getModels();
            if (models == null) {
                models = CollectionsKt.emptyList();
            }
            List<ListedModel> list = models;
            String str = this.$name;
            if ((list instanceof Collection) && list.isEmpty()) {
                ProviderConnectionsKt.markTyped(this.$this_saveModelSelection.getStore(), this.$providerId, this.$name);
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((ListedModel) it.next()).getId(), str)) {
                    }
                }
                ProviderConnectionsKt.markTyped(this.$this_saveModelSelection.getStore(), this.$providerId, this.$name);
            }
        }
        return strInvoke;
    }
}
