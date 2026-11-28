package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallHistoryOpsKt;
import com.wangzan101.mika.calls.CallRuntime;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$19$1 extends FunctionReferenceImpl implements Function1<Continuation<? super CallActionResult>, Object>, SuspendFunction {
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$19$1(Object obj) {
        super(1, obj, CallHistoryOpsKt.class, "clearHistory", "clearHistory(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CallActionResult> continuation) {
        return CallHistoryOpsKt.clearHistory((CallRuntime) this.receiver, continuation);
    }
}
