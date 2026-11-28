package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.net.AwaitBodyKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: HttpMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0095\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010H\u0016J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\u001e\u0010-\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\b\u0010.\u001a\u00020/H\u0016J\u001e\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010'J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020+0\u00102\u0006\u00105\u001a\u00020\u0004H\u0002J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020+0\u00102\u0006\u00105\u001a\u00020\u0004H\u0002J\u0014\u00108\u001a\u000209*\u00020+2\u0006\u0010:\u001a\u00020;H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\b\"R\u000e\u0010#\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint;", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", ImagesContract.URL, "Lokhttp3/HttpUrl;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "protocolVersion", "sessionId", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "tools", "", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "timeoutSec", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Lokhttp3/HttpUrl;Lokhttp3/OkHttpClient;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "getServerName", "getInstructions", "json", "Lkotlinx/serialization/json/Json;", "json$1", "client", "readResource", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", "name", "arguments", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_CALL, AppAfterTask.CLOSE, "", "rpc", "method", "params", "post", "Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", "body", "sseMessages", "parseMessages", "matchesId", "", "id", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpMcpEndpoint implements McpEndpoint, Closeable {
    private static final int MAX_TOOL_PAGES = 20;
    public static final String PROTOCOL_VERSION = "2025-03-26";
    private final OkHttpClient client;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final AtomicLong ids;
    private final String instructions;

    /* JADX INFO: renamed from: json$1, reason: from kotlin metadata */
    private final Json json;
    private final List<McpPromptDescriptor> prompts;
    private final String protocolVersion;
    private final List<McpResourceDescriptor> resources;
    private final String serverId;
    private final String serverName;
    private final String sessionId;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;
    private final HttpUrl url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HttpMcpEndpoint.json$lambda$15((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {91}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {78}, m = "getPrompt", n = {}, s = {})
    static final class C12581 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12581(Continuation<? super C12581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {}, l = {70}, m = "readResource", n = {}, s = {})
    static final class C12591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12591(Continuation<? super C12591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint", f = "HttpMcpClient.kt", i = {0, 0}, l = {132}, m = "rpc", n = {"method", "id"}, s = {"L$0", "J$0"})
    static final class C12601 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12601(Continuation<? super C12601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ HttpMcpEndpoint(String str, HttpUrl httpUrl, OkHttpClient okHttpClient, Map map, String str2, String str3, AtomicLong atomicLong, List list, List list2, List list3, int i, String str4, String str5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, httpUrl, okHttpClient, map, str2, str3, atomicLong, list, list2, list3, i, str4, str5);
    }

    private HttpMcpEndpoint(String str, HttpUrl httpUrl, OkHttpClient okHttpClient, Map<String, String> map, String str2, String str3, AtomicLong atomicLong, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, int i, String str4, String str5) {
        this.serverId = str;
        this.url = httpUrl;
        this.http = okHttpClient;
        this.headers = map;
        this.protocolVersion = str2;
        this.sessionId = str3;
        this.ids = atomicLong;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.timeoutSec = i;
        this.serverName = str4;
        this.instructions = str5;
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpMcpEndpoint.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        this.client = okHttpClient.newBuilder().followRedirects(false).followSslRedirects(false).build();
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public String getServerId() {
        return this.serverId;
    }

    public final String getServerName() {
        return this.serverName;
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public List<McpToolDescriptor> tools() {
        return this.tools;
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public List<McpResourceDescriptor> resources() {
        return this.resources;
    }

    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public List<McpPromptDescriptor> prompts() {
        return this.prompts;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public Object readResource(String str, Continuation<? super McpResult> continuation) {
        C12591 c12591;
        McpResult mcpResult;
        if (continuation instanceof C12591) {
            c12591 = (C12591) continuation;
            if ((c12591.label & Integer.MIN_VALUE) != 0) {
                c12591.label -= Integer.MIN_VALUE;
            } else {
                c12591 = new C12591(continuation);
            }
        } else {
            c12591 = new C12591(continuation);
        }
        Object objRpc = c12591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12591.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRpc);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "uri", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12591.label = 1;
                objRpc = rpc("resources/read", jsonObjectBuild, c12591);
                if (objRpc == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRpc);
            }
            return McpProtocolKt.mcpResourceResult((JsonObject) objRpc);
        } catch (McpClientException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            mcpResult = new McpResult(message, true, 0L, 4, null);
            return mcpResult;
        } catch (IOException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            mcpResult = new McpResult("MCP server request failed: " + message2, true, 0L, 4, null);
            return mcpResult;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public Object getPrompt(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) {
        C12581 c12581;
        McpResult mcpResult;
        if (continuation instanceof C12581) {
            c12581 = (C12581) continuation;
            if ((c12581.label & Integer.MIN_VALUE) != 0) {
                c12581.label -= Integer.MIN_VALUE;
            } else {
                c12581 = new C12581(continuation);
            }
        } else {
            c12581 = new C12581(continuation);
        }
        Object objRpc = c12581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12581.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRpc);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", str);
                jsonObjectBuilder.put("arguments", jsonObject);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12581.label = 1;
                objRpc = rpc("prompts/get", jsonObjectBuild, c12581);
                if (objRpc == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRpc);
            }
            return McpProtocolKt.mcpPromptResult((JsonObject) objRpc);
        } catch (McpClientException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            mcpResult = new McpResult(message, true, 0L, 4, null);
            return mcpResult;
        } catch (IOException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = e2.getClass().getSimpleName();
            }
            mcpResult = new McpResult("MCP server request failed: " + message2, true, 0L, 4, null);
            return mcpResult;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public Object call(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) {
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
        Object objRpc = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRpc);
                List<McpToolDescriptor> list = this.tools;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((McpToolDescriptor) it.next()).getName(), str)) {
                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder, "name", str);
                            jsonObjectBuilder.put("arguments", jsonObject);
                            Unit unit = Unit.INSTANCE;
                            JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                            anonymousClass1.label = 1;
                            objRpc = rpc("tools/call", jsonObjectBuild, anonymousClass1);
                            if (objRpc == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                }
                return new McpResult("unknown MCP tool: " + str, true, 0L, 4, null);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRpc);
            try {
                return McpProtocolKt.mcpToolResult((JsonObject) objRpc);
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                return new McpResult("MCP server returned an unreadable result: " + message, true, 0L, 4, null);
            }
        } catch (McpClientException e2) {
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            return new McpResult(message2, true, 0L, 4, null);
        } catch (IOException e3) {
            String message3 = e3.getMessage();
            if (message3 == null) {
                message3 = e3.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message3, true, 0L, 4, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            HttpMcpEndpoint httpMcpEndpoint = this;
            Request.Builder builderDelete$default = Request.Builder.delete$default(new Request.Builder().url(this.url), null, 1, null);
            for (Map.Entry<String, String> entry : this.headers.entrySet()) {
                builderDelete$default.header(entry.getKey(), entry.getValue());
            }
            this.client.newCall(builderDelete$default.header("MCP-Session-Id", str).header("MCP-Protocol-Version", this.protocolVersion).build()).enqueue(new Callback() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$close$1$1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    response.close();
                }
            });
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object rpc(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws McpClientException {
        C12601 c12601;
        long jIncrementAndGet;
        Object next;
        String contentOrNull;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitive;
        if (continuation instanceof C12601) {
            c12601 = (C12601) continuation;
            if ((c12601.label & Integer.MIN_VALUE) != 0) {
                c12601.label -= Integer.MIN_VALUE;
            } else {
                c12601 = new C12601(continuation);
            }
        } else {
            c12601 = new C12601(continuation);
        }
        Object objPost = c12601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12601.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objPost);
            jIncrementAndGet = this.ids.incrementAndGet();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet));
            JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
            jsonObjectBuilder.put("params", jsonObject);
            String string = jsonObjectBuilder.build().toString();
            c12601.L$0 = str;
            c12601.J$0 = jIncrementAndGet;
            c12601.label = 1;
            objPost = post(string, c12601);
            if (objPost == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = c12601.J$0;
            String str2 = (String) c12601.L$0;
            ResultKt.throwOnFailure(objPost);
            jIncrementAndGet = j;
            str = str2;
        }
        Companion.RawResponse rawResponse = (Companion.RawResponse) objPost;
        int code = rawResponse.getCode();
        if (200 > code || code >= 300) {
            throw new McpClientException("MCP server returned HTTP " + rawResponse.getCode() + " for " + str, null, 2, null);
        }
        Iterator<T> it = parseMessages(rawResponse.getBody()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!matchesId((JsonObject) next, jIncrementAndGet));
        JsonObject jsonObject2 = (JsonObject) next;
        if (jsonObject2 == null) {
            throw new McpClientException("MCP server returned no response for " + str, null, 2, null);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject2.get((Object) "error");
        if (jsonElement2 != null) {
            JsonObject jsonObject3 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
            if (jsonObject3 == null || (jsonElement = (JsonElement) jsonObject3.get((Object) "message")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                contentOrNull = "JSON-RPC error";
            }
            throw new McpClientException("MCP server rejected " + str + ": " + contentOrNull, null, 2, null);
        }
        Object obj = jsonObject2.get((Object) "result");
        JsonObject jsonObject4 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject4 != null) {
            return jsonObject4;
        }
        throw new McpClientException("MCP server returned no result for " + str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object post(String str, Continuation<? super Companion.RawResponse> continuation) {
        Request.Builder builderHeader = new Request.Builder().url(this.url).header("Content-Type", "application/json").header("Accept", "application/json, text/event-stream").header("MCP-Protocol-Version", this.protocolVersion);
        String str2 = this.sessionId;
        if (str2 != null) {
            builderHeader.header("MCP-Session-Id", str2);
        }
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!StringsKt.equals(key, "Content-Type", true) && !StringsKt.equals(key, "Accept", true)) {
                builderHeader.header(key, value);
            }
        }
        return AwaitBodyKt.awaitBody(this.client.newCall(builderHeader.post(RequestBody.INSTANCE.create(str, HttpMcpClientKt.JSON_MEDIA)).build()), Boxing.boxInt(this.timeoutSec), new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HttpMcpEndpoint.post$lambda$12((Response) obj);
            }
        }, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Companion.RawResponse post$lambda$12(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        int iCode = response.code();
        String strHeader$default = Response.header$default(response, "Mcp-Session-Id", null, 2, null);
        ResponseBody responseBodyBody = response.body();
        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
        if (strString == null) {
            strString = "";
        }
        return new Companion.RawResponse(iCode, strHeader$default, strString);
    }

    private final List<JsonObject> sseMessages(String body) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        for (String str : StringsKt.lineSequence(body)) {
            if (StringsKt.isBlank(str)) {
                sseMessages$flush(sb, this, arrayList);
            } else if (StringsKt.startsWith$default(str, "data:", false, 2, (Object) null)) {
                sb.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(str, (CharSequence) "data:")).toString());
            }
        }
        sseMessages$flush(sb, this, arrayList);
        return arrayList;
    }

    private static final void sseMessages$flush(StringBuilder sb, HttpMcpEndpoint httpMcpEndpoint, List<JsonObject> list) {
        Object objM9749constructorimpl;
        if (sb.length() > 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Json json2 = httpMcpEndpoint.json;
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                JsonElement toJsonElement = json2.parseToJsonElement(string);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            if (jsonObject != null) {
                list.add(jsonObject);
            }
            StringsKt.clear(sb);
        }
    }

    private final List<JsonObject> parseMessages(String body) {
        Object objM9749constructorimpl;
        if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) body).toString(), "{", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                HttpMcpEndpoint httpMcpEndpoint = this;
                JsonElement toJsonElement = this.json.parseToJsonElement(body);
                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return CollectionsKt.listOfNotNull(Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        }
        return sseMessages(body);
    }

    private final boolean matchesId(JsonObject jsonObject, long j) {
        String contentOrNull;
        Long longOrNull;
        Object obj = jsonObject.get("id");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null || longOrNull.longValue() != j) ? false : true;
    }

    /* JADX INFO: compiled from: HttpMcpClient.kt */
    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002JZ\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u000e\u001a\u00020!2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%JZ\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001f2\u0006\u0010\u000e\u001a\u00020!2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0006\u0010)\u001a\u00020\u0005H\u0002JZ\u0010*\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0002\u0010,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "MAX_TOOL_PAGES", "", "json", "Lkotlinx/serialization/json/Json;", "connect", "Lkotlin/Result;", "Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint;", "serverId", ImagesContract.URL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "timeoutSec", "clientName", "clientVersion", "protocolVersion", "connect-tZkwj4A", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matchesId", "", "Lkotlinx/serialization/json/JsonObject;", "id", "", "listResources", "", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "Lokhttp3/HttpUrl;", "session", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "(Lokhttp3/HttpUrl;Ljava/util/Map;ILokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listPrompts", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "parseMessages", "body", "postRaw", "Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", "(Lokhttp3/HttpUrl;Ljava/lang/String;Ljava/util/Map;ILokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RawResponse", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:134:0x0485 A[Catch: all -> 0x088a, TryCatch #6 {all -> 0x088a, blocks: (B:19:0x0083, B:259:0x07c3, B:267:0x0805, B:265:0x07ef, B:262:0x07cc, B:26:0x00c5, B:235:0x06fc, B:250:0x076c, B:252:0x077a, B:254:0x077e, B:266:0x07f0, B:245:0x0736, B:247:0x074c, B:32:0x0127, B:143:0x0560, B:147:0x0572, B:148:0x0580, B:150:0x0586, B:155:0x0598, B:157:0x059c, B:159:0x05a6, B:161:0x05aa, B:164:0x05b1, B:166:0x05bb, B:168:0x05c1, B:171:0x05c9, B:172:0x05e3, B:173:0x05e4, B:175:0x05f0, B:178:0x05f6, B:180:0x0602, B:183:0x0609, B:184:0x060f, B:186:0x0615, B:188:0x0621, B:191:0x0628, B:193:0x0637, B:194:0x0639, B:196:0x0643, B:199:0x0649, B:201:0x064f, B:205:0x065a, B:139:0x04ad, B:211:0x0685, B:213:0x068f, B:216:0x0695, B:218:0x069f, B:220:0x06a3, B:222:0x06b1, B:224:0x06b5, B:226:0x06b9, B:228:0x06bd, B:230:0x06c8, B:248:0x074d, B:268:0x0814, B:269:0x081d, B:270:0x081e, B:271:0x0827, B:272:0x0828, B:273:0x0846, B:132:0x047f, B:134:0x0485, B:137:0x048a, B:138:0x048b, B:131:0x0475, B:40:0x01f3, B:53:0x02e2, B:57:0x02f0, B:58:0x02fe, B:60:0x0304, B:65:0x0317, B:67:0x031b, B:69:0x0325, B:71:0x0329, B:74:0x0330, B:76:0x033a, B:78:0x0340, B:81:0x0348, B:82:0x0362, B:83:0x0363, B:85:0x036f, B:88:0x0375, B:90:0x0381, B:93:0x0388, B:98:0x0393, B:100:0x03a3, B:103:0x03a9, B:105:0x03b3, B:107:0x03b7, B:110:0x03bd, B:112:0x03c4, B:114:0x03d0, B:117:0x03d6, B:119:0x03dd, B:274:0x0847, B:275:0x0850, B:276:0x0851, B:277:0x085a, B:278:0x085b, B:279:0x0873, B:43:0x021f, B:49:0x0235, B:280:0x0874, B:281:0x087f, B:282:0x0880, B:283:0x0889), top: B:303:0x0044, inners: #4, #11 }] */
        /* JADX WARN: Code duplicated, block: B:141:0x0542 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:142:0x0543  */
        /* JADX WARN: Code duplicated, block: B:145:0x056e  */
        /* JADX WARN: Code duplicated, block: B:250:0x076c A[Catch: all -> 0x088a, TryCatch #6 {all -> 0x088a, blocks: (B:19:0x0083, B:259:0x07c3, B:267:0x0805, B:265:0x07ef, B:262:0x07cc, B:26:0x00c5, B:235:0x06fc, B:250:0x076c, B:252:0x077a, B:254:0x077e, B:266:0x07f0, B:245:0x0736, B:247:0x074c, B:32:0x0127, B:143:0x0560, B:147:0x0572, B:148:0x0580, B:150:0x0586, B:155:0x0598, B:157:0x059c, B:159:0x05a6, B:161:0x05aa, B:164:0x05b1, B:166:0x05bb, B:168:0x05c1, B:171:0x05c9, B:172:0x05e3, B:173:0x05e4, B:175:0x05f0, B:178:0x05f6, B:180:0x0602, B:183:0x0609, B:184:0x060f, B:186:0x0615, B:188:0x0621, B:191:0x0628, B:193:0x0637, B:194:0x0639, B:196:0x0643, B:199:0x0649, B:201:0x064f, B:205:0x065a, B:139:0x04ad, B:211:0x0685, B:213:0x068f, B:216:0x0695, B:218:0x069f, B:220:0x06a3, B:222:0x06b1, B:224:0x06b5, B:226:0x06b9, B:228:0x06bd, B:230:0x06c8, B:248:0x074d, B:268:0x0814, B:269:0x081d, B:270:0x081e, B:271:0x0827, B:272:0x0828, B:273:0x0846, B:132:0x047f, B:134:0x0485, B:137:0x048a, B:138:0x048b, B:131:0x0475, B:40:0x01f3, B:53:0x02e2, B:57:0x02f0, B:58:0x02fe, B:60:0x0304, B:65:0x0317, B:67:0x031b, B:69:0x0325, B:71:0x0329, B:74:0x0330, B:76:0x033a, B:78:0x0340, B:81:0x0348, B:82:0x0362, B:83:0x0363, B:85:0x036f, B:88:0x0375, B:90:0x0381, B:93:0x0388, B:98:0x0393, B:100:0x03a3, B:103:0x03a9, B:105:0x03b3, B:107:0x03b7, B:110:0x03bd, B:112:0x03c4, B:114:0x03d0, B:117:0x03d6, B:119:0x03dd, B:274:0x0847, B:275:0x0850, B:276:0x0851, B:277:0x085a, B:278:0x085b, B:279:0x0873, B:43:0x021f, B:49:0x0235, B:280:0x0874, B:281:0x087f, B:282:0x0880, B:283:0x0889), top: B:303:0x0044, inners: #4, #11 }] */
        /* JADX WARN: Code duplicated, block: B:251:0x0777  */
        /* JADX WARN: Code duplicated, block: B:257:0x07b8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:258:0x07b9  */
        /* JADX WARN: Code duplicated, block: B:266:0x07f0 A[Catch: all -> 0x088a, TryCatch #6 {all -> 0x088a, blocks: (B:19:0x0083, B:259:0x07c3, B:267:0x0805, B:265:0x07ef, B:262:0x07cc, B:26:0x00c5, B:235:0x06fc, B:250:0x076c, B:252:0x077a, B:254:0x077e, B:266:0x07f0, B:245:0x0736, B:247:0x074c, B:32:0x0127, B:143:0x0560, B:147:0x0572, B:148:0x0580, B:150:0x0586, B:155:0x0598, B:157:0x059c, B:159:0x05a6, B:161:0x05aa, B:164:0x05b1, B:166:0x05bb, B:168:0x05c1, B:171:0x05c9, B:172:0x05e3, B:173:0x05e4, B:175:0x05f0, B:178:0x05f6, B:180:0x0602, B:183:0x0609, B:184:0x060f, B:186:0x0615, B:188:0x0621, B:191:0x0628, B:193:0x0637, B:194:0x0639, B:196:0x0643, B:199:0x0649, B:201:0x064f, B:205:0x065a, B:139:0x04ad, B:211:0x0685, B:213:0x068f, B:216:0x0695, B:218:0x069f, B:220:0x06a3, B:222:0x06b1, B:224:0x06b5, B:226:0x06b9, B:228:0x06bd, B:230:0x06c8, B:248:0x074d, B:268:0x0814, B:269:0x081d, B:270:0x081e, B:271:0x0827, B:272:0x0828, B:273:0x0846, B:132:0x047f, B:134:0x0485, B:137:0x048a, B:138:0x048b, B:131:0x0475, B:40:0x01f3, B:53:0x02e2, B:57:0x02f0, B:58:0x02fe, B:60:0x0304, B:65:0x0317, B:67:0x031b, B:69:0x0325, B:71:0x0329, B:74:0x0330, B:76:0x033a, B:78:0x0340, B:81:0x0348, B:82:0x0362, B:83:0x0363, B:85:0x036f, B:88:0x0375, B:90:0x0381, B:93:0x0388, B:98:0x0393, B:100:0x03a3, B:103:0x03a9, B:105:0x03b3, B:107:0x03b7, B:110:0x03bd, B:112:0x03c4, B:114:0x03d0, B:117:0x03d6, B:119:0x03dd, B:274:0x0847, B:275:0x0850, B:276:0x0851, B:277:0x085a, B:278:0x085b, B:279:0x0873, B:43:0x021f, B:49:0x0235, B:280:0x0874, B:281:0x087f, B:282:0x0880, B:283:0x0889), top: B:303:0x0044, inners: #4, #11 }] */
        /* JADX WARN: Code duplicated, block: B:288:0x089b  */
        /* JADX WARN: Code duplicated, block: B:314:0x077e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x001e  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:142:0x0543 -> B:143:0x0560). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: connect-tZkwj4A, reason: not valid java name */
        public final Object m7547connecttZkwj4A(String str, String str2, OkHttpClient okHttpClient, Map<String, String> map, int i, final String str3, final String str4, final String str5, Continuation<? super Result<HttpMcpEndpoint>> continuation) {
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$1;
            Object objM9749constructorimpl;
            Throwable thM9752exceptionOrNullimpl;
            String str6;
            String str7;
            String str8;
            Object obj;
            String str9;
            OkHttpClient okHttpClient2;
            Map<String, String> map2;
            int i2;
            Object obj2;
            long j;
            HttpUrl httpUrl;
            AtomicLong atomicLong;
            Companion companion;
            String str10;
            Object obj3;
            String str11;
            Object obj4;
            Object obj5;
            Object obj6;
            String str12;
            String str13;
            String str14;
            String str15;
            Object obj7;
            Companion companion2;
            String str16;
            OkHttpClient okHttpClient3;
            Map<String, String> map3;
            int i3;
            String str17;
            AtomicLong atomicLong2;
            String str18;
            String str19;
            JsonObject jsonObject;
            String contentOrNull;
            String contentOrNull2;
            JsonElement jsonElement;
            JsonPrimitive jsonPrimitive;
            Object objM9749constructorimpl2;
            Throwable thM9752exceptionOrNullimpl2;
            List arrayList;
            int i4;
            int i5;
            String str20;
            JsonObject jsonObject2;
            AtomicLong atomicLong3;
            Companion companion3;
            Map<String, String> map4;
            OkHttpClient okHttpClient4;
            String str21;
            final Ref.ObjectRef objectRef;
            long jIncrementAndGet;
            String str22;
            String str23;
            String str24;
            String str25;
            JsonObject jsonObject3;
            List list;
            int i6;
            String str26;
            int i7;
            Object objPostRaw;
            Object obj8;
            int i8;
            Companion companion4;
            Ref.ObjectRef objectRef2;
            String str27;
            Map<String, String> map5;
            String str28;
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$2;
            List list2;
            String str29;
            String str30;
            OkHttpClient okHttpClient5;
            AtomicLong atomicLong4;
            HttpUrl httpUrl2;
            long j2;
            String str31;
            String str32;
            RawResponse rawResponse;
            int code;
            Object next;
            JsonObject jsonObject4;
            String str33;
            String str34;
            String str35;
            String str36;
            int i9;
            HttpUrl httpUrl3;
            Map<String, String> map6;
            String str37;
            String str38;
            String str39;
            String str40;
            List list3;
            OkHttpClient okHttpClient6;
            Companion companion5;
            JsonObject jsonObject5;
            int i10;
            String str41;
            int i11;
            String str42;
            List listEmptyList;
            String str43;
            String contentOrNull3;
            String contentOrNull4;
            JsonElement jsonElement2;
            JsonPrimitive jsonPrimitive2;
            List listEmptyList2;
            JsonElement jsonElement3;
            int i12;
            AtomicLong atomicLong5;
            Map<String, String> map7;
            OkHttpClient okHttpClient7;
            String str44;
            String str45;
            Object objListPrompts;
            Object obj9;
            List listEmptyList3;
            String str46;
            List list4;
            List list5;
            String str47;
            String str48;
            String str49;
            int i13;
            List listEmptyList4;
            if (continuation instanceof HttpMcpEndpoint$Companion$connect$1) {
                httpMcpEndpoint$Companion$connect$1 = (HttpMcpEndpoint$Companion$connect$1) continuation;
                if ((httpMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    httpMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    httpMcpEndpoint$Companion$connect$1 = new HttpMcpEndpoint$Companion$connect$1(this, continuation);
                }
            } else {
                httpMcpEndpoint$Companion$connect$1 = new HttpMcpEndpoint$Companion$connect$1(this, continuation);
            }
            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$1;
            Object obj10 = httpMcpEndpoint$Companion$connect$3.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i14 = httpMcpEndpoint$Companion$connect$3.label;
            String str50 = "id";
            Object obj11 = coroutine_suspended;
            try {
                try {
                    try {
                        if (i14 == 0) {
                            ResultKt.throwOnFailure(obj10);
                            Result.Companion companion6 = Result.INSTANCE;
                            Companion companion7 = this;
                            HttpUrl httpUrl4 = HttpUrl.INSTANCE.parse(str2);
                            if (httpUrl4 == null) {
                                throw new McpClientException("invalid MCP server URL", null, 2, null);
                            }
                            if (1 > i || i >= 601) {
                                throw new IllegalArgumentException("timeoutSec must be 1..600".toString());
                            }
                            AtomicLong atomicLong6 = new AtomicLong(0L);
                            long jIncrementAndGet2 = atomicLong6.incrementAndGet();
                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                            JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet2));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "method", "initialize");
                            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj12) {
                                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3(str5, str3, str4, (JsonObjectBuilder) obj12);
                                }
                            });
                            String string = jsonObjectBuilder.build().toString();
                            httpMcpEndpoint$Companion$connect$3.L$0 = str;
                            httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient;
                            httpMcpEndpoint$Companion$connect$3.L$2 = map;
                            httpMcpEndpoint$Companion$connect$3.L$3 = str5;
                            httpMcpEndpoint$Companion$connect$3.L$4 = this;
                            httpMcpEndpoint$Companion$connect$3.L$5 = atomicLong6;
                            httpMcpEndpoint$Companion$connect$3.L$6 = httpUrl4;
                            httpMcpEndpoint$Companion$connect$3.I$0 = i;
                            httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet2;
                            httpMcpEndpoint$Companion$connect$3.label = 1;
                            str6 = "jsonrpc";
                            str7 = "2.0";
                            str8 = "params";
                            obj = obj11;
                            Object objPostRaw$default = postRaw$default(this, httpUrl4, string, map, i, okHttpClient, null, null, httpMcpEndpoint$Companion$connect$3, 96, null);
                            if (objPostRaw$default == obj) {
                                return obj;
                            }
                            str9 = str;
                            okHttpClient2 = okHttpClient;
                            map2 = map;
                            i2 = i;
                            obj2 = objPostRaw$default;
                            j = jIncrementAndGet2;
                            httpUrl = httpUrl4;
                            atomicLong = atomicLong6;
                            companion = this;
                            str10 = str5;
                        } else {
                            if (i14 != 1) {
                                if (i14 == 2) {
                                    i3 = httpMcpEndpoint$Companion$connect$3.I$0;
                                    str17 = (String) httpMcpEndpoint$Companion$connect$3.L$10;
                                    str19 = (String) httpMcpEndpoint$Companion$connect$3.L$9;
                                    str18 = (String) httpMcpEndpoint$Companion$connect$3.L$8;
                                    String str51 = (String) httpMcpEndpoint$Companion$connect$3.L$7;
                                    jsonObject = (JsonObject) httpMcpEndpoint$Companion$connect$3.L$6;
                                    HttpUrl httpUrl5 = (HttpUrl) httpMcpEndpoint$Companion$connect$3.L$5;
                                    atomicLong2 = (AtomicLong) httpMcpEndpoint$Companion$connect$3.L$4;
                                    companion2 = (Companion) httpMcpEndpoint$Companion$connect$3.L$3;
                                    map3 = (Map) httpMcpEndpoint$Companion$connect$3.L$2;
                                    okHttpClient3 = (OkHttpClient) httpMcpEndpoint$Companion$connect$3.L$1;
                                    str16 = (String) httpMcpEndpoint$Companion$connect$3.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj10);
                                        str13 = "jsonrpc";
                                        str12 = "2.0";
                                        str50 = "id";
                                        str14 = "method";
                                        obj4 = "result";
                                        httpUrl = httpUrl5;
                                        obj5 = "message";
                                        obj6 = "error";
                                        obj7 = obj11;
                                        str11 = str51;
                                        str15 = "params";
                                        try {
                                            objM9749constructorimpl2 = Result.m9749constructorimpl((RawResponse) obj10);
                                        } catch (Throwable th) {
                                            th = th;
                                            Result.Companion companion8 = Result.INSTANCE;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str13 = "jsonrpc";
                                        str12 = "2.0";
                                        str50 = "id";
                                        str14 = "method";
                                        obj4 = "result";
                                        httpUrl = httpUrl5;
                                        obj5 = "message";
                                        obj6 = "error";
                                        obj7 = obj11;
                                        str11 = str51;
                                        str15 = "params";
                                        Result.Companion companion9 = Result.INSTANCE;
                                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                                        thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                        if (thM9752exceptionOrNullimpl2 != null) {
                                            throw thM9752exceptionOrNullimpl2;
                                        }
                                        arrayList = new ArrayList();
                                        i4 = i3;
                                        i5 = 0;
                                        obj11 = obj7;
                                        str20 = str18;
                                        jsonObject2 = jsonObject;
                                        atomicLong3 = atomicLong2;
                                        companion3 = companion2;
                                        map4 = map3;
                                        okHttpClient4 = okHttpClient3;
                                        str21 = str16;
                                        objectRef = new Ref.ObjectRef();
                                        jIncrementAndGet = atomicLong3.incrementAndGet();
                                        str22 = str17;
                                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                        str23 = str20;
                                        str24 = str19;
                                        String str52 = str13;
                                        String str53 = str12;
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, str52, str53);
                                        str13 = str52;
                                        str12 = str53;
                                        String str54 = str50;
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, str54, Boxing.boxLong(jIncrementAndGet));
                                        str50 = str54;
                                        str25 = str14;
                                        JsonElementBuildersKt.put(jsonObjectBuilder2, str25, "tools/list");
                                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder2, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj12) {
                                                return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj12);
                                            }
                                        });
                                        String string2 = jsonObjectBuilder2.build().toString();
                                        httpMcpEndpoint$Companion$connect$3.L$0 = str21;
                                        httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient4;
                                        httpMcpEndpoint$Companion$connect$3.L$2 = map4;
                                        httpMcpEndpoint$Companion$connect$3.L$3 = companion3;
                                        httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong3;
                                        httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                                        httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject2;
                                        httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                                        httpMcpEndpoint$Companion$connect$3.L$8 = str23;
                                        jsonObject3 = jsonObject2;
                                        httpMcpEndpoint$Companion$connect$3.L$9 = str24;
                                        httpMcpEndpoint$Companion$connect$3.L$10 = str22;
                                        list = arrayList;
                                        httpMcpEndpoint$Companion$connect$3.L$11 = list;
                                        httpMcpEndpoint$Companion$connect$3.L$12 = objectRef;
                                        i6 = i4;
                                        httpMcpEndpoint$Companion$connect$3.I$0 = i6;
                                        str26 = str21;
                                        i7 = i5;
                                        httpMcpEndpoint$Companion$connect$3.I$1 = i7;
                                        httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet;
                                        httpMcpEndpoint$Companion$connect$3.label = 3;
                                        objPostRaw = companion3.postRaw(httpUrl, string2, map4, i6, okHttpClient4, str23, str11, httpMcpEndpoint$Companion$connect$3);
                                        obj8 = obj11;
                                        if (objPostRaw == obj8) {
                                            return obj8;
                                        }
                                        i8 = i6;
                                        obj11 = obj8;
                                        str14 = str25;
                                        companion4 = companion3;
                                        objectRef2 = objectRef;
                                        str27 = str15;
                                        map5 = map4;
                                        str28 = str11;
                                        httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                                        list2 = list;
                                        str29 = str22;
                                        str30 = str24;
                                        jsonObject2 = jsonObject3;
                                        okHttpClient5 = okHttpClient4;
                                        atomicLong4 = atomicLong3;
                                        httpUrl2 = httpUrl;
                                        j2 = jIncrementAndGet;
                                        str31 = str23;
                                        str32 = str26;
                                        rawResponse = (RawResponse) objPostRaw;
                                        String str55 = str31;
                                        code = rawResponse.getCode();
                                        String str56 = str28;
                                        if (200 <= code) {
                                        }
                                        throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                                    }
                                    thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                                    if (thM9752exceptionOrNullimpl2 != null && (thM9752exceptionOrNullimpl2 instanceof CancellationException)) {
                                        throw thM9752exceptionOrNullimpl2;
                                    }
                                    arrayList = new ArrayList();
                                    i4 = i3;
                                    i5 = 0;
                                    obj11 = obj7;
                                    str20 = str18;
                                    jsonObject2 = jsonObject;
                                    atomicLong3 = atomicLong2;
                                    companion3 = companion2;
                                    map4 = map3;
                                    okHttpClient4 = okHttpClient3;
                                    str21 = str16;
                                    objectRef = new Ref.ObjectRef();
                                    jIncrementAndGet = atomicLong3.incrementAndGet();
                                    str22 = str17;
                                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                                    str23 = str20;
                                    str24 = str19;
                                    String str57 = str13;
                                    String str58 = str12;
                                    JsonElementBuildersKt.put(jsonObjectBuilder3, str57, str58);
                                    str13 = str57;
                                    str12 = str58;
                                    String str59 = str50;
                                    JsonElementBuildersKt.put(jsonObjectBuilder3, str59, Boxing.boxLong(jIncrementAndGet));
                                    str50 = str59;
                                    str25 = str14;
                                    JsonElementBuildersKt.put(jsonObjectBuilder3, str25, "tools/list");
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder3, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj12) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj12);
                                        }
                                    });
                                    String string3 = jsonObjectBuilder3.build().toString();
                                    httpMcpEndpoint$Companion$connect$3.L$0 = str21;
                                    httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient4;
                                    httpMcpEndpoint$Companion$connect$3.L$2 = map4;
                                    httpMcpEndpoint$Companion$connect$3.L$3 = companion3;
                                    httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong3;
                                    httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                                    httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject2;
                                    httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                                    httpMcpEndpoint$Companion$connect$3.L$8 = str23;
                                    jsonObject3 = jsonObject2;
                                    httpMcpEndpoint$Companion$connect$3.L$9 = str24;
                                    httpMcpEndpoint$Companion$connect$3.L$10 = str22;
                                    list = arrayList;
                                    httpMcpEndpoint$Companion$connect$3.L$11 = list;
                                    httpMcpEndpoint$Companion$connect$3.L$12 = objectRef;
                                    i6 = i4;
                                    httpMcpEndpoint$Companion$connect$3.I$0 = i6;
                                    str26 = str21;
                                    i7 = i5;
                                    httpMcpEndpoint$Companion$connect$3.I$1 = i7;
                                    httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet;
                                    httpMcpEndpoint$Companion$connect$3.label = 3;
                                    objPostRaw = companion3.postRaw(httpUrl, string3, map4, i6, okHttpClient4, str23, str11, httpMcpEndpoint$Companion$connect$3);
                                    obj8 = obj11;
                                    if (objPostRaw == obj8) {
                                        return obj8;
                                    }
                                    i8 = i6;
                                    obj11 = obj8;
                                    str14 = str25;
                                    companion4 = companion3;
                                    objectRef2 = objectRef;
                                    str27 = str15;
                                    map5 = map4;
                                    str28 = str11;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                                    list2 = list;
                                    str29 = str22;
                                    str30 = str24;
                                    jsonObject2 = jsonObject3;
                                    okHttpClient5 = okHttpClient4;
                                    atomicLong4 = atomicLong3;
                                    httpUrl2 = httpUrl;
                                    j2 = jIncrementAndGet;
                                    str31 = str23;
                                    str32 = str26;
                                    rawResponse = (RawResponse) objPostRaw;
                                    String str510 = str31;
                                    code = rawResponse.getCode();
                                    String str511 = str28;
                                    if (200 <= code) {
                                    }
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                                }
                                if (i14 != 3) {
                                    if (i14 != 4) {
                                        if (i14 != 5) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        i12 = httpMcpEndpoint$Companion$connect$3.I$0;
                                        listEmptyList = (List) httpMcpEndpoint$Companion$connect$3.L$10;
                                        list3 = (List) httpMcpEndpoint$Companion$connect$3.L$9;
                                        str39 = (String) httpMcpEndpoint$Companion$connect$3.L$8;
                                        str38 = (String) httpMcpEndpoint$Companion$connect$3.L$7;
                                        str40 = (String) httpMcpEndpoint$Companion$connect$3.L$6;
                                        str45 = (String) httpMcpEndpoint$Companion$connect$3.L$5;
                                        httpUrl3 = (HttpUrl) httpMcpEndpoint$Companion$connect$3.L$4;
                                        atomicLong5 = (AtomicLong) httpMcpEndpoint$Companion$connect$3.L$3;
                                        map7 = (Map) httpMcpEndpoint$Companion$connect$3.L$2;
                                        okHttpClient7 = (OkHttpClient) httpMcpEndpoint$Companion$connect$3.L$1;
                                        str44 = (String) httpMcpEndpoint$Companion$connect$3.L$0;
                                        try {
                                            ResultKt.throwOnFailure(obj10);
                                            listEmptyList4 = (List) obj10;
                                        } catch (Exception unused) {
                                            listEmptyList4 = CollectionsKt.emptyList();
                                        }
                                        okHttpClient6 = okHttpClient7;
                                        str43 = str44;
                                        atomicLong4 = atomicLong5;
                                        map5 = map7;
                                        i13 = i12;
                                        listEmptyList3 = listEmptyList4;
                                        list4 = listEmptyList;
                                        list5 = list3;
                                        str47 = str39;
                                        str48 = str38;
                                        str49 = str40;
                                        str46 = str45;
                                        objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                        if (thM9752exceptionOrNullimpl == null && (thM9752exceptionOrNullimpl instanceof CancellationException)) {
                                            throw thM9752exceptionOrNullimpl;
                                        }
                                        return objM9749constructorimpl;
                                    }
                                    i10 = httpMcpEndpoint$Companion$connect$3.I$0;
                                    jsonObject5 = (JsonObject) httpMcpEndpoint$Companion$connect$3.L$11;
                                    list3 = (List) httpMcpEndpoint$Companion$connect$3.L$10;
                                    str39 = (String) httpMcpEndpoint$Companion$connect$3.L$9;
                                    str38 = (String) httpMcpEndpoint$Companion$connect$3.L$8;
                                    str40 = (String) httpMcpEndpoint$Companion$connect$3.L$7;
                                    str41 = (String) httpMcpEndpoint$Companion$connect$3.L$6;
                                    httpUrl3 = (HttpUrl) httpMcpEndpoint$Companion$connect$3.L$5;
                                    AtomicLong atomicLong7 = (AtomicLong) httpMcpEndpoint$Companion$connect$3.L$4;
                                    companion5 = (Companion) httpMcpEndpoint$Companion$connect$3.L$3;
                                    Map<String, String> map8 = (Map) httpMcpEndpoint$Companion$connect$3.L$2;
                                    OkHttpClient okHttpClient8 = (OkHttpClient) httpMcpEndpoint$Companion$connect$3.L$1;
                                    String str60 = (String) httpMcpEndpoint$Companion$connect$3.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj10);
                                        okHttpClient6 = okHttpClient8;
                                        map6 = map8;
                                        str37 = str60;
                                        atomicLong4 = atomicLong7;
                                        obj11 = obj11;
                                        try {
                                            listEmptyList2 = (List) obj10;
                                        } catch (Exception unused2) {
                                            listEmptyList2 = CollectionsKt.emptyList();
                                        }
                                    } catch (Exception unused3) {
                                        okHttpClient6 = okHttpClient8;
                                        map6 = map8;
                                        str37 = str60;
                                        atomicLong4 = atomicLong7;
                                        obj11 = obj11;
                                        listEmptyList2 = CollectionsKt.emptyList();
                                        List list6 = listEmptyList2;
                                        int i15 = i10;
                                        jsonObject4 = jsonObject5;
                                        listEmptyList = list6;
                                        String str61 = str41;
                                        i11 = i15;
                                        str42 = str61;
                                        HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$4 = httpMcpEndpoint$Companion$connect$3;
                                        str43 = str37;
                                        map5 = map6;
                                        httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$4;
                                        if (jsonObject4 != null) {
                                            jsonElement3 = (JsonElement) jsonObject4.get((Object) "prompts");
                                        } else {
                                            jsonElement3 = null;
                                        }
                                        if (jsonElement3 instanceof JsonObject) {
                                            try {
                                                httpMcpEndpoint$Companion$connect$2.L$0 = str43;
                                                httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient6;
                                                httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                httpMcpEndpoint$Companion$connect$2.L$3 = atomicLong4;
                                                httpMcpEndpoint$Companion$connect$2.L$4 = httpUrl3;
                                                httpMcpEndpoint$Companion$connect$2.L$5 = str42;
                                                httpMcpEndpoint$Companion$connect$2.L$6 = str40;
                                                httpMcpEndpoint$Companion$connect$2.L$7 = str38;
                                                httpMcpEndpoint$Companion$connect$2.L$8 = str39;
                                                httpMcpEndpoint$Companion$connect$2.L$9 = list3;
                                                httpMcpEndpoint$Companion$connect$2.L$10 = listEmptyList;
                                                httpMcpEndpoint$Companion$connect$2.L$11 = null;
                                                httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                httpMcpEndpoint$Companion$connect$2.I$0 = i11;
                                                httpMcpEndpoint$Companion$connect$2.label = 5;
                                                objListPrompts = companion5.listPrompts(httpUrl3, map5, i11, okHttpClient6, str40, str42, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                                obj9 = obj11;
                                                if (objListPrompts == obj9) {
                                                    return obj9;
                                                }
                                                atomicLong5 = atomicLong4;
                                                map7 = map5;
                                                okHttpClient7 = okHttpClient6;
                                                str44 = str43;
                                                String str62 = str42;
                                                obj10 = objListPrompts;
                                                i12 = i11;
                                                str45 = str62;
                                                listEmptyList4 = (List) obj10;
                                                okHttpClient6 = okHttpClient7;
                                                str43 = str44;
                                                atomicLong4 = atomicLong5;
                                                map5 = map7;
                                                i13 = i12;
                                                listEmptyList3 = listEmptyList4;
                                                list4 = listEmptyList;
                                                list5 = list3;
                                                str47 = str39;
                                                str48 = str38;
                                                str49 = str40;
                                                str46 = str45;
                                            } catch (Exception unused4) {
                                                i12 = i11;
                                                atomicLong5 = atomicLong4;
                                                map7 = map5;
                                                okHttpClient7 = okHttpClient6;
                                                str44 = str43;
                                                str45 = str42;
                                                listEmptyList4 = CollectionsKt.emptyList();
                                            }
                                        } else {
                                            listEmptyList3 = CollectionsKt.emptyList();
                                            str46 = str42;
                                            list4 = listEmptyList;
                                            list5 = list3;
                                            str47 = str39;
                                            str48 = str38;
                                            str49 = str40;
                                            i13 = i11;
                                        }
                                        objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                        if (thM9752exceptionOrNullimpl == null) {
                                        }
                                        return objM9749constructorimpl;
                                    }
                                    List list7 = listEmptyList2;
                                    int i16 = i10;
                                    jsonObject4 = jsonObject5;
                                    listEmptyList = list7;
                                    String str63 = str41;
                                    i11 = i16;
                                    str42 = str63;
                                    HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$5 = httpMcpEndpoint$Companion$connect$3;
                                    str43 = str37;
                                    map5 = map6;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$5;
                                    if (jsonObject4 != null) {
                                        jsonElement3 = (JsonElement) jsonObject4.get((Object) "prompts");
                                    } else {
                                        jsonElement3 = null;
                                    }
                                    if (jsonElement3 instanceof JsonObject) {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str43;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient6;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = atomicLong4;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = httpUrl3;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = str42;
                                        httpMcpEndpoint$Companion$connect$2.L$6 = str40;
                                        httpMcpEndpoint$Companion$connect$2.L$7 = str38;
                                        httpMcpEndpoint$Companion$connect$2.L$8 = str39;
                                        httpMcpEndpoint$Companion$connect$2.L$9 = list3;
                                        httpMcpEndpoint$Companion$connect$2.L$10 = listEmptyList;
                                        httpMcpEndpoint$Companion$connect$2.L$11 = null;
                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                        httpMcpEndpoint$Companion$connect$2.I$0 = i11;
                                        httpMcpEndpoint$Companion$connect$2.label = 5;
                                        objListPrompts = companion5.listPrompts(httpUrl3, map5, i11, okHttpClient6, str40, str42, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                        obj9 = obj11;
                                        if (objListPrompts == obj9) {
                                            return obj9;
                                        }
                                        atomicLong5 = atomicLong4;
                                        map7 = map5;
                                        okHttpClient7 = okHttpClient6;
                                        str44 = str43;
                                        String str64 = str42;
                                        obj10 = objListPrompts;
                                        i12 = i11;
                                        str45 = str64;
                                        listEmptyList4 = (List) obj10;
                                        okHttpClient6 = okHttpClient7;
                                        str43 = str44;
                                        atomicLong4 = atomicLong5;
                                        map5 = map7;
                                        i13 = i12;
                                        listEmptyList3 = listEmptyList4;
                                        list4 = listEmptyList;
                                        list5 = list3;
                                        str47 = str39;
                                        str48 = str38;
                                        str49 = str40;
                                        str46 = str45;
                                    } else {
                                        listEmptyList3 = CollectionsKt.emptyList();
                                        str46 = str42;
                                        list4 = listEmptyList;
                                        list5 = list3;
                                        str47 = str39;
                                        str48 = str38;
                                        str49 = str40;
                                        i13 = i11;
                                    }
                                    objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                    if (thM9752exceptionOrNullimpl == null) {
                                    }
                                    return objM9749constructorimpl;
                                }
                                long j3 = httpMcpEndpoint$Companion$connect$3.J$0;
                                int i17 = httpMcpEndpoint$Companion$connect$3.I$1;
                                int i18 = httpMcpEndpoint$Companion$connect$3.I$0;
                                Ref.ObjectRef objectRef3 = (Ref.ObjectRef) httpMcpEndpoint$Companion$connect$3.L$12;
                                List list8 = (List) httpMcpEndpoint$Companion$connect$3.L$11;
                                String str65 = (String) httpMcpEndpoint$Companion$connect$3.L$10;
                                String str66 = (String) httpMcpEndpoint$Companion$connect$3.L$9;
                                String str67 = (String) httpMcpEndpoint$Companion$connect$3.L$8;
                                String str68 = (String) httpMcpEndpoint$Companion$connect$3.L$7;
                                JsonObject jsonObject6 = (JsonObject) httpMcpEndpoint$Companion$connect$3.L$6;
                                HttpUrl httpUrl6 = (HttpUrl) httpMcpEndpoint$Companion$connect$3.L$5;
                                AtomicLong atomicLong8 = (AtomicLong) httpMcpEndpoint$Companion$connect$3.L$4;
                                Companion companion10 = (Companion) httpMcpEndpoint$Companion$connect$3.L$3;
                                Map<String, String> map9 = (Map) httpMcpEndpoint$Companion$connect$3.L$2;
                                OkHttpClient okHttpClient9 = (OkHttpClient) httpMcpEndpoint$Companion$connect$3.L$1;
                                String str69 = (String) httpMcpEndpoint$Companion$connect$3.L$0;
                                ResultKt.throwOnFailure(obj10);
                                i8 = i18;
                                str13 = "jsonrpc";
                                str12 = "2.0";
                                str50 = "id";
                                str14 = "method";
                                obj4 = "result";
                                str27 = "params";
                                obj5 = "message";
                                obj6 = "error";
                                okHttpClient5 = okHttpClient9;
                                i7 = i17;
                                str31 = str67;
                                str28 = str68;
                                objPostRaw = obj10;
                                j2 = j3;
                                objectRef2 = objectRef3;
                                str29 = str65;
                                str30 = str66;
                                httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                                httpUrl2 = httpUrl6;
                                atomicLong4 = atomicLong8;
                                companion4 = companion10;
                                str32 = str69;
                                list2 = list8;
                                map5 = map9;
                                jsonObject2 = jsonObject6;
                                rawResponse = (RawResponse) objPostRaw;
                                String str512 = str31;
                                code = rawResponse.getCode();
                                String str513 = str28;
                                if (200 <= code || code >= 300) {
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                                }
                                Iterator<T> it = companion4.parseMessages(rawResponse.getBody()).iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!companion4.matchesId((JsonObject) next, j2));
                                JsonObject jsonObject7 = (JsonObject) next;
                                if (jsonObject7 == null) {
                                    throw new McpClientException("MCP tools/list returned no response", null, 2, null);
                                }
                                Object obj12 = obj6;
                                JsonElement jsonElement4 = (JsonElement) jsonObject7.get(obj12);
                                if (jsonElement4 != null) {
                                    JsonObject jsonObject8 = jsonElement4 instanceof JsonObject ? (JsonObject) jsonElement4 : null;
                                    if (jsonObject8 == null || (jsonElement2 = (JsonElement) jsonObject8.get(obj5)) == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (contentOrNull4 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                                        contentOrNull4 = "JSON-RPC error";
                                    }
                                    throw new McpClientException("MCP tools/list rejected: " + contentOrNull4, null, 2, null);
                                }
                                Object obj13 = obj4;
                                Object obj14 = obj5;
                                Object obj15 = jsonObject7.get(obj13);
                                JsonObject jsonObject9 = obj15 instanceof JsonObject ? (JsonObject) obj15 : null;
                                if (jsonObject9 == null) {
                                    throw new McpClientException("MCP tools/list returned no result", null, 2, null);
                                }
                                Object obj16 = jsonObject9.get((Object) "tools");
                                obj6 = obj12;
                                JsonArray jsonArray = obj16 instanceof JsonArray ? (JsonArray) obj16 : null;
                                if (jsonArray != null) {
                                    Iterator<JsonElement> it2 = jsonArray.iterator();
                                    while (it2.hasNext()) {
                                        JsonElement next2 = it2.next();
                                        Iterator<JsonElement> it3 = it2;
                                        JsonObject jsonObject10 = next2 instanceof JsonObject ? (JsonObject) next2 : null;
                                        if (jsonObject10 != null) {
                                            list2.add(McpProtocolKt.mcpToolDescriptor(jsonObject10));
                                            Unit unit = Unit.INSTANCE;
                                        }
                                        it2 = it3;
                                    }
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                Object obj17 = jsonObject9.get((Object) "nextCursor");
                                JsonPrimitive jsonPrimitive3 = obj17 instanceof JsonPrimitive ? (JsonPrimitive) obj17 : null;
                                objectRef2.element = (jsonPrimitive3 == null || (contentOrNull3 = JsonElementKt.getContentOrNull(jsonPrimitive3)) == null || StringsKt.isBlank(contentOrNull3)) ? 0 : contentOrNull3;
                                int i19 = i7 + 1;
                                if (objectRef2.element != 0 && i19 < 20) {
                                    obj5 = obj14;
                                    str21 = str32;
                                    obj4 = obj13;
                                    okHttpClient4 = okHttpClient5;
                                    atomicLong3 = atomicLong4;
                                    httpUrl = httpUrl2;
                                    str17 = str29;
                                    str20 = str512;
                                    i4 = i8;
                                    companion3 = companion4;
                                    i5 = i19;
                                    objectRef = objectRef2;
                                    httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$2;
                                    str19 = str30;
                                    map4 = map5;
                                    arrayList = list2;
                                    str11 = str513;
                                    str15 = str27;
                                    jIncrementAndGet = atomicLong3.incrementAndGet();
                                    str22 = str17;
                                    JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                                    str23 = str20;
                                    str24 = str19;
                                    String str514 = str13;
                                    String str515 = str12;
                                    JsonElementBuildersKt.put(jsonObjectBuilder4, str514, str515);
                                    str13 = str514;
                                    str12 = str515;
                                    String str516 = str50;
                                    JsonElementBuildersKt.put(jsonObjectBuilder4, str516, Boxing.boxLong(jIncrementAndGet));
                                    str50 = str516;
                                    str25 = str14;
                                    JsonElementBuildersKt.put(jsonObjectBuilder4, str25, "tools/list");
                                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder4, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj18) {
                                            return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj18);
                                        }
                                    });
                                    String string4 = jsonObjectBuilder4.build().toString();
                                    httpMcpEndpoint$Companion$connect$3.L$0 = str21;
                                    httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient4;
                                    httpMcpEndpoint$Companion$connect$3.L$2 = map4;
                                    httpMcpEndpoint$Companion$connect$3.L$3 = companion3;
                                    httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong3;
                                    httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                                    httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject2;
                                    httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                                    httpMcpEndpoint$Companion$connect$3.L$8 = str23;
                                    jsonObject3 = jsonObject2;
                                    httpMcpEndpoint$Companion$connect$3.L$9 = str24;
                                    httpMcpEndpoint$Companion$connect$3.L$10 = str22;
                                    list = arrayList;
                                    httpMcpEndpoint$Companion$connect$3.L$11 = list;
                                    httpMcpEndpoint$Companion$connect$3.L$12 = objectRef;
                                    i6 = i4;
                                    httpMcpEndpoint$Companion$connect$3.I$0 = i6;
                                    str26 = str21;
                                    i7 = i5;
                                    httpMcpEndpoint$Companion$connect$3.I$1 = i7;
                                    httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet;
                                    httpMcpEndpoint$Companion$connect$3.label = 3;
                                    objPostRaw = companion3.postRaw(httpUrl, string4, map4, i6, okHttpClient4, str23, str11, httpMcpEndpoint$Companion$connect$3);
                                    obj8 = obj11;
                                    if (objPostRaw == obj8) {
                                        return obj8;
                                    }
                                    i8 = i6;
                                    obj11 = obj8;
                                    str14 = str25;
                                    companion4 = companion3;
                                    objectRef2 = objectRef;
                                    str27 = str15;
                                    map5 = map4;
                                    str28 = str11;
                                    httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                                    list2 = list;
                                    str29 = str22;
                                    str30 = str24;
                                    jsonObject2 = jsonObject3;
                                    okHttpClient5 = okHttpClient4;
                                    atomicLong4 = atomicLong3;
                                    httpUrl2 = httpUrl;
                                    j2 = jIncrementAndGet;
                                    str31 = str23;
                                    str32 = str26;
                                    rawResponse = (RawResponse) objPostRaw;
                                    String str517 = str31;
                                    code = rawResponse.getCode();
                                    String str518 = str28;
                                    if (200 <= code) {
                                    }
                                    throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                                }
                                Object obj18 = jsonObject2.get((Object) "capabilities");
                                jsonObject4 = obj18 instanceof JsonObject ? (JsonObject) obj18 : null;
                                if ((jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "resources") : null) instanceof JsonObject) {
                                    try {
                                        httpMcpEndpoint$Companion$connect$2.L$0 = str32;
                                        httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient5;
                                        httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                        httpMcpEndpoint$Companion$connect$2.L$3 = companion4;
                                        httpMcpEndpoint$Companion$connect$2.L$4 = atomicLong4;
                                        httpMcpEndpoint$Companion$connect$2.L$5 = httpUrl2;
                                        str36 = str518;
                                        try {
                                            httpMcpEndpoint$Companion$connect$2.L$6 = str36;
                                            str35 = str517;
                                            try {
                                                httpMcpEndpoint$Companion$connect$2.L$7 = str35;
                                                str34 = str30;
                                                try {
                                                    httpMcpEndpoint$Companion$connect$2.L$8 = str34;
                                                    str33 = str29;
                                                    try {
                                                        httpMcpEndpoint$Companion$connect$2.L$9 = str33;
                                                        httpMcpEndpoint$Companion$connect$2.L$10 = list2;
                                                        httpMcpEndpoint$Companion$connect$2.L$11 = jsonObject4;
                                                        httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                        i9 = i8;
                                                        try {
                                                            httpMcpEndpoint$Companion$connect$2.I$0 = i9;
                                                            httpMcpEndpoint$Companion$connect$2.label = 4;
                                                            Object objListResources = companion4.listResources(httpUrl2, map5, i9, okHttpClient5, str35, str36, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                                            obj11 = obj11;
                                                            if (objListResources == obj11) {
                                                                return obj11;
                                                            }
                                                            jsonObject5 = jsonObject4;
                                                            i10 = i9;
                                                            str41 = str36;
                                                            OkHttpClient okHttpClient10 = okHttpClient5;
                                                            companion5 = companion4;
                                                            obj10 = objListResources;
                                                            httpUrl3 = httpUrl2;
                                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$2;
                                                            map6 = map5;
                                                            str37 = str32;
                                                            str38 = str34;
                                                            str39 = str33;
                                                            str40 = str35;
                                                            list3 = list2;
                                                            okHttpClient6 = okHttpClient10;
                                                            listEmptyList2 = (List) obj10;
                                                            List list9 = listEmptyList2;
                                                            int i110 = i10;
                                                            jsonObject4 = jsonObject5;
                                                            listEmptyList = list9;
                                                            String str610 = str41;
                                                            i11 = i110;
                                                            str42 = str610;
                                                            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$6 = httpMcpEndpoint$Companion$connect$3;
                                                            str43 = str37;
                                                            map5 = map6;
                                                            httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$6;
                                                        } catch (Exception unused5) {
                                                            obj11 = obj11;
                                                            httpUrl3 = httpUrl2;
                                                            httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$2;
                                                            map6 = map5;
                                                            str37 = str32;
                                                            str38 = str34;
                                                            str39 = str33;
                                                            str40 = str35;
                                                            list3 = list2;
                                                            okHttpClient6 = okHttpClient5;
                                                            companion5 = companion4;
                                                            String str70 = str36;
                                                            jsonObject5 = jsonObject4;
                                                            i10 = i9;
                                                            str41 = str70;
                                                            listEmptyList2 = CollectionsKt.emptyList();
                                                            List list10 = listEmptyList2;
                                                            int i111 = i10;
                                                            jsonObject4 = jsonObject5;
                                                            listEmptyList = list10;
                                                            String str611 = str41;
                                                            i11 = i111;
                                                            str42 = str611;
                                                            HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$7 = httpMcpEndpoint$Companion$connect$3;
                                                            str43 = str37;
                                                            map5 = map6;
                                                            httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$7;
                                                            if (jsonObject4 != null) {
                                                                jsonElement3 = (JsonElement) jsonObject4.get((Object) "prompts");
                                                            } else {
                                                                jsonElement3 = null;
                                                            }
                                                            if (jsonElement3 instanceof JsonObject) {
                                                                httpMcpEndpoint$Companion$connect$2.L$0 = str43;
                                                                httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient6;
                                                                httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                                httpMcpEndpoint$Companion$connect$2.L$3 = atomicLong4;
                                                                httpMcpEndpoint$Companion$connect$2.L$4 = httpUrl3;
                                                                httpMcpEndpoint$Companion$connect$2.L$5 = str42;
                                                                httpMcpEndpoint$Companion$connect$2.L$6 = str40;
                                                                httpMcpEndpoint$Companion$connect$2.L$7 = str38;
                                                                httpMcpEndpoint$Companion$connect$2.L$8 = str39;
                                                                httpMcpEndpoint$Companion$connect$2.L$9 = list3;
                                                                httpMcpEndpoint$Companion$connect$2.L$10 = listEmptyList;
                                                                httpMcpEndpoint$Companion$connect$2.L$11 = null;
                                                                httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                                httpMcpEndpoint$Companion$connect$2.I$0 = i11;
                                                                httpMcpEndpoint$Companion$connect$2.label = 5;
                                                                objListPrompts = companion5.listPrompts(httpUrl3, map5, i11, okHttpClient6, str40, str42, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                                                obj9 = obj11;
                                                                if (objListPrompts == obj9) {
                                                                    return obj9;
                                                                }
                                                                atomicLong5 = atomicLong4;
                                                                map7 = map5;
                                                                okHttpClient7 = okHttpClient6;
                                                                str44 = str43;
                                                                String str612 = str42;
                                                                obj10 = objListPrompts;
                                                                i12 = i11;
                                                                str45 = str612;
                                                                listEmptyList4 = (List) obj10;
                                                                okHttpClient6 = okHttpClient7;
                                                                str43 = str44;
                                                                atomicLong4 = atomicLong5;
                                                                map5 = map7;
                                                                i13 = i12;
                                                                listEmptyList3 = listEmptyList4;
                                                                list4 = listEmptyList;
                                                                list5 = list3;
                                                                str47 = str39;
                                                                str48 = str38;
                                                                str49 = str40;
                                                                str46 = str45;
                                                            } else {
                                                                listEmptyList3 = CollectionsKt.emptyList();
                                                                str46 = str42;
                                                                list4 = listEmptyList;
                                                                list5 = list3;
                                                                str47 = str39;
                                                                str48 = str38;
                                                                str49 = str40;
                                                                i13 = i11;
                                                            }
                                                            objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                                            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                                            if (thM9752exceptionOrNullimpl == null) {
                                                            }
                                                            return objM9749constructorimpl;
                                                        }
                                                    } catch (Exception unused6) {
                                                        i9 = i8;
                                                        httpUrl3 = httpUrl2;
                                                        httpMcpEndpoint$Companion$connect$3 = httpMcpEndpoint$Companion$connect$2;
                                                        map6 = map5;
                                                        str37 = str32;
                                                        str38 = str34;
                                                        str39 = str33;
                                                        str40 = str35;
                                                        list3 = list2;
                                                        okHttpClient6 = okHttpClient5;
                                                        companion5 = companion4;
                                                        String str71 = str36;
                                                        jsonObject5 = jsonObject4;
                                                        i10 = i9;
                                                        str41 = str71;
                                                        listEmptyList2 = CollectionsKt.emptyList();
                                                        List list11 = listEmptyList2;
                                                        int i112 = i10;
                                                        jsonObject4 = jsonObject5;
                                                        listEmptyList = list11;
                                                        String str613 = str41;
                                                        i11 = i112;
                                                        str42 = str613;
                                                        HttpMcpEndpoint$Companion$connect$1 httpMcpEndpoint$Companion$connect$8 = httpMcpEndpoint$Companion$connect$3;
                                                        str43 = str37;
                                                        map5 = map6;
                                                        httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$8;
                                                        if (jsonObject4 != null) {
                                                            jsonElement3 = (JsonElement) jsonObject4.get((Object) "prompts");
                                                        } else {
                                                            jsonElement3 = null;
                                                        }
                                                        if (jsonElement3 instanceof JsonObject) {
                                                            httpMcpEndpoint$Companion$connect$2.L$0 = str43;
                                                            httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient6;
                                                            httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                                            httpMcpEndpoint$Companion$connect$2.L$3 = atomicLong4;
                                                            httpMcpEndpoint$Companion$connect$2.L$4 = httpUrl3;
                                                            httpMcpEndpoint$Companion$connect$2.L$5 = str42;
                                                            httpMcpEndpoint$Companion$connect$2.L$6 = str40;
                                                            httpMcpEndpoint$Companion$connect$2.L$7 = str38;
                                                            httpMcpEndpoint$Companion$connect$2.L$8 = str39;
                                                            httpMcpEndpoint$Companion$connect$2.L$9 = list3;
                                                            httpMcpEndpoint$Companion$connect$2.L$10 = listEmptyList;
                                                            httpMcpEndpoint$Companion$connect$2.L$11 = null;
                                                            httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                                            httpMcpEndpoint$Companion$connect$2.I$0 = i11;
                                                            httpMcpEndpoint$Companion$connect$2.label = 5;
                                                            objListPrompts = companion5.listPrompts(httpUrl3, map5, i11, okHttpClient6, str40, str42, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                                            obj9 = obj11;
                                                            if (objListPrompts == obj9) {
                                                                return obj9;
                                                            }
                                                            atomicLong5 = atomicLong4;
                                                            map7 = map5;
                                                            okHttpClient7 = okHttpClient6;
                                                            str44 = str43;
                                                            String str614 = str42;
                                                            obj10 = objListPrompts;
                                                            i12 = i11;
                                                            str45 = str614;
                                                            listEmptyList4 = (List) obj10;
                                                            okHttpClient6 = okHttpClient7;
                                                            str43 = str44;
                                                            atomicLong4 = atomicLong5;
                                                            map5 = map7;
                                                            i13 = i12;
                                                            listEmptyList3 = listEmptyList4;
                                                            list4 = listEmptyList;
                                                            list5 = list3;
                                                            str47 = str39;
                                                            str48 = str38;
                                                            str49 = str40;
                                                            str46 = str45;
                                                        } else {
                                                            listEmptyList3 = CollectionsKt.emptyList();
                                                            str46 = str42;
                                                            list4 = listEmptyList;
                                                            list5 = list3;
                                                            str47 = str39;
                                                            str48 = str38;
                                                            str49 = str40;
                                                            i13 = i11;
                                                        }
                                                        objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                                        if (thM9752exceptionOrNullimpl == null) {
                                                        }
                                                        return objM9749constructorimpl;
                                                    }
                                                } catch (Exception unused7) {
                                                    str33 = str29;
                                                }
                                            } catch (Exception unused8) {
                                                str33 = str29;
                                                str34 = str30;
                                            }
                                        } catch (Exception unused9) {
                                            str33 = str29;
                                            str34 = str30;
                                            str35 = str517;
                                        }
                                    } catch (Exception unused10) {
                                        str33 = str29;
                                        str34 = str30;
                                        str35 = str517;
                                        str36 = str518;
                                    }
                                } else {
                                    obj11 = obj11;
                                    i11 = i8;
                                    OkHttpClient okHttpClient11 = okHttpClient5;
                                    companion5 = companion4;
                                    str42 = str518;
                                    listEmptyList = CollectionsKt.emptyList();
                                    httpUrl3 = httpUrl2;
                                    str43 = str32;
                                    str38 = str30;
                                    str39 = str29;
                                    str40 = str517;
                                    list3 = list2;
                                    okHttpClient6 = okHttpClient11;
                                }
                                if (jsonObject4 != null) {
                                    jsonElement3 = (JsonElement) jsonObject4.get((Object) "prompts");
                                } else {
                                    jsonElement3 = null;
                                }
                                if (jsonElement3 instanceof JsonObject) {
                                    httpMcpEndpoint$Companion$connect$2.L$0 = str43;
                                    httpMcpEndpoint$Companion$connect$2.L$1 = okHttpClient6;
                                    httpMcpEndpoint$Companion$connect$2.L$2 = map5;
                                    httpMcpEndpoint$Companion$connect$2.L$3 = atomicLong4;
                                    httpMcpEndpoint$Companion$connect$2.L$4 = httpUrl3;
                                    httpMcpEndpoint$Companion$connect$2.L$5 = str42;
                                    httpMcpEndpoint$Companion$connect$2.L$6 = str40;
                                    httpMcpEndpoint$Companion$connect$2.L$7 = str38;
                                    httpMcpEndpoint$Companion$connect$2.L$8 = str39;
                                    httpMcpEndpoint$Companion$connect$2.L$9 = list3;
                                    httpMcpEndpoint$Companion$connect$2.L$10 = listEmptyList;
                                    httpMcpEndpoint$Companion$connect$2.L$11 = null;
                                    httpMcpEndpoint$Companion$connect$2.L$12 = null;
                                    httpMcpEndpoint$Companion$connect$2.I$0 = i11;
                                    httpMcpEndpoint$Companion$connect$2.label = 5;
                                    objListPrompts = companion5.listPrompts(httpUrl3, map5, i11, okHttpClient6, str40, str42, atomicLong4, httpMcpEndpoint$Companion$connect$2);
                                    obj9 = obj11;
                                    if (objListPrompts == obj9) {
                                        return obj9;
                                    }
                                    atomicLong5 = atomicLong4;
                                    map7 = map5;
                                    okHttpClient7 = okHttpClient6;
                                    str44 = str43;
                                    String str615 = str42;
                                    obj10 = objListPrompts;
                                    i12 = i11;
                                    str45 = str615;
                                    listEmptyList4 = (List) obj10;
                                    okHttpClient6 = okHttpClient7;
                                    str43 = str44;
                                    atomicLong4 = atomicLong5;
                                    map5 = map7;
                                    i13 = i12;
                                    listEmptyList3 = listEmptyList4;
                                    list4 = listEmptyList;
                                    list5 = list3;
                                    str47 = str39;
                                    str48 = str38;
                                    str49 = str40;
                                    str46 = str45;
                                } else {
                                    listEmptyList3 = CollectionsKt.emptyList();
                                    str46 = str42;
                                    list4 = listEmptyList;
                                    list5 = list3;
                                    str47 = str39;
                                    str48 = str38;
                                    str49 = str40;
                                    i13 = i11;
                                }
                                objM9749constructorimpl = Result.m9749constructorimpl(new HttpMcpEndpoint(str43, httpUrl3, okHttpClient6, map5, str46, str49, atomicLong4, list5, list4, listEmptyList3, i13, str48, str47, null));
                                thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                                if (thM9752exceptionOrNullimpl == null) {
                                }
                                return objM9749constructorimpl;
                            }
                            long j4 = httpMcpEndpoint$Companion$connect$3.J$0;
                            int i20 = httpMcpEndpoint$Companion$connect$3.I$0;
                            HttpUrl httpUrl7 = (HttpUrl) httpMcpEndpoint$Companion$connect$3.L$6;
                            AtomicLong atomicLong9 = (AtomicLong) httpMcpEndpoint$Companion$connect$3.L$5;
                            Companion companion11 = (Companion) httpMcpEndpoint$Companion$connect$3.L$4;
                            String str72 = (String) httpMcpEndpoint$Companion$connect$3.L$3;
                            Map<String, String> map10 = (Map) httpMcpEndpoint$Companion$connect$3.L$2;
                            OkHttpClient okHttpClient12 = (OkHttpClient) httpMcpEndpoint$Companion$connect$3.L$1;
                            String str73 = (String) httpMcpEndpoint$Companion$connect$3.L$0;
                            ResultKt.throwOnFailure(obj10);
                            str6 = "jsonrpc";
                            str7 = "2.0";
                            str8 = "params";
                            j = j4;
                            map2 = map10;
                            okHttpClient2 = okHttpClient12;
                            obj = obj11;
                            httpUrl = httpUrl7;
                            atomicLong = atomicLong9;
                            str9 = str73;
                            obj2 = obj10;
                            str10 = str72;
                            companion = companion11;
                            i2 = i20;
                        }
                        RawResponse rawResponse2 = (RawResponse) obj2;
                        int code2 = rawResponse2.getCode();
                        if (200 > code2 || code2 >= 300) {
                            throw new McpClientException("MCP initialize returned HTTP " + rawResponse2.getCode(), null, 2, null);
                        }
                        Iterator<T> it4 = companion.parseMessages(rawResponse2.getBody()).iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            Object next3 = it4.next();
                            if (companion.matchesId((JsonObject) next3, j)) {
                                obj3 = next3;
                                break;
                            }
                        }
                        JsonObject jsonObject11 = (JsonObject) obj3;
                        if (jsonObject11 == null) {
                            throw new McpClientException("MCP initialize returned no response", null, 2, null);
                        }
                        JsonElement jsonElement5 = (JsonElement) jsonObject11.get((Object) "error");
                        if (jsonElement5 != null) {
                            JsonObject jsonObject12 = jsonElement5 instanceof JsonObject ? (JsonObject) jsonElement5 : null;
                            if (jsonObject12 == null || (jsonElement = (JsonElement) jsonObject12.get((Object) "message")) == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                                contentOrNull2 = "JSON-RPC error";
                            }
                            throw new McpClientException("MCP initialize rejected: " + contentOrNull2, null, 2, null);
                        }
                        Object obj19 = jsonObject11.get((Object) "result");
                        JsonObject jsonObject13 = obj19 instanceof JsonObject ? (JsonObject) obj19 : null;
                        if (jsonObject13 == null) {
                            throw new McpClientException("MCP initialize returned no result", null, 2, null);
                        }
                        Object obj20 = jsonObject13.get((Object) "protocolVersion");
                        String str74 = str10;
                        JsonPrimitive jsonPrimitive4 = obj20 instanceof JsonPrimitive ? (JsonPrimitive) obj20 : null;
                        str11 = (jsonPrimitive4 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive4)) == null) ? str74 : contentOrNull;
                        String sessionId = rawResponse2.getSessionId();
                        Object obj21 = jsonObject13.get((Object) "serverInfo");
                        obj4 = "result";
                        JsonObject jsonObject14 = obj21 instanceof JsonObject ? (JsonObject) obj21 : null;
                        JsonElement jsonElement6 = jsonObject14 != null ? (JsonElement) jsonObject14.get((Object) "name") : null;
                        JsonPrimitive jsonPrimitive5 = jsonElement6 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement6 : null;
                        String contentOrNull5 = jsonPrimitive5 != null ? JsonElementKt.getContentOrNull(jsonPrimitive5) : null;
                        Object obj22 = jsonObject13.get((Object) "instructions");
                        obj5 = r17;
                        JsonPrimitive jsonPrimitive6 = obj22 instanceof JsonPrimitive ? (JsonPrimitive) obj22 : null;
                        String contentOrNull6 = jsonPrimitive6 != null ? JsonElementKt.getContentOrNull(jsonPrimitive6) : null;
                        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                        obj6 = "error";
                        Object obj23 = obj;
                        String str75 = str6;
                        String str76 = str7;
                        JsonElementBuildersKt.put(jsonObjectBuilder5, str75, str76);
                        str12 = str76;
                        str13 = str75;
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "method", "notifications/initialized");
                        str14 = "method";
                        str15 = str8;
                        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder5, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj24) {
                                return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$7$lambda$6((JsonObjectBuilder) obj24);
                            }
                        });
                        JsonObject jsonObjectBuild = jsonObjectBuilder5.build();
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            String string5 = jsonObjectBuild.toString();
                            httpMcpEndpoint$Companion$connect$3.L$0 = str9;
                            httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient2;
                            httpMcpEndpoint$Companion$connect$3.L$2 = map2;
                            httpMcpEndpoint$Companion$connect$3.L$3 = companion;
                            httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong;
                            httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                            httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject13;
                            httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                            httpMcpEndpoint$Companion$connect$3.L$8 = sessionId;
                            httpMcpEndpoint$Companion$connect$3.L$9 = contentOrNull5;
                            httpMcpEndpoint$Companion$connect$3.L$10 = contentOrNull6;
                            httpMcpEndpoint$Companion$connect$3.I$0 = i2;
                            httpMcpEndpoint$Companion$connect$3.label = 2;
                            Object objPostRaw2 = companion.postRaw(httpUrl, string5, map2, i2, okHttpClient2, sessionId, str11, httpMcpEndpoint$Companion$connect$3);
                            obj7 = obj23;
                            if (objPostRaw2 == obj7) {
                                return obj7;
                            }
                            companion2 = companion;
                            str16 = str9;
                            okHttpClient3 = okHttpClient2;
                            map3 = map2;
                            i3 = i2;
                            str17 = contentOrNull6;
                            atomicLong2 = atomicLong;
                            obj10 = objPostRaw2;
                            JsonObject jsonObject15 = jsonObject13;
                            str18 = sessionId;
                            str19 = contentOrNull5;
                            jsonObject = jsonObject15;
                            objM9749constructorimpl2 = Result.m9749constructorimpl((RawResponse) obj10);
                            thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                            if (thM9752exceptionOrNullimpl2 != null) {
                                throw thM9752exceptionOrNullimpl2;
                            }
                            arrayList = new ArrayList();
                            i4 = i3;
                            i5 = 0;
                            obj11 = obj7;
                            str20 = str18;
                            jsonObject2 = jsonObject;
                            atomicLong3 = atomicLong2;
                            companion3 = companion2;
                            map4 = map3;
                            okHttpClient4 = okHttpClient3;
                            str21 = str16;
                            objectRef = new Ref.ObjectRef();
                            jIncrementAndGet = atomicLong3.incrementAndGet();
                            str22 = str17;
                            JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                            str23 = str20;
                            str24 = str19;
                            String str519 = str13;
                            String str5110 = str12;
                            JsonElementBuildersKt.put(jsonObjectBuilder6, str519, str5110);
                            str13 = str519;
                            str12 = str5110;
                            String str5111 = str50;
                            JsonElementBuildersKt.put(jsonObjectBuilder6, str5111, Boxing.boxLong(jIncrementAndGet));
                            str50 = str5111;
                            str25 = str14;
                            JsonElementBuildersKt.put(jsonObjectBuilder6, str25, "tools/list");
                            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder6, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj110) {
                                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj110);
                                }
                            });
                            String string6 = jsonObjectBuilder6.build().toString();
                            httpMcpEndpoint$Companion$connect$3.L$0 = str21;
                            httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient4;
                            httpMcpEndpoint$Companion$connect$3.L$2 = map4;
                            httpMcpEndpoint$Companion$connect$3.L$3 = companion3;
                            httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong3;
                            httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                            httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject2;
                            httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                            httpMcpEndpoint$Companion$connect$3.L$8 = str23;
                            jsonObject3 = jsonObject2;
                            httpMcpEndpoint$Companion$connect$3.L$9 = str24;
                            httpMcpEndpoint$Companion$connect$3.L$10 = str22;
                            list = arrayList;
                            httpMcpEndpoint$Companion$connect$3.L$11 = list;
                            httpMcpEndpoint$Companion$connect$3.L$12 = objectRef;
                            i6 = i4;
                            httpMcpEndpoint$Companion$connect$3.I$0 = i6;
                            str26 = str21;
                            i7 = i5;
                            httpMcpEndpoint$Companion$connect$3.I$1 = i7;
                            httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet;
                            httpMcpEndpoint$Companion$connect$3.label = 3;
                            objPostRaw = companion3.postRaw(httpUrl, string6, map4, i6, okHttpClient4, str23, str11, httpMcpEndpoint$Companion$connect$3);
                            obj8 = obj11;
                            if (objPostRaw == obj8) {
                                return obj8;
                            }
                            i8 = i6;
                            obj11 = obj8;
                            str14 = str25;
                            companion4 = companion3;
                            objectRef2 = objectRef;
                            str27 = str15;
                            map5 = map4;
                            str28 = str11;
                            httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                            list2 = list;
                            str29 = str22;
                            str30 = str24;
                            jsonObject2 = jsonObject3;
                            okHttpClient5 = okHttpClient4;
                            atomicLong4 = atomicLong3;
                            httpUrl2 = httpUrl;
                            j2 = jIncrementAndGet;
                            str31 = str23;
                            str32 = str26;
                            rawResponse = (RawResponse) objPostRaw;
                            String str5112 = str31;
                            code = rawResponse.getCode();
                            String str5113 = str28;
                            if (200 <= code) {
                            }
                            throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                        } catch (Throwable th3) {
                            th = th3;
                            obj7 = obj23;
                            companion2 = companion;
                            str16 = str9;
                            okHttpClient3 = okHttpClient2;
                            map3 = map2;
                            i3 = i2;
                            str17 = contentOrNull6;
                            atomicLong2 = atomicLong;
                            JsonObject jsonObject16 = jsonObject13;
                            str18 = sessionId;
                            str19 = contentOrNull5;
                            jsonObject = jsonObject16;
                            Result.Companion companion13 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                            if (thM9752exceptionOrNullimpl2 != null) {
                                throw thM9752exceptionOrNullimpl2;
                            }
                            arrayList = new ArrayList();
                            i4 = i3;
                            i5 = 0;
                            obj11 = obj7;
                            str20 = str18;
                            jsonObject2 = jsonObject;
                            atomicLong3 = atomicLong2;
                            companion3 = companion2;
                            map4 = map3;
                            okHttpClient4 = okHttpClient3;
                            str21 = str16;
                            objectRef = new Ref.ObjectRef();
                            jIncrementAndGet = atomicLong3.incrementAndGet();
                            str22 = str17;
                            JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
                            str23 = str20;
                            str24 = str19;
                            String str5114 = str13;
                            String str5115 = str12;
                            JsonElementBuildersKt.put(jsonObjectBuilder7, str5114, str5115);
                            str13 = str5114;
                            str12 = str5115;
                            String str5116 = str50;
                            JsonElementBuildersKt.put(jsonObjectBuilder7, str5116, Boxing.boxLong(jIncrementAndGet));
                            str50 = str5116;
                            str25 = str14;
                            JsonElementBuildersKt.put(jsonObjectBuilder7, str25, "tools/list");
                            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder7, str15, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj110) {
                                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$12$lambda$11(objectRef, (JsonObjectBuilder) obj110);
                                }
                            });
                            String string7 = jsonObjectBuilder7.build().toString();
                            httpMcpEndpoint$Companion$connect$3.L$0 = str21;
                            httpMcpEndpoint$Companion$connect$3.L$1 = okHttpClient4;
                            httpMcpEndpoint$Companion$connect$3.L$2 = map4;
                            httpMcpEndpoint$Companion$connect$3.L$3 = companion3;
                            httpMcpEndpoint$Companion$connect$3.L$4 = atomicLong3;
                            httpMcpEndpoint$Companion$connect$3.L$5 = httpUrl;
                            httpMcpEndpoint$Companion$connect$3.L$6 = jsonObject2;
                            httpMcpEndpoint$Companion$connect$3.L$7 = str11;
                            httpMcpEndpoint$Companion$connect$3.L$8 = str23;
                            jsonObject3 = jsonObject2;
                            httpMcpEndpoint$Companion$connect$3.L$9 = str24;
                            httpMcpEndpoint$Companion$connect$3.L$10 = str22;
                            list = arrayList;
                            httpMcpEndpoint$Companion$connect$3.L$11 = list;
                            httpMcpEndpoint$Companion$connect$3.L$12 = objectRef;
                            i6 = i4;
                            httpMcpEndpoint$Companion$connect$3.I$0 = i6;
                            str26 = str21;
                            i7 = i5;
                            httpMcpEndpoint$Companion$connect$3.I$1 = i7;
                            httpMcpEndpoint$Companion$connect$3.J$0 = jIncrementAndGet;
                            httpMcpEndpoint$Companion$connect$3.label = 3;
                            objPostRaw = companion3.postRaw(httpUrl, string7, map4, i6, okHttpClient4, str23, str11, httpMcpEndpoint$Companion$connect$3);
                            obj8 = obj11;
                            if (objPostRaw == obj8) {
                                return obj8;
                            }
                            i8 = i6;
                            obj11 = obj8;
                            str14 = str25;
                            companion4 = companion3;
                            objectRef2 = objectRef;
                            str27 = str15;
                            map5 = map4;
                            str28 = str11;
                            httpMcpEndpoint$Companion$connect$2 = httpMcpEndpoint$Companion$connect$3;
                            list2 = list;
                            str29 = str22;
                            str30 = str24;
                            jsonObject2 = jsonObject3;
                            okHttpClient5 = okHttpClient4;
                            atomicLong4 = atomicLong3;
                            httpUrl2 = httpUrl;
                            j2 = jIncrementAndGet;
                            str31 = str23;
                            str32 = str26;
                            rawResponse = (RawResponse) objPostRaw;
                            String str5117 = str31;
                            code = rawResponse.getCode();
                            String str5118 = str28;
                            if (200 <= code) {
                            }
                            throw new McpClientException("MCP tools/list returned HTTP " + rawResponse.getCode(), null, 2, null);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Throwable th4) {
                    Result.Companion companion14 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3(String str, final String str2, final String str3, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "protocolVersion", str);
            JsonElementBuildersKt.putJsonObject(putJsonObject, "capabilities", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$1((JsonObjectBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(putJsonObject, "clientInfo", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$2(str2, str3, (JsonObjectBuilder) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$1(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$4$lambda$3$lambda$2(String str, String str2, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "name", str);
            JsonElementBuildersKt.put(putJsonObject, "version", str2);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$7$lambda$6(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit connect_tZkwj4A$lambda$17$lambda$12$lambda$11(Ref.ObjectRef objectRef, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String str = (String) objectRef.element;
            if (str != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", str);
            }
            return Unit.INSTANCE;
        }

        private final boolean matchesId(JsonObject jsonObject, long j) {
            String contentOrNull;
            Long longOrNull;
            Object obj = jsonObject.get("id");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null || longOrNull.longValue() != j) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:26:0x012a  */
        /* JADX WARN: Code duplicated, block: B:29:0x013c A[LOOP:0: B:24:0x0124->B:29:0x013c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:81:0x0140 A[EDGE_INSN: B:81:0x0140->B:31:0x0140 BREAK  A[LOOP:0: B:24:0x0124->B:29:0x013c], SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00f8 -> B:19:0x0104). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object listResources(okhttp3.HttpUrl r25, java.util.Map<java.lang.String, java.lang.String> r26, int r27, okhttp3.OkHttpClient r28, java.lang.String r29, java.lang.String r30, java.util.concurrent.atomic.AtomicLong r31, kotlin.coroutines.Continuation<? super java.util.List<com.wangzan101.mika.core.cap.mcp.McpResourceDescriptor>> r32) {
            /*
                Method dump skipped, instruction units count: 538
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint.Companion.listResources(okhttp3.HttpUrl, java.util.Map, int, okhttp3.OkHttpClient, java.lang.String, java.lang.String, java.util.concurrent.atomic.AtomicLong, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit listResources$lambda$21$lambda$20(Ref.ObjectRef objectRef, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String str = (String) objectRef.element;
            if (str != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", str);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:26:0x012a  */
        /* JADX WARN: Code duplicated, block: B:29:0x013c A[LOOP:0: B:24:0x0124->B:29:0x013c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:81:0x0140 A[EDGE_INSN: B:81:0x0140->B:31:0x0140 BREAK  A[LOOP:0: B:24:0x0124->B:29:0x013c], SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00f8 -> B:19:0x0104). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object listPrompts(okhttp3.HttpUrl r25, java.util.Map<java.lang.String, java.lang.String> r26, int r27, okhttp3.OkHttpClient r28, java.lang.String r29, java.lang.String r30, java.util.concurrent.atomic.AtomicLong r31, kotlin.coroutines.Continuation<? super java.util.List<com.wangzan101.mika.core.cap.mcp.McpPromptDescriptor>> r32) {
            /*
                Method dump skipped, instruction units count: 538
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint.Companion.listPrompts(okhttp3.HttpUrl, java.util.Map, int, okhttp3.OkHttpClient, java.lang.String, java.lang.String, java.util.concurrent.atomic.AtomicLong, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit listPrompts$lambda$29$lambda$28(Ref.ObjectRef objectRef, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            String str = (String) objectRef.element;
            if (str != null) {
                JsonElementBuildersKt.put(putJsonObject, "cursor", str);
            }
            return Unit.INSTANCE;
        }

        private final List<JsonObject> parseMessages(String body) {
            Object objM9749constructorimpl;
            String str = body;
            if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "{", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    JsonElement toJsonElement = HttpMcpEndpoint.json.parseToJsonElement(body);
                    objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return CollectionsKt.listOfNotNull(Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            for (String str2 : StringsKt.lineSequence(str)) {
                if (StringsKt.isBlank(str2)) {
                    parseMessages$flush(sb, arrayList);
                } else if (StringsKt.startsWith$default(str2, "data:", false, 2, (Object) null)) {
                    sb.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(str2, (CharSequence) "data:")).toString());
                }
            }
            parseMessages$flush(sb, arrayList);
            return arrayList;
        }

        private static final void parseMessages$flush(StringBuilder sb, List<JsonObject> list) {
            Object objM9749constructorimpl;
            if (sb.length() > 0) {
                Companion companion = HttpMcpEndpoint.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Json json = HttpMcpEndpoint.json;
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    JsonElement toJsonElement = json.parseToJsonElement(string);
                    objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                JsonObject jsonObject = (JsonObject) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
                if (jsonObject != null) {
                    list.add(jsonObject);
                }
                StringsKt.clear(sb);
            }
        }

        static /* synthetic */ Object postRaw$default(Companion companion, HttpUrl httpUrl, String str, Map map, int i, OkHttpClient okHttpClient, String str2, String str3, Continuation continuation, int i2, Object obj) {
            return companion.postRaw(httpUrl, str, map, i, okHttpClient, (i2 & 32) != 0 ? null : str2, (i2 & 64) != 0 ? null : str3, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object postRaw(HttpUrl httpUrl, String str, Map<String, String> map, int i, OkHttpClient okHttpClient, String str2, String str3, Continuation<? super RawResponse> continuation) {
            Request.Builder builderHeader = new Request.Builder().url(httpUrl).header("Content-Type", "application/json").header("Accept", "application/json, text/event-stream");
            if (str3 != null) {
                builderHeader.header("MCP-Protocol-Version", str3);
            }
            if (str2 != null) {
                builderHeader.header("MCP-Session-Id", str2);
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!StringsKt.equals(key, "Content-Type", true) && !StringsKt.equals(key, "Accept", true)) {
                    builderHeader.header(key, value);
                }
            }
            return AwaitBodyKt.awaitBody(okHttpClient.newBuilder().callTimeout(i, TimeUnit.SECONDS).followRedirects(false).followSslRedirects(false).build().newCall(builderHeader.post(RequestBody.INSTANCE.create(str, HttpMcpClientKt.JSON_MEDIA)).build()), Boxing.boxInt(i), new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.HttpMcpEndpoint$Companion$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HttpMcpEndpoint.Companion.postRaw$lambda$38((Response) obj);
                }
            }, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RawResponse postRaw$lambda$38(Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            int iCode = response.code();
            String strHeader$default = Response.header$default(response, "Mcp-Session-Id", null, 2, null);
            ResponseBody responseBodyBody = response.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            return new RawResponse(iCode, strHeader$default, strString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: HttpMcpClient.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/HttpMcpEndpoint$Companion$RawResponse;", "", "code", "", "sessionId", "", "body", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getSessionId", "()Ljava/lang/String;", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        static final /* data */ class RawResponse {
            private final String body;
            private final int code;
            private final String sessionId;

            public static /* synthetic */ RawResponse copy$default(RawResponse rawResponse, int i, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = rawResponse.code;
                }
                if ((i2 & 2) != 0) {
                    str = rawResponse.sessionId;
                }
                if ((i2 & 4) != 0) {
                    str2 = rawResponse.body;
                }
                return rawResponse.copy(i, str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCode() {
                return this.code;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getBody() {
                return this.body;
            }

            public final RawResponse copy(int code, String sessionId, String body) {
                Intrinsics.checkNotNullParameter(body, "body");
                return new RawResponse(code, sessionId, body);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RawResponse)) {
                    return false;
                }
                RawResponse rawResponse = (RawResponse) other;
                return this.code == rawResponse.code && Intrinsics.areEqual(this.sessionId, rawResponse.sessionId) && Intrinsics.areEqual(this.body, rawResponse.body);
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.code) * 31;
                String str = this.sessionId;
                return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.body.hashCode();
            }

            public String toString() {
                return "RawResponse(code=" + this.code + ", sessionId=" + this.sessionId + ", body=" + this.body + ")";
            }

            public RawResponse(int i, String str, String body) {
                Intrinsics.checkNotNullParameter(body, "body");
                this.code = i;
                this.sessionId = str;
                this.body = body;
            }

            public final String getBody() {
                return this.body;
            }

            public final int getCode() {
                return this.code;
            }

            public final String getSessionId() {
                return this.sessionId;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$15(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
