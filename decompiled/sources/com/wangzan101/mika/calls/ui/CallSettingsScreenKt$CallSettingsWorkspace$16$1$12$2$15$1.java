package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallHistoryOpsKt;
import com.wangzan101.mika.calls.CallRuntime;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$15$1 extends FunctionReferenceImpl implements Function3<String, Boolean, Continuation<? super CallActionResult>, Object>, SuspendFunction {
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$15$1(Object obj) {
        super(3, obj, CallHistoryOpsKt.class, "setHistoryHandled", "setHistoryHandled(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(String str, Boolean bool, Continuation<? super CallActionResult> continuation) {
        return invoke(str, bool.booleanValue(), continuation);
    }

    public final Object invoke(String str, boolean z, Continuation<? super CallActionResult> continuation) {
        return CallHistoryOpsKt.setHistoryHandled((CallRuntime) this.receiver, str, z, continuation);
    }
}
