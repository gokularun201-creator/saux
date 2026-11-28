package com.wangzan101.mika.cap.phone.shell;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ShellFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\nH\u0002J2\u0010\u0018\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\\\u0010\u001d\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010&\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010'\u001a\u00020\n2\n\u0010(\u001a\u00060)j\u0002`*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/ShellFiles;", "", "<init>", "()V", "MAX_PATH", "", "MAX_ENTRIES", "valid", "", "path", "", "result", "Landroid/os/Bundle;", NotificationCompat.CATEGORY_STATUS, "inside", "root", "allowedPath", "user", "checkedRoot", "actualFd", "fd", "Ljava/io/FileDescriptor;", "checkFd", "", "list", "afterName", "limit", "policy", "Lcom/wangzan101/mika/cap/phone/shell/DeviceFilePolicy;", "search", "name", "extension", "after", "", "before", "depth", "budget", "timeout", AbstractCircuitBreaker.PROPERTY_NAME, "error", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShellFiles {
    public static final int $stable = 0;
    public static final ShellFiles INSTANCE = new ShellFiles();
    private static final int MAX_ENTRIES = 128;
    private static final int MAX_PATH = 4096;

    private ShellFiles() {
    }

    private final boolean valid(String path) {
        if (path == null) {
            return false;
        }
        String str = path;
        return StringsKt.startsWith$default((CharSequence) str, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null) && path.length() <= 4096 && !StringsKt.contains$default((CharSequence) str, (char) 0, false, 2, (Object) null);
    }

    private final Bundle result(String status) {
        Bundle bundle = new Bundle();
        bundle.putString(NotificationCompat.CATEGORY_STATUS, status);
        return bundle;
    }

    private final boolean inside(String path, String root) {
        return Intrinsics.areEqual(path, root) || StringsKt.startsWith$default(path, new StringBuilder().append(root).append("/").toString(), false, 2, (Object) null);
    }

    private final boolean allowedPath(String path, int user) {
        return inside(path, "/sdcard") || inside(path, new StringBuilder("/storage/emulated/").append(user).toString());
    }

    private final String checkedRoot(String path, int user) throws IOException {
        if (!allowedPath(path, user)) {
            throw new SecurityException("outside shared storage");
        }
        String canonicalPath = new File("/storage/emulated/" + user).getCanonicalPath();
        String canonicalPath2 = new File(path).getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath2, "getCanonicalPath(...)");
        Intrinsics.checkNotNull(canonicalPath);
        if (inside(canonicalPath2, canonicalPath)) {
            return canonicalPath;
        }
        throw new SecurityException("outside shared storage");
    }

    private final String actualFd(FileDescriptor fd, String root) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(fd);
        try {
            String canonicalPath = new File("/proc/self/fd/" + parcelFileDescriptorDup.getFd()).getCanonicalPath();
            ShellFiles shellFiles = INSTANCE;
            Intrinsics.checkNotNull(canonicalPath);
            if (shellFiles.inside(canonicalPath, root)) {
                CloseableKt.closeFinally(parcelFileDescriptorDup, null);
                return canonicalPath;
            }
            throw new SecurityException("outside shared storage");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(parcelFileDescriptorDup, th);
                throw th2;
            }
        }
    }

    private final void checkFd(FileDescriptor fd, String root) throws IOException {
        actualFd(fd, root);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0248  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) r10, (char) 0, false, 2, (java.lang.Object) null) == false) goto L136;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle list(java.lang.String r21, java.lang.String r22, int r23, int r24, com.wangzan101.mika.cap.phone.shell.DeviceFilePolicy r25) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.shell.ShellFiles.list(java.lang.String, java.lang.String, int, int, com.wangzan101.mika.cap.phone.shell.DeviceFilePolicy):android.os.Bundle");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x04b8 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0561 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0598 */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1 A[Catch: all -> 0x019e, TRY_LEAVE, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:112:0x0200 A[Catch: all -> 0x019e, TRY_ENTER, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0209  */
    /* JADX WARN: Code duplicated, block: B:119:0x020e A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0234  */
    /* JADX WARN: Code duplicated, block: B:122:0x0235  */
    /* JADX WARN: Code duplicated, block: B:123:0x0237  */
    /* JADX WARN: Code duplicated, block: B:127:0x023f A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x024d  */
    /* JADX WARN: Code duplicated, block: B:130:0x024e  */
    /* JADX WARN: Code duplicated, block: B:133:0x025a A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0263 A[PHI: r18 r32 r33
  0x0263: PHI (r18v1 java.util.ArrayList<java.lang.String>) = (r18v3 java.util.ArrayList<java.lang.String>), (r18v4 java.util.ArrayList<java.lang.String>) binds: [B:134:0x0260, B:128:0x024b] A[DONT_GENERATE, DONT_INLINE]
  0x0263: PHI (r32v1 java.util.ArrayList) = (r32v4 java.util.ArrayList), (r32v5 java.util.ArrayList) binds: [B:134:0x0260, B:128:0x024b] A[DONT_GENERATE, DONT_INLINE]
  0x0263: PHI (r33v1 java.util.ArrayList) = (r33v3 java.util.ArrayList), (r33v4 java.util.ArrayList) binds: [B:134:0x0260, B:128:0x024b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0268 A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x026e A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0277  */
    /* JADX WARN: Code duplicated, block: B:147:0x027a A[Catch: all -> 0x019e, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x027f A[Catch: all -> 0x019e, TRY_LEAVE, TryCatch #38 {all -> 0x019e, blocks: (B:98:0x01d3, B:104:0x01e1, B:112:0x0200, B:119:0x020e, B:127:0x023f, B:133:0x025a, B:139:0x0268, B:141:0x026e, B:147:0x027a, B:149:0x027f, B:166:0x02a2, B:168:0x02ad, B:170:0x02b8, B:182:0x02e9, B:183:0x02f0, B:184:0x02f1, B:188:0x02fb, B:190:0x0306, B:192:0x030e, B:194:0x0313, B:200:0x033b, B:205:0x0349, B:207:0x0352, B:173:0x02bf, B:175:0x02ca), top: B:460:0x01d3 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0288  */
    /* JADX WARN: Code duplicated, block: B:155:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0297  */
    /* JADX WARN: Code duplicated, block: B:162:0x029a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x02a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:214:0x0388  */
    /* JADX WARN: Code duplicated, block: B:216:0x038e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:217:0x0390  */
    /* JADX WARN: Code duplicated, block: B:218:0x0393  */
    /* JADX WARN: Code duplicated, block: B:225:0x03cc A[Catch: all -> 0x0428, TRY_LEAVE, TryCatch #7 {all -> 0x0428, blocks: (B:223:0x03b8, B:225:0x03cc), top: B:401:0x03b8 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:238:0x0401  */
    /* JADX WARN: Code duplicated, block: B:258:0x043f A[PHI: r2 r5 r8 r9
  0x043f: PHI (r2v27 java.util.ArrayList) = (r2v29 java.util.ArrayList), (r2v31 java.util.ArrayList) binds: [B:213:0x0386, B:211:0x0370] A[DONT_GENERATE, DONT_INLINE]
  0x043f: PHI (r5v22 java.util.ArrayList<java.lang.String>) = (r5v24 java.util.ArrayList<java.lang.String>), (r5v25 java.util.ArrayList<java.lang.String>) binds: [B:213:0x0386, B:211:0x0370] A[DONT_GENERATE, DONT_INLINE]
  0x043f: PHI (r8v26 java.util.ArrayList) = (r8v28 java.util.ArrayList), (r8v30 java.util.ArrayList) binds: [B:213:0x0386, B:211:0x0370] A[DONT_GENERATE, DONT_INLINE]
  0x043f: PHI (r9v25 java.util.ArrayList) = (r9v27 java.util.ArrayList), (r9v29 java.util.ArrayList) binds: [B:213:0x0386, B:211:0x0370] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:443:0x063a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x03a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x041a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle search(java.lang.String r35, java.lang.String r36, java.lang.String r37, long r38, long r40, int r42, int r43, int r44, int r45, com.wangzan101.mika.cap.phone.shell.DeviceFilePolicy r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.shell.ShellFiles.search(java.lang.String, java.lang.String, java.lang.String, long, long, int, int, int, int, com.wangzan101.mika.cap.phone.shell.DeviceFilePolicy):android.os.Bundle");
    }

    public final Bundle open(String path, int user, DeviceFilePolicy policy) {
        Intrinsics.checkNotNullParameter(policy, "policy");
        if (!valid(path)) {
            return result("invalid");
        }
        try {
            Intrinsics.checkNotNull(path);
            String strCheckedRoot = checkedRoot(path, user);
            String canonicalPath = new File(path).getCanonicalPath();
            Intrinsics.checkNotNull(canonicalPath);
            if (!policy.allowsFile(canonicalPath) && !policy.allowsDirectory(canonicalPath)) {
                return result("denied");
            }
            if (!OsConstants.S_ISREG(Os.stat(path).st_mode)) {
                return result("not_file");
            }
            FileDescriptor fileDescriptorOpen = Os.open(path, OsConstants.O_RDONLY | OsConstants.O_NONBLOCK | OsConstants.O_CLOEXEC, 0);
            try {
                Intrinsics.checkNotNull(fileDescriptorOpen);
                if (!policy.allowsFile(actualFd(fileDescriptorOpen, strCheckedRoot))) {
                    return result("denied");
                }
                if (!OsConstants.S_ISREG(Os.fstat(fileDescriptorOpen).st_mode)) {
                    return result("not_file");
                }
                Bundle bundleResult = result("ok");
                bundleResult.putParcelable("fd", ParcelFileDescriptor.dup(fileDescriptorOpen));
                return bundleResult;
            } finally {
                Os.close(fileDescriptorOpen);
            }
        } catch (Exception e) {
            return result(error(e));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
    
        if (r4 == android.system.OsConstants.ENOTDIR) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String error(java.lang.Exception r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof java.nio.file.DirectoryIteratorException
            if (r0 == 0) goto L15
            r0 = r5
            java.nio.file.DirectoryIteratorException r0 = (java.nio.file.DirectoryIteratorException) r0
            java.io.IOException r0 = r0.getCause()
            if (r0 == 0) goto L10
            r5 = r0
            java.lang.Exception r5 = (java.lang.Exception) r5
        L10:
            java.lang.String r4 = r4.error(r5)
            goto L52
        L15:
            boolean r4 = r5 instanceof java.nio.file.NoSuchFileException
            java.lang.String r0 = "not_found"
            if (r4 == 0) goto L1d
        L1b:
            r4 = r0
            goto L52
        L1d:
            boolean r4 = r5 instanceof java.nio.file.AccessDeniedException
            java.lang.String r1 = "denied"
            if (r4 != 0) goto L51
            boolean r4 = r5 instanceof java.lang.SecurityException
            if (r4 == 0) goto L28
            goto L51
        L28:
            boolean r4 = r5 instanceof java.nio.file.NotDirectoryException
            java.lang.String r2 = "not_directory"
            if (r4 == 0) goto L30
        L2e:
            r4 = r2
            goto L52
        L30:
            boolean r4 = r5 instanceof android.system.ErrnoException
            java.lang.String r3 = "io_error"
            if (r4 == 0) goto L4d
            android.system.ErrnoException r5 = (android.system.ErrnoException) r5
            int r4 = r5.errno
            int r5 = android.system.OsConstants.ENOENT
            if (r4 != r5) goto L3f
            goto L1b
        L3f:
            int r5 = android.system.OsConstants.EACCES
            if (r4 == r5) goto L51
            int r5 = android.system.OsConstants.EPERM
            if (r4 != r5) goto L48
            goto L51
        L48:
            int r5 = android.system.OsConstants.ENOTDIR
            if (r4 != r5) goto L4f
            goto L2e
        L4d:
            boolean r4 = r5 instanceof java.io.IOException
        L4f:
            r4 = r3
            goto L52
        L51:
            r4 = r1
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.shell.ShellFiles.error(java.lang.Exception):java.lang.String");
    }
}
