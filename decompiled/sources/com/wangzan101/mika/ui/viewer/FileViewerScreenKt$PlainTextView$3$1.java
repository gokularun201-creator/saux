package com.wangzan101.mika.ui.viewer;

import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.Density;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PlainTextView$3$1", f = "FileViewerScreen.kt", i = {0, 0, 0, 1, 1, 1}, l = {382, 384, 387}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "hit", "item", "$this$LaunchedEffect", "hit", "item"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
final class FileViewerScreenKt$PlainTextView$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextHit $current;
    final /* synthetic */ Density $density;
    final /* synthetic */ Loaded.Text $l;
    final /* synthetic */ SnapshotStateMap<Integer, TextLayoutResult> $layouts;
    final /* synthetic */ LazyListState $list;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PlainTextView$3$1(TextHit textHit, Loaded.Text text, LazyListState lazyListState, Density density, SnapshotStateMap<Integer, TextLayoutResult> snapshotStateMap, Continuation<? super FileViewerScreenKt$PlainTextView$3$1> continuation) {
        super(2, continuation);
        this.$current = textHit;
        this.$l = text;
        this.$list = lazyListState;
        this.$density = density;
        this.$layouts = snapshotStateMap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileViewerScreenKt$PlainTextView$3$1 fileViewerScreenKt$PlainTextView$3$1 = new FileViewerScreenKt$PlainTextView$3$1(this.$current, this.$l, this.$list, this.$density, this.$layouts, continuation);
        fileViewerScreenKt$PlainTextView$3$1.L$0 = obj;
        return fileViewerScreenKt$PlainTextView$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileViewerScreenKt$PlainTextView$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ee A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        TextHit textHit;
        int i;
        Object objWithTimeoutOrNull;
        int i2;
        TextHit textHit2;
        TextLayoutResult textLayoutResult;
        Object objM9749constructorimpl;
        Rect rect;
        Iterator<T> it;
        Object next;
        LazyListItemInfo lazyListItemInfo;
        int offset;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            TextHit textHit3 = this.$current;
            if (textHit3 == null) {
                return Unit.INSTANCE;
            }
            int chunk = textHit3.getChunk() + (this.$l.getTruncated() ? 1 : 0);
            this.L$0 = coroutineScope;
            this.L$1 = textHit3;
            this.I$0 = chunk;
            this.label = 1;
            if (LazyListState.scrollToItem$default(this.$list, chunk, 0, this, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            textHit = textHit3;
            i = chunk;
        } else {
            if (i3 == 1) {
                i = this.I$0;
                textHit = (TextHit) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i3 == 2) {
                int i4 = this.I$0;
                TextHit textHit4 = (TextHit) this.L$1;
                ResultKt.throwOnFailure(obj);
                i2 = i4;
                textHit2 = textHit4;
                objWithTimeoutOrNull = obj;
                textLayoutResult = (TextLayoutResult) objWithTimeoutOrNull;
                if (textLayoutResult == null) {
                    return Unit.INSTANCE;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(textLayoutResult.getBoundingBox(textHit2.getRange().getFirst()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                rect = (Rect) objM9749constructorimpl;
                if (rect == null) {
                    return Unit.INSTANCE;
                }
                it = this.$list.getLayoutInfo().getVisibleItemsInfo().iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((LazyListItemInfo) next).getIndex() != i2);
                lazyListItemInfo = (LazyListItemInfo) next;
                if (lazyListItemInfo != null) {
                    offset = lazyListItemInfo.getOffset();
                } else {
                    offset = 0;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                if (ScrollExtensionsKt.scrollBy(this.$list, (offset + rect.getTop()) - this.$density.mo375toPx0680j_4(FileViewerScreenKt.FindTopMargin), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        this.L$0 = coroutineScope;
        this.L$1 = textHit;
        this.I$0 = i;
        this.label = 2;
        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(1000L, new FileViewerScreenKt$PlainTextView$3$1$layout$1(this.$layouts, textHit, null), this);
        if (objWithTimeoutOrNull == coroutine_suspended) {
            return coroutine_suspended;
        }
        TextHit textHit5 = textHit;
        i2 = i;
        textHit2 = textHit5;
        textLayoutResult = (TextLayoutResult) objWithTimeoutOrNull;
        if (textLayoutResult == null) {
            return Unit.INSTANCE;
        }
        Result.Companion companion3 = Result.INSTANCE;
        objM9749constructorimpl = Result.m9749constructorimpl(textLayoutResult.getBoundingBox(textHit2.getRange().getFirst()));
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        rect = (Rect) objM9749constructorimpl;
        if (rect == null) {
            return Unit.INSTANCE;
        }
        it = this.$list.getLayoutInfo().getVisibleItemsInfo().iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((LazyListItemInfo) next).getIndex() != i2);
        lazyListItemInfo = (LazyListItemInfo) next;
        if (lazyListItemInfo != null) {
            offset = lazyListItemInfo.getOffset();
        } else {
            offset = 0;
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
        if (ScrollExtensionsKt.scrollBy(this.$list, (offset + rect.getTop()) - this.$density.mo375toPx0680j_4(FileViewerScreenKt.FindTopMargin), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
