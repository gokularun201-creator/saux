package com.wangzan101.mika.knowledge;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraft;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeTrial;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.knowledge.LearnedNote;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AppKnowledgeFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fH\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u001e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\rH\u0002J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/knowledge/AppKnowledgeFiles;", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraftStore;", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "root", "archive", "journal", "idPattern", "Lkotlin/text/Regex;", McpCategory.ALL, "", "Lcom/wangzan101/mika/core/learn/knowledge/AppKnowledgeDraft;", "putPending", "", "draft", "approve", "id", "", "reject", "recordTrial", "appName", "good", "notes", "", "Lcom/wangzan101/mika/core/learn/knowledge/LearnedNote;", "stale", "rows", "archiveStale", "", "save", "row", "atomic", "file", "content", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppKnowledgeFiles implements AppKnowledgeDraftStore {
    public static final int $stable = 8;
    private final File archive;
    private final Regex idPattern;
    private final File journal;
    private final File root;

    public AppKnowledgeFiles(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File file = new File(dir, "knowledge/app-drafts");
        this.root = file;
        this.archive = new File(file, "archive");
        this.journal = new File(file, "changes.jsonl");
        this.idPattern = new Regex("[A-Za-z0-9_-]+");
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public AppKnowledgeDraft inUse(String str) {
        return AppKnowledgeDraftStore.DefaultImpls.inUse(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean all$lambda$0(AppKnowledgeFiles appKnowledgeFiles, File file) {
        if (file.isDirectory() && !Intrinsics.areEqual(file.getName(), "archive")) {
            Regex regex = appKnowledgeFiles.idPattern;
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (regex.matches(name)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized List<AppKnowledgeDraft> all() {
        ArrayList arrayList;
        Object objM9749constructorimpl;
        File[] fileArrListFiles = this.root.listFiles(new FileFilter() { // from class: com.wangzan101.mika.knowledge.AppKnowledgeFiles$$ExternalSyntheticLambda0
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return AppKnowledgeFiles.all$lambda$0(this.f$0, file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            Object obj = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                AppKnowledgeFiles appKnowledgeFiles = this;
                AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) Json.INSTANCE.decodeFromString(AppKnowledgeDraft.INSTANCE.serializer(), FilesKt.readText$default(new File(file, PersonalSkillFiles.META), null, 1, null));
                objM9749constructorimpl = Result.m9749constructorimpl(appKnowledgeDraft.copy((1887 & 1) != 0 ? appKnowledgeDraft.id : null, (1887 & 2) != 0 ? appKnowledgeDraft.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft.markdown : FilesKt.readText$default(new File(file, "APP.md"), null, 1, null), (1887 & 16) != 0 ? appKnowledgeDraft.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft.stage : null, (1887 & 64) != 0 ? appKnowledgeDraft.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft.display : null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                obj = objM9749constructorimpl;
            }
            AppKnowledgeDraft appKnowledgeDraft2 = (AppKnowledgeDraft) obj;
            if (appKnowledgeDraft2 != null) {
                arrayList.add(appKnowledgeDraft2);
            }
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized boolean putPending(AppKnowledgeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        List<AppKnowledgeDraft> listAll = all();
        if (this.idPattern.matches(draft.getId()) && this.idPattern.matches(draft.getAppName()) && draft.getStage() == AppKnowledgeStage.Draft) {
            List<AppKnowledgeDraft> list = listAll;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (AppKnowledgeDraft appKnowledgeDraft : list) {
                    if (!Intrinsics.areEqual(appKnowledgeDraft.getAppName(), draft.getAppName()) || appKnowledgeDraft.getStage() != AppKnowledgeStage.Draft) {
                    }
                }
            }
            if (!stale(draft, listAll)) {
                save(draft);
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized boolean approve(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        List<AppKnowledgeDraft> listAll = all();
        Iterator<T> it = listAll.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) next;
            if (Intrinsics.areEqual(appKnowledgeDraft.getId(), id) && appKnowledgeDraft.getStage() == AppKnowledgeStage.Draft) {
                break;
            }
        }
        AppKnowledgeDraft appKnowledgeDraft2 = (AppKnowledgeDraft) next;
        if (appKnowledgeDraft2 == null) {
            return false;
        }
        if (stale(appKnowledgeDraft2, listAll)) {
            save(appKnowledgeDraft2.copy((1887 & 1) != 0 ? appKnowledgeDraft2.id : null, (1887 & 2) != 0 ? appKnowledgeDraft2.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft2.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft2.markdown : null, (1887 & 16) != 0 ? appKnowledgeDraft2.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft2.stage : AppKnowledgeStage.Archived, (1887 & 64) != 0 ? appKnowledgeDraft2.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft2.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft2.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft2.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft2.display : null));
            return false;
        }
        save(appKnowledgeDraft2.copy((1887 & 1) != 0 ? appKnowledgeDraft2.id : null, (1887 & 2) != 0 ? appKnowledgeDraft2.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft2.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft2.markdown : null, (1887 & 16) != 0 ? appKnowledgeDraft2.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft2.stage : AppKnowledgeStage.Trial, (1887 & 64) != 0 ? appKnowledgeDraft2.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft2.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft2.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft2.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft2.display : null));
        archiveStale(appKnowledgeDraft2.getAppName());
        return true;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized boolean reject(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = all().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) next;
            if (Intrinsics.areEqual(appKnowledgeDraft.getId(), id) && appKnowledgeDraft.getStage() != AppKnowledgeStage.Archived) {
                break;
            }
        }
        AppKnowledgeDraft appKnowledgeDraft2 = (AppKnowledgeDraft) next;
        if (appKnowledgeDraft2 == null) {
            return false;
        }
        save(appKnowledgeDraft2.copy((1887 & 1) != 0 ? appKnowledgeDraft2.id : null, (1887 & 2) != 0 ? appKnowledgeDraft2.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft2.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft2.markdown : null, (1887 & 16) != 0 ? appKnowledgeDraft2.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft2.stage : AppKnowledgeStage.Archived, (1887 & 64) != 0 ? appKnowledgeDraft2.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft2.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft2.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft2.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft2.display : null));
        archiveStale(appKnowledgeDraft2.getAppName());
        return true;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized AppKnowledgeDraft recordTrial(String appName, boolean good) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        List<AppKnowledgeDraft> listAll = all();
        AppKnowledgeDraft appKnowledgeDraftInUse = AppKnowledgeTrial.INSTANCE.inUse(listAll, appName);
        if (appKnowledgeDraftInUse != null) {
            if (appKnowledgeDraftInUse.getStage() != AppKnowledgeStage.Trial) {
                appKnowledgeDraftInUse = null;
            }
            if (appKnowledgeDraftInUse != null) {
                AppKnowledgeDraft next = AppKnowledgeTrial.INSTANCE.next(appKnowledgeDraftInUse, good);
                if (next.getStage() == AppKnowledgeStage.Verified) {
                    ArrayList<AppKnowledgeDraft> arrayList = new ArrayList();
                    for (Object obj : listAll) {
                        AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) obj;
                        if (Intrinsics.areEqual(appKnowledgeDraft.getAppName(), appName) && !Intrinsics.areEqual(appKnowledgeDraft.getId(), appKnowledgeDraftInUse.getId()) && (appKnowledgeDraft.getStage() == AppKnowledgeStage.Trial || appKnowledgeDraft.getStage() == AppKnowledgeStage.Verified)) {
                            arrayList.add(obj);
                        }
                    }
                    for (AppKnowledgeDraft appKnowledgeDraft2 : arrayList) {
                        save(appKnowledgeDraft2.copy((1887 & 1) != 0 ? appKnowledgeDraft2.id : null, (1887 & 2) != 0 ? appKnowledgeDraft2.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft2.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft2.markdown : null, (1887 & 16) != 0 ? appKnowledgeDraft2.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft2.stage : AppKnowledgeStage.Archived, (1887 & 64) != 0 ? appKnowledgeDraft2.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft2.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft2.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft2.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft2.display : null));
                    }
                }
                save(next);
                archiveStale(appName);
                return next;
            }
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDraftStore
    public synchronized Map<String, LearnedNote> notes() {
        LinkedHashMap linkedHashMap;
        List<AppKnowledgeDraft> listAll = all();
        List<AppKnowledgeDraft> list = listAll;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppKnowledgeDraft) it.next()).getAppName());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listDistinct.iterator();
        while (it2.hasNext()) {
            AppKnowledgeDraft appKnowledgeDraftInUse = AppKnowledgeTrial.INSTANCE.inUse(listAll, (String) it2.next());
            if (appKnowledgeDraftInUse != null) {
                arrayList2.add(appKnowledgeDraftInUse);
            }
        }
        ArrayList<AppKnowledgeDraft> arrayList3 = arrayList2;
        linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        for (AppKnowledgeDraft appKnowledgeDraft : arrayList3) {
            Pair pair = TuplesKt.to(appKnowledgeDraft.getAppName(), new LearnedNote(StringsKt.trim((CharSequence) FrontMatter.INSTANCE.parse(appKnowledgeDraft.getMarkdown()).getSecond()).toString(), appKnowledgeDraft.getStage() == AppKnowledgeStage.Trial));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final boolean stale(AppKnowledgeDraft draft, List<AppKnowledgeDraft> rows) {
        String revises = draft.getRevises();
        AppKnowledgeDraft appKnowledgeDraftInUse = AppKnowledgeTrial.INSTANCE.inUse(rows, draft.getAppName());
        return !Intrinsics.areEqual(revises, appKnowledgeDraftInUse != null ? appKnowledgeDraftInUse.getId() : null);
    }

    private final void archiveStale(String appName) throws IOException {
        List<AppKnowledgeDraft> listAll = all();
        ArrayList<AppKnowledgeDraft> arrayList = new ArrayList();
        for (Object obj : listAll) {
            AppKnowledgeDraft appKnowledgeDraft = (AppKnowledgeDraft) obj;
            if (Intrinsics.areEqual(appKnowledgeDraft.getAppName(), appName) && appKnowledgeDraft.getStage() == AppKnowledgeStage.Draft && stale(appKnowledgeDraft, listAll)) {
                arrayList.add(obj);
            }
        }
        for (AppKnowledgeDraft appKnowledgeDraft2 : arrayList) {
            save(appKnowledgeDraft2.copy((1887 & 1) != 0 ? appKnowledgeDraft2.id : null, (1887 & 2) != 0 ? appKnowledgeDraft2.appName : null, (1887 & 4) != 0 ? appKnowledgeDraft2.packageName : null, (1887 & 8) != 0 ? appKnowledgeDraft2.markdown : null, (1887 & 16) != 0 ? appKnowledgeDraft2.sourceRun : null, (1887 & 32) != 0 ? appKnowledgeDraft2.stage : AppKnowledgeStage.Archived, (1887 & 64) != 0 ? appKnowledgeDraft2.createdAt : 0L, (1887 & 128) != 0 ? appKnowledgeDraft2.trialOutcomes : null, (1887 & 256) != 0 ? appKnowledgeDraft2.lesson : false, (1887 & 512) != 0 ? appKnowledgeDraft2.revises : null, (1887 & 1024) != 0 ? appKnowledgeDraft2.display : null));
        }
    }

    private final void save(AppKnowledgeDraft row) throws IOException {
        File file = new File(this.root, row.getId());
        if (file.exists()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            FilesKt.copyRecursively$default(file, new File(this.archive, string), true, null, 4, null);
            this.journal.getParentFile().mkdirs();
            FilesKt.appendText$default(this.journal, string + StringUtils.SPACE + row.getId() + StringUtils.SPACE + row.getStage() + StringUtils.SPACE + System.currentTimeMillis() + StringUtils.LF, null, 2, null);
        }
        file.mkdirs();
        atomic(new File(file, "APP.md"), row.getMarkdown());
        atomic(new File(file, PersonalSkillFiles.META), Json.INSTANCE.encodeToString(AppKnowledgeDraft.INSTANCE.serializer(), row.copy((1887 & 1) != 0 ? row.id : null, (1887 & 2) != 0 ? row.appName : null, (1887 & 4) != 0 ? row.packageName : null, (1887 & 8) != 0 ? row.markdown : "", (1887 & 16) != 0 ? row.sourceRun : null, (1887 & 32) != 0 ? row.stage : null, (1887 & 64) != 0 ? row.createdAt : 0L, (1887 & 128) != 0 ? row.trialOutcomes : null, (1887 & 256) != 0 ? row.lesson : false, (1887 & 512) != 0 ? row.revises : null, (1887 & 1024) != 0 ? row.display : null)));
    }

    private final void atomic(File file, String content) throws IOException {
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        FilesKt.writeText$default(file2, content, null, 2, null);
        Files.move(file2.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }
}
