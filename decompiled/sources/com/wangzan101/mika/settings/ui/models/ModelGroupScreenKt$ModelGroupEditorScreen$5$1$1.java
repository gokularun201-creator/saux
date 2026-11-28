package com.wangzan101.mika.settings.ui.models;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.core.model.GroupMember;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ModelGroupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.models.ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1", f = "ModelGroupScreen.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
final class ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $adding$delegate;
    final /* synthetic */ Function3<String, String, Continuation<? super String>, Object> $ensureConfig;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ MutableState<List<GroupMember>> $members$delegate;
    final /* synthetic */ String $model;
    final /* synthetic */ String $providerId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1(Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> function3, String str, String str2, MutableState<String> mutableState, MutableState<List<GroupMember>> mutableState2, MutableState<Boolean> mutableState3, Continuation<? super ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1> continuation) {
        super(2, continuation);
        this.$ensureConfig = function3;
        this.$providerId = str;
        this.$model = str2;
        this.$error$delegate = mutableState;
        this.$members$delegate = mutableState2;
        this.$adding$delegate = mutableState3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1(this.$ensureConfig, this.$providerId, this.$model, this.$error$delegate, this.$members$delegate, this.$adding$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModelGroupScreenKt$ModelGroupEditorScreen$5$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function3<String, String, Continuation<? super String>, Object> function3 = this.$ensureConfig;
            String str = this.$providerId;
            String str2 = this.$model;
            this.label = 1;
            obj = function3.invoke(str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str3 = (String) obj;
        if (str3 == null) {
            ModelGroupScreenKt.ModelGroupEditorScreen$lambda$35(this.$error$delegate, ModelsCopy.INSTANCE.getGROUP_SAVE_FAILED());
        } else {
            List listModelGroupEditorScreen$lambda$25 = ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate);
            if ((listModelGroupEditorScreen$lambda$25 instanceof Collection) && listModelGroupEditorScreen$lambda$25.isEmpty()) {
                MutableState<List<GroupMember>> mutableState = this.$members$delegate;
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState, CollectionsKt.plus((Collection<? extends GroupMember>) ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState), new GroupMember(str3, ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate).size(), 0, false, null, null, 60, null)));
            } else {
                Iterator it = listModelGroupEditorScreen$lambda$25.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((GroupMember) it.next()).getConfigId(), str3)) {
                    }
                }
                MutableState<List<GroupMember>> mutableState2 = this.$members$delegate;
                ModelGroupScreenKt.ModelGroupEditorScreen$lambda$26(mutableState2, CollectionsKt.plus((Collection<? extends GroupMember>) ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(mutableState2), new GroupMember(str3, ModelGroupScreenKt.ModelGroupEditorScreen$lambda$25(this.$members$delegate).size(), 0, false, null, null, 60, null)));
            }
        }
        ModelGroupScreenKt.ModelGroupEditorScreen$lambda$29(this.$adding$delegate, false);
        return Unit.INSTANCE;
    }
}
