package com.wangzan101.mika.task;

import android.app.Application;
import android.os.Build;
import android.util.Log;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.core.action.OutwardPacing;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.agent.ModelRouter;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.agent.TaskStages;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.replay.RouteMatcher;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.run.ChannelInteraction;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.knowledge.FileScreenMapStore;
import com.wangzan101.mika.plugin.PluginPromptHook;
import com.wangzan101.mika.proactive.ProactiveRuntime;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.MemorySwitches;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RunApproval;
import com.wangzan101.mika.takeover.Takeover;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aj\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0080@¢\u0006\u0002\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u001a*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0080@¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"assembleAgent", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "Lcom/wangzan101/mika/task/TaskRun;", "a", "Lcom/wangzan101/mika/task/RunAssembly;", "m", "Lcom/wangzan101/mika/task/RunModels;", "ph", "Lcom/wangzan101/mika/task/RunPhone;", "taskGate", "Lcom/wangzan101/mika/task/TaskGate;", "mem", "Lcom/wangzan101/mika/task/RunMemory;", "rec", "Lcom/wangzan101/mika/task/RunRecord;", "pr", "Lcom/wangzan101/mika/task/RunPrompt;", "web", "Lcom/wangzan101/mika/cap/web/LazyWebPort;", "t", "Lcom/wangzan101/mika/task/RunTools;", "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/task/RunModels;Lcom/wangzan101/mika/task/RunPhone;Lcom/wangzan101/mika/task/TaskGate;Lcom/wangzan101/mika/task/RunMemory;Lcom/wangzan101/mika/task/RunRecord;Lcom/wangzan101/mika/task/RunPrompt;Lcom/wangzan101/mika/cap/web/LazyWebPort;Lcom/wangzan101/mika/task/RunTools;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assembleTakeover", "", "agent", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/task/RunTools;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunAgentStageKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt", f = "RunAgentStage.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {77}, m = "assembleAgent", n = {"$this$assembleAgent", "taskGate", "web", "priorTurns", "runStore$delegate", "dispatcher$delegate", "mcpEvents$delegate", "liveFeed$delegate", ProviderStore.USE_MODEL, ModelCaller.ROLE_LIGHT, "decision", "routedLight", "lightFallbacks", "knowledge", "phoneScreen", "apps", "speed", "switches", "memory", "profileSnapshot", "utterances", "catalog", "sink", "trace", "userScreens", "basePrompt", "personaLabel", "runSpec", "runApproval", "promptHook", "tools"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26", "L$27", "L$28", "L$29", "L$30"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$21;
        Object L$22;
        Object L$23;
        Object L$24;
        Object L$25;
        Object L$26;
        Object L$27;
        Object L$28;
        Object L$29;
        Object L$3;
        Object L$30;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunAgentStageKt.assembleAgent(null, null, null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0418 A[PHI: r5
  0x0418: PHI (r5v24 java.lang.Integer) = (r5v10 java.lang.Integer), (r5v11 java.lang.Integer) binds: [B:101:0x0416, B:105:0x0423] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x041f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0440  */
    /* JADX WARN: Code duplicated, block: B:111:0x0448  */
    /* JADX WARN: Code duplicated, block: B:114:0x0456 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x0458  */
    /* JADX WARN: Code duplicated, block: B:116:0x045b  */
    /* JADX WARN: Code duplicated, block: B:117:0x045e  */
    /* JADX WARN: Code duplicated, block: B:120:0x046c  */
    /* JADX WARN: Code duplicated, block: B:121:0x046f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0477  */
    /* JADX WARN: Code duplicated, block: B:126:0x047b  */
    /* JADX WARN: Code duplicated, block: B:127:0x047d  */
    /* JADX WARN: Code duplicated, block: B:129:0x049c  */
    /* JADX WARN: Code duplicated, block: B:132:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x055b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:98:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:99:0x03d8  */
    public static final Object assembleAgent(TaskRun taskRun, RunAssembly runAssembly, RunModels runModels, RunPhone runPhone, TaskGate taskGate, RunMemory runMemory, RunRecord runRecord, RunPrompt runPrompt, LazyWebPort lazyWebPort, RunTools runTools, List<Turn> list, Continuation<? super AgentLoop> continuation) {
        AnonymousClass1 anonymousClass1;
        ChatModel model;
        ChatModel light;
        DecisionModel decision;
        ChatModel routedLight;
        List<ChatModel> lightFallbacks;
        KnowledgeStore knowledge;
        LazyPhoneScreen phoneScreen;
        List<Pair<String, String>> apps;
        SpeedFlags speed;
        MemorySwitches switches;
        String personaLabel;
        RunApproval runApproval;
        PluginPromptHook promptHook;
        TaskRun taskRun2;
        RunAssembly runAssembly2;
        RunAssembly runAssembly3;
        List<ProfileEntry> list2;
        UserUtterances userUtterances;
        GuideCatalog guideCatalog;
        RunTrace runTrace;
        ToolDispatcher toolDispatcher;
        List<Turn> list3;
        ChatModel chatModel;
        KnowledgeStore knowledgeStore;
        SpeedFlags speedFlags;
        MemorySwitches memorySwitches;
        final RunSink runSink;
        UserScreenSource userScreenSource;
        String str;
        String str2;
        PluginPromptHook pluginPromptHook;
        String str3;
        RunAssembly runAssembly4;
        RunAssembly runAssembly5;
        TaskGate taskGate2;
        ChatModel chatModel2;
        MemoryStore memoryStore;
        RunSpec runSpec;
        LazyWebPort lazyWebPort2;
        List<Turn> list4;
        RunAssembly runAssembly6;
        List<ProfileEntry> list5;
        TaskGate taskGate3;
        GuideCatalog guideCatalog2;
        RunTrace runTrace2;
        RunSpec runSpec2;
        Exception exc;
        MemoryStore memoryStore2;
        RunSink runSink2;
        UserScreenSource userScreenSource2;
        String str4;
        RunApproval runApproval2;
        RunAssembly runAssembly7;
        LazyWebPort lazyWebPort3;
        ToolDispatcher toolDispatcher2;
        String str5;
        List<Turn> list6;
        ToolDispatcher toolDispatcher3;
        String str6;
        RunSpec runSpec3;
        SpeedFlags speedFlags2;
        List<Pair<String, String>> list7;
        LazyPhoneScreen lazyPhoneScreen;
        KnowledgeStore knowledgeStore2;
        List<ChatModel> list8;
        ChatModel chatModel3;
        DecisionModel decisionModel;
        ChatModel chatModel4;
        ChatModel chatModel5;
        ToolDispatcher toolDispatcher4;
        RunAssembly runAssembly8;
        ProviderStore providerStore;
        Pair<List<ChatModel>, List<String>> pairM8364mainFallbackChaingxaFmzQ;
        Integer maxSteps;
        int iIntValue;
        ModelRouter modelRouter;
        ChatModel chatModel6;
        DecisionModel decisionModel2;
        RouteMatcher routeMatcher;
        TaskStages taskStages;
        AgentLoop agentLoop;
        String mcpExternalId;
        ChatModel chatModel7;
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
        Object objObservedForTasks = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objObservedForTasks);
                model = runModels.getModel();
                light = runModels.getLight();
                decision = runModels.getDecision();
                routedLight = runModels.getRoutedLight();
                lightFallbacks = runModels.getLightFallbacks();
                knowledge = runModels.getKnowledge();
                phoneScreen = runPhone.getPhoneScreen();
                apps = runMemory.getApps();
                speed = runMemory.getSpeed();
                switches = runMemory.getSwitches();
                MemoryStore memory = runMemory.getMemory();
                List<ProfileEntry> profileSnapshot = runMemory.getProfileSnapshot();
                UserUtterances utterances = runMemory.getUtterances();
                GuideCatalog catalog = runMemory.getCatalog();
                RunSink sink = runRecord.getSink();
                RunTrace trace = runRecord.getTrace();
                UserScreenSource userScreens = runPrompt.getUserScreens();
                String basePrompt = runPrompt.getBasePrompt();
                personaLabel = runPrompt.getPersonaLabel();
                RunSpec runSpec4 = runPrompt.getRunSpec();
                runApproval = runTools.getRunApproval();
                promptHook = runTools.getPromptHook();
                ToolDispatcher tools = runTools.getTools();
                if (taskRun.getProvenance().getOrigin() == RunOrigin.Ui && !taskRun.getConditionCheck$app_release() && FeatureFlags.INSTANCE.get(taskRun.getService()).proactive()) {
                    try {
                        Application application = taskRun.getService().getApplication();
                        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                        ProactiveRuntime proactive = ((MikaApp) application).getProactive();
                        anonymousClass1.L$0 = taskRun;
                        anonymousClass1.L$1 = taskGate;
                        anonymousClass1.L$2 = lazyWebPort;
                        list4 = list;
                        try {
                            anonymousClass1.L$3 = list4;
                            anonymousClass1.L$4 = runAssembly;
                            anonymousClass1.L$5 = runAssembly;
                            anonymousClass1.L$6 = runAssembly;
                            anonymousClass1.L$7 = runAssembly;
                            anonymousClass1.L$8 = model;
                            anonymousClass1.L$9 = light;
                            anonymousClass1.L$10 = decision;
                            anonymousClass1.L$11 = routedLight;
                            anonymousClass1.L$12 = lightFallbacks;
                            anonymousClass1.L$13 = knowledge;
                            anonymousClass1.L$14 = phoneScreen;
                            anonymousClass1.L$15 = apps;
                            anonymousClass1.L$16 = speed;
                            anonymousClass1.L$17 = switches;
                            anonymousClass1.L$18 = memory;
                            try {
                                anonymousClass1.L$19 = profileSnapshot;
                                profileSnapshot = profileSnapshot;
                                try {
                                    anonymousClass1.L$20 = utterances;
                                    utterances = utterances;
                                    try {
                                        anonymousClass1.L$21 = catalog;
                                        catalog = catalog;
                                        try {
                                            anonymousClass1.L$22 = sink;
                                            sink = sink;
                                            try {
                                                anonymousClass1.L$23 = trace;
                                                trace = trace;
                                                try {
                                                    anonymousClass1.L$24 = userScreens;
                                                    userScreens = userScreens;
                                                    try {
                                                        anonymousClass1.L$25 = basePrompt;
                                                        basePrompt = basePrompt;
                                                        try {
                                                            anonymousClass1.L$26 = personaLabel;
                                                            personaLabel = personaLabel;
                                                            try {
                                                                anonymousClass1.L$27 = runSpec4;
                                                                runSpec4 = runSpec4;
                                                                try {
                                                                    anonymousClass1.L$28 = runApproval;
                                                                    runApproval = runApproval;
                                                                    try {
                                                                        anonymousClass1.L$29 = promptHook;
                                                                        promptHook = promptHook;
                                                                        try {
                                                                            anonymousClass1.L$30 = tools;
                                                                            tools = tools;
                                                                            anonymousClass1.label = 1;
                                                                            objObservedForTasks = proactive.observedForTasks(anonymousClass1);
                                                                            if (objObservedForTasks == coroutine_suspended) {
                                                                                return coroutine_suspended;
                                                                            }
                                                                            taskRun2 = taskRun;
                                                                            runAssembly6 = runAssembly;
                                                                            list5 = profileSnapshot;
                                                                            userUtterances = utterances;
                                                                            taskGate3 = taskGate;
                                                                            guideCatalog2 = catalog;
                                                                            runTrace2 = trace;
                                                                            runSpec2 = runSpec4;
                                                                            memoryStore2 = memory;
                                                                            runSink2 = sink;
                                                                            userScreenSource2 = userScreens;
                                                                            str4 = basePrompt;
                                                                            str5 = personaLabel;
                                                                            runApproval2 = runApproval;
                                                                            runAssembly7 = runAssembly6;
                                                                            runAssembly4 = runAssembly7;
                                                                            runAssembly5 = runAssembly4;
                                                                            lazyWebPort3 = lazyWebPort;
                                                                            list6 = list4;
                                                                            toolDispatcher3 = tools;
                                                                            str6 = (String) objObservedForTasks;
                                                                            ChatModel chatModel8 = model;
                                                                            toolDispatcher4 = toolDispatcher3;
                                                                            runSpec3 = runSpec2;
                                                                            memorySwitches = switches;
                                                                            speedFlags2 = speed;
                                                                            list7 = apps;
                                                                            lazyPhoneScreen = phoneScreen;
                                                                            knowledgeStore2 = knowledge;
                                                                            list8 = lightFallbacks;
                                                                            chatModel3 = routedLight;
                                                                            decisionModel = decision;
                                                                            chatModel4 = light;
                                                                            chatModel5 = chatModel8;
                                                                            str3 = str6;
                                                                            speedFlags = speedFlags2;
                                                                            runAssembly2 = runAssembly6;
                                                                            str2 = str5;
                                                                            str = str4;
                                                                            userScreenSource = userScreenSource2;
                                                                            runTrace = runTrace2;
                                                                            guideCatalog = guideCatalog2;
                                                                            list2 = list5;
                                                                            knowledgeStore = knowledgeStore2;
                                                                            phoneScreen = lazyPhoneScreen;
                                                                            apps = list7;
                                                                            list3 = list6;
                                                                            runSink = runSink2;
                                                                            chatModel = chatModel4;
                                                                            decision = decisionModel;
                                                                            routedLight = chatModel3;
                                                                            lightFallbacks = list8;
                                                                            chatModel2 = chatModel5;
                                                                            pluginPromptHook = promptHook;
                                                                            memoryStore = memoryStore2;
                                                                            toolDispatcher = toolDispatcher4;
                                                                            lazyWebPort2 = lazyWebPort3;
                                                                            runApproval = runApproval2;
                                                                            runSpec = runSpec3;
                                                                            taskGate2 = taskGate3;
                                                                            runAssembly3 = runAssembly7;
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                            tools = tools;
                                                                            taskRun2 = taskRun;
                                                                            runAssembly6 = runAssembly;
                                                                            list5 = profileSnapshot;
                                                                            userUtterances = utterances;
                                                                            taskGate3 = taskGate;
                                                                            guideCatalog2 = catalog;
                                                                            runTrace2 = trace;
                                                                            runSpec2 = runSpec4;
                                                                            exc = e;
                                                                            memoryStore2 = memory;
                                                                            runSink2 = sink;
                                                                            userScreenSource2 = userScreens;
                                                                            str4 = basePrompt;
                                                                            runApproval2 = runApproval;
                                                                            runAssembly7 = runAssembly6;
                                                                            runAssembly4 = runAssembly7;
                                                                            runAssembly5 = runAssembly4;
                                                                            lazyWebPort3 = lazyWebPort;
                                                                            toolDispatcher2 = tools;
                                                                            ToolDispatcher toolDispatcher5 = toolDispatcher2;
                                                                            Log.w("MikaTask", "could not read what was gathered from notifications: " + exc.getClass().getSimpleName());
                                                                            taskGate3 = taskGate3;
                                                                            taskRun2 = taskRun2;
                                                                            str5 = personaLabel;
                                                                            str6 = null;
                                                                            list6 = list4;
                                                                            runSpec3 = runSpec2;
                                                                            memorySwitches = switches;
                                                                            speedFlags2 = speed;
                                                                            list7 = apps;
                                                                            lazyPhoneScreen = phoneScreen;
                                                                            knowledgeStore2 = knowledge;
                                                                            list8 = lightFallbacks;
                                                                            chatModel3 = routedLight;
                                                                            decisionModel = decision;
                                                                            chatModel4 = light;
                                                                            chatModel5 = model;
                                                                            toolDispatcher4 = toolDispatcher5;
                                                                            str3 = str6;
                                                                            speedFlags = speedFlags2;
                                                                            runAssembly2 = runAssembly6;
                                                                            str2 = str5;
                                                                            str = str4;
                                                                            userScreenSource = userScreenSource2;
                                                                            runTrace = runTrace2;
                                                                            guideCatalog = guideCatalog2;
                                                                            list2 = list5;
                                                                            knowledgeStore = knowledgeStore2;
                                                                            phoneScreen = lazyPhoneScreen;
                                                                            apps = list7;
                                                                            list3 = list6;
                                                                            runSink = runSink2;
                                                                            chatModel = chatModel4;
                                                                            decision = decisionModel;
                                                                            routedLight = chatModel3;
                                                                            lightFallbacks = list8;
                                                                            chatModel2 = chatModel5;
                                                                            pluginPromptHook = promptHook;
                                                                            memoryStore = memoryStore2;
                                                                            toolDispatcher = toolDispatcher4;
                                                                            lazyWebPort2 = lazyWebPort3;
                                                                            runApproval = runApproval2;
                                                                            runSpec = runSpec3;
                                                                            taskGate2 = taskGate3;
                                                                            runAssembly3 = runAssembly7;
                                                                            runAssembly8 = runAssembly3;
                                                                            providerStore = ProviderStore.INSTANCE.get(taskRun2.getService());
                                                                            if (taskRun2.getEnv().getModelFactory() == TaskEnvironment.INSTANCE.getDefaultModelFactory()) {
                                                                                pairM8364mainFallbackChaingxaFmzQ = ProviderModelFactoryKt.m8364mainFallbackChaingxaFmzQ(providerStore, taskRun2.getSession());
                                                                            } else {
                                                                                pairM8364mainFallbackChaingxaFmzQ = TuplesKt.to(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                                                                            }
                                                                            List<ChatModel> listComponent1 = pairM8364mainFallbackChaingxaFmzQ.component1();
                                                                            List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(ProviderModelFactoryKt.mainProviderId(providerStore)), (Iterable) pairM8364mainFallbackChaingxaFmzQ.component2());
                                                                            FileScreenMapStore fileScreenMapStoreScreenMaps = taskRun2.getMemoryRuntime().screenMaps();
                                                                            maxSteps = taskRun2.getEnv().getEvalHooks().getMaxSteps();
                                                                            if (maxSteps != null) {
                                                                                iIntValue = maxSteps.intValue();
                                                                            } else {
                                                                                iIntValue = Integer.MAX_VALUE;
                                                                            }
                                                                            int i2 = iIntValue;
                                                                            ConfirmationGate confirmationGateGate = runApproval.gate();
                                                                            boolean startedAutonomous = runApproval.getStartedAutonomous();
                                                                            String brief = taskRun2.getBrief();
                                                                            String packageName = taskRun2.getService().getPackageName();
                                                                            if (routedLight != null) {
                                                                                modelRouter = new ModelRouter(chatModel2, routedLight, lightFallbacks);
                                                                            } else {
                                                                                modelRouter = null;
                                                                            }
                                                                            if (taskRun2.getProvenance().getOrigin() != RunOrigin.Ui) {
                                                                                chatModel6 = null;
                                                                            } else if (chatModel == null) {
                                                                                chatModel6 = chatModel2;
                                                                            } else {
                                                                                chatModel6 = chatModel;
                                                                            }
                                                                            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
                                                                                decisionModel2 = decision;
                                                                            } else {
                                                                                decisionModel2 = null;
                                                                            }
                                                                            if (speedFlags.getReplay()) {
                                                                                if (chatModel == null) {
                                                                                    chatModel7 = chatModel2;
                                                                                } else {
                                                                                    chatModel7 = chatModel;
                                                                                }
                                                                                routeMatcher = new RouteMatcher(chatModel7, taskRun2.getRouteStore(), knowledgeStore, decision, new Function1() { // from class: com.wangzan101.mika.task.RunAgentStageKt$$ExternalSyntheticLambda1
                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                    public final Object invoke(Object obj) {
                                                                                        return RunAgentStageKt.assembleAgent$lambda$9(runSink, (String) obj);
                                                                                    }
                                                                                });
                                                                            } else {
                                                                                routeMatcher = null;
                                                                            }
                                                                            ChannelInteraction channelInteractionInteraction$app_release = taskRun2.getService().interaction$app_release(taskRun2.getConversationId(), taskRun2.getChannelPeer());
                                                                            TaskStages chipStages = taskRun2.getChipStages();
                                                                            if (Build.VERSION.SDK_INT >= 36) {
                                                                                taskStages = null;
                                                                            } else {
                                                                                taskStages = null;
                                                                            }
                                                                            agentLoop = new AgentLoop(chatModel2, toolDispatcher, str, i2, new RunAgentStageKt$assembleAgent$agent$4(phoneScreen, taskRun2, taskGate2, runAssembly4, null), knowledgeStore, fileScreenMapStoreScreenMaps, runSink, new RunAgentStageKt$assembleAgent$agent$5(apps, null), null, confirmationGateGate, runApproval, Boxing.boxLong(900000L), packageName, 900000L, new RunAgentStageKt$assembleAgent$agent$6(taskRun2, apps, lazyWebPort2, null), speedFlags, null, modelRouter, chatModel6, decisionModel2, routeMatcher, guideCatalog, false, memoryStore, null, null, null, channelInteractionInteraction$app_release, list2, startedAutonomous, str3, brief, true, userScreenSource, false, OutwardPacing.Companion.human$default(OutwardPacing.INSTANCE, null, null, 3, null), listComponent1, listPlus, runTrace, new RunAgentStageKt$assembleAgent$agent$7(pluginPromptHook, null), str2, taskStages, 243401216, 0, null);
                                                                            taskRun2.setLoop$app_release(agentLoop);
                                                                            runAssembly2.setLiveFeed(agentLoop.getEvents().subscribe(taskRun2.getLiveEvents()));
                                                                            mcpExternalId = taskRun2.getMcpExternalId();
                                                                            if (mcpExternalId != null) {
                                                                                Application application2 = taskRun2.getService().getApplication();
                                                                                Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                                                                runAssembly8.setMcpEvents(((MikaApp) application2).getRemoteTasks().attach(mcpExternalId, agentLoop.getEvents()));
                                                                                Unit unit = Unit.INSTANCE;
                                                                            }
                                                                            taskRun2.setKit$app_release(new LearnKit(memorySwitches, memoryStore, userUtterances, toolDispatcher, agentLoop, guideCatalog, knowledgeStore, chatModel2, chatModel, runAssembly5.getRunStore(), agentLoop.getFlags().getReplay(), list3));
                                                                            return agentLoop;
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        promptHook = promptHook;
                                                                    }
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    runApproval = runApproval;
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                runSpec4 = runSpec4;
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            personaLabel = personaLabel;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        basePrompt = basePrompt;
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    userScreens = userScreens;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                trace = trace;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            sink = sink;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        catalog = catalog;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    utterances = utterances;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                profileSnapshot = profileSnapshot;
                            }
                        } catch (Exception e13) {
                            e = e13;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        list4 = list;
                    }
                } else {
                    taskRun2 = taskRun;
                    runAssembly2 = runAssembly;
                    runAssembly3 = runAssembly2;
                    list2 = profileSnapshot;
                    userUtterances = utterances;
                    guideCatalog = catalog;
                    runTrace = trace;
                    toolDispatcher = tools;
                    list3 = list;
                    chatModel = light;
                    knowledgeStore = knowledge;
                    speedFlags = speed;
                    memorySwitches = switches;
                    runSink = sink;
                    userScreenSource = userScreens;
                    str = basePrompt;
                    str2 = personaLabel;
                    pluginPromptHook = promptHook;
                    str3 = null;
                    runAssembly4 = runAssembly3;
                    runAssembly5 = runAssembly4;
                    taskGate2 = taskGate;
                    chatModel2 = model;
                    memoryStore = memory;
                    runSpec = runSpec4;
                    lazyWebPort2 = lazyWebPort;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ToolDispatcher toolDispatcher6 = (ToolDispatcher) anonymousClass1.L$30;
                PluginPromptHook pluginPromptHook2 = (PluginPromptHook) anonymousClass1.L$29;
                RunApproval runApproval3 = (RunApproval) anonymousClass1.L$28;
                RunSpec runSpec5 = (RunSpec) anonymousClass1.L$27;
                String str7 = (String) anonymousClass1.L$26;
                String str8 = (String) anonymousClass1.L$25;
                UserScreenSource userScreenSource3 = (UserScreenSource) anonymousClass1.L$24;
                RunTrace runTrace3 = (RunTrace) anonymousClass1.L$23;
                RunSink runSink3 = (RunSink) anonymousClass1.L$22;
                GuideCatalog guideCatalog3 = (GuideCatalog) anonymousClass1.L$21;
                UserUtterances userUtterances2 = (UserUtterances) anonymousClass1.L$20;
                List<ProfileEntry> list9 = (List) anonymousClass1.L$19;
                MemoryStore memoryStore3 = (MemoryStore) anonymousClass1.L$18;
                MemorySwitches memorySwitches2 = (MemorySwitches) anonymousClass1.L$17;
                SpeedFlags speedFlags3 = (SpeedFlags) anonymousClass1.L$16;
                List<Pair<String, String>> list10 = (List) anonymousClass1.L$15;
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) anonymousClass1.L$14;
                KnowledgeStore knowledgeStore3 = (KnowledgeStore) anonymousClass1.L$13;
                List<ChatModel> list11 = (List) anonymousClass1.L$12;
                ChatModel chatModel9 = (ChatModel) anonymousClass1.L$11;
                DecisionModel decisionModel3 = (DecisionModel) anonymousClass1.L$10;
                ChatModel chatModel10 = (ChatModel) anonymousClass1.L$9;
                ChatModel chatModel11 = (ChatModel) anonymousClass1.L$8;
                runAssembly6 = (RunAssembly) anonymousClass1.L$7;
                runAssembly7 = (RunAssembly) anonymousClass1.L$6;
                runAssembly4 = (RunAssembly) anonymousClass1.L$5;
                runAssembly5 = (RunAssembly) anonymousClass1.L$4;
                list6 = (List) anonymousClass1.L$3;
                lazyWebPort3 = (LazyWebPort) anonymousClass1.L$2;
                taskGate3 = (TaskGate) anonymousClass1.L$1;
                taskRun2 = (TaskRun) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objObservedForTasks);
                    promptHook = pluginPromptHook2;
                    runSpec2 = runSpec5;
                    memoryStore2 = memoryStore3;
                    str5 = str7;
                    str4 = str8;
                    userScreenSource2 = userScreenSource3;
                    runTrace2 = runTrace3;
                    runSink2 = runSink3;
                    guideCatalog2 = guideCatalog3;
                    userUtterances = userUtterances2;
                    list5 = list9;
                    toolDispatcher3 = toolDispatcher6;
                    switches = memorySwitches2;
                    speed = speedFlags3;
                    apps = list10;
                    phoneScreen = lazyPhoneScreen2;
                    knowledge = knowledgeStore3;
                    lightFallbacks = list11;
                    routedLight = chatModel9;
                    decision = decisionModel3;
                    light = chatModel10;
                    runApproval2 = runApproval3;
                    model = chatModel11;
                    try {
                        str6 = (String) objObservedForTasks;
                        ChatModel chatModel12 = model;
                        toolDispatcher4 = toolDispatcher3;
                        runSpec3 = runSpec2;
                        memorySwitches = switches;
                        speedFlags2 = speed;
                        list7 = apps;
                        lazyPhoneScreen = phoneScreen;
                        knowledgeStore2 = knowledge;
                        list8 = lightFallbacks;
                        chatModel3 = routedLight;
                        decisionModel = decision;
                        chatModel4 = light;
                        chatModel5 = chatModel12;
                    } catch (Exception e15) {
                        String str9 = str5;
                        exc = e15;
                        toolDispatcher2 = toolDispatcher3;
                        list4 = list6;
                        personaLabel = str9;
                        ToolDispatcher toolDispatcher7 = toolDispatcher2;
                        Log.w("MikaTask", "could not read what was gathered from notifications: " + exc.getClass().getSimpleName());
                        taskGate3 = taskGate3;
                        taskRun2 = taskRun2;
                        str5 = personaLabel;
                        str6 = null;
                        list6 = list4;
                        runSpec3 = runSpec2;
                        memorySwitches = switches;
                        speedFlags2 = speed;
                        list7 = apps;
                        lazyPhoneScreen = phoneScreen;
                        knowledgeStore2 = knowledge;
                        list8 = lightFallbacks;
                        chatModel3 = routedLight;
                        decisionModel = decision;
                        chatModel4 = light;
                        chatModel5 = model;
                        toolDispatcher4 = toolDispatcher7;
                    }
                } catch (Exception e16) {
                    exc = e16;
                    promptHook = pluginPromptHook2;
                    runSpec2 = runSpec5;
                    memoryStore2 = memoryStore3;
                    str4 = str8;
                    userScreenSource2 = userScreenSource3;
                    runTrace2 = runTrace3;
                    runSink2 = runSink3;
                    guideCatalog2 = guideCatalog3;
                    userUtterances = userUtterances2;
                    list5 = list9;
                    list4 = list6;
                    toolDispatcher2 = toolDispatcher6;
                    switches = memorySwitches2;
                    speed = speedFlags3;
                    apps = list10;
                    phoneScreen = lazyPhoneScreen2;
                    knowledge = knowledgeStore3;
                    lightFallbacks = list11;
                    routedLight = chatModel9;
                    light = chatModel10;
                    runApproval2 = runApproval3;
                    personaLabel = str7;
                    decision = decisionModel3;
                    model = chatModel11;
                    ToolDispatcher toolDispatcher8 = toolDispatcher2;
                    Log.w("MikaTask", "could not read what was gathered from notifications: " + exc.getClass().getSimpleName());
                    taskGate3 = taskGate3;
                    taskRun2 = taskRun2;
                    str5 = personaLabel;
                    str6 = null;
                    list6 = list4;
                    runSpec3 = runSpec2;
                    memorySwitches = switches;
                    speedFlags2 = speed;
                    list7 = apps;
                    lazyPhoneScreen = phoneScreen;
                    knowledgeStore2 = knowledge;
                    list8 = lightFallbacks;
                    chatModel3 = routedLight;
                    decisionModel = decision;
                    chatModel4 = light;
                    chatModel5 = model;
                    toolDispatcher4 = toolDispatcher8;
                    str3 = str6;
                    speedFlags = speedFlags2;
                    runAssembly2 = runAssembly6;
                    str2 = str5;
                    str = str4;
                    userScreenSource = userScreenSource2;
                    runTrace = runTrace2;
                    guideCatalog = guideCatalog2;
                    list2 = list5;
                    knowledgeStore = knowledgeStore2;
                    phoneScreen = lazyPhoneScreen;
                    apps = list7;
                    list3 = list6;
                    runSink = runSink2;
                    chatModel = chatModel4;
                    decision = decisionModel;
                    routedLight = chatModel3;
                    lightFallbacks = list8;
                    chatModel2 = chatModel5;
                    pluginPromptHook = promptHook;
                    memoryStore = memoryStore2;
                    toolDispatcher = toolDispatcher4;
                    lazyWebPort2 = lazyWebPort3;
                    runApproval = runApproval2;
                    runSpec = runSpec3;
                    taskGate2 = taskGate3;
                    runAssembly3 = runAssembly7;
                    runAssembly8 = runAssembly3;
                    providerStore = ProviderStore.INSTANCE.get(taskRun2.getService());
                    if (taskRun2.getEnv().getModelFactory() == TaskEnvironment.INSTANCE.getDefaultModelFactory()) {
                        pairM8364mainFallbackChaingxaFmzQ = ProviderModelFactoryKt.m8364mainFallbackChaingxaFmzQ(providerStore, taskRun2.getSession());
                    } else {
                        pairM8364mainFallbackChaingxaFmzQ = TuplesKt.to(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                    }
                    List<ChatModel> listComponent2 = pairM8364mainFallbackChaingxaFmzQ.component1();
                    List listPlus2 = CollectionsKt.plus((Collection) CollectionsKt.listOf(ProviderModelFactoryKt.mainProviderId(providerStore)), (Iterable) pairM8364mainFallbackChaingxaFmzQ.component2());
                    FileScreenMapStore fileScreenMapStoreScreenMaps2 = taskRun2.getMemoryRuntime().screenMaps();
                    maxSteps = taskRun2.getEnv().getEvalHooks().getMaxSteps();
                    if (maxSteps != null) {
                        iIntValue = maxSteps.intValue();
                    } else {
                        iIntValue = Integer.MAX_VALUE;
                    }
                    int i3 = iIntValue;
                    ConfirmationGate confirmationGateGate2 = runApproval.gate();
                    boolean startedAutonomous2 = runApproval.getStartedAutonomous();
                    String brief2 = taskRun2.getBrief();
                    String packageName2 = taskRun2.getService().getPackageName();
                    if (routedLight != null) {
                        modelRouter = new ModelRouter(chatModel2, routedLight, lightFallbacks);
                    } else {
                        modelRouter = null;
                    }
                    if (taskRun2.getProvenance().getOrigin() != RunOrigin.Ui) {
                        chatModel6 = null;
                    } else if (chatModel == null) {
                        chatModel6 = chatModel2;
                    } else {
                        chatModel6 = chatModel;
                    }
                    if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
                        decisionModel2 = decision;
                    } else {
                        decisionModel2 = null;
                    }
                    if (speedFlags.getReplay()) {
                        if (chatModel == null) {
                            chatModel7 = chatModel2;
                        } else {
                            chatModel7 = chatModel;
                        }
                        routeMatcher = new RouteMatcher(chatModel7, taskRun2.getRouteStore(), knowledgeStore, decision, new Function1() { // from class: com.wangzan101.mika.task.RunAgentStageKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RunAgentStageKt.assembleAgent$lambda$9(runSink, (String) obj);
                            }
                        });
                    } else {
                        routeMatcher = null;
                    }
                    ChannelInteraction channelInteractionInteraction$app_release2 = taskRun2.getService().interaction$app_release(taskRun2.getConversationId(), taskRun2.getChannelPeer());
                    TaskStages chipStages2 = taskRun2.getChipStages();
                    if (Build.VERSION.SDK_INT >= 36) {
                        taskStages = null;
                    } else {
                        taskStages = null;
                    }
                    agentLoop = new AgentLoop(chatModel2, toolDispatcher, str, i3, new RunAgentStageKt$assembleAgent$agent$4(phoneScreen, taskRun2, taskGate2, runAssembly4, null), knowledgeStore, fileScreenMapStoreScreenMaps2, runSink, new RunAgentStageKt$assembleAgent$agent$5(apps, null), null, confirmationGateGate2, runApproval, Boxing.boxLong(900000L), packageName2, 900000L, new RunAgentStageKt$assembleAgent$agent$6(taskRun2, apps, lazyWebPort2, null), speedFlags, null, modelRouter, chatModel6, decisionModel2, routeMatcher, guideCatalog, false, memoryStore, null, null, null, channelInteractionInteraction$app_release2, list2, startedAutonomous2, str3, brief2, true, userScreenSource, false, OutwardPacing.Companion.human$default(OutwardPacing.INSTANCE, null, null, 3, null), listComponent2, listPlus2, runTrace, new RunAgentStageKt$assembleAgent$agent$7(pluginPromptHook, null), str2, taskStages, 243401216, 0, null);
                    taskRun2.setLoop$app_release(agentLoop);
                    runAssembly2.setLiveFeed(agentLoop.getEvents().subscribe(taskRun2.getLiveEvents()));
                    mcpExternalId = taskRun2.getMcpExternalId();
                    if (mcpExternalId != null) {
                        Application application3 = taskRun2.getService().getApplication();
                        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                        runAssembly8.setMcpEvents(((MikaApp) application3).getRemoteTasks().attach(mcpExternalId, agentLoop.getEvents()));
                        Unit unit2 = Unit.INSTANCE;
                    }
                    taskRun2.setKit$app_release(new LearnKit(memorySwitches, memoryStore, userUtterances, toolDispatcher, agentLoop, guideCatalog, knowledgeStore, chatModel2, chatModel, runAssembly5.getRunStore(), agentLoop.getFlags().getReplay(), list3));
                    return agentLoop;
                }
                str3 = str6;
                speedFlags = speedFlags2;
                runAssembly2 = runAssembly6;
                str2 = str5;
                str = str4;
                userScreenSource = userScreenSource2;
                runTrace = runTrace2;
                guideCatalog = guideCatalog2;
                list2 = list5;
                knowledgeStore = knowledgeStore2;
                phoneScreen = lazyPhoneScreen;
                apps = list7;
                list3 = list6;
                runSink = runSink2;
                chatModel = chatModel4;
                decision = decisionModel;
                routedLight = chatModel3;
                lightFallbacks = list8;
                chatModel2 = chatModel5;
                pluginPromptHook = promptHook;
                memoryStore = memoryStore2;
                toolDispatcher = toolDispatcher4;
                lazyWebPort2 = lazyWebPort3;
                runApproval = runApproval2;
                runSpec = runSpec3;
                taskGate2 = taskGate3;
                runAssembly3 = runAssembly7;
            }
            runAssembly8 = runAssembly3;
            providerStore = ProviderStore.INSTANCE.get(taskRun2.getService());
            if (taskRun2.getEnv().getModelFactory() == TaskEnvironment.INSTANCE.getDefaultModelFactory()) {
                pairM8364mainFallbackChaingxaFmzQ = ProviderModelFactoryKt.m8364mainFallbackChaingxaFmzQ(providerStore, taskRun2.getSession());
            } else {
                pairM8364mainFallbackChaingxaFmzQ = TuplesKt.to(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            List<ChatModel> listComponent3 = pairM8364mainFallbackChaingxaFmzQ.component1();
            List listPlus3 = CollectionsKt.plus((Collection) CollectionsKt.listOf(ProviderModelFactoryKt.mainProviderId(providerStore)), (Iterable) pairM8364mainFallbackChaingxaFmzQ.component2());
            FileScreenMapStore fileScreenMapStoreScreenMaps3 = taskRun2.getMemoryRuntime().screenMaps();
            maxSteps = taskRun2.getEnv().getEvalHooks().getMaxSteps();
            if (maxSteps != null && (maxSteps = runSpec.getStepBudget()) == null) {
                iIntValue = Integer.MAX_VALUE;
            } else {
                iIntValue = maxSteps.intValue();
            }
            int i4 = iIntValue;
            ConfirmationGate confirmationGateGate3 = runApproval.gate();
            boolean startedAutonomous3 = runApproval.getStartedAutonomous();
            String brief3 = taskRun2.getBrief();
            String packageName3 = taskRun2.getService().getPackageName();
            if (routedLight != null) {
                modelRouter = new ModelRouter(chatModel2, routedLight, lightFallbacks);
            } else {
                modelRouter = null;
            }
            if (taskRun2.getProvenance().getOrigin() != RunOrigin.Ui) {
                chatModel6 = null;
            } else if (chatModel == null) {
                chatModel6 = chatModel2;
            } else {
                chatModel6 = chatModel;
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
                decisionModel2 = decision;
            } else {
                decisionModel2 = null;
            }
            if (speedFlags.getReplay()) {
                if (chatModel == null) {
                    chatModel7 = chatModel2;
                } else {
                    chatModel7 = chatModel;
                }
                routeMatcher = new RouteMatcher(chatModel7, taskRun2.getRouteStore(), knowledgeStore, decision, new Function1() { // from class: com.wangzan101.mika.task.RunAgentStageKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RunAgentStageKt.assembleAgent$lambda$9(runSink, (String) obj);
                    }
                });
            } else {
                routeMatcher = null;
            }
            ChannelInteraction channelInteractionInteraction$app_release3 = taskRun2.getService().interaction$app_release(taskRun2.getConversationId(), taskRun2.getChannelPeer());
            TaskStages chipStages3 = taskRun2.getChipStages();
            if (Build.VERSION.SDK_INT >= 36 || taskRun2.getProvenance().getOrigin() != RunOrigin.Ui) {
                taskStages = null;
            } else {
                taskStages = chipStages3;
            }
            agentLoop = new AgentLoop(chatModel2, toolDispatcher, str, i4, new RunAgentStageKt$assembleAgent$agent$4(phoneScreen, taskRun2, taskGate2, runAssembly4, null), knowledgeStore, fileScreenMapStoreScreenMaps3, runSink, new RunAgentStageKt$assembleAgent$agent$5(apps, null), null, confirmationGateGate3, runApproval, Boxing.boxLong(900000L), packageName3, 900000L, new RunAgentStageKt$assembleAgent$agent$6(taskRun2, apps, lazyWebPort2, null), speedFlags, null, modelRouter, chatModel6, decisionModel2, routeMatcher, guideCatalog, false, memoryStore, null, null, null, channelInteractionInteraction$app_release3, list2, startedAutonomous3, str3, brief3, true, userScreenSource, false, OutwardPacing.Companion.human$default(OutwardPacing.INSTANCE, null, null, 3, null), listComponent3, listPlus3, runTrace, new RunAgentStageKt$assembleAgent$agent$7(pluginPromptHook, null), str2, taskStages, 243401216, 0, null);
            taskRun2.setLoop$app_release(agentLoop);
            runAssembly2.setLiveFeed(agentLoop.getEvents().subscribe(taskRun2.getLiveEvents()));
            mcpExternalId = taskRun2.getMcpExternalId();
            if (mcpExternalId != null) {
                Application application4 = taskRun2.getService().getApplication();
                Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                runAssembly8.setMcpEvents(((MikaApp) application4).getRemoteTasks().attach(mcpExternalId, agentLoop.getEvents()));
                Unit unit3 = Unit.INSTANCE;
            }
            taskRun2.setKit$app_release(new LearnKit(memorySwitches, memoryStore, userUtterances, toolDispatcher, agentLoop, guideCatalog, knowledgeStore, chatModel2, chatModel, runAssembly5.getRunStore(), agentLoop.getFlags().getReplay(), list3));
            return agentLoop;
        } catch (CancellationException e17) {
            throw e17;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleAgent$lambda$9(RunSink runSink, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        runSink.event(new RunEvent.State(System.currentTimeMillis(), "jev_route", detail));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebStack assembleTakeover$lambda$12(RunAssembly runAssembly) {
        return runAssembly.getWebStack();
    }

    public static final Object assembleTakeover(final TaskRun taskRun, RunAssembly runAssembly, AgentLoop agentLoop, RunTools runTools, Continuation<? super Unit> continuation) {
        CoroutineScope side = runAssembly.getSide();
        ToolDispatcher tools = runTools.getTools();
        Function0 function0 = null;
        Takeover takeover = new Takeover(new RunAgentStageKt$assembleTakeover$handover$1(taskRun, new Ref.ObjectRef(), side, new Ref.ObjectRef(), tools, runAssembly), side, taskRun.getService().getTakeoverQueue$app_release(), new Function0() { // from class: com.wangzan101.mika.task.RunAgentStageKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunAgentStageKt.assembleTakeover$lambda$14(taskRun);
            }
        }, function0, 16, null);
        taskRun.setTakeover$app_release(takeover);
        taskRun.setHandoverRef$app_release(takeover);
        BuildersKt__Builders_commonKt.launch$default(side, null, null, new AnonymousClass2(agentLoop, taskRun, takeover, null), 3, null);
        if (taskRun.getParallel()) {
            BuildersKt__Builders_commonKt.launch$default(side, null, null, new AnonymousClass3(taskRun, null), 3, null);
        }
        BuildersKt__Builders_commonKt.launch$default(side, null, null, new AnonymousClass4(takeover, taskRun, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object assembleTakeover$io(T t, Function0<? extends T> function0, Continuation<? super T> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new RunAgentStageKt$assembleTakeover$io$2(function0, t, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTakeover$lambda$14(TaskRun taskRun) {
        taskRun.getService().refreshNotifications$app_release(taskRun);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$2", f = "RunAgentStage.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AgentLoop $agent;
        final /* synthetic */ Takeover $handover;
        final /* synthetic */ TaskRun $this_assembleTakeover;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AgentLoop agentLoop, TaskRun taskRun, Takeover takeover, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$agent = agentLoop;
            this.$this_assembleTakeover = taskRun;
            this.$handover = takeover;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$agent, this.$this_assembleTakeover, this.$handover, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RunAgentStage.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ AgentLoop $agent;
            final /* synthetic */ Takeover $handover;
            final /* synthetic */ TaskRun $this_assembleTakeover;

            AnonymousClass1(TaskRun taskRun, Takeover takeover, AgentLoop agentLoop) {
                this.$this_assembleTakeover = taskRun;
                this.$handover = takeover;
                this.$agent = agentLoop;
            }

            /* JADX WARN: Code duplicated, block: B:68:0x0141  */
            /* JADX WARN: Code duplicated, block: B:70:0x0151 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:7:0x001a  */
            public final Object emit(TaskState taskState, Continuation<? super Unit> continuation) {
                RunAgentStageKt$assembleTakeover$2$1$emit$1 runAgentStageKt$assembleTakeover$2$1$emit$1;
                TaskGate gate;
                TaskGate gate2;
                Boolean boolDecisionFor$app_release;
                AgentLoop agentLoop;
                boolean zBooleanValue;
                TaskState taskState2 = taskState;
                if (continuation instanceof RunAgentStageKt$assembleTakeover$2$1$emit$1) {
                    runAgentStageKt$assembleTakeover$2$1$emit$1 = (RunAgentStageKt$assembleTakeover$2$1$emit$1) continuation;
                    if ((runAgentStageKt$assembleTakeover$2$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        runAgentStageKt$assembleTakeover$2$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        runAgentStageKt$assembleTakeover$2$1$emit$1 = new RunAgentStageKt$assembleTakeover$2$1$emit$1(this, continuation);
                    }
                } else {
                    runAgentStageKt$assembleTakeover$2$1$emit$1 = new RunAgentStageKt$assembleTakeover$2$1$emit$1(this, continuation);
                }
                Object objAnswerInput = runAgentStageKt$assembleTakeover$2$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = runAgentStageKt$assembleTakeover$2$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(objAnswerInput);
                    if (Intrinsics.areEqual(taskState2, TaskState.Idle.INSTANCE)) {
                        return Unit.INSTANCE;
                    }
                    boolean z = taskState2 instanceof TaskState.Running;
                    if (z && ((TaskState.Running) taskState2).getPreview() != null && (((gate = this.$this_assembleTakeover.getGate()) != null && gate.getMovedAwayPending()) || (((gate2 = this.$this_assembleTakeover.getGate()) != null && gate2.getUserOnPagePending()) || this.$this_assembleTakeover.getManualControl().getState().getValue() != ManualControl.State.Automatic))) {
                        return Unit.INSTANCE;
                    }
                    TaskState value = this.$this_assembleTakeover.getRunState().get_state$app_release().getValue();
                    TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
                    if (z && running != null) {
                        TaskState.Running running2 = (TaskState.Running) taskState2;
                        if (!Intrinsics.areEqual(running.getPreview(), running2.getPreview()) && Intrinsics.areEqual(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : running2.getPreview(), (253 & 128) != 0 ? running.mcpConnector : null), taskState2)) {
                            Object publishLock = this.$this_assembleTakeover.getRunState().getPublishLock();
                            TaskRun taskRun = this.$this_assembleTakeover;
                            synchronized (publishLock) {
                                if (!taskRun.getRunState().getEnded()) {
                                    taskRun.getRunState().setState$app_release(taskState2);
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    this.$handover.onState(taskState2);
                    this.$this_assembleTakeover.publish$app_release(taskState2);
                    String strAnswerFor$app_release = this.$this_assembleTakeover.getEnv().getEvalHooks().answerFor$app_release(taskState2);
                    if (strAnswerFor$app_release != null) {
                        AgentLoop agentLoop2 = this.$agent;
                        runAgentStageKt$assembleTakeover$2$1$emit$1.L$0 = taskState2;
                        runAgentStageKt$assembleTakeover$2$1$emit$1.label = 1;
                        objAnswerInput = agentLoop2.answerInput(strAnswerFor$app_release, runAgentStageKt$assembleTakeover$2$1$emit$1);
                        if (objAnswerInput == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        boolDecisionFor$app_release = this.$this_assembleTakeover.getEnv().getEvalHooks().decisionFor$app_release(taskState2);
                        if (boolDecisionFor$app_release != null) {
                            agentLoop = this.$agent;
                            zBooleanValue = boolDecisionFor$app_release.booleanValue();
                            runAgentStageKt$assembleTakeover$2$1$emit$1.L$0 = null;
                            runAgentStageKt$assembleTakeover$2$1$emit$1.label = 2;
                            if (agentLoop.answerConfirmation(zBooleanValue, runAgentStageKt$assembleTakeover$2$1$emit$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    taskState2 = (TaskState) runAgentStageKt$assembleTakeover$2$1$emit$1.L$0;
                    ResultKt.throwOnFailure(objAnswerInput);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objAnswerInput);
                }
                return Unit.INSTANCE;
                Boxing.boxBoolean(((Boolean) objAnswerInput).booleanValue());
                boolDecisionFor$app_release = this.$this_assembleTakeover.getEnv().getEvalHooks().decisionFor$app_release(taskState2);
                if (boolDecisionFor$app_release != null) {
                    agentLoop = this.$agent;
                    zBooleanValue = boolDecisionFor$app_release.booleanValue();
                    runAgentStageKt$assembleTakeover$2$1$emit$1.L$0 = null;
                    runAgentStageKt$assembleTakeover$2$1$emit$1.label = 2;
                    if (agentLoop.answerConfirmation(zBooleanValue, runAgentStageKt$assembleTakeover$2$1$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((TaskState) obj, (Continuation<? super Unit>) continuation);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$agent.getState().collect(new AnonymousClass1(this.$this_assembleTakeover, this.$handover, this.$agent), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$3, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$3", f = "RunAgentStage.kt", i = {}, l = {251}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskRun $this_assembleTakeover;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(TaskRun taskRun, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$this_assembleTakeover = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$this_assembleTakeover, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Integer> changes = this.$this_assembleTakeover.getService().getTakeoverQueue$app_release().getChanges();
                final TaskRun taskRun = this.$this_assembleTakeover;
                this.label = 1;
                if (changes.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.RunAgentStageKt.assembleTakeover.3.1
                    public final Object emit(int i2, Continuation<? super Unit> continuation) {
                        taskRun.getService().refreshNotifications$app_release(taskRun);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$4, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$4", f = "RunAgentStage.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Takeover $handover;
        final /* synthetic */ TaskRun $this_assembleTakeover;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Takeover takeover, TaskRun taskRun, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$handover = takeover;
            this.$this_assembleTakeover = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$handover, this.$this_assembleTakeover, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: RunAgentStage.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "stage", "<unused var>", "Lcom/wangzan101/mika/takeover/Takeover$Problem;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleTakeover$4$1", f = "RunAgentStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function3<Takeover.Stage, Takeover.Problem, Continuation<? super Takeover.Stage>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Takeover.Stage stage, Takeover.Problem problem, Continuation<? super Takeover.Stage> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = stage;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (Takeover.Stage) this.L$0;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(this.$handover.getStage(), this.$handover.getProblem(), new AnonymousClass1(null));
                final TaskRun taskRun = this.$this_assembleTakeover;
                this.label = 1;
                if (flowCombine.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.RunAgentStageKt.assembleTakeover.4.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Takeover.Stage) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Takeover.Stage stage, Continuation<? super Unit> continuation) {
                        taskRun.getRunState().get_takeoverStage$app_release().setValue(stage);
                        taskRun.getService().refreshNotifications$app_release(taskRun);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
