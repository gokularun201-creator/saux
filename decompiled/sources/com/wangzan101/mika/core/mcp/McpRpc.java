package com.wangzan101.mika.core.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.remote.HttpRequest;
import com.wangzan101.mika.core.remote.HttpResponse;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.net.InetAddress;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpRpc.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 ,2\u00020\u0001:\u0002+,BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012:\b\u0002\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J8\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J(\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0016H\u0002J\u001a\u0010'\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u0006\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpRpc;", "", "tools", "Lcom/wangzan101/mika/core/mcp/McpTaskTools;", "serverVersion", "", "onRequest", "Lkotlin/Function2;", "Ljava/net/InetAddress;", "Lkotlin/ParameterName;", "name", "remote", "clientName", "", "<init>", "(Lcom/wangzan101/mika/core/mcp/McpTaskTools;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "handle", "Lcom/wangzan101/mika/core/remote/HttpResponse;", "req", "Lcom/wangzan101/mika/core/remote/HttpRequest;", "modern", "id", "Lkotlinx/serialization/json/JsonElement;", "method", "params", "Lkotlinx/serialization/json/JsonObject;", "meta", "version", "legacy", "callTool", "Lcom/wangzan101/mika/core/mcp/McpRpc$Call;", "toolResult", "text", "structured", "isError", "", "capabilities", "serverInfo", "info", "unsupported", "requested", "ok", "result", "Call", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpRpc {
    public static final int HEADER_MISMATCH = -32020;
    public static final String INSTRUCTIONS = "Mika is an AI agent running on the user's Android phone. Hand it whole tasks with mika_run_task (it operates the phone's apps and browser itself), then follow them with mika_wait_task. Answer its questions with mika_answer. Payments, confirmations and steps handed to the user can only be done by the user on the phone.";
    public static final int INVALID_PARAMS = -32602;
    public static final int INVALID_REQUEST = -32600;
    public static final long LIST_TTL_MS = 300000;
    public static final String META_CAPABILITIES = "io.modelcontextprotocol/clientCapabilities";
    public static final String META_CLIENT = "io.modelcontextprotocol/clientInfo";
    public static final String META_SERVER = "io.modelcontextprotocol/serverInfo";
    public static final String META_VERSION = "io.modelcontextprotocol/protocolVersion";
    public static final int METHOD_NOT_FOUND = -32601;
    public static final int PARSE_ERROR = -32700;
    public static final String PATH = "/mcp";
    public static final int UNSUPPORTED_VERSION = -32022;
    private final Function2<InetAddress, String, Unit> onRequest;
    private final String serverVersion;
    private final McpTaskTools tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MODERN = "2026-07-28";
    private static final List<String> MODERN_VERSIONS = CollectionsKt.listOf(MODERN);
    private static final List<String> LEGACY_VERSIONS = CollectionsKt.listOf((Object[]) new String[]{"2025-11-25", "2025-06-18", "2025-03-26"});
    private static final Set<String> CACHEABLE = SetsKt.setOf((Object[]) new String[]{"server/discover", "tools/list"});
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return McpRpc.json$lambda$28((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    public McpRpc(McpTaskTools tools, String serverVersion, Function2<? super InetAddress, ? super String, Unit> onRequest) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(serverVersion, "serverVersion");
        Intrinsics.checkNotNullParameter(onRequest, "onRequest");
        this.tools = tools;
        this.serverVersion = serverVersion;
        this.onRequest = onRequest;
    }

    public /* synthetic */ McpRpc(McpTaskTools mcpTaskTools, String str, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mcpTaskTools, str, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return McpRpc._init_$lambda$0((InetAddress) obj, (String) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(InetAddress inetAddress, String str) {
        Intrinsics.checkNotNullParameter(inetAddress, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0145  */
    public final HttpResponse handle(HttpRequest req) {
        String lowerCase;
        Object objM9749constructorimpl;
        String content;
        JsonObject jsonObject;
        String strSubstringBefore$default;
        String string;
        Intrinsics.checkNotNullParameter(req, "req");
        if (!Intrinsics.areEqual(req.getMethod(), "POST")) {
            return INSTANCE.transportError(405, "Only POST is supported on this endpoint", MapsKt.mapOf(TuplesKt.to("Allow", "POST")));
        }
        String strHeader = req.header("content-type");
        if (strHeader == null || (strSubstringBefore$default = StringsKt.substringBefore$default(strHeader, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (!Intrinsics.areEqual(lowerCase, "application/json")) {
            return Companion.transportError$default(INSTANCE, 415, "Content-Type must be application/json", null, 4, null);
        }
        String strHeader2 = req.header("accept");
        if (strHeader2 != null) {
            String lowerCase2 = strHeader2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (lowerCase2 != null) {
                String str = lowerCase2;
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "application/json", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, (CharSequence) "*/*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, (CharSequence) "application/*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str, (CharSequence) "text/event-stream", false, 2, (Object) null)) {
                    return Companion.transportError$default(INSTANCE, 406, "Accept must include application/json", null, 4, null);
                }
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            McpRpc mcpRpc = this;
            objM9749constructorimpl = Result.m9749constructorimpl(json.parseToJsonElement(new String(req.getBody(), Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Object obj = (JsonElement) objM9749constructorimpl;
        if (obj != null) {
            if (!(obj instanceof JsonArray)) {
                if (obj instanceof JsonObject) {
                    JsonObject jsonObject2 = (JsonObject) obj;
                    Object obj2 = jsonObject2.get((Object) "jsonrpc");
                    JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (Intrinsics.areEqual(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null, "2.0")) {
                        Object obj3 = jsonObject2.get((Object) "method");
                        JsonPrimitive jsonPrimitive2 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive2 == null) {
                            content = null;
                        } else {
                            if (!jsonPrimitive2.getIsString()) {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null) {
                                content = jsonPrimitive2.getContent();
                            } else {
                                content = null;
                            }
                        }
                        JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "id");
                        if (content == null) {
                            Map map = (Map) obj;
                            return (map.containsKey("result") || map.containsKey("error")) ? HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 202, null, 2, null) : INSTANCE.error(400, null, INVALID_REQUEST, "Missing method");
                        }
                        if (jsonElement == null) {
                            this.onRequest.invoke(req.getRemote(), null);
                            return HttpResponse.Companion.empty$default(HttpResponse.INSTANCE, 202, null, 2, null);
                        }
                        if ((jsonElement instanceof JsonPrimitive) && !(jsonElement instanceof JsonNull)) {
                            JsonPrimitive jsonPrimitive3 = (JsonPrimitive) jsonElement;
                            if (jsonPrimitive3.getIsString() || StringsKt.toLongOrNull(jsonPrimitive3.getContent()) != null || StringsKt.toDoubleOrNull(jsonPrimitive3.getContent()) != null) {
                                JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "params");
                                if (jsonElement2 == null || Intrinsics.areEqual(jsonElement2, JsonNull.INSTANCE)) {
                                    jsonObject = new JsonObject(MapsKt.emptyMap());
                                } else {
                                    if (!(jsonElement2 instanceof JsonObject)) {
                                        return INSTANCE.error(400, jsonElement, INVALID_PARAMS, "params must be an object");
                                    }
                                    jsonObject = (JsonObject) jsonElement2;
                                }
                                JsonObject jsonObject3 = jsonObject;
                                Object obj4 = jsonObject3.get("_meta");
                                JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                JsonElement jsonElement3 = jsonObject4 != null ? (JsonElement) jsonObject4.get(META_VERSION) : null;
                                JsonPrimitive jsonPrimitive4 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                                String contentOrNull = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                                return (contentOrNull == null || Intrinsics.areEqual(content, "initialize")) ? legacy(req, jsonElement, content, jsonObject3) : modern(req, jsonElement, content, jsonObject3, jsonObject4, contentOrNull);
                            }
                        }
                        return INSTANCE.error(400, null, INVALID_REQUEST, "id must be a string or a number");
                    }
                }
                return INSTANCE.error(400, null, INVALID_REQUEST, "Not a JSON-RPC 2.0 message");
            }
            return INSTANCE.error(400, null, INVALID_REQUEST, "Batches are not supported");
        }
        return INSTANCE.error(400, null, PARSE_ERROR, "Parse error");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac A[LOOP:0: B:73:0x01a6->B:75:0x01ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse modern(HttpRequest req, JsonElement id, String method, JsonObject params, JsonObject meta, String version) {
        JsonObject jsonObject;
        JsonObjectBuilder jsonObjectBuilder;
        Companion companion;
        String strDecodeHeader;
        String strHeader = req.header("mcp-protocol-version");
        if (strHeader == null) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing MCP-Protocol-Version header");
        }
        if (!Intrinsics.areEqual(strHeader, version)) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Header mismatch: MCP-Protocol-Version '" + strHeader + "' does not match body '" + version + "'");
        }
        if (!MODERN_VERSIONS.contains(version)) {
            return unsupported(id, version);
        }
        String strHeader2 = req.header("mcp-method");
        if (strHeader2 == null) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing Mcp-Method header");
        }
        if (!Intrinsics.areEqual(strHeader2, method)) {
            return INSTANCE.error(400, id, HEADER_MISMATCH, "Header mismatch: Mcp-Method '" + strHeader2 + "' does not match body '" + method + "'");
        }
        if (Intrinsics.areEqual(method, "tools/call")) {
            Object obj = params.get("name");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            String strHeader3 = req.header("mcp-name");
            if (strHeader3 == null || (strDecodeHeader = (companion = INSTANCE).decodeHeader(strHeader3)) == null) {
                return INSTANCE.error(400, id, HEADER_MISMATCH, "Missing Mcp-Name header");
            }
            if (!Intrinsics.areEqual(strDecodeHeader, contentOrNull)) {
                return companion.error(400, id, HEADER_MISMATCH, "Header mismatch: Mcp-Name does not match body");
            }
        }
        if (!(meta.get(META_CAPABILITIES) instanceof JsonObject)) {
            return INSTANCE.error(400, id, INVALID_PARAMS, "Missing io.modelcontextprotocol/clientCapabilities in _meta");
        }
        this.onRequest.invoke(req.getRemote(), clientName((JsonElement) meta.get(META_CLIENT)));
        switch (method.hashCode()) {
            case 3441010:
                if (method.equals("ping")) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "resultType", "complete");
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "_meta", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    return ok(id, jsonObjectBuilder.build());
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 202646837:
                if (method.equals("server/discover")) {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.putJsonArray(jsonObjectBuilder2, "supportedVersions", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$6$lambda$5((JsonArrayBuilder) obj2);
                        }
                    });
                    jsonObjectBuilder2.put("capabilities", capabilities());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "instructions", INSTRUCTIONS);
                    jsonObject = jsonObjectBuilder2.build();
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "resultType", "complete");
                    while (r7.hasNext()) {
                        jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "_meta", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    return ok(id, jsonObjectBuilder.build());
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498659858:
                if (method.equals("tools/call")) {
                    Call callCallTool = callTool(params);
                    if (!(callCallTool instanceof Call.Done)) {
                        if (callCallTool instanceof Call.Bad) {
                            return INSTANCE.error(400, id, INVALID_PARAMS, ((Call.Bad) callCallTool).getMessage());
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    jsonObject = ((Call.Done) callCallTool).getResult();
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "resultType", "complete");
                    while (r7.hasNext()) {
                        jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "_meta", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    return ok(id, jsonObjectBuilder.build());
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498935890:
                if (method.equals("tools/list")) {
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    jsonObjectBuilder3.put("tools", this.tools.definitions());
                    jsonObject = jsonObjectBuilder3.build();
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "resultType", "complete");
                    while (r7.hasNext()) {
                        jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                    }
                    if (CACHEABLE.contains(method)) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ttlMs", (Number) 300000L);
                        JsonElementBuildersKt.put(jsonObjectBuilder, "cacheScope", "private");
                    }
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "_meta", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return McpRpc.modern$lambda$10$lambda$9(this.f$0, (JsonObjectBuilder) obj2);
                        }
                    });
                    return ok(id, jsonObjectBuilder.build());
                }
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
            default:
                return INSTANCE.error(404, id, METHOD_NOT_FOUND, "Method not found: " + method);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modern$lambda$6$lambda$5(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = CollectionsKt.plus((Collection) MODERN_VERSIONS, (Iterable) LEGACY_VERSIONS).iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit modern$lambda$10$lambda$9(McpRpc mcpRpc, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        putJsonObject.put(META_SERVER, mcpRpc.serverInfo());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final HttpResponse legacy(HttpRequest req, JsonElement id, String method, JsonObject params) {
        JsonObject jsonObject;
        String strHeader = req.header("mcp-protocol-version");
        if (strHeader != null && !Intrinsics.areEqual(method, "initialize") && !LEGACY_VERSIONS.contains(strHeader)) {
            return MODERN_VERSIONS.contains(strHeader) ? INSTANCE.error(400, id, INVALID_PARAMS, "Missing _meta.io.modelcontextprotocol/protocolVersion") : unsupported(id, strHeader);
        }
        switch (method.hashCode()) {
            case 3441010:
                if (method.equals("ping")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                    return ok(id, jsonObject);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498659858:
                if (method.equals("tools/call")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    Call callCallTool = callTool(params);
                    if (callCallTool instanceof Call.Done) {
                        jsonObject = ((Call.Done) callCallTool).getResult();
                        return ok(id, jsonObject);
                    }
                    if (callCallTool instanceof Call.Bad) {
                        return INSTANCE.error(200, id, INVALID_PARAMS, ((Call.Bad) callCallTool).getMessage());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 498935890:
                if (method.equals("tools/list")) {
                    this.onRequest.invoke(req.getRemote(), null);
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    jsonObjectBuilder.put("tools", this.tools.definitions());
                    jsonObject = jsonObjectBuilder.build();
                    return ok(id, jsonObject);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            case 871091088:
                if (method.equals("initialize")) {
                    this.onRequest.invoke(req.getRemote(), clientName((JsonElement) params.get("clientInfo")));
                    Object obj = params.get("protocolVersion");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    List<String> list = LEGACY_VERSIONS;
                    if (CollectionsKt.contains(list, contentOrNull)) {
                        Intrinsics.checkNotNull(contentOrNull);
                    } else {
                        contentOrNull = (String) CollectionsKt.first((List) list);
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "protocolVersion", contentOrNull);
                    jsonObjectBuilder2.put("capabilities", capabilities());
                    jsonObjectBuilder2.put("serverInfo", serverInfo());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "instructions", INSTRUCTIONS);
                    jsonObject = jsonObjectBuilder2.build();
                    return ok(id, jsonObject);
                }
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
            default:
                return INSTANCE.error(200, id, METHOD_NOT_FOUND, "Method not found: " + method);
        }
    }

    /* JADX INFO: compiled from: McpRpc.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpRpc$Call;", "", "Done", "Bad", "Lcom/wangzan101/mika/core/mcp/McpRpc$Call$Bad;", "Lcom/wangzan101/mika/core/mcp/McpRpc$Call$Done;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Call {

        /* JADX INFO: compiled from: McpRpc.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpRpc$Call$Done;", "Lcom/wangzan101/mika/core/mcp/McpRpc$Call;", "result", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/JsonObject;)V", "getResult", "()Lkotlinx/serialization/json/JsonObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Done implements Call {
            private final JsonObject result;

            public static /* synthetic */ Done copy$default(Done done, JsonObject jsonObject, int i, Object obj) {
                if ((i & 1) != 0) {
                    jsonObject = done.result;
                }
                return done.copy(jsonObject);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JsonObject getResult() {
                return this.result;
            }

            public final Done copy(JsonObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                return new Done(result);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Done) && Intrinsics.areEqual(this.result, ((Done) other).result);
            }

            public int hashCode() {
                return this.result.hashCode();
            }

            public String toString() {
                return "Done(result=" + this.result + ")";
            }

            public Done(JsonObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.result = result;
            }

            public final JsonObject getResult() {
                return this.result;
            }
        }

        /* JADX INFO: compiled from: McpRpc.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpRpc$Call$Bad;", "Lcom/wangzan101/mika/core/mcp/McpRpc$Call;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Bad implements Call {
            private final String message;

            public static /* synthetic */ Bad copy$default(Bad bad, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bad.message;
                }
                return bad.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Bad copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Bad(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Bad) && Intrinsics.areEqual(this.message, ((Bad) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Bad(message=" + this.message + ")";
            }

            public Bad(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    private final Call callTool(JsonObject params) {
        String content;
        JsonObject jsonObject;
        Object obj = params.get("name");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null) {
                if (!this.tools.has(content)) {
                    return new Call.Bad("Unknown tool: " + content);
                }
                JsonElement jsonElement = (JsonElement) params.get("arguments");
                if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
                    jsonObject = new JsonObject(MapsKt.emptyMap());
                } else {
                    if (!(jsonElement instanceof JsonObject)) {
                        return new Call.Bad("params.arguments must be an object");
                    }
                    jsonObject = (JsonObject) jsonElement;
                }
                try {
                    JsonObject jsonObject2 = (JsonObject) BuildersKt__BuildersKt.runBlocking$default(null, new McpRpc$callTool$out$1(this, content, jsonObject, null), 1, null);
                    return new Call.Done(toolResult(jsonObject2.toString(), jsonObject2, false));
                } catch (McpTaskTools.ToolError e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = "error";
                    }
                    return new Call.Done(toolResult(message, null, true));
                } catch (Exception e2) {
                    String message2 = e2.getMessage();
                    if (message2 == null) {
                        message2 = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
                    }
                    return new Call.Done(toolResult("Mika could not do that: " + message2, null, true));
                }
            }
        }
        return new Call.Bad("params.name must be a string");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit capabilities$lambda$19$lambda$18(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "listChanged", (Boolean) false);
        return Unit.INSTANCE;
    }

    private final String clientName(JsonElement info) {
        String contentOrNull;
        JsonObject jsonObject = info instanceof JsonObject ? (JsonObject) info : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "name") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.take(contentOrNull, 64);
    }

    private final HttpResponse unsupported(JsonElement id, final String requested) {
        HttpResponse.Companion companion = HttpResponse.INSTANCE;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
        if (id != null) {
            jsonObjectBuilder.put("id", id);
        }
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "error", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25(requested, (JsonObjectBuilder) obj);
            }
        });
        Unit unit = Unit.INSTANCE;
        return HttpResponse.Companion.json$default(companion, 400, jsonObjectBuilder.build().toString(), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25(final String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf(UNSUPPORTED_VERSION));
        JsonElementBuildersKt.put(putJsonObject, "message", "Unsupported protocol version");
        JsonElementBuildersKt.putJsonObject(putJsonObject, McpCategory.DATA, new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25$lambda$24(str, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25$lambda$24(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.putJsonArray(putJsonObject, "supported", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.unsupported$lambda$26$lambda$25$lambda$24$lambda$23((JsonArrayBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(putJsonObject, "requested", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unsupported$lambda$26$lambda$25$lambda$24$lambda$23(JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterator it = CollectionsKt.plus((Collection) MODERN_VERSIONS, (Iterable) LEGACY_VERSIONS).iterator();
        while (it.hasNext()) {
            JsonElementBuildersKt.add(putJsonArray, (String) it.next());
        }
        return Unit.INSTANCE;
    }

    private final HttpResponse ok(JsonElement id, JsonObject result) {
        HttpResponse.Companion companion = HttpResponse.INSTANCE;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
        jsonObjectBuilder.put("id", id);
        jsonObjectBuilder.put("result", result);
        Unit unit = Unit.INSTANCE;
        return HttpResponse.Companion.json$default(companion, 200, jsonObjectBuilder.build().toString(), null, 4, null);
    }

    /* JADX INFO: compiled from: McpRpc.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0005H\u0002J,\u0010(\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\u0014\b\u0002\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*J\u0010\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpRpc$Companion;", "", "<init>", "()V", "PATH", "", "MODERN", "MODERN_VERSIONS", "", "getMODERN_VERSIONS", "()Ljava/util/List;", "LEGACY_VERSIONS", "getLEGACY_VERSIONS", "CACHEABLE", "", "getCACHEABLE", "()Ljava/util/Set;", "LIST_TTL_MS", "", "PARSE_ERROR", "", "INVALID_REQUEST", "METHOD_NOT_FOUND", "INVALID_PARAMS", "HEADER_MISMATCH", "UNSUPPORTED_VERSION", "META_VERSION", "META_CLIENT", "META_CAPABILITIES", "META_SERVER", "INSTRUCTIONS", "json", "Lkotlinx/serialization/json/Json;", "error", "Lcom/wangzan101/mika/core/remote/HttpResponse;", NotificationCompat.CATEGORY_STATUS, "id", "Lkotlinx/serialization/json/JsonElement;", "code", "message", "transportError", "headers", "", "decodeHeader", "v", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getMODERN_VERSIONS() {
            return McpRpc.MODERN_VERSIONS;
        }

        public final List<String> getLEGACY_VERSIONS() {
            return McpRpc.LEGACY_VERSIONS;
        }

        public final Set<String> getCACHEABLE() {
            return McpRpc.CACHEABLE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final HttpResponse error(int status, JsonElement id, final int code, final String message) {
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
            if (id != null) {
                jsonObjectBuilder.put("id", id);
            }
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "error", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpRpc.Companion.error$lambda$1$lambda$0(code, message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return HttpResponse.Companion.json$default(companion, status, jsonObjectBuilder.build().toString(), null, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit error$lambda$1$lambda$0(int i, String str, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf(i));
            JsonElementBuildersKt.put(putJsonObject, "message", str);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HttpResponse transportError$default(Companion companion, int i, String str, Map map, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                map = MapsKt.emptyMap();
            }
            return companion.transportError(i, str, map);
        }

        public final HttpResponse transportError(int status, final String message, Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(headers, "headers");
            HttpResponse.Companion companion = HttpResponse.INSTANCE;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "error", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpRpc.Companion.transportError$lambda$3$lambda$2(message, (JsonObjectBuilder) obj);
                }
            });
            Unit unit = Unit.INSTANCE;
            return companion.json(status, jsonObjectBuilder.build().toString(), headers);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit transportError$lambda$3$lambda$2(String str, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "code", Integer.valueOf(McpRpc.INVALID_REQUEST));
            JsonElementBuildersKt.put(putJsonObject, "message", str);
            return Unit.INSTANCE;
        }

        public final String decodeHeader(String v) {
            Object objM9749constructorimpl;
            Intrinsics.checkNotNullParameter(v, "v");
            if (!StringsKt.startsWith$default(v, "=?base64?", false, 2, (Object) null) || !StringsKt.endsWith$default(v, "?=", false, 2, (Object) null) || v.length() < 11) {
                return v;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Base64.Decoder decoder = Base64.getDecoder();
                String strSubstring = v.substring(9, v.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                byte[] bArrDecode = decoder.decode(strSubstring);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                objM9749constructorimpl = Result.m9749constructorimpl(new String(bArrDecode, Charsets.UTF_8));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$28(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    private final JsonObject toolResult(final String text, JsonObject structured, boolean isError) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "content", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.toolResult$lambda$17$lambda$15(text, (JsonArrayBuilder) obj);
            }
        });
        if (structured != null) {
            jsonObjectBuilder.put("structuredContent", structured);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "isError", Boolean.valueOf(isError));
        return jsonObjectBuilder.build();
    }

    private final JsonObject capabilities() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "tools", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpRpc$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpRpc.capabilities$lambda$19$lambda$18((JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build();
    }

    private final JsonObject serverInfo() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", "mika");
        JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, "Mika");
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", this.serverVersion);
        return jsonObjectBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolResult$lambda$17$lambda$15(String str, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "text");
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
        putJsonArray.add(jsonObjectBuilder.build());
        return Unit.INSTANCE;
    }
}
