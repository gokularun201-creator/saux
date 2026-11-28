package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ListedModel;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderConnectionsKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSetupFormOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/settings/Provider;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2$saved$1", f = "ModelSetupFormOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupFormOpsKt$testAndSave$2$saved$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Provider>, Object> {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ AddForm $f;
    final /* synthetic */ String $key;
    final /* synthetic */ List<ListedModel> $models;
    final /* synthetic */ ModelSetupViewModel $this_testAndSave;
    final /* synthetic */ String $typed;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupFormOpsKt$testAndSave$2$saved$1(ModelSetupViewModel modelSetupViewModel, AddForm addForm, String str, String str2, List<ListedModel> list, String str3, Continuation<? super ModelSetupFormOpsKt$testAndSave$2$saved$1> continuation) {
        super(2, continuation);
        this.$this_testAndSave = modelSetupViewModel;
        this.$f = addForm;
        this.$baseUrl = str;
        this.$key = str2;
        this.$models = list;
        this.$typed = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupFormOpsKt$testAndSave$2$saved$1(this.$this_testAndSave, this.$f, this.$baseUrl, this.$key, this.$models, this.$typed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Provider> continuation) {
        return ((ModelSetupFormOpsKt$testAndSave$2$saved$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProviderStore store = this.$this_testAndSave.getStore();
        String providerName = this.$f.getProviderName();
        ProviderConfig.Kind kind = this.$f.getKind();
        String str = this.$baseUrl;
        String str2 = this.$key;
        List<ListedModel> list = this.$models;
        String sessionHeader = this.$f.getSessionHeader();
        String str3 = this.$typed;
        List<ListedModel> list2 = this.$models;
        if (str3.length() <= 0) {
            str3 = null;
            break;
        }
        List<ListedModel> list3 = list2;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ListedModel) it.next()).getId(), str3)) {
                    str3 = null;
                    break;
                }
            }
        }
        return ProviderConnectionsKt.connect$default(store, providerName, kind, str, str2, list, sessionHeader, null, null, SetsKt.setOfNotNull(str3), false, 704, null);
    }
}
