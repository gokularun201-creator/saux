package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: LocalPortScan.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0011JB\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J \u0010\u001d\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/device/adb/NioPortScanner;", "Lcom/wangzan101/mika/core/device/adb/LocalPortScanner;", "concurrency", "", "connectTimeoutMs", "", "<init>", "(IJ)V", "openPorts", "", "host", "", "ports", "Lkotlin/ranges/IntRange;", "skip", "", "budgetMs", "(Ljava/lang/String;Lkotlin/ranges/IntRange;Ljava/util/Set;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sweep", "addr", "Ljava/net/InetAddress;", "deadline", "active", "Lkotlin/Function0;", "", "selfConnected", "ch", "Ljava/nio/channels/SocketChannel;", "port", "speaksAdbTls", "timeoutMs", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NioPortScanner implements LocalPortScanner {
    private static final Companion Companion = new Companion(null);
    private static final byte[] HOST_BANNER;

    @Deprecated
    public static final long SELECT_MS = 20;
    private final int concurrency;
    private final long connectTimeoutMs;

    public NioPortScanner() {
        this(0, 0L, 3, null);
    }

    public NioPortScanner(int i, long j) {
        this.concurrency = i;
        this.connectTimeoutMs = j;
    }

    public /* synthetic */ NioPortScanner(int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 200 : i, (i2 & 2) != 0 ? 150L : j);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.adb.NioPortScanner$openPorts$2, reason: invalid class name */
    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.adb.NioPortScanner$openPorts$2", f = "LocalPortScan.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Integer>>, Object> {
        final /* synthetic */ long $budgetMs;
        final /* synthetic */ String $host;
        final /* synthetic */ IntRange $ports;
        final /* synthetic */ Set<Integer> $skip;
        int label;
        final /* synthetic */ NioPortScanner this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, NioPortScanner nioPortScanner, IntRange intRange, Set<Integer> set, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$host = str;
            this.this$0 = nioPortScanner;
            this.$ports = intRange;
            this.$skip = set;
            this.$budgetMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$host, this.this$0, this.$ports, this.$skip, this.$budgetMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Integer>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InetAddress inetAddressOwnAddress = AdbHosts.INSTANCE.ownAddress(this.$host);
            if (inetAddressOwnAddress == null) {
                return CollectionsKt.emptyList();
            }
            final CoroutineContext context = get$context();
            return this.this$0.sweep(inetAddressOwnAddress, this.$ports, this.$skip, System.currentTimeMillis() + this.$budgetMs, new Function0() { // from class: com.wangzan101.mika.core.device.adb.NioPortScanner$openPorts$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(JobKt.isActive(context));
                }
            });
        }
    }

    @Override // com.wangzan101.mika.core.device.adb.LocalPortScanner
    public Object openPorts(String str, IntRange intRange, Set<Integer> set, long j, Continuation<? super List<Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, this, intRange, set, j, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlin.collections.IntIterator] */
    public final List<Integer> sweep(InetAddress addr, IntRange ports, Set<Integer> skip, long deadline, Function0<Boolean> active) throws IOException {
        boolean zFinishConnect;
        TreeSet treeSet = new TreeSet();
        ?? it = ports.iterator();
        Selector selectorOpen = Selector.open();
        try {
            Selector selector = selectorOpen;
            HashMap map = new HashMap();
            while (true) {
                try {
                    if ((!it.hasNext() && map.isEmpty()) || System.currentTimeMillis() >= deadline || !active.invoke().booleanValue()) {
                        break;
                    }
                    while (it.hasNext() && map.size() < this.concurrency) {
                        int iNextInt = it.nextInt();
                        if (!skip.contains(Integer.valueOf(iNextInt))) {
                            SocketChannel socketChannelOpen = SocketChannel.open();
                            try {
                                socketChannelOpen.configureBlocking(false);
                                try {
                                    if (socketChannelOpen.connect(new InetSocketAddress(addr, iNextInt))) {
                                        Intrinsics.checkNotNull(socketChannelOpen);
                                        if (!selfConnected(socketChannelOpen, iNextInt)) {
                                            treeSet.add(Integer.valueOf(iNextInt));
                                        }
                                        socketChannelOpen.close();
                                    } else {
                                        map.put(socketChannelOpen.register(selector, 8, Integer.valueOf(iNextInt)), Long.valueOf(System.currentTimeMillis()));
                                    }
                                } catch (IOException unused) {
                                    socketChannelOpen.close();
                                }
                            } catch (IOException unused2) {
                            }
                        }
                    }
                    selector.select(20L);
                    for (SelectionKey selectionKey : selector.selectedKeys()) {
                        SelectableChannel selectableChannelChannel = selectionKey.channel();
                        Intrinsics.checkNotNull(selectableChannelChannel, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
                        SocketChannel socketChannel = (SocketChannel) selectableChannelChannel;
                        try {
                            zFinishConnect = socketChannel.finishConnect();
                        } catch (IOException unused3) {
                            zFinishConnect = false;
                        }
                        if (zFinishConnect) {
                            Object objAttachment = selectionKey.attachment();
                            Intrinsics.checkNotNull(objAttachment, "null cannot be cast to non-null type kotlin.Int");
                            if (!selfConnected(socketChannel, ((Integer) objAttachment).intValue())) {
                                Object objAttachment2 = selectionKey.attachment();
                                Intrinsics.checkNotNull(objAttachment2, "null cannot be cast to non-null type kotlin.Int");
                                treeSet.add((Integer) objAttachment2);
                            }
                        }
                        map.remove(selectionKey);
                        selectionKey.cancel();
                        socketChannel.close();
                    }
                    selector.selectedKeys().clear();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        if (jCurrentTimeMillis - ((Number) entry.getValue()).longValue() > this.connectTimeoutMs) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                            linkedHashMap = linkedHashMap2;
                        } else {
                            linkedHashMap = linkedHashMap2;
                        }
                    }
                    for (SelectionKey selectionKey2 : linkedHashMap.keySet()) {
                        map.remove(selectionKey2);
                        selectionKey2.cancel();
                        selectionKey2.channel().close();
                    }
                } catch (Throwable th) {
                    for (Object obj : map.keySet()) {
                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                        SelectionKey selectionKey3 = (SelectionKey) obj;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            selectionKey3.channel().close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    throw th;
                }
            }
            for (Object obj2 : map.keySet()) {
                Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                SelectionKey selectionKey4 = (SelectionKey) obj2;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    NioPortScanner nioPortScanner = this;
                    selectionKey4.channel().close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(selectorOpen, null);
            return CollectionsKt.toList(treeSet);
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.closeFinally(selectorOpen, th4);
                throw th5;
            }
        }
    }

    private final boolean selfConnected(SocketChannel ch, int port) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NioPortScanner nioPortScanner = this;
            Socket socket = ch.socket();
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(socket.getLocalPort() == port && Intrinsics.areEqual(socket.getLocalAddress(), socket.getInetAddress())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    @Override // com.wangzan101.mika.core.device.adb.LocalPortScanner
    public boolean speaksAdbTls(String host, int port, int timeoutMs) {
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            InetSocketAddress inetSocketAddressOwnSocketAddress = AdbHosts.INSTANCE.ownSocketAddress(host, port);
            if (inetSocketAddressOwnSocketAddress == null) {
                return false;
            }
            Socket socket = new Socket();
            try {
                Socket socket2 = socket;
                socket2.connect(inetSocketAddressOwnSocketAddress, timeoutMs);
                if (socket2.getLocalPort() == port && Intrinsics.areEqual(socket2.getLocalAddress(), socket2.getInetAddress())) {
                    CloseableKt.closeFinally(socket, null);
                    return false;
                }
                socket2.setSoTimeout(timeoutMs);
                OutputStream outputStream = socket2.getOutputStream();
                outputStream.write(new AdbMessage(AdbMessage.CNXN, 16777217, 1048576, HOST_BANNER).encode());
                outputStream.flush();
                AdbMessage adbMessage = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, new DataInputStream(socket2.getInputStream()), 4096, false, 4, null);
                boolean z = adbMessage != null && adbMessage.getCommand() == 1397511251;
                CloseableKt.closeFinally(socket, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(socket, th);
                    throw th2;
                }
            }
            throw e;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: compiled from: LocalPortScan.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/NioPortScanner$Companion;", "", "<init>", "()V", "SELECT_MS", "", "HOST_BANNER", "", "getHOST_BANNER", "()[B", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] getHOST_BANNER() {
            return NioPortScanner.HOST_BANNER;
        }
    }

    static {
        byte[] bytes = "host::\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        HOST_BANNER = bytes;
    }
}
