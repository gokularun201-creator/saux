package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: HelperHandoff.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002ABB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nJ&\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\nJ&\u0010\"\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\nJ\u000e\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nJ6\u0010'\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nJ*\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050)JJ\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0/2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0/2\u0006\u0010&\u001a\u00020\nJ\u0016\u00100\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020 \u0018\u000102J\u0010\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\nH\u0002J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0005JB\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/HelperHandoff;", "", "<init>", "()V", "SHELL_UID", "", "PER_USER_RANGE", "FIRST_APP_UID", "LAST_APP_UID", "METHOD_ATTACH", "", "HELPER_CLASS", "KEY_NONCE", "KEY_BINDER", "KEY_UID", "KEY_PID", "KEY_APK", "KEY_RESTORED_AT", "KEY_RESTORES", "KEY_GAVE_UP_AT", "KEY_ACCEPTED", "KEY_NEXT", "KEY_TOKEN", "KEY_REASON", "authority", "packageName", "processName", "command", "apkPath", "appUid", "certPin", "stdinLine", "", HelperHandoff.KEY_NONCE, "rootCommand", "USB_SCRIPT", "PRIMARY_STORAGE", "usbCommand", "scriptPath", "usbScript", "usbScriptWrites", "Lkotlinx/coroutines/flow/Flow;", "", "helper", "resets", "usbFile", "connected", "Lkotlin/Function0;", "usbStub", "certs", "", "quote", "s", "callerClass", "Lcom/wangzan101/mika/core/device/shell/HelperHandoff$CallerClass;", HelperHandoff.KEY_UID, "check", "Lcom/wangzan101/mika/core/device/shell/HelperHandoff$Reject;", "callingUid", "callingPid", "reportedUid", "reportedPid", "helperApk", "appApk", "hasBinder", "CallerClass", "Reject", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperHandoff {
    private static final int FIRST_APP_UID = 10000;
    public static final String HELPER_CLASS = "com.wangzan101.mika.shell.HelperMain";
    public static final HelperHandoff INSTANCE = new HelperHandoff();
    public static final String KEY_ACCEPTED = "accepted";
    public static final String KEY_APK = "apk";
    public static final String KEY_BINDER = "binder";
    public static final String KEY_GAVE_UP_AT = "restoreGaveUpAt";
    public static final String KEY_NEXT = "next";
    public static final String KEY_NONCE = "nonce";
    public static final String KEY_PID = "pid";
    public static final String KEY_REASON = "reason";
    public static final String KEY_RESTORED_AT = "restoredAt";
    public static final String KEY_RESTORES = "restores";
    public static final String KEY_TOKEN = "token";
    public static final String KEY_UID = "uid";
    private static final int LAST_APP_UID = 19999;
    public static final String METHOD_ATTACH = "attach";
    private static final int PER_USER_RANGE = 100000;
    private static final String PRIMARY_STORAGE = "/storage/emulated/0/";
    public static final int SHELL_UID = 2000;
    public static final String USB_SCRIPT = "usb-start.sh";

    /* JADX INFO: compiled from: HelperHandoff.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/HelperHandoff$CallerClass;", "", "<init>", "(Ljava/lang/String;I)V", "Root", "Shell", "ShellOtherUser", "OrdinaryApp", "Other", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum CallerClass {
        Root,
        Shell,
        ShellOtherUser,
        OrdinaryApp,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<CallerClass> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: HelperHandoff.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/HelperHandoff$Reject;", "", "<init>", "(Ljava/lang/String;I)V", "NotShell", "IdMismatch", "StaleApk", "NoBinder", "BadNonce", "BinderElsewhere", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Reject {
        NotShell,
        IdMismatch,
        StaleApk,
        NoBinder,
        BadNonce,
        BinderElsewhere;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Reject> getEntries() {
            return $ENTRIES;
        }
    }

    private HelperHandoff() {
    }

    public final String authority(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return packageName + ".helper";
    }

    public final String processName(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return packageName + ":helper";
    }

    public final String command(String apkPath, String packageName, int appUid, String certPin) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(certPin, "certPin");
        return "read n; (echo \"$n\" | CLASSPATH=" + quote(apkPath) + " setsid app_process /system/bin --nice-name=" + quote(processName(packageName)) + " com.wangzan101.mika.shell.HelperMain " + quote(packageName) + StringUtils.SPACE + appUid + StringUtils.SPACE + quote(certPin) + " >/dev/null 2>&1 &); read _";
    }

    public final byte[] stdinLine(String nonce) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        byte[] bytes = (nonce + StringUtils.LF).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final String rootCommand(String apkPath, String packageName, int appUid, String certPin) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(certPin, "certPin");
        return "id -u; " + command(apkPath, packageName, appUid, certPin);
    }

    public final String usbCommand(String scriptPath) {
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        if (StringsKt.startsWith$default(scriptPath, PRIMARY_STORAGE, false, 2, (Object) null)) {
            scriptPath = "/sdcard/" + StringsKt.removePrefix(scriptPath, (CharSequence) PRIMARY_STORAGE);
        }
        return "adb shell sh " + scriptPath;
    }

    public final String usbScript(String apkPath, String packageName, int appUid, String certPin, String nonce, String scriptPath) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(certPin, "certPin");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        String strQuote = quote(processName(packageName));
        String strUsbCommand = usbCommand(scriptPath);
        return StringsKt.trimMargin$default("\n            |#!/system/bin/sh\n            |# Written by Mika. Starts Mika's phone helper from a computer: " + strUsbCommand + "\n            |if [ \"$(id -u)\" != \"2000\" ]; then\n            |  echo \"Run this from a computer over USB: " + strUsbCommand + "\"\n            |  exit 1\n            |fi\n            |if [ ! -f " + quote(apkPath) + " ]; then\n            |  echo \"Mika was updated or reinstalled. Open Mika once, then run this command again.\"\n            |  exit 1\n            |fi\n            |n=" + quote(nonce) + "\n            |(echo \"$n\" | CLASSPATH=" + quote(apkPath) + " nohup setsid app_process /system/bin --nice-name=" + strQuote + " com.wangzan101.mika.shell.HelperMain " + quote(packageName) + StringUtils.SPACE + appUid + StringUtils.SPACE + quote(certPin) + " >/dev/null 2>&1 &)\n            |sleep 2\n            |if pidof " + strQuote + " >/dev/null 2>&1; then\n            |  echo \"Mika helper starting... Open Mika to confirm phone control is ready.\"\n            |  echo \"On most phones it keeps running after you unplug the cable. After a phone restart, or if phone control stopped after unplugging, plug in and run this command again.\"\n            |else\n            |  echo \"Mika helper did not start. Open Mika once, then run this command again.\"\n            |  exit 1\n            |fi\n            |", null, 1, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.device.shell.HelperHandoff$usbScriptWrites$1, reason: invalid class name */
    /* JADX INFO: compiled from: HelperHandoff.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "h", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.device.shell.HelperHandoff$usbScriptWrites$1", f = "HelperHandoff.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Object, Integer, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(Object obj, int i, Continuation<? super Boolean> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Integer num, Continuation<? super Boolean> continuation) {
            return invoke(obj, num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.L$0 != null);
        }
    }

    public final Flow<Boolean> usbScriptWrites(Flow<? extends Object> helper, Flow<Integer> resets) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(resets, "resets");
        return FlowKt.combine(helper, resets, new AnonymousClass1(null));
    }

    public final String usbFile(boolean connected, String apkPath, String packageName, int appUid, Function0<String> certPin, Function0<String> nonce, String scriptPath) {
        Intrinsics.checkNotNullParameter(apkPath, "apkPath");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(certPin, "certPin");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        if (connected) {
            return usbStub(packageName, scriptPath);
        }
        return usbScript(apkPath, packageName, appUid, certPin.invoke(), nonce.invoke(), scriptPath);
    }

    public final String usbStub(String packageName, String scriptPath) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(scriptPath, "scriptPath");
        return StringsKt.trimMargin$default("\n            |#!/system/bin/sh\n            |# Written by Mika. The phone helper is connected, so this file holds no start code.\n            |if pidof " + quote(processName(packageName)) + " >/dev/null 2>&1; then\n            |  echo \"Mika helper is already running. Nothing to do.\"\n            |else\n            |  echo \"Mika helper is not running. Open Mika once, then run this command again: " + usbCommand(scriptPath) + "\"\n            |  exit 1\n            |fi\n            |", null, 1, null);
    }

    public final String certPin(List<byte[]> certs) {
        List<byte[]> list = certs;
        if (list == null || list.isEmpty()) {
            return null;
        }
        List<byte[]> list2 = certs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest((byte[]) it.next());
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            arrayList.add(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.device.shell.HelperHandoff$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelperHandoff.certPin$lambda$1$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null));
        }
        return CollectionsKt.joinToString$default(CollectionsKt.sorted(arrayList), ",", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence certPin$lambda$1$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String quote(String s) {
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    public final CallerClass callerClass(int uid) {
        int i = uid % 100000;
        if (uid == 0) {
            return CallerClass.Root;
        }
        if (uid == 2000) {
            return CallerClass.Shell;
        }
        if (i == 2000) {
            return CallerClass.ShellOtherUser;
        }
        if (10000 <= i && i < 20000) {
            return CallerClass.OrdinaryApp;
        }
        return CallerClass.Other;
    }

    public final Reject check(int callingUid, int callingPid, int reportedUid, int reportedPid, String helperApk, String appApk, boolean hasBinder) {
        Intrinsics.checkNotNullParameter(appApk, "appApk");
        if (callingUid != 2000) {
            return Reject.NotShell;
        }
        if (reportedUid != callingUid || reportedPid != callingPid) {
            return Reject.IdMismatch;
        }
        if (!Intrinsics.areEqual(helperApk, appApk)) {
            return Reject.StaleApk;
        }
        if (hasBinder) {
            return null;
        }
        return Reject.NoBinder;
    }
}
