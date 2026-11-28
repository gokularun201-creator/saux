package com.wangzan101.mika.core.cap.devicefiles;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DeviceFilesCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0002\u001a,\u0010\b\u001a\u00020\u00032\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0080@¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"DEVICE_FILES", "", "error", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "code", "message", "recoverable", "", "guardDeviceFiles", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hintJson", "Lkotlinx/serialization/json/JsonObject;", "h", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceDirectoryHint;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceFilesCapabilityKt {
    public static final String DEVICE_FILES = "device_files";

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.devicefiles.DeviceFilesCapabilityKt$guardDeviceFiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFilesCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.devicefiles.DeviceFilesCapabilityKt", f = "DeviceFilesCapability.kt", i = {}, l = {35}, m = "guardDeviceFiles", n = {}, s = {})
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
            return DeviceFilesCapabilityKt.guardDeviceFiles(null, this);
        }
    }

    static /* synthetic */ ToolExecution error$default(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return error(str, str2, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object guardDeviceFiles(Function1<? super Continuation<? super ToolExecution>, ? extends Object> function1, Continuation<? super ToolExecution> continuation) {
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                anonymousClass1.label = 1;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            return (ToolExecution) objInvoke;
        } catch (SandboxError e) {
            String code = e.getCode();
            String message = e.getMessage();
            if (message == null) {
                message = e.getCode();
            }
            return error(code, message, e.getRecoverable());
        } catch (IOException unused) {
            return error$default("device_file_io", "Could not access or copy the file.", false, 4, null);
        } catch (SecurityException unused2) {
            return error$default("device_access_denied", "Device file access was denied.", false, 4, null);
        }
    }

    private static final ToolExecution error(String str, String str2, boolean z) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", str2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boolean.valueOf(z));
        return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject hintJson(DeviceDirectoryHint deviceDirectoryHint) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "path", deviceDirectoryHint.getPath());
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", deviceDirectoryHint.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", deviceDirectoryHint.getDescription());
        JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_SOURCE, deviceDirectoryHint.getSource());
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, deviceDirectoryHint.getStatus());
        return jsonObjectBuilder.build();
    }
}
