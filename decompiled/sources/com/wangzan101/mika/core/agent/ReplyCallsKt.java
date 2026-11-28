package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplyCalls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"PROGRESS_CALL", "", "firstActionCall", "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "", "Lcom/wangzan101/mika/core/model/Part;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReplyCallsKt {
    private static final String PROGRESS_CALL = "task_progress";

    public static final Part.ToolCall firstActionCall(List<? extends Part> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Part.ToolCall) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!Intrinsics.areEqual(((Part.ToolCall) next).getName(), "task_progress")) {
                return (Part.ToolCall) next;
            }
        }
        next = null;
        return (Part.ToolCall) next;
    }
}
