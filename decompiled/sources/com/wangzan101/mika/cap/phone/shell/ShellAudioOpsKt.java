package com.wangzan101.mika.cap.phone.shell;

import android.os.Binder;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellAudioOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a+\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\b\u001a\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000\u001a+\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\r\u001aC\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000f*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0002\u0010\u0014\u001a%\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\u0010\u0016\u001a+\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\r\u001a)\u0010\u0017\u001a\u0002H\u0018\"\u0004\b\u0000\u0010\u0018*\u00020\u00022\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001aH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"audioMuted", "", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "packageName", "", "user", "", "muted", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/Integer;Z)Z", "writeRecorded", "key", "mode", "restoreAudioMode", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Z", "appops", "Lkotlin/Pair;", "verb", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lkotlin/Pair;", "otherUser", "userId", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;I)Ljava/lang/Integer;", "audioMode", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/String;", "asCallAudioShell", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellAudioOpsKt {
    public static final boolean audioMuted(ShellService shellService, String packageName, Integer num, boolean z) {
        boolean zRestoreAudioMode;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (shellService.getMuted()) {
            String strOf = AppAudioKey.INSTANCE.of(packageName, num);
            if (z) {
                zRestoreAudioMode = false;
                if (!shellService.getMuted().contains(strOf)) {
                    Pair pairAppops$default = appops$default(shellService, "get", packageName, num, null, 8, null);
                    int iIntValue = ((Number) pairAppops$default.component1()).intValue();
                    String str = (String) pairAppops$default.component2();
                    if (iIntValue != 0) {
                        return false;
                    }
                    shellService.getMuted().put(strOf, ShellService.INSTANCE.parsePlayAudioMode$app_release(str));
                }
                if (appops(shellService, "set", packageName, num, "deny").getFirst().intValue() == 0) {
                    zRestoreAudioMode = true;
                }
            } else {
                zRestoreAudioMode = restoreAudioMode(shellService, packageName, num, AudioMuteLedger.INSTANCE.restoreMode(shellService.getMuted().get(strOf)));
                if (zRestoreAudioMode) {
                    shellService.getMuted().remove(strOf);
                }
            }
            return zRestoreAudioMode;
        }
    }

    public static final boolean writeRecorded(ShellService shellService, String key, String mode) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Pair<String, Integer> pair = AppAudioKey.INSTANCE.parse(key);
        if (pair == null) {
            return true;
        }
        return restoreAudioMode(shellService, pair.component1(), pair.component2(), mode);
    }

    public static final boolean restoreAudioMode(ShellService shellService, String packageName, Integer num, String mode) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (appops(shellService, "set", packageName, num, mode).getFirst().intValue() == 0) {
            return true;
        }
        Pair pairAppops$default = appops$default(shellService, "get", packageName, num, null, 8, null);
        return ((Number) pairAppops$default.component1()).intValue() == 0 && Intrinsics.areEqual(AudioMuteLedger.INSTANCE.readMode$app_release((String) pairAppops$default.component2()), mode);
    }

    public static /* synthetic */ Pair appops$default(ShellService shellService, String str, String str2, Integer num, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return appops(shellService, str, str2, num, str3);
    }

    public static final Pair<Integer, String> appops(ShellService shellService, String verb, String packageName, Integer num, String str) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        String strValueOf = String.valueOf(num != null ? num.intValue() : shellService.getMyUser());
        return str == null ? ShellExecOpsKt.sh(shellService, "appops", verb, "--user", strValueOf, packageName, "PLAY_AUDIO") : ShellExecOpsKt.sh(shellService, "appops", verb, "--user", strValueOf, packageName, "PLAY_AUDIO", str);
    }

    public static final Integer otherUser(ShellService shellService, int i) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Integer numValueOf = Integer.valueOf(i);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue == shellService.getMyUser()) {
            return null;
        }
        return numValueOf;
    }

    public static final String audioMode(ShellService shellService, String packageName, Integer num) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Pair pairAppops$default = appops$default(shellService, "get", packageName, num, null, 8, null);
        int iIntValue = ((Number) pairAppops$default.component1()).intValue();
        String str = (String) pairAppops$default.component2();
        if (iIntValue == 0) {
            return ShellService.INSTANCE.parsePlayAudioMode$app_release(str);
        }
        return null;
    }

    public static final boolean audioMode(ShellService shellService, String packageName, Integer num, String mode) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!ShellService.INSTANCE.getMODE_RE$app_release().matches(mode)) {
            return false;
        }
        boolean zRestoreAudioMode = restoreAudioMode(shellService, packageName, num, AudioMuteLedger.INSTANCE.restoreMode(mode));
        if (zRestoreAudioMode) {
            synchronized (shellService.getMuted()) {
                shellService.getMuted().remove(AppAudioKey.INSTANCE.of(packageName, num));
                Unit unit = Unit.INSTANCE;
            }
        }
        return zRestoreAudioMode;
    }

    public static final <T> T asCallAudioShell(ShellService shellService, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            Binder.restoreCallingIdentity(jClearCallingIdentity);
            InlineMarker.finallyEnd(1);
        }
    }
}
