package com.wangzan101.mika.calls.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.ui.CallSettingsScreenKt", f = "CallSettingsScreen.kt", i = {0, 0, 0}, l = {164}, m = "CallSettingsWorkspace$save", n = {"failureText", "settingsBusy$delegate", "feedback$delegate"}, s = {"L$0", "L$1", "L$2"})
final class CallSettingsScreenKt$CallSettingsWorkspace$save$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    CallSettingsScreenKt$CallSettingsWorkspace$save$1(Continuation<? super CallSettingsScreenKt$CallSettingsWorkspace$save$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CallSettingsScreenKt.CallSettingsWorkspace$save(null, null, null, null, null, this);
    }
}
