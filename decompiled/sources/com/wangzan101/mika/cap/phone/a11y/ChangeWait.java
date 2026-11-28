package com.wangzan101.mika.cap.phone.a11y;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: ChangeWait.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0098\u0001\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132 \b\u0002\u0010\u0017\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018H\u0086@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ChangeWait;", "", "<init>", "()V", "POLL_MS", "", "QUIET_MS", "PROBE_MS", "CAP_MS", "MIN_SLEEP_MS", "awaitStableChange", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "frame", "", "quietForMs", "treeChanged", "beforeFrame", "fallback", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;[ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChangeWait {
    public static final int $stable = 0;
    public static final long CAP_MS = 2500;
    public static final ChangeWait INSTANCE = new ChangeWait();
    private static final long MIN_SLEEP_MS = 10;
    public static final long POLL_MS = 150;
    public static final long PROBE_MS = 550;
    public static final long QUIET_MS = 400;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ChangeWait$awaitStableChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChangeWait.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ChangeWait", f = "ChangeWait.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {51, 63}, m = "awaitStableChange", n = {MainScreenWatch.KEY_NOW, "sleep", "frame", "quietForMs", "treeChanged", "beforeFrame", "fallback", "prev", "deadline", "probeDeadline", "probePending", MainScreenWatch.KEY_NOW, "sleep", "frame", "quietForMs", "treeChanged", "beforeFrame", "fallback", "cur", "deadline", "probeDeadline", "probePending", "quietFor", "quiet", "treeDiff", "frameChanged"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "I$0", "J$2", "I$1", "Z$0", "Z$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChangeWait.this.awaitStableChange(null, null, null, null, null, null, null, this);
        }
    }

    private ChangeWait() {
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:26:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0146  */
    /* JADX WARN: Code duplicated, block: B:30:0x0174  */
    /* JADX WARN: Code duplicated, block: B:31:0x0176  */
    /* JADX WARN: Code duplicated, block: B:34:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x019c  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x01a2 A[PHI: r23
  0x01a2: PHI (r23v1 long) = (r23v0 long), (r23v4 long) binds: [B:45:0x01a0, B:41:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x01ba A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0286  */
    /* JADX WARN: Code duplicated, block: B:79:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:83:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x02c0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x0215 -> B:70:0x022a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitStableChange(kotlin.jvm.functions.Function0<java.lang.Long> r31, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r32, kotlin.jvm.functions.Function0<int[]> r33, kotlin.jvm.functions.Function0<java.lang.Long> r34, kotlin.jvm.functions.Function0<java.lang.Boolean> r35, int[] r36, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r37, kotlin.coroutines.Continuation<? super java.lang.Boolean> r38) {
        /*
            Method dump skipped, instruction units count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.ChangeWait.awaitStableChange(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int[], kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
