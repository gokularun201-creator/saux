package com.wangzan101.mika.task;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.DeliveryRecord;
import com.wangzan101.mika.core.run.DeliveryState;
import com.wangzan101.mika.core.run.OutboxStore;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: FileOutboxStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\bH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0016J\u0016\u0010\u0012\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\t0\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/task/FileOutboxStore;", "Lcom/wangzan101/mika/core/run/OutboxStore;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "records", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/core/run/DeliveryRecord;", "Lkotlin/collections/LinkedHashMap;", "get", "id", McpCategory.ALL, "", "save", "", "record", "saveAll", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileOutboxStore implements OutboxStore {
    public static final int $stable = 8;
    private final File file;
    private final LinkedHashMap<String, DeliveryRecord> records;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public FileOutboxStore(File file) {
        Object objM9749constructorimpl;
        Delivery.Progress result;
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        JsonPrimitive jsonPrimitive4;
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.records = new LinkedHashMap<>();
        if (file.isFile()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FileOutboxStore fileOutboxStore = this;
                Iterator<JsonElement> it = JsonElementKt.getJsonArray(Json.INSTANCE.parseToJsonElement(FilesKt.readText$default(this.file, null, 1, null))).iterator();
                while (it.hasNext()) {
                    JsonObject jsonObject = JsonElementKt.getJsonObject(it.next());
                    String content = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "id")).getContent();
                    String content2 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "threadId")).getContent();
                    ChannelPeer channelPeer = new ChannelPeer(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "channelId")).getContent(), JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "peerId")).getContent(), content2);
                    JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "text");
                    String contentOrNull2 = (jsonElement == null || (jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive4);
                    String str = contentOrNull2 == null ? "" : contentOrNull2;
                    String content3 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "kind")).getContent();
                    switch (content3.hashCode()) {
                        case -1001078227:
                            result = !content3.equals(NotificationCompat.CATEGORY_PROGRESS) ? new Delivery.Notice(content, content2, str) : new Delivery.Progress(content, content2, str);
                            break;
                        case -934426595:
                            if (content3.equals("result")) {
                                JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "restored");
                                boolean zAreEqual = Intrinsics.areEqual((jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : jsonPrimitive2.getContent(), "true");
                                JsonElement jsonElement3 = (JsonElement) jsonObject.get((Object) TerminalActivity.EXTRA_TITLE);
                                result = new Delivery.Result(content, content2, str, zAreEqual, (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? UiTextKt.tr(R.string.notif_result_title, new Object[0]) : contentOrNull);
                            }
                            break;
                        case 96889:
                            if (content3.equals("ask")) {
                                result = new Delivery.Ask(content, content2, JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "askId")).getContent(), Delivery.Ask.Kind.valueOf(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "askKind")).getContent()), str);
                            }
                            break;
                        case 100313435:
                            if (content3.equals("image")) {
                                String content4 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "uri")).getContent();
                                String content5 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "name")).getContent();
                                long j = Long.parseLong(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "size")).getContent());
                                JsonElement jsonElement4 = (JsonElement) jsonObject.get((Object) "sha256");
                                result = new Delivery.Image(content, content2, content4, content5, j, (jsonElement4 == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive3));
                            }
                            break;
                        default:
                            break;
                    }
                    this.records.put(content, new DeliveryRecord(channelPeer, result, DeliveryState.valueOf(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "state")).getContent())));
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.e("MikaOutbox", "outbox could not be read; preserving damaged file", thM9752exceptionOrNullimpl);
                FilesKt.copyTo$default(this.file, new File(this.file.getParentFile(), this.file.getName() + ".corrupt"), true, 0, 4, null);
                this.records.clear();
            }
        }
    }

    @Override // com.wangzan101.mika.core.run.OutboxStore
    public synchronized DeliveryRecord get(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.records.get(id);
    }

    @Override // com.wangzan101.mika.core.run.OutboxStore
    public synchronized List<DeliveryRecord> all() {
        Collection<DeliveryRecord> collectionValues;
        collectionValues = this.records.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt.toList(collectionValues);
    }

    @Override // com.wangzan101.mika.core.run.OutboxStore
    public synchronized void save(DeliveryRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        saveAll(CollectionsKt.listOf(record));
    }

    @Override // com.wangzan101.mika.core.run.OutboxStore
    public synchronized void saveAll(List<DeliveryRecord> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        if (records.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.records);
        for (DeliveryRecord deliveryRecord : records) {
            linkedHashMap.put(deliveryRecord.getDelivery().getId(), deliveryRecord);
        }
        File parentFile = this.file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<DeliveryRecord> collection = collectionValues;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
        for (DeliveryRecord deliveryRecord2 : collection) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            Delivery delivery = deliveryRecord2.getDelivery();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", delivery.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "threadId", delivery.getThreadId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "channelId", deliveryRecord2.getPeer().getChannelId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "peerId", deliveryRecord2.getPeer().getPeerId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "state", deliveryRecord2.getState().name());
            if (delivery instanceof Delivery.Ask) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", "ask");
                JsonElementBuildersKt.put(jsonObjectBuilder, "askId", ((Delivery.Ask) delivery).getAskId());
                JsonElementBuildersKt.put(jsonObjectBuilder, "askKind", ((Delivery.Ask) delivery).getKind().name());
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", ((Delivery.Ask) delivery).getText());
            } else if (delivery instanceof Delivery.Result) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", "result");
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", ((Delivery.Result) delivery).getText());
                JsonElementBuildersKt.put(jsonObjectBuilder, "restored", Boolean.valueOf(((Delivery.Result) delivery).getRestored()));
                JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, ((Delivery.Result) delivery).getTitle());
            } else if (delivery instanceof Delivery.Progress) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", NotificationCompat.CATEGORY_PROGRESS);
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", ((Delivery.Progress) delivery).getText());
            } else if (delivery instanceof Delivery.Image) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", "image");
                JsonElementBuildersKt.put(jsonObjectBuilder, "uri", ((Delivery.Image) delivery).getUri());
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", ((Delivery.Image) delivery).getName());
                JsonElementBuildersKt.put(jsonObjectBuilder, "size", Long.valueOf(((Delivery.Image) delivery).getSize()));
                String sha256 = ((Delivery.Image) delivery).getSha256();
                if (sha256 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "sha256", sha256);
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                if (!(delivery instanceof Delivery.Notice)) {
                    throw new NoWhenBranchMatchedException();
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", HistoryRead.NOTICE);
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", ((Delivery.Notice) delivery).getText());
            }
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
                throw new IllegalStateException("outbox rename failed".toString());
            }
            this.records.clear();
            this.records.putAll(linkedHashMap);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
