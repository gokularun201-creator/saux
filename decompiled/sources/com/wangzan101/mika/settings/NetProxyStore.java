package com.wangzan101.mika.settings;

import android.content.Context;
import com.wangzan101.mika.cap.web.WebProxy;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.net.ProxyAddress;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetProxyStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/settings/NetProxyStore;", "", "dir", "Ljava/io/File;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "legacyCipher", "onChange", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/settings/KeyCipher;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;)V", "file", "legacy", "cached", "", "get", "set", "proxy", "migrate", "write", "v", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetProxyStore {
    private static final String FILE = "net-proxy.bin";
    private static final String KEY_ALIAS = "mika-net-proxy";
    private static final String LEGACY_FILE = "container-proxy.bin";
    private static final String LEGACY_KEY_ALIAS = "mika-container-proxy";
    private static volatile NetProxyStore instance;
    private volatile String cached;
    private final KeyCipher cipher;
    private final File dir;
    private final File file;
    private final File legacy;
    private final KeyCipher legacyCipher;
    private final Function0<Unit> onChange;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public NetProxyStore(File dir, KeyCipher cipher, KeyCipher keyCipher, Function0<Unit> onChange) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.dir = dir;
        this.cipher = cipher;
        this.legacyCipher = keyCipher;
        this.onChange = onChange;
        this.file = new File(dir, FILE);
        this.legacy = new File(dir, LEGACY_FILE);
    }

    public /* synthetic */ NetProxyStore(File file, KeyCipher keyCipher, KeyCipher keyCipher2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, keyCipher, (i & 4) != 0 ? null : keyCipher2, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.NetProxyStore$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    public final synchronized String get() {
        Object objM9749constructorimpl;
        String str = this.cached;
        if (str != null) {
            return str;
        }
        migrate();
        try {
            Result.Companion companion = Result.INSTANCE;
            NetProxyStore netProxyStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(this.file.isFile() ? new String(this.cipher.decrypt(FilesKt.readBytes(this.file)), Charsets.UTF_8) : "");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = "";
        }
        String str2 = (String) objM9749constructorimpl;
        this.cached = str2;
        return str2;
    }

    public final void set(String proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        synchronized (this) {
            String string = StringsKt.trim((CharSequence) proxy).toString();
            if (!INSTANCE.valid(string)) {
                throw new IllegalArgumentException("not a proxy address".toString());
            }
            if (string.length() == 0) {
                this.file.delete();
            } else {
                write(string);
            }
            this.legacy.delete();
            this.cached = string;
            Unit unit = Unit.INSTANCE;
        }
        this.onChange.invoke();
    }

    private final void migrate() {
        Object objM9749constructorimpl;
        KeyCipher keyCipher = this.legacyCipher;
        if (keyCipher == null || this.file.isFile() || !this.legacy.isFile()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            NetProxyStore netProxyStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new String(keyCipher.decrypt(FilesKt.readBytes(this.legacy)), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            NetProxyStore netProxyStore2 = this;
            if (!StringsKt.isBlank(str)) {
                write(StringsKt.trim((CharSequence) str).toString());
            }
            Result.m9749constructorimpl(Boolean.valueOf(this.legacy.delete()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
    }

    private final void write(String v) throws IOException {
        this.dir.mkdirs();
        File file = new File(this.dir, "net-proxy.bin.tmp");
        KeyCipher keyCipher = this.cipher;
        byte[] bytes = v.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        FilesKt.writeBytes(file, keyCipher.encrypt(bytes));
        Files.move(file.toPath(), this.file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    /* JADX INFO: compiled from: NetProxyStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/NetProxyStore$Companion;", "", "<init>", "()V", "FILE", "", "LEGACY_FILE", "KEY_ALIAS", "LEGACY_KEY_ALIAS", "valid", "", "proxy", "display", "instance", "Lcom/wangzan101/mika/settings/NetProxyStore;", "get", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean valid(String proxy) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            return ProxyAddress.INSTANCE.valid(proxy);
        }

        public final String display(String proxy) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            ProxyAddress proxyAddress = ProxyAddress.INSTANCE.parse(proxy);
            String display = proxyAddress != null ? proxyAddress.getDisplay() : null;
            return display == null ? "" : display;
        }

        public final NetProxyStore get(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NetProxyStore netProxyStore = NetProxyStore.instance;
            if (netProxyStore == null) {
                synchronized (this) {
                    netProxyStore = NetProxyStore.instance;
                    if (netProxyStore == null) {
                        netProxyStore = new NetProxyStore(new File(context.getApplicationContext().getFilesDir(), "settings"), KeyCipherKt.KeystoreKeyCipher(NetProxyStore.KEY_ALIAS), KeyCipherKt.KeystoreKeyCipher(NetProxyStore.LEGACY_KEY_ALIAS), new Function0() { // from class: com.wangzan101.mika.settings.NetProxyStore$Companion$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NetProxyStore.Companion.get$lambda$2$lambda$0(context);
                            }
                        });
                        Companion companion = NetProxyStore.INSTANCE;
                        NetProxyStore.instance = netProxyStore;
                        NetProxy.INSTANCE.setSharedSource(new NetProxyStore$Companion$get$1$2$1(netProxyStore));
                    }
                }
            }
            return netProxyStore;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit get$lambda$2$lambda$0(Context context) {
            NetProxy.INSTANCE.getShared().changed();
            WebProxy webProxy = WebProxy.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            webProxy.apply(applicationContext);
            return Unit.INSTANCE;
        }
    }
}
