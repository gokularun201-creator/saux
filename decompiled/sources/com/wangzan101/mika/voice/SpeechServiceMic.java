package com.wangzan101.mika.voice;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SpeechServiceMic.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ*\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0014JB\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aJ\"\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005J\u0016\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005J\u0015\u0010!\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\"R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechServiceMic;", "", "<init>", "()V", "DEFAULT_SERVICE", "", "LABEL_MAX", "", "of", "Lcom/wangzan101/mika/voice/ServiceMic;", "requested", "", "flags", "", "([Ljava/lang/String;[I)Lcom/wangzan101/mika/voice/ServiceMic;", "used", "namedPackage", "onDevice", "", "defaultPackage", "Lkotlin/Function0;", "missing", "Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "selfGranted", "servicePackage", "state", "Lkotlin/Function1;", "label", "context", "Landroid/content/Context;", "defaultService", "Landroid/content/ComponentName;", "packageName", "clean", "clean$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechServiceMic {
    public static final int $stable = 0;
    private static final String DEFAULT_SERVICE = "voice_recognition_service";
    public static final SpeechServiceMic INSTANCE = new SpeechServiceMic();
    private static final int LABEL_MAX = 40;

    private SpeechServiceMic() {
    }

    public final ServiceMic of(String[] requested, int[] flags) {
        Integer orNull;
        int iIndexOf = requested != null ? ArraysKt.indexOf(requested, "android.permission.RECORD_AUDIO") : -1;
        if (iIndexOf < 0) {
            return ServiceMic.NotRequested;
        }
        if (flags == null || (orNull = ArraysKt.getOrNull(flags, iIndexOf)) == null) {
            return ServiceMic.Unknown;
        }
        return (orNull.intValue() & 2) != 0 ? ServiceMic.Granted : ServiceMic.Missing;
    }

    public final String used(String namedPackage, boolean onDevice, Function0<String> defaultPackage) {
        Intrinsics.checkNotNullParameter(defaultPackage, "defaultPackage");
        if (onDevice) {
            return null;
        }
        return namedPackage == null ? defaultPackage.invoke() : namedPackage;
    }

    public final SpeechServiceTarget missing(boolean selfGranted, String servicePackage, Function1<? super String, ? extends ServiceMic> state, Function1<? super String, String> label) {
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(label, "label");
        if (!selfGranted || (str = servicePackage) == null || StringsKt.isBlank(str) || state.invoke(servicePackage) != ServiceMic.Missing) {
            return null;
        }
        return new SpeechServiceTarget(servicePackage, label.invoke(servicePackage));
    }

    public final SpeechServiceTarget missing(final Context context, String namedPackage, boolean onDevice) {
        Intrinsics.checkNotNullParameter(context, "context");
        return missing(context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0, used(namedPackage, onDevice, new Function0() { // from class: com.wangzan101.mika.voice.SpeechServiceMic$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SpeechServiceMic.missing$lambda$0(context);
            }
        }), new Function1() { // from class: com.wangzan101.mika.voice.SpeechServiceMic$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechServiceMic.missing$lambda$1(context, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.voice.SpeechServiceMic$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SpeechServiceMic.missing$lambda$2(context, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String missing$lambda$0(Context context) {
        ComponentName componentNameDefaultService = INSTANCE.defaultService(context);
        if (componentNameDefaultService != null) {
            return componentNameDefaultService.getPackageName();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ServiceMic missing$lambda$1(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.state(context, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String missing$lambda$2(Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.label(context, it);
    }

    public final ComponentName defaultService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), DEFAULT_SERVICE);
            if (string == null) {
                return null;
            }
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string != null) {
                return ComponentName.unflattenFromString(string);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final ServiceMic state(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 4096);
            return of(packageInfo.requestedPermissions, packageInfo.requestedPermissionsFlags);
        } catch (Exception unused) {
            return ServiceMic.Unknown;
        }
    }

    public final String label(Context context, String packageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            String strClean$app_release = clean$app_release(packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager).toString());
            if (strClean$app_release.length() == 0) {
                strClean$app_release = packageName;
            }
            return strClean$app_release;
        } catch (Exception unused) {
            return packageName;
        }
    }

    public final String clean$app_release(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return StringsKt.take(StringsKt.trim((CharSequence) new Regex("\\s+").replace(label, StringUtils.SPACE)).toString(), 40);
    }
}
