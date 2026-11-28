package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.device.DeviceAccess;
import com.wangzan101.mika.core.device.DeviceAccessJsonKt;
import com.wangzan101.mika.core.device.DeviceAccessResult;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RemoteTaskApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\b\u0018\u0000 42\u00020\u0001:\u000234B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J \u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J!\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001eH\u0002¢\u0006\u0002\u0010\u001fJ$\u0010\b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0016H\u0002J\u001e\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050#H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020\u0005H\u0002J\u001f\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010(J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010)\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u0005H\u0002J\u001a\u00101\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u00102\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskApi;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/core/remote/RemoteTaskService;", "serverVersion", "", "device", "Lcom/wangzan101/mika/core/device/DeviceAccess;", "history", "Lcom/wangzan101/mika/core/remote/RemoteHistory;", "companion", "", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTaskService;Ljava/lang/String;Lcom/wangzan101/mika/core/device/DeviceAccess;Lcom/wangzan101/mika/core/remote/RemoteHistory;Z)V", "handle", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "req", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "route", "export", "id", SearchIntents.EXTRA_QUERY, "", "fileAccess", "Lcom/wangzan101/mika/core/remote/RemoteTaskFiles;", "upload", "action", "fileIO", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "body", "Lkotlinx/serialization/json/JsonObject;", "allowed", "", "string", "key", "integer", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "method", "", "expected", "wrongMethod", "", "allow", "invalid", "message", "ok", NotificationCompat.CATEGORY_STATUS, "ApiError", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex EXPORT_PATH;
    private static final Regex HISTORY_ID;
    private static final Regex ID;
    private static final Regex RESULT;
    public static final String ROOT = "/api/v1";
    private static final Regex SPAN_ID;
    private static final Regex UPLOAD;
    private final boolean companion;
    private final DeviceAccess device;
    private final RemoteHistory history;
    private final String serverVersion;
    private final RemoteTaskService service;

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RemoteTaskError.Code.values().length];
            try {
                iArr[RemoteTaskError.Code.INVALID_ARGUMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteTaskError.Code.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RemoteTaskError.Code.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RemoteTaskError.Code.CONFLICT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RemoteTaskError.Code.UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RemoteTaskApi(RemoteTaskService service, String serverVersion, DeviceAccess deviceAccess, RemoteHistory remoteHistory, boolean z) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        this.service = service;
        this.serverVersion = serverVersion;
        this.device = deviceAccess;
        this.history = remoteHistory;
        this.companion = z;
    }

    public /* synthetic */ RemoteTaskApi(RemoteTaskService remoteTaskService, String str, DeviceAccess deviceAccess, RemoteHistory remoteHistory, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTaskService, str, (i & 4) != 0 ? null : deviceAccess, (i & 8) != 0 ? null : remoteHistory, (i & 16) != 0 ? false : z);
    }

    public final HttpResponse handle(HttpRequest req) {
        int i;
        Intrinsics.checkNotNullParameter(req, "req");
        try {
            String strHeader = req.header("accept");
            if (strHeader != null) {
                String lowerCase = strHeader.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    boolean z = false;
                    boolean z2 = StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/json", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "*/*", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/*", false, 2, (Object) null);
                    if (EXPORT_PATH.matches(req.getPath()) && StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/x-ndjson", false, 2, (Object) null)) {
                        z = true;
                    }
                    if (!z2 && !z) {
                        throw new ApiError(406, "not_acceptable", "Accept must include application/json", null, 8, null);
                    }
                }
            }
            return route(req);
        } catch (ApiError e) {
            Companion companion = INSTANCE;
            int status = e.getStatus();
            String code = e.getCode();
            String message = e.getMessage();
            return companion.error(status, code, message != null ? message : "", e.getHeaders());
        } catch (RemoteTaskError e2) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[e2.getCode().ordinal()];
            if (i2 == 1) {
                i = 400;
            } else if (i2 == 2) {
                i = 404;
            } else if (i2 == 3) {
                i = 410;
            } else if (i2 == 4) {
                i = 409;
            } else {
                if (i2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                i = 503;
            }
            int i3 = i;
            Companion companion2 = INSTANCE;
            String lowerCase2 = e2.getCode().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            String message2 = e2.getMessage();
            return Companion.error$default(companion2, i3, lowerCase2, message2 == null ? "" : message2, null, 8, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse route(HttpRequest req) throws ApiError {
        int size;
        final ArrayList arrayListEmptyList;
        String content;
        Long longOrNull;
        Object next;
        Map<String, String> mapQuery = query(req);
        MatchResult matchResultMatchEntire = UPLOAD.matchEntire(req.getPath());
        if (matchResultMatchEntire != null) {
            if (mapQuery.isEmpty()) {
                return upload(req, matchResultMatchEntire.getGroupValues().get(1), matchResultMatchEntire.getGroupValues().get(2));
            }
            invalid("Uploads do not accept query parameters");
            throw new KotlinNothingValueException();
        }
        MatchResult matchResultMatchEntire2 = RESULT.matchEntire(req.getPath());
        final String strString = null;
        if (matchResultMatchEntire2 != null) {
            method(req, "GET");
            if (!Intrinsics.areEqual(mapQuery.keySet(), SetsKt.setOf("offset"))) {
                invalid("An offset is required");
                throw new KotlinNothingValueException();
            }
            String str = mapQuery.get("offset");
            if (str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) {
                invalid("Invalid file offset");
                throw new KotlinNothingValueException();
            }
            final long jLongValue = longOrNull.longValue();
            MatchResult.Destructured destructured = matchResultMatchEntire2.getDestructured();
            final String str2 = destructured.getMatch().getGroupValues().get(1);
            String str3 = destructured.getMatch().getGroupValues().get(2);
            final RemoteTaskFiles remoteTaskFilesFileAccess = fileAccess();
            Iterator<T> it = this.service.get(str2).getFiles().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskFile) next).getId(), str3));
            final TaskFile taskFile = (TaskFile) next;
            if (taskFile == null) {
                throw new ApiError(404, WorkspaceFileGate.FILE_NOT_FOUND, "No such file in this task", null, 8, null);
            }
            if (0 > jLongValue || jLongValue > taskFile.getSize()) {
                invalid("Invalid file offset");
                throw new KotlinNothingValueException();
            }
            byte[] bArr = (byte[]) fileIO(new Function0() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return remoteTaskFilesFileAccess.read(str2, taskFile, jLongValue);
                }
            });
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "offset", Long.valueOf(jLongValue));
            JsonElementBuildersKt.put(jsonObjectBuilder, McpCategory.DATA, Base64.getEncoder().encodeToString(bArr));
            return ok$default(this, jsonObjectBuilder.build(), 0, 2, null);
        }
        if (StringsKt.startsWith$default(req.getPath(), "/api/v1/history/", false, 2, (Object) null)) {
            return history(req, mapQuery);
        }
        if (!Intrinsics.areEqual(req.getPath(), "/api/v1/tasks") && !EXPORT_PATH.matches(req.getPath()) && !mapQuery.isEmpty()) {
            invalid("This endpoint accepts no query parameters");
            throw new KotlinNothingValueException();
        }
        if (Intrinsics.areEqual(req.getPath(), ROOT)) {
            method(req, "GET");
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "api_version", (Number) 1);
            JsonElementBuildersKt.put(jsonObjectBuilder2, "server_version", this.serverVersion);
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder2, "capabilities", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.route$lambda$8$lambda$6(this.f$0, (JsonArrayBuilder) obj);
                }
            });
            RemoteHistory remoteHistory = this.history;
            if (remoteHistory != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "history_enabled", Boolean.valueOf(remoteHistory.getEnabled()));
            }
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder2, "limits", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.route$lambda$8$lambda$7((JsonObjectBuilder) obj);
                }
            });
            return ok$default(this, jsonObjectBuilder2.build(), 0, 2, null);
        }
        if (Intrinsics.areEqual(req.getPath(), "/api/v1/device")) {
            method(req, "GET");
            DeviceAccess deviceAccess = this.device;
            if (deviceAccess != null) {
                return ok$default(this, (JsonObject) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass4(deviceAccess, null), 1, null), 0, 2, null);
            }
            throw new ApiError(503, "device_unavailable", "Device state is unavailable", null, 8, null);
        }
        if (Intrinsics.areEqual(req.getPath(), "/api/v1/tasks")) {
            String method = req.getMethod();
            int iIntValue = 10;
            if (Intrinsics.areEqual(method, "GET")) {
                Set<String> setKeySet = mapQuery.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator<T> it2 = setKeySet.iterator();
                    while (it2.hasNext()) {
                        if (!SetsKt.setOf((Object[]) new String[]{"limit", "before"}).contains((String) it2.next())) {
                            invalid("Only limit and before are supported");
                            throw new KotlinNothingValueException();
                        }
                    }
                }
                String str4 = mapQuery.get("limit");
                if (str4 != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(str4);
                    if (intOrNull == null) {
                        invalid("limit must be an integer");
                        throw new KotlinNothingValueException();
                    }
                    iIntValue = intOrNull.intValue();
                }
                final RemoteTaskPage remoteTaskPagePage = this.service.page(iIntValue, mapQuery.get("before"));
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder3, "tasks", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RemoteTaskApi.route$lambda$14$lambda$12(remoteTaskPagePage, (JsonArrayBuilder) obj);
                    }
                });
                String nextBefore = remoteTaskPagePage.getNextBefore();
                if (nextBefore != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "next_before", nextBefore);
                }
                return ok$default(this, jsonObjectBuilder3.build(), 0, 2, null);
            }
            if (!Intrinsics.areEqual(method, "POST")) {
                wrongMethod("GET, POST");
                throw new KotlinNothingValueException();
            }
            if (!mapQuery.isEmpty()) {
                invalid("Task submission accepts no query parameters");
                throw new KotlinNothingValueException();
            }
            final JsonObject jsonObjectBody = body(req, SetsKt.setOf((Object[]) new String[]{TaskService.EXTRA_GOAL, TaskService.EXTRA_CONVERSATION, "attachments", "request_id"}));
            JsonElement jsonElement = (JsonElement) jsonObjectBody.get("attachments");
            if (jsonElement != null) {
                JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null;
                if (jsonArray == null) {
                    invalid("attachments must be an array");
                    throw new KotlinNothingValueException();
                }
                JsonArray jsonArray2 = jsonArray;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
                for (JsonElement jsonElement2 : jsonArray2) {
                    JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                    if (jsonPrimitive != null) {
                        if (!jsonPrimitive.getIsString()) {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
                            arrayList.add(content);
                        }
                    }
                    invalid("Expected upload IDs");
                    throw new KotlinNothingValueException();
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            if (jsonObjectBody.containsKey((Object) "request_id") && (strString = string(jsonObjectBody, "request_id")) == null) {
                strString = "";
            }
            return ok(RemoteStatus.INSTANCE.describe((RemoteTask) fileIO(new Function0() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RemoteTaskApi.route$lambda$18(this.f$0, jsonObjectBody, strString, arrayListEmptyList);
                }
            })), 201);
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(req.getPath(), (CharSequence) "/api/v1/tasks/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!StringsKt.startsWith$default(req.getPath(), "/api/v1/tasks/", false, 2, (Object) null) || 1 > (size = listSplit$default.size()) || size >= 3 || !ID.matches((CharSequence) listSplit$default.get(0))) {
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        String str5 = (String) listSplit$default.get(0);
        if (listSplit$default.size() == 1) {
            method(req, "GET");
            return ok$default(this, RemoteStatus.INSTANCE.describe(this.service.get(str5)), 0, 2, null);
        }
        String str6 = (String) listSplit$default.get(1);
        switch (str6.hashCode()) {
            case -1412808770:
                if (str6.equals(TaskService.EXTRA_ANSWER)) {
                    method(req, "POST");
                    JsonObject jsonObjectBody2 = body(req, SetsKt.setOf("text"));
                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                    RemoteTaskService remoteTaskService = this.service;
                    String strString2 = string(jsonObjectBody2, "text");
                    JsonElementBuildersKt.put(jsonObjectBuilder4, "task_id", remoteTaskService.answer(str5, strString2 != null ? strString2 : ""));
                    JsonElementBuildersKt.put(jsonObjectBuilder4, HelperHandoff.KEY_ACCEPTED, (Boolean) true);
                    return ok$default(this, jsonObjectBuilder4.build(), 0, 2, null);
                }
                break;
            case -1367724422:
                if (str6.equals("cancel")) {
                    method(req, "POST");
                    body(req, SetsKt.emptySet());
                    RemoteCancellation remoteCancellationCancel = this.service.cancel(str5);
                    JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder5, "task_id", remoteCancellationCancel.getTaskId());
                    JsonElementBuildersKt.put(jsonObjectBuilder5, HelperHandoff.KEY_ACCEPTED, Boolean.valueOf(remoteCancellationCancel.getAccepted()));
                    String status = remoteCancellationCancel.getStatus();
                    if (status != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder5, NotificationCompat.CATEGORY_STATUS, status);
                    }
                    return ok(jsonObjectBuilder5.build(), remoteCancellationCancel.getAccepted() ? 202 : 200);
                }
                break;
            case -1289153612:
                if (str6.equals("export")) {
                    return export(req, str5, mapQuery);
                }
                break;
            case 3641717:
                if (str6.equals("wait")) {
                    method(req, "POST");
                    RemoteWait remoteWait = (RemoteWait) BuildersKt__BuildersKt.runBlocking$default(null, new RemoteTaskApi$route$r$1(this, str5, body(req, SetsKt.setOf("timeout_s")), null), 1, null);
                    JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                    for (Map.Entry<String, JsonElement> entry : RemoteStatus.INSTANCE.describe(remoteWait.getTask()).entrySet()) {
                        jsonObjectBuilder6.put(entry.getKey(), entry.getValue());
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder6, "changed", Boolean.valueOf(remoteWait.getChanged()));
                    return ok$default(this, jsonObjectBuilder6.build(), 0, 2, null);
                }
                break;
            case 109760977:
                if (str6.equals("steer")) {
                    method(req, "POST");
                    JsonObject jsonObjectBody3 = body(req, SetsKt.setOf("text"));
                    RemoteTaskService remoteTaskService2 = this.service;
                    String strString3 = string(jsonObjectBody3, "text");
                    RemoteSteerReceipt remoteSteerReceiptSteer = remoteTaskService2.steer(str5, strString3 != null ? strString3 : "");
                    JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder7, "task_id", remoteSteerReceiptSteer.getTaskId());
                    JsonElementBuildersKt.put(jsonObjectBuilder7, TaskService.EXTRA_MESSAGE_ID, remoteSteerReceiptSteer.getMessageId());
                    JsonElementBuildersKt.put(jsonObjectBuilder7, HelperHandoff.KEY_ACCEPTED, (Boolean) true);
                    return ok(jsonObjectBuilder7.build(), 202);
                }
                break;
        }
        throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$8$lambda$6(RemoteTaskApi remoteTaskApi, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonElementBuildersKt.add(putJsonArray, "tasks");
        JsonElementBuildersKt.add(putJsonArray, "task_steer");
        JsonElementBuildersKt.add(putJsonArray, "task_recovery");
        if (remoteTaskApi.device != null) {
            JsonElementBuildersKt.add(putJsonArray, "device_state");
        }
        if (remoteTaskApi.service.getFileAccess() != null) {
            JsonElementBuildersKt.add(putJsonArray, "task_files");
        }
        if (remoteTaskApi.service.getExportEnabled()) {
            JsonElementBuildersKt.add(putJsonArray, "run_export");
        }
        if (remoteTaskApi.history != null) {
            JsonElementBuildersKt.add(putJsonArray, "history");
        }
        if (remoteTaskApi.companion) {
            JsonElementBuildersKt.add(putJsonArray, "conversations");
            JsonElementBuildersKt.add(putJsonArray, "running");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$8$lambda$7(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "max_wait_s", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "max_goal", (Number) 4000);
        JsonElementBuildersKt.put(putJsonObject, "max_answer", (Number) 2000);
        JsonElementBuildersKt.put(putJsonObject, "max_steer", (Number) 4000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.remote.RemoteTaskApi$route$4, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.remote.RemoteTaskApi$route$4", f = "RemoteTaskApi.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ DeviceAccess $access;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(DeviceAccess deviceAccess, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$access = deviceAccess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$access, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$access.state(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return DeviceAccessJsonKt.toJson((DeviceAccessResult) obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$14$lambda$12(RemoteTaskPage remoteTaskPage, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = remoteTaskPage.getTasks().iterator();
        while (it.hasNext()) {
            putJsonArray.add(RemoteStatus.INSTANCE.describe((RemoteTask) it.next()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTask route$lambda$18(RemoteTaskApi remoteTaskApi, JsonObject jsonObject, String str, List list) throws ApiError {
        RemoteTaskService remoteTaskService = remoteTaskApi.service;
        String strString = remoteTaskApi.string(jsonObject, TaskService.EXTRA_GOAL);
        if (strString == null) {
            strString = "";
        }
        return remoteTaskService.start(strString, remoteTaskApi.string(jsonObject, TaskService.EXTRA_CONVERSATION), str, list);
    }

    private final HttpResponse export(HttpRequest req, String id, Map<String, String> query) throws ApiError {
        boolean z;
        if (!this.service.getExportEnabled()) {
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        method(req, "GET");
        Set<String> setKeySet = query.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual((String) it.next(), "events")) {
                    invalid("Only events is supported");
                    throw new KotlinNothingValueException();
                }
            }
        }
        String str = query.get("events");
        if (str == null) {
            z = false;
        } else {
            if (!Intrinsics.areEqual(str, "jsonl")) {
                invalid("events must be jsonl");
                throw new KotlinNothingValueException();
            }
            z = true;
        }
        RunRecordExport.Payload payloadExport = this.service.export(id);
        if (!z) {
            return ok$default(this, payloadExport.getJson(), 0, 2, null);
        }
        return HttpResponse.INSTANCE.json(200, payloadExport.getJsonl(), MapsKt.mapOf(TuplesKt.to("Content-Type", "application/x-ndjson; charset=utf-8")));
    }

    private final RemoteTaskFiles fileAccess() throws ApiError {
        RemoteTaskFiles fileAccess = this.service.getFileAccess();
        if (fileAccess != null) {
            return fileAccess;
        }
        throw new ApiError(404, "unsupported", "Task files are unavailable", null, 8, null);
    }

    private final HttpResponse upload(HttpRequest req, final String id, String action) throws ApiError {
        method(req, "POST");
        final RemoteUploads uploads = fileAccess().getUploads();
        if (id.length() == 0) {
            JsonObject jsonObjectBody = body(req, SetsKt.setOf((Object[]) new String[]{"name", "size"}));
            final String strString = string(jsonObjectBody, "name");
            if (strString == null) {
                invalid("A file name is required");
                throw new KotlinNothingValueException();
            }
            Integer numInteger = integer(jsonObjectBody, "size");
            if (numInteger == null) {
                invalid("A file size is required");
                throw new KotlinNothingValueException();
            }
            final int iIntValue = numInteger.intValue();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "upload_id", (String) fileIO(new Function0() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RemoteTaskApi.upload$lambda$27$lambda$26(uploads, strString, iIntValue);
                }
            }));
            return ok(jsonObjectBuilder.build(), 201);
        }
        if (action.length() > 0) {
            body(req, SetsKt.emptySet());
            uploads.discard(id);
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "discarded", (Boolean) true);
            return ok$default(this, jsonObjectBuilder2.build(), 0, 2, null);
        }
        JsonObject jsonObjectBody2 = body(req, SetsKt.setOf((Object[]) new String[]{"offset", McpCategory.DATA}));
        Integer numInteger2 = integer(jsonObjectBody2, "offset");
        if (numInteger2 == null) {
            invalid("An offset is required");
            throw new KotlinNothingValueException();
        }
        final int iIntValue2 = numInteger2.intValue();
        String strString2 = string(jsonObjectBody2, McpCategory.DATA);
        if (strString2 == null) {
            invalid("A file chunk is required");
            throw new KotlinNothingValueException();
        }
        try {
            final byte[] bArrDecode = Base64.getDecoder().decode(strString2);
            long jLongValue = ((Number) fileIO(new Function0() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(RemoteTaskApi.upload$lambda$29(uploads, id, iIntValue2, bArrDecode));
                }
            })).longValue();
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "next_offset", Long.valueOf(jLongValue));
            return ok$default(this, jsonObjectBuilder3.build(), 0, 2, null);
        } catch (IllegalArgumentException unused) {
            invalid("Invalid file chunk");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String upload$lambda$27$lambda$26(RemoteUploads remoteUploads, String str, int i) {
        return remoteUploads.create(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long upload$lambda$29(RemoteUploads remoteUploads, String str, int i, byte[] bArr) {
        Intrinsics.checkNotNull(bArr);
        return remoteUploads.append(str, i, bArr);
    }

    private final <T> T fileIO(Function0<? extends T> block) throws ApiError {
        try {
            return block.invoke();
        } catch (IOException unused) {
            throw new ApiError(409, "file_unavailable", "The file could not be read or stored on the phone", null, 8, null);
        }
    }

    private final HttpResponse history(HttpRequest req, Map<String, String> query) throws ApiError {
        int iIntValue;
        int iIntValue2;
        JsonObject jsonObjectBody;
        method(req, "GET");
        RemoteHistory remoteHistory = this.history;
        if (remoteHistory == null) {
            throw new ApiError(404, "not_found", "History is not supported by this phone", null, 8, null);
        }
        if (!remoteHistory.getEnabled()) {
            throw new ApiError(403, "history_disabled", "Allow history viewing in Connect a computer on the phone", null, 8, null);
        }
        Set<String> setKeySet = query.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!SetsKt.setOf((Object[]) new String[]{"offset", "limit"}).contains((String) it.next())) {
                    invalid("Only offset and limit are supported");
                    throw new KotlinNothingValueException();
                }
            }
        }
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(req.getPath(), (CharSequence) "/api/v1/history/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (Intrinsics.areEqual(CollectionsKt.firstOrNull(listSplit$default), "conversations")) {
            List listDrop = CollectionsKt.drop(listSplit$default, 1);
            if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                Iterator it2 = listDrop.iterator();
                while (it2.hasNext()) {
                    if (HISTORY_ID.matches((String) it2.next())) {
                    }
                }
            }
            boolean z = listSplit$default.size() == 6 && Intrinsics.areEqual(listSplit$default.get(2), "runs") && Intrinsics.areEqual(listSplit$default.get(4), "bodies");
            int i = z ? 3000 : 50;
            String str = query.get("offset");
            if (str != null) {
                Integer intOrNull = StringsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    invalid("offset must be an integer");
                    throw new KotlinNothingValueException();
                }
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            String str2 = query.get("limit");
            if (str2 != null) {
                Integer intOrNull2 = StringsKt.toIntOrNull(str2);
                if (intOrNull2 == null) {
                    invalid("limit must be an integer");
                    throw new KotlinNothingValueException();
                }
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = z ? i : 20;
            }
            if (iIntValue < 0 || iIntValue > Integer.MAX_VALUE - i || 1 > iIntValue2 || iIntValue2 > i) {
                invalid("Invalid page bounds");
                throw new KotlinNothingValueException();
            }
            try {
                if (listSplit$default.size() == 1) {
                    jsonObjectBody = remoteHistory.conversations(iIntValue, iIntValue2);
                } else if (listSplit$default.size() == 2) {
                    jsonObjectBody = remoteHistory.turns((String) listSplit$default.get(1), iIntValue, iIntValue2);
                } else if (listSplit$default.size() == 4 && Intrinsics.areEqual(listSplit$default.get(2), "runs")) {
                    jsonObjectBody = remoteHistory.run((String) listSplit$default.get(1), (String) listSplit$default.get(3), iIntValue, iIntValue2);
                } else {
                    if (!z || !SPAN_ID.matches((CharSequence) listSplit$default.get(5))) {
                        throw new ApiError(404, "not_found", "No such history endpoint", null, 8, null);
                    }
                    jsonObjectBody = remoteHistory.body((String) listSplit$default.get(1), (String) listSplit$default.get(3), (String) listSplit$default.get(5), iIntValue, iIntValue2);
                }
                if (jsonObjectBody == null) {
                    throw new ApiError(404, "not_found", "The conversation, run or request is no longer available", null, 8, null);
                }
                if (!remoteHistory.getEnabled()) {
                    throw new ApiError(403, "history_disabled", "History viewing was turned off on the phone", null, 8, null);
                }
                return ok$default(this, jsonObjectBody, 0, 2, null);
            } catch (IOException unused) {
                throw new ApiError(503, "history_unavailable", "This record could not be read; try again", null, 8, null);
            }
        }
        throw new ApiError(404, "not_found", "No such history endpoint", null, 8, null);
    }

    private final JsonObject body(HttpRequest req, Set<String> allowed) throws ApiError {
        String lowerCase;
        Object objM9749constructorimpl;
        String strSubstringBefore$default;
        String string;
        String strHeader = req.header("content-type");
        if (strHeader == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strHeader, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (!Intrinsics.areEqual(lowerCase, "application/json")) {
            throw new ApiError(415, "unsupported_media_type", "Content-Type must be application/json", null, 8, null);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            RemoteTaskApi remoteTaskApi = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(new String(req.getBody(), Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonObject jsonObject = objM9749constructorimpl instanceof JsonObject ? (JsonObject) objM9749constructorimpl : null;
        if (jsonObject == null) {
            invalid("Body must be a JSON object");
            throw new KotlinNothingValueException();
        }
        Set<String> setKeySet = jsonObject.keySet();
        if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!allowed.contains((String) it.next())) {
                    invalid("Unsupported request fields");
                    throw new KotlinNothingValueException();
                }
            }
        }
        return jsonObject;
    }

    private final String string(JsonObject body, String key) throws ApiError {
        JsonElement jsonElement = (JsonElement) body.get((Object) key);
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            invalid(key + " must be a string");
            throw new KotlinNothingValueException();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        if (jsonPrimitive.getIsString()) {
            return jsonPrimitive.getContent();
        }
        invalid(key + " must be a string");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer integer(JsonObject body, String key) throws ApiError {
        JsonElement jsonElement = (JsonElement) body.get((Object) key);
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            invalid(key + " must be an integer");
            throw new KotlinNothingValueException();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        if (jsonPrimitive.getIsString()) {
            invalid(key + " must be an integer");
            throw new KotlinNothingValueException();
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull != null) {
            return Integer.valueOf(intOrNull.intValue());
        }
        invalid(key + " must be an integer");
        throw new KotlinNothingValueException();
    }

    private final Map<String, String> query(HttpRequest req) throws ApiError {
        if (req.getQuery().length() == 0) {
            return MapsKt.emptyMap();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) req.getQuery(), new char[]{Typography.amp}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it.next(), new char[]{'='}, false, 2, 2, (Object) null);
            if (listSplit$default2.size() != 2) {
                invalid("Malformed query");
                throw new KotlinNothingValueException();
            }
            try {
                arrayList.add(TuplesKt.to(URLDecoder.decode((String) listSplit$default2.get(0), "UTF-8"), URLDecoder.decode((String) listSplit$default2.get(1), "UTF-8")));
            } catch (IllegalArgumentException unused) {
                invalid("Malformed query");
                throw new KotlinNothingValueException();
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add((String) ((Pair) it2.next()).getFirst());
        }
        if (CollectionsKt.distinct(arrayList4).size() == arrayList2.size()) {
            return MapsKt.toMap(arrayList3);
        }
        invalid("Duplicate query parameter");
        throw new KotlinNothingValueException();
    }

    private final void method(HttpRequest req, String expected) throws ApiError {
        if (Intrinsics.areEqual(req.getMethod(), expected)) {
            return;
        }
        wrongMethod(expected);
        throw new KotlinNothingValueException();
    }

    private final Void wrongMethod(String allow) throws ApiError {
        throw new ApiError(405, "method_not_allowed", "Method not allowed", MapsKt.mapOf(TuplesKt.to("Allow", allow)));
    }

    private final Void invalid(String message) throws ApiError {
        throw new ApiError(400, "invalid_argument", message, null, 8, null);
    }

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\t\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskApi$ApiError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_STATUS, "", "code", "", "message", "headers", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getStatus", "()I", "getCode", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ApiError extends Exception {
        private final String code;
        private final Map<String, String> headers;
        private final int status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApiError(int i, String code, String message, Map<String, String> headers) {
            super(message);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.status = i;
            this.code = code;
            this.headers = headers;
        }

        public /* synthetic */ ApiError(int i, String str, String str2, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, (i2 & 8) != 0 ? MapsKt.emptyMap() : map);
        }

        public final String getCode() {
            return this.code;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    private final HttpResponse ok(JsonObject body, int status) {
        return HttpResponse.Companion.json$default(HttpResponse.INSTANCE, status, body.toString(), null, 4, null);
    }

    static /* synthetic */ HttpResponse ok$default(RemoteTaskApi remoteTaskApi, JsonObject jsonObject, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 200;
        }
        return remoteTaskApi.ok(jsonObject, i);
    }

    /* JADX INFO: compiled from: RemoteTaskApi.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/remote/RemoteTaskApi$Companion;", "", "<init>", "()V", "ROOT", "", "ID", "Lkotlin/text/Regex;", "EXPORT_PATH", "UPLOAD", "RESULT", "HISTORY_ID", "SPAN_ID", "error", "Lcom/wangzan101/mika/core/remote/HttpResponse;", NotificationCompat.CATEGORY_STATUS, "", "code", "message", "headers", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse error$default(Companion companion, int i, String str, String str2, Map map, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.error(i, str, str2, map);
        }

        public final HttpResponse error(int status, final String code, final String message, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "error", new Function1() { // from class: com.wangzan101.mika.core.remote.RemoteTaskApi$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemoteTaskApi.Companion.error$lambda$1$lambda$0(code, message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return companion.json(status, jsonObjectBuilder.build().toString(), headers);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit error$lambda$1$lambda$0(String str, String str2, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", str);
            JsonElementBuildersKt.put(putJsonObject, "message", str2);
            return Unit.INSTANCE;
        }
    }

    static {
        Regex regex = new Regex("[A-Za-z0-9_-]+");
        ID = regex;
        EXPORT_PATH = new Regex("/api/v1/tasks/" + regex + "/export");
        UPLOAD = new Regex("/api/v1/uploads(?:/([A-Za-z0-9_-]+)(/discard)?)?");
        RESULT = new Regex("/api/v1/tasks/(" + regex + ")/files/(" + regex + ")");
        HISTORY_ID = new Regex("[A-Za-z0-9_-]{1,80}");
        SPAN_ID = new Regex("[a-f0-9]{16}");
    }
}
