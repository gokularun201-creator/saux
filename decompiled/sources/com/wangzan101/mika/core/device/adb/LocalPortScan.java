package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/LocalPortScan;", "", "scanner", "Lcom/wangzan101/mika/core/device/adb/LocalPortScanner;", "hosts", "Lkotlin/Function0;", "", "", "range", "Lkotlin/ranges/IntRange;", "ownPorts", "", "", "budgetMs", "", "probeTimeoutMs", MainScreenWatch.KEY_NOW, "<init>", "(Lcom/wangzan101/mika/core/device/adb/LocalPortScanner;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JILkotlin/jvm/functions/Function0;)V", "scan", "Lcom/wangzan101/mika/core/device/adb/ScanResult;", "skip", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalPortScan {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final IntRange FALLBACK_RANGE = new IntRange(30000, 65535);
    private final long budgetMs;
    private final Function0<List<String>> hosts;
    private final Function0<Long> now;
    private final Function0<Set<Integer>> ownPorts;
    private final int probeTimeoutMs;
    private final Function0<IntRange> range;
    private final LocalPortScanner scanner;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.adb.LocalPortScan$scan$1, reason: invalid class name */
    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.adb.LocalPortScan", f = "LocalPortScan.kt", i = {0, 0, 0, 0, 0, 0}, l = {68}, m = "scan", n = {"ports", "excluded", "found", "host", "deadline", AbstractCircuitBreaker.PROPERTY_NAME}, s = {"L$0", "L$1", "L$2", "L$4", "J$0", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocalPortScan.this.scan(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocalPortScan(LocalPortScanner scanner, Function0<? extends List<String>> hosts, Function0<IntRange> range, Function0<? extends Set<Integer>> ownPorts, long j, int i, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(scanner, "scanner");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(ownPorts, "ownPorts");
        Intrinsics.checkNotNullParameter(now, "now");
        this.scanner = scanner;
        this.hosts = hosts;
        this.range = range;
        this.ownPorts = ownPorts;
        this.budgetMs = j;
        this.probeTimeoutMs = i;
        this.now = now;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.adb.LocalPortScan$2, reason: invalid class name */
    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Set<? extends Integer>> {
        AnonymousClass2(Object obj) {
            super(0, obj, OwnListeningPorts.class, "snapshot", "snapshot()Ljava/util/Set;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends Integer> invoke() {
            return ((OwnListeningPorts) this.receiver).snapshot();
        }
    }

    public /* synthetic */ LocalPortScan(LocalPortScanner localPortScanner, Function0 function0, Function0 function1, Function0 function2, long j, int i, Function0 function3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(localPortScanner, function0, (i2 & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.device.adb.LocalPortScan$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocalPortScan.FALLBACK_RANGE;
            }
        } : function1, (i2 & 8) != 0 ? new AnonymousClass2(OwnListeningPorts.INSTANCE) : function2, (i2 & 16) != 0 ? 10000L : j, (i2 & 32) != 0 ? 1000 : i, (i2 & 64) != 0 ? AnonymousClass3.INSTANCE : function3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.adb.LocalPortScan$3, reason: invalid class name */
    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:28:0x010a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0120 A[EDGE_INSN: B:38:0x0120->B:31:0x0120 BREAK  A[LOOP:0: B:24:0x00ea->B:40:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d7 -> B:23:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object scan(java.util.Set<java.lang.Integer> r21, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.device.adb.ScanResult> r22) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.adb.LocalPortScan.scan(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/LocalPortScan$Companion;", "", "<init>", "()V", "FALLBACK_RANGE", "Lkotlin/ranges/IntRange;", "getFALLBACK_RANGE", "()Lkotlin/ranges/IntRange;", "parseRange", "text", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IntRange getFALLBACK_RANGE() {
            return LocalPortScan.FALLBACK_RANGE;
        }

        public final IntRange parseRange(String text) {
            String string;
            if (text != null && (string = StringsKt.trim((CharSequence) text).toString()) != null) {
                List<String> listSplit = new Regex("\\s+").split(string, 0);
                if (listSplit != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listSplit.iterator();
                    while (it.hasNext()) {
                        Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                        if (intOrNull != null) {
                            arrayList.add(intOrNull);
                        }
                    }
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2.size() != 2) {
                        return getFALLBACK_RANGE();
                    }
                    int iIntValue = ((Number) arrayList2.get(0)).intValue();
                    int iIntValue2 = ((Number) arrayList2.get(1)).intValue();
                    return (1024 > iIntValue || iIntValue >= 65536 || iIntValue > iIntValue2 || iIntValue2 >= 65536) ? getFALLBACK_RANGE() : new IntRange(iIntValue, iIntValue2);
                }
            }
            return getFALLBACK_RANGE();
        }
    }
}
