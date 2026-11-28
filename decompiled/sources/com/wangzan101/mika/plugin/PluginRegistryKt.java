package com.wangzan101.mika.plugin;

import com.wangzan101.mika.core.tool.Risk;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginRegistry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0002¨\u0006\u0003"}, d2 = {"toRisk", "Lcom/wangzan101/mika/core/tool/Risk;", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PluginRegistryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Risk toRisk(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (Intrinsics.areEqual(lowerCase, "write")) {
            return Risk.Write;
        }
        return Intrinsics.areEqual(lowerCase, "external") ? Risk.External : Risk.Read;
    }
}
