package com.wangzan101.mika.cap.phone.sms;

import android.content.Context;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.core.content.ContextCompat;
import com.wangzan101.mika.settings.SmsLoginSettings;
import java.io.File;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010J\u0019\u0010\u0017\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u0016\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "settings", "Lcom/wangzan101/mika/settings/SmsLoginSettings;", "getSettings", "()Lcom/wangzan101/mika/settings/SmsLoginSettings;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "getLock$app_release", "()Lkotlinx/coroutines/sync/Mutex;", "privatePackages", "Ljava/util/concurrent/ConcurrentHashMap;", "", "privateLoginActive", "", "getPrivateLoginActive", "()Z", "isPrivate", "pkg", "protect", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "protect$app_release", "signer", "permitted", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginRuntime {
    public static final int $stable = 8;
    private final Mutex lock;
    private final ConcurrentHashMap<String, String> privatePackages;
    private final SmsLoginSettings settings;

    /* JADX WARN: Multi-variable type inference failed */
    public SmsLoginRuntime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.settings = new SmsLoginSettings(new File(context.getFilesDir(), "sms-login-consent.txt"), null, 2, 0 == true ? 1 : 0);
        this.lock = MutexKt.Mutex$default(false, 1, null);
        this.privatePackages = new ConcurrentHashMap<>();
    }

    public final SmsLoginSettings getSettings() {
        return this.settings;
    }

    /* JADX INFO: renamed from: getLock$app_release, reason: from getter */
    public final Mutex getLock() {
        return this.lock;
    }

    public final boolean getPrivateLoginActive() {
        return !this.privatePackages.isEmpty();
    }

    public final boolean isPrivate(String pkg) {
        return pkg != null && this.privatePackages.containsValue(pkg);
    }

    public final AutoCloseable protect$app_release(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.privatePackages.put(string, pkg);
        return new AutoCloseable() { // from class: com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime$$ExternalSyntheticLambda0
            @Override // java.lang.AutoCloseable
            public final void close() {
                SmsLoginRuntime.protect$lambda$0(this.f$0, string);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void protect$lambda$0(SmsLoginRuntime smsLoginRuntime, String str) {
        smsLoginRuntime.privatePackages.remove(str);
    }

    public final String signer(Context context, String pkg) {
        Object objM9749constructorimpl;
        Signature[] apkContentsSigners;
        Signature signature;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            Result.Companion companion = Result.INSTANCE;
            SmsLoginRuntime smsLoginRuntime = this;
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(pkg, 134217728).signingInfo;
            if (signingInfo != null && (apkContentsSigners = signingInfo.getApkContentsSigners()) != null && (signature = (Signature) ArraysKt.singleOrNull(apkContentsSigners)) != null) {
                byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(signature.toByteArray());
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                objM9749constructorimpl = Result.m9749constructorimpl(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmsLoginRuntime.signer$lambda$2$lambda$1(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null));
                return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence signer$lambda$2$lambda$1(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean permitted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        // RECEIVE_SMS removed for Google Play Store compliance; SMS auto-read is disabled.
        return false;
    }
}
