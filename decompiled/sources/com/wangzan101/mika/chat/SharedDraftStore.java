package com.wangzan101.mika.chat;

import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SharedDraftStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u0013J\u001c\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\u0006\u0010\u0019\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u000bJ\u001a\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\"J\u0014\u0010 \u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001bJ\u0010\u0010$\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000bH\u0002J\u0006\u0010%\u001a\u00020\u0016J&\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002J8\u0010-\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010)\u001a\u0004\u0018\u00010\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\b\u0010/\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u00100\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0018\u001a\u00020\u000bJ\u001a\u00101\u001a\u0004\u0018\u00010\"2\u0006\u00102\u001a\u00020+2\u0006\u00103\u001a\u00020\u0013H\u0002J\u0012\u00104\u001a\u0004\u0018\u00010\u000e2\u0006\u00105\u001a\u00020+H\u0002J\u001c\u00106\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e07H\u0002J\u0010\u00108\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftStore;", "", "dir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "metadata", "getMetadata", "()Ljava/io/File;", "importingAttachments", "", "", "", "read", "Lcom/wangzan101/mika/chat/SharedDraft;", "readAll", "", "readPending", "savePending", "", "draft", "clearPending", "", "setImporting", "fileName", "active", "fileNames", "", "save", "clear", TerminalActivity.EXTRA_CONVERSATION, "removeAttachment", "discard", "attachment", "Lcom/wangzan101/mika/chat/SharedDraftAttachment;", "attachments", "discardFile", "cleanup", "retainedFiles", "", "drafts", "pending", "encodeAttachment", "Lkotlinx/serialization/json/JsonObject;", "encodeDraft", "write", "oldDrafts", "oldPending", "attachmentFile", "decodeAttachment", "fields", "requirePhoto", "decodeDraft", "o", "readState", "Lkotlin/Pair;", "valid", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedDraftStore {
    public static final int MAX_ATTACHMENTS = 9;
    public static final int MAX_TEXT_CHARS = 100000;
    private static final String METADATA = "draft.json";
    private final File dir;
    private final Map<String, Integer> importingAttachments;
    public static final int $stable = 8;
    private static final Regex ID = new Regex("[A-Za-z0-9_-]{1,80}");
    private static final Regex FILE = new Regex("[A-Za-z0-9][A-Za-z0-9._-]{0,159}");

    public SharedDraftStore(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.dir = dir;
        this.importingAttachments = new LinkedHashMap();
    }

    private final File getMetadata() {
        return new File(this.dir, METADATA);
    }

    public final synchronized SharedDraft read() {
        return (SharedDraft) CollectionsKt.lastOrNull((List) readAll());
    }

    public final synchronized List<SharedDraft> readAll() {
        List<SharedDraft> listComponent1;
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        if (listComponent1.isEmpty() && sharedDraftComponent2 == null && getMetadata().exists()) {
            getMetadata().delete();
        }
        return listComponent1;
    }

    public final synchronized SharedDraft readPending() {
        return readState().getSecond();
    }

    public final synchronized boolean savePending(SharedDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (!valid(draft)) {
            return false;
        }
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        return write(listComponent1, draft, listComponent1, state.component2());
    }

    public final synchronized void clearPending() {
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        if (sharedDraftComponent2 == null) {
            return;
        }
        write(listComponent1, null, listComponent1, sharedDraftComponent2);
    }

    public final synchronized void setImporting(String fileName, boolean active) {
        String str = fileName;
        if (str != null && str.length() != 0) {
            setImporting(CollectionsKt.listOf(fileName), active);
        }
    }

    public final synchronized void setImporting(Collection<String> fileNames, boolean active) {
        Intrinsics.checkNotNullParameter(fileNames, "fileNames");
        for (String str : fileNames) {
            if (str.length() != 0) {
                if (active) {
                    Map<String, Integer> map = this.importingAttachments;
                    Integer num = map.get(str);
                    map.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                } else {
                    Integer num2 = this.importingAttachments.get(str);
                    int iIntValue = (num2 != null ? num2.intValue() : 0) - 1;
                    if (iIntValue <= 0) {
                        this.importingAttachments.remove(str);
                        discardFile(str);
                    } else {
                        this.importingAttachments.put(str, Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }

    public final synchronized boolean save(SharedDraft draft) {
        ArrayList arrayListPlus;
        SharedDraft sharedDraft;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (!valid(draft)) {
            return false;
        }
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        List<SharedDraft> list = listComponent1;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(((SharedDraft) it.next()).getConversationId(), draft.getConversationId())) {
                        List<SharedDraft> list2 = listComponent1;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (SharedDraft sharedDraft2 : list2) {
                            if (Intrinsics.areEqual(sharedDraft2.getConversationId(), draft.getConversationId())) {
                                sharedDraft2 = draft;
                            }
                            arrayList.add(sharedDraft2);
                        }
                        arrayListPlus = arrayList;
                        break;
                    }
                }
            }
            sharedDraft = null;
            if (sharedDraftComponent2 != null && !Intrinsics.areEqual(sharedDraftComponent2.getConversationId(), draft.getConversationId())) {
                sharedDraft = sharedDraftComponent2;
            }
            return write(arrayListPlus, sharedDraft, listComponent1, sharedDraftComponent2);
        }
        arrayListPlus = CollectionsKt.plus((Collection<? extends SharedDraft>) listComponent1, draft);
        sharedDraft = null;
        if (sharedDraftComponent2 != null) {
            sharedDraft = sharedDraftComponent2;
        }
        return write(arrayListPlus, sharedDraft, listComponent1, sharedDraftComponent2);
    }

    public final synchronized void clear(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listComponent1) {
            if (!Intrinsics.areEqual(((SharedDraft) obj).getConversationId(), conversationId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        SharedDraft sharedDraft = null;
        if (sharedDraftComponent2 != null && !Intrinsics.areEqual(sharedDraftComponent2.getConversationId(), conversationId)) {
            sharedDraft = sharedDraftComponent2;
        }
        if (arrayList2.size() == listComponent1.size() && Intrinsics.areEqual(sharedDraft, sharedDraftComponent2)) {
            return;
        }
        write(arrayList2, sharedDraft, listComponent1, sharedDraftComponent2);
    }

    public static /* synthetic */ void removeAttachment$default(SharedDraftStore sharedDraftStore, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        sharedDraftStore.removeAttachment(str, str2);
    }

    public final synchronized void removeAttachment(String conversationId, String fileName) {
        Object next;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Iterator<T> it = readState().getFirst().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SharedDraft) next).getConversationId(), conversationId));
        SharedDraft sharedDraft = (SharedDraft) next;
        if (sharedDraft == null) {
            return;
        }
        if (sharedDraft.getAttachments().isEmpty()) {
            return;
        }
        if (fileName == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<SharedDraftAttachment> attachments = sharedDraft.getAttachments();
            ArrayList arrayList = new ArrayList();
            for (Object obj : attachments) {
                if (!Intrinsics.areEqual(((SharedDraftAttachment) obj).getFileName(), fileName)) {
                    arrayList.add(obj);
                }
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList.size() == sharedDraft.getAttachments().size()) {
            return;
        }
        if (listEmptyList.isEmpty() && StringsKt.isBlank(sharedDraft.getText())) {
            clear(conversationId);
        } else {
            save(SharedDraft.copy$default(sharedDraft, null, null, listEmptyList, 3, null));
        }
    }

    public final synchronized void discard(SharedDraftAttachment attachment) {
        if (attachment != null) {
            discardFile(attachment.getFileName());
        }
    }

    public final synchronized void discard(Collection<SharedDraftAttachment> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            discardFile(((SharedDraftAttachment) it.next()).getFileName());
        }
    }

    private final void discardFile(String fileName) {
        List<SharedDraftAttachment> attachments;
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        if (this.importingAttachments.containsKey(fileName)) {
            return;
        }
        List<SharedDraft> list = listComponent1;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<SharedDraftAttachment> attachments2 = ((SharedDraft) it.next()).getAttachments();
                if (!(attachments2 instanceof Collection) || !attachments2.isEmpty()) {
                    Iterator<T> it2 = attachments2.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((SharedDraftAttachment) it2.next()).getFileName(), fileName)) {
                            return;
                        }
                    }
                }
            }
        }
        if (sharedDraftComponent2 != null && (attachments = sharedDraftComponent2.getAttachments()) != null) {
            List<SharedDraftAttachment> list2 = attachments;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(((SharedDraftAttachment) it3.next()).getFileName(), fileName)) {
                        return;
                    }
                }
            }
        }
        File fileAttachmentFile = attachmentFile(fileName);
        if (fileAttachmentFile != null) {
            fileAttachmentFile.delete();
        }
    }

    public final synchronized void cleanup() {
        Pair<List<SharedDraft>, SharedDraft> state = readState();
        List<SharedDraft> listComponent1 = state.component1();
        SharedDraft sharedDraftComponent2 = state.component2();
        if (listComponent1.isEmpty() && sharedDraftComponent2 == null && getMetadata().exists()) {
            getMetadata().delete();
        }
        Set<String> setRetainedFiles = retainedFiles(listComponent1, sharedDraftComponent2);
        File[] fileArrListFiles = this.dir.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!Intrinsics.areEqual(file.getName(), METADATA) && !setRetainedFiles.contains(file.getName()) && file.isFile()) {
                    file.delete();
                }
            }
        }
    }

    private final Set<String> retainedFiles(List<SharedDraft> drafts, SharedDraft pending) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = drafts.iterator();
        while (it.hasNext()) {
            List<SharedDraftAttachment> attachments = ((SharedDraft) it.next()).getAttachments();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
            Iterator<T> it2 = attachments.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((SharedDraftAttachment) it2.next()).getFileName());
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = arrayList;
        List<SharedDraftAttachment> attachments2 = pending != null ? pending.getAttachments() : null;
        if (attachments2 == null) {
            attachments2 = CollectionsKt.emptyList();
        }
        List<SharedDraftAttachment> list = attachments2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((SharedDraftAttachment) it3.next()).getFileName());
        }
        return CollectionsKt.toSet(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4), (Iterable) this.importingAttachments.keySet()));
    }

    private final boolean write(List<SharedDraft> drafts, SharedDraft pending, List<SharedDraft> oldDrafts, SharedDraft oldPending) {
        Object objM9749constructorimpl;
        this.dir.mkdirs();
        if (!drafts.isEmpty() || pending != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            List<SharedDraft> list = drafts;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(encodeDraft((SharedDraft) it.next()));
            }
            jsonObjectBuilder.put("drafts", new JsonArray(arrayList));
            if (pending != null) {
                jsonObjectBuilder.put("pending", encodeDraft(pending));
            }
            String string = jsonObjectBuilder.build().toString();
            File file = new File(this.dir, "draft.json.tmp");
            try {
                Result.Companion companion = Result.INSTANCE;
                SharedDraftStore sharedDraftStore = this;
                FilesKt.writeText$default(file, string, null, 2, null);
                Files.move(file.toPath(), getMetadata().toPath(), StandardCopyOption.REPLACE_EXISTING);
                objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(getMetadata().isFile() && Intrinsics.areEqual(FilesKt.readText$default(getMetadata(), null, 1, null), string)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = false;
            }
            if (!((Boolean) objM9749constructorimpl).booleanValue()) {
                file.delete();
                return false;
            }
        } else if (getMetadata().exists() && !getMetadata().delete()) {
            return false;
        }
        Set<String> setRetainedFiles = retainedFiles(drafts, pending);
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = oldDrafts.iterator();
        while (it2.hasNext()) {
            List<SharedDraftAttachment> attachments = ((SharedDraft) it2.next()).getAttachments();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
            Iterator<T> it3 = attachments.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((SharedDraftAttachment) it3.next()).getFileName());
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        ArrayList arrayList4 = arrayList2;
        List<SharedDraftAttachment> attachments2 = oldPending != null ? oldPending.getAttachments() : null;
        if (attachments2 == null) {
            attachments2 = CollectionsKt.emptyList();
        }
        List<SharedDraftAttachment> list2 = attachments2;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((SharedDraftAttachment) it4.next()).getFileName());
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : listPlus) {
            if (!setRetainedFiles.contains((String) obj)) {
                arrayList6.add(obj);
            }
        }
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            File fileAttachmentFile = attachmentFile((String) it5.next());
            if (fileAttachmentFile != null) {
                fileAttachmentFile.delete();
            }
        }
        return true;
    }

    public final File attachmentFile(String fileName) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (!FILE.matches(fileName)) {
            return null;
        }
        File file = new File(this.dir, fileName);
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedDraftStore sharedDraftStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), this.dir.getCanonicalFile())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        if (((Boolean) objM9749constructorimpl).booleanValue()) {
            return file;
        }
        return null;
    }

    private static final String decodeAttachment$string(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final SharedDraftAttachment decodeAttachment(JsonObject fields, boolean requirePhoto) {
        boolean zBooleanValue;
        String strDecodeAttachment$string;
        String strDecodeAttachment$string2;
        Long longOrNull;
        Boolean booleanStrictOrNull;
        if (requirePhoto) {
            String strDecodeAttachment$string3 = decodeAttachment$string(fields, "photo");
            if (strDecodeAttachment$string3 == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(strDecodeAttachment$string3)) == null) {
                return null;
            }
            zBooleanValue = booleanStrictOrNull.booleanValue();
        } else {
            zBooleanValue = true;
        }
        boolean z = zBooleanValue;
        String strDecodeAttachment$string4 = decodeAttachment$string(fields, "file");
        if (strDecodeAttachment$string4 == null || (strDecodeAttachment$string = decodeAttachment$string(fields, "name")) == null || (strDecodeAttachment$string2 = decodeAttachment$string(fields, "size")) == null || (longOrNull = StringsKt.toLongOrNull(strDecodeAttachment$string2)) == null) {
            return null;
        }
        return new SharedDraftAttachment(strDecodeAttachment$string4, strDecodeAttachment$string, longOrNull.longValue(), z);
    }

    private static final String decodeDraft$string$29(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    private final SharedDraft decodeDraft(JsonObject o) {
        SharedDraftAttachment sharedDraftAttachmentDecodeAttachment;
        ArrayList arrayListListOf;
        String strDecodeDraft$string$29;
        SharedDraftAttachment sharedDraftAttachmentDecodeAttachment2;
        JsonObject jsonObject = o;
        if (jsonObject.containsKey((Object) "attachments")) {
            Object obj = o.get("attachments");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null) {
                return null;
            }
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            for (JsonElement jsonElement : jsonArray2) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject2 == null || (sharedDraftAttachmentDecodeAttachment2 = decodeAttachment(jsonObject2, true)) == null) {
                    return null;
                }
                arrayList.add(sharedDraftAttachmentDecodeAttachment2);
            }
            arrayListListOf = arrayList;
        } else if (jsonObject.containsKey((Object) "attachment") || jsonObject.containsKey((Object) "image")) {
            JsonElement jsonElement2 = (JsonElement) o.get("attachment");
            if (jsonElement2 == null) {
                jsonElement2 = (JsonElement) o.get("image");
            }
            JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject3 == null || (sharedDraftAttachmentDecodeAttachment = decodeAttachment(jsonObject3, jsonObject.containsKey((Object) "attachment"))) == null) {
                return null;
            }
            arrayListListOf = CollectionsKt.listOf(sharedDraftAttachmentDecodeAttachment);
        } else {
            arrayListListOf = CollectionsKt.emptyList();
        }
        String strDecodeDraft$string$210 = decodeDraft$string$29(o, TaskService.EXTRA_CONVERSATION);
        if (strDecodeDraft$string$210 == null || (strDecodeDraft$string$29 = decodeDraft$string$29(o, "text")) == null) {
            return null;
        }
        SharedDraft sharedDraft = new SharedDraft(strDecodeDraft$string$210, strDecodeDraft$string$29, (List<SharedDraftAttachment>) arrayListListOf);
        if (valid(sharedDraft)) {
            return sharedDraft;
        }
        return null;
    }

    private final Pair<List<SharedDraft>, SharedDraft> readState() {
        Object objM9749constructorimpl;
        List<JsonElement> listListOf;
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedDraftStore sharedDraftStore = this;
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(getMetadata(), null, 1, null));
            JsonObject jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            if (jsonObject == null) {
                return TuplesKt.to(CollectionsKt.emptyList(), null);
            }
            Object obj = jsonObject.get((Object) "drafts");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null || (listListOf = CollectionsKt.toList(jsonArray)) == null) {
                listListOf = CollectionsKt.listOf(jsonObject);
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : listListOf) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                SharedDraft sharedDraftDecodeDraft = jsonObject2 != null ? decodeDraft(jsonObject2) : null;
                if (sharedDraftDecodeDraft != null) {
                    arrayList.add(sharedDraftDecodeDraft);
                }
            }
            ArrayList arrayList2 = arrayList;
            Object obj2 = jsonObject.get((Object) "pending");
            JsonObject jsonObject3 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
            objM9749constructorimpl = Result.m9749constructorimpl(TuplesKt.to(arrayList2, jsonObject3 != null ? decodeDraft(jsonObject3) : null));
            Pair pair = TuplesKt.to(CollectionsKt.emptyList(), null);
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = pair;
            }
            return (Pair) objM9749constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final boolean valid(SharedDraft draft) {
        File fileAttachmentFile;
        if (!ID.matches(draft.getConversationId()) || draft.getText().length() > 100000) {
            return false;
        }
        if ((StringsKt.isBlank(draft.getText()) && draft.getAttachments().isEmpty()) || draft.getAttachments().size() > 9) {
            return false;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<SharedDraftAttachment> attachments = draft.getAttachments();
        if (!(attachments instanceof Collection) || !attachments.isEmpty()) {
            for (SharedDraftAttachment sharedDraftAttachment : attachments) {
                if (!linkedHashSet.add(sharedDraftAttachment.getFileName()) || (fileAttachmentFile = attachmentFile(sharedDraftAttachment.getFileName())) == null) {
                    return false;
                }
                if (!fileAttachmentFile.isFile()) {
                    fileAttachmentFile = null;
                }
                if (fileAttachmentFile == null || StringsKt.isBlank(sharedDraftAttachment.getName()) || sharedDraftAttachment.getName().length() > 240 || sharedDraftAttachment.getSize() < 0 || sharedDraftAttachment.getSize() > 209715200 || fileAttachmentFile.length() != sharedDraftAttachment.getSize()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final JsonObject encodeAttachment(SharedDraftAttachment attachment) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "file", attachment.getFileName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", attachment.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(attachment.getSize()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "photo", Boolean.valueOf(attachment.getPhoto()));
        return jsonObjectBuilder.build();
    }

    private final JsonObject encodeDraft(SharedDraft draft) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, draft.getConversationId());
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", draft.getText());
        if (!draft.getAttachments().isEmpty()) {
            List<SharedDraftAttachment> attachments = draft.getAttachments();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
            Iterator<T> it = attachments.iterator();
            while (it.hasNext()) {
                arrayList.add(encodeAttachment((SharedDraftAttachment) it.next()));
            }
            jsonObjectBuilder.put("attachments", new JsonArray(arrayList));
        }
        return jsonObjectBuilder.build();
    }
}
