package com.wangzan101.mika.calls;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: CallSessionStart.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aX\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0080@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"startCallSession", ExifInterface.GPS_DIRECTION_TRUE, "direction", "Lcom/wangzan101/mika/calls/CallDirection;", "connect", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "awaitCarrier", "", "(Lcom/wangzan101/mika/calls/CallDirection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallSessionStartKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallSessionStartKt$startCallSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallSessionStart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallSessionStartKt", f = "CallSessionStart.kt", i = {0, 2, 3}, l = {14, 16, 20, 22}, m = "startCallSession", n = {"connect", "awaitCarrier", "session"}, s = {"L$0", "L$0", "L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CallSessionStartKt.startCallSession(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <T> Object startCallSession(CallDirection callDirection, Function1<? super Continuation<? super T>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            JobKt.ensureActive(anonymousClass1.get$context());
            if (callDirection == CallDirection.OUTGOING) {
                anonymousClass1.L$0 = function1;
                anonymousClass1.label = 1;
                if (function2.invoke(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                JobKt.ensureActive(anonymousClass1.get$context());
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 2;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                JobKt.ensureActive(anonymousClass1.get$context());
                return objInvoke;
            }
            anonymousClass1.L$0 = function2;
            anonymousClass1.label = 3;
            objInvoke = function1.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            JobKt.ensureActive(anonymousClass1.get$context());
            anonymousClass1.L$0 = objInvoke;
            anonymousClass1.label = 4;
            if (function2.invoke(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objInvoke;
            JobKt.ensureActive(anonymousClass1.get$context());
            return obj;
        }
        if (i == 1) {
            function1 = (Function1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            JobKt.ensureActive(anonymousClass1.get$context());
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            objInvoke = function1.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    function2 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                    JobKt.ensureActive(anonymousClass1.get$context());
                    anonymousClass1.L$0 = objInvoke;
                    anonymousClass1.label = 4;
                    if (function2.invoke(anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objInvoke);
                }
                JobKt.ensureActive(anonymousClass1.get$context());
                return obj;
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        JobKt.ensureActive(anonymousClass1.get$context());
        return objInvoke;
    }
}
