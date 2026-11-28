package com.wangzan101.mika.about.ui;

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
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdateMirrorError>, Object> {
    final /* synthetic */ UpdateMirror $mirror;
    final /* synthetic */ UpdateMirrorStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1(UpdateMirrorStore updateMirrorStore, UpdateMirror updateMirror, Continuation<? super UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1> continuation) {
        super(2, continuation);
        this.$store = updateMirrorStore;
        this.$mirror = updateMirror;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1(this.$store, this.$mirror, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpdateMirrorError> continuation) {
        return ((UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$store.delete(this.$mirror.getId());
    }
}
