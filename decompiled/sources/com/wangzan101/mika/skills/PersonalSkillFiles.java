package com.wangzan101.mika.skills;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillRevision;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import com.wangzan101.mika.task.TaskService;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PersonalSkillFiles.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0016J(\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000fH\u0016J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000fH\u0002J(\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\"H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010)\u001a\u00020\u0003H\u0002J\u001c\u0010*\u001a\u0004\u0018\u00010\f2\u0006\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u000fH\u0002R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/wangzan101/mika/skills/PersonalSkillFiles;", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "personalDir", "pendingDir", "archiveDir", "journal", "list", "", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "get", "name", "", "put", "", "s", "update", "transform", "Lkotlin/Function1;", "remove", "pending", "drafts", "", "putPending", "id", "approve", "editedMarkdown", "reject", "revisions", "Lcom/wangzan101/mika/core/learn/skills/SkillRevision;", "restore", "", "revision", "archive", "operation", "log", "existed", "readAll", "root", "read", "d", "expectedName", "write", "atomicWrite", "f", "text", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalSkillFiles implements PersonalSkills {

    @Deprecated
    public static final String META = "meta.json";

    @Deprecated
    public static final String SKILL_FILE = "SKILL.md";
    private final File archiveDir;
    private final File journal;
    private final File pendingDir;
    private final File personalDir;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex ID = new Regex("[A-Za-z0-9_-]+");

    public PersonalSkillFiles(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.personalDir = new File(dir, "skills/personal");
        this.pendingDir = new File(dir, "skills/pending");
        this.archiveDir = new File(dir, "skills/archive");
        this.journal = new File(dir, "skills/changes.jsonl");
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized List<PersonalSkill> list() {
        return readAll(this.personalDir);
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized PersonalSkill get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return PersonalSkills.INSTANCE.getNAME().matches(name) ? read(new File(this.personalDir, name), name) : null;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized void put(PersonalSkill s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (!PersonalSkills.INSTANCE.getNAME().matches(s.getName())) {
            throw new IllegalArgumentException(("invalid skill name: " + s.getName()).toString());
        }
        archive(s.getName(), "put");
        write(new File(this.personalDir, s.getName()), s);
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized PersonalSkill update(String name, Function1<? super PersonalSkill, PersonalSkill> transform) {
        PersonalSkill personalSkillInvoke;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(transform, "transform");
        PersonalSkill personalSkill = get(name);
        if (personalSkill != null && (personalSkillInvoke = transform.invoke(personalSkill)) != null) {
            if (!Intrinsics.areEqual(personalSkillInvoke.getName(), name)) {
                throw new IllegalArgumentException("update must keep the name".toString());
            }
            archive(name, "update");
            write(new File(this.personalDir, name), personalSkillInvoke);
            return personalSkillInvoke;
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized void remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (PersonalSkills.INSTANCE.getNAME().matches(name)) {
            archive(name, "remove");
            FilesKt.deleteRecursively(new File(this.personalDir, name));
        }
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized List<PersonalSkill> pending() {
        return CollectionsKt.toList(drafts().values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean drafts$lambda$2(File file) {
        if (file.isDirectory()) {
            Regex regex = ID;
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (regex.matches(name)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized Map<String, PersonalSkill> drafts() {
        ArrayList arrayList;
        File[] fileArrListFiles = this.pendingDir.listFiles(new FileFilter() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$$ExternalSyntheticLambda2
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return PersonalSkillFiles.drafts$lambda$2(file);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List<File> listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$drafts$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        });
        arrayList = new ArrayList();
        for (File file : listSortedWith) {
            Intrinsics.checkNotNull(file);
            PersonalSkill personalSkill = read(file, null);
            Pair pair = personalSkill != null ? TuplesKt.to(file.getName(), personalSkill.copy((507 & 1) != 0 ? personalSkill.name : null, (507 & 2) != 0 ? personalSkill.markdown : null, (507 & 4) != 0 ? personalSkill.status : SkillStatus.pending, (507 & 8) != 0 ? personalSkill.learnedFrom : null, (507 & 16) != 0 ? personalSkill.replacesDraftOf : null, (507 & 32) != 0 ? personalSkill.createdAt : 0L, (507 & 64) != 0 ? personalSkill.outcomes : null, (507 & 128) != 0 ? personalSkill.baseHash : null, (507 & 256) != 0 ? personalSkill.source : null)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized void putPending(String id, PersonalSkill s) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(s, "s");
        if (!ID.matches(id)) {
            throw new IllegalArgumentException(("invalid draft id: " + id).toString());
        }
        if (!PersonalSkills.INSTANCE.getNAME().matches(s.getName())) {
            throw new IllegalArgumentException(("invalid skill name: " + s.getName()).toString());
        }
        write(new File(this.pendingDir, id), s.copy((507 & 1) != 0 ? s.name : null, (507 & 2) != 0 ? s.markdown : null, (507 & 4) != 0 ? s.status : SkillStatus.pending, (507 & 8) != 0 ? s.learnedFrom : null, (507 & 16) != 0 ? s.replacesDraftOf : null, (507 & 32) != 0 ? s.createdAt : 0L, (507 & 64) != 0 ? s.outcomes : null, (507 & 128) != 0 ? s.baseHash : null, (507 & 256) != 0 ? s.source : null));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040 A[Catch: all -> 0x00a5, TryCatch #0 {, blocks: (B:4:0x0005, B:9:0x0018, B:13:0x0027, B:15:0x002d, B:21:0x0044, B:23:0x004a, B:25:0x0050, B:27:0x0056, B:29:0x005c, B:31:0x0064, B:35:0x0070, B:37:0x0074, B:39:0x007b, B:20:0x0040), top: B:45:0x0005 }] */
    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized PersonalSkill approve(String id, String editedMarkdown) {
        String markdown;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!ID.matches(id)) {
            return null;
        }
        File file = new File(this.pendingDir, id);
        PersonalSkill personalSkill = read(file, null);
        if (personalSkill == null) {
            return null;
        }
        String replacesDraftOf = personalSkill.getReplacesDraftOf();
        if (replacesDraftOf == null) {
            replacesDraftOf = personalSkill.getName();
        } else {
            if (!PersonalSkills.INSTANCE.getNAME().matches(replacesDraftOf)) {
                replacesDraftOf = null;
            }
            if (replacesDraftOf == null) {
                replacesDraftOf = personalSkill.getName();
            }
        }
        if (personalSkill.getReplacesDraftOf() != null && personalSkill.getBaseHash() != null) {
            PersonalSkill personalSkill2 = get(replacesDraftOf);
            if (!Intrinsics.areEqual((personalSkill2 == null || (markdown = personalSkill2.getMarkdown()) == null) ? null : PersonalSkills.INSTANCE.fingerprint(markdown), personalSkill.getBaseHash())) {
                return null;
            }
        }
        PersonalSkill personalSkillCopy = personalSkill.copy((507 & 1) != 0 ? personalSkill.name : replacesDraftOf, (507 & 2) != 0 ? personalSkill.markdown : PersonalSkills.INSTANCE.withName(editedMarkdown == null ? personalSkill.getMarkdown() : editedMarkdown, replacesDraftOf), (507 & 4) != 0 ? personalSkill.status : SkillStatus.trial, (507 & 8) != 0 ? personalSkill.learnedFrom : null, (507 & 16) != 0 ? personalSkill.replacesDraftOf : null, (507 & 32) != 0 ? personalSkill.createdAt : 0L, (507 & 64) != 0 ? personalSkill.outcomes : null, (507 & 128) != 0 ? personalSkill.baseHash : null, (507 & 256) != 0 ? personalSkill.source : null);
        archive(replacesDraftOf, "approve");
        write(new File(this.personalDir, replacesDraftOf), personalSkillCopy);
        FilesKt.deleteRecursively(file);
        return personalSkillCopy;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized void reject(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (ID.matches(id)) {
            File file = new File(this.pendingDir, id);
            if (file.exists()) {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                FilesKt.copyRecursively$default(file, new File(this.archiveDir, string), true, null, 4, null);
                log(string, "reject", id, false);
                FilesKt.deleteRecursively(file);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0015, B:8:0x001b, B:13:0x0028, B:15:0x003c, B:17:0x0047, B:19:0x005d, B:21:0x0062, B:27:0x006c, B:28:0x006f, B:16:0x003f, B:29:0x0070, B:18:0x0049, B:25:0x006a), top: B:35:0x0001, inners: #1, #2 }] */
    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized List<SkillRevision> revisions(final String name) {
        List<SkillRevision> listEmptyList;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!PersonalSkills.INSTANCE.getNAME().matches(name)) {
            return CollectionsKt.emptyList();
        }
        File file = this.journal;
        if (!file.exists()) {
            file = null;
        }
        if (file == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                List list = SequencesKt.toList(SequencesKt.mapNotNull(TextStreamsKt.lineSequence(bufferedReader), new Function1() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalSkillFiles.revisions$lambda$13$lambda$12(this.f$0, name, (String) obj);
                    }
                }));
                CloseableKt.closeFinally(bufferedReader, null);
                if (list == null || (listEmptyList = CollectionsKt.asReversed(list)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        return listEmptyList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SkillRevision revisions$lambda$13$lambda$12(PersonalSkillFiles personalSkillFiles, String str, String line) {
        Object objM9749constructorimpl;
        String contentOrNull;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(line, "line");
        try {
            Result.Companion companion = Result.INSTANCE;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(line);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
        if (jsonObject == null) {
            return null;
        }
        Object obj = jsonObject.get((Object) "name");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, str) && Intrinsics.areEqual(jsonObject.get((Object) "hadPrevious"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            Object obj2 = jsonObject.get((Object) "revision");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                Object obj3 = jsonObject.get((Object) "operation");
                JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                if (contentOrNull2 == null) {
                    contentOrNull2 = "";
                }
                Object obj4 = jsonObject.get((Object) MainScreenWatch.KEY_AT);
                JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
                return new SkillRevision(contentOrNull, contentOrNull2, (jsonPrimitive4 == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive4)) == null) ? 0L : longOrNull.longValue());
            }
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.learn.skills.PersonalSkills
    public synchronized boolean restore(String revision) {
        Object next;
        String contentOrNull;
        JsonPrimitive jsonPrimitive;
        Intrinsics.checkNotNullParameter(revision, "revision");
        if (!ID.matches(revision)) {
            return false;
        }
        File file = this.journal;
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator it = SequencesKt.mapNotNull(TextStreamsKt.lineSequence(bufferedReader), new Function1() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalSkillFiles.restore$lambda$18$lambda$16(this.f$0, (String) obj);
                    }
                }).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Object obj = ((JsonObject) next).get((Object) "revision");
                    jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                } while (!Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, revision));
                JsonObject jsonObject = (JsonObject) next;
                CloseableKt.closeFinally(bufferedReader, null);
                if (jsonObject != null) {
                    if (!Intrinsics.areEqual(jsonObject.get((Object) "hadPrevious"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                        return false;
                    }
                    Object obj2 = jsonObject.get((Object) "name");
                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive2 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                        String str = PersonalSkills.INSTANCE.getNAME().matches(contentOrNull) ? contentOrNull : null;
                        if (str != null) {
                            File file2 = new File(this.archiveDir, revision);
                            if (file2.isDirectory() && read(file2, str) != null) {
                                archive(str, "restore");
                                FilesKt.copyRecursively$default(file2, new File(this.personalDir, str), true, null, 4, null);
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                log(string, "restored", str, true);
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject restore$lambda$18$lambda$16(PersonalSkillFiles personalSkillFiles, String it) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = Result.INSTANCE;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(it);
            objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final void archive(String name, String operation) {
        File file = new File(this.personalDir, name);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        boolean zIsDirectory = file.isDirectory();
        if (zIsDirectory) {
            FilesKt.copyRecursively$default(file, new File(this.archiveDir, string), true, null, 4, null);
        }
        log(string, operation, name, zIsDirectory);
    }

    private final void log(String revision, String operation, String name, boolean existed) {
        this.journal.getParentFile().mkdirs();
        File file = this.journal;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "revision", revision);
        JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_AT, Long.valueOf(System.currentTimeMillis()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "operation", operation);
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", name);
        JsonElementBuildersKt.put(jsonObjectBuilder, "hadPrevious", Boolean.valueOf(existed));
        FilesKt.appendText$default(file, jsonObjectBuilder.build() + StringUtils.LF, null, 2, null);
    }

    private final List<PersonalSkill> readAll(File root) {
        File[] fileArrListFiles = root.listFiles(new FileFilter() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$$ExternalSyntheticLambda3
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return file.isDirectory();
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List<File> listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.skills.PersonalSkillFiles$readAll$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        });
        ArrayList arrayList = new ArrayList();
        for (File file : listSortedWith) {
            Intrinsics.checkNotNull(file);
            PersonalSkill personalSkill = read(file, null);
            if (personalSkill != null) {
                arrayList.add(personalSkill);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    private final PersonalSkill read(File d, String expectedName) {
        JsonObject jsonObject;
        String text$default;
        SkillStatus skillStatus;
        List listEmptyList;
        Long longOrNull;
        SkillStatus next;
        String text$default2;
        if (!d.isDirectory()) {
            return null;
        }
        try {
            File file = new File(d, META);
            if (!file.exists()) {
                file = null;
            }
            if (file == null || (text$default2 = FilesKt.readText$default(file, null, 1, null)) == null) {
                jsonObject = null;
            } else {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(text$default2);
                if (toJsonElement instanceof JsonObject) {
                    jsonObject = (JsonObject) toJsonElement;
                } else {
                    jsonObject = null;
                }
            }
        } catch (SerializationException unused) {
        }
        File file2 = new File(d, "SKILL.md");
        if (!file2.exists()) {
            file2 = null;
        }
        if (file2 == null || (text$default = FilesKt.readText$default(file2, null, 1, null)) == null) {
            text$default = "";
        }
        String str = text$default;
        if (expectedName == null && (expectedName = read$str(jsonObject, "name")) == null) {
            expectedName = d.getName();
        }
        String str2 = expectedName;
        Intrinsics.checkNotNull(str2);
        String str3 = read$str(jsonObject, NotificationCompat.CATEGORY_STATUS);
        if (str3 != null) {
            Iterator<SkillStatus> it = SkillStatus.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.name(), str3));
            SkillStatus skillStatus2 = next;
            if (skillStatus2 == null) {
                skillStatus = SkillStatus.active;
            } else {
                skillStatus = skillStatus2;
            }
        } else {
            skillStatus = SkillStatus.active;
        }
        String str4 = read$str(jsonObject, "learnedFrom");
        String str5 = read$str(jsonObject, "replacesDraftOf");
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "createdAt") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        long jLongValue = (jsonPrimitive == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) == null) ? 0L : longOrNull.longValue();
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "outcomes") : null;
        JsonArray jsonArray = jsonElement2 instanceof JsonArray ? (JsonArray) jsonElement2 : null;
        if (jsonArray == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement3 : jsonArray) {
                JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                if (contentOrNull != null) {
                    arrayList.add(contentOrNull);
                }
            }
            listEmptyList = arrayList;
        }
        return new PersonalSkill(str2, str, skillStatus, str4, str5, jLongValue, listEmptyList, read$str(jsonObject, "baseHash"), read$str(jsonObject, TaskService.EXTRA_SOURCE));
    }

    private static final String read$str(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) str) : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final void write(File d, PersonalSkill s) throws IOException {
        d.mkdirs();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", s.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, s.getStatus().name());
        String learnedFrom = s.getLearnedFrom();
        if (learnedFrom != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "learnedFrom", learnedFrom);
        }
        String replacesDraftOf = s.getReplacesDraftOf();
        if (replacesDraftOf != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "replacesDraftOf", replacesDraftOf);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "createdAt", Long.valueOf(s.getCreatedAt()));
        List<String> outcomes = s.getOutcomes();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(outcomes, 10));
        Iterator<T> it = outcomes.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        jsonObjectBuilder.put("outcomes", new JsonArray(arrayList));
        String baseHash = s.getBaseHash();
        if (baseHash != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "baseHash", baseHash);
        }
        String source = s.getSource();
        if (source != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_SOURCE, source);
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        atomicWrite(new File(d, "SKILL.md"), s.getMarkdown());
        atomicWrite(new File(d, META), jsonObjectBuild.toString());
    }

    private final void atomicWrite(File f, String text) throws IOException {
        File file = new File(f.getParentFile(), f.getName() + ".tmp");
        FilesKt.writeText$default(file, text, null, 2, null);
        Files.move(file.toPath(), f.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }

    /* JADX INFO: compiled from: PersonalSkillFiles.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/skills/PersonalSkillFiles$Companion;", "", "<init>", "()V", "SKILL_FILE", "", "META", "ID", "Lkotlin/text/Regex;", "getID", "()Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getID() {
            return PersonalSkillFiles.ID;
        }
    }
}
