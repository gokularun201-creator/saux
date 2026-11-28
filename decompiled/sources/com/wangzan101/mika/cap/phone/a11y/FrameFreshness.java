package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameFreshness.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0012J%\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/FrameFreshness;", "", "<init>", "()V", "FRAME_WAIT_MS", "", "POLL_MS", "awaitNewFrame", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "frameAt", "since", "timeoutMs", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serve", "Lcom/wangzan101/mika/cap/phone/a11y/FrameFreshness$Serve;", "(Lkotlin/jvm/functions/Function0;Ljava/lang/Long;)Lcom/wangzan101/mika/cap/phone/a11y/FrameFreshness$Serve;", "Serve", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrameFreshness {
    public static final int $stable = 0;
    public static final long FRAME_WAIT_MS = 1500;
    public static final FrameFreshness INSTANCE = new FrameFreshness();
    public static final long POLL_MS = 60;

    /* JADX INFO: compiled from: FrameFreshness.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/FrameFreshness$Serve;", "", "<init>", "(Ljava/lang/String;I)V", "Fresh", "Guarded", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Serve {
        Fresh,
        Guarded;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Serve> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.FrameFreshness$awaitNewFrame$1, reason: invalid class name */
    /* JADX INFO: compiled from: FrameFreshness.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.FrameFreshness", f = "FrameFreshness.kt", i = {0, 0, 0, 0, 0}, l = {22}, m = "awaitNewFrame", n = {MainScreenWatch.KEY_NOW, "sleep", "frameAt", "since", "deadline"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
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
            return FrameFreshness.this.awaitNewFrame(null, null, null, 0L, 0L, this);
        }
    }

    private FrameFreshness() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object awaitNewFrame(Function0<Long> function0, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, Function0<Long> function1, long j, long j2, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Function0<Long> function3;
        Function0<Long> function4;
        long jLongValue;
        Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function5;
        long j3;
        Long lBoxLong;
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
            function3 = function0;
            function4 = function1;
            jLongValue = function0.invoke().longValue() + j2;
            function5 = function2;
            j3 = j;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = anonymousClass1.J$1;
            long j5 = anonymousClass1.J$0;
            function4 = (Function0) anonymousClass1.L$2;
            Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function6 = (Function2) anonymousClass1.L$1;
            Function0<Long> function7 = (Function0) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            function3 = function7;
            function5 = function6;
            jLongValue = j4;
            j3 = j5;
        }
        do {
            Long lInvoke = function4.invoke();
            if ((lInvoke != null ? lInvoke.longValue() : 0L) > j3) {
                return Boxing.boxBoolean(true);
            }
            if (function3.invoke().longValue() >= jLongValue) {
                return Boxing.boxBoolean(false);
            }
            lBoxLong = Boxing.boxLong(Math.min(60L, jLongValue - function3.invoke().longValue()));
            anonymousClass1.L$0 = function3;
            anonymousClass1.L$1 = function5;
            anonymousClass1.L$2 = function4;
            anonymousClass1.J$0 = j3;
            anonymousClass1.J$1 = jLongValue;
            anonymousClass1.label = 1;
        } while (function5.invoke(lBoxLong, anonymousClass1) != coroutine_suspended);
        return coroutine_suspended;
    }

    public final Serve serve(Function0<Long> frameAt, Long since) {
        Intrinsics.checkNotNullParameter(frameAt, "frameAt");
        if (since != null) {
            Long lInvoke = frameAt.invoke();
            if ((lInvoke != null ? lInvoke.longValue() : 0L) <= since.longValue()) {
                return Serve.Guarded;
            }
        }
        return Serve.Fresh;
    }
}
