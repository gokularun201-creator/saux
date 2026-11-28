package com.wangzan101.mika.calls;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: CallAudioOpenGate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aT\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u001e\u0010\b\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0080@¢\u0006\u0002\u0010\u000b\"\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"awaitCallAudioOpen", ExifInterface.GPS_DIRECTION_TRUE, "", "isCurrent", "Lkotlin/Function0;", "", "nowMs", "", "attempt", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AUDIO_OPEN_WINDOW_MS", "AUDIO_OPEN_RETRY_MS", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallAudioOpenGateKt {
    private static final long AUDIO_OPEN_RETRY_MS = 50;
    private static final long AUDIO_OPEN_WINDOW_MS = 1500;

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallAudioOpenGateKt$awaitCallAudioOpen$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallAudioOpenGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallAudioOpenGateKt", f = "CallAudioOpenGate.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {25, 33}, m = "awaitCallAudioOpen", n = {"isCurrent", "nowMs", "attempt", "startedAt", "isCurrent", "nowMs", "attempt", "startedAt"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        long J$0;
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
            return CallAudioOpenGateKt.awaitCallAudioOpen(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0119  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00fe -> B:13:0x0044). Please report as a decompilation issue!!! */
    public static final <T> Object awaitCallAudioOpen(Function0<Boolean> function0, Function0<Long> function1, Function1<? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws CallMediaFailure {
        AnonymousClass1 anonymousClass1;
        Function0<Boolean> function3;
        Function1<? super Continuation<? super T>, ? extends Object> function4;
        long jLongValue;
        AnonymousClass1 anonymousClass2;
        Function0<Long> function5;
        Function0<Boolean> function6;
        Function0<Long> function7;
        long j;
        long jLongValue2;
        long jLongValue3;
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
        long j2 = 0;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            function3 = function0;
            function4 = function2;
            jLongValue = function1.invoke().longValue();
            anonymousClass2 = anonymousClass1;
            function5 = function1;
            JobKt.ensureActive(anonymousClass2.getContext());
            if (function3.invoke().booleanValue()) {
                throw new CallMediaFailure("通话状态或静音已变更，未接入电话音频");
            }
            jLongValue3 = function5.invoke().longValue() - jLongValue;
            if (j2 <= jLongValue3 || jLongValue3 >= 1500) {
                throw new CallMediaFailure("运营商通话音频未能及时就绪，已交还系统");
            }
            anonymousClass2.L$0 = function3;
            anonymousClass2.L$1 = function5;
            anonymousClass2.L$2 = function4;
            anonymousClass2.J$0 = jLongValue;
            anonymousClass2.label = i2;
            Object objInvoke = function4.invoke(anonymousClass2);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            function6 = function3;
            obj = objInvoke;
            function7 = function5;
            anonymousClass1 = anonymousClass2;
            j = jLongValue;
            JobKt.ensureActive(anonymousClass1.getContext());
            if (!function6.invoke().booleanValue()) {
                throw new CallMediaFailure("通话状态或静音已变更，未接入电话音频");
            }
            if (obj != null) {
                return obj;
            }
            jLongValue2 = function7.invoke().longValue() - j;
            if (j2 <= jLongValue2) {
            }
            throw new CallMediaFailure("运营商通话音频未能及时就绪，已交还系统");
        }
        if (i == 1) {
            j = anonymousClass1.J$0;
            function4 = (Function1) anonymousClass1.L$2;
            function7 = (Function0) anonymousClass1.L$1;
            function6 = (Function0) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            JobKt.ensureActive(anonymousClass1.getContext());
            if (!function6.invoke().booleanValue()) {
                throw new CallMediaFailure("通话状态或静音已变更，未接入电话音频");
            }
            if (obj != null) {
                return obj;
            }
            jLongValue2 = function7.invoke().longValue() - j;
            if (j2 <= jLongValue2 || jLongValue2 >= 1500) {
                throw new CallMediaFailure("运营商通话音频未能及时就绪，已交还系统");
            }
            long jMin = Math.min(50L, 1500 - jLongValue2);
            anonymousClass1.L$0 = function6;
            anonymousClass1.L$1 = function7;
            anonymousClass1.L$2 = function4;
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 2;
            if (DelayKt.delay(jMin, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            function4 = (Function1) anonymousClass1.L$2;
            function7 = (Function0) anonymousClass1.L$1;
            function6 = (Function0) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        long j3 = j;
        anonymousClass2 = anonymousClass1;
        function5 = function7;
        jLongValue = j3;
        function3 = function6;
        j2 = 0;
        i2 = 1;
        JobKt.ensureActive(anonymousClass2.getContext());
        if (function3.invoke().booleanValue()) {
            throw new CallMediaFailure("通话状态或静音已变更，未接入电话音频");
        }
        jLongValue3 = function5.invoke().longValue() - jLongValue;
        if (j2 <= jLongValue3) {
        }
        throw new CallMediaFailure("运营商通话音频未能及时就绪，已交还系统");
    }
}
