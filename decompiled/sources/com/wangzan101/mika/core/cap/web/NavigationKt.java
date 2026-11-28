package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0003H\u0000¨\u0006\b"}, d2 = {"pageFact", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "name", "", "r", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "webFact", "text", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NavigationKt {
    public static final Observation pageFact(String name, ToolExecution r) {
        String str;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(r, "r");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return null;
        }
        String strPageFact$res = pageFact$res(r, ImagesContract.URL);
        String strPageFact$res2 = pageFact$res(r, TerminalActivity.EXTRA_TITLE);
        String str2 = "";
        if (strPageFact$res2 == null) {
            strPageFact$res2 = "";
        }
        String strPageFact$res3 = pageFact$res(r, "httpStatus");
        if (strPageFact$res3 != null && (str = ",HTTP 状态 " + strPageFact$res3) != null) {
            str2 = str;
        }
        return webFact(name + ":网址 " + strPageFact$res + ",网页标题「" + strPageFact$res2 + "」" + str2);
    }

    private static final String pageFact$res(ToolExecution toolExecution, String str) {
        Object obj = toolExecution.getContent().get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    public static final Observation webFact(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Observation(ObsKind.Fact, text, "web", null, null, null, null, null, null, 0, 0L, 0, 4088, null);
    }
}
