package com.wangzan101.mika.mcp.ui;

import com.wangzan101.mika.settings.McpSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: McpScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpScreenKt$McpScreen$7$1$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    McpScreenKt$McpScreen$7$1$2$1$1(Object obj) {
        super(1, obj, McpSettings.class, "setHistoryEnabled", "setHistoryEnabled(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((McpSettings) this.receiver).setHistoryEnabled(z);
    }
}
