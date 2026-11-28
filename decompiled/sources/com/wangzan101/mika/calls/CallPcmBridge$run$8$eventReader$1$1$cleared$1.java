package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: CallPcmBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.calls.CallPcmBridge$run$8$eventReader$1$1$cleared$1", f = "CallPcmBridge.kt", i = {0, 1}, l = {359, 132}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
final class CallPcmBridge$run$8$eventReader$1$1$cleared$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Mutex $writerLock;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CallPcmBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CallPcmBridge$run$8$eventReader$1$1$cleared$1(Mutex mutex, CallPcmBridge callPcmBridge, Continuation<? super CallPcmBridge$run$8$eventReader$1$1$cleared$1> continuation) {
        super(2, continuation);
        this.$writerLock = mutex;
        this.this$0 = callPcmBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CallPcmBridge$run$8$eventReader$1$1$cleared$1(this.$writerLock, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CallPcmBridge$run$8$eventReader$1$1$cleared$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        CallPcmBridge callPcmBridge;
        Throwable th;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.$writerLock;
                callPcmBridge = this.this$0;
                this.L$0 = mutex;
                this.L$1 = callPcmBridge;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Boolean boolBoxBoolean = Boxing.boxBoolean(((Boolean) obj).booleanValue());
                        mutex2.unlock(null);
                        return boolBoxBoolean;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                callPcmBridge = (CallPcmBridge) this.L$1;
                Mutex mutex3 = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
            }
            Function1 function1 = callPcmBridge.interruptPlayback;
            this.L$0 = mutex;
            this.L$1 = null;
            this.label = 2;
            Object objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex4 = mutex;
            obj = objInvoke;
            mutex2 = mutex4;
            Boolean boolBoxBoolean2 = Boxing.boxBoolean(((Boolean) obj).booleanValue());
            mutex2.unlock(null);
            return boolBoxBoolean2;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
    }
}
