package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.core.trigger.ConditionNotify;
import com.wangzan101.mika.core.trigger.EditedSchedule;
import com.wangzan101.mika.core.trigger.PlanValidationException;
import com.wangzan101.mika.core.trigger.ScheduleAdmin;
import com.wangzan101.mika.core.trigger.Scheduled;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.trigger.TriggerSource;
import com.wangzan101.mika.core.trigger.TriggersKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.task.TaskService;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ScheduleTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/general/ScheduleTask;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "approvalRisk", "Lcom/wangzan101/mika/core/action/Risk;", "getApprovalRisk", "()Lcom/wangzan101/mika/core/action/Risk;", "offScreen", "", "getOffScreen", "()Z", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "editedPlan", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "original", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduleTask implements AgentTool {
    public static final ScheduleTask INSTANCE = new ScheduleTask();
    private static final Verb verb = Verb.ScheduleTask;
    private static final Risk risk = Risk.External;
    private static final com.wangzan101.mika.core.action.Risk approvalRisk = new com.wangzan101.mika.core.action.Risk(ActionRisk.External, false, null, 6, null);
    private static final boolean offScreen = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("schedule_task", Prompts.INSTANCE.tool("schedule_task", new Pair[0]), MapsKt.mapOf(TuplesKt.to("op", ToolDefKt.str("create (default), list, edit, pause, resume, delete, run_now, or reschedule.", CollectionsKt.listOf((Object[]) new String[]{"create", "list", "edit", "pause", "resume", "delete", "run_now", "reschedule"}))), TuplesKt.to("triggerId", ToolDefKt.str$default("Plan ID returned by list or create; required for edit/pause/resume/delete/run_now/reschedule.", null, 2, null)), TuplesKt.to(TaskService.EXTRA_GOAL, ToolDefKt.str$default("What to do when the time arrives.", null, 2, null)), TuplesKt.to(MainScreenWatch.KEY_AT, ToolDefKt.str$default("Optional first time as ISO 8601 with timezone. Required on create unless repeatAt or repeatTimes is given.", null, 2, null)), TuplesKt.to("intervalMinutes", ToolDefKt.m7936int("Repeat interval in minutes. For edit only, 0 clears the interval and makes it a one-time plan.", 0, 525600)), TuplesKt.to("repeatAt", ToolDefKt.str$default("Daily local clock HH:mm, e.g. 09:00. Alternative to repeatTimes. For edit only, an empty string clears calendar repetition.", null, 2, null)), TuplesKt.to("repeatTimes", ToolDefKt.strArray("Daily local clocks HH:mm, e.g. [\"08:00\",\"20:00\"]. Alternative to repeatAt; duplicates are merged. For edit, [] clears calendar repetition.", CallPolicy.MAX_AUTO_ANSWER_PAUSE_MINUTES)), TuplesKt.to("repeatZone", ToolDefKt.str$default("IANA time zone for repeatAt/repeatTimes, e.g. Asia/Shanghai; defaults to this device's zone.", null, 2, null)), TuplesKt.to("weekdays", ToolDefKt.strArray("Optional days for repeatAt/repeatTimes: MON,TUE,WED,THU,FRI,SAT,SUN. Omit for every day.", 7)), TuplesKt.to("condition", ToolDefKt.str$default("Read only condition checked before the goal. For edit, an empty string removes it.", null, 2, null)), TuplesKt.to("notifyWhen", ToolDefKt.str("With condition: becomes_met (default) runs the goal only when the condition changes from not met to met; each_time_met runs it on every check that finds it met.", CollectionsKt.listOf((Object[]) new String[]{"becomes_met", "each_time_met"}))), TuplesKt.to("cooldownMinutes", ToolDefKt.m7936int("With condition: minimum minutes between goal runs. For edit, 0 clears the cooldown.", 0, 525600)), TuplesKt.to(NotificationCompat.CATEGORY_REMINDER, ToolDefKt.str$default("Fixed reminder text, delivered without a model. For edit, an empty string switches back to a normal task.", null, 2, null)), TuplesKt.to("whenIdle", ToolDefKt.bool("If true, run only while no foreground task is active; the watchdog retries while busy.")), TuplesKt.to(PocketGuardManager.ENABLED, ToolDefKt.bool("Whether this plan is enabled; omitted on edit preserves its paused/enabled state."))), CollectionsKt.emptyList());

    private ScheduleTask() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return AgentTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return AgentTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return AgentTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return AgentTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return AgentTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return AgentTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return approvalRisk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return offScreen;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return (ctx.getConfig().getScheduleTrigger() == null && ctx.getConfig().getScheduleAdmin() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$0(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "no_thread");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:143:0x051b A[Catch: all -> 0x056b, TryCatch #3 {all -> 0x056b, blocks: (B:141:0x0513, B:143:0x051b, B:147:0x052f, B:148:0x0536, B:149:0x053f, B:150:0x0540, B:152:0x054c, B:154:0x0553), top: B:217:0x0513 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x052a  */
    /* JADX WARN: Code duplicated, block: B:146:0x052d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x052f A[Catch: all -> 0x056b, TryCatch #3 {all -> 0x056b, blocks: (B:141:0x0513, B:143:0x051b, B:147:0x052f, B:148:0x0536, B:149:0x053f, B:150:0x0540, B:152:0x054c, B:154:0x0553), top: B:217:0x0513 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0536 A[Catch: all -> 0x056b, TryCatch #3 {all -> 0x056b, blocks: (B:141:0x0513, B:143:0x051b, B:147:0x052f, B:148:0x0536, B:149:0x053f, B:150:0x0540, B:152:0x054c, B:154:0x0553), top: B:217:0x0513 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0540 A[Catch: all -> 0x056b, TryCatch #3 {all -> 0x056b, blocks: (B:141:0x0513, B:143:0x051b, B:147:0x052f, B:148:0x0536, B:149:0x053f, B:150:0x0540, B:152:0x054c, B:154:0x0553), top: B:217:0x0513 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x054c A[Catch: all -> 0x056b, TryCatch #3 {all -> 0x056b, blocks: (B:141:0x0513, B:143:0x051b, B:147:0x052f, B:148:0x0536, B:149:0x053f, B:150:0x0540, B:152:0x054c, B:154:0x0553), top: B:217:0x0513 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0551  */
    /* JADX WARN: Code duplicated, block: B:166:0x057e  */
    /* JADX WARN: Code duplicated, block: B:173:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:174:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:181:0x0631  */
    /* JADX WARN: Code duplicated, block: B:182:0x0634  */
    /* JADX WARN: Code duplicated, block: B:184:0x063c  */
    /* JADX WARN: Code duplicated, block: B:188:0x0682  */
    /* JADX WARN: Code duplicated, block: B:189:0x068b  */
    /* JADX WARN: Code duplicated, block: B:191:0x068f  */
    /* JADX WARN: Code duplicated, block: B:192:0x0692  */
    /* JADX WARN: Code duplicated, block: B:198:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:200:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:201:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:204:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:206:0x070b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0738  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(final Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        Object objM9749constructorimpl;
        ArrayList arrayList;
        String str;
        Object objM9749constructorimpl2;
        final long jLongValue;
        String strStr$default;
        String strStr$default2;
        String strStr$default3;
        Integer numM7932int;
        Long lBoxLong;
        ConditionNotify conditionNotifyOfWire;
        String str2;
        String str3;
        List listEmptyList;
        final TriggerDefinition triggerDefinition;
        Function1<TriggerDefinition, Scheduled> scheduleTrigger;
        Long lBoxLong2;
        long jLongValue2;
        long jNextCalendarAt;
        boolean zRemove;
        Object objM9749constructorimpl3;
        final String conversationId = toolContext.getConfig().getConversationId();
        if (conversationId == null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$0((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        String strStr$default4 = Args.str$default(args, "op", 0, 0, 6, null);
        String str4 = strStr$default4 == null ? "create" : strStr$default4;
        if (!Intrinsics.areEqual(str4, "create")) {
            final ScheduleAdmin scheduleAdmin = toolContext.getConfig().getScheduleAdmin();
            if (scheduleAdmin == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$1((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            if (Intrinsics.areEqual(str4, "list")) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$17(scheduleAdmin, conversationId, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            final String strStr$default5 = Args.str$default(args, "triggerId", 0, 0, 6, null);
            if (strStr$default5 == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$18((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            if (Intrinsics.areEqual(str4, "edit")) {
                try {
                    EditedSchedule editedScheduleEdit = scheduleAdmin.edit(conversationId, strStr$default5, new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$19(args, (TriggerDefinition) obj);
                        }
                    });
                    if (editedScheduleEdit == null) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$21((JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    final TriggerDefinition plan = editedScheduleEdit.getPlan();
                    final Scheduled scheduled = editedScheduleEdit.getScheduled();
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$24(strStr$default5, plan, scheduled, (JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                } catch (PlanValidationException e) {
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$20(e, (JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
            }
            switch (str4.hashCode()) {
                case -1335458389:
                    if (str4.equals("delete")) {
                        zRemove = scheduleAdmin.remove(conversationId, strStr$default5);
                        final boolean z = zRemove;
                        final String str5 = str4;
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$30(z, str5, scheduleAdmin, conversationId, strStr$default5, (JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                case -934426579:
                    if (str4.equals("resume")) {
                        zRemove = scheduleAdmin.setEnabled(conversationId, strStr$default5, true);
                        final boolean z2 = zRemove;
                        final String str6 = str4;
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$30(z2, str6, scheduleAdmin, conversationId, strStr$default5, (JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                case 106440182:
                    if (str4.equals("pause")) {
                        zRemove = scheduleAdmin.setEnabled(conversationId, strStr$default5, false);
                        final boolean z3 = zRemove;
                        final String str7 = str4;
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$30(z3, str7, scheduleAdmin, conversationId, strStr$default5, (JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                case 505069002:
                    if (str4.equals("reschedule")) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ScheduleTask scheduleTask = this;
                            String strStr$default6 = Args.str$default(args, MainScreenWatch.KEY_AT, 0, 0, 6, null);
                            if (strStr$default6 == null) {
                                throw new IllegalStateException("missing time".toString());
                            }
                            objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxLong(Instant.parse(strStr$default6).toEpochMilli()));
                            Long l = (Long) (Result.m9755isFailureimpl(objM9749constructorimpl3) ? null : objM9749constructorimpl3);
                            if (l == null) {
                                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ScheduleTask.execute$lambda$26((JsonObjectBuilder) obj);
                                    }
                                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                            }
                            long jLongValue3 = l.longValue();
                            if (jLongValue3 <= System.currentTimeMillis()) {
                                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ScheduleTask.execute$lambda$27((JsonObjectBuilder) obj);
                                    }
                                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                            }
                            zRemove = scheduleAdmin.reschedule(conversationId, strStr$default5, jLongValue3);
                            final boolean z4 = zRemove;
                            final String str8 = str4;
                            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda15
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ScheduleTask.execute$lambda$30(z4, str8, scheduleAdmin, conversationId, strStr$default5, (JsonObjectBuilder) obj);
                                }
                            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                case 1550341922:
                    if (str4.equals("run_now")) {
                        zRemove = scheduleAdmin.runNow(conversationId, strStr$default5);
                        final boolean z5 = zRemove;
                        final String str9 = str4;
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$30(z5, str9, scheduleAdmin, conversationId, strStr$default5, (JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                default:
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$28((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
        }
        String strStr$default7 = Args.str$default(args, TaskService.EXTRA_GOAL, 0, 4000, 2, null);
        if (strStr$default7 == null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$31((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        String strStr$default8 = Args.str$default(args, MainScreenWatch.KEY_AT, 0, 0, 6, null);
        String strStr$default9 = Args.str$default(args, "repeatAt", 0, 0, 6, null);
        List<String> listStrList = args.strList("repeatTimes", 1, CallPolicy.MAX_AUTO_ANSWER_PAUSE_MINUTES, 8);
        if (strStr$default9 != null && listStrList != null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$32((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ScheduleTask scheduleTask2 = this;
            if (listStrList == null) {
                listStrList = strStr$default9 != null ? CollectionsKt.listOf(strStr$default9) : null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(listStrList != null ? TriggersKt.normalizedCalendarTimes(listStrList) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$36$lambda$35((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        List list = (List) objM9749constructorimpl;
        Integer numM7932int2 = args.m7932int("intervalMinutes", 1, 525600);
        Long lBoxLong3 = numM7932int2 != null ? Boxing.boxLong(((long) numM7932int2.intValue()) * ((long) 60000)) : null;
        if (list != null && lBoxLong3 != null) {
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$37((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        String strStr$default10 = Args.str$default(args, "repeatZone", 0, 0, 6, null);
        if (strStr$default10 == null) {
            strStr$default10 = ZoneId.systemDefault().getId();
        }
        String str10 = strStr$default10;
        List list2 = list;
        List listStrList$default = Args.strList$default(args, "weekdays", 1, 7, 0, 8, null);
        if (listStrList$default != null) {
            List<String> list3 = listStrList$default;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (String str11 : list3) {
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN"});
                String upperCase = str11.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                arrayList2.add(Boxing.boxInt(listListOf.indexOf(upperCase) + 1));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List listEmptyList2 = arrayList == null ? CollectionsKt.emptyList() : arrayList;
        List list4 = listEmptyList2;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            if (list2 == null) {
            }
            Result.Companion companion5 = Result.INSTANCE;
            ScheduleTask scheduleTask3 = this;
            if (strStr$default8 != null) {
                lBoxLong2 = Boxing.boxLong(Instant.parse(strStr$default8).toEpochMilli());
            } else {
                lBoxLong2 = null;
            }
            if (list2 == null) {
                ZoneId.of(str10);
                Intrinsics.checkNotNull(str10);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (lBoxLong2 != null) {
                    jLongValue2 = lBoxLong2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                str = str10;
                jNextCalendarAt = TriggersKt.nextCalendarAt((List<String>) list2, str, (List<Integer>) listEmptyList2, Math.max(jCurrentTimeMillis, jLongValue2 - 1));
            } else {
                if (lBoxLong2 != null) {
                    throw new IllegalStateException("missing time".toString());
                }
                jNextCalendarAt = lBoxLong2.longValue();
                str = str10;
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxLong(jNextCalendarAt));
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl2) == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$44$lambda$43((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            jLongValue = ((Number) objM9749constructorimpl2).longValue();
            strStr$default = Args.str$default(args, "condition", 0, 2000, 2, null);
            strStr$default2 = Args.str$default(args, NotificationCompat.CATEGORY_REMINDER, 0, 2000, 2, null);
            if (strStr$default2 == null) {
            }
            strStr$default3 = Args.str$default(args, "notifyWhen", 0, 0, 6, null);
            numM7932int = args.m7932int("cooldownMinutes", 1, 525600);
            if (numM7932int != null) {
                lBoxLong = Boxing.boxLong(((long) numM7932int.intValue()) * ((long) 60000));
            } else {
                lBoxLong = null;
            }
            return strStr$default3 != null ? new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$46((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null) : new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$46((JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            if (strStr$default3 == null) {
                conditionNotifyOfWire = ConditionNotify.BecomesMet;
            } else {
                conditionNotifyOfWire = ConditionNotify.INSTANCE.ofWire(strStr$default3);
                if (conditionNotifyOfWire == null) {
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$47((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
            }
            ConditionNotify conditionNotify = conditionNotifyOfWire;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            boolean zBool = args.bool("whenIdle", false);
            if (list2 != null) {
                str2 = (String) CollectionsKt.first(list2);
            } else {
                str2 = null;
            }
            if (list2 != null) {
                str3 = str;
            } else {
                str3 = null;
            }
            boolean zBool2 = args.bool(PocketGuardManager.ENABLED, true);
            if (list2 != null) {
                list2 = null;
            } else {
                list2 = null;
            }
            if (list2 == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list2;
            }
            triggerDefinition = new TriggerDefinition(string, conversationId, strStr$default7, jLongValue, lBoxLong3, strStr$default, zBool2, zBool, (Boolean) null, strStr$default2, str2, str3, listEmptyList2, conditionNotify, lBoxLong, (String) null, (String) null, (Long) null, (Long) null, listEmptyList, (TriggerSource) null, 1540352, (DefaultConstructorMarker) null);
            scheduleTrigger = toolContext.getConfig().getScheduleTrigger();
            if (scheduleTrigger == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$49((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            final Scheduled scheduledInvoke = scheduleTrigger.invoke(triggerDefinition);
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ScheduleTask.execute$lambda$50(triggerDefinition, jLongValue, scheduledInvoke, (JsonObjectBuilder) obj);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (((Number) it.next()).intValue() == 0) {
            }
        }
        if (list2 == null || listEmptyList2.isEmpty()) {
            try {
                Result.Companion companion6 = Result.INSTANCE;
                ScheduleTask scheduleTask4 = this;
                if (strStr$default8 != null) {
                    lBoxLong2 = Boxing.boxLong(Instant.parse(strStr$default8).toEpochMilli());
                } else {
                    lBoxLong2 = null;
                }
                if (list2 == null) {
                    ZoneId.of(str10);
                    Intrinsics.checkNotNull(str10);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (lBoxLong2 != null) {
                        jLongValue2 = lBoxLong2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    str = str10;
                    try {
                        jNextCalendarAt = TriggersKt.nextCalendarAt((List<String>) list2, str, (List<Integer>) listEmptyList2, Math.max(jCurrentTimeMillis2, jLongValue2 - 1));
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion7 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    if (lBoxLong2 != null) {
                        throw new IllegalStateException("missing time".toString());
                    }
                    jNextCalendarAt = lBoxLong2.longValue();
                    str = str10;
                }
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxLong(jNextCalendarAt));
            } catch (Throwable th4) {
                th = th4;
                str = str10;
            }
            if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl2) == null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$44$lambda$43((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            jLongValue = ((Number) objM9749constructorimpl2).longValue();
            strStr$default = Args.str$default(args, "condition", 0, 2000, 2, null);
            strStr$default2 = Args.str$default(args, NotificationCompat.CATEGORY_REMINDER, 0, 2000, 2, null);
            if (strStr$default2 == null && strStr$default != null) {
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$45((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            strStr$default3 = Args.str$default(args, "notifyWhen", 0, 0, 6, null);
            numM7932int = args.m7932int("cooldownMinutes", 1, 525600);
            if (numM7932int != null) {
                lBoxLong = Boxing.boxLong(((long) numM7932int.intValue()) * ((long) 60000));
            } else {
                lBoxLong = null;
            }
            if ((strStr$default3 != null && lBoxLong == null) || strStr$default != null) {
                if (strStr$default3 == null) {
                    conditionNotifyOfWire = ConditionNotify.BecomesMet;
                } else {
                    conditionNotifyOfWire = ConditionNotify.INSTANCE.ofWire(strStr$default3);
                    if (conditionNotifyOfWire == null) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ScheduleTask.execute$lambda$47((JsonObjectBuilder) obj);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                }
                ConditionNotify conditionNotify2 = conditionNotifyOfWire;
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                boolean zBool3 = args.bool("whenIdle", false);
                if (list2 != null) {
                    str2 = (String) CollectionsKt.first(list2);
                } else {
                    str2 = null;
                }
                if (list2 != null) {
                    str3 = str;
                } else {
                    str3 = null;
                }
                boolean zBool4 = args.bool(PocketGuardManager.ENABLED, true);
                if (list2 != null || list2.size() <= 1) {
                    list2 = null;
                }
                if (list2 == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list2;
                }
                triggerDefinition = new TriggerDefinition(string2, conversationId, strStr$default7, jLongValue, lBoxLong3, strStr$default, zBool4, zBool3, (Boolean) null, strStr$default2, str2, str3, listEmptyList2, conditionNotify2, lBoxLong, (String) null, (String) null, (Long) null, (Long) null, listEmptyList, (TriggerSource) null, 1540352, (DefaultConstructorMarker) null);
                scheduleTrigger = toolContext.getConfig().getScheduleTrigger();
                if (scheduleTrigger == null) {
                    return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduleTask.execute$lambda$49((JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                final Scheduled scheduledInvoke2 = scheduleTrigger.invoke(triggerDefinition);
                return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduleTask.execute$lambda$50(triggerDefinition, jLongValue, scheduledInvoke2, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
        }
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ScheduleTask$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScheduleTask.execute$lambda$40((JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "ok", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "unavailable");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$18(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "missing_trigger_id");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriggerDefinition execute$lambda$19(Args args, TriggerDefinition current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return INSTANCE.editedPlan(args, current);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$20(PlanValidationException planValidationException, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_plan");
        JsonElementBuildersKt.put(okObj, "detail", planValidationException.getReason().name());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$21(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "plan_not_found");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$24(String str, TriggerDefinition triggerDefinition, Scheduled scheduled, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) true);
        JsonElementBuildersKt.put(okObj, "triggerId", str);
        JsonElementBuildersKt.put(okObj, PocketGuardManager.ENABLED, Boolean.valueOf(triggerDefinition.getEnabled()));
        JsonElementBuildersKt.put(okObj, "nextAt", Instant.ofEpochMilli(triggerDefinition.getNextAtMs()).toString());
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        Iterator<T> it = TriggersKt.upcoming(triggerDefinition, System.currentTimeMillis(), 3).iterator();
        while (it.hasNext()) {
            jsonArrayBuilder.add(JsonElementKt.JsonPrimitive(Instant.ofEpochMilli(((Number) it.next()).longValue()).toString()));
        }
        Unit unit = Unit.INSTANCE;
        okObj.put("upcoming", jsonArrayBuilder.build());
        if (!scheduled.getOnTime()) {
            JsonElementBuildersKt.put(okObj, "exactAlarm", (Boolean) false);
            JsonElementBuildersKt.put(okObj, "userNotified", Boolean.valueOf(scheduled.getUserNotified()));
            JsonElementBuildersKt.put(okObj, "message", "Saved, but the phone has not granted alarms & reminders permission; this plan may run late or not start. Tell the user plainly.");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$26(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_time");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$27(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "time_not_future");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$28(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_op");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[EDGE_INSN: B:17:0x0049->B:18:0x004b BREAK  A[LOOP:0: B:12:0x0030->B:23:?]] */
    public static final Unit execute$lambda$30(boolean z, String str, ScheduleAdmin scheduleAdmin, String str2, String str3, JsonObjectBuilder okObj) {
        String str4;
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "changed", Boolean.valueOf(z));
        if (!z) {
            if (!Intrinsics.areEqual(str, "resume")) {
                str4 = "plan_not_found";
                break;
            }
            List<TriggerDefinition> list = scheduleAdmin.list(str2);
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str4 = "plan_not_found";
                        break;
                    }
                    if (Intrinsics.areEqual(((TriggerDefinition) it.next()).getId(), str3)) {
                        str4 = "already_ran";
                        break;
                    }
                }
            } else {
                str4 = "plan_not_found";
                break;
            }
            JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, str4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$31(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "missing_goal");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$32(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "repeat_clock_conflict");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$36$lambda$35(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_time");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$37(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "repeat_and_interval_conflict");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$40(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_weekdays");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$44$lambda$43(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_time");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$45(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "reminder_and_condition_conflict");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$46(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "condition_option_without_condition");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$47(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "invalid_notify_when");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$49(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) false);
        JsonElementBuildersKt.put(okObj, HelperHandoff.KEY_REASON, "unavailable");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$50(TriggerDefinition triggerDefinition, long j, Scheduled scheduled, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "scheduled", (Boolean) true);
        JsonElementBuildersKt.put(okObj, "triggerId", triggerDefinition.getId());
        JsonElementBuildersKt.put(okObj, "atMs", Long.valueOf(j));
        if (!scheduled.getOnTime()) {
            JsonElementBuildersKt.put(okObj, "exactAlarm", (Boolean) false);
            JsonElementBuildersKt.put(okObj, "userNotified", Boolean.valueOf(scheduled.getUserNotified()));
            JsonElementBuildersKt.put(okObj, "message", "Saved, but the phone has not granted Mika the alarms & reminders permission, so this task may run late or not start at all. " + (scheduled.getUserNotified() ? "Mika has just shown the user a notification that opens the setting. " : "The user has not been shown a prompt for it this time. ") + "Tell the user plainly that scheduled tasks need this permission and that it can be turned on from Mika's scheduled tasks page.");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x020c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0214 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0217  */
    /* JADX WARN: Code duplicated, block: B:110:0x0221  */
    /* JADX WARN: Code duplicated, block: B:113:0x0237  */
    /* JADX WARN: Code duplicated, block: B:115:0x0245 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0247  */
    /* JADX WARN: Code duplicated, block: B:117:0x024c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0266  */
    /* JADX WARN: Code duplicated, block: B:127:0x0281  */
    /* JADX WARN: Code duplicated, block: B:128:0x0284  */
    /* JADX WARN: Code duplicated, block: B:130:0x0288  */
    /* JADX WARN: Code duplicated, block: B:131:0x028b  */
    /* JADX WARN: Code duplicated, block: B:133:0x028f  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:145:0x0302 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0304  */
    /* JADX WARN: Code duplicated, block: B:147:0x0307  */
    /* JADX WARN: Code duplicated, block: B:150:0x031f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0328  */
    /* JADX WARN: Code duplicated, block: B:153:0x032b  */
    /* JADX WARN: Code duplicated, block: B:155:0x032e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0330  */
    /* JADX WARN: Code duplicated, block: B:158:0x0333  */
    /* JADX WARN: Code duplicated, block: B:162:0x033d  */
    /* JADX WARN: Code duplicated, block: B:163:0x033f  */
    /* JADX WARN: Code duplicated, block: B:165:0x0345  */
    /* JADX WARN: Code duplicated, block: B:166:0x0354  */
    /* JADX WARN: Code duplicated, block: B:169:0x0359  */
    /* JADX WARN: Code duplicated, block: B:170:0x035c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0378  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:187:0x0430  */
    /* JADX WARN: Code duplicated, block: B:190:0x043b  */
    /* JADX WARN: Code duplicated, block: B:193:0x0445  */
    /* JADX WARN: Code duplicated, block: B:195:0x0455  */
    /* JADX WARN: Code duplicated, block: B:198:0x0464  */
    /* JADX WARN: Code duplicated, block: B:203:0x046c  */
    /* JADX WARN: Code duplicated, block: B:209:0x0467 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[LOOP:1: B:191:0x043f->B:212:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:? A[LOOP:2: B:88:0x01be->B:215:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:76:0x0142  */
    /* JADX WARN: Code duplicated, block: B:79:0x015b A[LOOP:0: B:77:0x0155->B:79:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d7  */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x024d, code lost:
    
        if (r1 <= 0) goto L122;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.wangzan101.mika.core.trigger.TriggerDefinition editedPlan(com.wangzan101.mika.core.tool.Args r67, com.wangzan101.mika.core.trigger.TriggerDefinition r68) throws com.wangzan101.mika.core.tool.ArgError {
        /*
            Method dump skipped, instruction units count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.general.ScheduleTask.editedPlan(com.wangzan101.mika.core.tool.Args, com.wangzan101.mika.core.trigger.TriggerDefinition):com.wangzan101.mika.core.trigger.TriggerDefinition");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$17(ScheduleAdmin scheduleAdmin, String str, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (TriggerDefinition triggerDefinition : scheduleAdmin.list(str)) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "id", triggerDefinition.getId());
            JsonElementBuildersKt.put(jsonObjectBuilder, "threadId", triggerDefinition.getThreadId());
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, triggerDefinition.getGoal());
            JsonElementBuildersKt.put(jsonObjectBuilder, PocketGuardManager.ENABLED, Boolean.valueOf(triggerDefinition.getEnabled()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "nextAtMs", Long.valueOf(triggerDefinition.getNextAtMs()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "nextAt", Instant.ofEpochMilli(triggerDefinition.getNextAtMs()).toString());
            String reminderText = triggerDefinition.getReminderText();
            if (reminderText != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_REMINDER, reminderText);
            }
            Long intervalMs = triggerDefinition.getIntervalMs();
            if (intervalMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "intervalMinutes", Long.valueOf(intervalMs.longValue() / ((long) 60000)));
            }
            if (triggerDefinition.getCalendarTimes().isEmpty()) {
                String calendarTime = triggerDefinition.getCalendarTime();
                if (calendarTime != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "repeatAt", calendarTime);
                }
            } else {
                JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
                Iterator<T> it = triggerDefinition.calendarClocks().iterator();
                while (it.hasNext()) {
                    jsonArrayBuilder2.add(JsonElementKt.JsonPrimitive((String) it.next()));
                }
                Unit unit = Unit.INSTANCE;
                jsonObjectBuilder.put("repeatTimes", jsonArrayBuilder2.build());
            }
            String calendarZone = triggerDefinition.getCalendarZone();
            if (calendarZone != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "repeatZone", calendarZone);
            }
            JsonArrayBuilder jsonArrayBuilder3 = new JsonArrayBuilder();
            Iterator<T> it2 = triggerDefinition.getCalendarDays().iterator();
            while (it2.hasNext()) {
                jsonArrayBuilder3.add(JsonElementKt.JsonPrimitive(StringsKt.take(DayOfWeek.of(((Number) it2.next()).intValue()).name(), 3)));
            }
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder.put("weekdays", jsonArrayBuilder3.build());
            JsonElementBuildersKt.put(jsonObjectBuilder, "whenIdle", Boolean.valueOf(triggerDefinition.getIdleOnly()));
            String conditionGoal = triggerDefinition.getConditionGoal();
            if (conditionGoal != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "condition", conditionGoal);
                JsonElementBuildersKt.put(jsonObjectBuilder, "notifyWhen", triggerDefinition.getNotifyWhen().getWire());
            }
            Long cooldownMs = triggerDefinition.getCooldownMs();
            if (cooldownMs != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "cooldownMinutes", Long.valueOf(cooldownMs.longValue() / ((long) 60000)));
            }
            String lastValue = triggerDefinition.getLastValue();
            if (lastValue != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "lastValue", Untrusted.INSTANCE.wrap(lastValue));
            }
            String baselineValue = triggerDefinition.getBaselineValue();
            if (baselineValue != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "baselineValue", Untrusted.INSTANCE.wrap(baselineValue));
            }
            jsonArrayBuilder.add(jsonObjectBuilder.build());
        }
        Unit unit3 = Unit.INSTANCE;
        okObj.put("plans", jsonArrayBuilder.build());
        return Unit.INSTANCE;
    }
}
