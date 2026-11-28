package com.wangzan101.mika.about.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.about.UpdateMirrorError;
import com.wangzan101.mika.about.UpdateMirrorStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UpdateMirrorsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "order", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.ui.UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1", f = "UpdateMirrorsScreen.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
final class UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super Boolean>, Object> {
    final /* synthetic */ MutableState<UpdateMirrorError> $actionError$delegate;
    final /* synthetic */ UpdateMirrorStore $store;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1(UpdateMirrorStore updateMirrorStore, MutableState<UpdateMirrorError> mutableState, Continuation<? super UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1> continuation) {
        super(2, continuation);
        this.$store = updateMirrorStore;
        this.$actionError$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1 updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1 = new UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1(this.$store, this.$actionError$delegate, continuation);
        updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1.L$0 = obj;
        return updateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super Boolean> continuation) {
        return invoke2((List<String>) list, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super Boolean> continuation) {
        return ((UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new UpdateMirrorsScreenKt$UpdateMirrorsScreen$reorder$3$1$error$1(this.$store, list, null), this);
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
        this.$actionError$delegate.setValue(updateMirrorError);
        return Boxing.boxBoolean(updateMirrorError == null);
    }
}
