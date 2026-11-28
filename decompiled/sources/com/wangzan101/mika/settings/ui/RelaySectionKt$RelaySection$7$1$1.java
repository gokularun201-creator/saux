package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.mcp.McpRuntime;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RelaySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.RelaySectionKt$RelaySection$7$1$1", f = "RelaySection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RelaySectionKt$RelaySection$7$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $on;
    final /* synthetic */ McpRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RelaySectionKt$RelaySection$7$1$1(McpRuntime mcpRuntime, boolean z, Continuation<? super RelaySectionKt$RelaySection$7$1$1> continuation) {
        super(1, continuation);
        this.$runtime = mcpRuntime;
        this.$on = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RelaySectionKt$RelaySection$7$1$1(this.$runtime, this.$on, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((RelaySectionKt$RelaySection$7$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$runtime.setRelayDeviceAccess(this.$on);
        return Unit.INSTANCE;
    }
}
