package com.wangzan101.mika.mcp.ui;

import com.wangzan101.mika.mcp.McpRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: McpScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpScreenKt$McpScreen$4$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    McpScreenKt$McpScreen$4$1(Object obj) {
        super(1, obj, McpRuntime.class, "setPort", "setPort(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((McpRuntime) this.receiver).setPort(i);
    }
}
