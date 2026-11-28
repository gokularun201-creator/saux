package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunRecordExport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/remote/RunExportSource;", "", "scope", "owner", "", "load", "Lcom/wangzan101/mika/core/remote/RunExportLookup;", "id", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunExportSource {

    /* JADX INFO: compiled from: RunRecordExport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static RunExportSource scope(RunExportSource runExportSource, String owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return runExportSource;
        }
    }

    RunExportLookup load(String id);

    RunExportSource scope(String owner);
}
