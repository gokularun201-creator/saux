package com.wangzan101.mika.core.run;

import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: ResourceScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u00020\u00110\u00102\u001c\u0010\u0012\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/run/ResourceScope;", "", "<init>", "()V", "lock", "entries", "Ljava/util/ArrayList;", "Lcom/wangzan101/mika/core/run/ResourceScope$Entry;", "Lkotlin/collections/ArrayList;", AppsAfterTask.KEY_CLOSED, "", "acquire", ExifInterface.GPS_DIRECTION_TRUE, "context", "Lkotlin/coroutines/CoroutineContext;", "release", "Lkotlin/Function1;", "", "create", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Entry", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResourceScope {
    private boolean closed;
    private final Object lock = new Object();
    private final ArrayList<Entry> entries = new ArrayList<>();

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ResourceScope$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ResourceScope", f = "ResourceScope.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = AppAfterTask.CLOSE, n = {"failure"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return ResourceScope.this.close(this);
        }
    }

    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/run/ResourceScope$Entry;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "release", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)V", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getRelease", "()Lkotlin/jvm/functions/Function0;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final CoroutineContext context;
        private final Function0<Unit> release;

        public Entry(CoroutineContext context, Function0<Unit> release) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(release, "release");
            this.context = context;
            this.release = release;
        }

        public final CoroutineContext getContext() {
            return this.context;
        }

        public final Function0<Unit> getRelease() {
            return this.release;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ResourceScope$acquire$2, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ResourceScope$acquire$2", f = "ResourceScope.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ Function1<Continuation<? super T>, Object> $create;
        final /* synthetic */ Function1<T, Unit> $release;
        int label;
        final /* synthetic */ ResourceScope this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super Continuation<? super T>, ? extends Object> function1, ResourceScope resourceScope, Function1<? super T, Unit> function2, CoroutineContext coroutineContext, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$create = function1;
            this.this$0 = resourceScope;
            this.$release = function2;
            this.$context = coroutineContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$create, this.this$0, this.$release, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(final Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$create;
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
            Object obj2 = this.this$0.lock;
            ResourceScope resourceScope = this.this$0;
            CoroutineContext coroutineContext = this.$context;
            final Function1<T, Unit> function2 = this.$release;
            synchronized (obj2) {
                if (!resourceScope.closed) {
                    resourceScope.entries.add(new Entry(coroutineContext, new Function0() { // from class: com.wangzan101.mika.core.run.ResourceScope$acquire$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ResourceScope.AnonymousClass2.invokeSuspend$lambda$1$lambda$0(function2, obj);
                        }
                    }));
                }
                z = resourceScope.closed;
            }
            if (!z) {
                return obj;
            }
            this.$release.invoke((T) obj);
            throw new IllegalStateException("resource scope already closed");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(Function1 function1, Object obj) {
            function1.invoke(obj);
            return Unit.INSTANCE;
        }
    }

    public final <T> Object acquire(CoroutineContext coroutineContext, Function1<? super T, Unit> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return BuildersKt.withContext(coroutineContext, new AnonymousClass2(function2, this, function1, coroutineContext, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [T, java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0096 -> B:23:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x009a -> B:23:0x0063). Please report as a decompilation issue!!! */
    public final Object close(Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        List list;
        Ref.ObjectRef objectRef;
        Iterator it;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            synchronized (this.lock) {
                this.closed = true;
                list = CollectionsKt.toList(CollectionsKt.asReversedMutable(this.entries));
                this.entries.clear();
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            Iterator it2 = list.iterator();
            objectRef = objectRef2;
            it = it2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) anonymousClass1.L$1;
            objectRef = (Ref.ObjectRef) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th) {
                Throwable th2 = (Throwable) objectRef.element;
                if (th2 != null) {
                    ExceptionsKt.addSuppressed(th2, th);
                } else {
                    objectRef.element = th;
                }
            }
        }
        while (it.hasNext()) {
            Entry entry = (Entry) it.next();
            CoroutineContext coroutineContextPlus = entry.getContext().plus(NonCancellable.INSTANCE);
            C14332 c14332 = new C14332(entry, null);
            anonymousClass1.L$0 = objectRef;
            anonymousClass1.L$1 = it;
            anonymousClass1.label = 1;
            if (BuildersKt.withContext(coroutineContextPlus, c14332, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Throwable th3 = (Throwable) objectRef.element;
        if (th3 != null) {
            throw th3;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ResourceScope$close$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ResourceScope.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ResourceScope$close$2", f = "ResourceScope.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $e;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14332(Entry entry, Continuation<? super C14332> continuation) {
            super(2, continuation);
            this.$e = entry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14332(this.$e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$e.getRelease().invoke();
            return Unit.INSTANCE;
        }
    }
}
