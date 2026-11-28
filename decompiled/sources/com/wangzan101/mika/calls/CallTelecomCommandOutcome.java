package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: CallTelecomAccess.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eR\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/calls/CallTelecomCommandOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "FAILED", "SHELL_APP_OPS_DENIED", "appOpsFailureMessage", "", "getAppOpsFailureMessage", "()Ljava/lang/String;", "verificationFailure", "readBack", "telecomGranted", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CallTelecomCommandOutcome {
    OK,
    FAILED,
    SHELL_APP_OPS_DENIED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex shellAppOpsDenied = new Regex("(?im)^\\h*(?:java\\.lang\\.)?SecurityException:\\h*uid\\h+2000\\h+does not have\\h+android\\.permission\\.MANAGE_APP_OPS_MODES\\b");
    private static final Regex commandError = new Regex("(?im)^\\s*(unknown command|error[: ]|command\\[.*]\\s*:\\s*error|exception|permission denial|securityexception)");

    /* JADX INFO: compiled from: CallTelecomAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CallTelecomCommandOutcome.values().length];
            try {
                iArr[CallTelecomCommandOutcome.SHELL_APP_OPS_DENIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<CallTelecomCommandOutcome> getEntries() {
        return $ENTRIES;
    }

    public final String getAppOpsFailureMessage() {
        if (WhenMappings.$EnumSwitchMapping$0[ordinal()] == 1) {
            return "系统限制 ADB 修改通话管理权限（缺少 MANAGE_APP_OPS_MODES），无法启用电话伴侣";
        }
        return "系统未授予管理通话权限";
    }

    public final String verificationFailure(String readBack, boolean telecomGranted) {
        if (this != OK) {
            return getAppOpsFailureMessage();
        }
        if (!Intrinsics.areEqual(readBack, "default") || !telecomGranted) {
            if (CollectionsKt.contains(SetsKt.setOf((Object[]) new String[]{"default", "ignore", "deny", "errored", "foreground"}), readBack)) {
                return "已尝试授权，但系统读回的通话管理权限仍为 " + readBack + "，无法启用电话伴侣";
            }
            if (!Intrinsics.areEqual(readBack, "allow")) {
                return "授权命令已执行，但无法读回通话管理权限状态，请重试";
            }
            if (!telecomGranted) {
                return "通话管理权限已读回 allow，但系统通话服务仍未授权，无法启用电话伴侣";
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: CallTelecomAccess.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/calls/CallTelecomCommandOutcome$Companion;", "", "<init>", "()V", "shellAppOpsDenied", "Lkotlin/text/Regex;", "commandError", "classify", "Lcom/wangzan101/mika/calls/CallTelecomCommandOutcome;", "exitCode", "", "output", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallTelecomCommandOutcome classify(int exitCode, String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            String str = output;
            if (CallTelecomCommandOutcome.shellAppOpsDenied.containsMatchIn(str)) {
                return CallTelecomCommandOutcome.SHELL_APP_OPS_DENIED;
            }
            if (exitCode != 0 || CallTelecomCommandOutcome.commandError.containsMatchIn(str)) {
                return CallTelecomCommandOutcome.FAILED;
            }
            return CallTelecomCommandOutcome.OK;
        }
    }
}
