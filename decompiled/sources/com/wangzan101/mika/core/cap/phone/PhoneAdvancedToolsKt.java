package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"fail", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "error", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneAdvancedToolsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution fail(String str) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }
}
