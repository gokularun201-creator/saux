package com.wangzan101.mika.ui.viewer;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.text.TextLayoutResult;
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
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$2$1", f = "FileViewerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileViewerScreenKt$PlainTextView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FindState $find;
    final /* synthetic */ SnapshotStateMap<Integer, TextLayoutResult> $layouts;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PlainTextView$2$1(FindState findState, SnapshotStateMap<Integer, TextLayoutResult> snapshotStateMap, Continuation<? super FileViewerScreenKt$PlainTextView$2$1> continuation) {
        super(2, continuation);
        this.$find = findState;
        this.$layouts = snapshotStateMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileViewerScreenKt$PlainTextView$2$1(this.$find, this.$layouts, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileViewerScreenKt$PlainTextView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$find.getActive()) {
            this.$layouts.clear();
        }
        return Unit.INSTANCE;
    }
}
