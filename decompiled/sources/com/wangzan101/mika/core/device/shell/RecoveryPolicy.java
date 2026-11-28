package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RecoveryPolicy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002Jp\u0010\u0014\u001a\u00020\u00152\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162$\b\u0002\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0086@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/RecoveryPolicy;", "", "<init>", "()V", "MAX_ATTEMPTS", "", "BASE_DELAY_MS", "", "MAX_DELAY_MS", "backoffMs", "attempt", "decide", "Lcom/wangzan101/mika/core/device/shell/RecoveryDecision;", "inputs", "Lcom/wangzan101/mika/core/device/shell/RecoveryInputs;", "attempts", "needsUser", "", "f", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellFailure;", "recover", "Lcom/wangzan101/mika/core/device/shell/RecoveryOutcome;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "sleep", "Lkotlin/Function2;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoveryPolicy {
    public static final long BASE_DELAY_MS = 2000;
    public static final RecoveryPolicy INSTANCE = new RecoveryPolicy();
    public static final int MAX_ATTEMPTS = 5;
    public static final long MAX_DELAY_MS = 30000;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPolicy$recover$1, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPolicy", f = "RecoveryPolicy.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {74, 77, 78, 78}, m = "recover", n = {"inputs", "attempt", "sleep", "attempts", "inputs", "attempt", "sleep", "attempts", "inputs", "attempt", "sleep", "attempts", "inputs", "attempt", "sleep", "attempts"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryPolicy.this.recover(null, null, null, this);
        }
    }

    private RecoveryPolicy() {
    }

    public final long backoffMs(int attempt) {
        if (attempt <= 0) {
            return 0L;
        }
        return RangesKt.coerceAtMost(2000 << RangesKt.coerceAtMost(attempt - 1, 20), 30000L);
    }

    public final RecoveryDecision decide(RecoveryInputs inputs, int attempts) {
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        BuiltinShellStatus status = inputs.getStatus();
        if (Intrinsics.areEqual(status, BuiltinShellStatus.Running.INSTANCE)) {
            return RecoveryDecision.Healthy.INSTANCE;
        }
        if (!inputs.getPaired() || Intrinsics.areEqual(status, BuiltinShellStatus.NotPaired.INSTANCE)) {
            return new RecoveryDecision.Stop(StopReason.NotPaired);
        }
        if (Intrinsics.areEqual((Object) inputs.getWirelessDebugging(), (Object) false)) {
            return new RecoveryDecision.Stop(StopReason.WirelessDebuggingOff);
        }
        if ((status instanceof BuiltinShellStatus.Failed) && needsUser(((BuiltinShellStatus.Failed) status).getReason())) {
            return new RecoveryDecision.Stop(StopReason.NeedsUser);
        }
        if (attempts >= 5) {
            return new RecoveryDecision.Stop(StopReason.OutOfAttempts);
        }
        return Intrinsics.areEqual(status, BuiltinShellStatus.Connecting.INSTANCE) ? new RecoveryDecision.Wait(RangesKt.coerceAtLeast(backoffMs(attempts), 2000L)) : new RecoveryDecision.Try(backoffMs(attempts));
    }

    private final boolean needsUser(BuiltinShellFailure f) {
        return f.getDefaultFix() != BuiltinShellFix.Retry;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:38:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0106  */
    /* JADX WARN: Code duplicated, block: B:41:0x0110  */
    /* JADX WARN: Code duplicated, block: B:43:0x0114  */
    /* JADX WARN: Code duplicated, block: B:45:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0131  */
    /* JADX WARN: Code duplicated, block: B:49:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0142 -> B:15:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object recover(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.shell.RecoveryInputs>, ? extends java.lang.Object> r19, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r20, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r21, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.shell.RecoveryOutcome> r22) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.shell.RecoveryPolicy.recover(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.RecoveryPolicy$recover$2, reason: invalid class name */
    /* JADX INFO: compiled from: RecoveryPolicy.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.RecoveryPolicy$recover$2", f = "RecoveryPolicy.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.J$0 = ((Number) obj).longValue();
            return anonymousClass2;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.J$0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object recover$default(RecoveryPolicy recoveryPolicy, Function1 function1, Function1 function2, Function2 function3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = new AnonymousClass2(null);
        }
        return recoveryPolicy.recover(function1, function2, function3, continuation);
    }
}
