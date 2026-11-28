package com.wangzan101.mika.ui.viewer;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$3$1$layout$1", f = "FileViewerScreen.kt", i = {}, l = {384}, m = "invokeSuspend", n = {}, s = {})
final class FileViewerScreenKt$PlainTextView$3$1$layout$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TextLayoutResult>, Object> {
    final /* synthetic */ TextHit $hit;
    final /* synthetic */ SnapshotStateMap<Integer, TextLayoutResult> $layouts;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PlainTextView$3$1$layout$1(SnapshotStateMap<Integer, TextLayoutResult> snapshotStateMap, TextHit textHit, Continuation<? super FileViewerScreenKt$PlainTextView$3$1$layout$1> continuation) {
        super(2, continuation);
        this.$layouts = snapshotStateMap;
        this.$hit = textHit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileViewerScreenKt$PlainTextView$3$1$layout$1(this.$layouts, this.$hit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TextLayoutResult> continuation) {
        return ((FileViewerScreenKt$PlainTextView$3$1$layout$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextLayoutResult invokeSuspend$lambda$0(SnapshotStateMap snapshotStateMap, TextHit textHit) {
        return (TextLayoutResult) snapshotStateMap.get(Integer.valueOf(textHit.getChunk()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final SnapshotStateMap<Integer, TextLayoutResult> snapshotStateMap = this.$layouts;
            final TextHit textHit = this.$hit;
            this.label = 1;
            obj = FlowKt.first(FlowKt.filterNotNull(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$3$1$layout$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileViewerScreenKt$PlainTextView$3$1$layout$1.invokeSuspend$lambda$0(snapshotStateMap, textHit);
                }
            })), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
