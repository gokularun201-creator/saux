package com.wangzan101.mika.ui.viewer;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/PdfDoc;", "", "fd", "Landroid/os/ParcelFileDescriptor;", "<init>", "(Landroid/os/ParcelFileDescriptor;)V", "renderer", "Landroid/graphics/pdf/PdfRenderer;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "sizes", "", "Landroidx/compose/ui/unit/IntSize;", "getSizes", "()Ljava/util/List;", "render", "Landroid/graphics/Bitmap;", "index", "", "widthPx", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class PdfDoc {
    private final ParcelFileDescriptor fd;
    private final Mutex lock;
    private final PdfRenderer renderer;
    private final List<IntSize> sizes;

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.PdfDoc$render$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileViewerScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.viewer.PdfDoc", f = "FileViewerScreen.kt", i = {0, 0, 0, 1}, l = {631, 459}, m = "render", n = {"$this$withLock_u24default$iv", "index", "widthPx", "$this$withLock_u24default$iv"}, s = {"L$0", "I$0", "I$1", "L$0"})
    static final class C17901 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17901(Continuation<? super C17901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PdfDoc.this.render(0, 0, this);
        }
    }

    public PdfDoc(ParcelFileDescriptor fd) throws Exception {
        Intrinsics.checkNotNullParameter(fd, "fd");
        this.fd = fd;
        PdfRenderer pdfRenderer = new PdfRenderer(fd);
        this.renderer = pdfRenderer;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        IntRange intRangeUntil = RangesKt.until(0, pdfRenderer.getPageCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            PdfRenderer.Page pageOpenPage = this.renderer.openPage(((IntIterator) it).nextInt());
            try {
                PdfRenderer.Page page = pageOpenPage;
                long jIntSize = IntSizeKt.IntSize(page.getWidth(), page.getHeight());
                AutoCloseableKt.closeFinally(pageOpenPage, null);
                arrayList.add(IntSize.m6464boximpl(jIntSize));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(pageOpenPage, th);
                    throw th2;
                }
            }
        }
        this.sizes = arrayList;
    }

    public final List<IntSize> getSizes() {
        return this.sizes;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object render(int i, int i2, Continuation<? super Bitmap> continuation) throws Throwable {
        C17901 c17901;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof C17901) {
            c17901 = (C17901) continuation;
            if ((c17901.label & Integer.MIN_VALUE) != 0) {
                c17901.label -= Integer.MIN_VALUE;
            } else {
                c17901 = new C17901(continuation);
            }
        } else {
            c17901 = new C17901(continuation);
        }
        Object obj = c17901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c17901.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                c17901.L$0 = mutex;
                c17901.I$0 = i;
                c17901.I$1 = i2;
                c17901.label = 1;
                if (mutex.lock(null, c17901) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c17901.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Bitmap bitmap = (Bitmap) obj;
                        mutex2.unlock(null);
                        Intrinsics.checkNotNull(bitmap);
                        return bitmap;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                i2 = c17901.I$1;
                i = c17901.I$0;
                Mutex mutex3 = (Mutex) c17901.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            PdfDoc$render$2$1 pdfDoc$render$2$1 = new PdfDoc$render$2$1(this, i, i2, null);
            c17901.L$0 = mutex;
            c17901.label = 2;
            Object objWithContext = BuildersKt.withContext(io2, pdfDoc$render$2$1, c17901);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex4 = mutex;
            obj = objWithContext;
            mutex2 = mutex4;
            Bitmap bitmap2 = (Bitmap) obj;
            mutex2.unlock(null);
            Intrinsics.checkNotNull(bitmap2);
            return bitmap2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.viewer.PdfDoc$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileViewerScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.ui.viewer.PdfDoc$close$1", f = "FileViewerScreen.kt", i = {0, 0}, l = {631}, m = "invokeSuspend", n = {"$this$launch", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PdfDoc.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            PdfDoc pdfDoc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                mutex = PdfDoc.this.lock;
                PdfDoc pdfDoc2 = PdfDoc.this;
                this.L$0 = coroutineScope;
                this.L$1 = mutex;
                this.L$2 = pdfDoc2;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pdfDoc = pdfDoc2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pdfDoc = (PdfDoc) this.L$2;
                mutex = (Mutex) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    pdfDoc.renderer.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    pdfDoc.fd.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                mutex.unlock(null);
                throw th3;
            }
        }
    }

    public final void close() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass1(null), 3, null);
    }
}
