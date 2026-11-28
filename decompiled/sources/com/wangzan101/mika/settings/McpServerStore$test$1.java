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
@DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore", f = "McpServerStore.kt", i = {0, 0, 1}, l = {304, 311}, m = "test-0E7RQCE", n = {"config", VoiceVendors.F_WORKSPACE, "config"}, s = {"L$0", "L$1", "L$0"})
final class McpServerStore$test$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ McpServerStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerStore$test$1(McpServerStore mcpServerStore, Continuation<? super McpServerStore$test$1> continuation) {
        super(continuation);
        this.this$0 = mcpServerStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8341test0E7RQCE = this.this$0.m8341test0E7RQCE(null, null, this);
        return objM8341test0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8341test0E7RQCE : Result.m9748boximpl(objM8341test0E7RQCE);
    }
}
