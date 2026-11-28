package com.wangzan101.mika.core.mcp;

import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: McpServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpTaskHost;", "", "submit", "Lcom/wangzan101/mika/core/mcp/McpTaskLink;", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface McpTaskHost {
    McpTaskLink submit(RunSpec spec);
}
