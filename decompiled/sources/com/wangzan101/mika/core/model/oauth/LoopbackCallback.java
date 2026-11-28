package com.wangzan101.mika.core.model.oauth;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.adb.OwnListeningPorts;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: LoopbackCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001$B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bJv\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122 \b\u0002\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\u0004\u0012\u00020\u00150\u00142.\u0010\u0016\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J0\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/LoopbackCallback;", "Ljava/io/Closeable;", "server", "Ljava/net/ServerSocket;", "<init>", "(Ljava/net/ServerSocket;)V", "port", "", "getPort", "()I", "redirectUri", "", "getRedirectUri", "()Ljava/lang/String;", "host", "await", "", "timeoutMs", "", "accept", "Lkotlin/Function1;", "", "page", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "respond", "out", "Ljava/io/OutputStream;", "code", HelperHandoff.KEY_REASON, "type", "body", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoopbackCallback implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String HOST = "127.0.0.1";
    public static final String PATH = "/auth/callback";
    private static final int POLL_MS = 300;
    private static final int READ_TIMEOUT_MS = 5000;
    private final ServerSocket server;

    public /* synthetic */ LoopbackCallback(ServerSocket serverSocket, DefaultConstructorMarker defaultConstructorMarker) {
        this(serverSocket);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean await$lambda$0(Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    private LoopbackCallback(ServerSocket serverSocket) {
        this.server = serverSocket;
        OwnListeningPorts.INSTANCE.add(serverSocket.getLocalPort());
    }

    public final int getPort() {
        return this.server.getLocalPort();
    }

    public final String getRedirectUri() {
        return redirectUri("127.0.0.1");
    }

    public final String redirectUri(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return "http://" + host + ":" + getPort() + PATH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object await$default(LoopbackCallback loopbackCallback, long j, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.model.oauth.LoopbackCallback$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(LoopbackCallback.await$lambda$0((Map) obj2));
                }
            };
        }
        return loopbackCallback.await(j, function1, function2, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.oauth.LoopbackCallback$await$3, reason: invalid class name */
    /* JADX INFO: compiled from: LoopbackCallback.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.oauth.LoopbackCallback$await$3", f = "LoopbackCallback.kt", i = {0}, l = {66}, m = "invokeSuspend", n = {"params"}, s = {"L$1"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends String>>, Object> {
        final /* synthetic */ Function1<Map<String, String>, Boolean> $accept;
        final /* synthetic */ Function2<Map<String, String>, Continuation<? super String>, Object> $page;
        final /* synthetic */ long $timeoutMs;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ LoopbackCallback this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(long j, LoopbackCallback loopbackCallback, Function1<? super Map<String, String>, Boolean> function1, Function2<? super Map<String, String>, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
            this.this$0 = loopbackCallback;
            this.$accept = function1;
            this.$page = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$timeoutMs, this.this$0, this.$accept, this.$page, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, String>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            int i;
            String str;
            Socket socketAccept;
            String line;
            String line2;
            String str2;
            Object objM9749constructorimpl;
            Map<String, String> map;
            OutputStream outputStream;
            String str3;
            String str4;
            int i2;
            Object objInvoke;
            LoopbackCallback loopbackCallback;
            Throwable th;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            int i4 = 1;
            String str5 = null;
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long jCurrentTimeMillis = System.currentTimeMillis() + this.$timeoutMs;
                this.this$0.server.setSoTimeout(300);
                while (System.currentTimeMillis() < jCurrentTimeMillis) {
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    try {
                        socketAccept = this.this$0.server.accept();
                        LoopbackCallback loopbackCallback2 = this.this$0;
                        Function1<Map<String, String>, Boolean> function1 = this.$accept;
                        Function2<Map<String, String>, Continuation<? super String>, Object> function2 = this.$page;
                        try {
                            Socket socket = socketAccept;
                            socket.setSoTimeout(5000);
                            InputStream inputStream = socket.getInputStream();
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.ISO_8859_1);
                            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                            try {
                                line = bufferedReader.readLine();
                            } catch (IOException unused) {
                                line = str5;
                            }
                            if (line == null) {
                                i = i4;
                            } else {
                                do {
                                    try {
                                        line2 = bufferedReader.readLine();
                                    } catch (IOException unused2) {
                                        line2 = str5;
                                    }
                                    str2 = line2;
                                    if (str2 == null) {
                                        break;
                                    }
                                } while (str2.length() != 0);
                                String str6 = line;
                                char[] cArr = new char[i4];
                                cArr[0] = ' ';
                                List listSplit$default = StringsKt.split$default((CharSequence) str6, cArr, false, 0, 6, (Object) null);
                                String str7 = (String) CollectionsKt.getOrNull(listSplit$default, i4);
                                if (str7 == null) {
                                    str7 = "";
                                }
                                String strSubstringBefore$default = StringsKt.substringBefore$default(str7, '?', str5, 2, (Object) str5);
                                if (!Intrinsics.areEqual(CollectionsKt.firstOrNull(listSplit$default), "GET") || !Intrinsics.areEqual(strSubstringBefore$default, LoopbackCallback.PATH)) {
                                    i = 1;
                                    OutputStream outputStream2 = socket.getOutputStream();
                                    Intrinsics.checkNotNullExpressionValue(outputStream2, "getOutputStream(...)");
                                    loopbackCallback2.respond(outputStream2, 404, "Not Found", "text/plain", "Not Found");
                                } else {
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        objM9749constructorimpl = Result.m9749constructorimpl(LoopbackCallback.INSTANCE.parseQuery(StringsKt.substringAfter(str7, '?', "")));
                                    } catch (Throwable th3) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                    }
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                        objM9749constructorimpl = null;
                                    }
                                    map = (Map) objM9749constructorimpl;
                                    if (map != null && function1.invoke(map).booleanValue()) {
                                        outputStream = socket.getOutputStream();
                                        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                                        str3 = "OK";
                                        str4 = "text/html; charset=utf-8";
                                        this.L$0 = socketAccept;
                                        this.L$1 = map;
                                        this.L$2 = "text/html; charset=utf-8";
                                        this.L$3 = "OK";
                                        this.L$4 = outputStream;
                                        this.L$5 = loopbackCallback2;
                                        i2 = 200;
                                        this.I$0 = 200;
                                        this.label = 1;
                                        objInvoke = function2.invoke(map, this);
                                        if (objInvoke == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        loopbackCallback = loopbackCallback2;
                                    }
                                    i = 1;
                                    OutputStream outputStream3 = socket.getOutputStream();
                                    Intrinsics.checkNotNullExpressionValue(outputStream3, "getOutputStream(...)");
                                    loopbackCallback2.respond(outputStream3, 400, "Bad Request", "text/plain", "Bad Request");
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            str = null;
                            CloseableKt.closeFinally(socketAccept, null);
                        } catch (Throwable th4) {
                            th = th4;
                            th2 = th;
                            throw th2;
                        }
                    } catch (SocketTimeoutException unused3) {
                        i = i4;
                        str = str5;
                    } catch (IOException unused4) {
                        return str5;
                    }
                    str5 = str;
                    i4 = i;
                }
                return str5;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = this.I$0;
            loopbackCallback = (LoopbackCallback) this.L$5;
            outputStream = (OutputStream) this.L$4;
            str3 = (String) this.L$3;
            str4 = (String) this.L$2;
            Map<String, String> map2 = (Map) this.L$1;
            Closeable closeable = (Closeable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i2 = i5;
                socketAccept = closeable;
                map = map2;
                objInvoke = obj;
            } catch (Throwable th5) {
                th = th5;
                socketAccept = closeable;
                th2 = th;
                try {
                    throw th2;
                } catch (Throwable th6) {
                    CloseableKt.closeFinally(socketAccept, th2);
                    throw th6;
                }
            }
            loopbackCallback.respond(outputStream, i2, str3, str4, (String) objInvoke);
            CloseableKt.closeFinally(socketAccept, null);
            return map;
        }
    }

    public final Object await(long j, Function1<? super Map<String, String>, Boolean> function1, Function2<? super Map<String, String>, ? super Continuation<? super String>, ? extends Object> function2, Continuation<? super Map<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(j, this, function1, function2, null), continuation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        OwnListeningPorts.INSTANCE.remove(this.server.getLocalPort());
        try {
            Result.Companion companion = Result.INSTANCE;
            LoopbackCallback loopbackCallback = this;
            this.server.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void respond(OutputStream out, int code, String reason, String type, String body) {
        byte[] bytes = body.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String str = "HTTP/1.1 " + code + StringUtils.SPACE + reason + "\r\nContent-Type: " + type + "\r\nContent-Length: " + bytes.length + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n";
        try {
            Result.Companion companion = Result.INSTANCE;
            LoopbackCallback loopbackCallback = this;
            byte[] bytes2 = str.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            out.write(bytes2);
            out.write(bytes);
            out.flush();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: LoopbackCallback.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\bJ\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/model/oauth/LoopbackCallback$Companion;", "", "<init>", "()V", "HOST", "", "PATH", "POLL_MS", "", "READ_TIMEOUT_MS", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/core/model/oauth/LoopbackCallback;", "port", "parseQuery", "", SearchIntents.EXTRA_QUERY, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ LoopbackCallback open$default(Companion companion, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return companion.open(i);
        }

        public final LoopbackCallback open(int port) {
            return new LoopbackCallback(new ServerSocket(port, 4, InetAddress.getByName("127.0.0.1")), null);
        }

        public final Map<String, String> parseQuery(String query) {
            Intrinsics.checkNotNullParameter(query, "query");
            List listSplit$default = StringsKt.split$default((CharSequence) query, new char[]{Typography.amp}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList<String> arrayList2 = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (String str : arrayList2) {
                Pair pair = TuplesKt.to(URLDecoder.decode(StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null), "UTF-8"), URLDecoder.decode(StringsKt.substringAfter(str, '=', ""), "UTF-8"));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return linkedHashMap;
        }
    }
}
