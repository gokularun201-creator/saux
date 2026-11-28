package com.wangzan101.mika.ui.viewer;

import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$MarkdownView$1$2$1", f = "FileViewerScreen.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
final class FileViewerScreenKt$MarkdownView$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BlockHit $current;
    final /* synthetic */ Loaded.Text $l;
    final /* synthetic */ LazyListState $list;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$MarkdownView$1$2$1(BlockHit blockHit, LazyListState lazyListState, Loaded.Text text, Continuation<? super FileViewerScreenKt$MarkdownView$1$2$1> continuation) {
        super(2, continuation);
        this.$current = blockHit;
        this.$list = lazyListState;
        this.$l = text;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileViewerScreenKt$MarkdownView$1$2$1(this.$current, this.$list, this.$l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileViewerScreenKt$MarkdownView$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BlockHit blockHit = this.$current;
            if (blockHit == null) {
                return Unit.INSTANCE;
            }
            this.label = 1;
            if (LazyListState.scrollToItem$default(this.$list, blockHit.getBlock() + (this.$l.getTruncated() ? 1 : 0), 0, this, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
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
