package com.wangzan101.mika.core.tool;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"MAX_QUIET_MEMORY_REFUSALS", "", "capField", "", "s", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolContextKt {
    public static final int MAX_QUIET_MEMORY_REFUSALS = 12;

    public static final String capField(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String string = StringsKt.trim((CharSequence) s).toString();
        if (string.length() <= 200) {
            return string;
        }
        return StringsKt.take(string, 199) + "…";
    }
}
