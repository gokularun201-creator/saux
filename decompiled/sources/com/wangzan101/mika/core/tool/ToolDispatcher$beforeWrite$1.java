package com.wangzan101.mika.core.tool;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {0, 0}, l = {444, 444}, m = "beforeWrite$core", n = {"tool", "outward"}, s = {"L$0", "Z$0"})
final class ToolDispatcher$beforeWrite$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ToolDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ToolDispatcher$beforeWrite$1(ToolDispatcher toolDispatcher, Continuation<? super ToolDispatcher$beforeWrite$1> continuation) {
        super(continuation);
        this.this$0 = toolDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.beforeWrite$core(null, false, this);
    }
}
