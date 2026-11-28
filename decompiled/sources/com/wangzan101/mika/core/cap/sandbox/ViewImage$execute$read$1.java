package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SandboxGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools;", "ws", "", "<unused var>", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus$Ready;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.ViewImage$execute$read$1", f = "SandboxGroup.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
final class ViewImage$execute$read$1 extends SuspendLambda implements Function4<SandboxTools, String, SandboxStatus.Ready, Continuation<? super ToolExecution>, Object> {
    final /* synthetic */ Args $a;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewImage$execute$read$1(Args args, Continuation<? super ViewImage$execute$read$1> continuation) {
        super(4, continuation);
        this.$a = args;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(SandboxTools sandboxTools, String str, SandboxStatus.Ready ready, Continuation<? super ToolExecution> continuation) {
        ViewImage$execute$read$1 viewImage$execute$read$1 = new ViewImage$execute$read$1(this.$a, continuation);
        viewImage$execute$read$1.L$0 = sandboxTools;
        viewImage$execute$read$1.L$1 = str;
        return viewImage$execute$read$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.ViewImage$execute$read$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxGroup.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.ViewImage$execute$read$1$1", f = "SandboxGroup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ SandboxTools $$this$run;
        final /* synthetic */ Args $a;
        final /* synthetic */ String $ws;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SandboxTools sandboxTools, Args args, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$run = sandboxTools;
            this.$a = args;
            this.$ws = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$$this$run, this.$a, this.$ws, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$$this$run.readImage$core(this.$a, this.$ws);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SandboxTools sandboxTools = (SandboxTools) this.L$0;
            String str = (String) this.L$1;
            this.L$0 = null;
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(sandboxTools, this.$a, str, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
