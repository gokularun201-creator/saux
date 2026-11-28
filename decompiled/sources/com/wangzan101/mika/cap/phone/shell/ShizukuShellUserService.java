package com.wangzan101.mika.cap.phone.shell;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.view.Surface;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShizukuShellUserService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0018\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0091\u00012\u00020\u0001:\u0002\u0091\u0001B\u0011\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0017¢\u0006\u0004\b\u0004\u0010\u0006J(\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH\u0016J \u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\u0018\u0010 \u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0019H\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u0016H\u0016J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020\u0019H\u0016J.\u0010+\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u00162\b\u0010-\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010.\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u0016H\u0016J\u0018\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0016J\b\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u0012H\u0016J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020\u0016H\u0016J\u0018\u00109\u001a\u00020:2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0016H\u0016J\u0012\u0010<\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\bH\u0016J\u0018\u0010=\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH\u0016J\n\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010?\u001a\u0004\u0018\u00010\u00162\u0006\u0010@\u001a\u00020\bH\u0016J\u0010\u0010A\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010B\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016H\u0016J\u0010\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\bH\u0016J\u0012\u0010E\u001a\u0004\u0018\u00010:2\u0006\u0010F\u001a\u00020GH\u0016J\u0010\u0010H\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0016J(\u0010I\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010J\u001a\u0002042\u0006\u0010K\u001a\u0002042\u0006\u0010L\u001a\u00020MH\u0016J\"\u0010N\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\u0010\u0010S\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0016H\u0016J\u0010\u0010T\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\bH\u0016J\n\u0010V\u001a\u0004\u0018\u00010:H\u0016J(\u0010W\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u0019H\u0016J\u0018\u0010Y\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\bH\u0016J\b\u0010Z\u001a\u00020\u0019H\u0016J\b\u0010[\u001a\u00020\u0019H\u0016J \u0010\\\u001a\u00020\u00192\u0006\u0010]\u001a\u00020\b2\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\bH\u0016J\u001a\u0010a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\bH\u0016J \u0010b\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0019H\u0016J \u0010c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0016H\u0016J\u0018\u0010d\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\bH\u0016J7\u0010e\u001a\u0004\u0018\u00010:2\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010g2\u000e\u0010h\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010gH\u0016¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020\u0019H\u0016J(\u0010k\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016H\u0016J\u0018\u0010l\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010m\u001a\u00020:2\u0006\u0010%\u001a\u00020\bH\u0016J\u0018\u0010n\u001a\u00020:2\u0006\u0010%\u001a\u00020\b2\u0006\u0010o\u001a\u00020pH\u0016J\u0010\u0010q\u001a\u00020\u00122\u0006\u0010o\u001a\u00020pH\u0016J\u0010\u0010r\u001a\u00020\u00192\u0006\u0010o\u001a\u00020pH\u0016J\u0010\u0010s\u001a\u00020:2\u0006\u0010o\u001a\u00020pH\u0016J$\u0010t\u001a\u00020:2\b\u0010u\u001a\u0004\u0018\u00010\u00162\b\u0010v\u001a\u0004\u0018\u00010\u00162\u0006\u0010w\u001a\u00020\bH\u0016J\u0012\u0010x\u001a\u00020:2\b\u0010u\u001a\u0004\u0018\u00010\u0016H\u0016JN\u0010y\u001a\u00020:2\b\u0010u\u001a\u0004\u0018\u00010\u00162\b\u00108\u001a\u0004\u0018\u00010\u00162\b\u0010z\u001a\u0004\u0018\u00010\u00162\u0006\u0010{\u001a\u00020G2\u0006\u0010|\u001a\u00020G2\u0006\u0010}\u001a\u00020\b2\u0006\u0010~\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\bH\u0016JK\u0010\u0080\u0001\u001a\u00020:2\u0007\u0010\u0081\u0001\u001a\u00020\b2\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00162\u0007\u0010\u0083\u0001\u001a\u00020G2\u0011\u0010\u0084\u0001\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010g2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0003\u0010\u0087\u0001J2\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0007\u0010\u0089\u0001\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016H\u0016J1\u0010\u008a\u0001\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\t\u0010\u008b\u0001\u001a\u00020\u0012H\u0016J0\u0010\u008c\u0001\u001a\u00020\u00192\u0007\u0010\u008d\u0001\u001a\u00020\b2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010U\u001a\u00020\bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0092\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShizukuShellUserService;", "Lcom/wangzan101/mika/shell/IMikaShell$Stub;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "()V", "allowedUid", "", "delegate", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "createDisplay", "surface", "Landroid/view/Surface;", "width", "height", "dpi", "releaseDisplay", "", "displayId", "startApp", "packageName", "", "topTaskId", "moveTask", "", "taskId", "injectKey", "keyCode", "injectTap", "x", "y", "setAudioMuted", "muted", "restartApp", "getAudioMode", "setAudioMode", "mode", "displayOfTask", "packageOfTask", "setClipText", "text", "restoreClip", "startView", "action", "uri", "displayOfPackage", "savedClipText", "restoreClipText", "original", "ours", "identity", "", "releaseAll", "openDevtoolsSocket", "Landroid/os/ParcelFileDescriptor;", "name", "runSystemCommand", "Landroid/os/Bundle;", "command", "topActivity", "injectCtrlKey", "listUsers", "listPackages", "userId", "isSystemPackage", "startShare", "watchMainScreen", "windowMs", "mainArrivals", "sinceUptimeMs", "", "userOfTask", "injectStroke", "xs", "ys", "times", "", "startSystemAction", "intent", "Landroid/content/Intent;", "asMika", "Landroid/app/PendingIntent;", "runCommand", "setRestoreWish", "flags", "appCopyUsers", "startAppInUser", "cold", "displayOfPackageInUser", "wakeDevice", "dismissDeviceKeyguard", "enterDeviceCredential", "kind", "credential", "", "clear", "getAudioModeInUser", "setAudioMutedInUser", "setAudioModeInUser", "visibleOnMainScreen", "finishDisplay", "keep", "", AppAfterTask.CLOSE, "(I[Ljava/lang/String;[Ljava/lang/String;)Landroid/os/Bundle;", "revealDeviceCredential", "injectAsciiText", "revealDeviceCredentialTap", "probeCallAudio", "openCallAudio", "owner", "Landroid/os/IBinder;", "stopCallAudio", "flushCallAudio", "callAudioStats", "listFiles", "path", "afterName", "limit", "openFile", "searchFiles", "extension", "modifiedAfter", "modifiedBefore", "maxDepth", "maxEntries", "timeoutMs", "setDeviceFilePolicy", "protocol", "session", "revision", "roots", "recursive", "", "(ILjava/lang/String;J[Ljava/lang/String;[Z)Landroid/os/Bundle;", "startShareFile", "mime", "resizeDisplay", "destroy", "onTransact", "code", McpCategory.DATA, "Landroid/os/Parcel;", TaskService.KEY_REPLY, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShizukuShellUserService extends IMikaShell.Stub {

    @Deprecated
    public static final int DESTROY_AIDL_TRANSACTION = 16777115;

    @Deprecated
    public static final int DESTROY_RAW_TRANSACTION = 16777114;
    private final int allowedUid;
    private final ShellService delegate;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ShizukuShellUserService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Companion companion = Companion;
        companion.ensureMainLooper();
        int iResolveUid = companion.resolveUid(context);
        this.allowedUid = iResolveUid;
        ShellService shellService = new ShellService(iResolveUid, null, 2, null);
        shellService.recoverMuted();
        this.delegate = shellService;
    }

    public ShizukuShellUserService() {
        Companion companion = Companion;
        companion.ensureMainLooper();
        int iResolveUid = companion.resolveUid(null);
        this.allowedUid = iResolveUid;
        ShellService shellService = new ShellService(iResolveUid, null, 2, null);
        shellService.recoverMuted();
        this.delegate = shellService;
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int createDisplay(Surface surface, int width, int height, int dpi) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return this.delegate.createDisplay(surface, width, height, dpi);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void releaseDisplay(int displayId) {
        this.delegate.releaseDisplay(displayId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.startApp(displayId, packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int topTaskId(int displayId) {
        return this.delegate.topTaskId(displayId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean moveTask(int taskId, int displayId) {
        return this.delegate.moveTask(taskId, displayId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectKey(int displayId, int keyCode) {
        return this.delegate.injectKey(displayId, keyCode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectTap(int displayId, int x, int y) {
        return this.delegate.injectTap(displayId, x, y);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMuted(String packageName, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.setAudioMuted(packageName, muted);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int restartApp(int displayId, String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.restartApp(displayId, packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String getAudioMode(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.getAudioMode(packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMode(String packageName, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return this.delegate.setAudioMode(packageName, mode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfTask(int taskId) {
        return this.delegate.displayOfTask(taskId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String packageOfTask(int taskId) {
        return this.delegate.packageOfTask(taskId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int setClipText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.setClipText(text);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean restoreClip() {
        return this.delegate.restoreClip();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startView(int displayId, String action, String uri, String packageName) {
        return this.delegate.startView(displayId, action, uri, packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfPackage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.displayOfPackage(packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String savedClipText() {
        return this.delegate.savedClipText();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean restoreClipText(String original, String ours) {
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(ours, "ours");
        return this.delegate.restoreClipText(original, ours);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int[] identity() {
        return this.delegate.identity();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void releaseAll() {
        this.delegate.releaseAll();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public ParcelFileDescriptor openDevtoolsSocket(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.delegate.openDevtoolsSocket(name);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle runSystemCommand(int displayId, String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return this.delegate.runSystemCommand(displayId, command);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String topActivity(int displayId) {
        return this.delegate.topActivity(displayId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int injectCtrlKey(int displayId, int keyCode) {
        return this.delegate.injectCtrlKey(displayId, keyCode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String listUsers() {
        return this.delegate.listUsers();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String listPackages(int userId) {
        return this.delegate.listPackages(userId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean isSystemPackage(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.isSystemPackage(packageName);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startShare(int displayId, String packageName, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.startShare(displayId, packageName, text);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int watchMainScreen(int windowMs) {
        return this.delegate.watchMainScreen(windowMs);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle mainArrivals(long sinceUptimeMs) {
        return this.delegate.mainArrivals(sinceUptimeMs);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int userOfTask(int taskId) {
        return this.delegate.userOfTask(taskId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean injectStroke(int displayId, int[] xs, int[] ys, long[] times) {
        Intrinsics.checkNotNullParameter(xs, "xs");
        Intrinsics.checkNotNullParameter(ys, "ys");
        Intrinsics.checkNotNullParameter(times, "times");
        return this.delegate.injectStroke(displayId, xs, ys, times);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startSystemAction(int displayId, Intent intent, PendingIntent asMika) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.delegate.startSystemAction(displayId, intent, asMika);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle runCommand(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return this.delegate.runCommand(command);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void setRestoreWish(int flags) {
        this.delegate.setRestoreWish(flags);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle appCopyUsers() {
        return this.delegate.appCopyUsers();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startAppInUser(int displayId, String packageName, int userId, boolean cold) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.startAppInUser(displayId, packageName, userId, cold);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int displayOfPackageInUser(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.displayOfPackageInUser(packageName, userId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean wakeDevice() {
        return this.delegate.wakeDevice();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean dismissDeviceKeyguard() {
        return this.delegate.dismissDeviceKeyguard();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean enterDeviceCredential(int kind, byte[] credential, int clear) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        return this.delegate.enterDeviceCredential(kind, credential, clear);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public String getAudioModeInUser(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.getAudioModeInUser(packageName, userId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioMutedInUser(String packageName, int userId, boolean muted) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.setAudioMutedInUser(packageName, userId, muted);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean setAudioModeInUser(String packageName, int userId, String mode) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return this.delegate.setAudioModeInUser(packageName, userId, mode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean visibleOnMainScreen(String packageName, int userId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return this.delegate.visibleOnMainScreen(packageName, userId);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle finishDisplay(int displayId, String[] keep, String[] close) {
        return this.delegate.finishDisplay(displayId, keep, close);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean revealDeviceCredential() {
        return this.delegate.revealDeviceCredential();
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int injectAsciiText(int displayId, int taskId, String packageName, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.injectAsciiText(displayId, taskId, packageName, text);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean revealDeviceCredentialTap(int x, int y) {
        return this.delegate.revealDeviceCredentialTap(x, y);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle probeCallAudio(int mode) {
        return this.delegate.probeCallAudio(mode);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle openCallAudio(int mode, IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return this.delegate.openCallAudio(mode, owner);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void stopCallAudio(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.delegate.stopCallAudio(owner);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean flushCallAudio(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return this.delegate.flushCallAudio(owner);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle callAudioStats(IBinder owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return this.delegate.callAudioStats(owner);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle listFiles(String path, String afterName, int limit) {
        return this.delegate.listFiles(path, afterName, limit);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle openFile(String path) {
        return this.delegate.openFile(path);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle searchFiles(String path, String name, String extension, long modifiedAfter, long modifiedBefore, int maxDepth, int maxEntries, int timeoutMs) {
        return this.delegate.searchFiles(path, name, extension, modifiedAfter, modifiedBefore, maxDepth, maxEntries, timeoutMs);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public Bundle setDeviceFilePolicy(int protocol, String session, long revision, String[] roots, boolean[] recursive) {
        return this.delegate.setDeviceFilePolicy(protocol, session, revision, roots, recursive);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public int startShareFile(int displayId, String packageName, String uri, String mime, String text) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.delegate.startShareFile(displayId, packageName, uri, mime, text);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public boolean resizeDisplay(int displayId, Surface surface, int width, int height, int dpi) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        return this.delegate.resizeDisplay(displayId, surface, width, height, dpi);
    }

    @Override // com.wangzan101.mika.shell.IMikaShell
    public void destroy() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuShellUserService shizukuShellUserService = this;
            this.delegate.releaseAll();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    @Override // com.wangzan101.mika.shell.IMikaShell.Stub, android.os.Binder
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        Intrinsics.checkNotNullParameter(data, "data");
        switch (code) {
            case DESTROY_RAW_TRANSACTION /* 16777114 */:
            case 16777115:
                int callingUid = Binder.getCallingUid();
                if (callingUid != this.allowedUid && callingUid != Process.myUid() && callingUid != 2000 && callingUid != 0) {
                    throw new SecurityException("caller " + callingUid + " is not allowed");
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ShizukuShellUserService shizukuShellUserService = this;
                    this.delegate.releaseAll();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (reply != null) {
                    reply.writeNoException();
                }
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            default:
                return this.delegate.onTransact(code, data, reply, flags);
        }
    }

    /* JADX INFO: compiled from: ShizukuShellUserService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShizukuShellUserService$Companion;", "", "<init>", "()V", "DESTROY_RAW_TRANSACTION", "", "DESTROY_AIDL_TRANSACTION", "ensureMainLooper", "", "resolveUid", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void ensureMainLooper() {
            if (Looper.getMainLooper() == null) {
                Looper.prepareMainLooper();
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        public final int resolveUid(Context context) {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            Integer numValueOf;
            ApplicationInfo applicationInfo;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                if (context == null) {
                    numValueOf = null;
                } else {
                    Context context2 = Intrinsics.areEqual(context.getPackageName(), "com.wangzan101.mika") ? context : null;
                    if (context2 == null || (applicationInfo = context2.getApplicationInfo()) == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(applicationInfo.uid);
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(numValueOf);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Integer num = (Integer) objM9749constructorimpl;
            if (num != null && num.intValue() > 0 && num.intValue() != 2000 && num.intValue() != 1000) {
                return num.intValue();
            }
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(context != null ? context.getPackageManager() : null);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            PackageManager packageManager = (PackageManager) (Result.m9755isFailureimpl(objM9749constructorimpl2) ? null : objM9749constructorimpl2);
            if (packageManager == null) {
                packageManager = ShellContext.INSTANCE.create().getPackageManager();
            }
            return packageManager.getApplicationInfo("com.wangzan101.mika", 0).uid;
        }
    }
}
