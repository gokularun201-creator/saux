package com.wangzan101.mika.mcp;

import com.wangzan101.mika.core.remote.RelayClient;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: McpRuntime.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class McpRuntime$relayNetwork$1 extends FunctionReferenceImpl implements Function0<Unit> {
    McpRuntime$relayNetwork$1(Object obj) {
        super(0, obj, RelayClient.class, "networkChanged", "networkChanged()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((RelayClient) this.receiver).networkChanged();
    }
}
