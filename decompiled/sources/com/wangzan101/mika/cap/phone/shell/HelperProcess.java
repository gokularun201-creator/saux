package com.wangzan101.mika.cap.phone.shell;

import android.app.ActivityManager;
import android.content.AttributionSource;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.device.shell.HelperRestorePolicy;
import com.wangzan101.mika.core.device.shell.HelperRestoreReport;
import com.wangzan101.mika.core.device.shell.PermissionCommands;
import com.wangzan101.mika.core.device.shell.RestoreCommands;
import com.wangzan101.mika.core.device.shell.RestoreWish;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.SystemProperties;

/* JADX INFO: compiled from: HelperProcess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperProcess;", "", "<init>", "()V", "TAG", "", "main", "", "args", "", "([Ljava/lang/String;)V", "Helper", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperProcess {
    public static final int $stable = 0;
    public static final HelperProcess INSTANCE = new HelperProcess();
    private static final String TAG = "MikaHelper";

    private HelperProcess() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void main(String[] args) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(args, "args");
        int i = 2;
        if (args.length < 3) {
            Log.e(TAG, "usage: HelperMain <package> <uid> <cert-sha256> (nonce on stdin)");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        String str = args[0];
        Integer intOrNull = StringsKt.toIntOrNull(args[1]);
        if (intOrNull == null) {
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        int iIntValue = intOrNull.intValue();
        String str2 = args[2];
        File file = null;
        Object[] objArr = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream in = System.in;
            Intrinsics.checkNotNullExpressionValue(in, "in");
            InputStreamReader inputStreamReader = new InputStreamReader(in, Charsets.UTF_8);
            String line = (inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)).readLine();
            objM9749constructorimpl = Result.m9749constructorimpl(line != null ? StringsKt.trim((CharSequence) line).toString() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str3 = (String) objM9749constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            System.in.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        String str4 = str3;
        if (str4 == null || str4.length() == 0) {
            Log.e(TAG, "no nonce on stdin");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        Looper.prepareMainLooper();
        ShellService shellService = new ShellService(iIntValue, file, i, objArr == true ? 1 : 0);
        shellService.recoverMuted();
        new Helper(shellService, str, iIntValue, str2).start(str3);
        Looper.loop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HelperProcess.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000 02\u00020\u0001:\u0002/0B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0005J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0003J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013H\u0002J\b\u0010#\u001a\u00020!H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020!H\u0002J\b\u0010&\u001a\u00020\u0015H\u0003J\b\u0010'\u001a\u00020!H\u0003J\u0018\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020\u0015H\u0003J\b\u0010.\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperProcess$Helper;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "packageName", "", "appUid", "", "certPin", "<init>", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;ILjava/lang/String;)V", "context", "Landroid/content/Context;", "authority", "userId", "worker", "Landroid/os/Handler;", HelperHandoff.KEY_NONCE, "appToken", "Landroid/os/IBinder;", "retrying", "", "wish", "Lcom/wangzan101/mika/core/device/shell/RestoreWish;", "restorePolicy", "Lcom/wangzan101/mika/core/device/shell/HelperRestorePolicy;", "deaths", RootControl.KEY_START, "launchNonce", "deliver", "Lcom/wangzan101/mika/cap/phone/shell/HelperProcess$Helper$Outcome;", "n", "onAppDied", "", HelperHandoff.KEY_TOKEN, "maybeRestore", "forceStopped", "restoreAccessibility", "installed", "watchUid", "onUidImportance", HelperHandoff.KEY_UID, "importance", "redeliver", "attempt", "signedAsPinned", "killOtherInstances", "Outcome", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Helper {
        private static final int PER_USER_RANGE = 100000;
        private IBinder appToken;
        private final int appUid;
        private final String authority;
        private final String certPin;
        private final Context context;
        private int deaths;
        private String nonce;
        private final String packageName;
        private final HelperRestorePolicy restorePolicy;
        private boolean retrying;
        private final ShellService service;
        private final int userId;
        private RestoreWish wish;
        private final Handler worker;
        private static final long[] RETRY_DELAYS_MS = {0, 1000, 3000, 10000};

        /* JADX INFO: compiled from: HelperProcess.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/HelperProcess$Helper$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "Accepted", "Rejected", "Failed", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private enum Outcome {
            Accepted,
            Rejected,
            Failed;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            public static EnumEntries<Outcome> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: HelperProcess.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Outcome.values().length];
                try {
                    iArr[Outcome.Accepted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Outcome.Rejected.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Outcome.Failed.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[HelperRestorePolicy.Decision.values().length];
                try {
                    iArr2[HelperRestorePolicy.Decision.Restore.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[HelperRestorePolicy.Decision.AppBack.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public Helper(ShellService service, String packageName, int i, String certPin) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(certPin, "certPin");
            this.service = service;
            this.packageName = packageName;
            this.appUid = i;
            this.certPin = certPin;
            this.context = ShellContext.INSTANCE.create();
            this.authority = HelperHandoff.INSTANCE.authority(packageName);
            this.userId = i / 100000;
            HandlerThread handlerThread = new HandlerThread("helper-handoff");
            handlerThread.start();
            this.worker = new Handler(handlerThread.getLooper());
            this.wish = RestoreWish.INSTANCE.getNONE();
            this.restorePolicy = new HelperRestorePolicy(0, 0L, 3, null);
            service.setOnRestoreWish(new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelperProcess.Helper._init_$lambda$2(this.f$0, ((Integer) obj).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(final Helper helper, final int i) {
            helper.worker.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.lambda$2$lambda$1(i, helper);
                }
            });
            return Unit.INSTANCE;
        }

        static final void lambda$2$lambda$1(int i, Helper helper) {
            RestoreWish restoreWishFromFlags = RestoreWish.INSTANCE.fromFlags(i);
            if (!Intrinsics.areEqual(restoreWishFromFlags, helper.wish)) {
                Log.i(HelperProcess.TAG, "restore wish: " + restoreWishFromFlags);
            }
            helper.wish = restoreWishFromFlags;
        }

        public final boolean start(final String launchNonce) {
            Intrinsics.checkNotNullParameter(launchNonce, "launchNonce");
            return this.worker.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, InvocationTargetException {
                    HelperProcess.Helper.start$lambda$3(this.f$0, launchNonce);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void start$lambda$3(Helper helper, String str) throws IllegalAccessException, InvocationTargetException {
            int i = WhenMappings.$EnumSwitchMapping$0[helper.deliver(str).ordinal()];
            if (i == 1) {
                helper.killOtherInstances();
                helper.watchUid();
            } else {
                if (i == 2) {
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                System.exit(1);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        }

        private final Outcome deliver(String n) throws IllegalAccessException, InvocationTargetException {
            ApplicationInfo applicationInfo;
            if (n == null) {
                return Outcome.Rejected;
            }
            if (!signedAsPinned()) {
                Log.e(HelperProcess.TAG, this.packageName + " is missing or not signed with the pinned certificate; exiting");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Helper helper = this;
                    this.service.releaseAll();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            Object objInvoke = Class.forName("android.app.ActivityManager").getMethod("getService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(objInvoke);
            Binder binder = new Binder();
            try {
                Object objInvoke2 = objInvoke.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class, String.class).invoke(objInvoke, this.authority, Integer.valueOf(this.userId), binder, HelperProcess.TAG);
                if (objInvoke2 == null) {
                    return Outcome.Failed;
                }
                try {
                    Object obj = objInvoke2.getClass().getField("info").get(objInvoke2);
                    ProviderInfo providerInfo = obj instanceof ProviderInfo ? (ProviderInfo) obj : null;
                    if (providerInfo == null || !Intrinsics.areEqual(providerInfo.packageName, this.packageName) || (applicationInfo = providerInfo.applicationInfo) == null || applicationInfo.uid != this.appUid) {
                        Log.e(HelperProcess.TAG, "provider " + this.authority + " does not belong to " + this.packageName + "/" + this.appUid);
                        Outcome outcome = Outcome.Rejected;
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            Helper helper2 = this;
                            Result.m9749constructorimpl(objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(objInvoke, this.authority, binder, Integer.valueOf(this.userId)));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th2));
                        }
                        return outcome;
                    }
                    Object obj2 = objInvoke2.getClass().getField("provider").get(objInvoke2);
                    Intrinsics.checkNotNull(obj2);
                    Bundle bundle = new Bundle();
                    bundle.putString(HelperHandoff.KEY_NONCE, n);
                    bundle.putBinder(HelperHandoff.KEY_BINDER, this.service);
                    bundle.putInt(HelperHandoff.KEY_UID, Process.myUid());
                    bundle.putInt(HelperHandoff.KEY_PID, Process.myPid());
                    bundle.putString("apk", System.getProperty(SystemProperties.JAVA_CLASS_PATH));
                    HelperRestoreReport helperRestoreReportReport = this.restorePolicy.report(System.currentTimeMillis());
                    if (helperRestoreReportReport.getEmpty()) {
                        helperRestoreReportReport = null;
                    }
                    if (helperRestoreReportReport != null) {
                        bundle.putLong(HelperHandoff.KEY_RESTORED_AT, helperRestoreReportReport.getLastRestoredAtMs());
                        bundle.putInt(HelperHandoff.KEY_RESTORES, helperRestoreReportReport.getRecent());
                        bundle.putLong(HelperHandoff.KEY_GAVE_UP_AT, helperRestoreReportReport.getGaveUpAtMs());
                    }
                    Method[] methods = obj2.getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    for (Method method : methods) {
                        Method method2 = method;
                        if (Intrinsics.areEqual(method2.getName(), NotificationCompat.CATEGORY_CALL) && method2.getParameterTypes().length == 5 && Intrinsics.areEqual(method2.getParameterTypes()[0], AttributionSource.class)) {
                            AttributionSource attributionSourceBuild = new AttributionSource.Builder(Process.myUid()).setPackageName(ShellContext.SHELL_PACKAGE).build();
                            Intrinsics.checkNotNullExpressionValue(attributionSourceBuild, "build(...)");
                            Bundle bundle2 = (Bundle) method.invoke(obj2, attributionSourceBuild, this.authority, HelperHandoff.METHOD_ATTACH, null, bundle);
                            if (bundle2 == null || !bundle2.getBoolean(HelperHandoff.KEY_ACCEPTED)) {
                                Log.w(HelperProcess.TAG, "handoff rejected: " + (bundle2 != null ? bundle2.getString(HelperHandoff.KEY_REASON) : null));
                                Outcome outcome2 = Outcome.Rejected;
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    Helper helper3 = this;
                                    Result.m9749constructorimpl(objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(objInvoke, this.authority, binder, Integer.valueOf(this.userId)));
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                }
                                return outcome2;
                            }
                            final IBinder binder2 = bundle2.getBinder(HelperHandoff.KEY_TOKEN);
                            if (binder2 == null) {
                                Outcome outcome3 = Outcome.Rejected;
                                try {
                                    Result.Companion companion7 = Result.INSTANCE;
                                    Helper helper4 = this;
                                    Result.m9749constructorimpl(objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(objInvoke, this.authority, binder, Integer.valueOf(this.userId)));
                                } catch (Throwable th4) {
                                    Result.Companion companion8 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th4));
                                }
                                return outcome3;
                            }
                            this.nonce = bundle2.getString(HelperHandoff.KEY_NEXT);
                            this.appToken = binder2;
                            try {
                                binder2.linkToDeath(new IBinder.DeathRecipient() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda6
                                    @Override // android.os.IBinder.DeathRecipient
                                    public final void binderDied() {
                                        HelperProcess.Helper.deliver$lambda$10(this.f$0, binder2);
                                    }
                                }, 0);
                            } catch (Throwable unused) {
                                this.worker.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda7
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.onAppDied(binder2);
                                    }
                                });
                            }
                            Log.i(HelperProcess.TAG, "handed off to " + this.packageName);
                            Outcome outcome4 = Outcome.Accepted;
                            try {
                                Result.Companion companion9 = Result.INSTANCE;
                                Helper helper5 = this;
                                Result.m9749constructorimpl(objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(objInvoke, this.authority, binder, Integer.valueOf(this.userId)));
                            } catch (Throwable th5) {
                                Result.Companion companion10 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th5));
                            }
                            return outcome4;
                        }
                    }
                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                } catch (Throwable th6) {
                    try {
                        Log.w(HelperProcess.TAG, "handoff failed", th6);
                        Outcome outcome5 = Outcome.Failed;
                        try {
                            Result.Companion companion11 = Result.INSTANCE;
                            Method method3 = objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE);
                        } catch (Throwable th7) {
                        }
                        return outcome5;
                    } finally {
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            Result.m9749constructorimpl(objInvoke.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(objInvoke, this.authority, binder, Integer.valueOf(this.userId)));
                        } catch (Throwable th8) {
                            Result.Companion companion13 = Result.INSTANCE;
                            Result.m9749constructorimpl(ResultKt.createFailure(th8));
                        }
                    }
                }
            } catch (Throwable th9) {
                Log.w(HelperProcess.TAG, "getContentProviderExternal failed", th9);
                return Outcome.Failed;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void deliver$lambda$10(final Helper helper, final IBinder iBinder) {
            helper.worker.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onAppDied(iBinder);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onAppDied(IBinder token) {
            Object objM9749constructorimpl;
            if (this.appToken != token) {
                return;
            }
            this.appToken = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper helper = this;
                this.service.releaseAll();
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(HelperProcess.TAG, "cleanup failed", thM9752exceptionOrNullimpl);
            }
            if (!installed()) {
                Log.i(HelperProcess.TAG, this.packageName + " is gone; exiting");
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            Log.i(HelperProcess.TAG, this.packageName + " died; waiting for it to come back");
            final int i = this.deaths + 1;
            this.deaths = i;
            this.worker.postDelayed(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.onAppDied$lambda$15(i, this);
                }
            }, 8000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAppDied$lambda$15(int i, Helper helper) {
            if (i == helper.deaths) {
                helper.maybeRestore();
            }
        }

        private final void maybeRestore() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HelperRestorePolicy.Decision decisionDecide = this.restorePolicy.decide(this.wish, this.appToken != null || this.retrying, jCurrentTimeMillis, forceStopped());
            int i = WhenMappings.$EnumSwitchMapping$1[decisionDecide.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    Log.i(HelperProcess.TAG, "not restoring " + this.packageName + ": " + decisionDecide);
                }
            } else {
                Log.i(HelperProcess.TAG, "restoring " + this.packageName + " (" + this.restorePolicy.report(jCurrentTimeMillis).getRecent() + " in the last window)");
                if (this.wish.getAccessibility()) {
                    restoreAccessibility();
                }
                this.retrying = true;
                redeliver(0);
            }
        }

        private final boolean forceStopped() {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper helper = this;
                ApplicationInfo applicationInfo = this.context.getPackageManager().getApplicationInfo(this.packageName, 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf((applicationInfo.flags & 2097152) != 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(HelperProcess.TAG, "cannot read stopped state of " + this.packageName, thM9752exceptionOrNullimpl);
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        private final void restoreAccessibility() {
            for (String str : RestoreCommands.INSTANCE.accessibility(this.service.runCommand(PermissionCommands.READ_ACCESSIBILITY).getString("output"), PermissionCommands.INSTANCE.accessibilityService(this.packageName))) {
                Bundle bundleRunCommand = this.service.runCommand(str);
                if (bundleRunCommand.getInt("exitCode", -1) != 0) {
                    String string = bundleRunCommand.getString("output");
                    Log.w(HelperProcess.TAG, "restore accessibility: '" + str + "' failed: " + (string != null ? StringsKt.trim((CharSequence) string).toString() : null));
                    return;
                }
            }
            Log.i(HelperProcess.TAG, "accessibility service of " + this.packageName + " written back");
        }

        private final boolean installed() {
            Object objM9749constructorimpl;
            Throwable targetException;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper helper = this;
                this.context.getPackageManager().getClass().getMethod("getPackageUidAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(this.context.getPackageManager(), this.packageName, 0, Integer.valueOf(this.userId));
                objM9749constructorimpl = Result.m9749constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                InvocationTargetException invocationTargetException = thM9752exceptionOrNullimpl instanceof InvocationTargetException ? (InvocationTargetException) thM9752exceptionOrNullimpl : null;
                if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
                    thM9752exceptionOrNullimpl = targetException;
                }
                objM9749constructorimpl = Boolean.valueOf(!(thM9752exceptionOrNullimpl instanceof PackageManager.NameNotFoundException));
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        private final void watchUid() {
            Object objM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper helper = this;
                Constructor declaredConstructor = ActivityManager.class.getDeclaredConstructor(Context.class, Handler.class);
                declaredConstructor.setAccessible(true);
                ActivityManager activityManager = (ActivityManager) declaredConstructor.newInstance(this.context, this.worker);
                Class<?> cls = Class.forName("android.app.ActivityManager$OnUidImportanceListener");
                objM9749constructorimpl = Result.m9749constructorimpl(ActivityManager.class.getMethod("addOnUidImportanceListener", cls, Integer.TYPE).invoke(activityManager, Proxy.newProxyInstance(HelperProcess.class.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda8
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return HelperProcess.Helper.watchUid$lambda$22$lambda$21(this.f$0, obj, method, objArr);
                    }
                }), 400));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(HelperProcess.TAG, "cannot watch " + this.packageName + "; relying on the app to restart the helper", thM9752exceptionOrNullimpl);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final Object watchUid$lambda$22$lambda$21(Helper helper, Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "MikaHelperUidListener";
                    }
                    return null;
                case -1295482945:
                    if (name.equals("equals")) {
                        return Boolean.valueOf(obj == (objArr != null ? ArraysKt.getOrNull(objArr, 0) : null));
                    }
                    return null;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(obj));
                    }
                    return null;
                case 2074622789:
                    if (!name.equals("onUidImportance")) {
                        return null;
                    }
                    Object obj2 = objArr[0];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj2).intValue();
                    Object obj3 = objArr[1];
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                    helper.onUidImportance(iIntValue, ((Integer) obj3).intValue());
                    return null;
                default:
                    return null;
            }
        }

        private final void onUidImportance(int uid, int importance) {
            if (uid != this.appUid || importance == 1000) {
                return;
            }
            this.worker.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.onUidImportance$lambda$24(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onUidImportance$lambda$24(Helper helper) {
            if (helper.appToken != null || helper.retrying) {
                return;
            }
            helper.redeliver(0);
        }

        private final void redeliver(final int attempt) {
            if (this.appToken != null) {
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[deliver(this.nonce).ordinal()];
            if (i == 1) {
                this.retrying = false;
                return;
            }
            if (i == 2) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i2 = attempt + 1;
            long[] jArr = RETRY_DELAYS_MS;
            boolean z = i2 < jArr.length;
            this.retrying = z;
            if (z) {
                this.worker.postDelayed(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        HelperProcess.Helper.redeliver$lambda$25(this.f$0, attempt);
                    }
                }, jArr[i2]);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void redeliver$lambda$25(Helper helper, int i) {
            helper.redeliver(i + 1);
        }

        private final boolean signedAsPinned() {
            Object objM9749constructorimpl;
            PackageInfo packageInfo;
            ArrayList arrayList;
            Signature[] apkContentsSigners;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper helper = this;
                PackageManager packageManager = this.context.getPackageManager();
                boolean z = true;
                if (this.userId == 0) {
                    packageInfo = packageManager.getPackageInfo(this.packageName, 134217728);
                } else {
                    Object objInvoke = packageManager.getClass().getMethod("getPackageInfoAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(packageManager, this.packageName, 134217728, Integer.valueOf(this.userId));
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.content.pm.PackageInfo");
                    packageInfo = (PackageInfo) objInvoke;
                }
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
                    for (Signature signature : apkContentsSigners) {
                        arrayList2.add(signature.toByteArray());
                    }
                    arrayList = arrayList2;
                }
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null || applicationInfo.uid != this.appUid || !Intrinsics.areEqual(HelperHandoff.INSTANCE.certPin(arrayList), this.certPin)) {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(HelperProcess.TAG, "cannot read signing info of " + this.packageName, thM9752exceptionOrNullimpl);
                objM9749constructorimpl = false;
            }
            return ((Boolean) objM9749constructorimpl).booleanValue();
        }

        private final void killOtherInstances() {
            int iIntValue;
            Object objM9749constructorimpl;
            int iMyPid = Process.myPid();
            String strProcessName = HelperHandoff.INSTANCE.processName(this.packageName);
            File[] fileArrListFiles = new File("/proc").listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    Integer intOrNull = StringsKt.toIntOrNull(name);
                    if (intOrNull != null && (iIntValue = intOrNull.intValue()) != iMyPid) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Helper helper = this;
                            objM9749constructorimpl = Result.m9749constructorimpl(FilesKt.readBytes(new File(file, "cmdline")));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                            objM9749constructorimpl = null;
                        }
                        byte[] bArr = (byte[]) objM9749constructorimpl;
                        if (bArr != null) {
                            ArrayList arrayList = new ArrayList();
                            for (byte b : bArr) {
                                if (b == 0) {
                                    break;
                                }
                                arrayList.add(Byte.valueOf(b));
                            }
                            if (Intrinsics.areEqual(new String(CollectionsKt.toByteArray(arrayList), Charsets.UTF_8), strProcessName)) {
                                Log.i(HelperProcess.TAG, "stopping older helper " + iIntValue);
                                Process.killProcess(iIntValue);
                            }
                        }
                    }
                }
            }
        }
    }
}
