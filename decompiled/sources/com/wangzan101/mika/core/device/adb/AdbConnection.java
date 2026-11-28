package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AdbConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0002'(BA\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001d\u001a\u00060\u0014R\u00020\u00002\u0006\u0010\u001e\u001a\u00020\tJ\u0012\u0010\u001f\u001a\u00060\u0014R\u00020\u00002\u0006\u0010 \u001a\u00020\tJ\b\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\b\u0012\u00060\u0014R\u00020\u00000\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbConnection;", "Ljava/io/Closeable;", "socket", "Ljava/net/Socket;", "input", "Ljava/io/DataInputStream;", "output", "Ljava/io/OutputStream;", "banner", "", "peerVersion", "", "peerMaxData", "timeoutMs", "<init>", "(Ljava/net/Socket;Ljava/io/DataInputStream;Ljava/io/OutputStream;Ljava/lang/String;III)V", "getBanner", "()Ljava/lang/String;", "streams", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/wangzan101/mika/core/device/adb/AdbConnection$AdbStream;", "nextId", "Ljava/util/concurrent/atomic/AtomicInteger;", AppsAfterTask.KEY_CLOSED, "", "reader", "Ljava/lang/Thread;", "isClosed", "()Z", "exec", "command", AbstractCircuitBreaker.PROPERTY_NAME, "destination", AppAfterTask.CLOSE, "", "send", "m", "Lcom/wangzan101/mika/core/device/adb/AdbMessage;", "readLoop", "AdbStream", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbConnection implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] EOF = new byte[0];
    private static final byte[] HOST_BANNER;
    private final String banner;
    private volatile boolean closed;
    private final DataInputStream input;
    private final AtomicInteger nextId;
    private final OutputStream output;
    private final int peerMaxData;
    private final int peerVersion;
    private final Thread reader;
    private final Socket socket;
    private final ConcurrentHashMap<Integer, AdbStream> streams;
    private final int timeoutMs;

    public /* synthetic */ AdbConnection(Socket socket, DataInputStream dataInputStream, OutputStream outputStream, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(socket, dataInputStream, outputStream, str, i, i2, i3);
    }

    private AdbConnection(Socket socket, DataInputStream dataInputStream, OutputStream outputStream, String str, int i, int i2, int i3) {
        this.socket = socket;
        this.input = dataInputStream;
        this.output = outputStream;
        this.banner = str;
        this.peerVersion = i;
        this.peerMaxData = i2;
        this.timeoutMs = i3;
        this.streams = new ConcurrentHashMap<>();
        this.nextId = new AtomicInteger(1);
        this.reader = ThreadsKt.thread$default(false, true, null, "adb-reader", 0, new Function0() { // from class: com.wangzan101.mika.core.device.adb.AdbConnection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbConnection.reader$lambda$0(this.f$0);
            }
        }, 21, null);
    }

    public final String getBanner() {
        return this.banner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$0(AdbConnection adbConnection) throws InterruptedException {
        adbConnection.readLoop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isClosed, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final AdbStream exec(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return open("exec:" + command);
    }

    public final AdbStream open(String destination) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (this.closed) {
            throw new IOException("adb connection closed");
        }
        AdbStream adbStream = new AdbStream(this.nextId.getAndIncrement());
        this.streams.put(Integer.valueOf(adbStream.getLocalId()), adbStream);
        int localId = adbStream.getLocalId();
        byte[] bytes = (destination + "\u0000").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        send(new AdbMessage(AdbMessage.OPEN, localId, 0, bytes));
        try {
            if (adbStream.getOpened$core().get(this.timeoutMs, TimeUnit.MILLISECONDS).booleanValue()) {
                return adbStream;
            }
            this.streams.remove(Integer.valueOf(adbStream.getLocalId()));
            throw new IOException("device refused '" + destination + "'");
        } catch (Exception e) {
            this.streams.remove(Integer.valueOf(adbStream.getLocalId()));
            throw new IOException("open '" + destination + "' timed out", e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.closed = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            AdbConnection adbConnection = this;
            this.socket.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Collection<AdbStream> collectionValues = this.streams.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AdbStream) it.next()).remoteClosed$core();
        }
        this.streams.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(AdbMessage m) {
        byte[] bArrEncode = m.encode();
        synchronized (this.output) {
            this.output.write(bArrEncode);
            this.output.flush();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void readLoop() throws InterruptedException {
        while (!this.closed) {
            try {
                AdbMessage adbMessage = AdbMessage.INSTANCE.read(this.input, 1048576, this.peerVersion < 16777217);
                if (adbMessage == null) {
                    break;
                }
                AdbStream adbStream = this.streams.get(Integer.valueOf(adbMessage.getArg1()));
                int command = adbMessage.getCommand();
                if (command != 1163086915) {
                    if (command != 1163154007) {
                        if (command == 1497451343 && adbStream != null) {
                            if (adbStream.getRemoteId() == 0) {
                                adbStream.setRemoteId$core(adbMessage.getArg0());
                                adbStream.getOpened$core().complete(true);
                            } else {
                                adbStream.getAcks().release();
                            }
                        }
                    } else if (adbStream != null) {
                        adbStream.getIncoming$core().put(adbMessage.getData());
                        send(new AdbMessage(AdbMessage.OKAY, adbStream.getLocalId(), adbStream.getRemoteId(), null, 8, null));
                    }
                } else if (adbStream != null) {
                    this.streams.remove(Integer.valueOf(adbStream.getLocalId()));
                    adbStream.getOpened$core().complete(false);
                    adbStream.remoteClosed$core();
                }
            } catch (IOException unused) {
            } catch (Throwable th) {
                close();
                throw th;
            }
        }
        close();
    }

    /* JADX INFO: compiled from: AdbConnection.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001d\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017J\r\u0010'\u001a\u00020!H\u0000¢\u0006\u0002\b(J\b\u0010)\u001a\u00020!H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbConnection$AdbStream;", "Ljava/io/Closeable;", "localId", "", "<init>", "(Lcom/wangzan101/mika/core/device/adb/AdbConnection;I)V", "getLocalId", "()I", "remoteId", "getRemoteId$core", "setRemoteId$core", "(I)V", "opened", "Ljava/util/concurrent/CompletableFuture;", "", "getOpened$core", "()Ljava/util/concurrent/CompletableFuture;", "acks", "Ljava/util/concurrent/Semaphore;", "getAcks$core", "()Ljava/util/concurrent/Semaphore;", "incoming", "Ljava/util/concurrent/LinkedBlockingQueue;", "", "getIncoming$core", "()Ljava/util/concurrent/LinkedBlockingQueue;", "remoteGone", "localClosed", "read", "readAll", "readText", "", "write", "", McpCategory.DATA, "inputStream", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "remoteClosed", "remoteClosed$core", AppAfterTask.CLOSE, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AdbStream implements Closeable {
        private volatile boolean localClosed;
        private final int localId;
        private volatile boolean remoteGone;
        private volatile int remoteId;
        private final CompletableFuture<Boolean> opened = new CompletableFuture<>();
        private final Semaphore acks = new Semaphore(0);
        private final LinkedBlockingQueue<byte[]> incoming = new LinkedBlockingQueue<>();

        public AdbStream(int i) {
            this.localId = i;
        }

        public final int getLocalId() {
            return this.localId;
        }

        /* JADX INFO: renamed from: getRemoteId$core, reason: from getter */
        public final int getRemoteId() {
            return this.remoteId;
        }

        public final void setRemoteId$core(int i) {
            this.remoteId = i;
        }

        public final CompletableFuture<Boolean> getOpened$core() {
            return this.opened;
        }

        /* JADX INFO: renamed from: getAcks$core, reason: from getter */
        public final Semaphore getAcks() {
            return this.acks;
        }

        public final LinkedBlockingQueue<byte[]> getIncoming$core() {
            return this.incoming;
        }

        public final byte[] read() throws InterruptedException {
            byte[] bArrTake = this.incoming.take();
            if (bArrTake != AdbConnection.EOF) {
                return bArrTake;
            }
            this.incoming.put(AdbConnection.EOF);
            return null;
        }

        public final byte[] readAll() throws InterruptedException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                byte[] bArr = read();
                if (bArr == null) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr);
            }
        }

        public final String readText() {
            return new String(readAll(), Charsets.UTF_8);
        }

        public final void write(byte[] data) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            int i = 0;
            while (i < data.length) {
                if (!this.remoteGone && !this.localClosed) {
                    int iMin = Math.min(AdbConnection.this.peerMaxData, data.length - i) + i;
                    AdbConnection.this.send(new AdbMessage(AdbMessage.WRTE, this.localId, this.remoteId, ArraysKt.copyOfRange(data, i, iMin)));
                    if (!this.acks.tryAcquire(AdbConnection.this.timeoutMs, TimeUnit.MILLISECONDS)) {
                        throw new IOException("write not acknowledged");
                    }
                    if (this.remoteGone) {
                        throw new IOException("stream closed");
                    }
                    i = iMin;
                } else {
                    throw new IOException("stream closed");
                }
            }
        }

        public final InputStream getInputStream() {
            return new InputStream() { // from class: com.wangzan101.mika.core.device.adb.AdbConnection$AdbStream$inputStream$1
                private byte[] buf = new byte[0];
                private int off;

                @Override // java.io.InputStream
                public int read() {
                    byte[] bArr = new byte[1];
                    if (read(bArr, 0, 1) < 0) {
                        return -1;
                    }
                    return bArr[0] & UByte.MAX_VALUE;
                }

                @Override // java.io.InputStream
                public int read(byte[] b, int o, int len) throws InterruptedException {
                    Intrinsics.checkNotNullParameter(b, "b");
                    if (len == 0) {
                        return 0;
                    }
                    while (true) {
                        int i = this.off;
                        byte[] bArr = this.buf;
                        if (i >= bArr.length) {
                            byte[] bArr2 = this.this$0.read();
                            if (bArr2 == null) {
                                return -1;
                            }
                            this.buf = bArr2;
                            this.off = 0;
                        } else {
                            int iMin = Math.min(len, bArr.length - i);
                            System.arraycopy(this.buf, this.off, b, o, iMin);
                            this.off += iMin;
                            return iMin;
                        }
                    }
                }
            };
        }

        public final void remoteClosed$core() throws InterruptedException {
            this.remoteGone = true;
            this.opened.complete(false);
            this.acks.release();
            this.incoming.put(AdbConnection.EOF);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws InterruptedException {
            if (this.localClosed) {
                return;
            }
            this.localClosed = true;
            if (!this.remoteGone && !AdbConnection.this.closed) {
                AdbConnection adbConnection = AdbConnection.this;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AdbStream adbStream = this;
                    adbConnection.send(new AdbMessage(AdbMessage.CLSE, this.localId, this.remoteId, null, 8, null));
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            AdbConnection.this.streams.remove(Integer.valueOf(this.localId));
            remoteClosed$core();
        }
    }

    /* JADX INFO: compiled from: AdbConnection.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fJ(\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0002J0\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbConnection$Companion;", "", "<init>", "()V", "EOF", "", "HOST_BANNER", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/core/device/adb/AdbConnection;", "host", "", "port", "", "tls", "Lcom/wangzan101/mika/core/device/adb/AdbTls;", "timeoutMs", "handshake", "plain", "Ljava/net/Socket;", "target", "Ljava/net/InetSocketAddress;", RunFacts.LEGACY_FINISH, "socket", "input", "Ljava/io/DataInputStream;", "out", "Ljava/io/OutputStream;", "cnxn", "Lcom/wangzan101/mika/core/device/adb/AdbMessage;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AdbConnection open$default(Companion companion, String str, int i, AdbTls adbTls, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = 10000;
            }
            return companion.open(str, i, adbTls, i2);
        }

        public final AdbConnection open(String host, int port, AdbTls tls, int timeoutMs) throws IOException {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(tls, "tls");
            InetSocketAddress inetSocketAddressOwnSocketAddress = AdbHosts.INSTANCE.ownSocketAddress(host, port);
            if (inetSocketAddressOwnSocketAddress == null) {
                throw new AdbConnectionException(AdbConnectionException.Reason.NOT_LOCAL, "refusing to connect to " + host + ": adb is only reachable on this device", null, 4, null);
            }
            Socket socket = new Socket();
            try {
                socket.setTcpNoDelay(true);
                socket.connect(inetSocketAddressOwnSocketAddress, timeoutMs);
                socket.setSoTimeout(timeoutMs);
                try {
                    return handshake(socket, inetSocketAddressOwnSocketAddress, tls, timeoutMs);
                } catch (Throwable th) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        socket.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    throw th;
                }
            } catch (IOException e) {
                socket.close();
                throw new AdbConnectionException(AdbConnectionException.Reason.CONNECT_FAILED, "cannot connect to " + host + ":" + port, e);
            }
        }

        private final AdbConnection handshake(Socket plain, InetSocketAddress target, AdbTls tls, int timeoutMs) throws Exception {
            AdbMessage adbMessage;
            OutputStream outputStream = plain.getOutputStream();
            outputStream.write(new AdbMessage(AdbMessage.CNXN, 16777217, 1048576, AdbConnection.HOST_BANNER).encode());
            outputStream.flush();
            AdbMessage adbMessage2 = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, new DataInputStream(plain.getInputStream()), 0, false, 6, null);
            if (adbMessage2 == null) {
                throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "device closed the connection", null, 4, null);
            }
            int command = adbMessage2.getCommand();
            if (command == 1213486401) {
                throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "device asks for legacy RSA auth (not a wireless-debugging port?)", null, 4, null);
            }
            if (command == 1314410051) {
                DataInputStream dataInputStream = new DataInputStream(plain.getInputStream());
                Intrinsics.checkNotNull(outputStream);
                return finish(plain, dataInputStream, outputStream, adbMessage2, timeoutMs);
            }
            if (command == 1397511251) {
                outputStream.write(new AdbMessage(AdbMessage.STLS, 16777216, 0, null, 8, null).encode());
                outputStream.flush();
                try {
                    SSLSocket sSLSocketWrap = tls.wrap(plain, target, true);
                    DataInputStream dataInputStream2 = new DataInputStream(sSLSocketWrap.getInputStream());
                    try {
                        adbMessage = AdbMessage.Companion.read$default(AdbMessage.INSTANCE, dataInputStream2, 0, false, 6, null);
                    } catch (SSLException e) {
                        throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "TLS rejected our certificate (key not paired, or another service took the handshake)", e);
                    } catch (IOException e2) {
                        if (e2 instanceof SocketTimeoutException) {
                            throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "no CNXN from device", e2);
                        }
                        adbMessage = null;
                    }
                    AdbMessage adbMessage3 = adbMessage;
                    if (adbMessage3 == null) {
                        throw new AdbConnectionException(AdbConnectionException.Reason.UNAUTHORIZED, "device closed the connection after TLS (key not paired?)", null, 4, null);
                    }
                    if (adbMessage3.getCommand() != 1314410051) {
                        throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "expected CNXN, got " + adbMessage3, null, 4, null);
                    }
                    OutputStream outputStream2 = sSLSocketWrap.getOutputStream();
                    Intrinsics.checkNotNullExpressionValue(outputStream2, "getOutputStream(...)");
                    return finish(sSLSocketWrap, dataInputStream2, outputStream2, adbMessage3, timeoutMs);
                } catch (IOException e3) {
                    throw new AdbConnectionException(AdbConnectionException.Reason.TLS_FAILED, "TLS handshake failed", e3);
                }
            }
            throw new AdbConnectionException(AdbConnectionException.Reason.PROTOCOL, "unexpected " + adbMessage2, null, 4, null);
        }

        private final AdbConnection finish(Socket socket, DataInputStream input, OutputStream out, AdbMessage cnxn, int timeoutMs) throws SocketException {
            socket.setSoTimeout(0);
            String strTrimEnd = StringsKt.trimEnd(new String(cnxn.getData(), Charsets.UTF_8), 0);
            int arg1 = cnxn.getArg1();
            return new AdbConnection(socket, input, out, strTrimEnd, cnxn.getArg0(), (1 > arg1 || arg1 >= 1048577) ? 4096 : cnxn.getArg1(), timeoutMs, null);
        }
    }

    static {
        byte[] bytes = "host::\u0000".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        HOST_BANNER = bytes;
    }
}
