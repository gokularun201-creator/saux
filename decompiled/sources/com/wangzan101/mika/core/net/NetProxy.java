package com.wangzan101.mika.core.net;

import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import okhttp3.Authenticator;
import okhttp3.ConnectionPool;
import okhttp3.Credentials;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: NetProxy.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 22\u00020\u0001:\u0003012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0004J\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020$J+\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b.J\u0006\u0010/\u001a\u00020$R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u00063"}, d2 = {"Lcom/wangzan101/mika/core/net/NetProxy;", "", TaskService.EXTRA_SOURCE, "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "parsed", "Lcom/wangzan101/mika/core/net/NetProxy$Parsed;", "pools", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/lang/ref/WeakReference;", "Lokhttp3/ConnectionPool;", "current", "Lcom/wangzan101/mika/core/net/ProxyAddress;", "proxyFor", "host", "selector", "Ljava/net/ProxySelector;", "getSelector", "()Ljava/net/ProxySelector;", "authenticator", "Lokhttp3/Authenticator;", "getAuthenticator", "()Lokhttp3/Authenticator;", "authenticate", "Lokhttp3/Request;", "route", "Lokhttp3/Route;", "response", "Lokhttp3/Response;", "client", "Lokhttp3/OkHttpClient;", "builder", "Lokhttp3/OkHttpClient$Builder;", "changed", "", "socksAuthenticator", "Ljava/net/Authenticator;", "getSocksAuthenticator", "()Ljava/net/Authenticator;", "socksCredentials", "Ljava/net/PasswordAuthentication;", "protocol", "port", "", "socksCredentials$core", "installSocksAuth", "Parsed", "Selector", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetProxy {
    private static final String PROXY_AUTHORIZATION = "Proxy-Authorization";
    private final Authenticator authenticator;
    private volatile Parsed parsed;
    private final CopyOnWriteArrayList<WeakReference<ConnectionPool>> pools;
    private final ProxySelector selector;
    private final java.net.Authenticator socksAuthenticator;
    private final Function0<String> source;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile Function0<String> sharedSource = new Function0() { // from class: com.wangzan101.mika.core.net.NetProxy$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetProxy.sharedSource$lambda$8();
        }
    };
    private static final NetProxy shared = new NetProxy(new Function0() { // from class: com.wangzan101.mika.core.net.NetProxy$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NetProxy.shared$lambda$9();
        }
    });

    /* JADX INFO: compiled from: NetProxy.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/net/NetProxy$Parsed;", "", "raw", "", "address", "Lcom/wangzan101/mika/core/net/ProxyAddress;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/net/ProxyAddress;)V", "getRaw", "()Ljava/lang/String;", "getAddress", "()Lcom/wangzan101/mika/core/net/ProxyAddress;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Parsed {
        private final ProxyAddress address;
        private final String raw;

        public Parsed(String raw, ProxyAddress proxyAddress) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            this.raw = raw;
            this.address = proxyAddress;
        }

        public final ProxyAddress getAddress() {
            return this.address;
        }

        public final String getRaw() {
            return this.raw;
        }
    }

    public NetProxy(Function0<String> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.pools = new CopyOnWriteArrayList<>();
        this.selector = new Selector();
        this.authenticator = new Authenticator() { // from class: com.wangzan101.mika.core.net.NetProxy$$ExternalSyntheticLambda1
            @Override // okhttp3.Authenticator
            public final Request authenticate(Route route, Response response) {
                return NetProxy.authenticator$lambda$4(this.f$0, route, response);
            }
        };
        this.socksAuthenticator = new java.net.Authenticator() { // from class: com.wangzan101.mika.core.net.NetProxy$socksAuthenticator$1
            @Override // java.net.Authenticator
            protected PasswordAuthentication getPasswordAuthentication() {
                return this.this$0.socksCredentials$core(getRequestingProtocol(), getRequestingHost(), getRequestingPort());
            }
        };
    }

    public final ProxyAddress current() {
        Object objM9749constructorimpl;
        Function0<String> function0 = this.source;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = "";
        }
        String str = (String) objM9749constructorimpl;
        Parsed parsed = this.parsed;
        ProxyAddress proxyAddress = null;
        if (parsed != null) {
            if (!Intrinsics.areEqual(parsed.getRaw(), str)) {
                parsed = null;
            }
            if (parsed != null) {
                return parsed.getAddress();
            }
        }
        ProxyAddress proxyAddress2 = ProxyAddress.INSTANCE.parse(str);
        if (proxyAddress2 != null && proxyAddress2.getForApp()) {
            proxyAddress = proxyAddress2;
        }
        this.parsed = new Parsed(str, proxyAddress);
        return proxyAddress;
    }

    public final ProxyAddress proxyFor(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        ProxyAddress proxyAddressCurrent = current();
        if (proxyAddressCurrent == null || LocalHosts.INSTANCE.bypassesProxy(host)) {
            return null;
        }
        return proxyAddressCurrent;
    }

    public final ProxySelector getSelector() {
        return this.selector;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Request authenticator$lambda$4(NetProxy netProxy, Route route, Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return netProxy.authenticate(route, response);
    }

    public final Authenticator getAuthenticator() {
        return this.authenticator;
    }

    private final Request authenticate(Route route, Response response) {
        ProxyAddress proxyAddressCurrent;
        if (response.request().header(PROXY_AUTHORIZATION) != null || (proxyAddressCurrent = current()) == null || proxyAddressCurrent.getSocks() || !proxyAddressCurrent.getHasCredentials()) {
            return null;
        }
        if (route == null || route.proxy().type() == Proxy.Type.HTTP) {
            return response.request().newBuilder().header(PROXY_AUTHORIZATION, Credentials.basic$default(proxyAddressCurrent.getUser(), proxyAddressCurrent.getPassword(), null, 4, null)).build();
        }
        return null;
    }

    public static /* synthetic */ OkHttpClient client$default(NetProxy netProxy, OkHttpClient.Builder builder, int i, Object obj) {
        if ((i & 1) != 0) {
            builder = new OkHttpClient.Builder();
        }
        return netProxy.client(builder);
    }

    public final OkHttpClient client(OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        OkHttpClient okHttpClientBuild = builder.proxySelector(this.selector).proxyAuthenticator(this.authenticator).build();
        this.pools.add(new WeakReference<>(okHttpClientBuild.connectionPool()));
        return okHttpClientBuild;
    }

    public final void changed() {
        this.parsed = null;
        CollectionsKt.removeAll((List) this.pools, new Function1() { // from class: com.wangzan101.mika.core.net.NetProxy$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(NetProxy.changed$lambda$6((WeakReference) obj));
            }
        });
        Iterator<T> it = this.pools.iterator();
        while (it.hasNext()) {
            ConnectionPool connectionPool = (ConnectionPool) ((WeakReference) it.next()).get();
            if (connectionPool != null) {
                connectionPool.evictAll();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean changed$lambda$6(WeakReference weakReference) {
        return weakReference.get() == null;
    }

    public final java.net.Authenticator getSocksAuthenticator() {
        return this.socksAuthenticator;
    }

    public final PasswordAuthentication socksCredentials$core(String protocol, String host, int port) {
        ProxyAddress proxyAddressCurrent = current();
        if (proxyAddressCurrent == null || !proxyAddressCurrent.getSocks() || !proxyAddressCurrent.getHasCredentials() || protocol == null || !StringsKt.startsWith(protocol, "SOCKS", true) || host == null || !StringsKt.equals(StringsKt.removeSurrounding(host, (CharSequence) "[", (CharSequence) "]"), proxyAddressCurrent.getHost(), true) || port != proxyAddressCurrent.getPort()) {
            return null;
        }
        String user = proxyAddressCurrent.getUser();
        char[] charArray = proxyAddressCurrent.getPassword().toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return new PasswordAuthentication(user, charArray);
    }

    public final void installSocksAuth() {
        java.net.Authenticator.setDefault(this.socksAuthenticator);
    }

    /* JADX INFO: compiled from: NetProxy.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\r\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/net/NetProxy$Selector;", "Ljava/net/ProxySelector;", "<init>", "(Lcom/wangzan101/mika/core/net/NetProxy;)V", "owner", "Lcom/wangzan101/mika/core/net/NetProxy;", "getOwner", "()Lcom/wangzan101/mika/core/net/NetProxy;", "select", "", "Ljava/net/Proxy;", "uri", "Ljava/net/URI;", "connectFailed", "", "sa", "Ljava/net/SocketAddress;", "ioe", "Ljava/io/IOException;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class Selector extends ProxySelector {
        @Override // java.net.ProxySelector
        public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
        }

        public Selector() {
        }

        /* JADX INFO: renamed from: getOwner, reason: from getter */
        public final NetProxy getThis$0() {
            return NetProxy.this;
        }

        @Override // java.net.ProxySelector
        public List<Proxy> select(URI uri) {
            String host;
            Proxy proxyJavaProxy;
            if (uri == null || (host = uri.getHost()) == null) {
                return CollectionsKt.listOf(Proxy.NO_PROXY);
            }
            ProxyAddress proxyAddressProxyFor = NetProxy.this.proxyFor(host);
            if (proxyAddressProxyFor == null || (proxyJavaProxy = proxyAddressProxyFor.javaProxy()) == null) {
                proxyJavaProxy = Proxy.NO_PROXY;
            }
            return CollectionsKt.listOf(proxyJavaProxy);
        }
    }

    /* JADX INFO: compiled from: NetProxy.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012J \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/net/NetProxy$Companion;", "", "<init>", "()V", "PROXY_AUTHORIZATION", "", "sharedSource", "Lkotlin/Function0;", "getSharedSource", "()Lkotlin/jvm/functions/Function0;", "setSharedSource", "(Lkotlin/jvm/functions/Function0;)V", "shared", "Lcom/wangzan101/mika/core/net/NetProxy;", "getShared", "()Lcom/wangzan101/mika/core/net/NetProxy;", "of", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "failure", "Lcom/wangzan101/mika/core/net/ProxyFailure;", ImagesContract.URL, "Lokhttp3/HttpUrl;", "e", "Ljava/io/IOException;", "classify", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Function0<String> getSharedSource() {
            return NetProxy.sharedSource;
        }

        public final void setSharedSource(Function0<String> function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            NetProxy.sharedSource = function0;
        }

        public final NetProxy getShared() {
            return NetProxy.shared;
        }

        public final NetProxy of(OkHttpClient http) {
            Intrinsics.checkNotNullParameter(http, "http");
            ProxySelector proxySelector = http.proxySelector();
            Selector selector = proxySelector instanceof Selector ? (Selector) proxySelector : null;
            if (selector != null) {
                return selector.getThis$0();
            }
            return null;
        }

        public final ProxyFailure failure(OkHttpClient http, HttpUrl url, IOException e) {
            Intrinsics.checkNotNullParameter(http, "http");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(e, "e");
            NetProxy netProxyOf = of(http);
            if (netProxyOf == null || netProxyOf.proxyFor(url.host()) == null) {
                return null;
            }
            return classify(e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Throwable classify$lambda$0(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getCause();
        }

        public final ProxyFailure classify(IOException e) {
            Intrinsics.checkNotNullParameter(e, "e");
            List<Throwable> list = SequencesKt.toList(SequencesKt.take(SequencesKt.generateSequence(e, (Function1<? super IOException, ? extends IOException>) new Function1() { // from class: com.wangzan101.mika.core.net.NetProxy$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NetProxy.Companion.classify$lambda$0((Throwable) obj);
                }
            }), 6));
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                String message = ((Throwable) it.next()).getMessage();
                if (message != null) {
                    str = message;
                }
                arrayList.add(str);
            }
            ArrayList<String> arrayList2 = arrayList;
            boolean z = arrayList2 instanceof Collection;
            if (!z || !arrayList2.isEmpty()) {
                for (String str2 : arrayList2) {
                    if (StringsKt.contains((CharSequence) str2, (CharSequence) "authenticate with proxy", true) || (StringsKt.contains((CharSequence) str2, (CharSequence) "SOCKS", true) && StringsKt.contains((CharSequence) str2, (CharSequence) "auth", true))) {
                        return ProxyFailure.AuthFailed;
                    }
                }
            }
            if (!z || !arrayList2.isEmpty()) {
                for (String str3 : arrayList2) {
                    if (StringsKt.contains((CharSequence) str3, (CharSequence) "for CONNECT", true) || StringsKt.contains((CharSequence) str3, (CharSequence) "SOCKS", true)) {
                        return ProxyFailure.Unreachable;
                    }
                }
            }
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Throwable th : list) {
                    if (!(th instanceof ConnectException) && !(th instanceof NoRouteToHostException) && !(th instanceof UnknownHostException)) {
                        if (th instanceof SocketTimeoutException) {
                            String message2 = th.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            if (StringsKt.contains((CharSequence) message2, (CharSequence) "connect", true)) {
                            }
                        }
                    }
                    return ProxyFailure.Unreachable;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sharedSource$lambda$8() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String shared$lambda$9() {
        return sharedSource.invoke();
    }
}
