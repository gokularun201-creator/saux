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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1", f = "SavedChecklistsScreen.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
final class SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $body$delegate;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<ChecklistError> $error$delegate;
    final /* synthetic */ ChecklistEdit $initial;
    final /* synthetic */ Function0<Unit> $onSaved;
    final /* synthetic */ SavedChecklistStore $store;
    final /* synthetic */ MutableState<String> $title$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1(Function0<Unit> function0, SavedChecklistStore savedChecklistStore, ChecklistEdit checklistEdit, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<ChecklistError> mutableState4, Continuation<? super SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1> continuation) {
        super(2, continuation);
        this.$onSaved = function0;
        this.$store = savedChecklistStore;
        this.$initial = checklistEdit;
        this.$title$delegate = mutableState;
        this.$body$delegate = mutableState2;
        this.$busy$delegate = mutableState3;
        this.$error$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1(this.$onSaved, this.$store, this.$initial, this.$title$delegate, this.$body$delegate, this.$busy$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new SavedChecklistsScreenKt$ChecklistEditor$4$1$1$1$failure$1(this.$store, this.$initial, this.$title$delegate, this.$body$delegate, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ChecklistError checklistError = (ChecklistError) obj;
        SavedChecklistsScreenKt.ChecklistEditor$lambda$69(this.$busy$delegate, false);
        if (checklistError != null) {
            SavedChecklistsScreenKt.ChecklistEditor$lambda$66(this.$error$delegate, checklistError);
        } else {
            this.$onSaved.invoke();
        }
        return Unit.INSTANCE;
    }
}
