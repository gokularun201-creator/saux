package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: TaskStages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00112\u0018\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00190\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0000¢\u0006\u0002\b\u001cJ \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0080@¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b#J\u0015\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020&H\u0000¢\u0006\u0002\b'J'\u0010(\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/J\u0010\u00100\u001a\u00020\u00042\u0006\u0010%\u001a\u00020&H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/wangzan101/mika/core/agent/TaskStages;", "", "changed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "value", "Lcom/wangzan101/mika/core/agent/TaskStage;", "current", "getCurrent", "()Lcom/wangzan101/mika/core/agent/TaskStage;", "plan", "", "Lcom/wangzan101/mika/core/agent/Stage;", "appNames", "", "", "Lcom/wangzan101/mika/core/agent/App;", "explicit", "", "attempted", "prepare", "words", "installed", "Lkotlin/Pair;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "prepare$core", "planIfNeeded", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "planIfNeeded$core", "(Ljava/lang/String;Lcom/wangzan101/mika/core/model/ChatModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hint", "hint$core", "reported", "number", "", "reported$core", "action", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "args", "Lkotlinx/serialization/json/JsonObject;", "result", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "action$core", "publish", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskStages {
    private Map<String, App> appNames;
    private boolean attempted;
    private final Function0<Unit> changed;
    private volatile TaskStage current;
    private boolean explicit;
    private List<Stage> plan;

    /* JADX WARN: Multi-variable type inference failed */
    public TaskStages() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public TaskStages(Function0<Unit> changed) {
        Intrinsics.checkNotNullParameter(changed, "changed");
        this.changed = changed;
        this.plan = CollectionsKt.emptyList();
        this.appNames = MapsKt.emptyMap();
    }

    public /* synthetic */ TaskStages(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.agent.TaskStages$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    public final TaskStage getCurrent() {
        return this.current;
    }

    public final void prepare$core(String words, List<Pair<String, String>> installed, List<KnowledgeEntry> knowledge) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(knowledge, "knowledge");
        this.attempted = false;
        Map<String, App> mapStageAppNames = TaskStagesKt.stageAppNames(installed, knowledge);
        this.appNames = mapStageAppNames;
        List<Stage> listOrderedApps = TaskStagesKt.orderedApps(words, mapStageAppNames);
        this.plan = listOrderedApps;
        boolean zIsEmpty = listOrderedApps.isEmpty();
        this.explicit = !zIsEmpty;
        if (!zIsEmpty) {
            publish(1);
        } else if (this.current != null) {
            this.current = null;
            this.changed.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object planIfNeeded$core(String str, ChatModel chatModel, Continuation<? super Unit> continuation) {
        TaskStages$planIfNeeded$1 taskStages$planIfNeeded$1;
        String str2;
        Object objM9749constructorimpl;
        String content;
        String string;
        String lowerCase;
        String content2;
        String string2;
        if (continuation instanceof TaskStages$planIfNeeded$1) {
            taskStages$planIfNeeded$1 = (TaskStages$planIfNeeded$1) continuation;
            if ((taskStages$planIfNeeded$1.label & Integer.MIN_VALUE) != 0) {
                taskStages$planIfNeeded$1.label -= Integer.MIN_VALUE;
            } else {
                taskStages$planIfNeeded$1 = new TaskStages$planIfNeeded$1(this, continuation);
            }
        } else {
            taskStages$planIfNeeded$1 = new TaskStages$planIfNeeded$1(this, continuation);
        }
        Object objWithTimeoutOrNull = taskStages$planIfNeeded$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = taskStages$planIfNeeded$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
                if (this.explicit || this.attempted || StringsKt.isBlank(str)) {
                    return Unit.INSTANCE;
                }
                this.attempted = true;
                TaskStages$planIfNeeded$raw$1 taskStages$planIfNeeded$raw$1 = new TaskStages$planIfNeeded$raw$1(str, chatModel, null);
                taskStages$planIfNeeded$1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(AndroidScreen.SPILL_WINDOW_MS, taskStages$planIfNeeded$raw$1, taskStages$planIfNeeded$1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithTimeoutOrNull);
            }
            str2 = (String) objWithTimeoutOrNull;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            str2 = null;
        }
        if (str2 == null) {
            return Unit.INSTANCE;
        }
        String string3 = StringsKt.trim((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.removePrefix(StringsKt.trim((CharSequence) str2).toString(), (CharSequence) "```json"), (CharSequence) "```"), (CharSequence) "```")).toString();
        if (string3.length() > 4096) {
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            TaskStages taskStages = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(string3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        JsonArray jsonArray = objM9749constructorimpl instanceof JsonArray ? (JsonArray) objM9749constructorimpl : null;
        if (jsonArray == null) {
            return Unit.INSTANCE;
        }
        int size = jsonArray.size();
        if (1 > size || size >= 10) {
            return Unit.INSTANCE;
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonElement jsonElement : jsonArray2) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject == null) {
                return Unit.INSTANCE;
            }
            Object obj = jsonObject.get((Object) TaskService.EXTRA_GOAL);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null && (content = jsonPrimitive.getContent()) != null && (string = StringsKt.trim((CharSequence) content).toString()) != null) {
                    int length = string.length();
                    if (1 > length || length >= 65) {
                        string = null;
                        break;
                    }
                    String str3 = string;
                    for (int i2 = 0; i2 < str3.length(); i2++) {
                        if (Character.isISOControl(str3.charAt(i2))) {
                            string = null;
                            break;
                        }
                    }
                    if (string != null) {
                        Object obj2 = jsonObject.get((Object) "label");
                        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                        String content3 = jsonPrimitive2 != null ? jsonPrimitive2.getContent() : null;
                        if (content3 == null) {
                            content3 = "";
                        }
                        Object obj3 = jsonObject.get((Object) KnowledgeIndex.APP);
                        JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                        if (jsonPrimitive3 == null) {
                            lowerCase = null;
                        } else {
                            if (!jsonPrimitive3.getIsString()) {
                                jsonPrimitive3 = null;
                            }
                            if (jsonPrimitive3 == null || (content2 = jsonPrimitive3.getContent()) == null || (string2 = StringsKt.trim((CharSequence) content2).toString()) == null) {
                                lowerCase = null;
                            } else {
                                lowerCase = string2.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            }
                        }
                        if (!TaskStagesKt.actionLabels.contains(content3)) {
                            content3 = null;
                        }
                        String str4 = content3 != null ? content3 : "";
                        App app = this.appNames.get(lowerCase);
                        arrayList.add(new Stage(str4, string, app != null ? app.getPkg() : null));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        this.plan = arrayList;
        publish(1);
        return Unit.INSTANCE;
    }

    public final String hint$core() {
        TaskStage taskStage = this.current;
        if (taskStage == null || this.explicit || this.plan.size() == 1 || taskStage.getNumber() == this.plan.size()) {
            return null;
        }
        int number = taskStage.getNumber();
        return Feedback.INSTANCE.format("stage_hint", TuplesKt.to("number", Integer.valueOf(taskStage.getNumber())), TuplesKt.to("current", JsonElementKt.JsonPrimitive(taskStage.getDetail())), TuplesKt.to(HelperHandoff.KEY_NEXT, Integer.valueOf(number + 1)), TuplesKt.to(TaskService.EXTRA_GOAL, JsonElementKt.JsonPrimitive(this.plan.get(number).getDetail())));
    }

    public final void reported$core(int number) {
        TaskStage taskStage;
        if (this.explicit || (taskStage = this.current) == null || number != taskStage.getNumber() + 1 || number > this.plan.size()) {
            return;
        }
        publish(number);
    }

    public final void action$core(Verb verb, JsonObject args, ToolExecution result) {
        String pkg;
        String pkg2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(result, "result");
        TaskStage taskStage = this.current;
        if (taskStage != null) {
            int number = taskStage.getNumber();
            Stage stage = (Stage) CollectionsKt.getOrNull(this.plan, number);
            if (stage == null || (pkg = stage.getPkg()) == null || (pkg2 = this.plan.get(number - 1).getPkg()) == null || Intrinsics.areEqual(pkg, pkg2) || !Intrinsics.areEqual(result.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
                return;
            }
            Place place = result.getPlace();
            String content = null;
            if (place != null) {
                if (place.getKind() != PlaceKind.App) {
                    place = null;
                }
                if (place != null) {
                    content = place.getName();
                }
            } else if (verb == Verb.LaunchApp) {
                Object obj = args.get(MainScreenWatch.KEY_PACKAGE);
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                }
            }
            if (content != null && Intrinsics.areEqual(content, pkg)) {
                publish(number + 1);
            }
        }
    }

    private final void publish(int number) {
        Stage stage = this.plan.get(number - 1);
        this.current = new TaskStage(number, this.plan.size(), stage.getLabel(), stage.getDetail());
        this.changed.invoke();
    }
}
