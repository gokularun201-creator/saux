package com.wangzan101.mika.core.export;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JB\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0011H¦@¢\u0006\u0002\u0010\u0013R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportBackend;", "", "descriptor", "Lcom/wangzan101/mika/core/export/ExportDescriptor;", "getDescriptor", "()Lcom/wangzan101/mika/core/export/ExportDescriptor;", "render", "", "document", "Lcom/wangzan101/mika/core/export/ExportDocument;", "presentation", "Lcom/wangzan101/mika/core/export/ExportPresentation;", "assets", "Lcom/wangzan101/mika/core/export/ExportAssetReader;", "sink", "Lcom/wangzan101/mika/core/export/ExportSink;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/export/ExportProgress;", "(Lcom/wangzan101/mika/core/export/ExportDocument;Lcom/wangzan101/mika/core/export/ExportPresentation;Lcom/wangzan101/mika/core/export/ExportAssetReader;Lcom/wangzan101/mika/core/export/ExportSink;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExportBackend {
    ExportDescriptor getDescriptor();

    Object render(ExportDocument exportDocument, ExportPresentation exportPresentation, ExportAssetReader exportAssetReader, ExportSink exportSink, Function1<? super ExportProgress, Unit> function1, Continuation<? super Unit> continuation);
}
