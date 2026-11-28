package com.wangzan101.mika.about;

import android.net.Network;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: ProxiedApkDownload.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J>\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/about/ProxiedApkDownload;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lokhttp3/OkHttpClient;Lkotlinx/coroutines/CoroutineScope;)V", "job", "Lkotlinx/coroutines/Job;", NotificationCompat.CATEGORY_CALL, "Lokhttp3/Call;", "target", "Ljava/io/File;", "bytes", "", "total", RootControl.KEY_START, "", "sources", "", "", "file", "wifi", "Landroid/net/Network;", "verify", "Lkotlin/Function1;", "state", "Lcom/wangzan101/mika/about/ApkDownloadState;", "cancel", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProxiedApkDownload {
    private static final String PART = ".part";
    private volatile long bytes;
    private volatile Call call;
    private final OkHttpClient http;
    private volatile Job job;
    private final CoroutineScope scope;
    private volatile File target;
    private volatile long total;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ProxiedApkDownload(OkHttpClient http, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.http = http;
        this.scope = scope;
        this.total = -1L;
    }

    public /* synthetic */ ProxiedApkDownload(OkHttpClient okHttpClient, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(okHttpClient, (i & 2) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void start$default(ProxiedApkDownload proxiedApkDownload, List list, File file, Network network, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            network = null;
        }
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProxiedApkDownload.start$lambda$0((File) obj2);
                }
            };
        }
        proxiedApkDownload.start(list, file, network, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$0(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0042 A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0019, B:7:0x0028, B:10:0x0044, B:9:0x0042, B:13:0x0068, B:14:0x0073), top: B:18:0x0001 }] */
    public final synchronized void start(List<String> sources, File file, final Network wifi, Function1<? super File, Unit> verify) {
        OkHttpClient okHttpClientWifiBoundClient$app_release;
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(verify, "verify");
        if (sources.isEmpty()) {
            throw new IllegalArgumentException("no download source".toString());
        }
        cancel();
        this.target = file;
        this.bytes = 0L;
        this.total = -1L;
        if (wifi != null) {
            Companion companion = INSTANCE;
            OkHttpClient okHttpClient = this.http;
            SocketFactory socketFactory = wifi.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getSocketFactory(...)");
            okHttpClientWifiBoundClient$app_release = companion.wifiBoundClient$app_release(okHttpClient, socketFactory, new Dns() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$start$client$1$1
                @Override // okhttp3.Dns
                public List<InetAddress> lookup(String hostname) throws UnknownHostException {
                    Intrinsics.checkNotNullParameter(hostname, "hostname");
                    InetAddress[] allByName = wifi.getAllByName(hostname);
                    Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(...)");
                    return ArraysKt.toList(allByName);
                }
            });
            if (okHttpClientWifiBoundClient$app_release == null) {
                okHttpClientWifiBoundClient$app_release = this.http;
            }
        } else {
            okHttpClientWifiBoundClient$app_release = this.http;
        }
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new ProxiedApkDownload$start$download$1(sources, this, okHttpClientWifiBoundClient$app_release, file, verify, null), 1, null);
        this.job = jobLaunch$default;
        jobLaunch$default.start();
    }

    public final synchronized ApkDownloadState state(File file) {
        ApkDownloadState apkDownloadState;
        Intrinsics.checkNotNullParameter(file, "file");
        Job job = this.job;
        if (job != null && job.isActive() && Intrinsics.areEqual(this.target, file)) {
            apkDownloadState = new ApkDownloadState(DownloadPhase.Downloading, this.bytes, this.total);
        } else {
            apkDownloadState = file.isFile() ? new ApkDownloadState(DownloadPhase.Ready, file.length(), file.length()) : new ApkDownloadState(DownloadPhase.Failed, 0L, 0L, 6, null);
        }
        return apkDownloadState;
    }

    public final synchronized void cancel() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
        this.job = null;
        this.call = null;
        File file = this.target;
        if (file != null) {
            new File(file.getPath() + PART).delete();
        }
    }

    /* JADX INFO: compiled from: ProxiedApkDownload.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJV\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00142\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0\u0017H\u0086@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/about/ProxiedApkDownload$Companion;", "", "<init>", "()V", "PART", "", "wifiBoundClient", "Lokhttp3/OkHttpClient;", ProxyConfig.MATCH_HTTP, "sockets", "Ljavax/net/SocketFactory;", "dns", "Lokhttp3/Dns;", "wifiBoundClient$app_release", "fetch", "", ImagesContract.URL, "file", "Ljava/io/File;", "onCall", "Lkotlin/Function1;", "Lokhttp3/Call;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function2;", "", "(Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/io/File;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OkHttpClient wifiBoundClient$app_release(final OkHttpClient http, SocketFactory sockets, Dns dns) {
            Intrinsics.checkNotNullParameter(http, "http");
            Intrinsics.checkNotNullParameter(sockets, "sockets");
            Intrinsics.checkNotNullParameter(dns, "dns");
            final ProxySelector proxySelector = http.proxySelector();
            return http.newBuilder().proxy(null).proxySelector(new ProxySelector() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$Companion$wifiBoundClient$selector$1
                @Override // java.net.ProxySelector
                public List<Proxy> select(URI uri) {
                    List<Proxy> listSelect;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Proxy proxy = http.proxy();
                    if (proxy == null || (listSelect = CollectionsKt.listOf(proxy)) == null) {
                        listSelect = proxySelector.select(uri);
                    }
                    Intrinsics.checkNotNull(listSelect);
                    List<Proxy> list = listSelect;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (((Proxy) it.next()).type() == Proxy.Type.SOCKS) {
                                throw new IllegalStateException("SOCKS proxy cannot be bound to Wi-Fi");
                            }
                        }
                    }
                    return listSelect;
                }

                @Override // java.net.ProxySelector
                public void connectFailed(URI uri, SocketAddress address, IOException error) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(address, "address");
                    Intrinsics.checkNotNullParameter(error, "error");
                    proxySelector.connectFailed(uri, address, error);
                }
            }).socketFactory(sockets).dns(dns).connectionPool(new ConnectionPool()).build();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object fetch$default(Companion companion, OkHttpClient okHttpClient, String str, File file, Function1 function1, Function2 function2, Continuation continuation, int i, Object obj) {
            if ((i & 8) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.about.ProxiedApkDownload$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProxiedApkDownload.Companion.fetch$lambda$0((Call) obj2);
                    }
                };
            }
            return companion.fetch(okHttpClient, str, file, function1, function2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit fetch$lambda$0(Call it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        public final Object fetch(OkHttpClient okHttpClient, String str, File file, Function1<? super Call, Unit> function1, Function2<? super Long, ? super Long, Unit> function2, Continuation<? super Unit> continuation) {
            File file2 = new File(file.getPath() + ProxiedApkDownload.PART);
            try {
                Call callNewCall = okHttpClient.newCall(new Request.Builder().url(str).build());
                function1.invoke(callNewCall);
                JobKt.ensureActive(continuation.get$context());
                Response responseExecute = callNewCall.execute();
                try {
                    Response response = responseExecute;
                    if (!response.isSuccessful()) {
                        throw new IOException("HTTP " + response.code());
                    }
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null) {
                        throw new IOException("empty body");
                    }
                    long contentLength = responseBodyBody.getContentLength();
                    function2.invoke(Boxing.boxLong(0L), Boxing.boxLong(contentLength));
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        InputStream inputStream = inputStreamByteStream;
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            FileOutputStream fileOutputStream2 = fileOutputStream;
                            byte[] bArr = new byte[65536];
                            long j = 0;
                            while (true) {
                                JobKt.ensureActive(continuation.get$context());
                                int i = inputStream.read(bArr);
                                if (i < 0) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                                j += (long) i;
                                function2.invoke(Boxing.boxLong(j), Boxing.boxLong(contentLength));
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    CloseableKt.closeFinally(inputStreamByteStream, th);
                                    throw th;
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                            Unit unit2 = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStreamByteStream, null);
                            if (contentLength >= 0 && j != contentLength) {
                                throw new IOException("incomplete download");
                            }
                            Unit unit3 = Unit.INSTANCE;
                            CloseableKt.closeFinally(responseExecute, null);
                            JobKt.ensureActive(continuation.get$context());
                            if (!file2.renameTo(file)) {
                                throw new IOException("cannot move download");
                            }
                            file2.delete();
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(responseExecute, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                file2.delete();
                throw th7;
            }
            file2.delete();
            throw th7;
        }
    }
}
