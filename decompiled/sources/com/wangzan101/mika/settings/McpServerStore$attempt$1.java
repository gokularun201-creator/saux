package com.wangzan101.mika.settings;

import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore", f = "McpServerStore.kt", i = {0, 0, 0, 1, 1}, l = {399, 399}, m = "attempt-BWLJW6A", n = {"config", "resultStore", VoiceVendors.F_WORKSPACE, "config", "resultStore"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
final class McpServerStore$attempt$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ McpServerStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerStore$attempt$1(McpServerStore mcpServerStore, Continuation<? super McpServerStore$attempt$1> continuation) {
        super(continuation);
        this.this$0 = mcpServerStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8332attemptBWLJW6A = this.this$0.m8332attemptBWLJW6A(null, null, null, this);
        return objM8332attemptBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8332attemptBWLJW6A : Result.m9748boximpl(objM8332attemptBWLJW6A);
    }
}
