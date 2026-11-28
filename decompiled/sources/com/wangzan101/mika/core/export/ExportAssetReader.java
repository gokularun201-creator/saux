package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ExportSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportAssetReader;", "", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "asset", "Lcom/wangzan101/mika/core/export/ExportAsset;", "(Lcom/wangzan101/mika/core/export/ExportAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ExportAssetReader {
    Object open(ExportAsset exportAsset, Continuation<? super InputStream> continuation);
}
