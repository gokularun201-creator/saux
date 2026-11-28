package com.wangzan101.mika.settings;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: McpServerStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.McpServerStore", f = "McpServerStore.kt", i = {0}, l = {249}, m = "connectPreset-BWLJW6A", n = {"saved"}, s = {"L$0"})
final class McpServerStore$connectPreset$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ McpServerStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    McpServerStore$connectPreset$1(McpServerStore mcpServerStore, Continuation<? super McpServerStore$connectPreset$1> continuation) {
        super(continuation);
        this.this$0 = mcpServerStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM8338connectPresetBWLJW6A = this.this$0.m8338connectPresetBWLJW6A(null, null, null, this);
        return objM8338connectPresetBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM8338connectPresetBWLJW6A : Result.m9748boximpl(objM8338connectPresetBWLJW6A);
    }
}
