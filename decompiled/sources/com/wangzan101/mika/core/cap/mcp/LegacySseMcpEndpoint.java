package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.Closeable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u00ad\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013\u0012\"\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001a\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013H\u0016J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010*J\u001e\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010.J\u001e\u0010/\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010.J\u001e\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00042\u0006\u00102\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010.J\b\u00103\u001a\u000204H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0019\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/LegacySseMcpEndpoint;", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "timeoutSec", "", "sseCall", "Lokhttp3/Call;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tools", "", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "post", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lokhttp3/Response;", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/concurrent/atomic/AtomicLong;ILokhttp3/Call;Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function2;", "getServerName", "getInstructions", "readResource", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", "name", "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_CALL, "rpc", "method", "params", AppAfterTask.CLOSE, "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LegacySseMcpEndpoint implements McpEndpoint, Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MediaType JSON_MEDIA = MediaType.INSTANCE.get("application/json");
    public static final String PROTOCOL_VERSION = "2024-11-05";
    private final AtomicLong ids;
    private final String instructions;
    private final ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> pending;
    private final Function2<String, Continuation<? super Response>, Object> post;
    private final List<McpPromptDescriptor> prompts;
    private final List<McpResourceDescriptor> resources;
    private final CoroutineScope scope;
    private final String serverId;
    private final String serverName;
    private final Call sseCall;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {84}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return LegacySseMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {71}, m = "getPrompt", n = {}, s = {})
    static final class C12611 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12611(Continuation<? super C12611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {}, l = {63}, m = "readResource", n = {}, s = {})
    static final class C12621 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12621(Continuation<? super C12621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint", f = "LegacySseMcpClient.kt", i = {0, 0, 0, 1, 1}, l = {111, 114}, m = "rpc", n = {"method", "deferred", "id", "method", "id"}, s = {"L$0", "L$1", "J$0", "L$0", "J$0"})
    static final class C12631 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12631(Continuation<? super C12631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LegacySseMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ LegacySseMcpEndpoint(String str, ConcurrentHashMap concurrentHashMap, AtomicLong atomicLong, int i, Call call, CoroutineScope coroutineScope, List list, List list2, List list3, Function2 function2, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, concurrentHashMap, atomicLong, i, call, coroutineScope, list, list2, list3, function2, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LegacySseMcpEndpoint(String str, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, AtomicLong atomicLong, int i, Call call, CoroutineScope coroutineScope, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, Function2<? super String, ? super Continuation<? super Response>, ? extends Object> function2, String str2, String str3) {
        this.serverId = str;
        this.pending = concurrentHashMap;
        this.ids = atomicLong;
        this.timeoutSec = i;
        this.sseCall = call;
        this.scope = coroutineScope;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.post = function2;
        this.serverName = str2;
        this.instructions = str3;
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
    public Object readResource(String str, Continuation<? super McpResult> continuation) throws Throwable {
        C12621 c12621;
        McpResult mcpResult;
        LegacyResultReader legacyResultReader;
        if (continuation instanceof C12621) {
            c12621 = (C12621) continuation;
            if ((c12621.label & Integer.MIN_VALUE) != 0) {
                c12621.label -= Integer.MIN_VALUE;
            } else {
                c12621 = new C12621(continuation);
            }
        } else {
            c12621 = new C12621(continuation);
        }
        Object obj = c12621.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12621.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyResultReader legacyResultReader2 = LegacyResultReader.INSTANCE;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "uri", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12621.L$0 = legacyResultReader2;
                c12621.label = 1;
                Object objRpc = rpc("resources/read", jsonObjectBuild, c12621);
                if (objRpc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRpc;
                legacyResultReader = legacyResultReader2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                legacyResultReader = (LegacyResultReader) c12621.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return legacyResultReader.resultToResource((JsonObject) obj);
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
    public Object getPrompt(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) throws Throwable {
        C12611 c12611;
        McpResult mcpResult;
        LegacyResultReader legacyResultReader;
        if (continuation instanceof C12611) {
            c12611 = (C12611) continuation;
            if ((c12611.label & Integer.MIN_VALUE) != 0) {
                c12611.label -= Integer.MIN_VALUE;
            } else {
                c12611 = new C12611(continuation);
            }
        } else {
            c12611 = new C12611(continuation);
        }
        Object obj = c12611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12611.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LegacyResultReader legacyResultReader2 = LegacyResultReader.INSTANCE;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", str);
                jsonObjectBuilder.put("arguments", jsonObject);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12611.L$0 = legacyResultReader2;
                c12611.label = 1;
                Object objRpc = rpc("prompts/get", jsonObjectBuild, c12611);
                if (objRpc == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRpc;
                legacyResultReader = legacyResultReader2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                legacyResultReader = (LegacyResultReader) c12611.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return legacyResultReader.resultToPrompt((JsonObject) obj);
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
    public Object call(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) throws Throwable {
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
                return LegacyResultReader.INSTANCE.resultToMcpResult((JsonObject) objRpc);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    public final Object rpc(String str, final JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
        C12631 c12631;
        long j;
        String str2;
        CompletableDeferred<JsonObject> completableDeferred;
        long j2;
        Closeable closeable;
        int iCode;
        String str3;
        if (continuation instanceof C12631) {
            c12631 = (C12631) continuation;
            if ((c12631.label & Integer.MIN_VALUE) != 0) {
                c12631.label -= Integer.MIN_VALUE;
            } else {
                c12631 = new C12631(continuation);
            }
        } else {
            c12631 = new C12631(continuation);
        }
        Object objWithTimeoutOrNull = c12631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12631.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long jIncrementAndGet = this.ids.incrementAndGet();
            CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            this.pending.put(Boxing.boxLong(jIncrementAndGet), completableDeferredCompletableDeferred$default);
            try {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet));
                JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LegacySseMcpEndpoint.rpc$lambda$6$lambda$5(jsonObject, (JsonObjectBuilder) obj);
                    }
                });
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                Function2<String, Continuation<? super Response>, Object> function2 = this.post;
                String string = jsonObjectBuild.toString();
                c12631.L$0 = str;
                c12631.L$1 = completableDeferredCompletableDeferred$default;
                c12631.J$0 = jIncrementAndGet;
                c12631.label = 1;
                Object objInvoke = function2.invoke(string, c12631);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                completableDeferred = completableDeferredCompletableDeferred$default;
                objWithTimeoutOrNull = objInvoke;
                j2 = jIncrementAndGet;
                closeable = (Closeable) objWithTimeoutOrNull;
                Response response = (Response) closeable;
                iCode = response.code();
                if (200 <= iCode) {
                }
                throw new McpClientException("MCP server returned HTTP " + response.code() + " for " + str2, null, 2, null);
            } catch (Throwable th) {
                th = th;
                j = jIncrementAndGet;
                this.pending.remove(Boxing.boxLong(j));
                throw th;
            }
        }
        if (i == 1) {
            j2 = c12631.J$0;
            completableDeferred = (CompletableDeferred) c12631.L$1;
            str2 = (String) c12631.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                closeable = (Closeable) objWithTimeoutOrNull;
                try {
                    Response response2 = (Response) closeable;
                    iCode = response2.code();
                    if (200 <= iCode || iCode >= 300) {
                        throw new McpClientException("MCP server returned HTTP " + response2.code() + " for " + str2, null, 2, null);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(closeable, null);
                    long j3 = ((long) this.timeoutSec) * 1000;
                    LegacySseMcpEndpoint$rpc$message$1 legacySseMcpEndpoint$rpc$message$1 = new LegacySseMcpEndpoint$rpc$message$1(completableDeferred, null);
                    c12631.L$0 = str2;
                    c12631.L$1 = null;
                    c12631.J$0 = j2;
                    c12631.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j3, legacySseMcpEndpoint$rpc$message$1, c12631);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = j2;
                    str3 = str2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(closeable, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                j = j2;
                this.pending.remove(Boxing.boxLong(j));
                throw th;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c12631.J$0;
            str3 = (String) c12631.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            } catch (Throwable th5) {
                th = th5;
                this.pending.remove(Boxing.boxLong(j));
                throw th;
            }
        }
        JsonObject jsonObject2 = (JsonObject) objWithTimeoutOrNull;
        if (jsonObject2 == null) {
            throw new McpClientException("MCP server did not answer " + str3 + " in time", null, 2, null);
        }
        JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "error");
        if (jsonElement != null) {
            throw new McpClientException("MCP server rejected " + str3 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
        }
        Object obj = jsonObject2.get((Object) "result");
        JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject3 == null) {
            throw new McpClientException("MCP server returned no result for " + str3, null, 2, null);
        }
        this.pending.remove(Boxing.boxLong(j));
        return jsonObject3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rpc$lambda$6$lambda$5(JsonObject jsonObject, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            putJsonObject.put(entry.getKey(), entry.getValue());
        }
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.sseCall.cancel();
        IOException iOException = new IOException("MCP SSE connection closed");
        Collection<CompletableDeferred<JsonObject>> collectionValues = this.pending.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((CompletableDeferred) it.next()).completeExceptionally(iOException);
        }
        this.pending.clear();
    }

    /* JADX INFO: compiled from: LegacySseMcpClient.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jn\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001f0!H\u0082@¢\u0006\u0002\u0010$J\u001a\u0010%\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/LegacySseMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "JSON_MEDIA", "Lokhttp3/MediaType;", "connect", "Lkotlin/Result;", "Lcom/wangzan101/mika/core/cap/mcp/LegacySseMcpEndpoint;", "serverId", ImagesContract.URL, ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "timeoutSec", "", "clientName", "clientVersion", "protocolVersion", "connect-tZkwj4A", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readEvents", "", "base", "Lokhttp3/HttpUrl;", "body", "Lokhttp3/ResponseBody;", "endpointUrl", "Lkotlinx/coroutines/CompletableDeferred;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/serialization/json/JsonObject;", "(Lokhttp3/HttpUrl;Lokhttp3/ResponseBody;Lkotlinx/coroutines/CompletableDeferred;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveEndpoint", "payload", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:62:0x024b A[Catch: all -> 0x0300, TRY_LEAVE, TryCatch #0 {all -> 0x0300, blocks: (B:60:0x0247, B:62:0x024b, B:71:0x02f6, B:72:0x02ff), top: B:95:0x0247 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x02b2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:65:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:71:0x02f6 A[Catch: all -> 0x0300, TRY_ENTER, TryCatch #0 {all -> 0x0300, blocks: (B:60:0x0247, B:62:0x024b, B:71:0x02f6, B:72:0x02ff), top: B:95:0x0247 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        /* JADX INFO: renamed from: connect-tZkwj4A, reason: not valid java name */
        public final Object m7550connecttZkwj4A(String str, String str2, OkHttpClient okHttpClient, Map<String, String> map, int i, String str3, String str4, String str5, Continuation<? super Result<LegacySseMcpEndpoint>> continuation) {
            LegacySseMcpEndpoint$Companion$connect$1 legacySseMcpEndpoint$Companion$connect$1;
            HttpUrl httpUrl;
            OkHttpClient okHttpClientBuild;
            Call callNewCall;
            Map<String, String> map2;
            String str6;
            String str7;
            String str8;
            Companion companion;
            int i2;
            Object obj;
            String str9;
            CoroutineScope CoroutineScope;
            Job jobLaunch$default;
            Call call;
            ResponseBody responseBody;
            Call call2;
            Object obj2;
            Call call3;
            Map<String, String> map3;
            String str10;
            String str11;
            OkHttpClient okHttpClient2;
            ConcurrentHashMap concurrentHashMap;
            int i3;
            CoroutineScope coroutineScope;
            HttpUrl httpUrl2;
            AtomicLong atomicLong;
            int i4;
            ConcurrentHashMap concurrentHashMap2;
            String str12;
            OkHttpClient okHttpClient3;
            AtomicLong atomicLong2;
            HttpUrl httpUrl3;
            Map<String, String> map4;
            int i5;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$1) {
                legacySseMcpEndpoint$Companion$connect$1 = (LegacySseMcpEndpoint$Companion$connect$1) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$1 = new LegacySseMcpEndpoint$Companion$connect$1(this, continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$1 = new LegacySseMcpEndpoint$Companion$connect$1(this, continuation);
            }
            Object objWithTimeoutOrNull = legacySseMcpEndpoint$Companion$connect$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = legacySseMcpEndpoint$Companion$connect$1.label;
            try {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            int i7 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                            Job job = (Job) legacySseMcpEndpoint$Companion$connect$1.L$10;
                            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$1.L$9;
                            CoroutineScope coroutineScope2 = (CoroutineScope) legacySseMcpEndpoint$Companion$connect$1.L$8;
                            ResponseBody responseBody2 = (ResponseBody) legacySseMcpEndpoint$Companion$connect$1.L$7;
                            Call call4 = (Call) legacySseMcpEndpoint$Companion$connect$1.L$6;
                            okHttpClient2 = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$5;
                            String str13 = (String) legacySseMcpEndpoint$Companion$connect$1.L$4;
                            String str14 = (String) legacySseMcpEndpoint$Companion$connect$1.L$3;
                            str10 = (String) legacySseMcpEndpoint$Companion$connect$1.L$2;
                            Map<String, String> map5 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                            str11 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                            try {
                                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                                map3 = map5;
                                responseBody = responseBody2;
                                str7 = str14;
                                i3 = i7;
                                obj2 = coroutine_suspended;
                                jobLaunch$default = job;
                                concurrentHashMap = concurrentHashMap3;
                                call3 = call4;
                                str8 = str13;
                                CoroutineScope = coroutineScope2;
                                try {
                                    httpUrl2 = (HttpUrl) objWithTimeoutOrNull;
                                    if (httpUrl2 != null) {
                                        throw new McpClientException("legacy MCP SSE did not provide an endpoint", null, 2, null);
                                    }
                                    String str15 = str7;
                                    String str16 = str8;
                                    atomicLong = new AtomicLong(0L);
                                    LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$1 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(atomicLong, concurrentHashMap, i3, httpUrl2, map3, okHttpClient2, null);
                                    LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$2 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(httpUrl2, map3, okHttpClient2, i3, null);
                                    legacySseMcpEndpoint$Companion$connect$1.L$0 = str11;
                                    legacySseMcpEndpoint$Companion$connect$1.L$1 = map3;
                                    legacySseMcpEndpoint$Companion$connect$1.L$2 = okHttpClient2;
                                    legacySseMcpEndpoint$Companion$connect$1.L$3 = call3;
                                    legacySseMcpEndpoint$Companion$connect$1.L$4 = responseBody;
                                    legacySseMcpEndpoint$Companion$connect$1.L$5 = CoroutineScope;
                                    legacySseMcpEndpoint$Companion$connect$1.L$6 = concurrentHashMap;
                                    legacySseMcpEndpoint$Companion$connect$1.L$7 = jobLaunch$default;
                                    legacySseMcpEndpoint$Companion$connect$1.L$8 = httpUrl2;
                                    legacySseMcpEndpoint$Companion$connect$1.L$9 = atomicLong;
                                    legacySseMcpEndpoint$Companion$connect$1.L$10 = null;
                                    legacySseMcpEndpoint$Companion$connect$1.I$0 = i3;
                                    legacySseMcpEndpoint$Companion$connect$1.label = 3;
                                    objWithTimeoutOrNull = McpHandshakeKt.mcpHandshake(str16, str10, str15, legacySseMcpEndpoint$Companion$connect$2$handshake$1, legacySseMcpEndpoint$Companion$connect$2$handshake$2, legacySseMcpEndpoint$Companion$connect$1);
                                    if (objWithTimeoutOrNull == obj2) {
                                        return obj2;
                                    }
                                    i4 = i3;
                                    call2 = call3;
                                    concurrentHashMap2 = concurrentHashMap;
                                    str12 = str11;
                                    okHttpClient3 = okHttpClient2;
                                    coroutineScope = CoroutineScope;
                                    atomicLong2 = atomicLong;
                                    httpUrl3 = httpUrl2;
                                    map4 = map3;
                                } catch (Throwable th) {
                                    th = th;
                                    call2 = call3;
                                    coroutineScope = CoroutineScope;
                                    i5 = 1;
                                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, i5, (Object) null);
                                    CoroutineScopeKt.cancel$default(coroutineScope, null, i5, null);
                                    call2.cancel();
                                    responseBody.close();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                jobLaunch$default = job;
                                coroutineScope = coroutineScope2;
                                i5 = 1;
                                responseBody = responseBody2;
                                call2 = call4;
                            }
                        } else {
                            if (i6 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i4 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                            AtomicLong atomicLong3 = (AtomicLong) legacySseMcpEndpoint$Companion$connect$1.L$9;
                            httpUrl3 = (HttpUrl) legacySseMcpEndpoint$Companion$connect$1.L$8;
                            jobLaunch$default = (Job) legacySseMcpEndpoint$Companion$connect$1.L$7;
                            ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$1.L$6;
                            coroutineScope = (CoroutineScope) legacySseMcpEndpoint$Companion$connect$1.L$5;
                            responseBody = (ResponseBody) legacySseMcpEndpoint$Companion$connect$1.L$4;
                            call2 = (Call) legacySseMcpEndpoint$Companion$connect$1.L$3;
                            okHttpClient3 = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$2;
                            map4 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                            String str17 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                            try {
                                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                                atomicLong2 = atomicLong3;
                                str12 = str17;
                                concurrentHashMap2 = concurrentHashMap4;
                            } catch (Throwable th3) {
                                th = th3;
                                i5 = 1;
                            }
                        }
                        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, i5, (Object) null);
                        CoroutineScopeKt.cancel$default(coroutineScope, null, i5, null);
                        call2.cancel();
                        responseBody.close();
                        throw th;
                    }
                    i2 = legacySseMcpEndpoint$Companion$connect$1.I$0;
                    Call call5 = (Call) legacySseMcpEndpoint$Companion$connect$1.L$8;
                    HttpUrl httpUrl4 = (HttpUrl) legacySseMcpEndpoint$Companion$connect$1.L$7;
                    okHttpClientBuild = (OkHttpClient) legacySseMcpEndpoint$Companion$connect$1.L$6;
                    companion = (Companion) legacySseMcpEndpoint$Companion$connect$1.L$5;
                    String str18 = (String) legacySseMcpEndpoint$Companion$connect$1.L$4;
                    String str19 = (String) legacySseMcpEndpoint$Companion$connect$1.L$3;
                    String str20 = (String) legacySseMcpEndpoint$Companion$connect$1.L$2;
                    Map<String, String> map6 = (Map) legacySseMcpEndpoint$Companion$connect$1.L$1;
                    str9 = (String) legacySseMcpEndpoint$Companion$connect$1.L$0;
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    callNewCall = call5;
                    obj = objWithTimeoutOrNull;
                    httpUrl = httpUrl4;
                    str8 = str18;
                    map2 = map6;
                    str7 = str19;
                    str6 = str20;
                    try {
                        McpHandshakeInfo mcpHandshakeInfo = (McpHandshakeInfo) objWithTimeoutOrNull;
                        return Result.m9749constructorimpl(new LegacySseMcpEndpoint(str12, concurrentHashMap2, atomicLong2, i4, call2, coroutineScope, mcpHandshakeInfo.getTools(), mcpHandshakeInfo.getResources(), mcpHandshakeInfo.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map4, okHttpClient3, i4), mcpHandshakeInfo.getServerName(), mcpHandshakeInfo.getInstructions(), null));
                    } catch (Throwable th4) {
                        th = th4;
                        i5 = 1;
                        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, i5, (Object) null);
                        CoroutineScopeKt.cancel$default(coroutineScope, null, i5, null);
                        call2.cancel();
                        responseBody.close();
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                Result.Companion companion2 = Result.INSTANCE;
                Companion companion3 = this;
                httpUrl = HttpUrl.INSTANCE.parse(str2);
                if (httpUrl == null) {
                    throw new McpClientException("invalid MCP server URL", null, 2, null);
                }
                if (1 > i || i >= 601) {
                    throw new IllegalArgumentException("timeoutSec must be 1..600".toString());
                }
                okHttpClientBuild = okHttpClient.newBuilder().followRedirects(false).followSslRedirects(false).build();
                Request.Builder builderHeader = new Request.Builder().url(httpUrl).header("Accept", "text/event-stream");
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!StringsKt.equals(key, "Accept", true)) {
                        builderHeader.header(key, value);
                    }
                }
                callNewCall = okHttpClientBuild.newCall(builderHeader.get().build());
                legacySseMcpEndpoint$Companion$connect$1.L$0 = str;
                map2 = map;
                legacySseMcpEndpoint$Companion$connect$1.L$1 = map2;
                str6 = str3;
                legacySseMcpEndpoint$Companion$connect$1.L$2 = str6;
                str7 = str4;
                legacySseMcpEndpoint$Companion$connect$1.L$3 = str7;
                str8 = str5;
                legacySseMcpEndpoint$Companion$connect$1.L$4 = str8;
                legacySseMcpEndpoint$Companion$connect$1.L$5 = this;
                legacySseMcpEndpoint$Companion$connect$1.L$6 = okHttpClientBuild;
                legacySseMcpEndpoint$Companion$connect$1.L$7 = httpUrl;
                legacySseMcpEndpoint$Companion$connect$1.L$8 = callNewCall;
                legacySseMcpEndpoint$Companion$connect$1.I$0 = i;
                legacySseMcpEndpoint$Companion$connect$1.label = 1;
                Object objAwaitStream = HttpMcpClientKt.awaitStream(callNewCall, legacySseMcpEndpoint$Companion$connect$1);
                if (objAwaitStream == coroutine_suspended) {
                    return coroutine_suspended;
                }
                companion = this;
                i2 = i;
                obj = objAwaitStream;
                str9 = str;
                Response response = (Response) obj;
                int iCode = response.code();
                if (200 > iCode || iCode >= 300) {
                    response.close();
                    throw new McpClientException("legacy MCP SSE returned HTTP " + response.code(), null, 2, null);
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody == null) {
                    throw new McpClientException("legacy MCP SSE returned no body", null, 2, null);
                }
                CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
                ConcurrentHashMap concurrentHashMap5 = new ConcurrentHashMap();
                Call call6 = callNewCall;
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new LegacySseMcpEndpoint$Companion$connect$2$reader$1(companion, httpUrl, responseBodyBody, completableDeferredCompletableDeferred$default, concurrentHashMap5, null), 3, null);
                String str21 = str6;
                try {
                    long jMin = Math.min(((long) i2) * 1000, 15000L);
                    LegacySseMcpEndpoint$Companion$connect$2$postUrl$1 legacySseMcpEndpoint$Companion$connect$2$postUrl$1 = new LegacySseMcpEndpoint$Companion$connect$2$postUrl$1(completableDeferredCompletableDeferred$default, null);
                    legacySseMcpEndpoint$Companion$connect$1.L$0 = str9;
                    legacySseMcpEndpoint$Companion$connect$1.L$1 = map2;
                    legacySseMcpEndpoint$Companion$connect$1.L$2 = str21;
                    legacySseMcpEndpoint$Companion$connect$1.L$3 = str7;
                    legacySseMcpEndpoint$Companion$connect$1.L$4 = str8;
                    legacySseMcpEndpoint$Companion$connect$1.L$5 = okHttpClientBuild;
                    call = call6;
                    try {
                        legacySseMcpEndpoint$Companion$connect$1.L$6 = call;
                        legacySseMcpEndpoint$Companion$connect$1.L$7 = responseBodyBody;
                        legacySseMcpEndpoint$Companion$connect$1.L$8 = CoroutineScope;
                        legacySseMcpEndpoint$Companion$connect$1.L$9 = concurrentHashMap5;
                        legacySseMcpEndpoint$Companion$connect$1.L$10 = jobLaunch$default;
                        legacySseMcpEndpoint$Companion$connect$1.I$0 = i2;
                        int i8 = i2;
                        legacySseMcpEndpoint$Companion$connect$1.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jMin, legacySseMcpEndpoint$Companion$connect$2$postUrl$1, legacySseMcpEndpoint$Companion$connect$1);
                        obj2 = coroutine_suspended;
                        if (objWithTimeoutOrNull == obj2) {
                            return obj2;
                        }
                        call3 = call;
                        map3 = map2;
                        str10 = str21;
                        str11 = str9;
                        responseBody = responseBodyBody;
                        okHttpClient2 = okHttpClientBuild;
                        concurrentHashMap = concurrentHashMap5;
                        i3 = i8;
                        httpUrl2 = (HttpUrl) objWithTimeoutOrNull;
                        if (httpUrl2 != null) {
                            throw new McpClientException("legacy MCP SSE did not provide an endpoint", null, 2, null);
                        }
                        String str110 = str7;
                        String str111 = str8;
                        atomicLong = new AtomicLong(0L);
                        LegacySseMcpEndpoint$Companion$connect$2$handshake$1 legacySseMcpEndpoint$Companion$connect$2$handshake$3 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$1(atomicLong, concurrentHashMap, i3, httpUrl2, map3, okHttpClient2, null);
                        LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$4 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(httpUrl2, map3, okHttpClient2, i3, null);
                        legacySseMcpEndpoint$Companion$connect$1.L$0 = str11;
                        legacySseMcpEndpoint$Companion$connect$1.L$1 = map3;
                        legacySseMcpEndpoint$Companion$connect$1.L$2 = okHttpClient2;
                        legacySseMcpEndpoint$Companion$connect$1.L$3 = call3;
                        legacySseMcpEndpoint$Companion$connect$1.L$4 = responseBody;
                        legacySseMcpEndpoint$Companion$connect$1.L$5 = CoroutineScope;
                        legacySseMcpEndpoint$Companion$connect$1.L$6 = concurrentHashMap;
                        legacySseMcpEndpoint$Companion$connect$1.L$7 = jobLaunch$default;
                        legacySseMcpEndpoint$Companion$connect$1.L$8 = httpUrl2;
                        legacySseMcpEndpoint$Companion$connect$1.L$9 = atomicLong;
                        legacySseMcpEndpoint$Companion$connect$1.L$10 = null;
                        legacySseMcpEndpoint$Companion$connect$1.I$0 = i3;
                        legacySseMcpEndpoint$Companion$connect$1.label = 3;
                        objWithTimeoutOrNull = McpHandshakeKt.mcpHandshake(str111, str10, str110, legacySseMcpEndpoint$Companion$connect$2$handshake$3, legacySseMcpEndpoint$Companion$connect$2$handshake$4, legacySseMcpEndpoint$Companion$connect$1);
                        if (objWithTimeoutOrNull == obj2) {
                            return obj2;
                        }
                        i4 = i3;
                        call2 = call3;
                        concurrentHashMap2 = concurrentHashMap;
                        str12 = str11;
                        okHttpClient3 = okHttpClient2;
                        coroutineScope = CoroutineScope;
                        atomicLong2 = atomicLong;
                        httpUrl3 = httpUrl2;
                        map4 = map3;
                        McpHandshakeInfo mcpHandshakeInfo2 = (McpHandshakeInfo) objWithTimeoutOrNull;
                        return Result.m9749constructorimpl(new LegacySseMcpEndpoint(str12, concurrentHashMap2, atomicLong2, i4, call2, coroutineScope, mcpHandshakeInfo2.getTools(), mcpHandshakeInfo2.getResources(), mcpHandshakeInfo2.getPrompts(), new LegacySseMcpEndpoint$Companion$connect$2$2(httpUrl3, map4, okHttpClient3, i4), mcpHandshakeInfo2.getServerName(), mcpHandshakeInfo2.getInstructions(), null));
                    } catch (Throwable th5) {
                        th = th5;
                        responseBody = responseBodyBody;
                        call2 = call;
                        coroutineScope = CoroutineScope;
                        i5 = 1;
                        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, i5, (Object) null);
                        CoroutineScopeKt.cancel$default(coroutineScope, null, i5, null);
                        call2.cancel();
                        responseBody.close();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    call = call6;
                }
            } catch (Throwable th7) {
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(th7));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connect_tZkwj4A$lambda$11$postRaw(HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, int i, String str, Continuation<? super Response> continuation) {
            Request.Builder builderHeader = new Request.Builder().url(httpUrl).header("Content-Type", "application/json").header("Accept", "application/json, text/event-stream");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!StringsKt.equals(key, "Content-Type", true) && !StringsKt.equals(key, "Accept", true)) {
                    builderHeader.header(key, value);
                }
            }
            return HttpMcpClientKt.await(okHttpClient.newBuilder().callTimeout(i, TimeUnit.SECONDS).build().newCall(builderHeader.post(RequestBody.INSTANCE.create(str, LegacySseMcpEndpoint.JSON_MEDIA)).build()), i, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0022  */
        public static final Object connect_tZkwj4A$lambda$11$request(AtomicLong atomicLong, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int i, HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, String str, final JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
            LegacySseMcpEndpoint$Companion$connect$2$request$2 legacySseMcpEndpoint$Companion$connect$2$request$2;
            long j;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap2;
            long j2;
            int i2;
            String str2;
            CompletableDeferred<JsonObject> completableDeferred;
            Closeable closeable;
            int iCode;
            String str3;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$2$request$2) {
                legacySseMcpEndpoint$Companion$connect$2$request$2 = (LegacySseMcpEndpoint$Companion$connect$2$request$2) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$2$request$2.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$2$request$2.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$2$request$2 = new LegacySseMcpEndpoint$Companion$connect$2$request$2(continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$2$request$2 = new LegacySseMcpEndpoint$Companion$connect$2$request$2(continuation);
            }
            Object objWithTimeoutOrNull = legacySseMcpEndpoint$Companion$connect$2$request$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = legacySseMcpEndpoint$Companion$connect$2$request$2.label;
            if (i3 == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                long jIncrementAndGet = atomicLong.incrementAndGet();
                CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                concurrentHashMap.put(Boxing.boxLong(jIncrementAndGet), completableDeferredCompletableDeferred$default);
                try {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
                    JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$request$lambda$6$lambda$5(jsonObject, (JsonObjectBuilder) obj);
                        }
                    });
                    String string = jsonObjectBuilder.build().toString();
                    legacySseMcpEndpoint$Companion$connect$2$request$2.L$0 = concurrentHashMap;
                    legacySseMcpEndpoint$Companion$connect$2$request$2.L$1 = str;
                    legacySseMcpEndpoint$Companion$connect$2$request$2.L$2 = completableDeferredCompletableDeferred$default;
                    i2 = i;
                    legacySseMcpEndpoint$Companion$connect$2$request$2.I$0 = i2;
                    legacySseMcpEndpoint$Companion$connect$2$request$2.J$0 = jIncrementAndGet;
                    legacySseMcpEndpoint$Companion$connect$2$request$2.label = 1;
                    j = jIncrementAndGet;
                    try {
                        Object objConnect_tZkwj4A$lambda$11$postRaw = connect_tZkwj4A$lambda$11$postRaw(httpUrl, map, okHttpClient, i, string, legacySseMcpEndpoint$Companion$connect$2$request$2);
                        if (objConnect_tZkwj4A$lambda$11$postRaw == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        concurrentHashMap2 = concurrentHashMap;
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        objWithTimeoutOrNull = objConnect_tZkwj4A$lambda$11$postRaw;
                        j2 = j;
                        closeable = (Closeable) objWithTimeoutOrNull;
                        Response response = (Response) closeable;
                        iCode = response.code();
                        if (200 <= iCode) {
                        }
                        throw new McpClientException("MCP server returned HTTP " + response.code() + " for " + str2, null, 2, null);
                    } catch (Throwable th) {
                        th = th;
                        concurrentHashMap2 = concurrentHashMap;
                        j2 = j;
                        concurrentHashMap2.remove(Boxing.boxLong(j2));
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jIncrementAndGet;
                }
            } else if (i3 == 1) {
                j2 = legacySseMcpEndpoint$Companion$connect$2$request$2.J$0;
                int i4 = legacySseMcpEndpoint$Companion$connect$2$request$2.I$0;
                completableDeferred = (CompletableDeferred) legacySseMcpEndpoint$Companion$connect$2$request$2.L$2;
                str2 = (String) legacySseMcpEndpoint$Companion$connect$2$request$2.L$1;
                concurrentHashMap2 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$2$request$2.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    i2 = i4;
                    closeable = (Closeable) objWithTimeoutOrNull;
                    try {
                        Response response2 = (Response) closeable;
                        iCode = response2.code();
                        if (200 <= iCode || iCode >= 300) {
                            throw new McpClientException("MCP server returned HTTP " + response2.code() + " for " + str2, null, 2, null);
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(closeable, null);
                        LegacySseMcpEndpoint$Companion$connect$2$request$message$1 legacySseMcpEndpoint$Companion$connect$2$request$message$1 = new LegacySseMcpEndpoint$Companion$connect$2$request$message$1(completableDeferred, null);
                        legacySseMcpEndpoint$Companion$connect$2$request$2.L$0 = concurrentHashMap2;
                        legacySseMcpEndpoint$Companion$connect$2$request$2.L$1 = str2;
                        legacySseMcpEndpoint$Companion$connect$2$request$2.L$2 = null;
                        legacySseMcpEndpoint$Companion$connect$2$request$2.J$0 = j2;
                        legacySseMcpEndpoint$Companion$connect$2$request$2.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(((long) i2) * 1000, legacySseMcpEndpoint$Companion$connect$2$request$message$1, legacySseMcpEndpoint$Companion$connect$2$request$2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    concurrentHashMap2.remove(Boxing.boxLong(j2));
                    throw th;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = legacySseMcpEndpoint$Companion$connect$2$request$2.J$0;
                str3 = (String) legacySseMcpEndpoint$Companion$connect$2$request$2.L$1;
                ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap3 = (ConcurrentHashMap) legacySseMcpEndpoint$Companion$connect$2$request$2.L$0;
                try {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    concurrentHashMap2 = concurrentHashMap3;
                } catch (Throwable th6) {
                    th = th6;
                    concurrentHashMap2 = concurrentHashMap3;
                    concurrentHashMap2.remove(Boxing.boxLong(j2));
                    throw th;
                }
            }
            JsonObject jsonObject2 = (JsonObject) objWithTimeoutOrNull;
            if (jsonObject2 == null) {
                throw new McpClientException("MCP server did not answer " + str3 + " in time", null, 2, null);
            }
            JsonElement jsonElement = (JsonElement) jsonObject2.get((Object) "error");
            if (jsonElement != null) {
                throw new McpClientException("MCP server rejected " + str3 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
            }
            Object obj = jsonObject2.get((Object) "result");
            JsonObject jsonObject3 = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject3 == null) {
                throw new McpClientException("MCP server returned no result for " + str3, null, 2, null);
            }
            concurrentHashMap2.remove(Boxing.boxLong(j2));
            return jsonObject3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$11$request$lambda$6$lambda$5(JsonObject jsonObject, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                putJsonObject.put(entry.getKey(), entry.getValue());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static final Object connect_tZkwj4A$lambda$11$notify(HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, int i, String str, Continuation<? super Unit> continuation) {
            LegacySseMcpEndpoint$Companion$connect$2$notify$1 legacySseMcpEndpoint$Companion$connect$2$notify$1;
            if (continuation instanceof LegacySseMcpEndpoint$Companion$connect$2$notify$1) {
                legacySseMcpEndpoint$Companion$connect$2$notify$1 = (LegacySseMcpEndpoint$Companion$connect$2$notify$1) continuation;
                if ((legacySseMcpEndpoint$Companion$connect$2$notify$1.label & Integer.MIN_VALUE) != 0) {
                    legacySseMcpEndpoint$Companion$connect$2$notify$1.label -= Integer.MIN_VALUE;
                } else {
                    legacySseMcpEndpoint$Companion$connect$2$notify$1 = new LegacySseMcpEndpoint$Companion$connect$2$notify$1(continuation);
                }
            } else {
                legacySseMcpEndpoint$Companion$connect$2$notify$1 = new LegacySseMcpEndpoint$Companion$connect$2$notify$1(continuation);
            }
            LegacySseMcpEndpoint$Companion$connect$2$notify$1 legacySseMcpEndpoint$Companion$connect$2$notify$2 = legacySseMcpEndpoint$Companion$connect$2$notify$1;
            Object objConnect_tZkwj4A$lambda$11$postRaw = legacySseMcpEndpoint$Companion$connect$2$notify$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = legacySseMcpEndpoint$Companion$connect$2$notify$2.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objConnect_tZkwj4A$lambda$11$postRaw);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$notify$lambda$10$lambda$9((JsonObjectBuilder) obj);
                    }
                });
                String string = jsonObjectBuilder.build().toString();
                legacySseMcpEndpoint$Companion$connect$2$notify$2.label = 1;
                objConnect_tZkwj4A$lambda$11$postRaw = connect_tZkwj4A$lambda$11$postRaw(httpUrl, map, okHttpClient, i, string, legacySseMcpEndpoint$Companion$connect$2$notify$2);
                if (objConnect_tZkwj4A$lambda$11$postRaw == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objConnect_tZkwj4A$lambda$11$postRaw);
            }
            ((Response) objConnect_tZkwj4A$lambda$11$postRaw).close();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connect_tZkwj4A$lambda$11$notify$lambda$10$lambda$9(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r5v6, types: [T, java.lang.String] */
        public final Object readEvents(HttpUrl httpUrl, ResponseBody responseBody, CompletableDeferred<HttpUrl> completableDeferred, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super Unit> continuation) {
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LegacySseMcpEndpoint.Companion.readEvents$lambda$12((JsonBuilder) obj);
                }
            }, 1, null);
            BufferedSource source = responseBody.getSource();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            StringBuilder sb = new StringBuilder();
            while (true) {
                try {
                    String utf8Line = source.readUtf8Line();
                    if (utf8Line != null) {
                        if (utf8Line.length() == 0) {
                            readEvents$dispatch(objectRef, sb, httpUrl, concurrentHashMap, completableDeferred, jsonJson$default);
                        } else if (!StringsKt.startsWith$default(utf8Line, ":", false, 2, (Object) null)) {
                            if (StringsKt.startsWith$default(utf8Line, "event:", false, 2, (Object) null)) {
                                objectRef.element = StringsKt.trim((CharSequence) StringsKt.removePrefix(utf8Line, (CharSequence) "event:")).toString();
                            } else if (StringsKt.startsWith$default(utf8Line, "data:", false, 2, (Object) null)) {
                                if (sb.length() > 0) {
                                    sb.append('\n');
                                }
                                sb.append(StringsKt.trimStart((CharSequence) StringsKt.removePrefix(utf8Line, (CharSequence) "data:")).toString());
                            }
                        }
                    } else {
                        throw new IOException("MCP SSE stream ended");
                    }
                } catch (Throwable th) {
                    try {
                        completableDeferred.completeExceptionally(th);
                        Collection<CompletableDeferred<JsonObject>> collectionValues = concurrentHashMap.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            ((CompletableDeferred) it.next()).completeExceptionally(th);
                        }
                        concurrentHashMap.clear();
                        if (th instanceof CancellationException) {
                            throw th;
                        }
                        responseBody.close();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        responseBody.close();
                        throw th2;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit readEvents$lambda$12(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }

        private static final void readEvents$dispatch(Ref.ObjectRef<String> objectRef, StringBuilder sb, HttpUrl httpUrl, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, CompletableDeferred<HttpUrl> completableDeferred, Json json) {
            Object objM9749constructorimpl;
            String contentOrNull;
            Long longOrNull;
            CompletableDeferred<JsonObject> completableDeferredRemove;
            String str = objectRef.element;
            if (str.length() == 0) {
                str = "message";
            }
            String str2 = str;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            objectRef.element = "";
            StringsKt.clear(sb);
            if (string.length() == 0) {
                return;
            }
            if (Intrinsics.areEqual(str2, "endpoint")) {
                HttpUrl httpUrlResolveEndpoint = LegacySseMcpEndpoint.INSTANCE.resolveEndpoint(httpUrl, string);
                if (httpUrlResolveEndpoint != null) {
                    completableDeferred.complete(httpUrlResolveEndpoint);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str2, "message")) {
                Companion companion = LegacySseMcpEndpoint.INSTANCE;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    JsonElement toJsonElement = json.parseToJsonElement(string);
                    objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
                if (jsonObject == null) {
                    return;
                }
                Object obj = jsonObject.get("id");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || (longOrNull = StringsKt.toLongOrNull(contentOrNull)) == null || (completableDeferredRemove = concurrentHashMap.remove(Long.valueOf(longOrNull.longValue()))) == null) {
                    return;
                }
                completableDeferredRemove.complete(jsonObject);
            }
        }

        private final HttpUrl resolveEndpoint(HttpUrl base, String payload) {
            HttpUrl httpUrlResolve = base.resolve(StringsKt.trim((CharSequence) payload).toString());
            if (httpUrlResolve == null) {
                return null;
            }
            if (!Intrinsics.areEqual(httpUrlResolve.scheme(), ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(httpUrlResolve.scheme(), ProxyConfig.MATCH_HTTPS)) {
                return null;
            }
            if ((!base.getIsHttps() || httpUrlResolve.getIsHttps()) && httpUrlResolve.username().length() <= 0 && httpUrlResolve.password().length() <= 0 && Intrinsics.areEqual(httpUrlResolve.host(), base.host())) {
                return httpUrlResolve;
            }
            return null;
        }
    }
}
