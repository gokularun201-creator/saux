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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
    final /* synthetic */ MutableState<UpdateMirror> $deleting$delegate;
    final /* synthetic */ UpdateMirror $mirror;
    final /* synthetic */ UpdateMirrorStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1(UpdateMirrorStore updateMirrorStore, UpdateMirror updateMirror, MutableState<UpdateMirror> mutableState, MutableState<UpdateMirrorError> mutableState2, Continuation<? super UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1> continuation) {
        super(2, continuation);
        this.$store = updateMirrorStore;
        this.$mirror = updateMirror;
        this.$deleting$delegate = mutableState;
        this.$actionError$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1(this.$store, this.$mirror, this.$deleting$delegate, this.$actionError$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UpdateMirrorsScreenKt$UpdateMirrorsScreen$6$2$1$1$1$error$1(this.$store, this.$mirror, null), this);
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
        if (updateMirrorError == null) {
            this.$deleting$delegate.setValue(null);
        } else {
            this.$actionError$delegate.setValue(updateMirrorError);
        }
        return Unit.INSTANCE;
    }
}
