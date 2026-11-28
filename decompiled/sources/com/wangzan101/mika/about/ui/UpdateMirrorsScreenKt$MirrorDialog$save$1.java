package com.wangzan101.mika.about.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.about.UpdateMirror;
import com.wangzan101.mika.about.UpdateMirrorError;
import com.wangzan101.mika.about.UpdateMirrorStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$save$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$MirrorDialog$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<UpdateMirrorError> $error$delegate;
    final /* synthetic */ UpdateMirror $initial;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ MutableState<String> $prefix$delegate;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ UpdateMirrorStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$MirrorDialog$save$1(Function0<Unit> function0, UpdateMirror updateMirror, UpdateMirrorStore updateMirrorStore, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<UpdateMirrorError> mutableState4, Continuation<? super UpdateMirrorsScreenKt$MirrorDialog$save$1> continuation) {
        super(2, continuation);
        this.$onDismiss = function0;
        this.$initial = updateMirror;
        this.$store = updateMirrorStore;
        this.$name$delegate = mutableState;
        this.$prefix$delegate = mutableState2;
        this.$saving$delegate = mutableState3;
        this.$error$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$MirrorDialog$save$1(this.$onDismiss, this.$initial, this.$store, this.$name$delegate, this.$prefix$delegate, this.$saving$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateMirrorsScreenKt$MirrorDialog$save$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1(this.$initial, this.$store, this.$name$delegate, this.$prefix$delegate, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        UpdateMirrorError updateMirrorError = (UpdateMirrorError) obj;
        UpdateMirrorsScreenKt.MirrorDialog$lambda$48(this.$saving$delegate, false);
        if (updateMirrorError != null) {
            UpdateMirrorsScreenKt.MirrorDialog$lambda$45(this.$error$delegate, updateMirrorError);
        } else {
            this.$onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }
}
