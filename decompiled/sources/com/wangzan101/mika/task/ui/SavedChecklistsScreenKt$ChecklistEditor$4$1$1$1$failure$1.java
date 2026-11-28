package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.chat.ChecklistError;
import com.wangzan101.mika.chat.SavedChecklistStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/chat/ChecklistError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1", f = "SavedChecklistsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ChecklistError>, Object> {
    final /* synthetic */ MutableState<String> $body$delegate;
    final /* synthetic */ ChecklistEdit $initial;
    final /* synthetic */ SavedChecklistStore $store;
    final /* synthetic */ MutableState<String> $title$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1(SavedChecklistStore savedChecklistStore, ChecklistEdit checklistEdit, MutableState<String> mutableState, MutableState<String> mutableState2, Continuation<? super SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1> continuation) {
        super(2, continuation);
        this.$store = savedChecklistStore;
        this.$initial = checklistEdit;
        this.$title$delegate = mutableState;
        this.$body$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1(this.$store, this.$initial, this.$title$delegate, this.$body$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ChecklistError> continuation) {
        return ((SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$store.save(this.$initial.getId(), this.$initial.getVersion(), SavedChecklistsScreenKt.ChecklistEditor$lambda$58(this.$title$delegate), SavedChecklistsScreenKt.ChecklistEditor$lambda$62(this.$body$delegate), this.$initial.getSource());
    }
}
