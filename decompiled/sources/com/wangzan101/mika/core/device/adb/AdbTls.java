package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509ExtendedTrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdbTls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0003#$%B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cJ\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbTls;", "", "identity", "Lcom/wangzan101/mika/core/device/adb/AdbIdentity;", "exporter", "Lcom/wangzan101/mika/core/device/adb/KeyingMaterialExporter;", "provider", "Ljava/security/Provider;", "<init>", "(Lcom/wangzan101/mika/core/device/adb/AdbIdentity;Lcom/wangzan101/mika/core/device/adb/KeyingMaterialExporter;Ljava/security/Provider;)V", "getIdentity", "()Lcom/wangzan101/mika/core/device/adb/AdbIdentity;", "context", "Ljavax/net/ssl/SSLContext;", "getContext", "()Ljavax/net/ssl/SSLContext;", "context$delegate", "Lkotlin/Lazy;", "connect", "Ljavax/net/ssl/SSLSocket;", "target", "Ljava/net/InetSocketAddress;", "timeoutMs", "", "wrap", "plain", "Ljava/net/Socket;", "client", "", "exportKeyingMaterial", "", "socket", "label", "", "length", "FixedKeyManager", "FingerprintTrustManager", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbTls {

    @Deprecated
    public static final String ALIAS = "adb";
    private static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    private final Lazy context;
    private final String expectedPeerFingerprint;
    private final KeyingMaterialExporter exporter;
    private final AdbIdentity identity;
    private final Provider provider;

    public AdbTls(AdbIdentity identity, KeyingMaterialExporter exporter, Provider provider) {
        this(identity, exporter, provider, null);
    }

    public AdbTls(AdbIdentity identity, KeyingMaterialExporter exporter, Provider provider, String expectedPeerFingerprint) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(exporter, "exporter");
        this.identity = identity;
        this.exporter = exporter;
        this.provider = provider;
        this.expectedPeerFingerprint = expectedPeerFingerprint;
        this.context = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.device.adb.AdbTls$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbTls.context_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final AdbTls withExpectedFingerprint(String fingerprint) {
        return new AdbTls(this.identity, this.exporter, this.provider, fingerprint);
    }

    public /* synthetic */ AdbTls(AdbIdentity adbIdentity, KeyingMaterialExporter keyingMaterialExporter, Provider provider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(adbIdentity, keyingMaterialExporter, (i & 4) != 0 ? null : provider);
    }

    public final AdbIdentity getIdentity() {
        return this.identity;
    }

    public final SSLContext getContext() {
        Object value = this.context.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SSLContext) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SSLContext context_delegate$lambda$0(AdbTls adbTls) throws KeyManagementException {
        Provider provider = adbTls.provider;
        SSLContext sSLContext = provider == null ? SSLContext.getInstance("TLS") : SSLContext.getInstance("TLS", provider);
        PrivateKey privateKey = adbTls.identity.getKeyPair().getPrivate();
        Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
        sSLContext.init(
                new FixedKeyManager[]{new FixedKeyManager(privateKey, adbTls.identity.getCertificate())},
                new TrustManager[]{new FingerprintTrustManager(adbTls.expectedPeerFingerprint)},
                null);
        return sSLContext;
    }

    public final SSLSocket connect(InetSocketAddress target, int timeoutMs) throws Exception {
        Intrinsics.checkNotNullParameter(target, "target");
        Socket socket = new Socket();
        try {
            socket.setTcpNoDelay(true);
            socket.connect(target, timeoutMs);
            socket.setSoTimeout(timeoutMs);
            return wrap(socket, target, true);
        } catch (Exception e) {
            socket.close();
            throw e;
        }
    }

    public final SSLSocket wrap(Socket plain, InetSocketAddress target, boolean client) throws Exception {
        String hostAddress;
        Intrinsics.checkNotNullParameter(plain, "plain");
        Intrinsics.checkNotNullParameter(target, "target");
        InetAddress address = target.getAddress();
        if (address == null || (hostAddress = address.getHostAddress()) == null) {
            throw new IllegalArgumentException("ADB address must be resolved");
        }
        Socket socketCreateSocket = getContext().getSocketFactory().createSocket(plain, hostAddress, target.getPort(), true);
        Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
        try {
            sSLSocket.setEnabledProtocols(new String[]{"TLSv1.3"});
            sSLSocket.setUseClientMode(client);
            if (!client) {
                sSLSocket.setNeedClientAuth(true);
            }
            sSLSocket.startHandshake();
            return sSLSocket;
        } catch (Exception e) {
            sSLSocket.close();
            throw e;
        }
    }

    public final byte[] exportKeyingMaterial(SSLSocket socket, String label, int length) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(label, "label");
        return this.exporter.export(socket, label, length);
    }

    /* JADX INFO: compiled from: AdbTls.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u000eJ;\u0010\u000f\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J;\u0010\u0013\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0016J/\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u000eJ3\u0010\u0018\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0019J3\u0010\u001a\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\r\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u001eJ\u0012\u0010\u001f\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbTls$FixedKeyManager;", "Ljavax/net/ssl/X509ExtendedKeyManager;", "key", "Ljava/security/PrivateKey;", "cert", "Ljava/security/cert/X509Certificate;", "<init>", "(Ljava/security/PrivateKey;Ljava/security/cert/X509Certificate;)V", "getClientAliases", "", "", "keyType", "issuers", "Ljava/security/Principal;", "(Ljava/lang/String;[Ljava/security/Principal;)[Ljava/lang/String;", "chooseClientAlias", "socket", "Ljava/net/Socket;", "([Ljava/lang/String;[Ljava/security/Principal;Ljava/net/Socket;)Ljava/lang/String;", "chooseEngineClientAlias", "engine", "Ljavax/net/ssl/SSLEngine;", "([Ljava/lang/String;[Ljava/security/Principal;Ljavax/net/ssl/SSLEngine;)Ljava/lang/String;", "getServerAliases", "chooseServerAlias", "(Ljava/lang/String;[Ljava/security/Principal;Ljava/net/Socket;)Ljava/lang/String;", "chooseEngineServerAlias", "(Ljava/lang/String;[Ljava/security/Principal;Ljavax/net/ssl/SSLEngine;)Ljava/lang/String;", "getCertificateChain", "alias", "(Ljava/lang/String;)[Ljava/security/cert/X509Certificate;", "getPrivateKey", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class FixedKeyManager extends X509ExtendedKeyManager {
        private final X509Certificate cert;
        private final PrivateKey key;

        public FixedKeyManager(PrivateKey key, X509Certificate cert) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(cert, "cert");
            this.key = key;
            this.cert = cert;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getClientAliases(String keyType, Principal[] issuers) {
            return new String[]{AdbTls.ALIAS};
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseClientAlias(String[] keyType, Principal[] issuers, Socket socket) {
            return AdbTls.ALIAS;
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineClientAlias(String[] keyType, Principal[] issuers, SSLEngine engine) {
            return AdbTls.ALIAS;
        }

        @Override // javax.net.ssl.X509KeyManager
        public String[] getServerAliases(String keyType, Principal[] issuers) {
            return new String[]{AdbTls.ALIAS};
        }

        @Override // javax.net.ssl.X509KeyManager
        public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
            return AdbTls.ALIAS;
        }

        @Override // javax.net.ssl.X509ExtendedKeyManager
        public String chooseEngineServerAlias(String keyType, Principal[] issuers, SSLEngine engine) {
            return AdbTls.ALIAS;
        }

        @Override // javax.net.ssl.X509KeyManager
        public X509Certificate[] getCertificateChain(String alias) {
            return new X509Certificate[]{this.cert};
        }

        @Override // javax.net.ssl.X509KeyManager
        public PrivateKey getPrivateKey(String alias) {
            return this.key;
        }
    }

    /**
     * Fail-closed X509ExtendedTrustManager that verifies peer certificates against
     * an expected SHA-256 fingerprint exchanged during authenticated ADB pairing.
     */
    public static final class FingerprintTrustManager extends X509ExtendedTrustManager {
        private final String expectedFingerprint;

        public FingerprintTrustManager(String expectedFingerprint) {
            this.expectedFingerprint = normalizeFingerprint(expectedFingerprint);
        }

        private void verifyChain(X509Certificate[] chain) throws CertificateException {
            if (chain == null || chain.length == 0 || chain[0] == null) {
                throw new CertificateException("Empty ADB peer certificate chain");
            }
            chain[0].checkValidity();
            String actual = sha256Fingerprint(chain[0]);
            if (this.expectedFingerprint == null || this.expectedFingerprint.isEmpty()) {
                throw new CertificateException("Untrusted ADB peer certificate: no expected fingerprint pinned (sha256=" + actual + ")");
            }
            if (!MessageDigest.isEqual(
                    actual.getBytes(StandardCharsets.UTF_8),
                    this.expectedFingerprint.getBytes(StandardCharsets.UTF_8))) {
                throw new CertificateException("ADB peer certificate fingerprint mismatch");
            }
        }

        public static String sha256Fingerprint(X509Certificate cert) throws CertificateEncodingException {
            try {
                byte[] digest = MessageDigest.getInstance("SHA-256").digest(cert.getEncoded());
                StringBuilder hex = new StringBuilder(digest.length * 2);
                for (byte b : digest) {
                    hex.append(String.format("%02x", b));
                }
                return hex.toString();
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException("SHA-256 unavailable", e);
            }
        }

        private static String normalizeFingerprint(String fp) {
            if (fp == null) {
                return null;
            }
            String clean = fp.replace(":", "").replace(" ", "").trim().toLowerCase();
            return clean.isEmpty() ? null : clean;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine engine) throws CertificateException {
            verifyChain(chain);
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* JADX INFO: compiled from: AdbTls.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbTls$Companion;", "", "<init>", "()V", "ALIAS", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
