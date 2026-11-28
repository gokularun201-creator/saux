package com.wangzan101.mika.ui.viewer;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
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

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/wangzan101/mika/ui/viewer/PdfDoc;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfView$doc$2$1$opened$1", f = "FileViewerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FileViewerScreenKt$PdfView$doc$2$1$opened$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends PdfDoc>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PdfView$doc$2$1$opened$1(Context context, Uri uri, Continuation<? super FileViewerScreenKt$PdfView$doc$2$1$opened$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileViewerScreenKt$PdfView$doc$2$1$opened$1 fileViewerScreenKt$PdfView$doc$2$1$opened$1 = new FileViewerScreenKt$PdfView$doc$2$1$opened$1(this.$context, this.$uri, continuation);
        fileViewerScreenKt$PdfView$doc$2$1$opened$1.L$0 = obj;
        return fileViewerScreenKt$PdfView$doc$2$1$opened$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends PdfDoc>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<PdfDoc>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<PdfDoc>> continuation) {
        return ((FileViewerScreenKt$PdfView$doc$2$1$opened$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.$context;
        Uri uri = this.$uri;
        try {
            Result.Companion companion = Result.INSTANCE;
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new IllegalStateException(("打不开 " + uri).toString());
            }
            objM9749constructorimpl = Result.m9749constructorimpl(new PdfDoc(parcelFileDescriptorOpenFileDescriptor));
            return Result.m9748boximpl(objM9749constructorimpl);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }
}
