package com.wangzan101.mika.core.tool;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ToolDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.tool.ToolDispatcher", f = "ToolDispatcher.kt", i = {}, l = {443}, m = "beforeWrite$prepare", n = {}, s = {})
final class ToolDispatcher$beforeWrite$prepare$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    ToolDispatcher$beforeWrite$prepare$1(Continuation<? super ToolDispatcher$beforeWrite$prepare$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ToolDispatcher.beforeWrite$prepare(null, null, false, this);
    }
}
