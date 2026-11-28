package com.wangzan101.mika.task;

import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: FollowUpQueue.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/task/FileFollowUpQueueStore;", "Lcom/wangzan101/mika/task/FollowUpQueueStore;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "load", "", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "save", "", "items", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "o", "Lkotlinx/serialization/json/JsonObject;", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileFollowUpQueueStore implements FollowUpQueueStore {
    public static final int $stable = 8;
    private final File file;

    public FileFollowUpQueueStore(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
    }

    @Override // com.wangzan101.mika.task.FollowUpQueueStore
    public synchronized List<QueuedFollowUp> load() {
        Object objM9749constructorimpl;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive2;
        String contentOrNull2;
        JsonElement jsonElement3;
        JsonPrimitive jsonPrimitive3;
        String contentOrNull3;
        QueuedSource next;
        QueuedFollowUp queuedFollowUp;
        JsonPrimitive jsonPrimitive4;
        String strName;
        JsonElement jsonElement4;
        JsonPrimitive jsonPrimitive5;
        JsonPrimitive jsonPrimitive6;
        Long longOrNull;
        if (!this.file.isFile()) {
            return CollectionsKt.emptyList();
        }
        int i = 1;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileFollowUpQueueStore fileFollowUpQueueStore = this;
            JsonArray jsonArray = JsonElementKt.getJsonArray(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null)));
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement5 : jsonArray) {
                JsonObject jsonObject = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
                if (jsonObject == null || (jsonElement = (JsonElement) jsonObject.get("id")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (jsonElement2 = (JsonElement) jsonObject.get(TerminalActivity.EXTRA_CONVERSATION)) == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || (jsonElement3 = (JsonElement) jsonObject.get("text")) == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null) {
                    queuedFollowUp = null;
                } else {
                    JsonElement jsonElement6 = (JsonElement) jsonObject.get("createdAt");
                    long jLongValue = (jsonElement6 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null || (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive6)) == null) ? 0L : longOrNull.longValue();
                    Iterator<QueuedSource> it = QueuedSource.getEntries().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        strName = next.name();
                        jsonElement4 = (JsonElement) jsonObject.get(TaskService.EXTRA_SOURCE);
                    } while (!Intrinsics.areEqual(strName, (jsonElement4 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive5)));
                    QueuedSource queuedSource = next;
                    QueuedSource queuedSource2 = queuedSource == null ? QueuedSource.Explicit : queuedSource;
                    RunProvenance runProvenanceProvenance = provenance(jsonObject);
                    ChannelPeer channelPeer = channelPeer(jsonObject);
                    JsonElement jsonElement7 = (JsonElement) jsonObject.get("channelMessageId");
                    queuedFollowUp = new QueuedFollowUp(contentOrNull, contentOrNull2, contentOrNull3, jLongValue, queuedSource2, false, runProvenanceProvenance, channelPeer, (jsonElement7 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive4), 32, null);
                }
                if (queuedFollowUp != null) {
                    arrayList.add(queuedFollowUp);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (hashSet.add(((QueuedFollowUp) obj).getId())) {
                    arrayList2.add(obj);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            File file = new File(this.file.getParentFile(), this.file.getName() + ".corrupt-" + System.currentTimeMillis());
            while (file.exists()) {
                int i2 = i + 1;
                file = new File(this.file.getParentFile(), this.file.getName() + ".corrupt-" + System.currentTimeMillis() + "-" + i);
                i = i2;
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                FileFollowUpQueueStore fileFollowUpQueueStore2 = this;
                Result.m9749constructorimpl(Boolean.valueOf(this.file.renameTo(file)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            objM9749constructorimpl = CollectionsKt.emptyList();
        }
        return (List) objM9749constructorimpl;
    }

    @Override // com.wangzan101.mika.task.FollowUpQueueStore
    public synchronized void save(List<QueuedFollowUp> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        List<QueuedFollowUp> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (QueuedFollowUp queuedFollowUp : list) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", queuedFollowUp.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_CONVERSATION, queuedFollowUp.getConversationId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", queuedFollowUp.getText());
            JsonElementBuildersKt.put(jsonObjectBuilder, "createdAt", Long.valueOf(queuedFollowUp.getCreatedAt()));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_SOURCE, queuedFollowUp.getSource().name());
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "origin", queuedFollowUp.getProvenance().getOrigin().name());
            JsonElementBuildersKt.put(jsonObjectBuilder2, TaskService.EXTRA_ATTENDANCE, queuedFollowUp.getProvenance().getAttendance().name());
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder.put("provenance", jsonObjectBuilder2.build());
            ChannelPeer channelPeer = queuedFollowUp.getChannelPeer();
            if (channelPeer != null) {
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "channelId", channelPeer.getChannelId());
                JsonElementBuildersKt.put(jsonObjectBuilder3, "peerId", channelPeer.getPeerId());
                JsonElementBuildersKt.put(jsonObjectBuilder3, "threadId", channelPeer.getThreadId());
                Unit unit2 = Unit.INSTANCE;
                jsonObjectBuilder.put("channelPeer", jsonObjectBuilder3.build());
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "channelMessageId", queuedFollowUp.getChannelMessageId());
            arrayList.add(jsonObjectBuilder.build());
        }
        String string = new JsonArray(arrayList).toString();
        File file = new File(this.file.getParentFile(), this.file.getName() + ".tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.getFD().sync();
            Unit unit3 = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            if (!file.renameTo(this.file)) {
                file.delete();
                throw new IllegalStateException("follow-up queue rename failed".toString());
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    private final RunProvenance provenance(JsonObject o) {
        RunOrigin next;
        JsonPrimitive jsonPrimitive;
        String strName;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive2;
        Object obj = o.get("provenance");
        Attendance attendance = null;
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return new RunProvenance(null, null, 3, null);
        }
        Iterator<RunOrigin> it = RunOrigin.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            strName = next.name();
            jsonElement = (JsonElement) jsonObject.get((Object) "origin");
        } while (!Intrinsics.areEqual(strName, (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2)));
        RunOrigin runOrigin = next;
        if (runOrigin == null) {
            runOrigin = RunOrigin.Ui;
        }
        for (Attendance attendance2 : Attendance.getEntries()) {
            String strName2 = attendance2.name();
            JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) TaskService.EXTRA_ATTENDANCE);
            if (Intrinsics.areEqual(strName2, (jsonElement2 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive))) {
                attendance = attendance2;
                break;
            }
        }
        Attendance attendance3 = attendance;
        if (attendance3 == null) {
            attendance3 = Attendance.Present;
        }
        return new RunProvenance(runOrigin, attendance3);
    }

    private final ChannelPeer channelPeer(JsonObject o) {
        Object objM9749constructorimpl;
        Object obj = o.get("channelPeer");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            FileFollowUpQueueStore fileFollowUpQueueStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new ChannelPeer(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "channelId")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "peerId")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "threadId")).getContent()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (ChannelPeer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }
}
