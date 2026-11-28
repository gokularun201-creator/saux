package com.wangzan101.mika.core.self;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelfTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"port", "Lcom/wangzan101/mika/core/self/SelfPort;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "operate", "MAX_BROWSER", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelfToolsKt {
    private static final int MAX_BROWSER = 5;

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfPort port(ToolContext toolContext) {
        SelfPort self = toolContext.getConfig().getSelf();
        if (self != null) {
            return self;
        }
        throw new IllegalStateException("self tools are only offered to UI tasks".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfPort operate(ToolContext toolContext) {
        SelfPort selfOperate = toolContext.getConfig().getSelfOperate();
        if (selfOperate != null) {
            return selfOperate;
        }
        throw new IllegalStateException("self tools are only offered when the user allows it".toString());
    }
}
