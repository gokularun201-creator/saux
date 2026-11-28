package com.wangzan101.mika.selfcheck;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: BackPresses.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jx\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/selfcheck/BackPresses;", "", "<init>", "()V", "until", "", "tries", "", "maxPresses", "keyboardUp", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "press", "", "left", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackPresses {
    public static final int $stable = 0;
    public static final BackPresses INSTANCE = new BackPresses();

    /* JADX INFO: renamed from: com.wangzan101.mika.selfcheck.BackPresses$until$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackPresses.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.selfcheck.BackPresses", f = "BackPresses.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {18, 19, 21}, m = "until", n = {"keyboardUp", "press", "left", "tries", "maxPresses", "counted", "presses", "keyboardUp", "press", "left", "tries", "maxPresses", "counted", "presses", "keyboard", "keyboardUp", "press", "left", "tries", "maxPresses", "counted", "presses", "keyboard"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "Z$0", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackPresses.this.until(0, 0, null, null, null, this);
        }
    }

    private BackPresses() {
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:32:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x010c -> B:14:0x004a). Please report as a decompilation issue!!! */
    public final Object until(int i, int i2, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Function1<? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        int i3;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function4;
        Function1<? super Continuation<? super Unit>, ? extends Object> function5;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function6;
        AnonymousClass1 anonymousClass2;
        int i4;
        int i5;
        int i6;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function7;
        Function1<? super Continuation<? super Unit>, ? extends Object> function8;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function9;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        boolean zBooleanValue;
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
        int i13 = anonymousClass1.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            i3 = i;
            function4 = function1;
            function5 = function2;
            function6 = function3;
            anonymousClass2 = anonymousClass1;
            i4 = 0;
            i5 = 0;
            i6 = i2;
            if (i4 >= i3 && i5 < i6) {
                anonymousClass2.L$0 = function4;
                anonymousClass2.L$1 = function5;
                anonymousClass2.L$2 = function6;
                anonymousClass2.I$0 = i3;
                anonymousClass2.I$1 = i6;
                anonymousClass2.I$2 = i4;
                anonymousClass2.I$3 = i5;
                anonymousClass2.label = 1;
                Object objInvoke2 = function4.invoke(anonymousClass2);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function7 = function4;
                int i14 = i4;
                i7 = i3;
                objInvoke = objInvoke2;
                function8 = function5;
                i12 = i14;
                AnonymousClass1 anonymousClass3 = anonymousClass2;
                i8 = i6;
                anonymousClass1 = anonymousClass3;
                zBooleanValue = ((Boolean) objInvoke).booleanValue();
                anonymousClass1.L$0 = function7;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = function6;
                anonymousClass1.I$0 = i7;
                anonymousClass1.I$1 = i8;
                anonymousClass1.I$2 = i12;
                anonymousClass1.I$3 = i5;
                anonymousClass1.Z$0 = zBooleanValue;
                anonymousClass1.label = 2;
                if (function8.invoke(anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBooleanValue;
                Function1<? super Continuation<? super Boolean>, ? extends Object> function10 = function6;
                i9 = i12;
                i10 = i5;
                function9 = function10;
                i11 = i10 + 1;
                anonymousClass1.L$0 = function7;
                anonymousClass1.L$1 = function8;
                anonymousClass1.L$2 = function9;
                anonymousClass1.I$0 = i7;
                anonymousClass1.I$1 = i8;
                anonymousClass1.I$2 = i9;
                anonymousClass1.I$3 = i11;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 3;
                objInvoke = function9.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Boxing.boxBoolean(false);
            }
        } else if (i13 == 1) {
            int i15 = anonymousClass1.I$3;
            i12 = anonymousClass1.I$2;
            int i16 = anonymousClass1.I$1;
            int i17 = anonymousClass1.I$0;
            Function1<? super Continuation<? super Boolean>, ? extends Object> function11 = (Function1) anonymousClass1.L$2;
            Function1<? super Continuation<? super Unit>, ? extends Object> function12 = (Function1) anonymousClass1.L$1;
            Function1<? super Continuation<? super Boolean>, ? extends Object> function13 = (Function1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            function7 = function13;
            function8 = function12;
            i5 = i15;
            i8 = i16;
            function6 = function11;
            i7 = i17;
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
            anonymousClass1.L$0 = function7;
            anonymousClass1.L$1 = function8;
            anonymousClass1.L$2 = function6;
            anonymousClass1.I$0 = i7;
            anonymousClass1.I$1 = i8;
            anonymousClass1.I$2 = i12;
            anonymousClass1.I$3 = i5;
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.label = 2;
            if (function8.invoke(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = zBooleanValue;
            Function1<? super Continuation<? super Boolean>, ? extends Object> function14 = function6;
            i9 = i12;
            i10 = i5;
            function9 = function14;
            i11 = i10 + 1;
            anonymousClass1.L$0 = function7;
            anonymousClass1.L$1 = function8;
            anonymousClass1.L$2 = function9;
            anonymousClass1.I$0 = i7;
            anonymousClass1.I$1 = i8;
            anonymousClass1.I$2 = i9;
            anonymousClass1.I$3 = i11;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 3;
            objInvoke = function9.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i13 == 2) {
            z = anonymousClass1.Z$0;
            i10 = anonymousClass1.I$3;
            i9 = anonymousClass1.I$2;
            i8 = anonymousClass1.I$1;
            i7 = anonymousClass1.I$0;
            function9 = (Function1) anonymousClass1.L$2;
            function8 = (Function1) anonymousClass1.L$1;
            function7 = (Function1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            i11 = i10 + 1;
            anonymousClass1.L$0 = function7;
            anonymousClass1.L$1 = function8;
            anonymousClass1.L$2 = function9;
            anonymousClass1.I$0 = i7;
            anonymousClass1.I$1 = i8;
            anonymousClass1.I$2 = i9;
            anonymousClass1.I$3 = i11;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 3;
            objInvoke = function9.invoke(anonymousClass1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            i11 = anonymousClass1.I$3;
            i9 = anonymousClass1.I$2;
            i8 = anonymousClass1.I$1;
            i7 = anonymousClass1.I$0;
            function9 = (Function1) anonymousClass1.L$2;
            function8 = (Function1) anonymousClass1.L$1;
            function7 = (Function1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        int i18 = i8;
        anonymousClass2 = anonymousClass1;
        i6 = i18;
        Function1<? super Continuation<? super Unit>, ? extends Object> function15 = function8;
        int i19 = i11;
        function5 = function15;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function16 = function9;
        int i20 = i9;
        function6 = function16;
        if (((Boolean) objInvoke).booleanValue()) {
            return Boxing.boxBoolean(true);
        }
        if (z) {
            i3 = i7;
            i4 = i20;
            i5 = i19;
            function4 = function7;
        } else {
            int i21 = i20 + 1;
            i5 = i19;
            function4 = function7;
            int i22 = i7;
            i4 = i21;
            i3 = i22;
        }
        if (i4 >= i3) {
        }
        return Boxing.boxBoolean(false);
    }
}
