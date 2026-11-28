package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallControlOps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CallControlOpsKt$sendCallDtmf$result$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    final /* synthetic */ CallRuntime.Work $owner;
    final /* synthetic */ CallRuntime.Tracked $target;
    final /* synthetic */ CallRuntime $this_sendCallDtmf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallControlOpsKt$sendCallDtmf$result$1(CallRuntime callRuntime, CallRuntime.Tracked tracked, CallRuntime.Work work) {
        super(0, Intrinsics.Kotlin.class, "owned", "sendCallDtmf$owned(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/CallRuntime$Tracked;Lcom/wangzan101/mika/calls/CallRuntime$Work;)Z", 0);
        this.$this_sendCallDtmf = callRuntime;
        this.$target = tracked;
        this.$owner = work;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(CallControlOpsKt.sendCallDtmf$owned(this.$this_sendCallDtmf, this.$target, this.$owner));
    }
}
