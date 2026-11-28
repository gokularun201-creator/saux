package com.wangzan101.mika.settings.ui.models;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.core.model.ModelListResult;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModelSetupFormOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/ModelListResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupFormOpsKt$testAndSave$2$models$r$1", f = "ModelSetupFormOps.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupFormOpsKt$testAndSave$2$models$r$1 extends SuspendLambda implements Function1<Continuation<? super ModelListResult>, Object> {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ AddForm $f;
    final /* synthetic */ String $key;
    final /* synthetic */ ModelSetupViewModel $this_testAndSave;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupFormOpsKt$testAndSave$2$models$r$1(ModelSetupViewModel modelSetupViewModel, AddForm addForm, String str, String str2, Continuation<? super ModelSetupFormOpsKt$testAndSave$2$models$r$1> continuation) {
        super(1, continuation);
        this.$this_testAndSave = modelSetupViewModel;
        this.$f = addForm;
        this.$baseUrl = str;
        this.$key = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ModelSetupFormOpsKt$testAndSave$2$models$r$1(this.$this_testAndSave, this.$f, this.$baseUrl, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ModelListResult> continuation) {
        return ((ModelSetupFormOpsKt$testAndSave$2$models$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProviderStore store = this.$this_testAndSave.getStore();
            ProviderConfig.Kind kind = this.$f.getKind();
            String str = this.$baseUrl;
            String str2 = this.$key;
            if (str2.length() == 0) {
                str2 = null;
            }
            this.label = 1;
            obj = ProviderServicesKt.listModels(store, kind, str, str2, this.$f.getSessionHeader(), this);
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
