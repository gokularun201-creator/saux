package com.wangzan101.mika.core.remote;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: CompanionApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0002J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u00172\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/remote/CompanionApi;", "", "companion", "Lcom/wangzan101/mika/core/remote/RemoteCompanion;", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteCompanion;)V", "handle", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "req", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "route", "positive", "", "raw", "", "nonNegative", "method", "", "expected", "invalid", "", "message", SearchIntents.EXTRA_QUERY, "", "ok", "body", "Lkotlinx/serialization/json/JsonObject;", "ApiError", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompanionApi {
    public static final String CONVERSATIONS = "/api/v1/conversations";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex ID = new Regex("[A-Za-z0-9_-]+");
    public static final String RUNNING = "/api/v1/running";
    private final RemoteCompanion companion;

    public CompanionApi(RemoteCompanion companion) {
        Intrinsics.checkNotNullParameter(companion, "companion");
        this.companion = companion;
    }

    public final HttpResponse handle(HttpRequest req) {
        Intrinsics.checkNotNullParameter(req, "req");
        try {
            String strHeader = req.header("accept");
            if (strHeader != null) {
                String lowerCase = strHeader.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/json", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "*/*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "application/*", false, 2, (Object) null)) {
                    throw new ApiError(406, "not_acceptable", "Accept must include application/json", null, 8, null);
                }
            }
            return route(req);
        } catch (ApiError e) {
            RemoteTaskApi.Companion companion = RemoteTaskApi.INSTANCE;
            int status = e.getStatus();
            String code = e.getCode();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            String allow = e.getAllow();
            Map<String, String> mapMapOf = allow != null ? MapsKt.mapOf(TuplesKt.to("Allow", allow)) : null;
            if (mapMapOf == null) {
                mapMapOf = MapsKt.emptyMap();
            }
            return companion.error(status, code, message, mapMapOf);
        }
    }

    private final HttpResponse route(HttpRequest req) throws ApiError {
        Map<String, String> mapQuery = query(req);
        if (Intrinsics.areEqual(req.getPath(), CONVERSATIONS)) {
            method(req, "GET");
            Set<String> setKeySet = mapQuery.keySet();
            if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual((String) it.next(), "limit")) {
                        invalid("Only limit is supported");
                        throw new KotlinNothingValueException();
                    }
                }
            }
            String str = mapQuery.get("limit");
            final int iPositive = str != null ? positive(str) : 20;
            if (iPositive > 50) {
                invalid("limit must be between 1 and 50");
                throw new KotlinNothingValueException();
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "conversations", new Function1() { // from class: com.wangzan101.mika.core.remote.CompanionApi$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CompanionApi.route$lambda$7$lambda$6(this.f$0, iPositive, (JsonArrayBuilder) obj);
                }
            });
            return ok(jsonObjectBuilder.build());
        }
        if (Intrinsics.areEqual(req.getPath(), RUNNING)) {
            method(req, "GET");
            if (!mapQuery.isEmpty()) {
                invalid("This endpoint accepts no query parameters");
                throw new KotlinNothingValueException();
            }
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder2, "running", new Function1() { // from class: com.wangzan101.mika.core.remote.CompanionApi$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CompanionApi.route$lambda$17$lambda$16(this.f$0, (JsonArrayBuilder) obj);
                }
            });
            return ok(jsonObjectBuilder2.build());
        }
        if (!StringsKt.startsWith$default(req.getPath(), "/api/v1/conversations/", false, 2, (Object) null)) {
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        String strRemovePrefix = StringsKt.removePrefix(req.getPath(), (CharSequence) "/api/v1/conversations/");
        if (!ID.matches(strRemovePrefix)) {
            throw new ApiError(404, "not_found", "No such endpoint", null, 8, null);
        }
        method(req, "GET");
        Set<String> setKeySet2 = mapQuery.keySet();
        if (!(setKeySet2 instanceof Collection) || !setKeySet2.isEmpty()) {
            for (String str2 : setKeySet2) {
                if (!Intrinsics.areEqual(str2, MainScreenWatch.KEY_FROM) && !Intrinsics.areEqual(str2, "limit")) {
                    invalid("Only from and limit are supported");
                    throw new KotlinNothingValueException();
                }
            }
        }
        String str3 = mapQuery.get(MainScreenWatch.KEY_FROM);
        int iNonNegative = str3 != null ? nonNegative(str3) : -1;
        String str4 = mapQuery.get("limit");
        int iPositive2 = str4 != null ? positive(str4) : 8;
        if (iPositive2 > 10) {
            invalid("limit must be between 1 and 10");
            throw new KotlinNothingValueException();
        }
        final RemoteConversationPage remoteConversationPageConversation = this.companion.conversation(strRemovePrefix, iNonNegative, iPositive2);
        if (remoteConversationPageConversation == null) {
            throw new ApiError(404, "not_found", "No such conversation", null, 8, null);
        }
        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder3, TaskService.EXTRA_CONVERSATION, remoteConversationPageConversation.getId());
        JsonElementBuildersKt.put(jsonObjectBuilder3, TerminalActivity.EXTRA_TITLE, remoteConversationPageConversation.getTitle());
        JsonElementBuildersKt.put(jsonObjectBuilder3, "total", Integer.valueOf(remoteConversationPageConversation.getTotal()));
        JsonElementBuildersKt.put(jsonObjectBuilder3, MainScreenWatch.KEY_FROM, Integer.valueOf(remoteConversationPageConversation.getFrom()));
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder3, "turns", new Function1() { // from class: com.wangzan101.mika.core.remote.CompanionApi$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CompanionApi.route$lambda$28$lambda$27(remoteConversationPageConversation, (JsonArrayBuilder) obj);
            }
        });
        return ok(jsonObjectBuilder3.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$7$lambda$6(CompanionApi companionApi, int i, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (RemoteConversation remoteConversation : companionApi.companion.conversations(i)) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, remoteConversation.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, remoteConversation.getTitle());
            JsonElementBuildersKt.put(jsonObjectBuilder, "updated_at_ms", Long.valueOf(remoteConversation.getUpdatedAtMs()));
            Long pinnedAtMs = remoteConversation.getPinnedAtMs();
            if (pinnedAtMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "pinned_at_ms", Long.valueOf(pinnedAtMs.longValue()));
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "turn_count", Integer.valueOf(remoteConversation.getTurnCount()));
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$17$lambda$16(CompanionApi companionApi, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (final RemoteRunning remoteRunning : companionApi.companion.running()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, remoteRunning.getConversationId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, remoteRunning.getGoal());
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, remoteRunning.getStatus());
            String runId = remoteRunning.getRunId();
            if (runId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId);
            }
            Integer step = remoteRunning.getStep();
            if (step != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "step", Integer.valueOf(step.intValue()));
            }
            String progress = remoteRunning.getProgress();
            if (progress != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_PROGRESS, progress);
            }
            String question = remoteRunning.getQuestion();
            if (question != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "question", question);
            }
            if (!remoteRunning.getOptions().isEmpty()) {
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "options", new Function1() { // from class: com.wangzan101.mika.core.remote.CompanionApi$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CompanionApi.route$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13(remoteRunning, (JsonArrayBuilder) obj);
                    }
                });
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "needs_you", Boolean.valueOf(remoteRunning.getNeedsYou()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boolean.valueOf(remoteRunning.getTruncated()));
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13(RemoteRunning remoteRunning, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = remoteRunning.getOptions().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$28$lambda$27(RemoteConversationPage remoteConversationPage, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        for (final RemoteTurn remoteTurn : remoteConversationPage.getTurns()) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "index", Integer.valueOf(remoteTurn.getIndex()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "user_text", remoteTurn.getUserText());
            JsonElementBuildersKt.put(jsonObjectBuilder, "outcome", remoteTurn.getOutcome());
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, remoteTurn.getStatus());
            String note = remoteTurn.getNote();
            if (note != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, note);
            }
            String runId = remoteTurn.getRunId();
            if (runId != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "run_id", runId);
            }
            if (!remoteTurn.getSteers().isEmpty()) {
                JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "steers", new Function1() { // from class: com.wangzan101.mika.core.remote.CompanionApi$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CompanionApi.route$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(remoteTurn, (JsonArrayBuilder) obj);
                    }
                });
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boolean.valueOf(remoteTurn.getTruncated()));
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit route$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24(RemoteTurn remoteTurn, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator<T> it = remoteTurn.getSteers().iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    private final int positive(String raw) throws ApiError {
        Integer intOrNull = StringsKt.toIntOrNull(raw);
        if (intOrNull != null) {
            if (intOrNull.intValue() < 1) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
        }
        invalid("limit must be a positive integer");
        throw new KotlinNothingValueException();
    }

    private final int nonNegative(String raw) throws ApiError {
        Integer intOrNull = StringsKt.toIntOrNull(raw);
        if (intOrNull != null) {
            if (intOrNull.intValue() < 0) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                return intOrNull.intValue();
            }
        }
        invalid("from must be a non-negative integer");
        throw new KotlinNothingValueException();
    }

    private final void method(HttpRequest req, String expected) throws ApiError {
        if (!Intrinsics.areEqual(req.getMethod(), expected)) {
            throw new ApiError(405, "method_not_allowed", "Method not allowed", expected);
        }
    }

    private final Void invalid(String message) throws ApiError {
        throw new ApiError(400, "invalid_argument", message, null, 8, null);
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

    private final HttpResponse ok(JsonObject body) {
        return HttpResponse.Companion.json$default(HttpResponse.INSTANCE, 200, body.toString(), null, 4, null);
    }

    /* JADX INFO: compiled from: CompanionApi.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/remote/CompanionApi$ApiError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", NotificationCompat.CATEGORY_STATUS, "", "code", "", "message", "allow", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()I", "getCode", "()Ljava/lang/String;", "getAllow", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ApiError extends Exception {
        private final String allow;
        private final String code;
        private final int status;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApiError(int i, String code, String message, String str) {
            super(message);
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(message, "message");
            this.status = i;
            this.code = code;
            this.allow = str;
        }

        public /* synthetic */ ApiError(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, (i2 & 8) != 0 ? null : str3);
        }

        public final String getAllow() {
            return this.allow;
        }

        public final String getCode() {
            return this.code;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: CompanionApi.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/remote/CompanionApi$Companion;", "", "<init>", "()V", "CONVERSATIONS", "", DebugCoroutineInfoImplKt.RUNNING, "ID", "Lkotlin/text/Regex;", "owns", "", "path", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean owns(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(path, CompanionApi.CONVERSATIONS) || Intrinsics.areEqual(path, CompanionApi.RUNNING) || StringsKt.startsWith$default(path, "/api/v1/conversations/", false, 2, (Object) null);
        }
    }
}
