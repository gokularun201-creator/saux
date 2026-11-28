package com.wangzan101.mika.ui.viewer;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.PdfDoc$render$2$1", f = "FileViewerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class PdfDoc$render$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $widthPx;
    int label;
    final /* synthetic */ PdfDoc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PdfDoc$render$2$1(PdfDoc pdfDoc, int i, int i2, Continuation<? super PdfDoc$render$2$1> continuation) {
        super(2, continuation);
        this.this$0 = pdfDoc;
        this.$index = i;
        this.$widthPx = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PdfDoc$render$2$1(this.this$0, this.$index, this.$widthPx, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((PdfDoc$render$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PdfRenderer.Page pageOpenPage = this.this$0.renderer.openPage(this.$index);
            int i = this.$widthPx;
            try {
                PdfRenderer.Page page = pageOpenPage;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, RangesKt.coerceAtLeast(MathKt.roundToInt((i * page.getHeight()) / page.getWidth()), 1), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.eraseColor(-1);
                page.render(bitmapCreateBitmap, null, null, 1);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "also(...)");
                AutoCloseableKt.closeFinally(pageOpenPage, null);
                return bitmapCreateBitmap;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(pageOpenPage, th);
                    throw th2;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
