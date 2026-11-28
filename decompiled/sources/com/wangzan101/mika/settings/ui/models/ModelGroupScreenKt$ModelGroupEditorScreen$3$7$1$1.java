package com.wangzan101.mika.settings.ui.models;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.model.ModelGroup;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ModelGroupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1", f = "ModelGroupScreen.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
final class ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ ModelGroup $existing;
    final /* synthetic */ ModelGroup $group;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ Function2<ModelGroup, Continuation<? super Boolean>, Object> $onSave;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1(ModelGroup modelGroup, Function2<? super ModelGroup, ? super Continuation<? super Boolean>, ? extends Object> function2, ModelGroup modelGroup2, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1> continuation) {
        super(2, continuation);
        this.$existing = modelGroup;
        this.$onSave = function2;
        this.$group = modelGroup2;
        this.$onBack = function0;
        this.$saving$delegate = mutableState;
        this.$error$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1(this.$existing, this.$onSave, this.$group, this.$onBack, this.$saving$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelGroupScreenKt$ModelGroupEditorScreen$3$7$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ModelGroup modelGroup = this.$existing;
            if (modelGroup == null || (string = modelGroup.getId()) == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            String str = string;
            Function2<ModelGroup, Continuation<? super Boolean>, Object> function2 = this.$onSave;
            ModelGroup modelGroupCopy$default = ModelGroup.copy$default(this.$group, str, null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            this.label = 1;
            obj = function2.invoke(modelGroupCopy$default, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ModelGroupScreenKt.ModelGroupEditorScreen$lambda$38(this.$saving$delegate, false);
        if (!zBooleanValue) {
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$35(this.$error$delegate, ModelsCopy.INSTANCE.getGROUP_SAVE_FAILED());
        } else {
            this.$onBack.invoke();
        }
        return Unit.INSTANCE;
    }
}
