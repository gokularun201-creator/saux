package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ModelSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "m"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupScreenKt$ModelSetupScreen$4$20$1", f = "ModelSetupScreen.kt", i = {}, l = {257}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupScreenKt$ModelSetupScreen$4$20$1 extends SuspendLambda implements Function3<String, String, Continuation<? super String>, Object> {
    final /* synthetic */ ModelSetupViewModel $vm;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupScreenKt$ModelSetupScreen$4$20$1(ModelSetupViewModel modelSetupViewModel, Continuation<? super ModelSetupScreenKt$ModelSetupScreen$4$20$1> continuation) {
        super(3, continuation);
        this.$vm = modelSetupViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super String> continuation) {
        ModelSetupScreenKt$ModelSetupScreen$4$20$1 modelSetupScreenKt$ModelSetupScreen$4$20$1 = new ModelSetupScreenKt$ModelSetupScreen$4$20$1(this.$vm, continuation);
        modelSetupScreenKt$ModelSetupScreen$4$20$1.L$0 = str;
        modelSetupScreenKt$ModelSetupScreen$4$20$1.L$1 = str2;
        return modelSetupScreenKt$ModelSetupScreen$4$20$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = ModelSetupPickOpsKt.ensureConfig(this.$vm, str, str2, this);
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
