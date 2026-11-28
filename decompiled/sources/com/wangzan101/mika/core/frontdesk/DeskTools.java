package com.wangzan101.mika.core.frontdesk;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DeskTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\rH\u0002J?\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0002\b\u001dH\u0002J\u001c\u0010\u001e\u001a\u00020\u001c*\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/frontdesk/DeskTools;", "", "<init>", "()V", "DISPATCH", "", "ADD", "ANSWER", "CANCEL", "ASK_OWNER", "WORDS_DESCRIPTION", "specs", "", "Lkotlinx/serialization/json/JsonObject;", "set", "Lcom/wangzan101/mika/core/frontdesk/DeskToolSet;", "dispatch", "add", TaskService.EXTRA_ANSWER, "cancel", "askOwner", "tool", "name", "description", "required", "properties", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "string", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskTools {
    public static final String ADD = "add_to_task";
    public static final String ANSWER = "answer_task";
    public static final String ASK_OWNER = "ask_owner";
    public static final String CANCEL = "cancel_task";
    public static final String DISPATCH = "dispatch_task";
    public static final DeskTools INSTANCE = new DeskTools();
    private static final String WORDS_DESCRIPTION = "用户说过的原话，逐字照抄，不要改写";

    /* JADX INFO: compiled from: DeskTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeskToolSet.values().length];
            try {
                iArr[DeskToolSet.User.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeskToolSet.Phone.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DeskTools() {
    }

    public final List<JsonObject> specs(DeskToolSet set) {
        Intrinsics.checkNotNullParameter(set, "set");
        int i = WhenMappings.$EnumSwitchMapping$0[set.ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf((Object[]) new JsonObject[]{dispatch(), add(), answer(), cancel()});
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf(askOwner());
    }

    private final JsonObject dispatch() {
        return tool(DISPATCH, "Start doing something for the user. Use it for anything that needs a tool: apps, accounts, actions on the phone, web search or looking something up. Never claim it is done until it reports finished.", CollectionsKt.listOf((Object[]) new String[]{"words", TerminalActivity.EXTRA_TITLE}), new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.dispatch$lambda$0((JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatch$lambda$0(JsonObjectBuilder tool) {
        Intrinsics.checkNotNullParameter(tool, "$this$tool");
        DeskTools deskTools = INSTANCE;
        deskTools.string(tool, "words", WORDS_DESCRIPTION);
        deskTools.string(tool, AppsAfterTask.KEY_NOTE, "Your own context for the task (what you understood, details agreed earlier). Kept apart from the user's words.");
        deskTools.string(tool, TerminalActivity.EXTRA_TITLE, "A short label for the task, a few words, in the user's language.");
        return Unit.INSTANCE;
    }

    private final JsonObject add() {
        return tool(ADD, "Pass something more the user said to a task that is still running (an extra requirement or a correction).", CollectionsKt.listOf((Object[]) new String[]{"task_id", "words"}), new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.add$lambda$1((JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit add$lambda$1(JsonObjectBuilder tool) {
        Intrinsics.checkNotNullParameter(tool, "$this$tool");
        DeskTools deskTools = INSTANCE;
        deskTools.string(tool, "task_id", "The task id returned when the task was started.");
        deskTools.string(tool, "words", WORDS_DESCRIPTION);
        return Unit.INSTANCE;
    }

    private final JsonObject answer() {
        return tool(ANSWER, "Answer the question a task is waiting on, with the user's reply.", CollectionsKt.listOf((Object[]) new String[]{"task_id", "words"}), new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.answer$lambda$2((JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit answer$lambda$2(JsonObjectBuilder tool) {
        Intrinsics.checkNotNullParameter(tool, "$this$tool");
        DeskTools deskTools = INSTANCE;
        deskTools.string(tool, "task_id", "The task id of the task that asked.");
        deskTools.string(tool, "words", WORDS_DESCRIPTION);
        return Unit.INSTANCE;
    }

    private final JsonObject cancel() {
        return tool(CANCEL, "Stop a task, only when the user asks to stop it in what they just said.", CollectionsKt.listOf((Object[]) new String[]{"task_id", "words"}), new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.cancel$lambda$3((JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancel$lambda$3(JsonObjectBuilder tool) {
        Intrinsics.checkNotNullParameter(tool, "$this$tool");
        DeskTools deskTools = INSTANCE;
        deskTools.string(tool, "task_id", "The task id of the task to stop.");
        deskTools.string(tool, "words", WORDS_DESCRIPTION);
        return Unit.INSTANCE;
    }

    private final JsonObject askOwner() {
        return tool(ASK_OWNER, "Ask the phone's owner a question when you are not sure what to say on their behalf; wait for the answer before committing to anything.", CollectionsKt.listOf("question"), new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.askOwner$lambda$4((JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askOwner$lambda$4(JsonObjectBuilder tool) {
        Intrinsics.checkNotNullParameter(tool, "$this$tool");
        INSTANCE.string(tool, "question", "The question for the owner, short and self-contained.");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tool$lambda$7$lambda$6(Function1 function1, List list, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "object");
        JsonElementBuildersKt.putJsonObject(putJsonObject, "properties", function1);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
        }
        putJsonObject.put("required", new JsonArray(arrayList));
        JsonElementBuildersKt.put(putJsonObject, "additionalProperties", (Boolean) false);
        return Unit.INSTANCE;
    }

    private final void string(JsonObjectBuilder jsonObjectBuilder, String str, final String str2) {
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, str, new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.string$lambda$8(str2, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit string$lambda$8(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "type", "string");
        JsonElementBuildersKt.put(putJsonObject, "description", str);
        return Unit.INSTANCE;
    }

    private final JsonObject tool(String name, String description, final List<String> required, final Function1<? super JsonObjectBuilder, Unit> properties) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function");
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", name);
        JsonElementBuildersKt.put(jsonObjectBuilder, "description", description);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "parameters", new Function1() { // from class: com.wangzan101.mika.core.frontdesk.DeskTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeskTools.tool$lambda$7$lambda$6(properties, required, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build();
    }
}
