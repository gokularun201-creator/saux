package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"phone", "Lcom/wangzan101/mika/core/cap/phone/PhoneCapability;", "Lcom/wangzan101/mika/core/tool/ToolContext;", "getPhone", "(Lcom/wangzan101/mika/core/tool/ToolContext;)Lcom/wangzan101/mika/core/cap/phone/PhoneCapability;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PhoneCapabilityKt {
    public static final PhoneCapability getPhone(ToolContext toolContext) {
        Intrinsics.checkNotNullParameter(toolContext, "<this>");
        Object obj = toolContext.get(PhoneCapability.INSTANCE.getKEY());
        Intrinsics.checkNotNull(obj);
        return (PhoneCapability) obj;
    }
}
