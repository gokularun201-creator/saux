package com.wangzan101.mika.mcp;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.settings.McpUsbSettings;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: McpRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpRuntime$startServer$h$3 extends FunctionReferenceImpl implements Function0<String> {
    McpRuntime$startServer$h$3(Object obj) {
        super(0, obj, McpUsbSettings.class, HelperHandoff.KEY_TOKEN, "token()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((McpUsbSettings) this.receiver).getToken();
    }
}
