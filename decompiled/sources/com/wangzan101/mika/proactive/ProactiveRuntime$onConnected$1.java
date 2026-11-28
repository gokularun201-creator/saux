package com.wangzan101.mika.proactive;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveRuntime$onConnected$1", f = "ProactiveRuntime.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveRuntime$onConnected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NoticeListenerService $s;
    int label;
    final /* synthetic */ ProactiveRuntime this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveRuntime$onConnected$1(ProactiveRuntime proactiveRuntime, NoticeListenerService noticeListenerService, Continuation<? super ProactiveRuntime$onConnected$1> continuation) {
        super(2, continuation);
        this.this$0 = proactiveRuntime;
        this.$s = noticeListenerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProactiveRuntime$onConnected$1(this.this$0, this.$s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProactiveRuntime$onConnected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.service = this.$s;
        this.this$0.connected.setValue(Boxing.boxBoolean(true));
        if (this.this$0.watching == null) {
            this.this$0.unbind();
            return Unit.INSTANCE;
        }
        ProactiveRuntime proactiveRuntime = this.this$0;
        proactiveRuntime.run(proactiveRuntime.policy.connected(this.this$0.readLocked(), System.currentTimeMillis()));
        return Unit.INSTANCE;
    }
}
