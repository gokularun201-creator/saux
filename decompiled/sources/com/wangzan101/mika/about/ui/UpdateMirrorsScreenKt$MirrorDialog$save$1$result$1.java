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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/UpdateMirrorError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdateMirrorError>, Object> {
    final /* synthetic */ UpdateMirror $initial;
    final /* synthetic */ MutableState<String> $name$delegate;
    final /* synthetic */ MutableState<String> $prefix$delegate;
    final /* synthetic */ UpdateMirrorStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1(UpdateMirror updateMirror, UpdateMirrorStore updateMirrorStore, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1> continuation) {
        super(2, continuation);
        this.$initial = updateMirror;
        this.$store = updateMirrorStore;
        this.$name$delegate = mutableState;
        this.$prefix$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1(this.$initial, this.$store, this.$name$delegate, this.$prefix$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpdateMirrorError> continuation) {
        return ((UpdateMirrorsScreenKt$MirrorDialog$save$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        UpdateMirror updateMirror = this.$initial;
        return updateMirror == null ? this.$store.add(UpdateMirrorsScreenKt.MirrorDialog$lambda$38(this.$name$delegate), UpdateMirrorsScreenKt.MirrorDialog$lambda$41(this.$prefix$delegate)) : this.$store.update(updateMirror.getId(), UpdateMirrorsScreenKt.MirrorDialog$lambda$38(this.$name$delegate), UpdateMirrorsScreenKt.MirrorDialog$lambda$41(this.$prefix$delegate));
    }
}
