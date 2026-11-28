package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.ui.ChatViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryMergeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$addAllToDraft$3$merged$1", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class LibraryFileActions$addAllToDraft$3$merged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryMergeResult>, Object> {
    final /* synthetic */ CoroutineContext $caller;
    final /* synthetic */ Ref.BooleanRef $committed;
    final /* synthetic */ LibraryAddPlan $plan;
    final /* synthetic */ List<LibraryStaged> $staged;
    final /* synthetic */ String $targetConversationId;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LibraryFileActions$addAllToDraft$3$merged$1(CoroutineContext coroutineContext, ChatViewModel chatViewModel, String str, List<LibraryStaged> list, LibraryAddPlan libraryAddPlan, Ref.BooleanRef booleanRef, Continuation<? super LibraryFileActions$addAllToDraft$3$merged$1> continuation) {
        super(2, continuation);
        this.$caller = coroutineContext;
        this.$viewModel = chatViewModel;
        this.$targetConversationId = str;
        this.$staged = list;
        this.$plan = libraryAddPlan;
        this.$committed = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LibraryFileActions$addAllToDraft$3$merged$1(this.$caller, this.$viewModel, this.$targetConversationId, this.$staged, this.$plan, this.$committed, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryMergeResult> continuation) {
        return ((LibraryFileActions$addAllToDraft$3$merged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        JobKt.ensureActive(this.$caller);
        LibraryMergeResult libraryMergeResultAddLibraryAttachments = this.$viewModel.addLibraryAttachments(this.$targetConversationId, this.$staged, this.$plan.getOverLimit());
        this.$committed.element = true;
        return libraryMergeResultAddLibraryAttachments;
    }
}
