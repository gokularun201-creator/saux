package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.wangzan101.mika.chat.ConversationSearch;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatWithDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$6$1", f = "ChatWithDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<ArchiveBatch> $archiveBatch$delegate;
    final /* synthetic */ MutableState<ArchiveUndo> $archiveUndo$delegate;
    final /* synthetic */ MutableState<Boolean> $archivedView$delegate;
    final /* synthetic */ State<Boolean> $open$delegate;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ ConversationSearch $search;
    final /* synthetic */ MutableState<SearchArchiveFilter> $searchFilter$delegate;
    final /* synthetic */ MutableState<SearchOutcome> $searchOutcome$delegate;
    final /* synthetic */ MutableState<Set<String>> $selected$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$6$1(ConversationSearch conversationSearch, State<Boolean> state, MutableState<String> mutableState, MutableState<SearchOutcome> mutableState2, MutableState<SearchArchiveFilter> mutableState3, MutableState<Boolean> mutableState4, MutableState<Set<String>> mutableState5, MutableState<Boolean> mutableState6, MutableState<ArchiveBatch> mutableState7, MutableState<ArchiveUndo> mutableState8, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$6$1> continuation) {
        super(2, continuation);
        this.$search = conversationSearch;
        this.$open$delegate = state;
        this.$query$delegate = mutableState;
        this.$searchOutcome$delegate = mutableState2;
        this.$searchFilter$delegate = mutableState3;
        this.$selecting$delegate = mutableState4;
        this.$selected$delegate = mutableState5;
        this.$archivedView$delegate = mutableState6;
        this.$archiveBatch$delegate = mutableState7;
        this.$archiveUndo$delegate = mutableState8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$6$1(this.$search, this.$open$delegate, this.$query$delegate, this.$searchOutcome$delegate, this.$searchFilter$delegate, this.$selecting$delegate, this.$selected$delegate, this.$archivedView$delegate, this.$archiveBatch$delegate, this.$archiveUndo$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!ChatWithDrawerKt.AnonymousClass14.invoke$lambda$14(this.$open$delegate)) {
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$18(this.$query$delegate, "");
                this.$searchOutcome$delegate.setValue(null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$24(this.$searchFilter$delegate, SearchArchiveFilter.All);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$27(this.$selecting$delegate, false);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$30(this.$selected$delegate, SetsKt.emptySet());
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$33(this.$archivedView$delegate, false);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$40(this.$archiveBatch$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$44(this.$archiveUndo$delegate, null);
                ConversationSearch conversationSearch = this.$search;
                if (conversationSearch != null) {
                    conversationSearch.clear();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
