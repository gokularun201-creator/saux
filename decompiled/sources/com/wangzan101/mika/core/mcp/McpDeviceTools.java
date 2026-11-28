package com.wangzan101.mika.core.mcp;

import androidx.core.app.NotificationCompat;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.core.device.DeviceAccess;
import com.wangzan101.mika.core.device.DeviceAccessJsonKt;
import com.wangzan101.mika.core.device.DeviceAccessResult;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: McpDeviceTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpDeviceTools;", "", "device", "Lcom/wangzan101/mika/core/device/DeviceAccess;", "<init>", "(Lcom/wangzan101/mika/core/device/DeviceAccess;)V", "schema", "Lkotlinx/serialization/json/JsonObject;", "tools", "", "Lcom/wangzan101/mika/core/mcp/McpTaskTools$Tool;", "getTools", "()Ljava/util/List;", NotificationCompat.CATEGORY_CALL, "name", "", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpDeviceTools {
    public static final String STATE = "mika_device_state";
    public static final String UNLOCK = "mika_unlock_device";
    public static final String WAKE = "mika_wake_device";
    private final DeviceAccess device;
    private final JsonObject schema;
    private final List<McpTaskTools.Tool> tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.mcp.McpDeviceTools$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpDeviceTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.mcp.McpDeviceTools", f = "McpDeviceTools.kt", i = {}, l = {27, MotionEventCompat.AXIS_RELATIVE_Y, 29}, m = NotificationCompat.CATEGORY_CALL, n = {}, s = {})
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
            return McpDeviceTools.this.call(null, null, this);
        }
    }

    public McpDeviceTools(DeviceAccess device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.device = device;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
        jsonObjectBuilder.put("properties", new JsonObject(MapsKt.emptyMap()));
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put("required", jsonArrayBuilder.build());
        JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        this.schema = jsonObjectBuild;
        this.tools = CollectionsKt.listOf((Object[]) new McpTaskTools.Tool[]{new McpTaskTools.Tool(STATE, "Read phone screen/lock state and whether local remote-unlock permission is enabled. No credentials are returned.", jsonObjectBuild, true), new McpTaskTools.Tool(WAKE, "Wake the main phone screen. Requires the phone's remote wake/unlock setting. Does not unlock it.", jsonObjectBuild, false), new McpTaskTools.Tool(UNLOCK, "Wake and unlock the phone using only permission and credentials configured locally on the phone. Call before mika_run_task, or when a task is paused because the phone is locked. A failed credential attempt blocks further attempts until reconfigured on the phone. Cannot approve payments or bypass authentication.", jsonObjectBuild, false)});
    }

    public final List<McpTaskTools.Tool> getTools() {
        return this.tools;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object call(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        DeviceAccessResult deviceAccessResult;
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
        Object objWake = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWake);
            if (!jsonObject.isEmpty()) {
                throw new McpTaskTools.ToolError("Device tools accept no arguments; configure credentials on the phone.");
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1798418300) {
                if (iHashCode != 221015588) {
                    if (iHashCode == 1621191829 && str.equals(STATE)) {
                        DeviceAccess deviceAccess = this.device;
                        anonymousClass1.label = 1;
                        objWake = deviceAccess.state(anonymousClass1);
                        if (objWake == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        deviceAccessResult = (DeviceAccessResult) objWake;
                    }
                } else if (str.equals(UNLOCK)) {
                    DeviceAccess deviceAccess2 = this.device;
                    anonymousClass1.label = 3;
                    objWake = DeviceAccess.unlock$default(deviceAccess2, null, anonymousClass1, 1, null);
                    if (objWake == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deviceAccessResult = (DeviceAccessResult) objWake;
                }
            } else if (str.equals(WAKE)) {
                DeviceAccess deviceAccess3 = this.device;
                anonymousClass1.label = 2;
                objWake = deviceAccess3.wake(anonymousClass1);
                if (objWake == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deviceAccessResult = (DeviceAccessResult) objWake;
            }
            throw new McpTaskTools.ToolError("Unknown tool: " + str);
        }
        if (i == 1) {
            ResultKt.throwOnFailure(objWake);
            deviceAccessResult = (DeviceAccessResult) objWake;
        } else if (i == 2) {
            ResultKt.throwOnFailure(objWake);
            deviceAccessResult = (DeviceAccessResult) objWake;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWake);
            deviceAccessResult = (DeviceAccessResult) objWake;
        }
        return DeviceAccessJsonKt.toJson(deviceAccessResult);
    }
}
