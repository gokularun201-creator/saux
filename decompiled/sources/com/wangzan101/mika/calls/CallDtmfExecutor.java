package com.wangzan101.mika.calls;

import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: CallDtmfExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004JR\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00040\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010\u001cR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfExecutor;", "", "onBusyChanged", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "active", "Lcom/wangzan101/mika/calls/CallDtmfExecutor$Sequence;", "busy", "", "getBusy", "()Z", "invalidate", "cancelPending", "send", "Lcom/wangzan101/mika/calls/CallDtmfResult;", "digits", "", "stillOwned", "play", "Lkotlin/Function1;", "", "stop", "budget", "Lcom/wangzan101/mika/calls/CallDtmfBudget;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/calls/CallDtmfBudget;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Sequence", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallDtmfExecutor {
    public static final long GAP_MS = 100;
    public static final int MAX_DIGITS = 32;
    public static final long TONE_MS = 150;
    private Sequence active;
    private final Mutex lock;
    private final Function0<Unit> onBusyChanged;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.CallDtmfExecutor$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallDtmfExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.CallDtmfExecutor", f = "CallDtmfExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {79, DesktopProfile.WINDOW_CHROME_PX}, m = "send", n = {"digits", "stillOwned", "play", "sequence", "sent", "completed", "index", "digits", "stillOwned", "play", "sequence", "sent", "completed"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$4", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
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
            return CallDtmfExecutor.this.send(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CallDtmfExecutor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public CallDtmfExecutor(Function0<Unit> onBusyChanged) {
        Intrinsics.checkNotNullParameter(onBusyChanged, "onBusyChanged");
        this.onBusyChanged = onBusyChanged;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ CallDtmfExecutor(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.wangzan101.mika.calls.CallDtmfExecutor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    public final boolean getBusy() {
        return this.active != null;
    }

    public final void invalidate() {
        Object objM9749constructorimpl;
        Sequence sequence = this.active;
        if (sequence != null) {
            Function0<Boolean> stillOwned = sequence.getStillOwned();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(stillOwned.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            if (((Boolean) objM9749constructorimpl).booleanValue()) {
                return;
            }
            sequence.setInvalidated(true);
            sequence.stopTone();
        }
    }

    public final void cancelPending() {
        Sequence sequence = this.active;
        if (sequence != null) {
            sequence.setInvalidated(true);
            sequence.stopTone();
        }
    }

    public static /* synthetic */ Object send$default(CallDtmfExecutor callDtmfExecutor, String str, Function0 function0, Function1 function1, Function0 function2, CallDtmfBudget callDtmfBudget, Continuation continuation, int i, Object obj) {
        if ((i & 16) != 0) {
            callDtmfBudget = null;
        }
        return callDtmfExecutor.send(str, function0, function1, function2, callDtmfBudget, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0227  */
    /* JADX WARN: Code duplicated, block: B:116:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0145 A[Catch: all -> 0x0200, CancellationException -> 0x0208, Exception -> 0x020c, TryCatch #2 {Exception -> 0x020c, blocks: (B:50:0x0134, B:52:0x0145, B:55:0x0153), top: B:116:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x021c  */
    /* JADX WARN: Code duplicated, block: B:97:0x021e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0220 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0222  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01d6 -> B:77:0x01d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01e1 -> B:79:0x01ec). Please report as a decompilation issue!!! */
    public final Object send(String str, Function0<Boolean> function0, Function1<? super Character, Unit> function1, Function0<Unit> function2, CallDtmfBudget callDtmfBudget, Continuation<? super CallDtmfResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i;
        Sequence sequence;
        Function0<Boolean> function3;
        AnonymousClass1 anonymousClass2;
        int i2;
        int i3;
        int length;
        Function1<? super Character, Unit> function4;
        Throwable th;
        Function1<? super Character, Unit> function5;
        int i4;
        String str3;
        Function0<Boolean> function6;
        int i5;
        int i6;
        int i7;
        int i8;
        CallDtmfExecutor callDtmfExecutor = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = callDtmfExecutor.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = callDtmfExecutor.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = anonymousClass1.label;
        String str4 = "unavailable";
        try {
            try {
                if (i9 == 0) {
                    ResultKt.throwOnFailure(obj);
                    str2 = str;
                    i = 0;
                    if (!INSTANCE.validDigits(str2)) {
                        return CallDtmfResult.Companion.rejected$default(CallDtmfResult.INSTANCE, "invalid_digits", 0, 2, null);
                    }
                    if (!Mutex.DefaultImpls.tryLock$default(callDtmfExecutor.lock, null, 1, null)) {
                        return CallDtmfResult.INSTANCE.rejected("busy", str.length());
                    }
                    function3 = function0;
                    sequence = new Sequence(function3, function2);
                    try {
                        JobKt.ensureActive(anonymousClass1.get$context());
                        if (!function0.invoke().booleanValue()) {
                            CallDtmfResult callDtmfResultRejected = CallDtmfResult.INSTANCE.rejected("unavailable", str.length());
                            sequence.stopTone();
                            callDtmfExecutor.active = null;
                            Mutex.DefaultImpls.unlock$default(callDtmfExecutor.lock, null, 1, null);
                            callDtmfExecutor.onBusyChanged.invoke();
                            return callDtmfResultRejected;
                        }
                        if (callDtmfBudget != null && !callDtmfBudget.reserve(str.length())) {
                            CallDtmfResult callDtmfResultRejected2 = CallDtmfResult.INSTANCE.rejected("budget_exceeded", str.length());
                            sequence.stopTone();
                            callDtmfExecutor.active = null;
                            Mutex.DefaultImpls.unlock$default(callDtmfExecutor.lock, null, 1, null);
                            callDtmfExecutor.onBusyChanged.invoke();
                            return callDtmfResultRejected2;
                        }
                        callDtmfExecutor.active = sequence;
                        callDtmfExecutor.onBusyChanged.invoke();
                        anonymousClass2 = anonymousClass1;
                        i2 = 0;
                        i3 = 0;
                        length = str.length();
                        function4 = function1;
                        if (i < length) {
                            char cCharAt = str2.charAt(i);
                            JobKt.ensureActive(anonymousClass2.get$context());
                            if (sequence.getInvalidated()) {
                            }
                        }
                        i = i3;
                        str3 = str2;
                        if (sequence.getStopFailed()) {
                            if (i > 0) {
                                str4 = "partial";
                            } else {
                                str4 = "failed";
                            }
                        } else if (i2 != 0) {
                            str4 = "submitted";
                        } else if (i > 0) {
                            str4 = "partial";
                        }
                        CallDtmfResult callDtmfResult = new CallDtmfResult(str4, i, str3.length());
                        sequence.stopTone();
                        this.active = null;
                        Mutex.DefaultImpls.unlock$default(this.lock, null, 1, null);
                        this.onBusyChanged.invoke();
                        return callDtmfResult;
                    } catch (Exception unused) {
                    }
                } else {
                    if (i9 == 1) {
                        i7 = anonymousClass1.I$4;
                        int i10 = anonymousClass1.I$3;
                        int i11 = anonymousClass1.I$2;
                        int i12 = anonymousClass1.I$1;
                        int i13 = anonymousClass1.I$0;
                        Sequence sequence2 = (Sequence) anonymousClass1.L$3;
                        Function1<? super Character, Unit> function7 = (Function1) anonymousClass1.L$2;
                        Function0<Boolean> function8 = (Function0) anonymousClass1.L$1;
                        str3 = (String) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i6 = i12;
                            function6 = function8;
                            function5 = function7;
                            sequence = sequence2;
                            i = i13;
                            i4 = i10;
                            i5 = i11;
                            sequence.stopTone();
                            if (sequence.getStopFailed()) {
                            }
                            i2 = i6;
                            if (sequence.getStopFailed()) {
                                if (i > 0) {
                                    str4 = "partial";
                                } else {
                                    str4 = "failed";
                                }
                            } else if (i2 != 0) {
                                str4 = "submitted";
                            } else if (i > 0) {
                                str4 = "partial";
                            }
                            CallDtmfResult callDtmfResult2 = new CallDtmfResult(str4, i, str3.length());
                            sequence.stopTone();
                            this.active = null;
                            Mutex.DefaultImpls.unlock$default(this.lock, null, 1, null);
                            this.onBusyChanged.invoke();
                            return callDtmfResult2;
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = str3;
                            sequence = sequence2;
                            i = i13;
                            sequence.stopTone();
                            throw th;
                        }
                    }
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i14 = anonymousClass1.I$3;
                    i5 = anonymousClass1.I$2;
                    int i15 = anonymousClass1.I$1;
                    i = anonymousClass1.I$0;
                    sequence = (Sequence) anonymousClass1.L$3;
                    function5 = (Function1) anonymousClass1.L$2;
                    function6 = (Function0) anonymousClass1.L$1;
                    String str5 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        AnonymousClass1 anonymousClass3 = anonymousClass1;
                        function3 = function6;
                        i2 = i15;
                        i3 = i;
                        length = i14;
                        function4 = function5;
                        i = i5 + 1;
                        str2 = str5;
                        anonymousClass2 = anonymousClass3;
                        if (i < length) {
                            try {
                                try {
                                    char cCharAt2 = str2.charAt(i);
                                    JobKt.ensureActive(anonymousClass2.get$context());
                                    if (sequence.getInvalidated() && function3.invoke().booleanValue()) {
                                        try {
                                            sequence.setToneStarted(true);
                                            function4.invoke(Boxing.boxChar(cCharAt2));
                                            i8 = i3 + 1;
                                            anonymousClass2.L$0 = str2;
                                            anonymousClass2.L$1 = function3;
                                            anonymousClass2.L$2 = function4;
                                            anonymousClass2.L$3 = sequence;
                                            anonymousClass2.I$0 = i8;
                                            anonymousClass2.I$1 = i2;
                                            anonymousClass2.I$2 = i;
                                            anonymousClass2.I$3 = length;
                                            anonymousClass2.I$4 = i;
                                            anonymousClass2.label = 1;
                                            Function0<Boolean> function9 = function3;
                                            i4 = length;
                                            if (DelayKt.delay(150L, anonymousClass2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            try {
                                                function5 = function4;
                                                anonymousClass1 = anonymousClass2;
                                                i6 = i2;
                                                i7 = i;
                                                function6 = function9;
                                                i = i8;
                                                str3 = str2;
                                                i5 = i7;
                                                sequence.stopTone();
                                                if (sequence.getStopFailed() && !sequence.getInvalidated() && function6.invoke().booleanValue()) {
                                                    if (i7 == StringsKt.getLastIndex(str3)) {
                                                        i6 = 1;
                                                    }
                                                    if (i7 != StringsKt.getLastIndex(str3)) {
                                                        anonymousClass1.L$0 = str3;
                                                        anonymousClass1.L$1 = function6;
                                                        anonymousClass1.L$2 = function5;
                                                        anonymousClass1.L$3 = sequence;
                                                        anonymousClass1.I$0 = i;
                                                        anonymousClass1.I$1 = i6;
                                                        anonymousClass1.I$2 = i5;
                                                        anonymousClass1.I$3 = i4;
                                                        anonymousClass1.label = 2;
                                                        if (DelayKt.delay(100L, anonymousClass1) == coroutine_suspended) {
                                                            return coroutine_suspended;
                                                        }
                                                        str5 = str3;
                                                        i14 = i4;
                                                        i15 = i6;
                                                        AnonymousClass1 anonymousClass4 = anonymousClass1;
                                                        function3 = function6;
                                                        i2 = i15;
                                                        i3 = i;
                                                        length = i14;
                                                        function4 = function5;
                                                    } else {
                                                        anonymousClass4 = anonymousClass1;
                                                        str5 = str3;
                                                        length = i4;
                                                        i3 = i;
                                                        function4 = function5;
                                                        Function0<Boolean> function10 = function6;
                                                        i2 = i6;
                                                        function3 = function10;
                                                    }
                                                    i = i5 + 1;
                                                    str2 = str5;
                                                    anonymousClass2 = anonymousClass4;
                                                    if (i < length) {
                                                        char cCharAt3 = str2.charAt(i);
                                                        JobKt.ensureActive(anonymousClass2.get$context());
                                                        if (sequence.getInvalidated()) {
                                                        }
                                                    }
                                                } else {
                                                    i2 = i6;
                                                }
                                            } catch (Exception unused2) {
                                                callDtmfExecutor = this;
                                                str2 = str3;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            i = i8;
                                            try {
                                                sequence.stopTone();
                                                throw th;
                                            } catch (Exception unused3) {
                                                callDtmfExecutor = this;
                                            }
                                        }
                                    }
                                    if (sequence.getStopFailed()) {
                                        if (i > 0) {
                                            str4 = "partial";
                                        } else {
                                            str4 = "failed";
                                        }
                                    } else if (i2 != 0) {
                                        str4 = "submitted";
                                    } else if (i > 0) {
                                        str4 = "partial";
                                    }
                                    CallDtmfResult callDtmfResult3 = new CallDtmfResult(str4, i, str3.length());
                                    sequence.stopTone();
                                    this.active = null;
                                    Mutex.DefaultImpls.unlock$default(this.lock, null, 1, null);
                                    this.onBusyChanged.invoke();
                                    return callDtmfResult3;
                                } catch (Exception unused4) {
                                    callDtmfExecutor = this;
                                    i = i3;
                                }
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Throwable th4) {
                                th = th4;
                                callDtmfExecutor = this;
                                sequence.stopTone();
                                callDtmfExecutor.active = null;
                                Mutex.DefaultImpls.unlock$default(callDtmfExecutor.lock, null, 1, null);
                                callDtmfExecutor.onBusyChanged.invoke();
                                throw th;
                            }
                        }
                        i = i3;
                        str3 = str2;
                        if (sequence.getStopFailed()) {
                            if (i > 0) {
                                str4 = "partial";
                            } else {
                                str4 = "failed";
                            }
                        } else if (i2 != 0) {
                            str4 = "submitted";
                        } else if (i > 0) {
                            str4 = "partial";
                        }
                        CallDtmfResult callDtmfResult4 = new CallDtmfResult(str4, i, str3.length());
                        sequence.stopTone();
                        this.active = null;
                        Mutex.DefaultImpls.unlock$default(this.lock, null, 1, null);
                        this.onBusyChanged.invoke();
                        return callDtmfResult4;
                    } catch (Exception unused5) {
                        str2 = str5;
                    }
                }
                CallDtmfResult callDtmfResult5 = new CallDtmfResult(i > 0 ? "partial" : "failed", i, str2.length());
                sequence.stopTone();
                callDtmfExecutor.active = null;
                Mutex.DefaultImpls.unlock$default(callDtmfExecutor.lock, null, 1, null);
                callDtmfExecutor.onBusyChanged.invoke();
                return callDtmfResult5;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX INFO: compiled from: CallDtmfExecutor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0017\u001a\u00020\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfExecutor$Sequence;", "", "stillOwned", "Lkotlin/Function0;", "", "stop", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getStillOwned", "()Lkotlin/jvm/functions/Function0;", "getStop", "invalidated", "getInvalidated", "()Z", "setInvalidated", "(Z)V", "toneStarted", "getToneStarted", "setToneStarted", "stopFailed", "getStopFailed", "setStopFailed", "stopTone", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Sequence {
        private boolean invalidated;
        private final Function0<Boolean> stillOwned;
        private final Function0<Unit> stop;
        private boolean stopFailed;
        private boolean toneStarted;

        public Sequence(Function0<Boolean> stillOwned, Function0<Unit> stop) {
            Intrinsics.checkNotNullParameter(stillOwned, "stillOwned");
            Intrinsics.checkNotNullParameter(stop, "stop");
            this.stillOwned = stillOwned;
            this.stop = stop;
        }

        public final Function0<Boolean> getStillOwned() {
            return this.stillOwned;
        }

        public final Function0<Unit> getStop() {
            return this.stop;
        }

        public final boolean getInvalidated() {
            return this.invalidated;
        }

        public final void setInvalidated(boolean z) {
            this.invalidated = z;
        }

        public final boolean getToneStarted() {
            return this.toneStarted;
        }

        public final void setToneStarted(boolean z) {
            this.toneStarted = z;
        }

        public final boolean getStopFailed() {
            return this.stopFailed;
        }

        public final void setStopFailed(boolean z) {
            this.stopFailed = z;
        }

        public final void stopTone() {
            Object objM9749constructorimpl;
            if (this.toneStarted) {
                this.toneStarted = false;
                Function0<Unit> function0 = this.stop;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    this.stopFailed = true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CallDtmfExecutor.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/calls/CallDtmfExecutor$Companion;", "", "<init>", "()V", "MAX_DIGITS", "", "TONE_MS", "", "GAP_MS", "validDigits", "", "digits", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean validDigits(String digits) {
            Intrinsics.checkNotNullParameter(digits, "digits");
            int length = digits.length();
            if (1 > length || length >= 33) {
                return false;
            }
            String str = digits;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (('0' > cCharAt || cCharAt >= ':') && cCharAt != '*' && cCharAt != '#') {
                    return false;
                }
            }
            return true;
        }
    }
}
