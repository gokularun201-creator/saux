package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelGroup;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/model/ModelGroup;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupScreenKt$ModelSetupScreen$4$18$1", f = "ModelSetupScreen.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupScreenKt$ModelSetupScreen$4$18$1 extends SuspendLambda implements Function2<ModelGroup, Continuation<? super Boolean>, Object> {
    final /* synthetic */ ModelSetupViewModel $vm;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupScreenKt$ModelSetupScreen$4$18$1(ModelSetupViewModel modelSetupViewModel, Continuation<? super ModelSetupScreenKt$ModelSetupScreen$4$18$1> continuation) {
        super(2, continuation);
        this.$vm = modelSetupViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ModelSetupScreenKt$ModelSetupScreen$4$18$1 modelSetupScreenKt$ModelSetupScreen$4$18$1 = new ModelSetupScreenKt$ModelSetupScreen$4$18$1(this.$vm, continuation);
        modelSetupScreenKt$ModelSetupScreen$4$18$1.L$0 = obj;
        return modelSetupScreenKt$ModelSetupScreen$4$18$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ModelGroup modelGroup, Continuation<? super Boolean> continuation) {
        return ((ModelSetupScreenKt$ModelSetupScreen$4$18$1) create(modelGroup, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ModelGroup modelGroup = (ModelGroup) this.L$0;
            this.label = 1;
            obj = ModelSetupPickOpsKt.saveGroup(this.$vm, modelGroup, this);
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
