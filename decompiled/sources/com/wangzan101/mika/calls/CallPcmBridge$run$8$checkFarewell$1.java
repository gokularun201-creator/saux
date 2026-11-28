package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$checkFarewell$1", f = "CallPcmBridge.kt", i = {}, l = {57, 57}, m = "invokeSuspend", n = {}, s = {})
final class CallPcmBridge$run$8$checkFarewell$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<CallFarewellFence, Continuation<? super Boolean>, Object> $awaitFarewellDrain;
    final /* synthetic */ Function0<Boolean> $commitFarewell;
    final /* synthetic */ CallFarewellFence $fence;
    final /* synthetic */ CompletableDeferred<Unit> $finished;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CallPcmBridge$run$8$checkFarewell$1(Function2<? super CallFarewellFence, ? super Continuation<? super Boolean>, ? extends Object> function2, CallFarewellFence callFarewellFence, Function0<Boolean> function0, CompletableDeferred<Unit> completableDeferred, Continuation<? super CallPcmBridge$run$8$checkFarewell$1> continuation) {
        super(2, continuation);
        this.$awaitFarewellDrain = function2;
        this.$fence = callFarewellFence;
        this.$commitFarewell = function0;
        this.$finished = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallPcmBridge$run$8$checkFarewell$1(this.$awaitFarewellDrain, this.$fence, this.$commitFarewell, this.$finished, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CallPcmBridge$run$8$checkFarewell$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function2<CallFarewellFence, Continuation<? super Boolean>, Object> function2 = this.$awaitFarewellDrain;
            CallFarewellFence callFarewellFence = this.$fence;
            this.label = 1;
            obj = function2.invoke(callFarewellFence, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.$finished.complete(Unit.INSTANCE);
            }
            return Unit.INSTANCE;
        }
        if (((Boolean) obj).booleanValue()) {
            this.label = 2;
            obj = CallPcmBridgeKt.commitDrainedFarewell(this.$commitFarewell, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) obj).booleanValue()) {
                this.$finished.complete(Unit.INSTANCE);
            }
        }
        return Unit.INSTANCE;
    }
}
