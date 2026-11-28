package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$context$1", f = "DeskChatOps.kt", i = {0, 0}, l = {332}, m = "callTool", n = {"name", "arguments"}, s = {"L$0", "L$1"})
final class DeskChatOps$context$1$callTool$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeskChatOps.C12111 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeskChatOps$context$1$callTool$1(DeskChatOps.C12111 c12111, Continuation<? super DeskChatOps$context$1$callTool$1> continuation) {
        super(continuation);
        this.this$0 = c12111;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.callTool(null, null, this);
    }
}
