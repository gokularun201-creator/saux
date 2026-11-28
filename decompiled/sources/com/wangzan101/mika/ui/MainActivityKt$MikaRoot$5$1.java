package com.wangzan101.mika.ui;

import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.chat.SharedDraft;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$5$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ NavStack $nav;
    final /* synthetic */ Function2<Boolean, SharedDraft, Unit> $onSharedDraftOpened;
    final /* synthetic */ SharedDraftRequest $sharedDraft;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    MainActivityKt$MikaRoot$5$1(SharedDraftRequest sharedDraftRequest, MikaApp mikaApp, NavStack navStack, Function2<? super Boolean, ? super SharedDraft, Unit> function2, Continuation<? super MainActivityKt$MikaRoot$5$1> continuation) {
        super(2, continuation);
        this.$sharedDraft = sharedDraftRequest;
        this.$app = mikaApp;
        this.$nav = navStack;
        this.$onSharedDraftOpened = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$5$1(this.$sharedDraft, this.$app, this.$nav, this.$onSharedDraftOpened, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SharedDraftRequest sharedDraftRequest = this.$sharedDraft;
        SharedDraft draft = sharedDraftRequest != null ? sharedDraftRequest.getDraft() : null;
        if (draft != null) {
            boolean zOpenSharedDraft = this.$app.getChat().openSharedDraft(draft, this.$sharedDraft.getInCurrentConversation(), this.$sharedDraft.getRejected(), this.$sharedDraft.getOverLimit());
            if (zOpenSharedDraft) {
                this.$nav.reset();
            }
            this.$onSharedDraftOpened.invoke(Boxing.boxBoolean(zOpenSharedDraft), draft);
        }
        return Unit.INSTANCE;
    }
}
