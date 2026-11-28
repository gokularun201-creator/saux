package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.ToolInfo;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SandboxTools$phoneHandler$1$1 implements PhoneCommandHandler {
    final /* synthetic */ String $callId;
    final /* synthetic */ SubActions $runner;
    final /* synthetic */ AtomicInteger $sequence;
    final /* synthetic */ ToolIndex $tools;

    SandboxTools$phoneHandler$1$1(ToolIndex toolIndex, SubActions subActions, String str, AtomicInteger atomicInteger) {
        this.$tools = toolIndex;
        this.$runner = subActions;
        this.$callId = str;
        this.$sequence = atomicInteger;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.cap.sandbox.PhoneCommandHandler
    public final Object call(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        SandboxTools$phoneHandler$1$1$call$1 sandboxTools$phoneHandler$1$1$call$1;
        String str2;
        ToolInfo toolInfo;
        if (continuation instanceof SandboxTools$phoneHandler$1$1$call$1) {
            sandboxTools$phoneHandler$1$1$call$1 = (SandboxTools$phoneHandler$1$1$call$1) continuation;
            if ((sandboxTools$phoneHandler$1$1$call$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$phoneHandler$1$1$call$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$phoneHandler$1$1$call$1 = new SandboxTools$phoneHandler$1$1$call$1(this, continuation);
            }
        } else {
            sandboxTools$phoneHandler$1$1$call$1 = new SandboxTools$phoneHandler$1$1$call$1(this, continuation);
        }
        Object objRun = sandboxTools$phoneHandler$1$1$call$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = sandboxTools$phoneHandler$1$1$call$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRun);
            switch (StringsKt.removePrefix(str, (CharSequence) "phone_")) {
                case "launch":
                    str2 = "phone_launch_app";
                    break;
                case "key":
                    str2 = "phone_press_key";
                    break;
                case "dump":
                    str2 = "phone_list_elements";
                    break;
                case "type":
                    str2 = "phone_type_text";
                    break;
                case "clear":
                    str2 = "phone_clear_text";
                    break;
                default:
                    str2 = "phone_" + StringsKt.removePrefix(str, (CharSequence) "phone_");
                    break;
            }
            String str3 = str2;
            ToolIndex toolIndex = this.$tools;
            if (toolIndex == null || (toolInfo = toolIndex.get(str3)) == null || !toolInfo.getSandboxCallable()) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "unknown_phone_command");
                return jsonObjectBuilder.build();
            }
            SubActions subActions = this.$runner;
            Part.ToolCall toolCall = new Part.ToolCall(this.$callId + ".phone" + this.$sequence.incrementAndGet(), str3, jsonObject.toString(), (String) null, 8, (DefaultConstructorMarker) null);
            sandboxTools$phoneHandler$1$1$call$1.label = 1;
            objRun = subActions.run(toolCall, sandboxTools$phoneHandler$1$1$call$1);
            if (objRun == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRun);
        }
        return ((ToolExecution) objRun).getContent();
    }
}
