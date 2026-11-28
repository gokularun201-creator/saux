package com.wangzan101.mika.core.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.device.DeviceAccess;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteCancellation;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.remote.RemoteSteerReceipt;
import com.wangzan101.mika.core.remote.RemoteTask;
import com.wangzan101.mika.core.remote.RemoteTaskError;
import com.wangzan101.mika.core.remote.RemoteTaskService;
import com.wangzan101.mika.core.remote.RemoteTasks;
import com.wangzan101.mika.core.remote.RemoteWait;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: McpTaskTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 .2\u00020\u0001:\u0003,-.B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tB'\b\u0016\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\u000eJ\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010!J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001dH\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001dH\u0002J\u001f\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpTaskTools;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/core/remote/RemoteTaskService;", "device", "Lcom/wangzan101/mika/core/device/DeviceAccess;", "calls", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "<init>", "(Lcom/wangzan101/mika/core/remote/RemoteTaskService;Lcom/wangzan101/mika/core/device/DeviceAccess;Lcom/wangzan101/mika/core/calls/PhoneCallPort;)V", "tasks", "Lcom/wangzan101/mika/core/remote/RemoteTasks;", "pollMs", "", "(Lcom/wangzan101/mika/core/remote/RemoteTasks;JLcom/wangzan101/mika/core/device/DeviceAccess;)V", "deviceTools", "Lcom/wangzan101/mika/core/mcp/McpDeviceTools;", "callTools", "Lcom/wangzan101/mika/core/mcp/McpCallTools;", "tools", "", "Lcom/wangzan101/mika/core/mcp/McpTaskTools$Tool;", "getTools", "()Ljava/util/List;", "definitions", "Lkotlinx/serialization/json/JsonArray;", "has", "", "name", "", NotificationCompat.CATEGORY_CALL, "Lkotlinx/serialization/json/JsonObject;", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taskId", "describe", "task", "Lcom/wangzan101/mika/core/remote/RemoteTask;", "string", "key", "optString", "optInt", "", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "ToolError", "Tool", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpTaskTools {
    public static final String ANSWER = "mika_answer";
    public static final String CANCEL = "mika_cancel_task";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_LIST = 10;
    public static final int DEFAULT_WAIT_S = 30;
    public static final String LIST = "mika_list_tasks";
    public static final int MAX_ANSWER = 2000;
    public static final int MAX_GOAL = 4000;
    public static final int MAX_LIST = 50;
    public static final int MAX_WAIT_S = 50;
    private static final String ON_PHONE_NOTE = "This step needs the user on the phone and cannot be answered over MCP. Mika has shown its usual notification there; keep waiting with mika_wait_task or cancel the task.";
    public static final String RUN = "mika_run_task";
    public static final String STATUS = "mika_task_status";
    public static final String STEER = "mika_steer_task";
    public static final String WAIT = "mika_wait_task";
    private final McpCallTools callTools;
    private final McpDeviceTools deviceTools;
    private final RemoteTaskService service;
    private final List<Tool> tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.mcp.McpTaskTools$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.mcp.McpTaskTools", f = "McpTaskTools.kt", i = {}, l = {110, 137, 138}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return McpTaskTools.this.call(null, null, this);
        }
    }

    public McpTaskTools(RemoteTaskService service, DeviceAccess deviceAccess, PhoneCallPort phoneCallPort) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        McpDeviceTools mcpDeviceTools = deviceAccess != null ? new McpDeviceTools(deviceAccess) : null;
        this.deviceTools = mcpDeviceTools;
        McpCallTools mcpCallTools = phoneCallPort != null ? new McpCallTools(phoneCallPort) : null;
        this.callTools = mcpCallTools;
        Companion companion = INSTANCE;
        List listListOf = CollectionsKt.listOf((Object[]) new Tool[]{new Tool(RUN, "Hand Mika a task to do on the Android phone. Mika runs its own agent on the phone (apps, web, files) and records the task in a conversation the user can see in the app. Returns a task_id right away; follow it with mika_wait_task. Payments and confirmations are never approved over MCP.", companion.schema(CollectionsKt.listOf(TaskService.EXTRA_GOAL), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$4((JsonObjectBuilder) obj);
            }
        }), false), new Tool(STATUS, "Current state of a task: status, latest progress note, the question it is waiting on, or the final answer.", companion.schema(CollectionsKt.listOf("task_id"), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$5((JsonObjectBuilder) obj);
            }
        }), true), new Tool(WAIT, "Wait until the task's status changes or it finishes, up to timeout_s seconds (default 30, at most 50), then return its state. Call again to keep waiting.", companion.schema(CollectionsKt.listOf("task_id"), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$7((JsonObjectBuilder) obj);
            }
        }), true), new Tool(ANSWER, "Answer the question Mika asked in this task (status waiting_for_answer). Cannot approve payments, confirmations or steps handed to the user; those stay on the phone.", companion.schema(CollectionsKt.listOf((Object[]) new String[]{"task_id", "text"}), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$9((JsonObjectBuilder) obj);
            }
        }), false), new Tool(STEER, "Add instructions to a running remote task, keeping its task_id and context. Accepted means queued, not executed; check steers in mika_task_status for the message_id. Does not answer questions, approve payments, resume paused tasks, or start a new task.", companion.schema(CollectionsKt.listOf((Object[]) new String[]{"task_id", "text"}), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$11((JsonObjectBuilder) obj);
            }
        }), false), new Tool(CANCEL, "Stop a remote task.", companion.schema(CollectionsKt.listOf("task_id"), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$12((JsonObjectBuilder) obj);
            }
        }), false), new Tool(LIST, "Recent remote tasks, newest first.", companion.schema(CollectionsKt.emptyList(), new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$14((JsonObjectBuilder) obj);
            }
        }), true)});
        List<Tool> tools = mcpDeviceTools != null ? mcpDeviceTools.getTools() : null;
        List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) (tools == null ? CollectionsKt.emptyList() : tools));
        List<Tool> tools2 = mcpCallTools != null ? mcpCallTools.getTools() : null;
        this.tools = CollectionsKt.plus((Collection) listPlus, (Iterable) (tools2 == null ? CollectionsKt.emptyList() : tools2));
    }

    public /* synthetic */ McpTaskTools(RemoteTaskService remoteTaskService, DeviceAccess deviceAccess, PhoneCallPort phoneCallPort, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTaskService, (i & 2) != 0 ? null : deviceAccess, (i & 4) != 0 ? null : phoneCallPort);
    }

    public /* synthetic */ McpTaskTools(RemoteTasks remoteTasks, long j, DeviceAccess deviceAccess, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, (i & 2) != 0 ? 250L : j, (i & 4) != 0 ? null : deviceAccess);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public McpTaskTools(RemoteTasks tasks, long j, DeviceAccess deviceAccess) {
        this(new RemoteTaskService(tasks, j, null, 4, null), deviceAccess, (PhoneCallPort) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(tasks, "tasks");
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpTaskTools$ToolError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ToolError extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ToolError(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpTaskTools$Tool;", "", "name", "", "description", "schema", "Lkotlinx/serialization/json/JsonObject;", "readOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Z)V", "getName", "()Ljava/lang/String;", "getDescription", "getSchema", "()Lkotlinx/serialization/json/JsonObject;", "getReadOnly", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tool {
        private final String description;
        private final String name;
        private final boolean readOnly;
        private final JsonObject schema;

        public static /* synthetic */ Tool copy$default(Tool tool, String str, String str2, JsonObject jsonObject, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tool.name;
            }
            if ((i & 2) != 0) {
                str2 = tool.description;
            }
            if ((i & 4) != 0) {
                jsonObject = tool.schema;
            }
            if ((i & 8) != 0) {
                z = tool.readOnly;
            }
            return tool.copy(str, str2, jsonObject, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getSchema() {
            return this.schema;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
        }

        public final Tool copy(String name, String description, JsonObject schema, boolean readOnly) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(schema, "schema");
            return new Tool(name, description, schema, readOnly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tool)) {
                return false;
            }
            Tool tool = (Tool) other;
            return Intrinsics.areEqual(this.name, tool.name) && Intrinsics.areEqual(this.description, tool.description) && Intrinsics.areEqual(this.schema, tool.schema) && this.readOnly == tool.readOnly;
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.schema.hashCode()) * 31) + Boolean.hashCode(this.readOnly);
        }

        public String toString() {
            return "Tool(name=" + this.name + ", description=" + this.description + ", schema=" + this.schema + ", readOnly=" + this.readOnly + ")";
        }

        public Tool(String name, String description, JsonObject schema, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(schema, "schema");
            this.name = name;
            this.description = description;
            this.schema = schema;
            this.readOnly = z;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getReadOnly() {
            return this.readOnly;
        }

        public final JsonObject getSchema() {
            return this.schema;
        }
    }

    public final List<Tool> getTools() {
        return this.tools;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$4(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        JsonElementBuildersKt.putJsonObject(schema, TaskService.EXTRA_GOAL, new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$4$lambda$1((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(schema, "request_id", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$4$lambda$2((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(schema, TaskService.EXTRA_CONVERSATION, new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$4$lambda$3((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$4$lambda$1(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "What to get done, in plain words, as you would tell a person.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$4$lambda$2(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "format", "uuid");
        JsonElementBuildersKt.put(putJsonObject, "description", "Choose a lowercase UUID before submitting. It is also the task_id for status after a lost reply. Reuse only for the same request.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$4$lambda$3(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "Optional: continue a conversation returned by an earlier task so Mika keeps its context.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$5(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$7(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "timeout_s", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$7$lambda$6((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$7$lambda$6(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "integer");
        JsonElementBuildersKt.put(putJsonObject, "minimum", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maximum", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "description", "Longest wait in seconds.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$9(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "text", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$9$lambda$8((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$9$lambda$8(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "description", "The answer.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$11(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        JsonElementBuildersKt.putJsonObject(schema, "text", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$11$lambda$10((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$11$lambda$10(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "minLength", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maxLength", (Number) 4000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$12(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        INSTANCE.taskIdProp(schema);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$14(JsonObjectBuilder schema) {
        Intrinsics.checkNotNullParameter(schema, "$this$schema");
        JsonElementBuildersKt.putJsonObject(schema, "limit", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return McpTaskTools.tools$lambda$14$lambda$13((JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tools$lambda$14$lambda$13(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "integer");
        JsonElementBuildersKt.put(putJsonObject, "minimum", (Number) 1);
        JsonElementBuildersKt.put(putJsonObject, "maximum", (Number) 50);
        JsonElementBuildersKt.put(putJsonObject, "description", "How many (default 10).");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit definitions$lambda$18$lambda$17$lambda$16$lambda$15(Tool tool, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "readOnlyHint", Boolean.valueOf(tool.getReadOnly()));
        boolean z = true;
        if (!tool.getReadOnly()) {
            JsonElementBuildersKt.put(putJsonObject, "destructiveHint", Boolean.valueOf(!Intrinsics.areEqual(tool.getName(), ANSWER)));
        }
        if (!Intrinsics.areEqual(tool.getName(), RUN) && !Intrinsics.areEqual(tool.getName(), STEER)) {
            z = false;
        }
        JsonElementBuildersKt.put(putJsonObject, "openWorldHint", Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final boolean has(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<Tool> list = this.tools;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Tool) it.next()).getName(), name)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x022a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x0233 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x023f A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0248 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0252 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x029b A[PHI: r10
  0x029b: PHI (r10v7 java.lang.String) = (r10v6 java.lang.String), (r10v8 java.lang.String) binds: [B:141:0x02b1, B:129:0x0298] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:154:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:1: B:96:0x020a->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:? A[LOOP:2: B:113:0x024c->B:158:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x014e A[Catch: RemoteTaskError -> 0x0047, LOOP:0: B:59:0x0148->B:61:0x014e, LOOP_END, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f0 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01fc A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0206 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0210 A[Catch: RemoteTaskError -> 0x0047, TryCatch #0 {RemoteTaskError -> 0x0047, blocks: (B:13:0x0030, B:120:0x026d, B:17:0x003d, B:103:0x022b, B:18:0x0042, B:58:0x012f, B:59:0x0148, B:61:0x014e, B:62:0x0164, B:23:0x004d, B:27:0x005c, B:30:0x0066, B:33:0x0073, B:34:0x0099, B:37:0x00a3, B:40:0x00b5, B:41:0x00c9, B:44:0x00d3, B:46:0x00fc, B:47:0x0101, B:48:0x0107, B:51:0x0111, B:53:0x011f, B:55:0x0126, B:63:0x0177, B:66:0x0181, B:67:0x0191, B:70:0x019a, B:71:0x01af, B:74:0x01b8, B:76:0x01c1, B:81:0x01cb, B:85:0x01d8, B:86:0x01ec, B:88:0x01f0, B:90:0x01f6, B:92:0x01fc, B:95:0x0206, B:96:0x020a, B:98:0x0210, B:100:0x0220, B:104:0x022f, B:106:0x0233, B:108:0x0239, B:110:0x023f, B:112:0x0248, B:113:0x024c, B:115:0x0252, B:117:0x0262, B:122:0x0271, B:123:0x0289), top: B:151:0x0028 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object call(String str, final JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String message;
        McpDeviceTools mcpDeviceTools;
        McpCallTools mcpCallTools;
        List<Tool> tools;
        List<Tool> list;
        Iterator<T> it;
        List<Tool> tools2;
        List<Tool> list2;
        Iterator<T> it2;
        String strString;
        String str2;
        String strString2;
        String str3;
        JsonObjectBuilder jsonObjectBuilder;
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
        Object objCall = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        String str4 = "";
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objCall);
                        return (JsonObject) objCall;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objCall);
                    return (JsonObject) objCall;
                }
                ResultKt.throwOnFailure(objCall);
                RemoteWait remoteWait = (RemoteWait) objCall;
                jsonObjectBuilder = new JsonObjectBuilder();
                for (Map.Entry<String, JsonElement> entry : describe(remoteWait.getTask()).entrySet()) {
                    jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "changed", Boxing.boxBoolean(remoteWait.getChanged()));
                return jsonObjectBuilder.build();
            }
            ResultKt.throwOnFailure(objCall);
            switch (str.hashCode()) {
                case -1222938522:
                    if (str.equals(RUN)) {
                        if (jsonObject.containsKey((Object) "request_id")) {
                            strString = string(jsonObject, "request_id");
                            if (strString == null) {
                                str2 = "";
                            }
                            RemoteTaskService remoteTaskService = this.service;
                            strString2 = string(jsonObject, TaskService.EXTRA_GOAL);
                            if (strString2 == null) {
                                str3 = "";
                            } else {
                                str3 = strString2;
                            }
                            return describe(RemoteTaskService.start$default(remoteTaskService, str3, optString(jsonObject, TaskService.EXTRA_CONVERSATION), str2, null, 8, null));
                        }
                        strString = null;
                        str2 = strString;
                        RemoteTaskService remoteTaskService2 = this.service;
                        strString2 = string(jsonObject, TaskService.EXTRA_GOAL);
                        if (strString2 == null) {
                            str3 = "";
                        } else {
                            str3 = strString2;
                        }
                        return describe(RemoteTaskService.start$default(remoteTaskService2, str3, optString(jsonObject, TaskService.EXTRA_CONVERSATION), str2, null, 8, null));
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null && (tools2 = mcpDeviceTools.getTools()) != null) {
                        list2 = tools2;
                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools2 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools2.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null && (tools = mcpCallTools.getTools()) != null) {
                        list = tools;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools2 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools2.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case -326514918:
                    if (str.equals(LIST)) {
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.putJsonArray(jsonObjectBuilder2, "tasks", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return McpTaskTools.call$lambda$32$lambda$31(this.f$0, jsonObject, (JsonArrayBuilder) obj);
                            }
                        });
                        return jsonObjectBuilder2.build();
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools3 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools3.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools4 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools4.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools3 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools3.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools4 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools4.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case 32337695:
                    if (str.equals(STATUS)) {
                        return describe(this.service.get(taskId(jsonObject)));
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools5 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools5.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools6 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools6.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools5 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools5.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools6 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools6.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case 239621634:
                    if (str.equals(WAIT)) {
                        RemoteTaskService remoteTaskService3 = this.service;
                        String strTaskId = taskId(jsonObject);
                        Integer numOptInt = optInt(jsonObject, "timeout_s");
                        int iIntValue = numOptInt != null ? numOptInt.intValue() : 30;
                        anonymousClass1.label = 1;
                        objCall = remoteTaskService3.wait(strTaskId, iIntValue, anonymousClass1);
                        if (objCall == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        RemoteWait remoteWait2 = (RemoteWait) objCall;
                        jsonObjectBuilder = new JsonObjectBuilder();
                        while (r10.hasNext()) {
                            jsonObjectBuilder.put(entry.getKey(), entry.getValue());
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder, "changed", Boxing.boxBoolean(remoteWait2.getChanged()));
                        return jsonObjectBuilder.build();
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools7 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools7.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools8 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools8.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools7 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools7.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools8 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools8.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case 716301149:
                    if (str.equals(CANCEL)) {
                        RemoteCancellation remoteCancellationCancel = this.service.cancel(taskId(jsonObject));
                        JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "task_id", remoteCancellationCancel.getTaskId());
                        JsonElementBuildersKt.put(jsonObjectBuilder3, RemoteStatus.CANCELLED, Boxing.boxBoolean(remoteCancellationCancel.getAccepted()));
                        String status = remoteCancellationCancel.getStatus();
                        if (status != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder3, NotificationCompat.CATEGORY_STATUS, status);
                        }
                        return jsonObjectBuilder3.build();
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools9 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools9.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools10 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools10.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools9 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools9.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools10 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools10.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case 967189675:
                    if (str.equals(ANSWER)) {
                        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                        RemoteTaskService remoteTaskService4 = this.service;
                        String strTaskId2 = taskId(jsonObject);
                        String strString3 = string(jsonObject, "text");
                        if (strString3 == null) {
                            strString3 = "";
                        }
                        JsonElementBuildersKt.put(jsonObjectBuilder4, "task_id", remoteTaskService4.answer(strTaskId2, strString3));
                        JsonElementBuildersKt.put(jsonObjectBuilder4, HelperHandoff.KEY_ACCEPTED, Boxing.boxBoolean(true));
                        return jsonObjectBuilder4.build();
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools11 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools11.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools12 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools12.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools11 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools11.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools12 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools12.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                case 1358642592:
                    if (str.equals(STEER)) {
                        RemoteTaskService remoteTaskService5 = this.service;
                        String strTaskId3 = taskId(jsonObject);
                        String strString4 = string(jsonObject, "text");
                        if (strString4 == null) {
                            strString4 = "";
                        }
                        RemoteSteerReceipt remoteSteerReceiptSteer = remoteTaskService5.steer(strTaskId3, strString4);
                        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "task_id", remoteSteerReceiptSteer.getTaskId());
                        JsonElementBuildersKt.put(jsonObjectBuilder5, TaskService.EXTRA_MESSAGE_ID, remoteSteerReceiptSteer.getMessageId());
                        JsonElementBuildersKt.put(jsonObjectBuilder5, HelperHandoff.KEY_ACCEPTED, Boxing.boxBoolean(true));
                        return jsonObjectBuilder5.build();
                    }
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools13 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools13.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools14 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools14.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools13 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools13.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools14 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools14.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
                default:
                    mcpDeviceTools = this.deviceTools;
                    if (mcpDeviceTools != null) {
                        list2 = tools2;
                        if (list2 instanceof Collection) {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools15 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools15.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it2.next()).getName(), str)) {
                                    McpDeviceTools mcpDeviceTools16 = this.deviceTools;
                                    anonymousClass1.label = 2;
                                    objCall = mcpDeviceTools16.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    mcpCallTools = this.callTools;
                    if (mcpCallTools != null) {
                        list = tools;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools15 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools15.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((Tool) it.next()).getName(), str)) {
                                    McpCallTools mcpCallTools16 = this.callTools;
                                    anonymousClass1.label = 3;
                                    objCall = mcpCallTools16.call(str, jsonObject, anonymousClass1);
                                    if (objCall == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return (JsonObject) objCall;
                                }
                            }
                        }
                    }
                    throw new ToolError("Unknown tool: " + str);
            }
        } catch (RemoteTaskError e) {
            if (e instanceof RemoteTaskError.NoSuchTask) {
                str4 = "No MCP task with id " + ((RemoteTaskError.NoSuchTask) e).getId();
            } else if (e instanceof RemoteTaskError.NoSuchRecord) {
                message = e.getMessage();
                if (message != null) {
                    str4 = message;
                }
            } else if (e instanceof RemoteTaskError.BadConversation) {
                str4 = "conversation must be one returned by an earlier MCP task (looks like mcp-<uuid>)";
            } else if (e instanceof RemoteTaskError.NeedsPhone) {
                str4 = ON_PHONE_NOTE;
            } else if (e instanceof RemoteTaskError.QuestionClosed) {
                str4 = "The question is no longer open; check mika_task_status.";
            } else {
                if (!(e instanceof RemoteTaskError.General)) {
                    throw new NoWhenBranchMatchedException();
                }
                message = e.getMessage();
                if (message != null) {
                    str4 = message;
                }
            }
            throw new ToolError(str4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$32$lambda$31(McpTaskTools mcpTaskTools, JsonObject jsonObject, JsonArrayBuilder putJsonArray) throws ToolError {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        RemoteTaskService remoteTaskService = mcpTaskTools.service;
        Integer numOptInt = mcpTaskTools.optInt(jsonObject, "limit");
        for (RemoteTask remoteTask : remoteTaskService.list(numOptInt != null ? numOptInt.intValue() : 10)) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "task_id", remoteTask.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, RemoteStatus.INSTANCE.of(remoteTask.getState()));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, remoteTask.getGoal());
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_CONVERSATION, remoteTask.getConversation());
            JsonElementBuildersKt.put(jsonObjectBuilder, "started_at_ms", Long.valueOf(remoteTask.getCreatedAtMs()));
            putJsonArray.add(jsonObjectBuilder.build());
        }
        return Unit.INSTANCE;
    }

    private final String taskId(JsonObject args) throws ToolError {
        String strString = string(args, "task_id");
        return strString == null ? "" : strString;
    }

    private final String string(JsonObject args, String key) throws ToolError {
        JsonElement jsonElement = (JsonElement) args.get((Object) key);
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            throw new ToolError(key + " must be a string");
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        if (jsonPrimitive.getIsString()) {
            return jsonPrimitive.getContent();
        }
        throw new ToolError(key + " must be a string");
    }

    private final String optString(JsonObject args, String key) {
        return string(args, key);
    }

    private final Integer optInt(JsonObject args, String key) throws ToolError {
        int iIntValue;
        Double doubleOrNull;
        JsonElement jsonElement = (JsonElement) args.get((Object) key);
        Integer numValueOf = null;
        if (jsonElement == null || Intrinsics.areEqual(jsonElement, JsonNull.INSTANCE)) {
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            throw new ToolError(key + " must be an integer");
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
        if (jsonPrimitive.getIsString()) {
            throw new ToolError(key + " must be an integer");
        }
        Integer intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
            if (contentOrNull != null && (doubleOrNull = StringsKt.toDoubleOrNull(contentOrNull)) != null) {
                double dDoubleValue = doubleOrNull.doubleValue();
                if (dDoubleValue % 1.0d != 0.0d || -1.0E9d > dDoubleValue || dDoubleValue > 1.0E9d) {
                    doubleOrNull = null;
                }
                if (doubleOrNull != null) {
                    numValueOf = Integer.valueOf((int) doubleOrNull.doubleValue());
                }
            }
            if (numValueOf == null) {
                throw new ToolError(key + " must be an integer");
            }
            iIntValue = numValueOf.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX INFO: compiled from: McpTaskTools.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J/\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0017\u0010\u001c\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d¢\u0006\u0002\b H\u0002J\u000e\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpTaskTools$Companion;", "", "<init>", "()V", "RUN", "", "STEER", "STATUS", "WAIT", "ANSWER", "CANCEL", "LIST", "DEFAULT_WAIT_S", "", "MAX_WAIT_S", "DEFAULT_LIST", "MAX_LIST", "MAX_GOAL", "MAX_ANSWER", "ON_PHONE_NOTE", "newConversation", "isConversation", "", "id", "schema", "Lkotlinx/serialization/json/JsonObject;", "required", "", "props", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "taskIdProp", "Lkotlinx/serialization/json/JsonElement;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String newConversation() {
            return RemoteTaskService.INSTANCE.newConversation();
        }

        public final boolean isConversation(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return RemoteTaskService.INSTANCE.isConversation(id);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit schema$lambda$2$lambda$1(List list, JsonArrayBuilder putJsonArray) {
            Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                JsonElementBuildersKt.add(putJsonArray, (String) it.next());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonElement taskIdProp(JsonObjectBuilder jsonObjectBuilder) {
            return JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "task_id", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.Companion.taskIdProp$lambda$3((JsonObjectBuilder) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit taskIdProp$lambda$3(JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "type", "string");
            JsonElementBuildersKt.put(putJsonObject, "description", "The task_id returned by mika_run_task.");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject schema(final List<String> required, Function1<? super JsonObjectBuilder, Unit> props) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "properties", props);
            JsonElementBuildersKt.putJsonArray(jsonObjectBuilder, "required", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.Companion.schema$lambda$2$lambda$1(required, (JsonArrayBuilder) obj);
                }
            });
            JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
            return jsonObjectBuilder.build();
        }
    }

    public final JsonArray definitions() {
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (final Tool tool : this.tools) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "name", tool.getName());
            JsonElementBuildersKt.put(jsonObjectBuilder, "description", tool.getDescription());
            jsonObjectBuilder.put("inputSchema", tool.getSchema());
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "annotations", new Function1() { // from class: com.wangzan101.mika.core.mcp.McpTaskTools$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return McpTaskTools.definitions$lambda$18$lambda$17$lambda$16$lambda$15(tool, (JsonObjectBuilder) obj);
                }
            });
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        return jsonArrayBuilder.build();
    }

    private final JsonObject describe(RemoteTask task) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (Map.Entry<String, JsonElement> entry : RemoteStatus.INSTANCE.describe(task).entrySet()) {
            jsonObjectBuilder.put(entry.getKey(), entry.getValue());
        }
        String strOf = RemoteStatus.INSTANCE.of(task.getState());
        if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_ON_PHONE)) {
            JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        } else if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_FOR_ANSWER)) {
            JsonElementBuildersKt.put(jsonObjectBuilder, AppsAfterTask.KEY_NOTE, "Mika is asking a question. Reply with mika_answer; the user can also answer on the phone.");
        }
        return jsonObjectBuilder.build();
    }
}
