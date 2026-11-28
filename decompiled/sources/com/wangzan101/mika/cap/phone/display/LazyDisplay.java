package com.wangzan101.mika.cap.phone.display;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LazyDisplay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\"\b\u0002\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b\u0018\u00010\u0007\u0012\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u001a\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010\u001bR(\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/cap/phone/display/LazyDisplay;", ExifInterface.GPS_DIRECTION_TRUE, "", "width", "", "height", "sizeOf", "Lkotlin/Function1;", "Lkotlin/Pair;", "create", "Lkotlin/coroutines/Continuation;", "<init>", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "initialWidth", "initialHeight", "getWidth", "()I", "getHeight", "lock", "Lkotlinx/coroutines/sync/Mutex;", "made", "Ljava/lang/Object;", "current", "getCurrent", "()Ljava/lang/Object;", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyDisplay<T> {
    public static final int $stable = 8;
    private final Function1<Continuation<? super T>, Object> create;
    private final int initialHeight;
    private final int initialWidth;
    private final Mutex lock;
    private volatile T made;
    private final Function1<T, Pair<Integer, Integer>> sizeOf;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.display.LazyDisplay$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: LazyDisplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.display.LazyDisplay", f = "LazyDisplay.kt", i = {0, 1}, l = {33, 23}, m = "get", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ LazyDisplay<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LazyDisplay<T> lazyDisplay, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = lazyDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.get(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LazyDisplay(int i, int i2, Function1<? super T, Pair<Integer, Integer>> function1, Function1<? super Continuation<? super T>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.sizeOf = function1;
        this.create = create;
        this.initialWidth = i;
        this.initialHeight = i2;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ LazyDisplay(int i, int i2, Function1 function1, Function1 function2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : function1, function2);
    }

    public final int getWidth() {
        Pair<Integer, Integer> pairInvoke;
        T t = this.made;
        if (t != null) {
            Function1<T, Pair<Integer, Integer>> function1 = this.sizeOf;
            Integer first = (function1 == null || (pairInvoke = function1.invoke(t)) == null) ? null : pairInvoke.getFirst();
            if (first != null) {
                return first.intValue();
            }
        }
        return this.initialWidth;
    }

    public final int getHeight() {
        Pair<Integer, Integer> pairInvoke;
        T t = this.made;
        if (t != null) {
            Function1<T, Pair<Integer, Integer>> function1 = this.sizeOf;
            Integer second = (function1 == null || (pairInvoke = function1.invoke(t)) == null) ? null : pairInvoke.getSecond();
            if (second != null) {
                return second.intValue();
            }
        }
        return this.initialHeight;
    }

    public final T getCurrent() {
        return this.made;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        T t = (T) anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(t);
                t = this.made;
                if (t == null) {
                    mutex = this.lock;
                    anonymousClass1.L$0 = mutex;
                    anonymousClass1.label = 1;
                    if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return t;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(t);
                    this.made = t;
                    mutex2.unlock(null);
                    return t;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(t);
            mutex = mutex3;
            T t2 = this.made;
            if (t2 == null) {
                Function1<Continuation<? super T>, Object> function1 = this.create;
                anonymousClass1.L$0 = mutex;
                anonymousClass1.label = 2;
                Object objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                t = (T) objInvoke;
                this.made = t;
            } else {
                mutex2 = mutex;
                t = t2;
            }
            mutex2.unlock(null);
            return t;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
