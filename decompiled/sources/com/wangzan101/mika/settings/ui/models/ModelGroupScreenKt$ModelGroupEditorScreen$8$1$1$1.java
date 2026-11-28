package com.wangzan101.mika.settings.ui.models;

import com.wangzan101.mika.core.model.ModelGroup;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelGroupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1", f = "ModelGroupScreen.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
final class ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModelGroup $existing;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onDelete;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, ModelGroup modelGroup, Function0<Unit> function0, Continuation<? super ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1> continuation) {
        super(2, continuation);
        this.$onDelete = function2;
        this.$existing = modelGroup;
        this.$onBack = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1(this.$onDelete, this.$existing, this.$onBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelGroupScreenKt$ModelGroupEditorScreen$8$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<String, Continuation<? super Unit>, Object> function2 = this.$onDelete;
            String id = this.$existing.getId();
            this.label = 1;
            if (function2.invoke(id, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$onBack.invoke();
        return Unit.INSTANCE;
    }
}
