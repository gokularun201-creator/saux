package com.wangzan101.mika.core.remote;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: HttpServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00128\b\u0002\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010&\u001a\u00020\u0015J\u0006\u0010'\u001a\u00020\u0015J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\"H\u0002J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u001eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u001c\u001a&\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e \u001f*\u0012\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e\u0018\u00010 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/remote/MiniHttpServer;", "", "bind", "Ljava/net/InetSocketAddress;", "handler", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "accept", "Lkotlin/Function2;", "Ljava/net/InetAddress;", "Lkotlin/ParameterName;", "name", "local", "remote", "", "maxConnections", "", "readTimeoutMs", "onError", "", "", "<init>", "(Ljava/net/InetSocketAddress;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IILkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "slots", "Ljava/util/concurrent/Semaphore;", AbstractCircuitBreaker.PROPERTY_NAME, "", "Ljava/net/Socket;", "kotlin.jvm.PlatformType", "", "server", "Ljava/net/ServerSocket;", "port", "getPort", "()I", RootControl.KEY_START, "stop", "acceptLoop", "s", "serve", "socket", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MiniHttpServer {
    public static final int MAX_BODY = 262144;
    public static final int MAX_HEAD = 16384;
    private final Function2<InetAddress, InetAddress, Boolean> accept;
    private final InetSocketAddress bind;
    private final Function1<HttpRequest, HttpResponse> handler;
    private final int maxConnections;
    private final Function1<Throwable, Unit> onError;
    private final Set<Socket> open;
    private final int readTimeoutMs;
    private final AtomicBoolean running;
    private volatile ServerSocket server;
    private final Semaphore slots;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, String> REASONS = MapsKt.mapOf(TuplesKt.to(200, "OK"), TuplesKt.to(201, "Created"), TuplesKt.to(202, "Accepted"), TuplesKt.to(400, "Bad Request"), TuplesKt.to(401, "Unauthorized"), TuplesKt.to(403, "Forbidden"), TuplesKt.to(404, "Not Found"), TuplesKt.to(405, "Method Not Allowed"), TuplesKt.to(406, "Not Acceptable"), TuplesKt.to(409, "Conflict"), TuplesKt.to(413, "Payload Too Large"), TuplesKt.to(415, "Unsupported Media Type"), TuplesKt.to(429, "Too Many Requests"), TuplesKt.to(431, "Request Header Fields Too Large"), TuplesKt.to(500, "Internal Server Error"), TuplesKt.to(503, "Service Unavailable"));

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(InetAddress inetAddress, InetAddress inetAddress2) {
        Intrinsics.checkNotNullParameter(inetAddress, "<unused var>");
        Intrinsics.checkNotNullParameter(inetAddress2, "<unused var>");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MiniHttpServer(InetSocketAddress bind, Function1<? super HttpRequest, HttpResponse> handler, Function2<? super InetAddress, ? super InetAddress, Boolean> accept, int i, int i2, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(bind, "bind");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.bind = bind;
        this.handler = handler;
        this.accept = accept;
        this.maxConnections = i;
        this.readTimeoutMs = i2;
        this.onError = onError;
        this.running = new AtomicBoolean(false);
        this.slots = new Semaphore(i);
        this.open = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public /* synthetic */ MiniHttpServer(InetSocketAddress inetSocketAddress, Function1 function1, Function2 function2, int i, int i2, Function1 function3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(inetSocketAddress, function1, (i3 & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.core.remote.MiniHttpServer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MiniHttpServer._init_$lambda$0((InetAddress) obj, (InetAddress) obj2));
            }
        } : function2, (i3 & 8) != 0 ? 16 : i, (i3 & 16) != 0 ? 30000 : i2, (i3 & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.remote.MiniHttpServer$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MiniHttpServer._init_$lambda$1((Throwable) obj);
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final int getPort() {
        ServerSocket serverSocket = this.server;
        if (serverSocket != null) {
            return serverSocket.getLocalPort();
        }
        return -1;
    }

    public final synchronized void start() {
        if (this.running.get()) {
            throw new IllegalStateException("already running".toString());
        }
        final ServerSocket serverSocket = new ServerSocket();
        serverSocket.setReuseAddress(true);
        try {
            serverSocket.bind(this.bind, 32);
            this.server = serverSocket;
            this.running.set(true);
            Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.core.remote.MiniHttpServer$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.acceptLoop(serverSocket);
                }
            }, "remote-accept");
            thread.setDaemon(true);
            thread.start();
        } catch (IOException e) {
            serverSocket.close();
            throw e;
        }
    }

    public final synchronized void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            MiniHttpServer miniHttpServer = this;
            ServerSocket serverSocket = this.server;
            if (serverSocket != null) {
                serverSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        this.server = null;
        Set<Socket> open = this.open;
        Intrinsics.checkNotNullExpressionValue(open, "open");
        for (Socket socket : open) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                MiniHttpServer miniHttpServer2 = this;
                socket.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        this.open.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(ServerSocket s) {
        while (this.running.get()) {
            try {
                final Socket socketAccept = s.accept();
                Function2<InetAddress, InetAddress, Boolean> function2 = this.accept;
                InetAddress localAddress = socketAccept.getLocalAddress();
                Intrinsics.checkNotNullExpressionValue(localAddress, "getLocalAddress(...)");
                InetAddress inetAddress = socketAccept.getInetAddress();
                Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
                if (!function2.invoke(localAddress, inetAddress).booleanValue()) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        MiniHttpServer miniHttpServer = this;
                        socketAccept.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                } else if (!this.slots.tryAcquire()) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        MiniHttpServer miniHttpServer2 = this;
                        socketAccept.setSoTimeout(2000);
                        Companion companion4 = INSTANCE;
                        OutputStream outputStream = socketAccept.getOutputStream();
                        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                        Companion.write$default(companion4, outputStream, HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 503, null, 2, null), true, false, 8, null);
                        socketAccept.close();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                } else {
                    Set<Socket> open = this.open;
                    Intrinsics.checkNotNullExpressionValue(open, "open");
                    open.add(socketAccept);
                    Thread thread = new Thread(new Runnable() { // from class: com.wangzan101.mika.core.remote.MiniHttpServer$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            MiniHttpServer.acceptLoop$lambda$11(this.f$0, socketAccept);
                        }
                    }, "remote-conn");
                    thread.setDaemon(true);
                    thread.start();
                }
            } catch (IOException e) {
                if (this.running.get()) {
                    this.onError.invoke(e);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acceptLoop$lambda$11(MiniHttpServer miniHttpServer, Socket socket) {
        try {
            Intrinsics.checkNotNull(socket);
            miniHttpServer.serve(socket);
        } finally {
            Set<Socket> open = miniHttpServer.open;
            Intrinsics.checkNotNullExpressionValue(open, "open");
            open.remove(socket);
            try {
                Result.Companion companion = Result.INSTANCE;
                socket.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            miniHttpServer.slots.release();
        }
    }

    private final void serve(Socket socket) {
        HttpResponse httpResponseEmpty$default;
        List listSplit$default;
        try {
            try {
                socket.setSoTimeout(this.readTimeoutMs);
                socket.setTcpNoDelay(true);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream());
                OutputStream outputStream = socket.getOutputStream();
                while (this.running.get()) {
                    try {
                        InetAddress inetAddress = socket.getInetAddress();
                        Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
                        HttpRequest request = INSTANCE.readRequest(bufferedInputStream, inetAddress, outputStream);
                        if (request == null) {
                            return;
                        }
                        try {
                            httpResponseEmpty$default = this.handler.invoke(request);
                        } catch (Exception e) {
                            this.onError.invoke(e);
                            httpResponseEmpty$default = HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 500, null, 2, null);
                        }
                        String strHeader = request.header("connection");
                        boolean z = false;
                        if (strHeader != null && (listSplit$default = StringsKt.split$default((CharSequence) strHeader, new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null)) != null) {
                            List list = listSplit$default;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (StringsKt.equals(StringsKt.trim((CharSequence) it.next()).toString(), AppAfterTask.CLOSE, true)) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        }
                        Companion companion = INSTANCE;
                        Intrinsics.checkNotNull(outputStream);
                        companion.write(outputStream, httpResponseEmpty$default, z, Intrinsics.areEqual(request.getMethod(), "HEAD"));
                        if (z) {
                            return;
                        }
                    } catch (HttpProtocolException e2) {
                        Companion companion2 = INSTANCE;
                        Intrinsics.checkNotNull(outputStream);
                        Companion.write$default(companion2, outputStream, HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, e2.getStatus(), null, 2, null), true, false, 8, null);
                        return;
                    }
                }
            } catch (IOException e3) {
                this.onError.invoke(e3);
            }
        } catch (SocketException | SocketTimeoutException unused) {
        }
    }

    /* JADX INFO: compiled from: HttpServer.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0002J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/remote/MiniHttpServer$Companion;", "", "<init>", "()V", "MAX_HEAD", "", "MAX_BODY", "readRequest", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "input", "Ljava/io/InputStream;", "remote", "Ljava/net/InetAddress;", "output", "Ljava/io/OutputStream;", "readHead", "", "readExactly", "", "n", "readLine", "readChunked", "REASONS", "", "write", "", "r", "Lcom/wangzan101/mika/core/remote/HttpResponse;", AppAfterTask.CLOSE, "", "headOnly", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ HttpRequest readRequest$default(Companion companion, InputStream inputStream, InetAddress inetAddress, OutputStream outputStream, int i, Object obj) {
            if ((i & 4) != 0) {
                outputStream = null;
            }
            return companion.readRequest(inputStream, inetAddress, outputStream);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x015c  */
        /* JADX WARN: Code duplicated, block: B:50:0x0162  */
        /* JADX WARN: Code duplicated, block: B:52:0x0173  */
        /* JADX WARN: Code duplicated, block: B:54:0x017d  */
        /* JADX WARN: Code duplicated, block: B:56:0x0184  */
        /* JADX WARN: Code duplicated, block: B:57:0x018c  */
        /* JADX WARN: Code duplicated, block: B:59:0x0196  */
        /* JADX WARN: Code duplicated, block: B:61:0x019c  */
        /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
        public final HttpRequest readRequest(InputStream input, InetAddress remote, OutputStream output) throws IOException {
            int i;
            byte[] bArr;
            Long longOrNull;
            long jLongValue;
            byte[] exactly;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(remote, "remote");
            String head = readHead(input);
            if (head == null) {
                return null;
            }
            int i2 = 0;
            List listSplit$default = StringsKt.split$default((CharSequence) head, new String[]{"\r\n"}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt.split$default((CharSequence) CollectionsKt.first(listSplit$default), new char[]{' '}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() != 3 || !StringsKt.startsWith$default((String) listSplit$default2.get(2), "HTTP/1.", false, 2, (Object) null)) {
                throw new HttpProtocolException(400, "bad request line");
            }
            HashMap map = new HashMap();
            for (String str : CollectionsKt.drop(listSplit$default, 1)) {
                String str2 = str;
                if (str2.length() != 0) {
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                    if (iIndexOf$default <= 0) {
                        throw new HttpProtocolException(400, "bad header");
                    }
                    String strSubstring = str.substring(i2, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String lowerCase = StringsKt.trim((CharSequence) strSubstring).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strSubstring2 = str.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String string = StringsKt.trim((CharSequence) strSubstring2).toString();
                    HashMap map2 = map;
                    String str3 = (String) map.get(lowerCase);
                    if (str3 != null) {
                        if (Intrinsics.areEqual(lowerCase, "content-length") && !Intrinsics.areEqual(str3, string)) {
                            throw new HttpProtocolException(400, "conflicting length");
                        }
                        if (!Intrinsics.areEqual(lowerCase, "content-length")) {
                            str3 = str3 + ", " + string;
                        }
                        if (str3 != null) {
                            string = str3;
                        }
                    }
                    map2.put(lowerCase, string);
                    i2 = 0;
                }
            }
            if (output != null && StringsKt.equals((String) map.get("expect"), "100-continue", true)) {
                byte[] bytes = "HTTP/1.1 100 Continue\r\n\r\n".getBytes(Charsets.ISO_8859_1);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                output.write(bytes);
                output.flush();
            }
            String str4 = (String) map.get("transfer-encoding");
            if (str4 != null) {
                String lowerCase2 = str4.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) "chunked", false, 2, (Object) null)) {
                    exactly = readChunked(input);
                } else if (map.get("content-length") != null) {
                    Object obj = map.get("content-length");
                    Intrinsics.checkNotNull(obj);
                    longOrNull = StringsKt.toLongOrNull((String) obj);
                    if (longOrNull != null) {
                        throw new HttpProtocolException(400, "bad length");
                    }
                    jLongValue = longOrNull.longValue();
                    if (jLongValue >= 0) {
                        throw new HttpProtocolException(400, "bad length");
                    }
                    if (jLongValue <= 262144) {
                        throw new HttpProtocolException(413, "body too large");
                    }
                    exactly = readExactly(input, (int) jLongValue);
                } else {
                    i = 0;
                    bArr = new byte[0];
                }
                bArr = exactly;
                i = 0;
            } else if (map.get("content-length") != null) {
                Object obj2 = map.get("content-length");
                Intrinsics.checkNotNull(obj2);
                longOrNull = StringsKt.toLongOrNull((String) obj2);
                if (longOrNull != null) {
                    throw new HttpProtocolException(400, "bad length");
                }
                jLongValue = longOrNull.longValue();
                if (jLongValue >= 0) {
                    throw new HttpProtocolException(400, "bad length");
                }
                if (jLongValue <= 262144) {
                    throw new HttpProtocolException(413, "body too large");
                }
                exactly = readExactly(input, (int) jLongValue);
                bArr = exactly;
                i = 0;
            } else {
                i = 0;
                bArr = new byte[0];
            }
            String str5 = (String) listSplit$default2.get(1);
            return new HttpRequest((String) listSplit$default2.get(i), StringsKt.substringBefore$default(str5, '?', (String) null, 2, (Object) null), map, bArr, remote, StringsKt.substringAfter(str5, '?', ""), null, null, 192, null);
        }

        private final String readHead(InputStream input) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {13, 10, 13, 10};
            while (true) {
                int i = 0;
                while (true) {
                    if (i < 4) {
                        int i2 = input.read();
                        if (i2 < 0) {
                            if (byteArrayOutputStream.size() == 0) {
                                return null;
                            }
                            throw new HttpProtocolException(400, "truncated head");
                        }
                        if (byteArrayOutputStream.size() != 0 || (i2 != 13 && i2 != 10)) {
                            byteArrayOutputStream.write(i2);
                            if (byteArrayOutputStream.size() > 16384) {
                                throw new HttpProtocolException(431, "head too large");
                            }
                            byte b = (byte) i2;
                            if (b == bArr[i]) {
                                i++;
                            } else if (b == bArr[0]) {
                                i = 1;
                            }
                        }
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                        return new String(byteArray, 0, byteArrayOutputStream.size() - 4, Charsets.ISO_8859_1);
                    }
                }
            }
        }

        private final byte[] readExactly(InputStream input, int n) throws IOException {
            byte[] bArr = new byte[n];
            int i = 0;
            while (i < n) {
                int i2 = input.read(bArr, i, n - i);
                if (i2 < 0) {
                    throw new HttpProtocolException(400, "truncated body");
                }
                i += i2;
            }
            return bArr;
        }

        private final String readLine(InputStream input) throws IOException {
            StringBuilder sb = new StringBuilder();
            do {
                int i = input.read();
                if (i < 0) {
                    throw new HttpProtocolException(400, "truncated chunk");
                }
                if (i == 10) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return StringsKt.trimEnd(string, CharUtils.CR);
                }
                sb.append((char) i);
            } while (sb.length() <= 1024);
            throw new HttpProtocolException(400, "chunk line too long");
        }

        private final byte[] readChunked(InputStream input) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(readLine(input), ';', (String) null, 2, (Object) null)).toString(), 16);
                if (intOrNull == null) {
                    throw new HttpProtocolException(400, "bad chunk");
                }
                int iIntValue = intOrNull.intValue();
                if (iIntValue < 0 || iIntValue > 262144 - byteArrayOutputStream.size()) {
                    throw new HttpProtocolException(413, "body too large");
                }
                if (iIntValue == 0) {
                    while (readLine(input).length() > 0) {
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    return byteArray;
                }
                byteArrayOutputStream.write(readExactly(input, iIntValue));
                readLine(input);
            }
        }

        public static /* synthetic */ void write$default(Companion companion, OutputStream outputStream, HttpResponse httpResponse, boolean z, boolean z2, int i, Object obj) throws IOException {
            if ((i & 8) != 0) {
                z2 = false;
            }
            companion.write(outputStream, httpResponse, z, z2);
        }

        public final void write(OutputStream output, HttpResponse r, boolean close, boolean headOnly) throws IOException {
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(r, "r");
            int status = r.getStatus();
            String str = (String) MiniHttpServer.REASONS.get(Integer.valueOf(r.getStatus()));
            if (str == null) {
                str = "Status";
            }
            StringBuilder sb = new StringBuilder("HTTP/1.1 " + status + StringUtils.SPACE + str + "\r\n");
            for (Map.Entry<String, String> entry : r.getHeaders().entrySet()) {
                sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\r\n");
            }
            sb.append("Content-Length: ").append(r.getBody().length).append("\r\nCache-Control: no-store\r\n");
            if (close) {
                sb.append("Connection: close\r\n");
            }
            sb.append("\r\n");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            output.write(bytes);
            if (!headOnly) {
                output.write(r.getBody());
            }
            output.flush();
        }
    }
}
