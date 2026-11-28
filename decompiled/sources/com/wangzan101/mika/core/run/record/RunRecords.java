package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RunRecords.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunRecords;", "", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/core/run/record/RunSummary;", "runId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunRecords {
    Object events(String str, Continuation<? super List<? extends RunEvent>> continuation);

    Object summary(String str, Continuation<? super RunSummary> continuation);
}
