package com.wangzan101.mika.task;

import android.content.Context;
import android.content.SharedPreferences;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: DeviceImportStore.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\r\u001a\u00020\u000bJ\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000bJ\u0015\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0015J\u0016\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/task/DeviceImportStore;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "allRecords", "", "Lcom/wangzan101/mika/task/DeviceImportRecord;", "list", TerminalActivity.EXTRA_CONVERSATION, "", "listByWorkspace", "workspaceId", "recordsFlow", "Lkotlinx/coroutines/flow/Flow;", "removeConversation", "", "removeWorkspace", "add", "record", "add$app_release", "write", DeviceImportStore.KEY, "read", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceImportStore {
    private static final String KEY = "records";
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Object lock = new Object();
    private static final MutableStateFlow<Long> changes = StateFlowKt.MutableStateFlow(0L);
    private static final Set<SharedPreferences> failed = Collections.newSetFromMap(new WeakHashMap());

    public DeviceImportStore(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    public final List<DeviceImportRecord> allRecords() {
        List<DeviceImportRecord> list;
        synchronized (lock) {
            list = read();
        }
        return list;
    }

    public final List<DeviceImportRecord> list(String conversationId) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        synchronized (lock) {
            List<DeviceImportRecord> list = read();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((DeviceImportRecord) obj).getConversationId(), conversationId)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public final List<DeviceImportRecord> listByWorkspace(String workspaceId) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(workspaceId, "workspaceId");
        synchronized (lock) {
            List<DeviceImportRecord> list = read();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((DeviceImportRecord) obj).getWorkspaceId(), workspaceId)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public final Flow<List<DeviceImportRecord>> recordsFlow() {
        final MutableStateFlow<Long> mutableStateFlow = changes;
        return (Flow) new Flow<List<? extends DeviceImportRecord>>() { // from class: com.wangzan101.mika.task.DeviceImportStore$recordsFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceImportStore$recordsFlow$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ DeviceImportStore this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceImportStore$recordsFlow$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.task.DeviceImportStore$recordsFlow$$inlined$map$1$2", f = "DeviceImportStore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, DeviceImportStore deviceImportStore) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = deviceImportStore;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ((Number) obj).longValue();
                        List<DeviceImportRecord> listAllRecords = this.this$0.allRecords();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(listAllRecords, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends DeviceImportRecord>> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final void removeConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        synchronized (lock) {
            List<DeviceImportRecord> list = read();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((DeviceImportRecord) obj).getConversationId(), conversationId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() != list.size()) {
                write(arrayList2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeWorkspace(String workspaceId) {
        Intrinsics.checkNotNullParameter(workspaceId, "workspaceId");
        synchronized (lock) {
            List<DeviceImportRecord> list = read();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((DeviceImportRecord) obj).getWorkspaceId(), workspaceId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() != list.size()) {
                write(arrayList2);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void add$app_release(DeviceImportRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        synchronized (lock) {
            write(CollectionsKt.plus((Collection<? extends DeviceImportRecord>) read(), record));
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void write(List<DeviceImportRecord> records) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "schemaVersion", (Number) 1);
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (DeviceImportRecord deviceImportRecord : records) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "id", deviceImportRecord.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder2, TerminalActivity.EXTRA_CONVERSATION, deviceImportRecord.getConversationId());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "sourcePath", deviceImportRecord.getSourcePath());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "workspacePath", deviceImportRecord.getWorkspacePath());
            JsonElementBuildersKt.put(jsonObjectBuilder2, "size", Long.valueOf(deviceImportRecord.getSize()));
            JsonElementBuildersKt.put(jsonObjectBuilder2, "importedAt", Long.valueOf(deviceImportRecord.getImportedAt()));
            if (!Intrinsics.areEqual(deviceImportRecord.getWorkspaceId(), deviceImportRecord.getConversationId())) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "workspaceId", deviceImportRecord.getWorkspaceId());
            }
            Long sourceModifiedSeconds = deviceImportRecord.getSourceModifiedSeconds();
            if (sourceModifiedSeconds != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "sourceModifiedSeconds", Long.valueOf(sourceModifiedSeconds.longValue()));
            }
            Long sourceModifiedNanos = deviceImportRecord.getSourceModifiedNanos();
            if (sourceModifiedNanos != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "sourceModifiedNanos", Long.valueOf(sourceModifiedNanos.longValue()));
            }
            jsonArrayBuilder.add(jsonObjectBuilder2.build());
        }
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put(KEY, jsonArrayBuilder.build());
        try {
            if (!this.prefs.edit().putString(KEY, jsonObjectBuilder.build().toString()).commit()) {
                failed.add(this.prefs);
                throw new IllegalStateException("Could not save device import record");
            }
            MutableStateFlow<Long> mutableStateFlow = changes;
            mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
        } catch (Exception e) {
            failed.add(this.prefs);
            throw new IllegalStateException("Could not save device import record", e);
        }
    }

    private final List<DeviceImportRecord> read() {
        JsonPrimitive jsonPrimitive;
        String contentOrNull;
        JsonPrimitive jsonPrimitive2;
        JsonPrimitive jsonPrimitive3;
        if (failed.contains(this.prefs)) {
            throw new IllegalStateException("Device import records could not be saved; restart to reload them".toString());
        }
        String string = this.prefs.getString(KEY, null);
        if (string == null) {
            return CollectionsKt.emptyList();
        }
        JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(string));
        if (JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "schemaVersion"))) != 1) {
            throw new IllegalStateException("Unsupported device import schema".toString());
        }
        JsonArray jsonArray = JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(jsonObject, KEY));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonObject jsonObject2 = JsonElementKt.getJsonObject(it.next());
            JsonObject jsonObject3 = jsonObject2;
            String content = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, TerminalActivity.EXTRA_CONVERSATION)).getContent();
            String content2 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "id")).getContent();
            String content3 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "sourcePath")).getContent();
            String content4 = JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "workspacePath")).getContent();
            long j = JsonElementKt.getLong(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "size")));
            long j2 = JsonElementKt.getLong(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject3, "importedAt")));
            JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "sourceModifiedSeconds");
            Long lValueOf = (jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : Long.valueOf(JsonElementKt.getLong(jsonPrimitive3));
            JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "sourceModifiedNanos");
            Long lValueOf2 = (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null) ? null : Long.valueOf(JsonElementKt.getLong(jsonPrimitive2));
            JsonElement jsonElement3 = (JsonElement) jsonObject2.get((Object) "workspaceId");
            arrayList.add(new DeviceImportRecord(content2, content, content3, content4, j, j2, lValueOf, lValueOf2, (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? content : contentOrNull));
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: DeviceImportStore.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\n\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0018\u00010\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/task/DeviceImportStore$Companion;", "", "<init>", "()V", "KEY", "", "lock", "changes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "failed", "", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "", "get", "Lcom/wangzan101/mika/task/DeviceImportStore;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DeviceImportStore get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("device_imports", 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new DeviceImportStore(sharedPreferences);
        }
    }
}
