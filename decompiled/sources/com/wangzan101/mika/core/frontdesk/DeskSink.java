package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeskSurface.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskSink;", "", "record", "", TerminalActivity.EXTRA_CONVERSATION, "", "report", "Lcom/wangzan101/mika/core/frontdesk/DeskReport;", "(Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskReport;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DeskSink {
    Object record(String str, DeskReport deskReport, Continuation<? super Unit> continuation);
}
