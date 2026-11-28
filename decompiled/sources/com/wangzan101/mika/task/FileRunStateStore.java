package com.wangzan101.mika.task;

import android.util.Log;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunPhase;
import com.wangzan101.mika.core.run.RunStore;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: FileRunStateStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016J\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/task/FileRunStateStore;", "Lcom/wangzan101/mika/core/run/RunStore;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "records", "Ljava/util/LinkedHashMap;", "Lcom/wangzan101/mika/core/run/RunId;", "Lcom/wangzan101/mika/core/run/StoredRun;", "Lkotlin/collections/LinkedHashMap;", "save", "", "record", "get", "id", "get-YFe6Kiw", "(Ljava/lang/String;)Lcom/wangzan101/mika/core/run/StoredRun;", McpCategory.ALL, "", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "o", "Lkotlinx/serialization/json/JsonObject;", "code", "", "phase", "Lcom/wangzan101/mika/core/run/RunPhase;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileRunStateStore implements RunStore {
    public static final int $stable = 8;
    private final File file;
    private final LinkedHashMap<RunId, StoredRun> records;

    /* JADX WARN: Multi-variable type inference failed */
    public FileRunStateStore(File file) {
        Object objM9749constructorimpl;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        JsonPrimitive jsonPrimitive5;
        String contentOrNull;
        JsonPrimitive jsonPrimitive6;
        JsonPrimitive jsonPrimitive7;
        JsonPrimitive jsonPrimitive8;
        JsonPrimitive jsonPrimitive9;
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.records = new LinkedHashMap<>();
        if (file.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FileRunStateStore fileRunStateStore = this;
                String str = null;
                Iterator<JsonElement> it = JsonElementKt.getJsonArray(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null))).iterator();
                while (it.hasNext()) {
                    JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
                    String strM7854constructorimpl = RunId.m7854constructorimpl(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "id")).getContent());
                    LinkedHashMap<RunId, StoredRun> linkedHashMap = this.records;
                    RunId runIdM7853boximpl = RunId.m7853boximpl(strM7854constructorimpl);
                    String content = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "threadId")).getContent();
                    String content2 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, TaskService.EXTRA_GOAL)).getContent();
                    RunPhase runPhasePhase = phase(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "phase")).getContent());
                    JsonElement jsonElement = (JsonElement) jsonObject.get(TaskService.KEY_REPLY);
                    String contentOrNull2 = (jsonElement == null || (jsonPrimitive9 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive9);
                    JsonElement jsonElement2 = (JsonElement) jsonObject.get("deliveryId");
                    String contentOrNull3 = (jsonElement2 == null || (jsonPrimitive8 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive8);
                    JsonElement jsonElement3 = (JsonElement) jsonObject.get("roundInProgress");
                    boolean zAreEqual = Intrinsics.areEqual((jsonElement3 == null || (jsonPrimitive7 = JsonElementKt.getJsonPrimitive(jsonElement3)) == null) ? str : jsonPrimitive7.getContent(), "true");
                    JsonElement jsonElement4 = (JsonElement) jsonObject.get("triggerWindowKey");
                    String contentOrNull4 = (jsonElement4 == null || (jsonPrimitive6 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive6);
                    JsonElement jsonElement5 = (JsonElement) jsonObject.get("runSucceeded");
                    Object booleanStrictOrNull = (jsonElement5 == null || (jsonPrimitive5 = JsonElementKt.getJsonPrimitive(jsonElement5)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive5)) == null) ? str : StringsKt.toBooleanStrictOrNull(contentOrNull);
                    ChannelPeer channelPeer = channelPeer(jsonObject);
                    JsonElement jsonElement6 = (JsonElement) jsonObject.get("channelMessageId");
                    String contentOrNull5 = (jsonElement6 == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement6)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive4);
                    JsonElement jsonElement7 = (JsonElement) jsonObject.get("userText");
                    String contentOrNull6 = (jsonElement7 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement7)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive3);
                    JsonElement jsonElement8 = (JsonElement) jsonObject.get("followUpId");
                    String contentOrNull7 = (jsonElement8 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement8)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive2);
                    JsonElement jsonElement9 = (JsonElement) jsonObject.get("recordId");
                    linkedHashMap.put(runIdM7853boximpl, new StoredRun(strM7854constructorimpl, content, content2, runPhasePhase, contentOrNull2, contentOrNull3, zAreEqual, contentOrNull4, booleanStrictOrNull, channelPeer, contentOrNull5, contentOrNull6, contentOrNull7, (jsonElement9 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement9)) == null) ? str : JsonElementKt.getContentOrNull(jsonPrimitive), null));
                    it = it;
                    str = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.e("MikaRunStore", "run store could not be read; preserving damaged file", thM9752exceptionOrNullimpl);
                FilesKt.copyTo$default(this.file, new File(this.file.getParentFile(), this.file.getName() + ".corrupt"), true, 0, 4, null);
                this.records.clear();
            }
        }
    }

    @Override // com.wangzan101.mika.core.run.RunStore
    public List<StoredRun> interruptUnfinished(Set<RunId> set) {
        return RunStore.DefaultImpls.interruptUnfinished(this, set);
    }

    @Override // com.wangzan101.mika.core.run.RunStore
    public synchronized void save(StoredRun record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.records.put(RunId.m7853boximpl(record.m7869getIda2qh2mg()), record);
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Collection<StoredRun> collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<StoredRun> collection = collectionValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        for (StoredRun storedRun : collection) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", storedRun.m7869getIda2qh2mg());
            JsonElementBuildersKt.put(jsonObjectBuilder, "threadId", storedRun.getThreadId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, storedRun.getGoal());
            JsonElementBuildersKt.put(jsonObjectBuilder, "phase", code(storedRun.getPhase()));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.KEY_REPLY, storedRun.getReply());
            JsonElementBuildersKt.put(jsonObjectBuilder, "deliveryId", storedRun.getDeliveryId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "roundInProgress", Boolean.valueOf(storedRun.getRoundInProgress()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "triggerWindowKey", storedRun.getTriggerWindowKey());
            JsonElementBuildersKt.put(jsonObjectBuilder, "runSucceeded", storedRun.getRunSucceeded());
            ChannelPeer channelPeer = storedRun.getChannelPeer();
            if (channelPeer != null) {
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "channelId", channelPeer.getChannelId());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "peerId", channelPeer.getPeerId());
                JsonElementBuildersKt.put(jsonObjectBuilder2, "threadId", channelPeer.getThreadId());
                Unit unit = Unit.INSTANCE;
                jsonObjectBuilder.put("channelPeer", jsonObjectBuilder2.build());
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "channelMessageId", storedRun.getChannelMessageId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "userText", storedRun.getUserText());
            JsonElementBuildersKt.put(jsonObjectBuilder, "followUpId", storedRun.getFollowUpId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "recordId", storedRun.getRecordId());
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
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            if (!file.renameTo(this.file)) {
                throw new IllegalStateException("run store rename failed".toString());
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

    @Override // com.wangzan101.mika.core.run.RunStore
    /* JADX INFO: renamed from: get-YFe6Kiw */
    public synchronized StoredRun mo7850getYFe6Kiw(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(RunId.m7853boximpl(id));
    }

    @Override // com.wangzan101.mika.core.run.RunStore
    public synchronized List<StoredRun> all() {
        Collection<StoredRun> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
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
            FileRunStateStore fileRunStateStore = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new ChannelPeer(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "channelId")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "peerId")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "threadId")).getContent()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (ChannelPeer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final String code(RunPhase phase) {
        if (Intrinsics.areEqual(phase, RunPhase.Queued.INSTANCE)) {
            return "queued";
        }
        if (Intrinsics.areEqual(phase, RunPhase.Preparing.INSTANCE)) {
            return "preparing";
        }
        if (Intrinsics.areEqual(phase, RunPhase.Running.INSTANCE)) {
            return "running";
        }
        if (phase instanceof RunPhase.WaitingUser) {
            return "waiting_user";
        }
        if (phase instanceof RunPhase.Parked) {
            return "parked";
        }
        if (phase instanceof RunPhase.Paused) {
            return RemoteStatus.PAUSED;
        }
        if (Intrinsics.areEqual(phase, RunPhase.Finishing.INSTANCE)) {
            return "finishing";
        }
        if (Intrinsics.areEqual(phase, RunPhase.Aftercare.INSTANCE)) {
            return "aftercare";
        }
        if (Intrinsics.areEqual(phase, RunPhase.Ended.INSTANCE)) {
            return "ended";
        }
        if (Intrinsics.areEqual(phase, RunPhase.Interrupted.INSTANCE)) {
            return "interrupted";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RunPhase phase(String code) {
        switch (code.hashCode()) {
            case -1011416060:
                if (code.equals("preparing")) {
                    return RunPhase.Preparing.INSTANCE;
                }
                break;
            case -995418615:
                if (code.equals("parked")) {
                    return new RunPhase.Parked("");
                }
                break;
            case -995321554:
                if (code.equals(RemoteStatus.PAUSED)) {
                    return new RunPhase.Paused("");
                }
                break;
            case -948696717:
                if (code.equals("queued")) {
                    return RunPhase.Queued.INSTANCE;
                }
                break;
            case 96651962:
                if (code.equals("ended")) {
                    return RunPhase.Ended.INSTANCE;
                }
                break;
            case 591355503:
                if (code.equals("finishing")) {
                    return RunPhase.Finishing.INSTANCE;
                }
                break;
            case 1019687661:
                if (code.equals("aftercare")) {
                    return RunPhase.Aftercare.INSTANCE;
                }
                break;
            case 1550783935:
                if (code.equals("running")) {
                    return RunPhase.Running.INSTANCE;
                }
                break;
            case 1792734845:
                if (code.equals("waiting_user")) {
                    return new RunPhase.WaitingUser(null, 1, null);
                }
                break;
        }
        return RunPhase.Interrupted.INSTANCE;
    }
}
