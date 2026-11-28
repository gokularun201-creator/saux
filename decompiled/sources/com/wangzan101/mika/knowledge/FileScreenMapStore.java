package com.wangzan101.mika.knowledge;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.map.ScreenGraph;
import com.wangzan101.mika.core.screen.map.ScreenGraphCodec;
import com.wangzan101.mika.core.screen.map.ScreenMapStore;
import java.io.File;
import java.io.FileFilter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: FileScreenMapStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0016J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/knowledge/FileScreenMapStore;", "Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "root", "load", "Lcom/wangzan101/mika/core/screen/map/ScreenGraph;", KnowledgeIndex.APP, "", "save", "", "graph", "apps", "", "fileOf", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileScreenMapStore implements ScreenMapStore {
    private final File root;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex UNSAFE = new Regex("[^A-Za-z0-9._-]");

    public FileScreenMapStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.root = new File(dir, "knowledge/apps");
    }

    @Override // com.wangzan101.mika.core.screen.map.ScreenMapStore
    public synchronized ScreenGraph load(String app) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(app, "app");
        File fileFileOf = fileOf(app);
        Object obj = null;
        if (!fileFileOf.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileScreenMapStore fileScreenMapStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(ScreenGraphCodec.INSTANCE.decode(FilesKt.readText$default(fileFileOf, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (ScreenGraph) obj;
    }

    @Override // com.wangzan101.mika.core.screen.map.ScreenMapStore
    public synchronized void save(String app, ScreenGraph graph) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(graph, "graph");
        File fileFileOf = fileOf(app);
        File parentFile = fileFileOf.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File file = new File(fileFileOf.getParentFile(), fileFileOf.getName() + ".tmp");
        FilesKt.writeText$default(file, ScreenGraphCodec.INSTANCE.encode(graph), null, 2, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            FileScreenMapStore fileScreenMapStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Files.move(file.toPath(), fileFileOf.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            file.delete();
        }
    }

    @Override // com.wangzan101.mika.core.screen.map.ScreenMapStore
    public synchronized List<String> apps() {
        ArrayList arrayListEmptyList;
        File[] fileArrListFiles = this.root.listFiles(new FileFilter() { // from class: com.wangzan101.mika.knowledge.FileScreenMapStore$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file : fileArrListFiles) {
                arrayList.add(file.getName());
            }
            arrayListEmptyList = arrayList;
        }
        return arrayListEmptyList;
    }

    private final File fileOf(String app) {
        return new File(this.root, INSTANCE.safe(app) + "/screens.json");
    }

    /* JADX INFO: compiled from: FileScreenMapStore.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/knowledge/FileScreenMapStore$Companion;", "", "<init>", "()V", "UNSAFE", "Lkotlin/text/Regex;", "safe", "", "s", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String safe(String s) {
            String strReplace = FileScreenMapStore.UNSAFE.replace(s, "_");
            if (strReplace.length() == 0) {
                strReplace = "_";
            }
            String str = strReplace;
            return (Intrinsics.areEqual(str, ".") || Intrinsics.areEqual(str, "..")) ? "_" : str;
        }
    }
}
