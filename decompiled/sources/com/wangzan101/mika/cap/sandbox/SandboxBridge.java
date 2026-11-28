package com.wangzan101.mika.cap.sandbox;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: SandboxBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B£\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012H\u0010\u0006\u001aD\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012,\b\u0002\u0010\u000f\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0013\u001a\u00020\u0014R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RR\u0010\u0006\u001aD\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u000f\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxBridge;", "", "onProgress", "Lkotlin/Function1;", "", "", "onShare", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "sandboxPath", "Lkotlin/coroutines/Continuation;", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "onPhone", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function3;", AbstractCircuitBreaker.PROPERTY_NAME, "Lcom/wangzan101/mika/cap/sandbox/SandboxBridge$Session;", "Session", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxBridge {
    public static final int $stable = 8;
    private final Function0<JsonObject> info;
    private final Function3<String, JsonObject, Continuation<? super JsonObject>, Object> onPhone;
    private final Function1<String, Unit> onProgress;
    private final Function3<String, String, Continuation<? super String>, Object> onShare;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxBridge(Function1<? super String, Unit> onProgress, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> onShare, Function0<JsonObject> info, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onShare, "onShare");
        Intrinsics.checkNotNullParameter(info, "info");
        this.onProgress = onProgress;
        this.onShare = onShare;
        this.info = info;
        this.onPhone = function3;
    }

    public /* synthetic */ SandboxBridge(Function1 function1, Function3 function3, Function0 function0, Function3 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function3, (i & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxBridge$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SandboxBridge._init_$lambda$0();
            }
        } : function0, (i & 8) != 0 ? null : function4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject _init_$lambda$0() {
        return new JsonObject(MapsKt.emptyMap());
    }

    public final Session open() {
        SecureRandom secureRandom = new SecureRandom();
        char[] cArr = new char[16];
        for (int i = 0; i < 16; i++) {
            cArr[i] = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(secureRandom.nextInt(62));
        }
        String strConcat = "mika-bridge-".concat(new String(cArr));
        Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
        byte[] bArr = new byte[32];
        secureRandom.nextBytes(bArr);
        String strEncodeToString = encoderWithoutPadding.encodeToString(bArr);
        Intrinsics.checkNotNull(strEncodeToString);
        return new Session(strConcat, strEncodeToString, new LocalServerSocket(strConcat), this.onProgress, this.onShare, this.info, this.onPhone);
    }

    /* JADX INFO: compiled from: SandboxBridge.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012*\u0010\n\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012*\u0010\u0011\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010'\u001a\u00020\tH\u0002J\u0010\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\u001cH\u0002J \u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0082@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u0003H\u0002J\b\u00103\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\n\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0011\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\u001a\u001a&\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c \u001d*\u0012\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u001c0\u001c\u0018\u00010\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxBridge$Session;", "Ljava/io/Closeable;", "name", "", HelperHandoff.KEY_TOKEN, "server", "Landroid/net/LocalServerSocket;", "onProgress", "Lkotlin/Function1;", "", "onShare", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "info", "Lkotlin/Function0;", "Lkotlinx/serialization/json/JsonObject;", "onPhone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/LocalServerSocket;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getName", "()Ljava/lang/String;", "getToken", "Lkotlin/jvm/functions/Function3;", AppsAfterTask.KEY_CLOSED, "", "clients", "", "Landroid/net/LocalSocket;", "kotlin.jvm.PlatformType", "", "gate", "Lcom/wangzan101/mika/cap/sandbox/ProgressGate;", "work", "Lkotlinx/coroutines/CoroutineScope;", "phoneLock", "Lkotlinx/coroutines/sync/Mutex;", "acceptor", "Ljava/lang/Thread;", "acceptLoop", "serve", "s", "share", "path", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phone", "tool", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_PROGRESS, "text", AppAfterTask.CLOSE, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Session implements Closeable {
        public static final int $stable = 8;
        private final Thread acceptor;
        private final Set<LocalSocket> clients;
        private volatile boolean closed;
        private final ProgressGate gate;
        private final Function0<JsonObject> info;
        private final String name;
        private final Function3<String, JsonObject, Continuation<? super JsonObject>, Object> onPhone;
        private final Function1<String, Unit> onProgress;
        private final Function3<String, String, Continuation<? super String>, Object> onShare;
        private final Mutex phoneLock;
        private final LocalServerSocket server;
        private final String token;
        private final CoroutineScope work;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(String name, String token, LocalServerSocket server, Function1<? super String, Unit> onProgress, Function3<? super String, ? super String, ? super Continuation<? super String>, ? extends Object> onShare, Function0<JsonObject> info, Function3<? super String, ? super JsonObject, ? super Continuation<? super JsonObject>, ? extends Object> function3) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(server, "server");
            Intrinsics.checkNotNullParameter(onProgress, "onProgress");
            Intrinsics.checkNotNullParameter(onShare, "onShare");
            Intrinsics.checkNotNullParameter(info, "info");
            this.name = name;
            this.token = token;
            this.server = server;
            this.onProgress = onProgress;
            this.onShare = onShare;
            this.info = info;
            this.onPhone = function3;
            this.clients = Collections.synchronizedSet(new LinkedHashSet());
            this.gate = new ProgressGate(0L, null, 3, null);
            this.work = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
            this.phoneLock = MutexKt.Mutex$default(false, 1, null);
            this.acceptor = ThreadsKt.thread$default(false, true, null, "mika-bridge-accept", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SandboxBridge.Session.acceptor$lambda$0(this.f$0);
                }
            }, 21, null);
        }

        public final String getName() {
            return this.name;
        }

        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit acceptor$lambda$0(Session session) {
            session.acceptLoop();
            return Unit.INSTANCE;
        }

        private final void acceptLoop() {
            Object objM9749constructorimpl;
            while (!this.closed) {
                try {
                    final LocalSocket localSocketAccept = this.server.accept();
                    if (this.closed) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Session session = this;
                            localSocketAccept.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            return;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Session session2 = this;
                        objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(localSocketAccept.getPeerCredentials().getUid()));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    Integer num = (Integer) objM9749constructorimpl;
                    int iMyUid = Process.myUid();
                    if (num == null || num.intValue() != iMyUid || this.clients.size() >= 4) {
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Session session3 = this;
                            localSocketAccept.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                    } else {
                        try {
                            Result.Companion companion7 = Result.INSTANCE;
                            Session session4 = this;
                            localSocketAccept.setSoTimeout(30000);
                            Result.m9749constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion8 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th4));
                        }
                        Set<LocalSocket> clients = this.clients;
                        Intrinsics.checkNotNullExpressionValue(clients, "clients");
                        clients.add(localSocketAccept);
                        ThreadsKt.thread$default(false, true, null, "mika-bridge-conn", 0, new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SandboxBridge$Session$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SandboxBridge.Session.acceptLoop$lambda$5(this.f$0, localSocketAccept);
                            }
                        }, 21, null);
                    }
                } catch (IOException unused) {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit acceptLoop$lambda$5(Session session, LocalSocket localSocket) {
            Intrinsics.checkNotNull(localSocket);
            session.serve(localSocket);
            return Unit.INSTANCE;
        }

        private final void serve(LocalSocket s) {
            BridgeReply bridgeReply;
            try {
                try {
                    InputStream inputStream = s.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                    OutputStream outputStream = s.getOutputStream();
                    while (!this.closed) {
                        BridgeProtocol.Line line$default = BridgeProtocol.readLine$default(BridgeProtocol.INSTANCE, bufferedInputStream, 0, 2, null);
                        if (Intrinsics.areEqual(line$default, BridgeProtocol.Line.End.INSTANCE)) {
                            break;
                        }
                        if (Intrinsics.areEqual(line$default, BridgeProtocol.Line.TooLarge.INSTANCE)) {
                            bridgeReply = new BridgeReply("{\"ok\":false,\"error\":\"too_large\"}", true);
                        } else {
                            if (!(line$default instanceof BridgeProtocol.Line.Text)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bridgeReply = (BridgeReply) BuildersKt__BuildersKt.runBlocking$default(null, new SandboxBridge$Session$serve$reply$1(line$default, this, null), 1, null);
                        }
                        byte[] bytes = (bridgeReply.getJson() + StringUtils.LF).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        outputStream.flush();
                        if (bridgeReply.getClose()) {
                            break;
                        }
                    }
                    Set<LocalSocket> clients = this.clients;
                    Intrinsics.checkNotNullExpressionValue(clients, "clients");
                    clients.remove(s);
                    Result.Companion companion = Result.INSTANCE;
                    Session session = this;
                    s.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } catch (IOException unused) {
                Set<LocalSocket> clients2 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients2, "clients");
                clients2.remove(s);
                Result.Companion companion3 = Result.INSTANCE;
                s.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (CancellationException unused2) {
                Set<LocalSocket> clients3 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients3, "clients");
                clients3.remove(s);
                Result.Companion companion4 = Result.INSTANCE;
                s.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Set<LocalSocket> clients4 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients4, "clients");
                clients4.remove(s);
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    s.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object share(String str, String str2, Continuation<? super String> continuation) {
            if (!this.closed) {
                return BuildersKt__Builders_commonKt.async$default(this.work, null, null, new SandboxBridge$Session$share$2(this, str, str2, null), 3, null).await(continuation);
            }
            throw new CancellationException("bridge session closed");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object phone(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
            if (this.closed) {
                throw new CancellationException("bridge session closed");
            }
            Function3<String, JsonObject, Continuation<? super JsonObject>, Object> function3 = this.onPhone;
            if (function3 != null) {
                return BuildersKt__Builders_commonKt.async$default(this.work, null, null, new SandboxBridge$Session$phone$2(this, function3, str, jsonObject, null), 3, null).await(continuation);
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", LazyPhoneScreen.PHONE_UNAVAILABLE);
            return jsonObjectBuilder.build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean progress(String text) {
            if (this.closed || !this.gate.offer()) {
                return false;
            }
            this.onProgress.invoke(text);
            return true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws InterruptedException {
            List<LocalSocket> list;
            if (this.closed) {
                return;
            }
            this.closed = true;
            CoroutineScopeKt.cancel$default(this.work, null, 1, null);
            long jCurrentTimeMillis = System.currentTimeMillis() + 1000;
            while (this.acceptor.isAlive() && System.currentTimeMillis() < jCurrentTimeMillis) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Session session = this;
                    LocalSocket localSocket = new LocalSocket();
                    try {
                        localSocket.connect(new LocalSocketAddress(this.name));
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(localSocket, null);
                        Result.m9749constructorimpl(Unit.INSTANCE);
                        this.acceptor.join(50L);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(localSocket, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Session session2 = this;
                this.server.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th4));
            }
            Set<LocalSocket> clients = this.clients;
            Intrinsics.checkNotNullExpressionValue(clients, "clients");
            synchronized (clients) {
                Set<LocalSocket> clients2 = this.clients;
                Intrinsics.checkNotNullExpressionValue(clients2, "clients");
                list = CollectionsKt.toList(clients2);
            }
            for (LocalSocket localSocket2 : list) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    Session session3 = this;
                    localSocket2.shutdownInput();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th5));
                }
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    Session session4 = this;
                    localSocket2.close();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th6));
                }
            }
        }
    }
}
