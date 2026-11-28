package com.wangzan101.mika.cap.web;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: WebFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002&'B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0018H\u0002J\u0006\u0010%\u001a\u00020 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/cap/web/WebFiles;", "", "context", "Landroid/content/Context;", "workspaceDir", "Ljava/io/File;", "downloads", "Lcom/wangzan101/mika/cap/web/WebDownloads;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "keepMs", "", "<init>", "(Landroid/content/Context;Ljava/io/File;Lcom/wangzan101/mika/cap/web/WebDownloads;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lkotlinx/coroutines/CoroutineScope;J)V", "getWorkspaceDir", "()Ljava/io/File;", "getDownloads", "()Lcom/wangzan101/mika/cap/web/WebDownloads;", "staging", "Lcom/wangzan101/mika/cap/web/UploadStaging;", "live", "", "Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "Lkotlinx/coroutines/Job;", "prepareUpload", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload;", "paths", "", "", "release", "", "staged", "consumed", "", "drop", AppAfterTask.CLOSE, "Upload", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebFiles {
    private final Context context;
    private final WebDownloads downloads;
    private final long keepMs;
    private final Map<UploadStaging.Staged, Job> live;
    private final CoroutineScope scope;
    private final UploadStaging staging;
    private final File workspaceDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public WebFiles(Context context, File workspaceDir, WebDownloads downloads, WorkspaceFileGate gate, CoroutineScope scope, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        Intrinsics.checkNotNullParameter(downloads, "downloads");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.workspaceDir = workspaceDir;
        this.downloads = downloads;
        this.scope = scope;
        this.keepMs = j;
        this.staging = new UploadStaging(new File(context.getCacheDir(), UploadStaging.DIR), gate, 0L, 0L, 12, null);
        this.live = new LinkedHashMap();
    }

    public /* synthetic */ WebFiles(Context context, File file, WebDownloads webDownloads, WorkspaceFileGate workspaceFileGate, CoroutineScope coroutineScope, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, file, webDownloads, workspaceFileGate, coroutineScope, (i & 32) != 0 ? 600000L : j);
    }

    public final File getWorkspaceDir() {
        return this.workspaceDir;
    }

    public final WebDownloads getDownloads() {
        return this.downloads;
    }

    /* JADX INFO: compiled from: WebFiles.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebFiles$Upload;", "", "Ok", "Refused", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload$Ok;", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload$Refused;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Upload {

        /* JADX INFO: compiled from: WebFiles.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebFiles$Upload$Ok;", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload;", "uris", "", "Landroid/net/Uri;", "names", "", "staged", "Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;)V", "getUris", "()Ljava/util/List;", "getNames", "getStaged", "()Lcom/wangzan101/mika/cap/web/UploadStaging$Staged;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Upload {
            public static final int $stable = 8;
            private final List<String> names;
            private final UploadStaging.Staged staged;
            private final List<Uri> uris;

            /* JADX WARN: Multi-variable type inference failed */
            public Ok(List<? extends Uri> uris, List<String> names, UploadStaging.Staged staged) {
                Intrinsics.checkNotNullParameter(uris, "uris");
                Intrinsics.checkNotNullParameter(names, "names");
                Intrinsics.checkNotNullParameter(staged, "staged");
                this.uris = uris;
                this.names = names;
                this.staged = staged;
            }

            public final List<String> getNames() {
                return this.names;
            }

            public final UploadStaging.Staged getStaged() {
                return this.staged;
            }

            public final List<Uri> getUris() {
                return this.uris;
            }
        }

        /* JADX INFO: compiled from: WebFiles.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebFiles$Upload$Refused;", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload;", "error", "", "path", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getPath", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Refused implements Upload {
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

    public final Upload prepareUpload(List<String> paths) throws Exception {
        Intrinsics.checkNotNullParameter(paths, "paths");
        UploadStaging.Result resultStage = this.staging.stage(this.workspaceDir, paths);
        if (resultStage instanceof UploadStaging.Result.Refused) {
            UploadStaging.Result.Refused refused = (UploadStaging.Result.Refused) resultStage;
            return new Upload.Refused(refused.getError(), refused.getPath());
        }
        if (!(resultStage instanceof UploadStaging.Result.Ok)) {
            throw new NoWhenBranchMatchedException();
        }
        UploadStaging.Staged staged = ((UploadStaging.Result.Ok) resultStage).getStaged();
        try {
            List<File> files = staged.getFiles();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
            for (File file : files) {
                Context context = this.context;
                arrayList.add(FileProvider.getUriForFile(context, context.getPackageName() + ".webfiles", file));
            }
            ArrayList arrayList2 = arrayList;
            synchronized (this.live) {
                this.live.put(staged, null);
                Unit unit = Unit.INSTANCE;
            }
            List<File> files2 = staged.getFiles();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(files2, 10));
            Iterator<T> it = files2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((File) it.next()).getName());
            }
            return new Upload.Ok(arrayList2, arrayList3, staged);
        } catch (IllegalArgumentException unused) {
            this.staging.delete(staged);
            return new Upload.Refused(WorkspaceFileGate.FILE_NOT_FOUND, (String) CollectionsKt.first((List) paths));
        }
    }

    public final void release(UploadStaging.Staged staged, boolean consumed) {
        Intrinsics.checkNotNullParameter(staged, "staged");
        if (consumed) {
            Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new WebFiles$release$job$1(this, staged, null), 3, null);
            synchronized (this.live) {
                if (this.live.containsKey(staged)) {
                    this.live.put(staged, jobLaunch$default);
                } else {
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                }
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        drop(staged);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drop(UploadStaging.Staged staged) {
        Job jobRemove;
        synchronized (this.live) {
            jobRemove = this.live.remove(staged);
        }
        if (jobRemove != null) {
            Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
        }
        this.staging.delete(staged);
    }

    public final void close() {
        List list;
        synchronized (this.live) {
            list = CollectionsKt.toList(this.live.keySet());
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            drop((UploadStaging.Staged) it.next());
        }
    }

    /* JADX INFO: compiled from: WebFiles.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/cap/web/WebFiles$Companion;", "", "<init>", "()V", "clearStale", "", "context", "Landroid/content/Context;", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void clearStale(Context context, WorkspaceFileGate gate) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(gate, "gate");
            new UploadStaging(new File(context.getCacheDir(), UploadStaging.DIR), gate, 0L, 0L, 12, null).clear();
        }
    }
}
