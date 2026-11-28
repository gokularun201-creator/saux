package com.wangzan101.mika.core.cap.web.cdp;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CdpDoubleClick.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"mouseDoubleClick", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;", "x", "", "y", "gapMs", "", "(Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;DDJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CdpDoubleClickKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.cdp.CdpDoubleClickKt$mouseDoubleClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: CdpDoubleClick.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.cdp.CdpDoubleClickKt", f = "CdpDoubleClick.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {11, 12, 13, 14, 15, 16}, m = "mouseDoubleClick", n = {"$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "gapMs", "$this$mouseDoubleClick", "x", "y", "$this$mouseDoubleClick", "x", "y"}, s = {"L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "J$0", "L$0", "D$0", "D$1", "L$0", "D$0", "D$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        long J$0;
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
            return CdpDoubleClickKt.mouseDoubleClick(null, 0.0d, 0.0d, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:28:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x010e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0123  */
    /* JADX WARN: Code duplicated, block: B:36:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:40:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object mouseDoubleClick(InputTrack inputTrack, double d, double d2, long j, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        InputTrack inputTrack2;
        double d3;
        double d4;
        long j2;
        long j3;
        double d5;
        double d6;
        double d7;
        long j4;
        double d8;
        double d9;
        InputTrack inputTrack3;
        long j5;
        double d10;
        double d11;
        double d12;
        double d13;
        InputTrack inputTrack4;
        double d14;
        InputTrack inputTrack5;
        double d15;
        double d16;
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
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                inputTrack2 = inputTrack;
                anonymousClass1.L$0 = inputTrack2;
                d3 = d;
                anonymousClass1.D$0 = d3;
                anonymousClass1.D$1 = d2;
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                if (inputTrack.mouse$core("mouseMoved", d, d2, ProviderStore.USE_NONE, 0, 0, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d4 = d2;
                j2 = j;
                anonymousClass1.L$0 = inputTrack2;
                anonymousClass1.D$0 = d3;
                anonymousClass1.D$1 = d4;
                anonymousClass1.J$0 = j2;
                anonymousClass1.label = 2;
                j3 = j2;
                d5 = d4;
                if (inputTrack2.mouse$core("mousePressed", d3, d4, "left", 1, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d6 = d3;
                d7 = d5;
                j4 = j3;
                anonymousClass1.L$0 = inputTrack2;
                anonymousClass1.D$0 = d6;
                anonymousClass1.D$1 = d7;
                anonymousClass1.J$0 = j4;
                anonymousClass1.label = 3;
                d8 = d6;
                d9 = d7;
                if (inputTrack2.mouse$core("mouseReleased", d6, d7, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack3 = inputTrack2;
                j5 = j4;
                d10 = d9;
                d11 = d8;
                anonymousClass1.L$0 = inputTrack3;
                anonymousClass1.D$0 = d11;
                anonymousClass1.D$1 = d10;
                anonymousClass1.label = 4;
                if (DelayKt.delay(j5, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d12 = d10;
                d13 = d11;
                inputTrack4 = inputTrack3;
                anonymousClass1.L$0 = inputTrack4;
                anonymousClass1.D$0 = d13;
                anonymousClass1.D$1 = d12;
                anonymousClass1.label = 5;
                d14 = d13;
                if (inputTrack4.mouse$core("mousePressed", d13, d12, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack5 = inputTrack4;
                d15 = d12;
                d16 = d14;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                long j6 = anonymousClass1.J$0;
                double d17 = anonymousClass1.D$1;
                double d18 = anonymousClass1.D$0;
                InputTrack inputTrack6 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                d4 = d17;
                d3 = d18;
                inputTrack2 = inputTrack6;
                j2 = j6;
                anonymousClass1.L$0 = inputTrack2;
                anonymousClass1.D$0 = d3;
                anonymousClass1.D$1 = d4;
                anonymousClass1.J$0 = j2;
                anonymousClass1.label = 2;
                j3 = j2;
                d5 = d4;
                if (inputTrack2.mouse$core("mousePressed", d3, d4, "left", 1, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d6 = d3;
                d7 = d5;
                j4 = j3;
                anonymousClass1.L$0 = inputTrack2;
                anonymousClass1.D$0 = d6;
                anonymousClass1.D$1 = d7;
                anonymousClass1.J$0 = j4;
                anonymousClass1.label = 3;
                d8 = d6;
                d9 = d7;
                if (inputTrack2.mouse$core("mouseReleased", d6, d7, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack3 = inputTrack2;
                j5 = j4;
                d10 = d9;
                d11 = d8;
                anonymousClass1.L$0 = inputTrack3;
                anonymousClass1.D$0 = d11;
                anonymousClass1.D$1 = d10;
                anonymousClass1.label = 4;
                if (DelayKt.delay(j5, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d12 = d10;
                d13 = d11;
                inputTrack4 = inputTrack3;
                anonymousClass1.L$0 = inputTrack4;
                anonymousClass1.D$0 = d13;
                anonymousClass1.D$1 = d12;
                anonymousClass1.label = 5;
                d14 = d13;
                if (inputTrack4.mouse$core("mousePressed", d13, d12, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack5 = inputTrack4;
                d15 = d12;
                d16 = d14;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                long j7 = anonymousClass1.J$0;
                double d19 = anonymousClass1.D$1;
                double d20 = anonymousClass1.D$0;
                InputTrack inputTrack7 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                j4 = j7;
                d7 = d19;
                inputTrack2 = inputTrack7;
                d6 = d20;
                anonymousClass1.L$0 = inputTrack2;
                anonymousClass1.D$0 = d6;
                anonymousClass1.D$1 = d7;
                anonymousClass1.J$0 = j4;
                anonymousClass1.label = 3;
                d8 = d6;
                d9 = d7;
                if (inputTrack2.mouse$core("mouseReleased", d6, d7, "left", 0, 1, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack3 = inputTrack2;
                j5 = j4;
                d10 = d9;
                d11 = d8;
                anonymousClass1.L$0 = inputTrack3;
                anonymousClass1.D$0 = d11;
                anonymousClass1.D$1 = d10;
                anonymousClass1.label = 4;
                if (DelayKt.delay(j5, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d12 = d10;
                d13 = d11;
                inputTrack4 = inputTrack3;
                anonymousClass1.L$0 = inputTrack4;
                anonymousClass1.D$0 = d13;
                anonymousClass1.D$1 = d12;
                anonymousClass1.label = 5;
                d14 = d13;
                if (inputTrack4.mouse$core("mousePressed", d13, d12, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack5 = inputTrack4;
                d15 = d12;
                d16 = d14;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 3:
                j5 = anonymousClass1.J$0;
                d10 = anonymousClass1.D$1;
                d11 = anonymousClass1.D$0;
                inputTrack3 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass1.L$0 = inputTrack3;
                anonymousClass1.D$0 = d11;
                anonymousClass1.D$1 = d10;
                anonymousClass1.label = 4;
                if (DelayKt.delay(j5, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                d12 = d10;
                d13 = d11;
                inputTrack4 = inputTrack3;
                anonymousClass1.L$0 = inputTrack4;
                anonymousClass1.D$0 = d13;
                anonymousClass1.D$1 = d12;
                anonymousClass1.label = 5;
                d14 = d13;
                if (inputTrack4.mouse$core("mousePressed", d13, d12, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack5 = inputTrack4;
                d15 = d12;
                d16 = d14;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 4:
                double d21 = anonymousClass1.D$1;
                double d22 = anonymousClass1.D$0;
                InputTrack inputTrack8 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                d12 = d21;
                d13 = d22;
                inputTrack4 = inputTrack8;
                anonymousClass1.L$0 = inputTrack4;
                anonymousClass1.D$0 = d13;
                anonymousClass1.D$1 = d12;
                anonymousClass1.label = 5;
                d14 = d13;
                if (inputTrack4.mouse$core("mousePressed", d13, d12, "left", 1, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputTrack5 = inputTrack4;
                d15 = d12;
                d16 = d14;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 5:
                double d23 = anonymousClass1.D$1;
                d16 = anonymousClass1.D$0;
                InputTrack inputTrack9 = (InputTrack) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                inputTrack5 = inputTrack9;
                d15 = d23;
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 6;
                if (inputTrack5.mouse$core("mouseReleased", d16, d15, "left", 0, 2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
