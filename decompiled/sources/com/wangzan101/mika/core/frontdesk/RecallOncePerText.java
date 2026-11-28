package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: DeskBackground.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B-\u0012$\u0010\u0002\u001a \b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0002\u0010\u000fR.\u0010\u0002\u001a \b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/RecallOncePerText;", "", "memory", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "text", "result", "get", "userText", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class RecallOncePerText {
    private final Mutex lock;
    private final Function2<String, Continuation<? super String>, Object> memory;
    private String result;
    private String text;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.frontdesk.RecallOncePerText$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskBackground.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.frontdesk.RecallOncePerText", f = "DeskBackground.kt", i = {0, 0, 1, 1}, l = {75, 55}, m = "get", n = {"userText", "$this$withLock_u24default$iv", "userText", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecallOncePerText.this.get(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecallOncePerText(Function2<? super String, ? super Continuation<? super String>, ? extends Object> memory) {
        Intrinsics.checkNotNullParameter(memory, "memory");
        this.memory = memory;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object get(String str, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
        String str2;
        RecallOncePerText recallOncePerText;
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
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.lock;
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    recallOncePerText = (RecallOncePerText) anonymousClass1.L$2;
                    mutex2 = (Mutex) anonymousClass1.L$1;
                    str2 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        recallOncePerText.result = (String) obj;
                        this.text = str2;
                        String str3 = this.result;
                        mutex2.unlock(null);
                        return str3;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) anonymousClass1.L$1;
                String str4 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                str = str4;
            }
            if (Intrinsics.areEqual(this.text, str)) {
                mutex2 = mutex;
            } else {
                Function2<String, Continuation<? super String>, Object> function2 = this.memory;
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = mutex;
                anonymousClass1.L$2 = this;
                anonymousClass1.label = 2;
                Object objRecall = DeskBackgroundKt.recall(function2, str, anonymousClass1);
                if (objRecall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                obj = objRecall;
                str2 = str;
                recallOncePerText = this;
                recallOncePerText.result = (String) obj;
                this.text = str2;
            }
            String str5 = this.result;
            mutex2.unlock(null);
            return str5;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }
}
