package com.wangzan101.mika.files.ui;

import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.PendingAttachment;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LibraryFileActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/files/ui/LibraryAttachmentResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.LibraryFileActions$addToDraft$2$result$1", f = "LibraryFileActions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class LibraryFileActions$addToDraft$2$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LibraryAttachmentResult>, Object> {
    final /* synthetic */ CoroutineContext $caller;
    final /* synthetic */ LibraryFileActions.Copy $copy;
    final /* synthetic */ LibraryFileHandle $source;
    final /* synthetic */ String $targetConversationId;
    final /* synthetic */ ChatViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LibraryFileActions$addToDraft$2$result$1(CoroutineContext coroutineContext, ChatViewModel chatViewModel, String str, LibraryFileActions.Copy copy, LibraryFileHandle libraryFileHandle, Continuation<? super LibraryFileActions$addToDraft$2$result$1> continuation) {
        super(2, continuation);
        this.$caller = coroutineContext;
        this.$viewModel = chatViewModel;
        this.$targetConversationId = str;
        this.$copy = copy;
        this.$source = libraryFileHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LibraryFileActions$addToDraft$2$result$1(this.$caller, this.$viewModel, this.$targetConversationId, this.$copy, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LibraryAttachmentResult> continuation) {
        return ((LibraryFileActions$addToDraft$2$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        JobKt.ensureActive(this.$caller);
        ChatViewModel chatViewModel = this.$viewModel;
        String str = this.$targetConversationId;
        PendingAttachment attachment = this.$copy.getAttachment();
        LibraryFileHandle libraryFileHandle = this.$source;
        final LibraryFileActions.Copy copy = this.$copy;
        return chatViewModel.addLibraryAttachment(str, attachment, libraryFileHandle, new Function0() { // from class: com.wangzan101.mika.files.ui.LibraryFileActions$addToDraft$2$result$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LibraryFileActions$addToDraft$2$result$1.invokeSuspend$lambda$0(copy);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(LibraryFileActions.Copy copy) {
        File parentFile = copy.getFile().getParentFile();
        if (parentFile != null) {
            FilesKt.deleteRecursively(parentFile);
        }
        return Unit.INSTANCE;
    }
}
