package com.wangzan101.mika.calls;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.telecom.TelecomManager;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CallTelecomAccess.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0019\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u0015J\b\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001d\u001a\u00020\u0015H\u0002J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010\"\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0012\u0010#\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\n \b*\u0004\u0018\u00010\u000e0\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/calls/CallTelecomAccess;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "telecom", "Landroid/telecom/TelecomManager;", "kotlin.jvm.PlatformType", "getTelecom", "()Landroid/telecom/TelecomManager;", "journal", "Landroid/content/SharedPreferences;", "pkg", "", "user", "", "boot", "getBoot", "()Ljava/lang/String;", "currentBootPrepared", "", "supported", "getSupported", "()Z", "hasPhonePermissions", "ready", "preparedOnEarlierBoot", "managePermission", "packageManagePermission", "prepare", "shell", "Lcom/wangzan101/mika/shell/IMikaShell;", "prepareDefaultPermission", "rollback", "readOp", "command", "Lcom/wangzan101/mika/calls/CallTelecomCommandOutcome;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallTelecomAccess {

    @Deprecated
    public static final String COMPANION = "owns_companion";

    @Deprecated
    public static final String OWNS_PACKAGE_PERMISSION = "owns_package_call_permission";

    @Deprecated
    public static final String PREPARED = "prepared_boot";

    @Deprecated
    public static final String PREVIOUS_OP = "previous_call_op";
    private final Context context;
    private volatile boolean currentBootPrepared;
    private final SharedPreferences journal;
    private final String pkg;
    private final int user;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public CallTelecomAccess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.journal = context.getSharedPreferences("mika_call_access", 0);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNull(packageName);
        if (!new Regex("[A-Za-z0-9_.]+").matches(packageName)) {
            throw new IllegalStateException("Check failed.");
        }
        this.pkg = packageName;
        this.user = Process.myUid() / 100000;
    }

    private final TelecomManager getTelecom() {
        return (TelecomManager) this.context.getSystemService(TelecomManager.class);
    }

    private final String getBoot() {
        return Settings.Global.getString(this.context.getContentResolver(), "boot_count");
    }

    public final boolean getSupported() {
        return Build.VERSION.SDK_INT >= 31 && this.user == 0 && this.context.getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    public final boolean hasPhonePermissions() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_PHONE_STATE", "android.permission.CALL_PHONE"});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (this.context.checkSelfPermission((String) it.next()) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean ready() {
        String boot;
        if (getSupported() && hasPhonePermissions()) {
            return (this.currentBootPrepared || ((boot = getBoot()) != null && Intrinsics.areEqual(boot, this.journal.getString(PREPARED, null)))) && managePermission();
        }
        return false;
    }

    public final boolean preparedOnEarlierBoot() {
        return CallTelecomAccessKt.preparedOnEarlierBoot(this.journal.getString(PREPARED, null), getBoot(), this.currentBootPrepared);
    }

    private final boolean managePermission() {
        Object objM9749constructorimpl;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CallTelecomAccess callTelecomAccess = this;
            TelecomManager telecom = getTelecom();
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(telecom != null && telecom.hasManageOngoingCallsPermission()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    private final boolean packageManagePermission() {
        return this.context.checkSelfPermission("android.permission.MANAGE_ONGOING_CALLS") == 0;
    }

    public final String prepare(IMikaShell shell) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        String strVerificationFailure;
        Intrinsics.checkNotNullParameter(shell, "shell");
        if (!getSupported()) {
            return "电话伴侣模式需要 Android 12 及以上、主用户及运营商通话功能";
        }
        if (!hasPhonePermissions()) {
            return "请在 Mika 的系统权限中允许电话权限";
        }
        String op = readOp(shell);
        if (op == null) {
            return "无法读回电话权限状态";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            CallTelecomAccess callTelecomAccess = this;
            TelecomManager telecom = getTelecom();
            objM9749constructorimpl = Result.m9749constructorimpl(telecom != null ? telecom.getDefaultDialerPackage() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            return "无法读回系统默认拨号器";
        }
        String string = this.journal.getString(PREVIOUS_OP, null);
        if (!Intrinsics.areEqual(op, "allow")) {
            if (!this.journal.edit().putString(PREVIOUS_OP, op).commit()) {
                return "无法保存电话权限还原信息";
            }
            CallTelecomCommandOutcome callTelecomCommandOutcomeCommand = command(shell, "cmd appops set --user " + this.user + StringUtils.SPACE + this.pkg + " MANAGE_ONGOING_CALLS allow");
            String op2 = callTelecomCommandOutcomeCommand == CallTelecomCommandOutcome.OK ? readOp(shell) : null;
            if (Intrinsics.areEqual(op, "default") && Intrinsics.areEqual(op2, "default")) {
                strVerificationFailure = prepareDefaultPermission(shell);
            } else {
                strVerificationFailure = callTelecomCommandOutcomeCommand.verificationFailure(op2, Intrinsics.areEqual(op2, "allow") && managePermission());
            }
            if (strVerificationFailure != null) {
                rollback(shell);
                return strVerificationFailure;
            }
        } else if (!managePermission()) {
            return "此系统不允许 Mika 管理运营商通话";
        }
        if (!Intrinsics.areEqual(op, "allow") || string != null || this.journal.getBoolean(COMPANION, false)) {
            if (!this.journal.edit().putBoolean(COMPANION, true).commit()) {
                rollback(shell);
                return "无法保存电话伴侣还原信息";
            }
            if (command(shell, "cmd telecom add-or-remove-call-companion-app " + this.pkg + " 1") != CallTelecomCommandOutcome.OK) {
                rollback(shell);
                return "此系统未接受电话伴侣注册";
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            CallTelecomAccess callTelecomAccess2 = this;
            TelecomManager telecom2 = getTelecom();
            objM9749constructorimpl2 = Result.m9749constructorimpl(telecom2 != null ? telecom2.getDefaultDialerPackage() : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        if (!Intrinsics.areEqual(objM9749constructorimpl2, str)) {
            rollback(shell);
            return "系统默认拨号器发生变化，已停止配置";
        }
        if (!this.journal.edit().putString(PREPARED, getBoot()).commit()) {
            rollback(shell);
            return "无法保存电话伴侣配置";
        }
        this.currentBootPrepared = true;
        return null;
    }

    private final String prepareDefaultPermission(IMikaShell shell) {
        if (!packageManagePermission()) {
            if (!this.journal.edit().putBoolean(OWNS_PACKAGE_PERMISSION, true).commit()) {
                return "无法保存电话权限还原信息";
            }
            if (command(shell, "pm grant --user " + this.user + StringUtils.SPACE + this.pkg + " android.permission.MANAGE_ONGOING_CALLS") != CallTelecomCommandOutcome.OK) {
                return "系统未接受管理通话权限的直接授权";
            }
        }
        return CallTelecomCommandOutcome.OK.verificationFailure("default", managePermission());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d9  */
    public final boolean rollback(IMikaShell shell) {
        this.currentBootPrepared = false;
        boolean zCommit = this.journal.edit().remove(PREPARED).commit();
        boolean z = this.journal.getBoolean(OWNS_PACKAGE_PERMISSION, false);
        if (!this.journal.getBoolean(COMPANION, false) && !this.journal.contains(PREVIOUS_OP) && !z) {
            return zCommit;
        }
        if (shell == null) {
            return false;
        }
        if (this.journal.getBoolean(COMPANION, false)) {
            if (command(shell, "cmd telecom add-or-remove-call-companion-app " + this.pkg + " 0") != CallTelecomCommandOutcome.OK || !this.journal.edit().remove(COMPANION).commit()) {
                zCommit = false;
            }
        }
        String string = this.journal.getString(PREVIOUS_OP, null);
        if (string != null) {
            String op = readOp(shell);
            String str = Intrinsics.areEqual(string, "errored") ? "deny" : string;
            if (op == null) {
                zCommit = false;
            } else if (Intrinsics.areEqual(op, "allow")) {
                if (command(shell, "cmd appops set --user " + this.user + StringUtils.SPACE + this.pkg + " MANAGE_ONGOING_CALLS " + str) != CallTelecomCommandOutcome.OK || !Intrinsics.areEqual(readOp(shell), string)) {
                    zCommit = false;
                } else if (!this.journal.edit().remove(PREVIOUS_OP).commit()) {
                    zCommit = false;
                }
            } else if (!this.journal.edit().remove(PREVIOUS_OP).commit()) {
                zCommit = false;
            }
        }
        if (z) {
            if (packageManagePermission()) {
                if (command(shell, "pm revoke --user " + this.user + StringUtils.SPACE + this.pkg + " android.permission.MANAGE_ONGOING_CALLS") != CallTelecomCommandOutcome.OK || packageManagePermission()) {
                    return false;
                }
            }
            if (!this.journal.edit().remove(OWNS_PACKAGE_PERMISSION).commit()) {
                return false;
            }
        }
        return zCommit;
    }

    private final String readOp(IMikaShell shell) {
        Object objM9749constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallTelecomAccess callTelecomAccess = this;
            objM9749constructorimpl = Result.m9749constructorimpl(shell.runCommand("cmd appops get --user " + this.user + StringUtils.SPACE + this.pkg + " MANAGE_ONGOING_CALLS"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Bundle bundle = (Bundle) objM9749constructorimpl;
        if (bundle == null) {
            return null;
        }
        if (bundle.getInt("exitCode", -1) != 0) {
            bundle = null;
        }
        if (bundle == null || (string = bundle.getString("output")) == null) {
            return null;
        }
        return CallPolicy.INSTANCE.previousAppOpMode(string);
    }

    private final CallTelecomCommandOutcome command(IMikaShell shell, String command) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            CallTelecomAccess callTelecomAccess = this;
            objM9749constructorimpl = Result.m9749constructorimpl(shell.runCommand(command));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Bundle bundle = (Bundle) objM9749constructorimpl;
        if (bundle == null) {
            return CallTelecomCommandOutcome.FAILED;
        }
        CallTelecomCommandOutcome.Companion companion3 = CallTelecomCommandOutcome.INSTANCE;
        int i = bundle.getInt("exitCode", -1);
        String string = bundle.getString("output");
        if (string == null) {
            string = "";
        }
        return companion3.classify(i, string);
    }

    /* JADX INFO: compiled from: CallTelecomAccess.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/CallTelecomAccess$Companion;", "", "<init>", "()V", "PREPARED", "", "PREVIOUS_OP", "COMPANION", "OWNS_PACKAGE_PERMISSION", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
