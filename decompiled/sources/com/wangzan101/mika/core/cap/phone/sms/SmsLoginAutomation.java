package com.wangzan101.mika.core.cap.phone.sms;

import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: SmsLoginAutomation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginAutomation;", "", "device", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginDevice;", "authorized", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginDevice;Lkotlin/jvm/functions/Function0;)V", "run", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginAutomation {
    private final Function0<Boolean> authorized;
    private final SmsLoginDevice device;

    /* JADX INFO: compiled from: SmsLoginAutomation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SmsLoginOutcome.values().length];
            try {
                iArr[SmsLoginOutcome.Unsafe.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmsLoginOutcome.Rejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmsLoginOutcome.Pending.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SmsLoginOutcome.Verified.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.sms.SmsLoginAutomation$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLoginAutomation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.sms.SmsLoginAutomation", f = "SmsLoginAutomation.kt", i = {3, 4, 5, 5, 6, 6, 7, 7, 8, 8, 8, 9, 9, 9, 10, 11, 11, 11}, l = {MotionEventCompat.AXIS_GENERIC_12, 44, 45, MotionEventCompat.AXIS_GENERIC_16, 48, 49, 50, BuildConfig.VERSION_CODE, 55, CapsuleController.PILL_DP, 64, 70}, m = "run", n = {"code", "code", "code", "outcome", "code", "outcome", "code", "outcome", "code", "outcome", "consecutive", "code", "outcome", "consecutive", "code", "code", "outcome", "consecutive"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return SmsLoginAutomation.this.run(this);
        }
    }

    public SmsLoginAutomation(SmsLoginDevice device, Function0<Boolean> authorized) {
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(authorized, "authorized");
        this.device = device;
        this.authorized = authorized;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:114:0x020b A[Catch: all -> 0x00d7, TRY_LEAVE, TryCatch #2 {all -> 0x00d7, blocks: (B:13:0x0046, B:112:0x0203, B:114:0x020b, B:117:0x021a, B:16:0x0055, B:24:0x0088, B:27:0x009b, B:105:0x01da, B:30:0x00a9, B:33:0x00bc, B:90:0x0199, B:36:0x00c6, B:39:0x00d1, B:70:0x013f), top: B:168:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:117:0x021a A[Catch: all -> 0x00d7, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00d7, blocks: (B:13:0x0046, B:112:0x0203, B:114:0x020b, B:117:0x021a, B:16:0x0055, B:24:0x0088, B:27:0x009b, B:105:0x01da, B:30:0x00a9, B:33:0x00bc, B:90:0x0199, B:36:0x00c6, B:39:0x00d1, B:70:0x013f), top: B:168:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0232 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x0233  */
    /* JADX WARN: Code duplicated, block: B:123:0x0245  */
    /* JADX WARN: Code duplicated, block: B:124:0x0247  */
    /* JADX WARN: Code duplicated, block: B:125:0x0249 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x024b A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0254 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0266 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x0267  */
    /* JADX WARN: Code duplicated, block: B:134:0x0270 A[Catch: all -> 0x028b, TRY_LEAVE, TryCatch #4 {all -> 0x028b, blocks: (B:132:0x0268, B:134:0x0270, B:137:0x027b), top: B:170:0x0268 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x027b A[Catch: all -> 0x028b, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x028b, blocks: (B:132:0x0268, B:134:0x0270, B:137:0x027b), top: B:170:0x0268 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x028e A[Catch: all -> 0x0074, TRY_ENTER, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0294 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x02af  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b7 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:153:0x02c7 A[Catch: all -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0074, blocks: (B:149:0x02b1, B:121:0x0235, B:126:0x024b, B:128:0x0254, B:145:0x0296, B:142:0x028e, B:143:0x0293, B:144:0x0294, B:150:0x02b7, B:153:0x02c7, B:19:0x006f), top: B:165:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:166:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00d8: MOVE (r1 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:42:0x00d8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x02af -> B:149:0x02b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.cap.phone.sms.SmsLoginStatus> r23) {
        /*
            Method dump skipped, instruction units count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.phone.sms.SmsLoginAutomation.run(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object run$allowed(SmsLoginAutomation smsLoginAutomation, Continuation<? super Boolean> continuation) {
        JobKt.ensureActive(continuation.getContext());
        return smsLoginAutomation.authorized.invoke();
    }
}
