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
/* synthetic */ class CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$18$1 extends FunctionReferenceImpl implements Function3<String, String, Continuation<? super CallActionResult>, Object>, SuspendFunction {
    CallSettingsScreenKt$CallSettingsWorkspace$16$1$12$2$18$1(Object obj) {
        super(3, obj, CallHistoryOpsKt.class, "saveFollowUpDraft", "saveFollowUpDraft(Lcom/wangzan101/mika/calls/CallRuntime;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(String str, String str2, Continuation<? super CallActionResult> continuation) {
        return CallHistoryOpsKt.saveFollowUpDraft((CallRuntime) this.receiver, str, str2, continuation);
    }
}
