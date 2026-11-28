package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DwellStop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"PAGE_LIMIT", "", "dwellStopped", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "e", "Lcom/wangzan101/mika/core/screen/uistate/DwellStop;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DwellStopKt {
    public static final String PAGE_LIMIT = "page_limit";

    /* JADX WARN: Multi-variable type inference failed */
    public static final ToolExecution dwellStopped(DwellStop e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ToolExecution toolExecutionFail$default = ToolResultsKt.fail$default(e.getCode(), CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{MapsKt.getValue(ToolResultsKt.getFAILURE_MESSAGES(), e.getCode()), e.getDetail()}), StringUtils.SPACE, null, null, 0, null, null, 62, null), false, 4, null);
        if (!(e instanceof PageLimitReached)) {
            return toolExecutionFail$default;
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        PageLimitReached pageLimitReached = (PageLimitReached) e;
        JsonElementBuildersKt.put(jsonObjectBuilder, "scope", pageLimitReached.getScope().getWireName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "target", pageLimitReached.getSite());
        JsonElementBuildersKt.put(jsonObjectBuilder, "used", Integer.valueOf(pageLimitReached.getPages()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "limit", Integer.valueOf(pageLimitReached.getCap()));
        return ToolExecution.with$default(toolExecutionFail$default, new JsonObject(MapsKt.plus(toolExecutionFail$default.getContent(), TuplesKt.to("navigationBudget", jsonObjectBuilder.build()))), null, null, null, null, null, null, null, null, 0L, null, null, 4094, null);
    }
}
