package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/PermissionCommands;", "", "<init>", "()V", "WRITE_SECURE_SETTINGS", "", "READ_ACCESSIBILITY", "EXIT_MARK", "accessibilityService", "pkg", "grantWriteSecureSettings", "revokeWriteSecureSettings", "whitelistAdd", "whitelistRemove", "writeAccessibility", "", "list", "quote", "s", UiStates.CHECKED, "command", "exitCode", "", "output", "(Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PermissionCommands {
    public static final String EXIT_MARK = "__mika_exit=";
    public static final PermissionCommands INSTANCE = new PermissionCommands();
    public static final String READ_ACCESSIBILITY = "settings get secure enabled_accessibility_services";
    public static final String WRITE_SECURE_SETTINGS = "android.permission.WRITE_SECURE_SETTINGS";

    private PermissionCommands() {
    }

    public final String accessibilityService(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return pkg + "/" + (StringsKt.startsWith$default("com.wangzan101.mika.a11y.MikaAccessibilityService", new StringBuilder().append(pkg).append(".").toString(), false, 2, (Object) null) ? StringsKt.removePrefix("com.wangzan101.mika.a11y.MikaAccessibilityService", (CharSequence) pkg) : "com.wangzan101.mika.a11y.MikaAccessibilityService");
    }

    public final String grantWriteSecureSettings(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return "pm grant " + pkg + " android.permission.WRITE_SECURE_SETTINGS";
    }

    public final String revokeWriteSecureSettings(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return "pm revoke " + pkg + " android.permission.WRITE_SECURE_SETTINGS";
    }

    public final String whitelistAdd(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return "cmd deviceidle whitelist +" + pkg;
    }

    public final String whitelistRemove(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return "cmd deviceidle whitelist -" + pkg;
    }

    public final List<String> writeAccessibility(String list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return list.length() == 0 ? CollectionsKt.listOf((Object[]) new String[]{"settings delete secure enabled_accessibility_services", "settings put secure accessibility_enabled 0"}) : CollectionsKt.listOf((Object[]) new String[]{"settings put secure enabled_accessibility_services " + quote(list), RestoreCommands.ENABLE_ACCESSIBILITY});
    }

    public final String quote(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    public final String checked(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return command + " 2>&1; echo __mika_exit=$?";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String exitCode$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    public final Integer exitCode(String output) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(output, "output");
        Object obj = null;
        for (Object obj2 : SequencesKt.map(StringsKt.lineSequence(output), new Function1() { // from class: com.wangzan101.mika.core.device.shell.PermissionCommands$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return PermissionCommands.exitCode$lambda$0((String) obj3);
            }
        })) {
            if (StringsKt.startsWith$default((String) obj2, EXIT_MARK, false, 2, (Object) null)) {
                obj = obj2;
            }
        }
        String str = (String) obj;
        if (str == null || (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) EXIT_MARK)) == null) {
            return null;
        }
        return StringsKt.toIntOrNull(strRemovePrefix);
    }
}
