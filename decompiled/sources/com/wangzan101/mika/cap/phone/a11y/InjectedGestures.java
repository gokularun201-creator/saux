package com.wangzan101.mika.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: InjectedGestures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003H\u0086@¢\u0006\u0002\u0010\u0011R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/InjectedGestures;", "", "isolate", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "depth", "", "isolated", "getIsolated", "()Z", "passThrough", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InjectedGestures {
    public static final int $stable = 8;
    private int depth;
    private final Function1<Boolean, Unit> isolate;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$1, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.InjectedGestures", f = "InjectedGestures.kt", i = {0, 0, 1, 3}, l = {16, 22, 29, 29}, m = "passThrough", n = {"block", "entered", "entered", "failure"}, s = {"L$0", "L$1", "L$0", "L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InjectedGestures.this.passThrough(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InjectedGestures(Function1<? super Boolean, Unit> isolate) {
        Intrinsics.checkNotNullParameter(isolate, "isolate");
        this.isolate = isolate;
    }

    public final boolean getIsolated() {
        return this.depth > 0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v13, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.Object, kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r9v1 */
    public final <T> Object passThrough(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? booleanRef;
        Throwable th;
        Object obj;
        Throwable th2;
        ?? r11;
        CoroutineContext coroutineContextPlus;
        AnonymousClass4 anonymousClass4;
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
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            booleanRef = new Ref.BooleanRef();
            try {
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(booleanRef, null);
                anonymousClass1.L$0 = function1;
                anonymousClass1.L$1 = booleanRef;
                anonymousClass1.label = 1;
                booleanRef = booleanRef;
                if (BuildersKt.withContext(immediate, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            try {
                if (i == 1) {
                    Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) anonymousClass1.L$1;
                    Function1<? super Continuation<? super T>, ? extends Object> function2 = (Function1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    booleanRef = booleanRef2;
                    function1 = function2;
                } else if (i == 2) {
                    Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    r11 = booleanRef3;
                    if (r11.element) {
                        return obj2;
                    }
                    coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                    anonymousClass4 = new AnonymousClass4(null);
                    anonymousClass1.L$0 = obj2;
                    anonymousClass1.label = 3;
                    if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = obj2;
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th2 = (Throwable) anonymousClass1.L$1;
                        th = (Throwable) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                        } catch (Throwable th4) {
                            th = th4;
                            if (th != null) {
                                throw th;
                            }
                            if (th != th) {
                                ExceptionsKt.addSuppressed(th, th);
                            }
                        }
                        throw th2;
                    }
                    obj = anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                return obj;
            } catch (Throwable th5) {
                booleanRef = function1;
                th = th5;
                try {
                    throw th;
                } catch (Throwable th6) {
                    if (booleanRef.element) {
                        try {
                            CoroutineContext coroutineContextPlus2 = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
                            AnonymousClass4 anonymousClass5 = new AnonymousClass4(null);
                            anonymousClass1.L$0 = th;
                            anonymousClass1.L$1 = th6;
                            anonymousClass1.label = 4;
                            if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            th2 = th6;
                        } catch (Throwable th7) {
                            th = th7;
                            th2 = th6;
                            if (th != null) {
                                throw th;
                            }
                            if (th != th) {
                                ExceptionsKt.addSuppressed(th, th);
                            }
                        }
                    } else {
                        throw th6;
                    }
                }
            }
        }
        NonCancellable nonCancellable = NonCancellable.INSTANCE;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(function1, null);
        anonymousClass1.L$0 = booleanRef;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        Object objWithContext = BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        ?? r9 = booleanRef;
        obj2 = objWithContext;
        r11 = r9;
        if (r11.element) {
            return obj2;
        }
        coroutineContextPlus = NonCancellable.INSTANCE.plus(Dispatchers.getMain().getImmediate());
        anonymousClass4 = new AnonymousClass4(null);
        anonymousClass1.L$0 = obj2;
        anonymousClass1.label = 3;
        if (BuildersKt.withContext(coroutineContextPlus, anonymousClass4, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        obj = obj2;
        return obj;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$2, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$2", f = "InjectedGestures.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $entered;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.BooleanRef booleanRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$entered = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InjectedGestures.this.new AnonymousClass2(this.$entered, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InjectedGestures.this.depth++;
                this.$entered.element = true;
                if (InjectedGestures.this.depth == 1) {
                    InjectedGestures.this.isolate.invoke(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$3, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$3", f = "InjectedGestures.kt", i = {}, l = {22}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$4, reason: invalid class name */
    /* JADX INFO: compiled from: InjectedGestures.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.InjectedGestures$passThrough$4", f = "InjectedGestures.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InjectedGestures.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InjectedGestures injectedGestures = InjectedGestures.this;
            injectedGestures.depth = RangesKt.coerceAtLeast(injectedGestures.depth - 1, 0);
            if (InjectedGestures.this.depth == 0) {
                InjectedGestures.this.isolate.invoke(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }
}
