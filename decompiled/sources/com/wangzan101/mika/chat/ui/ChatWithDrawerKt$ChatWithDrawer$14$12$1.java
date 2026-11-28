package com.wangzan101.mika.chat.ui;

import androidx.compose.material3.DrawerValue;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.chat.DeleteImpact;
import com.wangzan101.mika.chat.Project;
import com.wangzan101.mika.chat.ProjectDeleteImpact;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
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
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatWithDrawerKt$ChatWithDrawer$14$12$1", f = "ChatWithDrawer.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
final class ChatWithDrawerKt$ChatWithDrawer$14$12$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Pair<DrawerConversation, Rect>> $acting$delegate;
    final /* synthetic */ MutableState<Pair<Project, Rect>> $actingProject$delegate;
    final /* synthetic */ MutableState<ArchiveBatch> $archiveBatch$delegate;
    final /* synthetic */ MutableState<ArchiveUndo> $archiveUndo$delegate;
    final /* synthetic */ MutableState<Boolean> $archivedView$delegate;
    final /* synthetic */ MutableState<Pair<DrawerConversation, DeleteImpact>> $confirming$delegate;
    final /* synthetic */ MutableState<List<String>> $confirmingMany$delegate;
    final /* synthetic */ MutableState<Pair<Project, ProjectDeleteImpact>> $confirmingProject$delegate;
    final /* synthetic */ MutableState<Boolean> $creatingProject$delegate;
    final /* synthetic */ ChatDrawerState $drawer;
    final /* synthetic */ MutableIntState $lastReset$delegate;
    final /* synthetic */ MutableState<String> $query$delegate;
    final /* synthetic */ MutableState<DrawerConversation> $renaming$delegate;
    final /* synthetic */ MutableState<Project> $renamingProject$delegate;
    final /* synthetic */ int $resetKey;
    final /* synthetic */ MutableState<SearchArchiveFilter> $searchFilter$delegate;
    final /* synthetic */ MutableState<SearchOutcome> $searchOutcome$delegate;
    final /* synthetic */ MutableState<Set<String>> $selected$delegate;
    final /* synthetic */ MutableState<Boolean> $selecting$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatWithDrawerKt$ChatWithDrawer$14$12$1(int i, ChatDrawerState chatDrawerState, MutableIntState mutableIntState, MutableState<Pair<DrawerConversation, Rect>> mutableState, MutableState<Pair<Project, Rect>> mutableState2, MutableState<Boolean> mutableState3, MutableState<Project> mutableState4, MutableState<Pair<Project, ProjectDeleteImpact>> mutableState5, MutableState<DrawerConversation> mutableState6, MutableState<Pair<DrawerConversation, DeleteImpact>> mutableState7, MutableState<Boolean> mutableState8, MutableState<Set<String>> mutableState9, MutableState<Boolean> mutableState10, MutableState<List<String>> mutableState11, MutableState<ArchiveBatch> mutableState12, MutableState<ArchiveUndo> mutableState13, MutableState<String> mutableState14, MutableState<SearchOutcome> mutableState15, MutableState<SearchArchiveFilter> mutableState16, Continuation<? super ChatWithDrawerKt$ChatWithDrawer$14$12$1> continuation) {
        super(2, continuation);
        this.$resetKey = i;
        this.$drawer = chatDrawerState;
        this.$lastReset$delegate = mutableIntState;
        this.$acting$delegate = mutableState;
        this.$actingProject$delegate = mutableState2;
        this.$creatingProject$delegate = mutableState3;
        this.$renamingProject$delegate = mutableState4;
        this.$confirmingProject$delegate = mutableState5;
        this.$renaming$delegate = mutableState6;
        this.$confirming$delegate = mutableState7;
        this.$selecting$delegate = mutableState8;
        this.$selected$delegate = mutableState9;
        this.$archivedView$delegate = mutableState10;
        this.$confirmingMany$delegate = mutableState11;
        this.$archiveBatch$delegate = mutableState12;
        this.$archiveUndo$delegate = mutableState13;
        this.$query$delegate = mutableState14;
        this.$searchOutcome$delegate = mutableState15;
        this.$searchFilter$delegate = mutableState16;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatWithDrawerKt$ChatWithDrawer$14$12$1(this.$resetKey, this.$drawer, this.$lastReset$delegate, this.$acting$delegate, this.$actingProject$delegate, this.$creatingProject$delegate, this.$renamingProject$delegate, this.$confirmingProject$delegate, this.$renaming$delegate, this.$confirming$delegate, this.$selecting$delegate, this.$selected$delegate, this.$archivedView$delegate, this.$confirmingMany$delegate, this.$archiveBatch$delegate, this.$archiveUndo$delegate, this.$query$delegate, this.$searchOutcome$delegate, this.$searchFilter$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatWithDrawerKt$ChatWithDrawer$14$12$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$resetKey != ChatWithDrawerKt.AnonymousClass14.invoke$lambda$85(this.$lastReset$delegate)) {
                this.$lastReset$delegate.setIntValue(this.$resetKey);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$58(this.$acting$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$61(this.$actingProject$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$64(this.$creatingProject$delegate, false);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$67(this.$renamingProject$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$70(this.$confirmingProject$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$77(this.$renaming$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$83(this.$confirming$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$27(this.$selecting$delegate, false);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$30(this.$selected$delegate, SetsKt.emptySet());
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$33(this.$archivedView$delegate, false);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$36(this.$confirmingMany$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$40(this.$archiveBatch$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$44(this.$archiveUndo$delegate, null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$18(this.$query$delegate, "");
                this.$searchOutcome$delegate.setValue(null);
                ChatWithDrawerKt.AnonymousClass14.invoke$lambda$24(this.$searchFilter$delegate, SearchArchiveFilter.All);
                this.label = 1;
                if (this.$drawer.snapTo(DrawerValue.Closed, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
