package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.remote.RemoteSteer;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RemoteTaskRecord.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001 B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0014\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u000bJ\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0002J\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u000b*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001e*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskRecord;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "UNREADABLE", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "getUNREADABLE", "()Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "encode", "", "state", "runId", "decode", "Lcom/wangzan101/mika/task/RemoteTaskRecord$Result;", "text", "encodeSteers", "steers", "", "Lcom/wangzan101/mika/core/remote/RemoteSteer;", "decodeSteers", "wire", "kind", "Lcom/wangzan101/mika/core/agent/FailKind;", "raw", "str", "Lkotlinx/serialization/json/JsonObject;", "key", "bool", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Boolean;", "Result", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskRecord {
    public static final RemoteTaskRecord INSTANCE = new RemoteTaskRecord();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskRecord$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RemoteTaskRecord.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final TaskState.Terminal UNREADABLE = new TaskState.Failed("The saved result of this task could not be read.", FailKind.Environment, null, 4, null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RemoteTaskRecord.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FailKind.values().length];
            try {
                iArr[FailKind.GaveUp.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FailKind.Model.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FailKind.Guard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FailKind.StepLimit.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FailKind.TokenLimit.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FailKind.TimeLimit.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FailKind.Environment.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FailKind.Interrupted.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private RemoteTaskRecord() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final TaskState.Terminal getUNREADABLE() {
        return UNREADABLE;
    }

    /* JADX INFO: compiled from: RemoteTaskRecord.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/task/RemoteTaskRecord$Result;", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "runId", "", "<init>", "(Lcom/wangzan101/mika/core/agent/TaskState$Terminal;Ljava/lang/String;)V", "getState", "()Lcom/wangzan101/mika/core/agent/TaskState$Terminal;", "getRunId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final String runId;
        private final TaskState.Terminal state;

        public static /* synthetic */ Result copy$default(Result result, TaskState.Terminal terminal, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                terminal = result.state;
            }
            if ((i & 2) != 0) {
                str = result.runId;
            }
            return result.copy(terminal, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TaskState.Terminal getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRunId() {
            return this.runId;
        }

        public final Result copy(TaskState.Terminal state, String runId) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Result(state, runId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.state, result.state) && Intrinsics.areEqual(this.runId, result.runId);
        }

        public int hashCode() {
            int iHashCode = this.state.hashCode() * 31;
            String str = this.runId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Result(state=" + this.state + ", runId=" + this.runId + ")";
        }

        public Result(TaskState.Terminal state, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.runId = str;
        }

        public /* synthetic */ Result(TaskState.Terminal terminal, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(terminal, (i & 2) != 0 ? null : str);
        }

        public final String getRunId() {
            return this.runId;
        }

        public final TaskState.Terminal getState() {
            return this.state;
        }
    }

    public static /* synthetic */ String encode$default(RemoteTaskRecord remoteTaskRecord, TaskState.Terminal terminal, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return remoteTaskRecord.encode(terminal, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit encode$lambda$5$lambda$4(TaskState.Terminal terminal, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = ((TaskState.Succeeded) terminal).getUnconfirmed().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0109 A[Catch: all -> 0x011b, TryCatch #0 {all -> 0x011b, blocks: (B:3:0x0007, B:5:0x0022, B:12:0x0037, B:15:0x0041, B:61:0x010b, B:16:0x0047, B:18:0x004f, B:20:0x0057, B:22:0x005f, B:24:0x0069, B:26:0x0070, B:28:0x0081, B:31:0x0087, B:32:0x0094, B:34:0x009a, B:36:0x00a4, B:39:0x00aa, B:42:0x00b2, B:43:0x00b6, B:46:0x00bc, B:48:0x00c3, B:50:0x00cb, B:52:0x00d2, B:53:0x00df, B:56:0x00e8, B:59:0x00f4, B:60:0x0109), top: B:70:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Result decode(String text) {
        Object objM9749constructorimpl;
        TaskState.Failed failed;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(text, "text");
        int i = 2;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            RemoteTaskRecord remoteTaskRecord = this;
            JsonElement toJsonElement = json.parseToJsonElement(text);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            JsonObject jsonObject = (JsonObject) toJsonElement;
            String str2 = str(jsonObject, "type");
            if (str2 == null) {
                failed = UNREADABLE;
            } else {
                int iHashCode = str2.hashCode();
                if (iHashCode != -1281977283) {
                    if (iHashCode != 3089282) {
                        if (iHashCode == 476588369 && str2.equals(RemoteStatus.CANCELLED)) {
                            failed = TaskState.Cancelled.INSTANCE;
                        } else {
                            failed = UNREADABLE;
                        }
                    } else if (str2.equals("done")) {
                        String str3 = str(jsonObject, TaskService.EXTRA_ANSWER);
                        if (str3 == null) {
                            return new Result(UNREADABLE, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                        }
                        Boolean bool = bool(jsonObject, "verified");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        String str4 = str(jsonObject, AppsAfterTask.KEY_NOTE);
                        Object obj = jsonObject.get("unconfirmed");
                        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                        if (jsonArray != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (JsonElement jsonElement : jsonArray) {
                                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                                String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                                if (contentOrNull != null) {
                                    arrayList2.add(contentOrNull);
                                }
                            }
                            arrayList = arrayList2;
                        } else {
                            arrayList = null;
                        }
                        List listEmptyList = arrayList == null ? CollectionsKt.emptyList() : arrayList;
                        Boolean bool2 = bool(jsonObject, "reviewed");
                        failed = new TaskState.Succeeded(str3, zBooleanValue, str4, null, listEmptyList, bool2 != null ? bool2.booleanValue() : true, 8, null);
                    } else {
                        failed = UNREADABLE;
                    }
                } else if (str2.equals("failed")) {
                    String str5 = str(jsonObject, HelperHandoff.KEY_REASON);
                    if (str5 == null) {
                        str5 = "";
                    }
                    failed = new TaskState.Failed(str5, kind(str(jsonObject, "kind")), null, 4, null);
                } else {
                    failed = UNREADABLE;
                }
            }
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(new Result(failed, str(jsonObject, "run_id")));
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Result result = new Result(UNREADABLE, str, i, objArr3 == true ? 1 : 0);
        if (kotlin.Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = result;
        }
        return (Result) objM9749constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit encodeSteers$lambda$10$lambda$9$lambda$8(RemoteSteer remoteSteer, JsonObjectBuilder addJsonObject) {
        Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
        JsonElementBuildersKt.put(addJsonObject, "messageId", remoteSteer.getMessageId());
        JsonElementBuildersKt.put(addJsonObject, "state", remoteSteer.getState());
        return Unit.INSTANCE;
    }

    public final List<RemoteSteer> decodeSteers(String text) {
        Object objM9749constructorimpl;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
            RemoteTaskRecord remoteTaskRecord = this;
            JsonElement toJsonElement = json.parseToJsonElement(text);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonArray");
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : (JsonArray) toJsonElement) {
                RemoteSteer remoteSteer = null;
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null && (str = str(jsonObject, "messageId")) != null && (str2 = str(jsonObject, "state")) != null) {
                    remoteSteer = new RemoteSteer(str, str2);
                }
                if (remoteSteer != null) {
                    arrayList.add(remoteSteer);
                }
            }
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
            objM9749constructorimpl = kotlin.Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (kotlin.Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return (List) objM9749constructorimpl;
    }

    private final String wire(FailKind kind) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return "gave_up";
            case 2:
                return ProviderStore.USE_MODEL;
            case 3:
                return "guard";
            case 4:
                return "step_limit";
            case 5:
                return "token_limit";
            case 6:
                return "time_limit";
            case 7:
                return "environment";
            case 8:
                return "interrupted";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final FailKind kind(String raw) {
        FailKind failKind;
        FailKind next;
        Iterator<FailKind> it = FailKind.getEntries().iterator();
        do {
            failKind = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(INSTANCE.wire(next), raw));
        FailKind failKind2 = next;
        if (failKind2 != null) {
            return failKind2;
        }
        for (FailKind failKind3 : FailKind.getEntries()) {
            if (Intrinsics.areEqual(failKind3.name(), raw)) {
                failKind = failKind3;
                break;
            }
        }
        FailKind failKind4 = failKind;
        return failKind4 == null ? FailKind.Environment : failKind4;
    }

    private final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private final Boolean bool(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getBooleanOrNull(jsonPrimitive);
        }
        return null;
    }

    public final String encode(final TaskState.Terminal state, String runId) {
        Intrinsics.checkNotNullParameter(state, "state");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (runId != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId);
        }
        if (state instanceof TaskState.Succeeded) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "done");
            TaskState.Succeeded succeeded = (TaskState.Succeeded) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_ANSWER, succeeded.getAnswer());
            JsonElementBuildersKt.put(jsonObjectBuilder, "verified", Boolean.valueOf(succeeded.getVerified()));
            String note = succeeded.getNote();
            if (note != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, note);
            }
            if (!succeeded.getUnconfirmed().isEmpty()) {
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "unconfirmed", new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskRecord$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RemoteTaskRecord.encode$lambda$5$lambda$4(state, (JsonArrayBuilder) obj);
                    }
                });
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "reviewed", Boolean.valueOf(succeeded.getReviewed()));
        } else if (state instanceof TaskState.Failed) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "failed");
            TaskState.Failed failed = (TaskState.Failed) state;
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, failed.getReason());
            JsonElementBuildersKt.put(jsonObjectBuilder, "kind", INSTANCE.wire(failed.getKind()));
        } else {
            if (!Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", RemoteStatus.CANCELLED);
        }
        return jsonObjectBuilder.build().toString();
    }

    public final String encodeSteers(List<RemoteSteer> steers) {
        Intrinsics.checkNotNullParameter(steers, "steers");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (final RemoteSteer remoteSteer : steers) {
            JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, new Function1() { // from class: com.wangzan101.mika.task.RemoteTaskRecord$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskRecord.encodeSteers$lambda$10$lambda$9$lambda$8(remoteSteer, (JsonObjectBuilder) obj);
                }
            });
        }
        return jsonArrayBuilder.build().toString();
    }
}
