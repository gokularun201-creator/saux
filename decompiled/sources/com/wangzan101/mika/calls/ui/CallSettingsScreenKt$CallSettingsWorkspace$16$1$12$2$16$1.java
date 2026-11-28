package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallHistoryOpsKt;
import com.wangzan101.mika.calls.CallRuntime;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$16$1 extends FunctionReferenceImpl implements Function2<String, Continuation<? super CallActionResult>, Object>, SuspendFunction {
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$16$1(Object obj) {
        super(2, obj, CallHistoryOpsKt.class, "deleteHistory", "deleteHistory(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super CallActionResult> continuation) {
        return CallHistoryOpsKt.deleteHistory((CallRuntime) this.receiver, str, continuation);
    }
}
