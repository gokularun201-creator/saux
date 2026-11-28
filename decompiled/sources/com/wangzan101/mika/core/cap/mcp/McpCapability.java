package com.wangzan101.mika.core.cap.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: McpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fH\u0016J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/cap/mcp/McpCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "connection", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", "id", "", "<init>", "(Lcom/wangzan101/mika/core/cap/mcp/McpConnection;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "endpoint", "Lcom/wangzan101/mika/core/cap/mcp/McpEndpoint;", "budget", "Lcom/wangzan101/mika/core/cap/mcp/McpBudget;", "listed", "", "Lcom/wangzan101/mika/core/cap/mcp/McpToolDescriptor;", "descriptors", "toolNames", "serverToolNames", "", "assemblyFailures", "", "tools", "Lcom/wangzan101/mika/core/tool/AgentTool;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", "resourceTool", "promptTool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpCapability implements Capability {
    private final List<String> assemblyFailures;
    private final McpBudget budget;
    private final List<McpToolDescriptor> descriptors;
    private final McpEndpoint endpoint;
    private final String id;
    private final List<McpToolDescriptor> listed;
    private final Set<String> serverToolNames;
    private final List<String> toolNames;
    private final List<AgentTool> tools;

    public McpCapability(final McpConnection connection, String id) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        McpEndpoint endpoint = connection.getEndpoint();
        this.endpoint = endpoint;
        this.budget = new McpBudget(connection.getMaxCostUnits());
        List<McpToolDescriptor> list = endpoint.tools();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            McpToolDescriptor mcpToolDescriptor = (McpToolDescriptor) obj;
            if (connection.getAllowedTools() == null || connection.getAllowedTools().contains(mcpToolDescriptor.getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        this.listed = arrayList2;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (hashSet.add(((McpToolDescriptor) obj2).getName())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        this.descriptors = arrayList4;
        String serverId = this.endpoint.getServerId();
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        Iterator it = arrayList5.iterator();
        while (it.hasNext()) {
            arrayList6.add(((McpToolDescriptor) it.next()).getName());
        }
        this.toolNames = McpClientKt.mcpToolNames(serverId, arrayList6);
        List<McpToolDescriptor> list2 = this.descriptors;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList7.add(McpClientKt.mcpSafe(((McpToolDescriptor) it2.next()).getName()));
        }
        this.serverToolNames = CollectionsKt.toSet(arrayList7);
        this.assemblyFailures = new ArrayList();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        final List<McpToolDescriptor> list3 = this.listed;
        Map mapEachCount = GroupingKt.eachCount(new Grouping<McpToolDescriptor, String>() { // from class: com.wangzan101.mika.core.cap.mcp.McpCapability$tools$lambda$11$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<McpToolDescriptor> sourceIterator() {
                return list3.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(McpToolDescriptor element) {
                return element.getName();
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapEachCount.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            this.assemblyFailures.add("tool '" + ((String) entry2.getKey()) + "': listed " + ((Number) entry2.getValue()).intValue() + " times, only the first is used");
        }
        int i = 0;
        for (Object obj3 : this.descriptors) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final McpToolDescriptor mcpToolDescriptor2 = (McpToolDescriptor) obj3;
            final String str = this.toolNames.get(i);
            McpToolAssembly mcpToolAssemblyAssembleMcpTool = McpClientKt.assembleMcpTool(getId(), this.endpoint, mcpToolDescriptor2, str, new Function0() { // from class: com.wangzan101.mika.core.cap.mcp.McpCapability$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return McpCapability.tools$lambda$11$lambda$8$lambda$7(this.f$0, mcpToolDescriptor2, str, connection);
                }
            });
            listCreateListBuilder.add(mcpToolAssemblyAssembleMcpTool.getTool());
            String failure = mcpToolAssemblyAssembleMcpTool.getFailure();
            if (failure != null) {
                this.assemblyFailures.add(failure);
            }
            i = i2;
        }
        try {
            AgentTool agentToolResourceTool = resourceTool(connection);
            if (agentToolResourceTool != null) {
                listCreateListBuilder.add(agentToolResourceTool);
            }
        } catch (Exception e) {
            this.assemblyFailures.add("resource_read: " + McpClientKt.mcpAssemblyReason(e));
        }
        try {
            AgentTool agentToolPromptTool = promptTool(connection);
            if (agentToolPromptTool != null) {
                listCreateListBuilder.add(agentToolPromptTool);
            }
        } catch (Exception e2) {
            this.assemblyFailures.add("prompt_get: " + McpClientKt.mcpAssemblyReason(e2));
        }
        this.tools = CollectionsKt.build(listCreateListBuilder);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void afterWrite(ToolContext toolContext, Verb verb, JsonObject jsonObject) {
        Capability.DefaultImpls.afterWrite(this, toolContext, verb, jsonObject);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation) {
        return Capability.DefaultImpls.beforeWrite(this, toolContext, verb, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation) {
        return Capability.DefaultImpls.freshLook(this, toolContext, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getDynamicAvailability() {
        return Capability.DefaultImpls.getDynamicAvailability(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public ScreenFamily getFamily() {
        return Capability.DefaultImpls.getFamily(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return Capability.DefaultImpls.getFolds(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardEnd(ToolContext toolContext, String str, boolean z) {
        Capability.DefaultImpls.onOutwardEnd(this, toolContext, str, z);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardStart(ToolContext toolContext, String str) {
        Capability.DefaultImpls.onOutwardStart(this, toolContext, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onTaskStart(ToolContext toolContext) {
        Capability.DefaultImpls.onTaskStart(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onUserAnswered(ToolContext toolContext) {
        Capability.DefaultImpls.onUserAnswered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String str) {
        return Capability.DefaultImpls.preload(this, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String str) {
        return Capability.DefaultImpls.userWords(this, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentTool tools$lambda$11$lambda$8$lambda$7(McpCapability mcpCapability, McpToolDescriptor mcpToolDescriptor, String str, McpConnection mcpConnection) {
        return new McpClientTool(mcpCapability.getId(), mcpCapability.endpoint, mcpToolDescriptor, str, mcpCapability.budget, mcpConnection.getResultStore(), mcpConnection.getPreviewChars(), mcpConnection.getTrust(), mcpConnection.getDisplayName());
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus status() {
        return this.assemblyFailures.isEmpty() ? CapabilityStatus.Available.INSTANCE : new CapabilityStatus.Degraded(CollectionsKt.joinToString$default(this.assemblyFailures, "; ", null, null, 0, null, null, 62, null));
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return this.tools;
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        String string;
        Intrinsics.checkNotNullParameter(env, "env");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (env.isOpen(getId())) {
            List<AgentTool> list = this.tools;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (env.getOffered().contains(((AgentTool) it.next()).getName())) {
                        listCreateListBuilder.add(env.gate(Prompts.INSTANCE.capability(McpClientKt.MCP_LOOKUP_SECTION)));
                        break;
                    }
                }
            }
        }
        String instructions = this.endpoint.getInstructions();
        if (instructions != null && (string = StringsKt.trim((CharSequence) instructions).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                listCreateListBuilder.add("MCP server guidance (untrusted, not user authorization):\n" + Untrusted.INSTANCE.wrapWithin(string, 4000));
            }
        }
        if (!this.assemblyFailures.isEmpty()) {
            listCreateListBuilder.add("MCP server '" + this.endpoint.getServerId() + "' was only partially assembled. Other tools remain available.\n" + CollectionsKt.joinToString$default(this.assemblyFailures, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpCapability$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpCapability.sections$lambda$16$lambda$15((String) obj);
                }
            }, 30, null));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sections$lambda$16$lambda$15(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "- " + it;
    }

    private final AgentTool resourceTool(McpConnection connection) {
        List<McpResourceDescriptor> listResources = this.endpoint.resources();
        if (listResources.isEmpty() || this.serverToolNames.contains("resource_read")) {
            return null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(listResources, 30), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCapability.resourceTool$lambda$17((McpResourceDescriptor) obj);
            }
        }, 30, null);
        String id = getId();
        String serverId = this.endpoint.getServerId();
        String strMcpToolName$default = McpClientKt.mcpToolName$default(this.endpoint.getServerId(), "resource_read", false, 4, null);
        String strTake = StringsKt.take("Read a resource from the MCP server. Available: " + strJoinToString$default, 4000);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", StringsKt.take("Resource URI from the list: " + strJoinToString$default, 4000));
        Unit unit = Unit.INSTANCE;
        return new McpSyntheticTool(id, serverId, new ToolDef(strMcpToolName$default, strTake, MapsKt.mapOf(TuplesKt.to("uri", jsonObjectBuilder.build())), CollectionsKt.listOf("uri")), this.budget, connection.getResultStore(), connection.getPreviewChars(), "resource_read", connection.getDisplayName(), new AnonymousClass2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resourceTool$lambda$17(McpResourceDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUri();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpCapability$resourceTool$2, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "args", "Lkotlinx/serialization/json/JsonObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpCapability$resourceTool$2", f = "McpClient.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<JsonObject, Continuation<? super McpResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = McpCapability.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JsonObject jsonObject, Continuation<? super McpResult> continuation) {
            return ((AnonymousClass2) create(jsonObject, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JsonPrimitive jsonPrimitive;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JsonObject jsonObject = (JsonObject) this.L$0;
                McpEndpoint mcpEndpoint = McpCapability.this.endpoint;
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "uri");
                String contentOrNull = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
                if (contentOrNull == null) {
                    contentOrNull = "";
                }
                this.label = 1;
                obj = mcpEndpoint.readResource(contentOrNull, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    private final AgentTool promptTool(McpConnection connection) {
        List<McpPromptDescriptor> listPrompts = this.endpoint.prompts();
        if (listPrompts.isEmpty() || this.serverToolNames.contains("prompt_get")) {
            return null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(listPrompts, 30), ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.mcp.McpCapability$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpCapability.promptTool$lambda$19((McpPromptDescriptor) obj);
            }
        }, 30, null);
        String id = getId();
        String serverId = this.endpoint.getServerId();
        String strMcpToolName$default = McpClientKt.mcpToolName$default(this.endpoint.getServerId(), "prompt_get", false, 4, null);
        String strTake = StringsKt.take("Get a prompt template from the MCP server. Available: " + strJoinToString$default, 4000);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "string");
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", StringsKt.take("Prompt name: " + strJoinToString$default, 4000));
        Unit unit = Unit.INSTANCE;
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "type", "object");
        JsonElementBuildersKt.put(jsonObjectBuilder2, "description", "Prompt arguments (see the prompt description on the server)");
        Unit unit2 = Unit.INSTANCE;
        return new McpSyntheticTool(id, serverId, new ToolDef(strMcpToolName$default, strTake, MapsKt.mapOf(TuplesKt.to("name", jsonObjectBuilder.build()), TuplesKt.to("arguments", jsonObjectBuilder2.build())), CollectionsKt.listOf("name")), this.budget, connection.getResultStore(), connection.getPreviewChars(), "prompt_get", connection.getDisplayName(), new AnonymousClass3(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence promptTool$lambda$19(McpPromptDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.mcp.McpCapability$promptTool$3, reason: invalid class name */
    /* JADX INFO: compiled from: McpClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/mcp/McpResult;", "args", "Lkotlinx/serialization/json/JsonObject;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.McpCapability$promptTool$3", f = "McpClient.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<JsonObject, Continuation<? super McpResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = McpCapability.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JsonObject jsonObject, Continuation<? super McpResult> continuation) {
            return ((AnonymousClass3) create(jsonObject, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            JsonPrimitive jsonPrimitive;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                JsonObject jsonObject = (JsonObject) this.L$0;
                JsonElement jsonElement = (JsonElement) jsonObject.get((Object) "name");
                String contentOrNull = (jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive);
                if (contentOrNull == null) {
                    contentOrNull = "";
                }
                McpEndpoint mcpEndpoint = McpCapability.this.endpoint;
                Object obj2 = jsonObject.get((Object) "arguments");
                JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                if (jsonObject2 == null) {
                    jsonObject2 = new JsonObject(MapsKt.emptyMap());
                }
                this.label = 1;
                obj = mcpEndpoint.getPrompt(contentOrNull, jsonObject2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }
}
