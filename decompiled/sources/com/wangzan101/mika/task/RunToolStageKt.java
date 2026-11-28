package com.wangzan101.mika.task;

import android.app.Application;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.AndroidPhoneCallPort;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.setup.RootShell;
import com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin;
import com.wangzan101.mika.cap.root.RootCommands;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.AttachmentLimits;
import com.wangzan101.mika.cap.sandbox.GrantedFolderFiles;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.action.OutwardPacing;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.phone.AppPacePlan;
import com.wangzan101.mika.core.cap.phone.AppPacing;
import com.wangzan101.mika.core.cap.phone.AppTempo;
import com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen;
import com.wangzan101.mika.core.cap.sandbox.FolderFileImporter;
import com.wangzan101.mika.core.cap.sandbox.FolderFiles;
import com.wangzan101.mika.core.cap.web.PagePacing;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerCapabilityKt;
import com.wangzan101.mika.core.device.shell.SuAnswer;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileStore;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.proactive.NoticeSource;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.ChildAgentRunner;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.uistate.AppAccessScreenPort;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.search.WebSearch;
import com.wangzan101.mika.core.tool.PluginToolSpec;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.trigger.Scheduled;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.workspace.DeviceFileImport;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.mcp.ConversationMcpResultStore;
import com.wangzan101.mika.media.AndroidAudioPort;
import com.wangzan101.mika.media.AndroidImagePort;
import com.wangzan101.mika.media.BitmapImageOps;
import com.wangzan101.mika.plugin.PluginPromptHook;
import com.wangzan101.mika.plugin.PluginScriptRunner;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.self.AndroidSelfPort;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.ApprovalControl;
import com.wangzan101.mika.settings.DeviceDirectoryStore;
import com.wangzan101.mika.settings.EnvVarStore;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.McpConnections;
import com.wangzan101.mika.settings.McpServerConfig;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RunApproval;
import com.wangzan101.mika.settings.SelfConfigImpl;
import com.wangzan101.mika.settings.WebSearchSettings;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.wechat.AndroidWechatOwnerPort;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: RunToolStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aL\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0080@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"assembleTools", "Lcom/wangzan101/mika/task/RunTools;", "Lcom/wangzan101/mika/task/TaskRun;", "a", "Lcom/wangzan101/mika/task/RunAssembly;", "m", "Lcom/wangzan101/mika/task/RunModels;", "ph", "Lcom/wangzan101/mika/task/RunPhone;", "mem", "Lcom/wangzan101/mika/task/RunMemory;", "rec", "Lcom/wangzan101/mika/task/RunRecord;", "pr", "Lcom/wangzan101/mika/task/RunPrompt;", "web", "Lcom/wangzan101/mika/cap/web/LazyWebPort;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/task/RunModels;Lcom/wangzan101/mika/task/RunPhone;Lcom/wangzan101/mika/task/RunMemory;Lcom/wangzan101/mika/task/RunRecord;Lcom/wangzan101/mika/task/RunPrompt;Lcom/wangzan101/mika/cap/web/LazyWebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunToolStageKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunToolStageKt$assembleTools$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunToolStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunToolStageKt", f = "RunToolStage.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {67}, m = "assembleTools", n = {"$this$assembleTools", "a", "web", "smsLogin$delegate", "webStack$delegate", "dispatcher$delegate", "approval$delegate", "approvalControl", "side", ProviderStore.USE_MODEL, "vision", "visionFallbacks", "appAccess", "metrics", "pace", "accessedPhone", "privatePhone", "speed", "memory", "taskMemory", "utterances", "catalog", "sink", "userScreens", "basePrompt", "personaLabel", "runSpec"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "L$15", "L$16", "L$17", "L$18", "L$19", "L$20", "L$21", "L$22", "L$23", "L$24", "L$25", "L$26"})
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
        Object L$3;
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
            return RunToolStageKt.assembleTools(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0614  */
    /* JADX WARN: Code duplicated, block: B:102:0x061f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0627  */
    /* JADX WARN: Code duplicated, block: B:106:0x062f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0663  */
    /* JADX WARN: Code duplicated, block: B:116:0x0673  */
    /* JADX WARN: Code duplicated, block: B:119:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:120:0x0706  */
    /* JADX WARN: Code duplicated, block: B:123:0x0714  */
    /* JADX WARN: Code duplicated, block: B:124:0x0720  */
    /* JADX WARN: Code duplicated, block: B:132:0x077d  */
    /* JADX WARN: Code duplicated, block: B:140:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:146:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:148:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:149:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:154:0x0816  */
    /* JADX WARN: Code duplicated, block: B:39:0x031f  */
    /* JADX WARN: Code duplicated, block: B:48:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x047a  */
    /* JADX WARN: Code duplicated, block: B:64:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x0522  */
    /* JADX WARN: Code duplicated, block: B:75:0x0537  */
    /* JADX WARN: Code duplicated, block: B:76:0x053a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0545  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0556  */
    /* JADX WARN: Code duplicated, block: B:88:0x059e  */
    /* JADX WARN: Code duplicated, block: B:91:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:94:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:98:0x0601  */
    public static final Object assembleTools(TaskRun taskRun, RunAssembly runAssembly, RunModels runModels, RunPhone runPhone, RunMemory runMemory, RunRecord runRecord, RunPrompt runPrompt, LazyWebPort lazyWebPort, Continuation<? super RunTools> continuation) {
        AnonymousClass1 anonymousClass1;
        CoroutineScope side;
        final ChatModel model;
        ChatModel vision;
        List<ChatModel> visionFallbacks;
        AppPacePlan pace;
        SpeedFlags speedFlags;
        SmsPrivateScreen smsPrivateScreen;
        String str;
        AppAccessStore appAccessStore;
        final TaskRun taskRun2;
        ApprovalControl approvalControl;
        MemoryStore memoryStore;
        TaskMemoryStore taskMemoryStore;
        UserUtterances userUtterances;
        final RunSink runSink;
        UserScreenSource userScreenSource;
        final String str2;
        final String str3;
        RunSpec runSpec;
        final DisplayMetrics displayMetrics;
        RunAssembly runAssembly2;
        RunAssembly runAssembly3;
        RunAssembly runAssembly4;
        RunAssembly runAssembly5;
        RunAssembly runAssembly6;
        LazyWebPort lazyWebPort2;
        AppAccessScreenPort appAccessScreenPort;
        GuideCatalog guideCatalog;
        RunSpec runSpec2;
        String str4;
        String str5;
        AppPacePlan appPacePlan;
        DisplayMetrics displayMetrics2;
        List<ChatModel> list;
        Object objConnectionsFor$default;
        MemoryStore memoryStore2;
        ApprovalControl approvalControl2;
        TaskMemoryStore taskMemoryStore2;
        UserUtterances userUtterances2;
        GuideCatalog guideCatalog2;
        UserScreenSource userScreenSource2;
        SpeedFlags speedFlags2;
        RunAssembly runAssembly7;
        RunAssembly runAssembly8;
        RunAssembly runAssembly9;
        ChatModel chatModel;
        TaskRun taskRun3;
        RunAssembly runAssembly10;
        boolean z;
        MemoryStore memoryStore3;
        ChildAgentRunner childAgentRunner;
        AndroidSelfPort androidSelfPort;
        final DeviceWorkspaceImports deviceWorkspaceImports;
        FolderFiles folderFiles;
        final GrantedFolderFiles grantedFolderFiles;
        VisionService visionService;
        AndroidSmsLogin androidSmsLogin;
        AndroidPhoneCallPort callPort;
        SelfConfigImpl selfConfigImpl;
        ProfileStore profileStoreProfile;
        Function1 function1;
        AndroidDeviceFiles androidDeviceFiles;
        FolderFileImporter folderFileImporter;
        Function1 function2;
        LocalScheduleAdmin localScheduleAdmin;
        NoticeSource noticeSource;
        AndroidWechatOwnerPort androidWechatOwnerPort;
        final RootControl root;
        RootCommands rootCommands;
        AndroidSelfPort androidSelfPort2;
        Application application;
        RunAssembly runAssembly11;
        ChatModel chatModel2;
        AppPacePlan appPacePlan2;
        List<Pair<String, String>> failures;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ResourceScope resources = runAssembly.getResources();
            ApprovalControl approvalControl3 = runAssembly.getApprovalControl();
            side = runAssembly.getSide();
            model = runModels.getModel();
            vision = runModels.getVision();
            visionFallbacks = runModels.getVisionFallbacks();
            AppAccessStore appAccess = runPhone.getAppAccess();
            DisplayMetrics metrics = runPhone.getMetrics();
            pace = runPhone.getPace();
            AppAccessScreenPort accessedPhone = runPhone.getAccessedPhone();
            SmsPrivateScreen privatePhone = runPhone.getPrivatePhone();
            SpeedFlags speed = runMemory.getSpeed();
            MemoryStore memory = runMemory.getMemory();
            TaskMemoryStore taskMemory = runMemory.getTaskMemory();
            UserUtterances utterances = runMemory.getUtterances();
            GuideCatalog catalog = runMemory.getCatalog();
            RunSink sink = runRecord.getSink();
            UserScreenSource userScreens = runPrompt.getUserScreens();
            String basePrompt = runPrompt.getBasePrompt();
            String personaLabel = runPrompt.getPersonaLabel();
            RunSpec runSpec3 = runPrompt.getRunSpec();
            if (taskRun.getConditionCheck$app_release()) {
                speedFlags = speed;
                smsPrivateScreen = privatePhone;
                str = "null cannot be cast to non-null type com.wangzan101.mika.MikaApp";
                appAccessStore = appAccess;
                taskRun2 = taskRun;
                approvalControl = approvalControl3;
                memoryStore = memory;
                taskMemoryStore = taskMemory;
                userUtterances = utterances;
                runSink = sink;
                userScreenSource = userScreens;
                str2 = basePrompt;
                str3 = personaLabel;
                runSpec = runSpec3;
                displayMetrics = metrics;
                runAssembly2 = runAssembly;
                runAssembly3 = runAssembly2;
                runAssembly4 = runAssembly3;
                runAssembly5 = runAssembly4;
                runAssembly6 = runAssembly5;
                lazyWebPort2 = lazyWebPort;
                appAccessScreenPort = accessedPhone;
                guideCatalog = catalog;
            } else {
                Application application2 = taskRun.getService().getApplication();
                Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                McpServerStore mcpServers = ((MikaApp) application2).getMcpServers();
                ConversationMcpResultStore conversationMcpResultStore = new ConversationMcpResultStore(new SandboxDirs(taskRun.getService()), taskRun.getWorkspaceKey$app_release());
                String wire = taskRun.getWorkspaceKey$app_release().getWire();
                anonymousClass2.L$0 = taskRun;
                anonymousClass2.L$1 = runAssembly;
                anonymousClass2.L$2 = lazyWebPort;
                anonymousClass2.L$3 = runAssembly;
                anonymousClass2.L$4 = runAssembly;
                anonymousClass2.L$5 = runAssembly;
                anonymousClass2.L$6 = runAssembly;
                anonymousClass2.L$7 = approvalControl3;
                anonymousClass2.L$8 = side;
                anonymousClass2.L$9 = model;
                anonymousClass2.L$10 = vision;
                anonymousClass2.L$11 = visionFallbacks;
                anonymousClass2.L$12 = appAccess;
                anonymousClass2.L$13 = metrics;
                anonymousClass2.L$14 = pace;
                anonymousClass2.L$15 = accessedPhone;
                anonymousClass2.L$16 = privatePhone;
                anonymousClass2.L$17 = speed;
                anonymousClass2.L$18 = memory;
                anonymousClass2.L$19 = taskMemory;
                anonymousClass2.L$20 = utterances;
                anonymousClass2.L$21 = catalog;
                anonymousClass2.L$22 = sink;
                anonymousClass2.L$23 = userScreens;
                anonymousClass2.L$24 = basePrompt;
                anonymousClass2.L$25 = personaLabel;
                anonymousClass2.L$26 = runSpec3;
                anonymousClass2.L$27 = taskRun;
                anonymousClass2.label = 1;
                smsPrivateScreen = privatePhone;
                runSpec2 = runSpec3;
                str4 = basePrompt;
                str5 = personaLabel;
                appPacePlan = pace;
                appAccessStore = appAccess;
                displayMetrics2 = metrics;
                list = visionFallbacks;
                objConnectionsFor$default = McpServerStore.connectionsFor$default(mcpServers, resources, conversationMcpResultStore, wire, 0L, anonymousClass2, 8, null);
                if (objConnectionsFor$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                taskRun2 = taskRun;
                memoryStore2 = memory;
                approvalControl2 = approvalControl3;
                taskMemoryStore2 = taskMemory;
                userUtterances2 = utterances;
                guideCatalog2 = catalog;
                runSink = sink;
                userScreenSource2 = userScreens;
                speedFlags2 = speed;
                runAssembly7 = runAssembly;
                runAssembly8 = runAssembly7;
                runAssembly6 = runAssembly8;
                runAssembly9 = runAssembly6;
                lazyWebPort2 = lazyWebPort;
                chatModel = vision;
                appAccessScreenPort = accessedPhone;
                taskRun3 = taskRun2;
                runAssembly10 = runAssembly9;
            }
            CoroutineScope coroutineScope = side;
            RunAssembly runAssembly12 = runAssembly4;
            if (taskRun2.getProvenance().getOrigin() != RunOrigin.Mcp || taskRun2.getNoticeTainted()) {
                z = true;
            } else {
                z = false;
            }
            final RunApproval runApprovalStart = approvalControl.start(z);
            runAssembly2.setApproval(runApprovalStart);
            PluginScriptRunner pluginScriptRunner = new PluginScriptRunner(null, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$14(taskRun2);
                }
            }, 1, null);
            Application application3 = taskRun2.getService().getApplication();
            Intrinsics.checkNotNull(application3, str);
            List<PluginToolSpec> list2 = ((MikaApp) application3).getPlugins().toolSpecs();
            Application application4 = taskRun2.getService().getApplication();
            Intrinsics.checkNotNull(application4, str);
            PluginScriptRunner pluginScriptRunner2 = pluginScriptRunner;
            final PluginPromptHook pluginPromptHook = new PluginPromptHook(((MikaApp) application4).getPlugins(), pluginScriptRunner2, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return model.getModel();
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$16(taskRun2);
                }
            }, 0L, 16, null);
            memoryStore3 = memoryStore;
            final long jSandboxBudgetMinutes = ((long) FeatureFlags.INSTANCE.get(taskRun2.getService()).sandboxBudgetMinutes()) * 60000;
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || lazyWebPort2 == null) {
                childAgentRunner = null;
            } else {
                final TaskRun taskRun4 = taskRun2;
                final LazyWebPort lazyWebPort3 = lazyWebPort2;
                final ChatModel chatModel3 = model;
                final SpeedFlags speedFlags3 = speedFlags;
                final SmsPrivateScreen smsPrivateScreen2 = smsPrivateScreen;
                final GuideCatalog guideCatalog3 = guideCatalog;
                final AppPacePlan appPacePlan3 = pace;
                Function2 function3 = new Function2() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return RunToolStageKt.assembleTools$lambda$25(taskRun4, displayMetrics, lazyWebPort3, chatModel3, speedFlags3, smsPrivateScreen2, jSandboxBudgetMinutes, runApprovalStart, str2, str3, guideCatalog3, appPacePlan3, pluginPromptHook, (RunSpec) obj2, (ResourceScope) obj3);
                    }
                };
                Application application5 = taskRun2.getService().getApplication();
                Intrinsics.checkNotNull(application5, str);
                ChildAgentRunner childAgentRunner2 = new ChildAgentRunner(function3, ((MikaApp) application5).getChildRuns(), new Function1<RunId, Boolean>() { // from class: com.wangzan101.mika.task.RunToolStageKt$assembleTools$childRunner$2
                    /* JADX INFO: renamed from: invoke-YFe6Kiw, reason: not valid java name */
                    public final Boolean m8881invokeYFe6Kiw(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Job job = taskRun2.getJob();
                        boolean z2 = false;
                        if (job != null && job.isActive()) {
                            z2 = true;
                        }
                        return Boolean.valueOf(z2);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(RunId runId) {
                        return m8881invokeYFe6Kiw(runId.m7859unboximpl());
                    }
                }, (Function0) null, 8, (DefaultConstructorMarker) null);
                taskRun2.setChildren$app_release(childAgentRunner2);
                childAgentRunner = childAgentRunner2;
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || taskRun2.getConditionCheck$app_release()) {
                androidSelfPort = null;
            } else {
                Application application6 = taskRun2.getService().getApplication();
                MikaApp mikaApp = application6 instanceof MikaApp ? (MikaApp) application6 : null;
                if (mikaApp != null) {
                    androidSelfPort = new AndroidSelfPort(mikaApp, taskRun2.getConversationId(), taskRun2.getKey());
                } else {
                    androidSelfPort = null;
                }
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || taskRun2.getProvenance().getAttendance() == Attendance.Unattended || runSpec.getReadOnly()) {
                deviceWorkspaceImports = null;
            } else {
                deviceWorkspaceImports = new DeviceWorkspaceImports(new SandboxDirs(taskRun2.getService()), new RunToolStageKt$assembleTools$deviceImports$1(taskRun2.getSandbox$app_release()), DeviceImportStore.INSTANCE.get(taskRun2.getService()), new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunToolStageKt.assembleTools$lambda$28(taskRun2, (String) obj2);
                    }
                }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunToolStageKt.assembleTools$lambda$29(taskRun2, (String) obj2);
                    }
                }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunToolStageKt.assembleTools$lambda$30(taskRun2);
                    }
                });
            }
            folderFiles = taskRun2.getSandbox$app_release().getFolderFiles();
            if (folderFiles instanceof GrantedFolderFiles) {
                grantedFolderFiles = (GrantedFolderFiles) folderFiles;
            } else {
                grantedFolderFiles = null;
            }
            boolean vision2 = model.getCapabilities().getVision();
            if (vision != null) {
                visionService = new VisionService(vision, BitmapImageOps.INSTANCE, visionFallbacks, new Function3() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return RunToolStageKt.assembleTools$lambda$32$lambda$31(runSink, (ChatModel) obj2, (ChatModel) obj3, (ModelError) obj4);
                    }
                });
            } else {
                visionService = null;
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || taskRun2.getConditionCheck$app_release() || runSpec.getReadOnly()) {
                androidSmsLogin = null;
            } else {
                androidSmsLogin = new AndroidSmsLogin(taskRun2.getService(), taskRun2.getPhoneServices().getSmsLogin(), appAccessStore, appAccessScreenPort, smsPrivateScreen, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RunToolStageKt.assembleTools$lambda$33(taskRun2);
                    }
                });
                runAssembly3.setSmsLogin(androidSmsLogin);
            }
            Application application7 = taskRun2.getService().getApplication();
            Intrinsics.checkNotNull(application7, str);
            callPort = ((MikaApp) application7).getCallPort();
            if (taskRun2.getConditionCheck$app_release()) {
                callPort = null;
            } else {
                application = taskRun2.getService().getApplication();
                Intrinsics.checkNotNull(application, str);
                if (!((MikaApp) application).getCalls().getSettings().getState().getValue().getEnabled()) {
                    callPort = null;
                }
            }
            if (FeatureFlags.INSTANCE.get(taskRun2.getService()).selfConfig()) {
                selfConfigImpl = new SelfConfigImpl(FeatureFlags.INSTANCE.get(taskRun2.getService()));
            } else {
                selfConfigImpl = null;
            }
            boolean inlineScreen = speedFlags.getInlineScreen();
            boolean inlineScreen2 = speedFlags.getInlineScreen();
            boolean adaptiveVision = speedFlags.getAdaptiveVision();
            boolean deepLinks = speedFlags.getDeepLinks();
            if (memoryStore3 != null) {
                profileStoreProfile = taskRun2.getMemoryRuntime().profile();
            } else {
                profileStoreProfile = null;
            }
            String conversationId = taskRun2.getConversationId();
            if (lazyWebPort2 != null) {
                function1 = new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunToolStageKt.assembleTools$lambda$37$lambda$36(taskRun2, (String) obj2);
                    }
                };
            } else {
                function1 = null;
            }
            AndroidSandbox sandbox$app_release = taskRun2.getSandbox$app_release();
            if (deviceWorkspaceImports == null && FeatureFlags.INSTANCE.get(taskRun2.getService()).deviceFiles()) {
                androidDeviceFiles = new AndroidDeviceFiles(taskRun2.getPhoneServices().getHub(), DeviceDirectoryStore.INSTANCE.get(taskRun2.getService()), deviceWorkspaceImports);
            } else {
                androidDeviceFiles = null;
            }
            if (deviceWorkspaceImports != null || grantedFolderFiles == null) {
                folderFileImporter = null;
            } else {
                folderFileImporter = new FolderFileImporter() { // from class: com.wangzan101.mika.task.RunToolStageKt$assembleTools$tools$6

                    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunToolStageKt$assembleTools$tools$6$1, reason: invalid class name */
                    /* JADX INFO: compiled from: RunToolStage.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, InputStream> {
                        AnonymousClass1(Object obj) {
                            super(1, obj, GrantedFolderFiles.class, "openForImport", "openForImport(Ljava/lang/String;)Ljava/io/InputStream;", 0);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final InputStream invoke(String p0) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                            return ((GrantedFolderFiles) this.receiver).openForImport(p0);
                        }
                    }

                    @Override // com.wangzan101.mika.core.cap.sandbox.FolderFileImporter
                    public final Object importFile(String str6, String str7, Continuation<? super DeviceFileImport> continuation2) {
                        return deviceWorkspaceImports.fromFolder(str6, str7, new AnonymousClass1(grantedFolderFiles), continuation2);
                    }
                };
            }
            AndroidAudioPort audioPort$app_release = taskRun2.getAudioPort$app_release();
            AndroidImagePort imagePort$app_release = taskRun2.getImagePort$app_release();
            boolean saveEnabled = taskRun2.getImageSettings$app_release().getState().getValue().getSaveEnabled();
            boolean askBeforeSave = taskRun2.getImageSettings$app_release().getState().getValue().getAskBeforeSave();
            int maxPerTask = taskRun2.getImageSettings$app_release().getState().getValue().getMaxPerTask();
            PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(taskRun2) { // from class: com.wangzan101.mika.task.RunToolStageKt$assembleTools$tools$7
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((TaskRun) this.receiver).getTranscribePort$app_release();
                }
            };
            boolean saveEnabled2 = taskRun2.getAudioSettings$app_release().getState().getValue().getSaveEnabled();
            boolean askBeforeSave2 = taskRun2.getAudioSettings$app_release().getState().getValue().getAskBeforeSave();
            boolean speakTool = taskRun2.getAudioSettings$app_release().getState().getValue().getSpeakTool();
            BitmapImageOps bitmapImageOps = BitmapImageOps.INSTANCE;
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
                function2 = new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunToolStageKt.assembleTools$lambda$38(taskRun2, (TriggerDefinition) obj2);
                    }
                };
            } else {
                function2 = null;
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
                localScheduleAdmin = new LocalScheduleAdmin(taskRun2.getService());
            } else {
                localScheduleAdmin = null;
            }
            PersonalSkillFiles personalSkillFilesSkills = taskRun2.getMemoryRuntime().skills();
            AndroidSmsLogin androidSmsLogin2 = androidSmsLogin;
            AndroidDeviceFiles androidDeviceFiles2 = androidDeviceFiles;
            RunRecords erVar = new RunStore(taskRun2.getService(), 0, 2, null).reader();
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || taskRun2.getConditionCheck$app_release() || !FeatureFlags.INSTANCE.get(taskRun2.getService()).proactive()) {
                noticeSource = null;
            } else {
                Application application8 = taskRun2.getService().getApplication();
                Intrinsics.checkNotNull(application8, str);
                noticeSource = ((MikaApp) application8).getProactive().noticeSource();
            }
            if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui || taskRun2.getConditionCheck$app_release() || !WechatOwnerCapabilityKt.explicitWechatOwnerRequest(taskRun2.getGoal())) {
                androidWechatOwnerPort = null;
            } else {
                Application application9 = taskRun2.getService().getApplication();
                Intrinsics.checkNotNull(application9, str);
                androidWechatOwnerPort = new AndroidWechatOwnerPort((MikaApp) application9, taskRun2.getKey());
            }
            List<McpConnection> listMcpEndpoints$app_release = taskRun2.mcpEndpoints$app_release();
            WebSearch webSearchService = WebSearchSettings.INSTANCE.get(taskRun2.getService()).service();
            root = taskRun2.getPhoneServices().getShellManager().getRoot();
            if (taskRun2.getConditionCheck$app_release() || !root.commandsAllowed()) {
                root = null;
            }
            if (root != null) {
                rootCommands = new RootCommands(new RunToolStageKt$assembleTools$tools$10$1(RootShell.INSTANCE), new RunToolStageKt$assembleTools$tools$10$2(root), new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunToolStageKt.assembleTools$lambda$41$lambda$40(root, (SuAnswer) obj2);
                    }
                });
            } else {
                rootCommands = null;
            }
            if (androidSelfPort == 0 && FeatureFlags.INSTANCE.get(taskRun2.getService()).selfOperate()) {
                androidSelfPort2 = androidSelfPort;
            } else {
                androidSelfPort2 = null;
            }
            final AppPacePlan appPacePlan4 = pace;
            ToolDispatcher toolDispatcher = TaskToolsKt.toolDispatcher$default(smsPrivateScreen, vision2, guideCatalog, true, visionService, lazyWebPort2, function1, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$43();
                }
            }, null, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$44();
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$45(appPacePlan4);
                }
            }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$46(appPacePlan4, (String) obj2);
                }
            }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(RunToolStageKt.assembleTools$lambda$47(appPacePlan4, (String) obj2));
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$48();
                }
            }, inlineScreen, inlineScreen2, adaptiveVision, deepLinks, memoryStore3, profileStoreProfile, userUtterances, conversationId, sandbox$app_release, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$49(taskRun2);
                }
            }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$50(taskRun2, (String) obj2);
                }
            }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$51(taskRun2, (String) obj2);
                }
            }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RunToolStageKt.assembleTools$lambda$52(taskRun2);
                }
            }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$53(taskRun2, (String) obj2);
                }
            }, jSandboxBudgetMinutes, bitmapImageOps, runSpec, listMcpEndpoints$app_release, function2, localScheduleAdmin, childAgentRunner, userScreenSource, personalSkillFilesSkills, selfConfigImpl, erVar, audioPort$app_release, saveEnabled2, askBeforeSave2, speakTool, null, propertyReference0Impl, imagePort$app_release, saveEnabled, askBeforeSave, maxPerTask, rootCommands, webSearchService, androidSelfPort, androidSelfPort2, callPort, androidSmsLogin2, taskMemoryStore, noticeSource, androidDeviceFiles2, androidWechatOwnerPort, list2, pluginScriptRunner2, new File(taskRun2.getService().getCacheDir(), "plugin-args"), folderFileImporter, 256, 2048, null);
            RunAssembly runAssembly13 = runAssembly5;
            runAssembly13.setDispatcher(toolDispatcher);
            toolDispatcher.setManualControl(taskRun2.getManualControl());
            taskRun2.setManualTargetNow$app_release(new AnonymousClass4(taskRun2, runAssembly12, appAccessScreenPort, runAssembly13, runAssembly6, null));
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass5(taskRun2, null), 3, null);
            return new RunTools(runApprovalStart, pluginPromptHook, toolDispatcher);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        TaskRun taskRun5 = (TaskRun) anonymousClass2.L$27;
        RunSpec runSpec4 = (RunSpec) anonymousClass2.L$26;
        String str6 = (String) anonymousClass2.L$25;
        String str7 = (String) anonymousClass2.L$24;
        userScreenSource2 = (UserScreenSource) anonymousClass2.L$23;
        runSink = (RunSink) anonymousClass2.L$22;
        guideCatalog2 = (GuideCatalog) anonymousClass2.L$21;
        userUtterances2 = (UserUtterances) anonymousClass2.L$20;
        taskMemoryStore2 = (TaskMemoryStore) anonymousClass2.L$19;
        memoryStore2 = (MemoryStore) anonymousClass2.L$18;
        speedFlags2 = (SpeedFlags) anonymousClass2.L$17;
        SmsPrivateScreen smsPrivateScreen3 = (SmsPrivateScreen) anonymousClass2.L$16;
        AppAccessScreenPort appAccessScreenPort2 = (AppAccessScreenPort) anonymousClass2.L$15;
        AppPacePlan appPacePlan5 = (AppPacePlan) anonymousClass2.L$14;
        DisplayMetrics displayMetrics3 = (DisplayMetrics) anonymousClass2.L$13;
        AppAccessStore appAccessStore2 = (AppAccessStore) anonymousClass2.L$12;
        List<ChatModel> list3 = (List) anonymousClass2.L$11;
        ChatModel chatModel4 = (ChatModel) anonymousClass2.L$10;
        ChatModel chatModel5 = (ChatModel) anonymousClass2.L$9;
        CoroutineScope coroutineScope2 = (CoroutineScope) anonymousClass2.L$8;
        approvalControl2 = (ApprovalControl) anonymousClass2.L$7;
        runAssembly10 = (RunAssembly) anonymousClass2.L$6;
        runAssembly8 = (RunAssembly) anonymousClass2.L$5;
        runAssembly6 = (RunAssembly) anonymousClass2.L$4;
        runAssembly9 = (RunAssembly) anonymousClass2.L$3;
        lazyWebPort2 = (LazyWebPort) anonymousClass2.L$2;
        RunAssembly runAssembly14 = (RunAssembly) anonymousClass2.L$1;
        taskRun2 = (TaskRun) anonymousClass2.L$0;
        ResultKt.throwOnFailure(obj);
        displayMetrics2 = displayMetrics3;
        list = list3;
        runSpec2 = runSpec4;
        str5 = str6;
        str4 = str7;
        appAccessScreenPort = appAccessScreenPort2;
        smsPrivateScreen = smsPrivateScreen3;
        appPacePlan = appPacePlan5;
        appAccessStore = appAccessStore2;
        model = chatModel5;
        side = coroutineScope2;
        runAssembly7 = runAssembly14;
        objConnectionsFor$default = obj;
        taskRun3 = taskRun5;
        chatModel = chatModel4;
        taskRun3.setMcpConnections$app_release((McpConnections) objConnectionsFor$default);
        McpConnections mcpConnections = taskRun2.getMcpConnections();
        if (mcpConnections == null || (failures = mcpConnections.getFailures()) == null) {
            runAssembly11 = runAssembly7;
            chatModel2 = chatModel;
            appPacePlan2 = appPacePlan;
            str = r14;
        } else {
            if (failures.isEmpty()) {
                failures = null;
            }
            if (failures != null) {
                Application application10 = taskRun2.getService().getApplication();
                runAssembly11 = runAssembly7;
                str = "null cannot be cast to non-null type com.wangzan101.mika.MikaApp";
                Intrinsics.checkNotNull(application10, str);
                List<McpServerConfig> value = ((MikaApp) application10).getMcpServers().getServers().getValue();
                chatModel2 = chatModel;
                appPacePlan2 = appPacePlan;
                final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(value, 10)), 16));
                Iterator it = value.iterator();
                while (it.hasNext()) {
                    McpServerConfig mcpServerConfig = (McpServerConfig) it.next();
                    Iterator it2 = it;
                    Pair pair = TuplesKt.to(mcpServerConfig.getId(), mcpServerConfig.getName());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    it = it2;
                }
                TaskState value2 = taskRun2.getRunState().get_state$app_release().getValue();
                TaskState.Running running = value2 instanceof TaskState.Running ? (TaskState.Running) value2 : null;
                if (running != null) {
                    taskRun2.publish$app_release(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : UiTextKt.tr(R.string.mcp_servers_run_failed, CollectionsKt.joinToString$default(failures, ", ", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RunToolStageKt.assembleTools$lambda$12$lambda$11$lambda$10(linkedHashMap, (Pair) obj2);
                        }
                    }, 30, null)), (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : null));
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                runAssembly11 = runAssembly7;
                chatModel2 = chatModel;
                appPacePlan2 = appPacePlan;
                str = r14;
            }
        }
        runAssembly4 = runAssembly11;
        userScreenSource = userScreenSource2;
        userUtterances = userUtterances2;
        taskMemoryStore = taskMemoryStore2;
        memoryStore = memoryStore2;
        speedFlags = speedFlags2;
        approvalControl = approvalControl2;
        runAssembly2 = runAssembly10;
        runAssembly5 = runAssembly8;
        runAssembly3 = runAssembly9;
        visionFallbacks = list;
        str2 = str4;
        str3 = str5;
        runSpec = runSpec2;
        displayMetrics = displayMetrics2;
        vision = chatModel2;
        guideCatalog = guideCatalog2;
        pace = appPacePlan2;
        CoroutineScope coroutineScope3 = side;
        RunAssembly runAssembly15 = runAssembly4;
        if (taskRun2.getProvenance().getOrigin() != RunOrigin.Mcp) {
            z = true;
        } else {
            z = true;
        }
        final RunApproval runApprovalStart2 = approvalControl.start(z);
        runAssembly2.setApproval(runApprovalStart2);
        PluginScriptRunner pluginScriptRunner3 = new PluginScriptRunner(null, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$14(taskRun2);
            }
        }, 1, null);
        Application application11 = taskRun2.getService().getApplication();
        Intrinsics.checkNotNull(application11, str);
        List<PluginToolSpec> list4 = ((MikaApp) application11).getPlugins().toolSpecs();
        Application application12 = taskRun2.getService().getApplication();
        Intrinsics.checkNotNull(application12, str);
        PluginScriptRunner pluginScriptRunner4 = pluginScriptRunner3;
        final PluginPromptHook pluginPromptHook2 = new PluginPromptHook(((MikaApp) application12).getPlugins(), pluginScriptRunner4, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return model.getModel();
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$16(taskRun2);
            }
        }, 0L, 16, null);
        memoryStore3 = memoryStore;
        final long jSandboxBudgetMinutes2 = ((long) FeatureFlags.INSTANCE.get(taskRun2.getService()).sandboxBudgetMinutes()) * 60000;
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            childAgentRunner = null;
        } else {
            childAgentRunner = null;
        }
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            androidSelfPort = null;
        } else {
            androidSelfPort = null;
        }
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            deviceWorkspaceImports = null;
        } else {
            deviceWorkspaceImports = null;
        }
        folderFiles = taskRun2.getSandbox$app_release().getFolderFiles();
        if (folderFiles instanceof GrantedFolderFiles) {
            grantedFolderFiles = (GrantedFolderFiles) folderFiles;
        } else {
            grantedFolderFiles = null;
        }
        boolean vision3 = model.getCapabilities().getVision();
        if (vision != null) {
            visionService = new VisionService(vision, BitmapImageOps.INSTANCE, visionFallbacks, new Function3() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return RunToolStageKt.assembleTools$lambda$32$lambda$31(runSink, (ChatModel) obj2, (ChatModel) obj3, (ModelError) obj4);
                }
            });
        } else {
            visionService = null;
        }
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            androidSmsLogin = null;
        } else {
            androidSmsLogin = null;
        }
        Application application13 = taskRun2.getService().getApplication();
        Intrinsics.checkNotNull(application13, str);
        callPort = ((MikaApp) application13).getCallPort();
        if (taskRun2.getConditionCheck$app_release()) {
            application = taskRun2.getService().getApplication();
            Intrinsics.checkNotNull(application, str);
            if (!((MikaApp) application).getCalls().getSettings().getState().getValue().getEnabled()) {
                callPort = null;
            }
        } else {
            callPort = null;
        }
        if (FeatureFlags.INSTANCE.get(taskRun2.getService()).selfConfig()) {
            selfConfigImpl = new SelfConfigImpl(FeatureFlags.INSTANCE.get(taskRun2.getService()));
        } else {
            selfConfigImpl = null;
        }
        boolean inlineScreen3 = speedFlags.getInlineScreen();
        boolean inlineScreen4 = speedFlags.getInlineScreen();
        boolean adaptiveVision2 = speedFlags.getAdaptiveVision();
        boolean deepLinks2 = speedFlags.getDeepLinks();
        if (memoryStore3 != null) {
            profileStoreProfile = taskRun2.getMemoryRuntime().profile();
        } else {
            profileStoreProfile = null;
        }
        String conversationId2 = taskRun2.getConversationId();
        if (lazyWebPort2 != null) {
            function1 = new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$37$lambda$36(taskRun2, (String) obj2);
                }
            };
        } else {
            function1 = null;
        }
        AndroidSandbox sandbox$app_release2 = taskRun2.getSandbox$app_release();
        if (deviceWorkspaceImports == null) {
            androidDeviceFiles = null;
        } else {
            androidDeviceFiles = null;
        }
        if (deviceWorkspaceImports != null) {
            folderFileImporter = null;
        } else {
            folderFileImporter = null;
        }
        AndroidAudioPort audioPort$app_release2 = taskRun2.getAudioPort$app_release();
        AndroidImagePort imagePort$app_release2 = taskRun2.getImagePort$app_release();
        boolean saveEnabled3 = taskRun2.getImageSettings$app_release().getState().getValue().getSaveEnabled();
        boolean askBeforeSave3 = taskRun2.getImageSettings$app_release().getState().getValue().getAskBeforeSave();
        int maxPerTask2 = taskRun2.getImageSettings$app_release().getState().getValue().getMaxPerTask();
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(taskRun2) { // from class: com.wangzan101.mika.task.RunToolStageKt$assembleTools$tools$7
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((TaskRun) this.receiver).getTranscribePort$app_release();
            }
        };
        boolean saveEnabled4 = taskRun2.getAudioSettings$app_release().getState().getValue().getSaveEnabled();
        boolean askBeforeSave4 = taskRun2.getAudioSettings$app_release().getState().getValue().getAskBeforeSave();
        boolean speakTool2 = taskRun2.getAudioSettings$app_release().getState().getValue().getSpeakTool();
        BitmapImageOps bitmapImageOps2 = BitmapImageOps.INSTANCE;
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            function2 = new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$38(taskRun2, (TriggerDefinition) obj2);
                }
            };
        } else {
            function2 = null;
        }
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            localScheduleAdmin = new LocalScheduleAdmin(taskRun2.getService());
        } else {
            localScheduleAdmin = null;
        }
        PersonalSkillFiles personalSkillFilesSkills2 = taskRun2.getMemoryRuntime().skills();
        AndroidSmsLogin androidSmsLogin3 = androidSmsLogin;
        AndroidDeviceFiles androidDeviceFiles3 = androidDeviceFiles;
        RunRecords erVar2 = new RunStore(taskRun2.getService(), 0, 2, null).reader();
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            noticeSource = null;
        } else {
            noticeSource = null;
        }
        if (taskRun2.getProvenance().getOrigin() == RunOrigin.Ui) {
            androidWechatOwnerPort = null;
        } else {
            androidWechatOwnerPort = null;
        }
        List<McpConnection> listMcpEndpoints$app_release2 = taskRun2.mcpEndpoints$app_release();
        WebSearch webSearchService2 = WebSearchSettings.INSTANCE.get(taskRun2.getService()).service();
        root = taskRun2.getPhoneServices().getShellManager().getRoot();
        if (taskRun2.getConditionCheck$app_release()) {
            root = null;
        } else {
            root = null;
        }
        if (root != null) {
            rootCommands = new RootCommands(new RunToolStageKt$assembleTools$tools$10$1(RootShell.INSTANCE), new RunToolStageKt$assembleTools$tools$10$2(root), new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunToolStageKt.assembleTools$lambda$41$lambda$40(root, (SuAnswer) obj2);
                }
            });
        } else {
            rootCommands = null;
        }
        if (androidSelfPort == 0) {
            androidSelfPort2 = null;
        } else {
            androidSelfPort2 = null;
        }
        final AppPacePlan appPacePlan6 = pace;
        ToolDispatcher toolDispatcher2 = TaskToolsKt.toolDispatcher$default(smsPrivateScreen, vision3, guideCatalog, true, visionService, lazyWebPort2, function1, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$43();
            }
        }, null, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$44();
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$45(appPacePlan6);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RunToolStageKt.assembleTools$lambda$46(appPacePlan6, (String) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(RunToolStageKt.assembleTools$lambda$47(appPacePlan6, (String) obj2));
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$48();
            }
        }, inlineScreen3, inlineScreen4, adaptiveVision2, deepLinks2, memoryStore3, profileStoreProfile, userUtterances, conversationId2, sandbox$app_release2, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$49(taskRun2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RunToolStageKt.assembleTools$lambda$50(taskRun2, (String) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RunToolStageKt.assembleTools$lambda$51(taskRun2, (String) obj2);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$52(taskRun2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return RunToolStageKt.assembleTools$lambda$53(taskRun2, (String) obj2);
            }
        }, jSandboxBudgetMinutes2, bitmapImageOps2, runSpec, listMcpEndpoints$app_release2, function2, localScheduleAdmin, childAgentRunner, userScreenSource, personalSkillFilesSkills2, selfConfigImpl, erVar2, audioPort$app_release2, saveEnabled4, askBeforeSave4, speakTool2, null, propertyReference0Impl2, imagePort$app_release2, saveEnabled3, askBeforeSave3, maxPerTask2, rootCommands, webSearchService2, androidSelfPort, androidSelfPort2, callPort, androidSmsLogin3, taskMemoryStore, noticeSource, androidDeviceFiles3, androidWechatOwnerPort, list4, pluginScriptRunner4, new File(taskRun2.getService().getCacheDir(), "plugin-args"), folderFileImporter, 256, 2048, null);
        RunAssembly runAssembly16 = runAssembly5;
        runAssembly16.setDispatcher(toolDispatcher2);
        toolDispatcher2.setManualControl(taskRun2.getManualControl());
        taskRun2.setManualTargetNow$app_release(new AnonymousClass4(taskRun2, runAssembly15, appAccessScreenPort, runAssembly16, runAssembly6, null));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope3, null, null, new AnonymousClass5(taskRun2, null), 3, null);
        return new RunTools(runApprovalStart2, pluginPromptHook2, toolDispatcher2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebStack assembleTools$lambda$2(RunAssembly runAssembly) {
        return runAssembly.getWebStack();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDispatcher assembleTools$lambda$4(RunAssembly runAssembly) {
        return runAssembly.getDispatcher();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence assembleTools$lambda$12$lambda$11$lambda$10(Map map, Pair f) {
        Intrinsics.checkNotNullParameter(f, "f");
        Object first = (String) map.get(f.getFirst());
        if (first == null) {
            first = f.getFirst();
        }
        return (CharSequence) first;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map assembleTools$lambda$14(TaskRun taskRun) {
        return EnvVarStore.INSTANCE.get(taskRun.getService()).all();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map assembleTools$lambda$16(TaskRun taskRun) {
        return EnvVarStore.INSTANCE.get(taskRun.getService()).all();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentLoop assembleTools$lambda$25(final TaskRun taskRun, DisplayMetrics displayMetrics, LazyWebPort lazyWebPort, ChatModel chatModel, SpeedFlags speedFlags, SmsPrivateScreen smsPrivateScreen, long j, RunApproval runApproval, String str, String str2, final GuideCatalog guideCatalog, final AppPacePlan appPacePlan, PluginPromptHook pluginPromptHook, RunSpec childSpec, ResourceScope childResources) {
        Intrinsics.checkNotNullParameter(childSpec, "childSpec");
        Intrinsics.checkNotNullParameter(childResources, "childResources");
        LazyWebPort lazyWebPortChildPort$app_release = childSpec.getParallelChild() ? WebStack.INSTANCE.childPort$app_release(taskRun.getService(), childSpec.m7864getIda2qh2mg(), displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.densityDpi, childResources, (64 & 64) != 0 ? CollectionsKt.emptyList() : null) : lazyWebPort;
        boolean vision = chatModel.getCapabilities().getVision();
        AndroidSandbox sandbox$app_release = taskRun.getSandbox$app_release();
        ToolDispatcher toolDispatcher = TaskToolsKt.toolDispatcher$default(smsPrivateScreen, vision, null, false, null, lazyWebPortChildPort$app_release, null, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$25$lambda$17();
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunToolStageKt.assembleTools$lambda$25$lambda$18(guideCatalog, (String) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$25$lambda$19();
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$25$lambda$20(appPacePlan);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunToolStageKt.assembleTools$lambda$25$lambda$21(appPacePlan, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RunToolStageKt.assembleTools$lambda$25$lambda$22(appPacePlan, (String) obj));
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$25$lambda$23();
            }
        }, false, speedFlags.getInlineScreen(), speedFlags.getAdaptiveVision(), false, null, null, null, taskRun.getConversationId(), sandbox$app_release, new Function0() { // from class: com.wangzan101.mika.task.RunToolStageKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RunToolStageKt.assembleTools$lambda$25$lambda$24(taskRun);
            }
        }, null, null, null, null, j, null, childSpec, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, false, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1356971940, Integer.MAX_VALUE, null);
        toolDispatcher.setManualControl(taskRun.getManualControl());
        Integer stepBudget = childSpec.getStepBudget();
        return new AgentLoop(chatModel, toolDispatcher, str, stepBudget != null ? stepBudget.intValue() : Integer.MAX_VALUE, null, null, null, null, null, null, runApproval.gate(), runApproval, null, null, 0L, null, speedFlags, null, null, null, null, null, null, false, null, null, null, null, null, null, runApproval.getStartedAutonomous(), null, null, false, null, false, OutwardPacing.Companion.human$default(OutwardPacing.INSTANCE, null, null, 3, null), null, null, null, new RunToolStageKt$assembleTools$childRunner$1$1(pluginPromptHook, null), str2, null, -1073810448, 1255, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagePacing assembleTools$lambda$25$lambda$17() {
        return PagePacing.Companion.human$default(PagePacing.INSTANCE, null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace assembleTools$lambda$25$lambda$18(GuideCatalog guideCatalog, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.INSTANCE.of(guideCatalog.sitePace(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdleScroll assembleTools$lambda$25$lambda$19() {
        return new IdleScroll(Random.INSTANCE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppPacing assembleTools$lambda$25$lambda$20(AppPacePlan appPacePlan) {
        return AppPacePlan.appPacing$default(appPacePlan, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppTempo assembleTools$lambda$25$lambda$21(AppPacePlan appPacePlan, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return appPacePlan.of(it).getTempo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleTools$lambda$25$lambda$22(AppPacePlan appPacePlan, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return appPacePlan.capped(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdleScroll assembleTools$lambda$25$lambda$23() {
        return new IdleScroll(Random.INSTANCE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assembleTools$lambda$25$lambda$24(TaskRun taskRun) {
        return taskRun.getWorkspaceKey$app_release().getWire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey assembleTools$lambda$28(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskRun.getWorkspaceKey$app_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assembleTools$lambda$29(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskRun.getConversationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AttachmentLimits assembleTools$lambda$30(TaskRun taskRun) {
        return FeatureFlags.INSTANCE.get(taskRun.getService()).attachmentLimits();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$32$lambda$31(RunSink runSink, ChatModel from, ChatModel to, ModelError modelError) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(modelError, "<unused var>");
        runSink.event(new RunEvent.State(System.currentTimeMillis(), "vision_fallback", from.getModel() + " -> " + to.getModel()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidScreen assembleTools$lambda$33(TaskRun taskRun) {
        PhoneSide phone = taskRun.getPhone();
        if (phone != null) {
            return phone.getScreen();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagePacing assembleTools$lambda$43() {
        return PagePacing.Companion.human$default(PagePacing.INSTANCE, null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdleScroll assembleTools$lambda$44() {
        return new IdleScroll(Random.INSTANCE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppPacing assembleTools$lambda$45(AppPacePlan appPacePlan) {
        return AppPacePlan.appPacing$default(appPacePlan, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppTempo assembleTools$lambda$46(AppPacePlan appPacePlan, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return appPacePlan.of(it).getTempo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean assembleTools$lambda$47(AppPacePlan appPacePlan, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return appPacePlan.capped(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IdleScroll assembleTools$lambda$48() {
        return new IdleScroll(Random.INSTANCE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspacePathCheck assembleTools$lambda$37$lambda$36(TaskRun taskRun, String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return taskRun.getSandbox$app_release().uploadCheck(taskRun.getWorkspaceKey$app_release(), p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assembleTools$lambda$49(TaskRun taskRun) {
        return taskRun.getWorkspaceKey$app_release().getWire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$50(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        taskRun.getPhoneRuntime().sandboxNote(StatusCopy.INSTANCE.sandboxCommand(it, taskRun.getPhoneRuntime().sandboxOnline()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$51(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        taskRun.getPhoneRuntime().sandboxNote(StatusCopy.INSTANCE.sandboxProgress(it, taskRun.getPhoneRuntime().sandboxOnline()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$52(TaskRun taskRun) {
        taskRun.getPhoneRuntime().sandboxNote(StatusCopy.INSTANCE.getRUNTIME_PREPARING());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$53(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        taskRun.getPhoneRuntime().sandboxNote(StatusCopy.INSTANCE.sandboxScript(taskRun.getPhoneRuntime().sandboxOnline()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Scheduled assembleTools$lambda$38(TaskRun taskRun, TriggerDefinition trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return TriggerRuntime.schedule$default(TriggerRuntime.INSTANCE, taskRun.getService(), trigger, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assembleTools$lambda$41$lambda$40(RootControl rootControl, SuAnswer suAnswer) {
        if (suAnswer == null) {
            rootControl.suGone();
        } else {
            rootControl.commandsDenied(suAnswer);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunToolStageKt$assembleTools$4, reason: invalid class name */
    /* JADX INFO: compiled from: RunToolStage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/task/TaskRun$ManualTarget;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunToolStageKt$assembleTools$4", f = "RunToolStage.kt", i = {0, 0}, l = {226}, m = "invokeSuspend", n = {"frame", "display"}, s = {"L$0", "L$1"})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super TaskRun.ManualTarget>, Object> {
        final /* synthetic */ RunAssembly $a;
        final /* synthetic */ AppAccessScreenPort $accessedPhone;
        final /* synthetic */ RunAssembly $dispatcher$delegate;
        final /* synthetic */ TaskRun $this_assembleTools;
        final /* synthetic */ RunAssembly $webStack$delegate;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(TaskRun taskRun, RunAssembly runAssembly, AppAccessScreenPort appAccessScreenPort, RunAssembly runAssembly2, RunAssembly runAssembly3, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$this_assembleTools = taskRun;
            this.$a = runAssembly;
            this.$accessedPhone = appAccessScreenPort;
            this.$dispatcher$delegate = runAssembly2;
            this.$webStack$delegate = runAssembly3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$this_assembleTools, this.$a, this.$accessedPhone, this.$dispatcher$delegate, this.$webStack$delegate, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super TaskRun.ManualTarget> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            Takeover takeover;
            Bitmap value;
            AgentDisplay current;
            AgentDisplay agentDisplay;
            WebTab webTabCurrent;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$this_assembleTools.getStopPressed() || (job = this.$this_assembleTools.getJob()) == null || !job.isActive() || (((takeover = this.$this_assembleTools.getTakeover()) != null && takeover.getHandedOver()) || (value = this.$this_assembleTools.getRunState().get_frames$app_release().getValue()) == null)) {
                    return null;
                }
                ToolDispatcher toolDispatcherAssembleTools$lambda$4 = RunToolStageKt.assembleTools$lambda$4(this.$dispatcher$delegate);
                if (Intrinsics.areEqual(toolDispatcherAssembleTools$lambda$4 != null ? toolDispatcherAssembleTools$lambda$4.getSurface() : null, "web")) {
                    WebStack webStackAssembleTools$lambda$2 = RunToolStageKt.assembleTools$lambda$2(this.$webStack$delegate);
                    if (webStackAssembleTools$lambda$2 == null || (webTabCurrent = webStackAssembleTools$lambda$2.getPool().current(this.$this_assembleTools.getKey())) == null || !this.$this_assembleTools.getRunState().get_webOpen$app_release().getValue().booleanValue() || webStackAssembleTools$lambda$2.getHandedOver() || webStackAssembleTools$lambda$2.getOnBorrowedTab()) {
                        return null;
                    }
                    return new TaskRun.ManualTarget(webStackAssembleTools$lambda$2.getScreen(), "web:" + webTabCurrent.getId(), value.getWidth(), value.getHeight(), webStackAssembleTools$lambda$2.getHost().getWidth(), webStackAssembleTools$lambda$2.getHost().getHeight());
                }
                PhoneSide phone = this.$this_assembleTools.getPhone();
                if (phone != null && (current = phone.getDisplay().getCurrent()) != null && !this.$this_assembleTools.getRunState().get_webOpen$app_release().getValue().booleanValue()) {
                    this.L$0 = value;
                    this.L$1 = current;
                    this.label = 1;
                    Object objPreviewAllowed = this.$a.previewAllowed(this);
                    if (objPreviewAllowed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    agentDisplay = current;
                    obj = objPreviewAllowed;
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            agentDisplay = (AgentDisplay) this.L$1;
            value = (Bitmap) this.L$0;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                return new TaskRun.ManualTarget(this.$accessedPhone, "phone:" + agentDisplay.getDisplayId(), value.getWidth(), value.getHeight(), agentDisplay.getWidth(), agentDisplay.getHeight());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunToolStageKt$assembleTools$5, reason: invalid class name */
    /* JADX INFO: compiled from: RunToolStage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunToolStageKt$assembleTools$5", f = "RunToolStage.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TaskRun $this_assembleTools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(TaskRun taskRun, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$this_assembleTools = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$this_assembleTools, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ManualControl.State> state = this.$this_assembleTools.getManualControl().getState();
                final TaskRun taskRun = this.$this_assembleTools;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.task.RunToolStageKt.assembleTools.5.1
                    public final Object emit(ManualControl.State state2, Continuation<? super Unit> continuation) {
                        StateFlow<TaskState> state3;
                        TaskState value;
                        AgentLoop loop = taskRun.getLoop();
                        if (loop != null && (state3 = loop.getState()) != null && (value = state3.getValue()) != null) {
                            taskRun.publish$app_release(value);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ManualControl.State) obj2, (Continuation<? super Unit>) continuation);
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
}
