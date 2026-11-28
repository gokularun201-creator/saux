package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.sandbox.ShareRules;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: UploadStaging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0012J \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/cap/web/UploadStaging;", "", "root", "Ljava/io/File;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "maxFileBytes", "", "maxTotalBytes", "<init>", "(Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;JJ)V", "stage", "Lcom/wangzan101/mika/cap/web/UploadStaging$Result;", "workspaceDir", "paths", "", "", "delete", "", "staged", "Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "clear", "refuse", "dir", "error", "path", "codeOf", "e", "Lcom/wangzan101/mika/core/workspace/SandboxError;", "Staged", "Result", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UploadStaging {
    public static final String DIR = "webupload";
    public static final String FILE_TOO_LARGE = "file_too_large";
    private final WorkspaceFileGate gate;
    private final long maxFileBytes;
    private final long maxTotalBytes;
    private final File root;
    public static final int $stable = 8;

    public UploadStaging(File root, WorkspaceFileGate gate, long j, long j2) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(gate, "gate");
        this.root = root;
        this.gate = gate;
        this.maxFileBytes = j;
        this.maxTotalBytes = j2;
    }

    public /* synthetic */ UploadStaging(File file, WorkspaceFileGate workspaceFileGate, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, workspaceFileGate, (i & 4) != 0 ? ShareRules.MAX_BYTES : j, (i & 8) != 0 ? 209715200L : j2);
    }

    /* JADX INFO: compiled from: UploadStaging.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "", "dir", "Ljava/io/File;", "files", "", "<init>", "(Ljava/io/File;Ljava/util/List;)V", "getDir", "()Ljava/io/File;", "getFiles", "()Ljava/util/List;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Staged {
        public static final int $stable = 8;
        private final File dir;
        private final List<File> files;

        /* JADX WARN: Multi-variable type inference failed */
        public Staged(File dir, List<? extends File> files) {
            Intrinsics.checkNotNullParameter(dir, "dir");
            Intrinsics.checkNotNullParameter(files, "files");
            this.dir = dir;
            this.files = files;
        }

        public final File getDir() {
            return this.dir;
        }

        public final List<File> getFiles() {
            return this.files;
        }
    }

    /* JADX INFO: compiled from: UploadStaging.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/UploadStaging$Result;", "", "Ok", "Refused", "Lcom/wangzan101/mika/cap/web/UploadStaging$Result$Ok;", "Lcom/wangzan101/mika/cap/web/UploadStaging$Result$Refused;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Result {

        /* JADX INFO: compiled from: UploadStaging.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/web/UploadStaging$Result$Ok;", "Lcom/wangzan101/mika/cap/web/UploadStaging$Result;", "staged", "Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "<init>", "(Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;)V", "getStaged", "()Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Result {
            public static final int $stable = 8;
            private final Staged staged;

            public Ok(Staged staged) {
                Intrinsics.checkNotNullParameter(staged, "staged");
                this.staged = staged;
            }

            public final Staged getStaged() {
                return this.staged;
            }
        }

        /* JADX INFO: compiled from: UploadStaging.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/web/UploadStaging$Result$Refused;", "Lcom/wangzan101/mika/cap/web/UploadStaging$Result;", "error", "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getPath", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Refused implements Result {
            public static final int $stable = 0;
            private final String error;
            private final String path;

            public Refused(String error, String path) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(path, "path");
                this.error = error;
                this.path = path;
            }

            public final String getError() {
                return this.error;
            }

            public final String getPath() {
                return this.path;
            }
        }
    }

    public final Result stage(File workspaceDir, List<String> paths) throws Exception {
        String strRemovePrefix;
        String str;
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        Intrinsics.checkNotNullParameter(paths, "paths");
        File file = new File(this.root, UUID.randomUUID().toString());
        ArrayList arrayList = new ArrayList();
        try {
            char c = 0;
            long j = 0;
            int i = 0;
            for (String str2 : paths) {
                int i2 = i + 1;
                String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, str2, null, 2, null);
                if (strNormalize$default != null) {
                    if (!SandboxPaths.INSTANCE.isWritable(strNormalize$default)) {
                        strNormalize$default = null;
                    }
                    if (strNormalize$default != null && (strRemovePrefix = StringsKt.removePrefix(strNormalize$default, (CharSequence) SandboxPaths.WORKSPACE)) != null) {
                        char[] cArr = new char[1];
                        cArr[c] = IOUtils.DIR_SEPARATOR_UNIX;
                        String strTrimStart = StringsKt.trimStart(strRemovePrefix, cArr);
                        if (strTrimStart != null) {
                            String str3 = strTrimStart.length() > 0 ? strTrimStart : null;
                            if (str3 != null) {
                                try {
                                    try {
                                        GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.gate, workspaceDir, str3, null, 4, null);
                                        GatedFile gatedFile = gatedFileOpenRead$default;
                                        try {
                                            if (gatedFileOpenRead$default.getSize() <= this.maxFileBytes) {
                                                long j2 = j;
                                                if (gatedFileOpenRead$default.getSize() + j <= this.maxTotalBytes) {
                                                    File file2 = new File(file, String.valueOf(i));
                                                    file2.mkdirs();
                                                    File file3 = new File(file2, gatedFileOpenRead$default.getName());
                                                    Ref.LongRef longRef = new Ref.LongRef();
                                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                    try {
                                                        FileOutputStream fileOutputStream2 = fileOutputStream;
                                                        InputStream inputStreamInput = gatedFileOpenRead$default.input();
                                                        byte[] bArr = new byte[65536];
                                                        while (true) {
                                                            int i3 = inputStreamInput.read(bArr);
                                                            if (i3 >= 0) {
                                                                int i4 = i2;
                                                                File file4 = file3;
                                                                longRef.element += (long) i3;
                                                                if (longRef.element <= this.maxFileBytes && j2 + longRef.element <= this.maxTotalBytes) {
                                                                    fileOutputStream2.write(bArr, 0, i3);
                                                                    i2 = i4;
                                                                    file3 = file4;
                                                                }
                                                                Result resultRefuse = refuse(file, FILE_TOO_LARGE, str2);
                                                                CloseableKt.closeFinally(fileOutputStream, null);
                                                                CloseableKt.closeFinally(gatedFile, null);
                                                                return resultRefuse;
                                                            }
                                                            try {
                                                                throw th;
                                                            } catch (Throwable th) {
                                                                CloseableKt.closeFinally(gatedFile, th);
                                                                throw th;
                                                            }
                                                        }
                                                        File file5 = file3;
                                                        int i5 = i2;
                                                        Unit unit = Unit.INSTANCE;
                                                        CloseableKt.closeFinally(fileOutputStream, null);
                                                        j = j2 + longRef.element;
                                                        arrayList.add(file5);
                                                        Unit unit2 = Unit.INSTANCE;
                                                        CloseableKt.closeFinally(gatedFile, null);
                                                        c = 0;
                                                        i = i5;
                                                    } catch (Throwable th2) {
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th3) {
                                                            CloseableKt.closeFinally(fileOutputStream, th2);
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                FilesKt.deleteRecursively(file);
                                                throw e;
                                            }
                                            Result resultRefuse2 = refuse(file, FILE_TOO_LARGE, str2);
                                            CloseableKt.closeFinally(gatedFile, null);
                                            return resultRefuse2;
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    } catch (SandboxError e) {
                                        e = e;
                                        str = str2;
                                        return refuse(file, codeOf(e), str);
                                    }
                                } catch (SandboxError e2) {
                                    e = e2;
                                    str = str2;
                                }
                            }
                        }
                    }
                }
                return refuse(file, WorkspaceFileGate.OUTSIDE, str2);
            }
            return new Result.Ok(new Staged(file, arrayList));
        } catch (Exception e3) {
            FilesKt.deleteRecursively(file);
            throw e3;
        }
    }

    public final void delete(Staged staged) {
        Intrinsics.checkNotNullParameter(staged, "staged");
        FilesKt.deleteRecursively(staged.getDir());
    }

    public final void clear() {
        FilesKt.deleteRecursively(this.root);
    }

    private final Result refuse(File dir, String error, String path) {
        FilesKt.deleteRecursively(dir);
        return new Result.Refused(error, path);
    }

    private final String codeOf(SandboxError e) {
        String code = e.getCode();
        if (Intrinsics.areEqual(code, WorkspaceFileGate.OUTSIDE)) {
            return WorkspaceFileGate.OUTSIDE;
        }
        if (Intrinsics.areEqual(code, WorkspaceFileGate.LINKED_FILE)) {
            return WorkspaceFileGate.LINKED_FILE;
        }
        return WorkspaceFileGate.FILE_NOT_FOUND;
    }
}
