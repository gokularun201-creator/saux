package com.wangzan101.mika.core.device.adb;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AdbConnectPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u008f\u0001\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u0019\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a26\u0010\u001b\u001a2\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u0002H\u001a0\u001cH\u0086@¢\u0006\u0002\u0010!R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbConnectPort;", "", "property", "Lkotlin/Function0;", "", "finder", "Lcom/wangzan101/mika/core/device/adb/AdbServiceFinder;", "cache", "Lcom/wangzan101/mika/core/device/adb/PortCache;", "mdnsTimeoutMs", "", "report", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/device/adb/ConnectCandidates;", "", "scan", "Lcom/wangzan101/mika/core/device/adb/LocalPortScan;", "manual", "scanning", "", "localHost", "", "tlsRetryDelayMs", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/device/adb/AdbServiceFinder;Lcom/wangzan101/mika/core/device/adb/PortCache;JLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/device/adb/LocalPortScan;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;J)V", "connect", ExifInterface.GPS_DIRECTION_TRUE, AbstractCircuitBreaker.PROPERTY_NAME, "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "host", "port", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbConnectPort {
    public static final String LOCALHOST = "127.0.0.1";
    private final PortCache cache;
    private final AdbServiceFinder finder;
    private final String localHost;
    private final Function0<Integer> manual;
    private final long mdnsTimeoutMs;
    private final Function0<Integer> property;
    private final Function1<ConnectCandidates, Unit> report;
    private final LocalPortScan scan;
    private final Function1<Boolean, Unit> scanning;
    private final long tlsRetryDelayMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.adb.AdbConnectPort$connect$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdbConnectPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.adb.AdbConnectPort", f = "AdbConnectPort.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {84, 105}, m = "connect", n = {AbstractCircuitBreaker.PROPERTY_NAME, "tried", "triedPorts", "last", "rejected", "manualPort", "scanResult", "counts", "connected", "i", AbstractCircuitBreaker.PROPERTY_NAME, "tried", "triedPorts", "rejected", "manualPort", "scanResult", "counts", "connected", "ep", "retried"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$10", "I$1"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdbConnectPort.this.connect(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdbConnectPort(Function0<Integer> property, AdbServiceFinder finder, PortCache cache, long j, Function1<? super ConnectCandidates, Unit> report, LocalPortScan localPortScan, Function0<Integer> manual, Function1<? super Boolean, Unit> scanning, String localHost, long j2) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(manual, "manual");
        Intrinsics.checkNotNullParameter(scanning, "scanning");
        Intrinsics.checkNotNullParameter(localHost, "localHost");
        this.property = property;
        this.finder = finder;
        this.cache = cache;
        this.mdnsTimeoutMs = j;
        this.report = report;
        this.scan = localPortScan;
        this.manual = manual;
        this.scanning = scanning;
        this.localHost = localHost;
        this.tlsRetryDelayMs = j2;
    }

    public /* synthetic */ AdbConnectPort(Function0 function0, AdbServiceFinder adbServiceFinder, PortCache portCache, long j, Function1 function1, LocalPortScan localPortScan, Function0 function2, Function1 function3, String str, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, adbServiceFinder, portCache, (i & 8) != 0 ? 3000L : j, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.device.adb.AdbConnectPort$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbConnectPort._init_$lambda$0((ConnectCandidates) obj);
            }
        } : function1, (i & 32) != 0 ? null : localPortScan, (i & 64) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.device.adb.AdbConnectPort.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function2, (i & 128) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.device.adb.AdbConnectPort$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdbConnectPort._init_$lambda$1(((Boolean) obj).booleanValue());
            }
        } : function3, (i & 256) != 0 ? "127.0.0.1" : str, (i & 512) != 0 ? 300L : j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ConnectCandidates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02e3 A[Catch: all -> 0x00b3, TryCatch #6 {all -> 0x00b3, blocks: (B:13:0x0060, B:51:0x0194, B:53:0x019a, B:57:0x01af, B:60:0x01b8, B:35:0x0140, B:37:0x0146, B:38:0x014e, B:40:0x0165, B:44:0x017a, B:50:0x0188, B:49:0x0184, B:121:0x02e3, B:124:0x02eb, B:127:0x02ff, B:125:0x02ee, B:126:0x02fc, B:18:0x00ae, B:120:0x02e2), top: B:157:0x0028, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ee A[Catch: all -> 0x00b3, TryCatch #6 {all -> 0x00b3, blocks: (B:13:0x0060, B:51:0x0194, B:53:0x019a, B:57:0x01af, B:60:0x01b8, B:35:0x0140, B:37:0x0146, B:38:0x014e, B:40:0x0165, B:44:0x017a, B:50:0x0188, B:49:0x0184, B:121:0x02e3, B:124:0x02eb, B:127:0x02ff, B:125:0x02ee, B:126:0x02fc, B:18:0x00ae, B:120:0x02e2), top: B:157:0x0028, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02fc A[Catch: all -> 0x00b3, TryCatch #6 {all -> 0x00b3, blocks: (B:13:0x0060, B:51:0x0194, B:53:0x019a, B:57:0x01af, B:60:0x01b8, B:35:0x0140, B:37:0x0146, B:38:0x014e, B:40:0x0165, B:44:0x017a, B:50:0x0188, B:49:0x0184, B:121:0x02e3, B:124:0x02eb, B:127:0x02ff, B:125:0x02ee, B:126:0x02fc, B:18:0x00ae, B:120:0x02e2), top: B:157:0x0028, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0146 A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #6 {all -> 0x00b3, blocks: (B:13:0x0060, B:51:0x0194, B:53:0x019a, B:57:0x01af, B:60:0x01b8, B:35:0x0140, B:37:0x0146, B:38:0x014e, B:40:0x0165, B:44:0x017a, B:50:0x0188, B:49:0x0184, B:121:0x02e3, B:124:0x02eb, B:127:0x02ff, B:125:0x02ee, B:126:0x02fc, B:18:0x00ae, B:120:0x02e2), top: B:157:0x0028, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0175  */
    /* JADX WARN: Code duplicated, block: B:53:0x019a A[Catch: all -> 0x00b3, TryCatch #6 {all -> 0x00b3, blocks: (B:13:0x0060, B:51:0x0194, B:53:0x019a, B:57:0x01af, B:60:0x01b8, B:35:0x0140, B:37:0x0146, B:38:0x014e, B:40:0x0165, B:44:0x017a, B:50:0x0188, B:49:0x0184, B:121:0x02e3, B:124:0x02eb, B:127:0x02ff, B:125:0x02ee, B:126:0x02fc, B:18:0x00ae, B:120:0x02e2), top: B:157:0x0028, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v18, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v17, types: [T, com.wangzan101.mika.core.device.adb.AdbConnectionException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v25, types: [com.wangzan101.mika.core.device.adb.AdbConnectionException] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x02a0 -> B:106:0x02a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01c6 -> B:152:0x01d7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:42:0x0174
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object connect(kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, ? extends T> r30, kotlin.coroutines.Continuation<? super T> r31) {
        /*
            Method dump skipped, instruction units count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.device.adb.AdbConnectPort.connect(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AdbEndpoint> connect$local(AdbConnectPort adbConnectPort, Integer... numArr) {
        List listFilterNotNull = ArraysKt.filterNotNull(numArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(new AdbEndpoint(adbConnectPort.localHost, ((Number) it.next()).intValue()));
        }
        return arrayList;
    }
}
