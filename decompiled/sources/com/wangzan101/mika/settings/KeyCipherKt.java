package com.wangzan101.mika.settings;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeyCipher.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"KeystoreKeyCipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "alias", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KeyCipherKt {
    public static final KeyCipher KeystoreKeyCipher(final String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        return new AesGcmKeyCipher(new Function0() { // from class: com.wangzan101.mika.settings.KeyCipherKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KeyCipherKt.KeystoreKeyCipher$lambda$2(alias);
            }
        });
    }

    public static /* synthetic */ KeyCipher KeystoreKeyCipher$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "mika-provider-keys";
        }
        return KeystoreKeyCipher(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecretKey KeystoreKeyCipher$lambda$2(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(str, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "run(...)");
        return secretKeyGenerateKey;
    }
}
