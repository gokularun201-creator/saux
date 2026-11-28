package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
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
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StdioMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u00012\u00020\u0002:\u00011B\u0089\u0001\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011H\u0016J\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010%J\u001e\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010%J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0004H\u0002J\b\u00100\u001a\u00020.H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/StdioMcpEndpoint;", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "Ljava/io/Closeable;", "serverId", "", "process", "Lcom/wangzan101/mika/core/cap/mcp/McpStdioProcess;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "ids", "Ljava/util/concurrent/atomic/AtomicLong;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tools", "", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "resources", "Lcom/wangzan101/mika/core/cap/mcp/McpResourceDescriptor;", "prompts", "Lcom/wangzan101/mika/core/cap/mcp/McpPromptDescriptor;", "timeoutSec", "", "serverName", "instructions", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/mcp/McpStdioProcess;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/concurrent/atomic/AtomicLong;Lkotlinx/coroutines/CoroutineScope;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "getServerId", "()Ljava/lang/String;", "getServerName", "getInstructions", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "name", "arguments", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readResource", "uri", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrompt", "rpc", "method", "params", "write", "", "text", AppAfterTask.CLOSE, "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StdioMcpEndpoint implements McpEndpoint, Closeable {
    private static final int MAX_LINE_CHARS = 4194304;
    public static final String PROTOCOL_VERSION = "2025-03-26";
    private final AtomicLong ids;
    private final String instructions;
    private final ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> pending;
    private final McpStdioProcess process;
    private final List<McpPromptDescriptor> prompts;
    private final List<McpResourceDescriptor> resources;
    private final CoroutineScope scope;
    private final String serverId;
    private final String serverName;
    private final int timeoutSec;
    private final List<McpToolDescriptor> tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return StdioMcpEndpoint.json$lambda$11((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {}, l = {68}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return StdioMcpEndpoint.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$getPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {}, l = {90}, m = "getPrompt", n = {}, s = {})
    static final class C12721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12721(Continuation<? super C12721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.getPrompt(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$readResource$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {}, l = {SkinSpec.DEFAULT_SCRIM}, m = "readResource", n = {}, s = {})
    static final class C12731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12731(Continuation<? super C12731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.readResource(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$rpc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint", f = "StdioMcpClient.kt", i = {0, 0}, l = {111}, m = "rpc", n = {"method", "id"}, s = {"L$0", "J$0"})
    static final class C12741 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12741(Continuation<? super C12741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StdioMcpEndpoint.this.rpc(null, null, this);
        }
    }

    public /* synthetic */ StdioMcpEndpoint(String str, McpStdioProcess mcpStdioProcess, ConcurrentHashMap concurrentHashMap, AtomicLong atomicLong, CoroutineScope coroutineScope, List list, List list2, List list3, int i, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mcpStdioProcess, concurrentHashMap, atomicLong, coroutineScope, list, list2, list3, i, str2, str3);
    }

    private StdioMcpEndpoint(String str, McpStdioProcess mcpStdioProcess, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, AtomicLong atomicLong, CoroutineScope coroutineScope, List<McpToolDescriptor> list, List<McpResourceDescriptor> list2, List<McpPromptDescriptor> list3, int i, String str2, String str3) {
        this.serverId = str;
        this.process = mcpStdioProcess;
        this.pending = concurrentHashMap;
        this.ids = atomicLong;
        this.scope = coroutineScope;
        this.tools = list;
        this.resources = list2;
        this.prompts = list3;
        this.timeoutSec = i;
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

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public Object call(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objM9749constructorimpl;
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
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(((McpToolDescriptor) it.next()).getName(), str));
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
                return new McpResult("unknown MCP tool: " + str, true, 0L, 4, null);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRpc);
            JsonObject jsonObject2 = (JsonObject) objRpc;
            try {
                Result.Companion companion = Result.INSTANCE;
                StdioMcpEndpoint stdioMcpEndpoint = this;
                objM9749constructorimpl = Result.m9749constructorimpl(McpProtocolKt.mcpToolResult(jsonObject2));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                String message = thM9752exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = thM9752exceptionOrNullimpl.getClass().getSimpleName();
                }
                objM9749constructorimpl = new McpResult("MCP server returned an unreadable result: " + message, true, 0L, 4, null);
            }
            return objM9749constructorimpl;
        } catch (McpClientException e) {
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            return new McpResult(message2, true, 0L, 4, null);
        } catch (IOException e2) {
            String message3 = e2.getMessage();
            if (message3 == null) {
                message3 = e2.getClass().getSimpleName();
            }
            return new McpResult("MCP server request failed: " + message3, true, 0L, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.mcp.McpEndpoint
    public Object readResource(String str, Continuation<? super McpResult> continuation) throws Throwable {
        C12731 c12731;
        McpResult mcpResult;
        if (continuation instanceof C12731) {
            c12731 = (C12731) continuation;
            if ((c12731.label & Integer.MIN_VALUE) != 0) {
                c12731.label -= Integer.MIN_VALUE;
            } else {
                c12731 = new C12731(continuation);
            }
        } else {
            c12731 = new C12731(continuation);
        }
        Object objRpc = c12731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12731.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRpc);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "uri", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12731.label = 1;
                objRpc = rpc("resources/read", jsonObjectBuild, c12731);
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
    public Object getPrompt(String str, JsonObject jsonObject, Continuation<? super McpResult> continuation) throws Throwable {
        C12721 c12721;
        McpResult mcpResult;
        if (continuation instanceof C12721) {
            c12721 = (C12721) continuation;
            if ((c12721.label & Integer.MIN_VALUE) != 0) {
                c12721.label -= Integer.MIN_VALUE;
            } else {
                c12721 = new C12721(continuation);
            }
        } else {
            c12721 = new C12721(continuation);
        }
        Object objRpc = c12721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12721.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRpc);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", str);
                jsonObjectBuilder.put("arguments", jsonObject);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                c12721.label = 1;
                objRpc = rpc("prompts/get", jsonObjectBuild, c12721);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00b0 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ba A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d4 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e7 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0108 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0039, B:23:0x00ab, B:25:0x00b0, B:27:0x00ba, B:29:0x00c4, B:35:0x00d4, B:36:0x00e6, B:37:0x00e7, B:38:0x0107, B:39:0x0108, B:40:0x0120), top: B:47:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    public final Object rpc(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
        C12741 c12741;
        long j;
        JsonObject jsonObject2;
        JsonElement jsonElement;
        Object obj;
        JsonObject jsonObject3;
        String str2 = str;
        if (continuation instanceof C12741) {
            c12741 = (C12741) continuation;
            if ((c12741.label & Integer.MIN_VALUE) != 0) {
                c12741.label -= Integer.MIN_VALUE;
            } else {
                c12741 = new C12741(continuation);
            }
        } else {
            c12741 = new C12741(continuation);
        }
        Object objWithTimeoutOrNull = c12741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12741.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c12741.J$0;
            str2 = (String) c12741.L$0;
            try {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                jsonObject2 = (JsonObject) objWithTimeoutOrNull;
                if (jsonObject2 != null) {
                    throw new McpClientException("MCP server did not answer " + str2 + " in time", null, 2, null);
                }
                jsonElement = (JsonElement) jsonObject2.get((Object) "error");
                if (jsonElement == null) {
                    throw new McpClientException("MCP server rejected " + str2 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
                }
                obj = jsonObject2.get((Object) "result");
                if (obj instanceof JsonObject) {
                    jsonObject3 = (JsonObject) obj;
                } else {
                    jsonObject3 = null;
                }
                if (jsonObject3 != null) {
                    throw new McpClientException("MCP server returned no result for " + str2, null, 2, null);
                }
                this.pending.remove(Boxing.boxLong(j));
                return jsonObject3;
            } catch (Throwable th) {
                th = th;
                this.pending.remove(Boxing.boxLong(j));
                throw th;
            }
        }
        ResultKt.throwOnFailure(objWithTimeoutOrNull);
        long jIncrementAndGet = this.ids.incrementAndGet();
        CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.pending.put(Boxing.boxLong(jIncrementAndGet), completableDeferredCompletableDeferred$default);
        try {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet));
            JsonElementBuildersKt.put(jsonObjectBuilder, "method", str2);
            jsonObjectBuilder.put("params", jsonObject);
            write(jsonObjectBuilder.build().toString());
            long j2 = ((long) this.timeoutSec) * 1000;
            StdioMcpEndpoint$rpc$message$1 stdioMcpEndpoint$rpc$message$1 = new StdioMcpEndpoint$rpc$message$1(completableDeferredCompletableDeferred$default, null);
            c12741.L$0 = str2;
            c12741.J$0 = jIncrementAndGet;
            c12741.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, stdioMcpEndpoint$rpc$message$1, c12741);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jIncrementAndGet;
            jsonObject2 = (JsonObject) objWithTimeoutOrNull;
            if (jsonObject2 != null) {
                throw new McpClientException("MCP server did not answer " + str2 + " in time", null, 2, null);
            }
            jsonElement = (JsonElement) jsonObject2.get((Object) "error");
            if (jsonElement == null) {
                throw new McpClientException("MCP server rejected " + str2 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
            }
            obj = jsonObject2.get((Object) "result");
            if (obj instanceof JsonObject) {
                jsonObject3 = (JsonObject) obj;
            } else {
                jsonObject3 = null;
            }
            if (jsonObject3 != null) {
                throw new McpClientException("MCP server returned no result for " + str2, null, 2, null);
            }
            this.pending.remove(Boxing.boxLong(j));
            return jsonObject3;
        } catch (Throwable th2) {
            th = th2;
            j = jIncrementAndGet;
            this.pending.remove(Boxing.boxLong(j));
            throw th;
        }
    }

    private final void write(String text) throws McpClientException {
        try {
            synchronized (this.process.getStdin()) {
                OutputStream stdin = this.process.getStdin();
                byte[] bytes = (text + StringUtils.LF).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                stdin.write(bytes);
                this.process.getStdin().flush();
                Unit unit = Unit.INSTANCE;
            }
        } catch (IOException e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            throw new McpClientException("MCP stdio process is not accepting input: " + message, null, 2, null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            StdioMcpEndpoint stdioMcpEndpoint = this;
            this.process.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        IOException iOException = new IOException("MCP stdio connection closed");
        Collection<CompletableDeferred<JsonObject>> collectionValues = this.pending.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((CompletableDeferred) it.next()).completeExceptionally(iOException);
        }
        this.pending.clear();
    }

    /* JADX INFO: compiled from: StdioMcpClient.kt */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jz\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJh\u0010\u001b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001aJ0\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0!H\u0082@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/StdioMcpEndpoint$Companion;", "", "<init>", "()V", "PROTOCOL_VERSION", "", "MAX_LINE_CHARS", "", "json", "Lkotlinx/serialization/json/Json;", "connect", "Lkotlin/Result;", "Lcom/wangzan101/mika/core/cap/mcp/StdioMcpEndpoint;", "serverId", "command", "", "launcher", "Lcom/wangzan101/mika/core/cap/mcp/McpStdioLauncher;", VoiceVendors.F_WORKSPACE, "environment", "", "timeoutSec", "clientName", "clientVersion", "protocolVersion", "connect-LiYkppA", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/cap/mcp/McpStdioLauncher;Ljava/lang/String;Ljava/util/Map;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectUnsafe", "readMessages", "", "input", "Ljava/io/InputStream;", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/serialization/json/JsonObject;", "(Ljava/io/InputStream;Ljava/util/concurrent/ConcurrentHashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drainQuietly", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readLine", "reader", "Ljava/io/Reader;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0019  */
        /* JADX INFO: renamed from: connect-LiYkppA, reason: not valid java name */
        public final Object m7556connectLiYkppA(String str, List<String> list, McpStdioLauncher mcpStdioLauncher, String str2, Map<String, String> map, int i, String str3, String str4, String str5, Continuation<? super Result<StdioMcpEndpoint>> continuation) {
            StdioMcpEndpoint$Companion$connect$1 stdioMcpEndpoint$Companion$connect$1;
            if (continuation instanceof StdioMcpEndpoint$Companion$connect$1) {
                stdioMcpEndpoint$Companion$connect$1 = (StdioMcpEndpoint$Companion$connect$1) continuation;
                if ((stdioMcpEndpoint$Companion$connect$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connect$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connect$1 = new StdioMcpEndpoint$Companion$connect$1(this, continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connect$1 = new StdioMcpEndpoint$Companion$connect$1(this, continuation);
            }
            StdioMcpEndpoint$Companion$connect$1 stdioMcpEndpoint$Companion$connect$2 = stdioMcpEndpoint$Companion$connect$1;
            Object objConnectUnsafe = stdioMcpEndpoint$Companion$connect$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = stdioMcpEndpoint$Companion$connect$2.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objConnectUnsafe);
                    if (list.isEmpty()) {
                        throw new IllegalArgumentException("stdio command is empty".toString());
                    }
                    if (1 > i || i >= 3601) {
                        throw new IllegalArgumentException("timeoutSec must be 1..3600".toString());
                    }
                    Result.Companion companion = Result.INSTANCE;
                    stdioMcpEndpoint$Companion$connect$2.label = 1;
                    objConnectUnsafe = connectUnsafe(str, list, mcpStdioLauncher, str2, map, i, str3, str4, str5, stdioMcpEndpoint$Companion$connect$2);
                    if (objConnectUnsafe == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objConnectUnsafe);
                }
                return Result.m9749constructorimpl(objConnectUnsafe);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Result.Companion companion2 = Result.INSTANCE;
                return Result.m9749constructorimpl(ResultKt.createFailure(e2));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0016  */
        public final Object connectUnsafe(String str, List<String> list, McpStdioLauncher mcpStdioLauncher, String str2, Map<String, String> map, int i, String str3, String str4, String str5, Continuation<? super StdioMcpEndpoint> continuation) throws Throwable {
            StdioMcpEndpoint$Companion$connectUnsafe$1 stdioMcpEndpoint$Companion$connectUnsafe$1;
            String str6;
            String str7;
            int i2;
            String str8;
            String str9;
            McpStdioProcess mcpStdioProcess;
            CoroutineScope CoroutineScope;
            ConcurrentHashMap concurrentHashMap;
            Throwable th;
            McpStdioProcess mcpStdioProcess2;
            CoroutineScope coroutineScope;
            int i3;
            String str10;
            McpStdioProcess mcpStdioProcess3;
            AtomicLong atomicLong;
            ConcurrentHashMap concurrentHashMap2;
            CoroutineScope coroutineScope2;
            Throwable th2;
            if (continuation instanceof StdioMcpEndpoint$Companion$connectUnsafe$1) {
                stdioMcpEndpoint$Companion$connectUnsafe$1 = (StdioMcpEndpoint$Companion$connectUnsafe$1) continuation;
                if ((stdioMcpEndpoint$Companion$connectUnsafe$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connectUnsafe$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connectUnsafe$1 = new StdioMcpEndpoint$Companion$connectUnsafe$1(this, continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connectUnsafe$1 = new StdioMcpEndpoint$Companion$connectUnsafe$1(this, continuation);
            }
            Object obj = stdioMcpEndpoint$Companion$connectUnsafe$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = stdioMcpEndpoint$Companion$connectUnsafe$1.label;
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    stdioMcpEndpoint$Companion$connectUnsafe$1.L$0 = str;
                    stdioMcpEndpoint$Companion$connectUnsafe$1.L$1 = str3;
                    stdioMcpEndpoint$Companion$connectUnsafe$1.L$2 = str4;
                    stdioMcpEndpoint$Companion$connectUnsafe$1.L$3 = str5;
                    stdioMcpEndpoint$Companion$connectUnsafe$1.I$0 = i;
                    stdioMcpEndpoint$Companion$connectUnsafe$1.label = 1;
                    Object objLaunch = mcpStdioLauncher.launch(str2, list, map, stdioMcpEndpoint$Companion$connectUnsafe$1);
                    if (objLaunch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str6 = str;
                    obj = objLaunch;
                    str7 = str3;
                    i2 = i;
                    str8 = str4;
                    str9 = str5;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i5 = stdioMcpEndpoint$Companion$connectUnsafe$1.I$0;
                        AtomicLong atomicLong2 = (AtomicLong) stdioMcpEndpoint$Companion$connectUnsafe$1.L$4;
                        ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$1.L$3;
                        coroutineScope = (CoroutineScope) stdioMcpEndpoint$Companion$connectUnsafe$1.L$2;
                        mcpStdioProcess2 = (McpStdioProcess) stdioMcpEndpoint$Companion$connectUnsafe$1.L$1;
                        String str11 = (String) stdioMcpEndpoint$Companion$connectUnsafe$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i3 = i5;
                            atomicLong = atomicLong2;
                            concurrentHashMap2 = concurrentHashMap3;
                            mcpStdioProcess3 = mcpStdioProcess2;
                            str10 = str11;
                            coroutineScope2 = coroutineScope;
                            try {
                                McpHandshakeInfo mcpHandshakeInfo = (McpHandshakeInfo) obj;
                                return new StdioMcpEndpoint(str10, mcpStdioProcess3, concurrentHashMap2, atomicLong, coroutineScope2, mcpHandshakeInfo.getTools(), mcpHandshakeInfo.getResources(), mcpHandshakeInfo.getPrompts(), i3, mcpHandshakeInfo.getServerName(), mcpHandshakeInfo.getInstructions(), null);
                            } catch (Throwable th3) {
                                th2 = th3;
                                coroutineScope = coroutineScope2;
                                mcpStdioProcess2 = mcpStdioProcess3;
                                th = th2;
                                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    mcpStdioProcess2.close();
                                    Result.m9749constructorimpl(Unit.INSTANCE);
                                    throw th;
                                } catch (Throwable th4) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th4));
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            th = th2;
                            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                            Result.Companion companion3 = Result.INSTANCE;
                            mcpStdioProcess2.close();
                            Result.m9749constructorimpl(Unit.INSTANCE);
                            throw th;
                        }
                    }
                    i2 = stdioMcpEndpoint$Companion$connectUnsafe$1.I$0;
                    str9 = (String) stdioMcpEndpoint$Companion$connectUnsafe$1.L$3;
                    str8 = (String) stdioMcpEndpoint$Companion$connectUnsafe$1.L$2;
                    str7 = (String) stdioMcpEndpoint$Companion$connectUnsafe$1.L$1;
                    str6 = (String) stdioMcpEndpoint$Companion$connectUnsafe$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                AtomicLong atomicLong3 = new AtomicLong(0L);
                StdioMcpEndpoint$Companion$connectUnsafe$handshake$1 stdioMcpEndpoint$Companion$connectUnsafe$handshake$1 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$1(atomicLong3, concurrentHashMap, i2, mcpStdioProcess, null);
                StdioMcpEndpoint$Companion$connectUnsafe$handshake$2 stdioMcpEndpoint$Companion$connectUnsafe$handshake$2 = new StdioMcpEndpoint$Companion$connectUnsafe$handshake$2(mcpStdioProcess, null);
                stdioMcpEndpoint$Companion$connectUnsafe$1.L$0 = str6;
                stdioMcpEndpoint$Companion$connectUnsafe$1.L$1 = mcpStdioProcess;
                stdioMcpEndpoint$Companion$connectUnsafe$1.L$2 = CoroutineScope;
                stdioMcpEndpoint$Companion$connectUnsafe$1.L$3 = concurrentHashMap;
                stdioMcpEndpoint$Companion$connectUnsafe$1.L$4 = atomicLong3;
                stdioMcpEndpoint$Companion$connectUnsafe$1.I$0 = i2;
                stdioMcpEndpoint$Companion$connectUnsafe$1.label = 2;
                Object objMcpHandshake = McpHandshakeKt.mcpHandshake(str9, str7, str8, stdioMcpEndpoint$Companion$connectUnsafe$handshake$1, stdioMcpEndpoint$Companion$connectUnsafe$handshake$2, stdioMcpEndpoint$Companion$connectUnsafe$1);
                if (objMcpHandshake == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i3 = i2;
                str10 = str6;
                mcpStdioProcess3 = mcpStdioProcess;
                atomicLong = atomicLong3;
                concurrentHashMap2 = concurrentHashMap;
                obj = objMcpHandshake;
                coroutineScope2 = CoroutineScope;
                McpHandshakeInfo mcpHandshakeInfo2 = (McpHandshakeInfo) obj;
                return new StdioMcpEndpoint(str10, mcpStdioProcess3, concurrentHashMap2, atomicLong, coroutineScope2, mcpHandshakeInfo2.getTools(), mcpHandshakeInfo2.getResources(), mcpHandshakeInfo2.getPrompts(), i3, mcpHandshakeInfo2.getServerName(), mcpHandshakeInfo2.getInstructions(), null);
            } catch (Throwable th6) {
                th = th6;
                mcpStdioProcess2 = mcpStdioProcess;
                coroutineScope = CoroutineScope;
                CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                Result.Companion companion4 = Result.INSTANCE;
                mcpStdioProcess2.close();
                Result.m9749constructorimpl(Unit.INSTANCE);
                throw th;
            }
            mcpStdioProcess = (McpStdioProcess) obj;
            CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
            concurrentHashMap = new ConcurrentHashMap();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$2(mcpStdioProcess, concurrentHashMap, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new StdioMcpEndpoint$Companion$connectUnsafe$3(mcpStdioProcess, null), 3, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connectUnsafe$write(McpStdioProcess mcpStdioProcess, String str, Continuation<? super Unit> continuation) throws McpClientException {
            try {
                synchronized (mcpStdioProcess.getStdin()) {
                    OutputStream stdin = mcpStdioProcess.getStdin();
                    byte[] bytes = (str + StringUtils.LF).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    stdin.write(bytes);
                    mcpStdioProcess.getStdin().flush();
                    Unit unit = Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (IOException e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                throw new McpClientException("MCP stdio process is not accepting input: " + message, null, 2, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:32:0x00e3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00ea A[Catch: all -> 0x0159, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00f4 A[Catch: all -> 0x0159, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00fe A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0101  */
        /* JADX WARN: Code duplicated, block: B:44:0x0104  */
        /* JADX WARN: Code duplicated, block: B:46:0x010c A[Catch: all -> 0x0159, TRY_ENTER, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x011f A[Catch: all -> 0x0159, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0140 A[Catch: all -> 0x0159, TryCatch #2 {all -> 0x0159, blocks: (B:34:0x00e6, B:36:0x00ea, B:38:0x00f4, B:40:0x00fe, B:46:0x010c, B:47:0x011e, B:48:0x011f, B:49:0x013f, B:50:0x0140, B:51:0x0158), top: B:63:0x00e6 }] */
        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        public static final Object connectUnsafe$request(AtomicLong atomicLong, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, int i, McpStdioProcess mcpStdioProcess, String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
            StdioMcpEndpoint$Companion$connectUnsafe$request$1 stdioMcpEndpoint$Companion$connectUnsafe$request$1;
            long j;
            int i2;
            long j2;
            String str2;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap2;
            CompletableDeferred<JsonObject> completableDeferred;
            String str3;
            JsonObject jsonObject2;
            JsonElement jsonElement;
            Object obj;
            JsonObject jsonObject3;
            ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap3 = concurrentHashMap;
            if (continuation instanceof StdioMcpEndpoint$Companion$connectUnsafe$request$1) {
                stdioMcpEndpoint$Companion$connectUnsafe$request$1 = (StdioMcpEndpoint$Companion$connectUnsafe$request$1) continuation;
                if ((stdioMcpEndpoint$Companion$connectUnsafe$request$1.label & Integer.MIN_VALUE) != 0) {
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.label -= Integer.MIN_VALUE;
                } else {
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$1(continuation);
                }
            } else {
                stdioMcpEndpoint$Companion$connectUnsafe$request$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$1(continuation);
            }
            Object objWithTimeoutOrNull = stdioMcpEndpoint$Companion$connectUnsafe$request$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = stdioMcpEndpoint$Companion$connectUnsafe$request$1.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    j2 = stdioMcpEndpoint$Companion$connectUnsafe$request$1.J$0;
                    int i4 = stdioMcpEndpoint$Companion$connectUnsafe$request$1.I$0;
                    completableDeferred = (CompletableDeferred) stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$2;
                    str2 = (String) stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$1;
                    concurrentHashMap2 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$0;
                    try {
                        ResultKt.throwOnFailure(objWithTimeoutOrNull);
                        i2 = i4;
                        long j3 = ((long) i2) * 1000;
                        StdioMcpEndpoint$Companion$connectUnsafe$request$message$1 stdioMcpEndpoint$Companion$connectUnsafe$request$message$1 = new StdioMcpEndpoint$Companion$connectUnsafe$request$message$1(completableDeferred, null);
                        stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$0 = concurrentHashMap2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$1 = str2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$2 = null;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$1.J$0 = j2;
                        stdioMcpEndpoint$Companion$connectUnsafe$request$1.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j3, stdioMcpEndpoint$Companion$connectUnsafe$request$message$1, stdioMcpEndpoint$Companion$connectUnsafe$request$1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j = j2;
                        str3 = str2;
                    } catch (Throwable th) {
                        th = th;
                        j = j2;
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = stdioMcpEndpoint$Companion$connectUnsafe$request$1.J$0;
                    str3 = (String) stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$1;
                    concurrentHashMap3 = (ConcurrentHashMap) stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$0;
                    try {
                        ResultKt.throwOnFailure(objWithTimeoutOrNull);
                        concurrentHashMap2 = concurrentHashMap3;
                    } catch (Throwable th2) {
                        th = th2;
                        concurrentHashMap2 = concurrentHashMap3;
                    }
                }
                try {
                    jsonObject2 = (JsonObject) objWithTimeoutOrNull;
                    if (jsonObject2 != null) {
                        throw new McpClientException("MCP server did not answer " + str3 + " in time", null, 2, null);
                    }
                    jsonElement = (JsonElement) jsonObject2.get((Object) "error");
                    if (jsonElement == null) {
                        throw new McpClientException("MCP server rejected " + str3 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
                    }
                    obj = jsonObject2.get((Object) "result");
                    if (obj instanceof JsonObject) {
                        jsonObject3 = (JsonObject) obj;
                    } else {
                        jsonObject3 = null;
                    }
                    if (jsonObject3 != null) {
                        throw new McpClientException("MCP server returned no result for " + str3, null, 2, null);
                    }
                    concurrentHashMap2.remove(Boxing.boxLong(j));
                    return jsonObject3;
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                long jIncrementAndGet = atomicLong.incrementAndGet();
                CompletableDeferred<JsonObject> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                concurrentHashMap3.put(Boxing.boxLong(jIncrementAndGet), completableDeferredCompletableDeferred$default);
                try {
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "id", Boxing.boxLong(jIncrementAndGet));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
                    jsonObjectBuilder.put("params", jsonObject);
                    String string = jsonObjectBuilder.build().toString();
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$0 = concurrentHashMap3;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$1 = str;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$2 = completableDeferredCompletableDeferred$default;
                    i2 = i;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.I$0 = i2;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.J$0 = jIncrementAndGet;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.label = 1;
                    if (connectUnsafe$write(mcpStdioProcess, string, stdioMcpEndpoint$Companion$connectUnsafe$request$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j2 = jIncrementAndGet;
                    str2 = str;
                    concurrentHashMap2 = concurrentHashMap3;
                    completableDeferred = completableDeferredCompletableDeferred$default;
                    long j4 = ((long) i2) * 1000;
                    StdioMcpEndpoint$Companion$connectUnsafe$request$message$1 stdioMcpEndpoint$Companion$connectUnsafe$request$message$2 = new StdioMcpEndpoint$Companion$connectUnsafe$request$message$1(completableDeferred, null);
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$0 = concurrentHashMap2;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$1 = str2;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.L$2 = null;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.J$0 = j2;
                    stdioMcpEndpoint$Companion$connectUnsafe$request$1.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j4, stdioMcpEndpoint$Companion$connectUnsafe$request$message$2, stdioMcpEndpoint$Companion$connectUnsafe$request$1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = j2;
                    str3 = str2;
                    jsonObject2 = (JsonObject) objWithTimeoutOrNull;
                    if (jsonObject2 != null) {
                        throw new McpClientException("MCP server did not answer " + str3 + " in time", null, 2, null);
                    }
                    jsonElement = (JsonElement) jsonObject2.get((Object) "error");
                    if (jsonElement == null) {
                        throw new McpClientException("MCP server rejected " + str3 + ": " + McpProtocolKt.mcpErrorMessage$default(jsonElement, null, 2, null), null, 2, null);
                    }
                    obj = jsonObject2.get((Object) "result");
                    if (obj instanceof JsonObject) {
                        jsonObject3 = (JsonObject) obj;
                    } else {
                        jsonObject3 = null;
                    }
                    if (jsonObject3 != null) {
                        throw new McpClientException("MCP server returned no result for " + str3, null, 2, null);
                    }
                    concurrentHashMap2.remove(Boxing.boxLong(j));
                    return jsonObject3;
                } catch (Throwable th4) {
                    th = th4;
                    j = jIncrementAndGet;
                    concurrentHashMap2 = concurrentHashMap3;
                }
            }
            concurrentHashMap2.remove(Boxing.boxLong(j));
            throw th;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit connectUnsafe$notify$lambda$6$lambda$5(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:41:0x00ae A[LOOP:1: B:39:0x00a8->B:41:0x00ae, LOOP_END] */
        public final Object readMessages(InputStream inputStream, ConcurrentHashMap<Long, CompletableDeferred<JsonObject>> concurrentHashMap, Continuation<? super Unit> continuation) {
            Iterator<T> it;
            Object objM9749constructorimpl;
            String contentOrNull;
            Long longOrNull;
            CompletableDeferred<JsonObject> completableDeferredRemove;
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                while (true) {
                    String line = readLine(bufferedReader);
                    if (line != null) {
                        if (!StringsKt.isBlank(line)) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                Companion companion2 = this;
                                JsonElement toJsonElement = StdioMcpEndpoint.json.parseToJsonElement(line);
                                objM9749constructorimpl = Result.m9749constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                            } catch (Throwable th) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = null;
                            }
                            JsonObject jsonObject = (JsonObject) objM9749constructorimpl;
                            if (jsonObject != null) {
                                Object obj = jsonObject.get("id");
                                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                                if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (longOrNull = StringsKt.toLongOrNull(contentOrNull)) != null && (completableDeferredRemove = concurrentHashMap.remove(Boxing.boxLong(longOrNull.longValue()))) != null) {
                                    Boxing.boxBoolean(completableDeferredRemove.complete(jsonObject));
                                }
                            }
                        }
                    } else {
                        throw new McpClientException("MCP stdio server closed its output", null, 2, null);
                    }
                    Collection<CompletableDeferred<JsonObject>> collectionValues = concurrentHashMap.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        ((CompletableDeferred) it.next()).completeExceptionally(th);
                    }
                    concurrentHashMap.clear();
                    return Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                Collection<CompletableDeferred<JsonObject>> collectionValues2 = concurrentHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                it = collectionValues2.iterator();
                while (it.hasNext()) {
                    ((CompletableDeferred) it.next()).completeExceptionally(th2);
                }
                concurrentHashMap.clear();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object drainQuietly(InputStream inputStream, Continuation<? super Unit> continuation) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                while (readLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)) != null) {
                }
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        private final String readLine(Reader reader) throws IOException {
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            while (true) {
                int i = reader.read();
                if (i < 0) {
                    if (z) {
                        return sb.toString();
                    }
                    return null;
                }
                if (i == 10) {
                    return sb.toString();
                }
                if (i != 13) {
                    if (sb.length() >= 4194304) {
                        throw new IOException("MCP stdio line too long");
                    }
                    sb.append((char) i);
                }
                z = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object connectUnsafe$notify(McpStdioProcess mcpStdioProcess, String str, Continuation<? super Unit> continuation) throws McpClientException {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "jsonrpc", "2.0");
            JsonElementBuildersKt.put(jsonObjectBuilder, "method", str);
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "params", new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.StdioMcpEndpoint$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StdioMcpEndpoint.Companion.connectUnsafe$notify$lambda$6$lambda$5((JsonObjectBuilder) obj);
                }
            });
            Object objConnectUnsafe$write = connectUnsafe$write(mcpStdioProcess, jsonObjectBuilder.build().toString(), continuation);
            return objConnectUnsafe$write == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objConnectUnsafe$write : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$11(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
