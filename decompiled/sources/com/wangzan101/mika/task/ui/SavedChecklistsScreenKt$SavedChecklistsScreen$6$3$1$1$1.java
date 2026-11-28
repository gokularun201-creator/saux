package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.chat.ChecklistError;
import com.wangzan101.mika.chat.SavedChecklist;
import com.wangzan101.mika.chat.SavedChecklistStore;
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

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1", f = "SavedChecklistsScreen.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
final class SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<SavedChecklist> $deleting$delegate;
    final /* synthetic */ MutableState<ChecklistError> $error$delegate;
    final /* synthetic */ SavedChecklist $item;
    final /* synthetic */ MutableState<String> $selectedId$delegate;
    final /* synthetic */ SavedChecklistStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1(SavedChecklistStore savedChecklistStore, SavedChecklist savedChecklist, MutableState<Boolean> mutableState, MutableState<SavedChecklist> mutableState2, MutableState<String> mutableState3, MutableState<ChecklistError> mutableState4, Continuation<? super SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1> continuation) {
        super(2, continuation);
        this.$store = savedChecklistStore;
        this.$item = savedChecklist;
        this.$busy$delegate = mutableState;
        this.$deleting$delegate = mutableState2;
        this.$selectedId$delegate = mutableState3;
        this.$error$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1(this.$store, this.$item, this.$busy$delegate, this.$deleting$delegate, this.$selectedId$delegate, this.$error$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1$failure$1(this.$store, this.$item, null), this);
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
        SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$54$lambda$50(this.$busy$delegate, false);
        if (checklistError == null) {
            SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$16(this.$deleting$delegate, null);
            SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$6(this.$selectedId$delegate, null);
        } else {
            SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$19(this.$error$delegate, checklistError);
        }
        return Unit.INSTANCE;
    }
}
