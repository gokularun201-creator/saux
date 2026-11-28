package com.wangzan101.mika.ui.viewer;

import android.content.Context;
import android.net.Uri;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lkotlin/Result;", "Lcom/wangzan101/mika/ui/viewer/PdfDoc;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.viewer.FileViewerScreenKt$PdfView$doc$2$1", f = "FileViewerScreen.kt", i = {0, 1}, l = {486, 490}, m = "invokeSuspend", n = {"$this$produceState", "opened"}, s = {"L$0", "L$0"})
final class FileViewerScreenKt$PdfView$doc$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Result<? extends PdfDoc>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileViewerScreenKt$PdfView$doc$2$1(Context context, Uri uri, Continuation<? super FileViewerScreenKt$PdfView$doc$2$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileViewerScreenKt$PdfView$doc$2$1 fileViewerScreenKt$PdfView$doc$2$1 = new FileViewerScreenKt$PdfView$doc$2$1(this.$context, this.$uri, continuation);
        fileViewerScreenKt$PdfView$doc$2$1.L$0 = obj;
        return fileViewerScreenKt$PdfView$doc$2$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProduceStateScope<Result<PdfDoc>> produceStateScope, Continuation<? super Unit> continuation) {
        return ((FileViewerScreenKt$PdfView$doc$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProduceStateScope<Result<? extends PdfDoc>> produceStateScope, Continuation<? super Unit> continuation) {
        return invoke2((ProduceStateScope<Result<PdfDoc>>) produceStateScope, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ProduceStateScope produceStateScope;
        Object value;
        Throwable th;
        Object obj2;
        PdfDoc pdfDoc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                produceStateScope = (ProduceStateScope) this.L$0;
                this.L$0 = produceStateScope;
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new FileViewerScreenKt$PdfView$doc$2$1$opened$1(this.$context, this.$uri, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    } catch (Throwable th2) {
                        th = th2;
                        pdfDoc = (PdfDoc) (Result.m9755isFailureimpl(obj2) ? null : obj2);
                        if (pdfDoc != null) {
                            pdfDoc.close();
                        }
                        throw th;
                    }
                }
                produceStateScope = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.L$0 = value;
            this.label = 2;
            if (DelayKt.awaitCancellation(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = value;
            throw new KotlinNothingValueException();
        } catch (Throwable th3) {
            th = th3;
            obj2 = value;
            pdfDoc = (PdfDoc) (Result.m9755isFailureimpl(obj2) ? null : obj2);
            if (pdfDoc != null) {
                pdfDoc.close();
            }
            throw th;
        }
        value = ((Result) obj).getValue();
        produceStateScope.setValue(Result.m9748boximpl(value));
    }
}
