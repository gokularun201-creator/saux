package com.wangzan101.mika.core.device.adb;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.Base64;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AdbIdentity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbIdentity;", "", "keyPair", "Ljava/security/KeyPair;", "name", "", "<init>", "(Ljava/security/KeyPair;Ljava/lang/String;)V", "getKeyPair", "()Ljava/security/KeyPair;", "getName", "()Ljava/lang/String;", "publicKey", "Ljava/security/interfaces/RSAPublicKey;", "getPublicKey", "()Ljava/security/interfaces/RSAPublicKey;", "certificate", "Ljava/security/cert/X509Certificate;", "getCertificate", "()Ljava/security/cert/X509Certificate;", "certificate$delegate", "Lkotlin/Lazy;", "adbPublicKey", "getAdbPublicKey", "adbPublicKey$delegate", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdbIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BigInteger PUBLIC_EXPONENT;

    /* JADX INFO: renamed from: adbPublicKey$delegate, reason: from kotlin metadata */
    private final Lazy adbPublicKey;

    /* JADX INFO: renamed from: certificate$delegate, reason: from kotlin metadata */
    private final Lazy certificate;
    private final KeyPair keyPair;
    private final String name;

    public AdbIdentity(KeyPair keyPair, String name) {
        Intrinsics.checkNotNullParameter(keyPair, "keyPair");
        Intrinsics.checkNotNullParameter(name, "name");
        this.keyPair = keyPair;
        this.name = name;
        this.certificate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.device.adb.AdbIdentity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbIdentity.certificate_delegate$lambda$0(this.f$0);
            }
        });
        this.adbPublicKey = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.device.adb.AdbIdentity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdbIdentity.adbPublicKey_delegate$lambda$1(this.f$0);
            }
        });
    }

    public final KeyPair getKeyPair() {
        return this.keyPair;
    }

    public final String getName() {
        return this.name;
    }

    public final RSAPublicKey getPublicKey() {
        PublicKey publicKey = this.keyPair.getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (RSAPublicKey) publicKey;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X509Certificate certificate_delegate$lambda$0(AdbIdentity adbIdentity) {
        return SelfSignedCertificate.INSTANCE.create(adbIdentity.keyPair);
    }

    public final X509Certificate getCertificate() {
        return (X509Certificate) this.certificate.getValue();
    }

    public final String getAdbPublicKey() {
        return (String) this.adbPublicKey.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String adbPublicKey_delegate$lambda$1(AdbIdentity adbIdentity) {
        return Base64.getEncoder().encodeToString(AdbPublicKey.INSTANCE.encode(adbIdentity.getPublicKey())) + StringUtils.SPACE + new Regex("\\s").replace(adbIdentity.name, "_");
    }

    /* JADX INFO: compiled from: AdbIdentity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u0012J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/device/adb/AdbIdentity$Companion;", "", "<init>", "()V", "PUBLIC_EXPONENT", "Ljava/math/BigInteger;", "getPUBLIC_EXPONENT", "()Ljava/math/BigInteger;", "generate", "Lcom/wangzan101/mika/core/device/adb/AdbIdentity;", "name", "", "fromPkcs8", "pkcs8", "", "publicExponent", "key", "Ljava/security/interfaces/RSAPrivateKey;", "publicExponent$core", "signsWith", "", "e", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BigInteger getPUBLIC_EXPONENT() {
            return AdbIdentity.PUBLIC_EXPONENT;
        }

        public final AdbIdentity generate(String name) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
            Intrinsics.checkNotNullParameter(name, "name");
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, getPUBLIC_EXPONENT()));
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            Intrinsics.checkNotNullExpressionValue(keyPairGenerateKeyPair, "generateKeyPair(...)");
            return new AdbIdentity(keyPairGenerateKeyPair, name);
        }

        public final AdbIdentity fromPkcs8(byte[] pkcs8, String name) throws InvalidKeySpecException, NoSuchAlgorithmException, AdbKeyUnreadableException {
            Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
            Intrinsics.checkNotNullParameter(name, "name");
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            try {
                PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(pkcs8));
                RSAPrivateKey rSAPrivateKey = privateKeyGeneratePrivate instanceof RSAPrivateKey ? (RSAPrivateKey) privateKeyGeneratePrivate : null;
                if (rSAPrivateKey == null) {
                    throw new AdbKeyUnreadableException("stored key is not RSA (" + privateKeyGeneratePrivate.getClass().getSimpleName() + ")", null, 2, null);
                }
                PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new RSAPublicKeySpec(rSAPrivateKey.getModulus(), publicExponent$core(rSAPrivateKey, pkcs8)));
                Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                return new AdbIdentity(new KeyPair((RSAPublicKey) publicKeyGeneratePublic, rSAPrivateKey), name);
            } catch (Exception e) {
                throw new AdbKeyUnreadableException("stored key is not valid PKCS#8", e);
            }
        }

        public final BigInteger publicExponent$core(RSAPrivateKey key, byte[] pkcs8) throws AdbKeyUnreadableException {
            BigInteger publicExponent;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(pkcs8, "pkcs8");
            RSAPrivateCrtKey rSAPrivateCrtKey = key instanceof RSAPrivateCrtKey ? (RSAPrivateCrtKey) key : null;
            if (rSAPrivateCrtKey != null && (publicExponent = rSAPrivateCrtKey.getPublicExponent()) != null) {
                if (publicExponent.signum() <= 0) {
                    publicExponent = null;
                }
                if (publicExponent != null) {
                    return publicExponent;
                }
            }
            BigInteger bigIntegerPublicExponent = Pkcs8Rsa.INSTANCE.publicExponent(pkcs8);
            if (bigIntegerPublicExponent != null) {
                if (bigIntegerPublicExponent.signum() <= 0) {
                    bigIntegerPublicExponent = null;
                }
                if (bigIntegerPublicExponent != null) {
                    return bigIntegerPublicExponent;
                }
            }
            if (!signsWith(key, getPUBLIC_EXPONENT())) {
                throw new AdbKeyUnreadableException("cannot recover the public exponent of the stored key", null, 2, null);
            }
            return getPUBLIC_EXPONENT();
        }

        private final boolean signsWith(RSAPrivateKey key, BigInteger e) {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(key.getModulus(), e));
                byte[] bytes = "mika-adb-key-check".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                Signature signature = Signature.getInstance("SHA256withRSA");
                signature.initSign(key);
                signature.update(bytes);
                byte[] bArrSign = signature.sign();
                Signature signature2 = Signature.getInstance("SHA256withRSA");
                signature2.initVerify(publicKeyGeneratePublic);
                signature2.update(bytes);
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(signature2.verify(bArrSign)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }
    }

    static {
        BigInteger F4 = RSAKeyGenParameterSpec.F4;
        Intrinsics.checkNotNullExpressionValue(F4, "F4");
        PUBLIC_EXPONENT = F4;
    }
}
