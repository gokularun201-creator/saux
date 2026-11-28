package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.settings.ProviderAccountsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelSetupSignInOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1", f = "ModelSetupSignInOps.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, s = {})
final class ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $providerId;
    final /* synthetic */ ModelSetupViewModel $this_signOutChatGpt;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1(ModelSetupViewModel modelSetupViewModel, String str, Continuation<? super ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1> continuation) {
        super(2, continuation);
        this.$this_signOutChatGpt = modelSetupViewModel;
        this.$providerId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1(this.$this_signOutChatGpt, this.$providerId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ModelSetupSignInOpsKt$signOutChatGpt$1$revoked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = ProviderAccountsKt.signOutChatGpt(this.$this_signOutChatGpt.getStore(), this.$providerId, this);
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
