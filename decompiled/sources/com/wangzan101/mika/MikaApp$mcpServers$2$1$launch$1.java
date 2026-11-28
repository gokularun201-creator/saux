package com.wangzan101.mika;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$mcpServers$2$1", f = "MikaApp.kt", i = {}, l = {169}, m = "launch", n = {}, s = {})
final class MikaApp$mcpServers$2$1$launch$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MikaApp$mcpServers$2$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$mcpServers$2$1$launch$1(MikaApp$mcpServers$2$1 mikaApp$mcpServers$2$1, Continuation<? super MikaApp$mcpServers$2$1$launch$1> continuation) {
        super(continuation);
        this.this$0 = mikaApp$mcpServers$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.launch(null, null, null, this);
    }
}
