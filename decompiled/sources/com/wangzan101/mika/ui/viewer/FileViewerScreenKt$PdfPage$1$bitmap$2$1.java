package com.wangzan101.mika.ui.viewer;

import android.graphics.Bitmap;
import androidx.compose.runtime.ProduceStateScope;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfPage$1$bitmap$2$1", f = "FileViewerScreen.kt", i = {0, 1, 1}, l = {543, 546}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState", "b"}, s = {"L$0", "L$0", "L$1"})
final class FileViewerScreenKt$PdfPage$1$bitmap$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Bitmap>, Continuation<? super Unit>, Object> {
    final /* synthetic */ PdfDoc $doc;
    final /* synthetic */ int $index;
    final /* synthetic */ int $widthPx;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PdfPage$1$bitmap$2$1(int i, PdfDoc pdfDoc, int i2, Continuation<? super FileViewerScreenKt$PdfPage$1$bitmap$2$1> continuation) {
        super(2, continuation);
        this.$widthPx = i;
        this.$doc = pdfDoc;
        this.$index = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileViewerScreenKt$PdfPage$1$bitmap$2$1 fileViewerScreenKt$PdfPage$1$bitmap$2$1 = new FileViewerScreenKt$PdfPage$1$bitmap$2$1(this.$widthPx, this.$doc, this.$index, continuation);
        fileViewerScreenKt$PdfPage$1$bitmap$2$1.L$0 = obj;
        return fileViewerScreenKt$PdfPage$1$bitmap$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Bitmap> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FileViewerScreenKt$PdfPage$1$bitmap$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.compose.runtime.ProduceStateScope, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v11, types: [androidx.compose.runtime.ProduceStateScope] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.ProduceStateScope] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM9749constructorimpl;
        ?? r1;
        Bitmap bitmap;
        Throwable th;
        ?? r8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                int i = this.$widthPx;
                if (i <= 0) {
                    return Unit.INSTANCE;
                }
                PdfDoc pdfDoc = this.$doc;
                int i2 = this.$index;
                Result.Companion companion = Result.INSTANCE;
                this.L$0 = produceStateScope;
                this.label = 1;
                obj = pdfDoc.render(i2, i, this);
                r2 = produceStateScope;
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r2 != 1) {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bitmap = (Bitmap) this.L$1;
                    r8 = (ProduceStateScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        r8 = r8;
                        throw new KotlinNothingValueException();
                    } catch (Throwable th2) {
                        th = th2;
                        r8.setValue(null);
                        bitmap.recycle();
                        throw th;
                    }
                }
                ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                r2 = produceStateScope2;
            }
            objM9749constructorimpl = Result.m9749constructorimpl((Bitmap) obj);
            r1 = r2;
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            r1 = r2;
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Bitmap bitmap2 = (Bitmap) objM9749constructorimpl;
        if (bitmap2 == null) {
            return Unit.INSTANCE;
        }
        r1.setValue(bitmap2);
        try {
            this.L$0 = r1;
            this.L$1 = bitmap2;
            this.label = 2;
            if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bitmap = bitmap2;
            r8 = r1;
            throw new KotlinNothingValueException();
        } catch (Throwable th4) {
            bitmap = bitmap2;
            th = th4;
            r8 = r1;
            r8.setValue(null);
            bitmap.recycle();
            throw th;
        }
    }
}
