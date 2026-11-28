package com.wangzan101.mika.core.general;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.user.ScreenLine;
import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.core.screen.user.UserScreenPrompt;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.tool.AgentTool;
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
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.time.ZoneId;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ViewUserScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020%J&\u0010&\u001a\u0004\u0018\u0001H'\"\u0004\b\u0000\u0010'2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H'0)H\u0082\b¢\u0006\u0002\u0010*R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/general/ViewUserScreen;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "concurrency", "Lcom/wangzan101/mika/core/tool/Concurrency;", "getConcurrency", "()Lcom/wangzan101/mika/core/tool/Concurrency;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "ROLE", "", "getROLE", "()Ljava/lang/String;", "ROLE$delegate", "Lkotlin/Lazy;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "textOf", "screen", "Lcom/wangzan101/mika/core/screen/user/UserScreen;", "read", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewUserScreen implements AgentTool {
    public static final ViewUserScreen INSTANCE = new ViewUserScreen();
    private static final Verb verb = Verb.ViewUserScreen;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef(ViewUserScreenKt.VIEW_USER_SCREEN, Prompts.INSTANCE.tool(ViewUserScreenKt.VIEW_USER_SCREEN, new Pair[0]), MapsKt.mapOf(TuplesKt.to("id", ToolDefKt.str$default("The screen's id, as given with the screen (Screen id) or in the earlier turns.", null, 2, null)), TuplesKt.to("question", ToolDefKt.str$default("What you want to know about it, 1-300 characters. Needed when you cannot see images: the vision model answers it from the screenshot.", null, 2, null))), CollectionsKt.listOf("id"));

    /* JADX INFO: renamed from: ROLE$delegate, reason: from kotlin metadata */
    private static final Lazy ROLE = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ViewUserScreen.ROLE_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.ViewUserScreen$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewUserScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.ViewUserScreen", f = "ViewUserScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {59, VoiceCallTone.TONE_MS, 68}, m = "execute", n = {"ctx", "id", "question", TaskService.EXTRA_SOURCE, "ctx", "id", "question", "screen", "zone", "id", "question", "screen", "zone", "png", "vision", "sees"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ViewUserScreen.this.execute(null, null, this);
        }
    }

    private ViewUserScreen() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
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
    public Concurrency getConcurrency() {
        return concurrency;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ROLE_delegate$lambda$0() {
        return Prompts.INSTANCE.role("user_screen");
    }

    private final String getROLE() {
        return (String) ROLE.getValue();
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        RunSpec runSpec;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (ctx.getConfig().getUserScreens() == null || (runSpec = ctx.getConfig().getRunSpec()) == null) {
            return false;
        }
        if (!UserScreenMessage.INSTANCE.has(runSpec.getGoal())) {
            List<Turn> priorTurns = runSpec.getPriorTurns();
            if ((priorTurns instanceof Collection) && priorTurns.isEmpty()) {
                return false;
            }
            for (Turn turn : priorTurns) {
                if (!UserScreenMessage.INSTANCE.has(turn.getUserText())) {
                    List<String> steers = turn.getSteers();
                    UserScreenMessage userScreenMessage = UserScreenMessage.INSTANCE;
                    if (!(steers instanceof Collection) || !steers.isEmpty()) {
                        Iterator<T> it = steers.iterator();
                        while (it.hasNext()) {
                            if (userScreenMessage.has((String) it.next())) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:83:0x01de  */
    /* JADX WARN: Code duplicated, block: B:86:0x0214  */
    /* JADX WARN: Code duplicated, block: B:87:0x021d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0240  */
    /* JADX WARN: Code duplicated, block: B:91:0x0248  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String string;
        String string2;
        UserScreenSource userScreens;
        ToolContext toolContext2;
        ToolContext toolContext3;
        ToolContext toolContext4;
        final String str;
        String str2;
        final UserScreen userScreen;
        ZoneId zoneId;
        byte[] bArr;
        ZoneId zoneId2;
        String str3;
        UserScreen userScreen2;
        int i;
        VisionService vision;
        byte[] bArr2;
        final String str4;
        UserScreen userScreen3;
        final VisionService visionService;
        int i2;
        String str5;
        String str6;
        int i3;
        String str7;
        VisionService visionService2;
        int i4;
        VisionService visionService3;
        String str8;
        final boolean z;
        String packageName;
        Place placeApp;
        List listEmptyList;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        try {
            try {
                try {
                    if (i5 == 0) {
                        ResultKt.throwOnFailure(obj);
                        String strStr$default = Args.str$default(args, "id", 0, 64, 2, null);
                        Intrinsics.checkNotNull(strStr$default);
                        string = StringsKt.trim((CharSequence) strStr$default).toString();
                        String strStr$default2 = Args.str$default(args, "question", 0, 300, 2, null);
                        string2 = strStr$default2 != null ? StringsKt.trim((CharSequence) strStr$default2).toString() : null;
                        userScreens = toolContext.getConfig().getUserScreens();
                        Intrinsics.checkNotNull(userScreens);
                        toolContext2 = toolContext;
                        try {
                            anonymousClass1.L$0 = toolContext2;
                            anonymousClass1.L$1 = string;
                            anonymousClass1.L$2 = string2;
                            anonymousClass1.L$3 = userScreens;
                            anonymousClass1.label = 1;
                            Object objScreen = userScreens.screen(string, anonymousClass1);
                            if (objScreen == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            toolContext3 = toolContext2;
                            obj = objScreen;
                        } catch (Exception unused) {
                            toolContext4 = toolContext2;
                            str = string;
                            str2 = string2;
                            userScreen = null;
                        }
                    } else {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i3 = anonymousClass1.I$0;
                                visionService2 = (VisionService) anonymousClass1.L$5;
                                bArr2 = (byte[]) anonymousClass1.L$4;
                                zoneId2 = (ZoneId) anonymousClass1.L$3;
                                userScreen2 = (UserScreen) anonymousClass1.L$2;
                                str7 = (String) anonymousClass1.L$1;
                                str6 = (String) anonymousClass1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    str5 = (String) obj;
                                    i4 = i3;
                                    visionService3 = visionService2;
                                    str8 = str7;
                                } catch (Exception unused2) {
                                    i4 = i3;
                                    visionService3 = visionService2;
                                    str8 = str7;
                                    str5 = null;
                                }
                                str = str6;
                                str4 = str8;
                                userScreen3 = userScreen2;
                                visionService = visionService3;
                                i2 = i4;
                                final String str9 = str;
                                final ZoneId zoneId3 = zoneId2;
                                final String strTextOf = textOf(userScreen3);
                                if (i2 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                final UserScreen userScreen4 = userScreen3;
                                final String str10 = str5;
                                final byte[] bArr3 = bArr2;
                                JsonObject jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return ViewUserScreen.execute$lambda$8(str9, userScreen4, zoneId3, strTextOf, z, str10, bArr3, visionService, str4, (JsonObjectBuilder) obj2);
                                    }
                                });
                                ObsKind obsKind = ObsKind.Read;
                                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{strTextOf, str5}), StringUtils.LF, null, null, 0, null, null, 62, null);
                                packageName = userScreen3.getPackageName();
                                if (packageName != null) {
                                    placeApp = Place.INSTANCE.app(packageName);
                                } else {
                                    placeApp = null;
                                }
                                Observation observation = new Observation(obsKind, strJoinToString$default, null, placeApp, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4020, null);
                                if (i2 != 0) {
                                    Intrinsics.checkNotNull(bArr2);
                                    listEmptyList = CollectionsKt.listOf(bArr2);
                                } else {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                return new ToolExecution(jsonObjectOkObj, null, null, null, null, listEmptyList, null, null, null, CollectionsKt.listOf(observation), null, 0L, null, null, 15838, null);
                            }
                            zoneId = (ZoneId) anonymousClass1.L$4;
                            userScreen = (UserScreen) anonymousClass1.L$3;
                            str2 = (String) anonymousClass1.L$2;
                            str = (String) anonymousClass1.L$1;
                            toolContext4 = (ToolContext) anonymousClass1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                bArr = (byte[]) obj;
                            } catch (Exception unused3) {
                                bArr = null;
                            }
                            UserScreen userScreen5 = userScreen;
                            zoneId2 = zoneId;
                            str3 = str2;
                            userScreen2 = userScreen5;
                            if (toolContext4.getConfig().getVisionEnabled() || bArr == null) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            vision = toolContext4.getConfig().getVision();
                            if (i == 0 || str3 == null || bArr == null || vision == null) {
                                bArr2 = bArr;
                                str4 = str3;
                                userScreen3 = userScreen2;
                                visionService = vision;
                                i2 = i;
                                str5 = null;
                            } else {
                                try {
                                    String role = INSTANCE.getROLE();
                                    List<byte[]> listListOf = CollectionsKt.listOf(bArr);
                                    anonymousClass1.L$0 = str;
                                    anonymousClass1.L$1 = str3;
                                    anonymousClass1.L$2 = userScreen2;
                                    anonymousClass1.L$3 = zoneId2;
                                    anonymousClass1.L$4 = bArr;
                                    anonymousClass1.L$5 = vision;
                                    anonymousClass1.I$0 = i;
                                    anonymousClass1.label = 3;
                                    Object objAsk = vision.ask(role, str3, listListOf, anonymousClass1);
                                    if (objAsk == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    bArr2 = bArr;
                                    obj = objAsk;
                                    str6 = str;
                                    i3 = i;
                                    str7 = str3;
                                    visionService2 = vision;
                                    str5 = (String) obj;
                                    i4 = i3;
                                    visionService3 = visionService2;
                                    str8 = str7;
                                    str = str6;
                                    str4 = str8;
                                    userScreen3 = userScreen2;
                                    visionService = visionService3;
                                    i2 = i4;
                                } catch (Exception unused4) {
                                    bArr2 = bArr;
                                    str6 = str;
                                    i3 = i;
                                    str7 = str3;
                                    visionService2 = vision;
                                    i4 = i3;
                                    visionService3 = visionService2;
                                    str8 = str7;
                                    str5 = null;
                                }
                            }
                            final String str11 = str;
                            final ZoneId zoneId4 = zoneId2;
                            final String strTextOf2 = textOf(userScreen3);
                            if (i2 != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            final UserScreen userScreen6 = userScreen3;
                            final String str12 = str5;
                            final byte[] bArr4 = bArr2;
                            JsonObject jsonObjectOkObj2 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return ViewUserScreen.execute$lambda$8(str11, userScreen6, zoneId4, strTextOf2, z, str12, bArr4, visionService, str4, (JsonObjectBuilder) obj2);
                                }
                            });
                            ObsKind obsKind2 = ObsKind.Read;
                            String strJoinToString$default2 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{strTextOf2, str5}), StringUtils.LF, null, null, 0, null, null, 62, null);
                            packageName = userScreen3.getPackageName();
                            if (packageName != null) {
                                placeApp = Place.INSTANCE.app(packageName);
                            } else {
                                placeApp = null;
                            }
                            Observation observation2 = new Observation(obsKind2, strJoinToString$default2, null, placeApp, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4020, null);
                            if (i2 != 0) {
                                Intrinsics.checkNotNull(bArr2);
                                listEmptyList = CollectionsKt.listOf(bArr2);
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            return new ToolExecution(jsonObjectOkObj2, null, null, null, null, listEmptyList, null, null, null, CollectionsKt.listOf(observation2), null, 0L, null, null, 15838, null);
                        }
                        userScreens = (UserScreenSource) anonymousClass1.L$3;
                        string2 = (String) anonymousClass1.L$2;
                        string = (String) anonymousClass1.L$1;
                        toolContext3 = (ToolContext) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Exception unused5) {
                            toolContext2 = toolContext3;
                            toolContext4 = toolContext2;
                            str = string;
                            str2 = string2;
                            userScreen = null;
                        }
                    }
                    toolContext4 = toolContext3;
                    str = string;
                    str2 = string2;
                    userScreen = (UserScreen) obj;
                    if (userScreen == null) {
                        return ToolResultsKt.fail$default("screen_not_found", Feedback.INSTANCE.get("user_screen_not_found"), false, 4, null);
                    }
                    final ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    if (userScreen.getBlocked()) {
                        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ViewUserScreen.execute$lambda$3(str, userScreen, zoneIdSystemDefault, (JsonObjectBuilder) obj2);
                            }
                        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                    }
                    try {
                        anonymousClass1.L$0 = toolContext4;
                        anonymousClass1.L$1 = str;
                        anonymousClass1.L$2 = str2;
                        anonymousClass1.L$3 = userScreen;
                        anonymousClass1.L$4 = zoneIdSystemDefault;
                        anonymousClass1.label = 2;
                        Object objImage = userScreens.image(str, anonymousClass1);
                        if (objImage == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        zoneId = zoneIdSystemDefault;
                        obj = objImage;
                        bArr = (byte[]) obj;
                        UserScreen userScreen7 = userScreen;
                        zoneId2 = zoneId;
                        str3 = str2;
                        userScreen2 = userScreen7;
                        if (toolContext4.getConfig().getVisionEnabled()) {
                            i = 0;
                        } else {
                            i = 0;
                        }
                        vision = toolContext4.getConfig().getVision();
                        if (i == 0) {
                        }
                        bArr2 = bArr;
                        str4 = str3;
                        userScreen3 = userScreen2;
                        visionService = vision;
                        i2 = i;
                        str5 = null;
                        final String str13 = str;
                        final ZoneId zoneId5 = zoneId2;
                        final String strTextOf3 = textOf(userScreen3);
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        final UserScreen userScreen8 = userScreen3;
                        final String str14 = str5;
                        final byte[] bArr5 = bArr2;
                        JsonObject jsonObjectOkObj3 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ViewUserScreen.execute$lambda$8(str13, userScreen8, zoneId5, strTextOf3, z, str14, bArr5, visionService, str4, (JsonObjectBuilder) obj2);
                            }
                        });
                        ObsKind obsKind3 = ObsKind.Read;
                        String strJoinToString$default3 = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{strTextOf3, str5}), StringUtils.LF, null, null, 0, null, null, 62, null);
                        packageName = userScreen3.getPackageName();
                        if (packageName != null) {
                            placeApp = Place.INSTANCE.app(packageName);
                        } else {
                            placeApp = null;
                        }
                        Observation observation3 = new Observation(obsKind3, strJoinToString$default3, null, placeApp, null, null, Trust.Untrusted, null, null, 0, 0L, 0, 4020, null);
                        if (i2 != 0) {
                            Intrinsics.checkNotNull(bArr2);
                            listEmptyList = CollectionsKt.listOf(bArr2);
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        return new ToolExecution(jsonObjectOkObj3, null, null, null, null, listEmptyList, null, null, null, CollectionsKt.listOf(observation3), null, 0L, null, null, 15838, null);
                    } catch (Exception unused6) {
                        zoneId = zoneIdSystemDefault;
                        bArr = null;
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$3(String str, UserScreen userScreen, ZoneId zoneId, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "id", str);
        JsonElementBuildersKt.put(okObj, KnowledgeIndex.APP, userScreen.getApp());
        UserScreenPrompt userScreenPrompt = UserScreenPrompt.INSTANCE;
        long takenAt = userScreen.getTakenAt();
        Intrinsics.checkNotNull(zoneId);
        JsonElementBuildersKt.put(okObj, "time", userScreenPrompt.time(takenAt, zoneId));
        JsonElementBuildersKt.put(okObj, "blocked", (Boolean) true);
        JsonElementBuildersKt.put(okObj, "message", Feedback.INSTANCE.get("user_screen.blocked_reply"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8(String str, UserScreen userScreen, ZoneId zoneId, String str2, boolean z, String str3, byte[] bArr, VisionService visionService, String str4, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "id", str);
        JsonElementBuildersKt.put(okObj, KnowledgeIndex.APP, userScreen.getApp());
        String packageName = userScreen.getPackageName();
        if (packageName != null) {
            JsonElementBuildersKt.put(okObj, MainScreenWatch.KEY_PACKAGE, packageName);
        }
        UserScreenPrompt userScreenPrompt = UserScreenPrompt.INSTANCE;
        long takenAt = userScreen.getTakenAt();
        Intrinsics.checkNotNull(zoneId);
        JsonElementBuildersKt.put(okObj, "time", userScreenPrompt.time(takenAt, zoneId));
        JsonElementBuildersKt.put(okObj, "text", Untrusted.INSTANCE.wrap(str2));
        if (z) {
            JsonElementBuildersKt.put(okObj, "imageAttached", (Boolean) true);
        }
        if (str3 != null) {
            JsonElementBuildersKt.put(okObj, "seen", Untrusted.INSTANCE.wrap(str3));
        }
        if (z || str3 != null) {
            Unit unit = Unit.INSTANCE;
        } else if (bArr == null) {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("user_screen_no_image"));
        } else if (visionService == null) {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("user_screen_text_only"));
        } else if (str4 == null) {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("user_screen_ask"));
        } else {
            JsonElementBuildersKt.put(okObj, AppsAfterTask.KEY_NOTE, Feedback.INSTANCE.get("user_screen_vision_failed"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence textOf$lambda$10(ScreenLine it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "(" + it.getX() + "," + it.getY() + ") " + it.getText();
    }

    public final String textOf(UserScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        return CollectionsKt.joinToString$default(screen.getLines(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.general.ViewUserScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewUserScreen.textOf$lambda$10((ScreenLine) obj);
            }
        }, 30, null);
    }

    private final <T> T read(Function0<? extends T> block) {
        try {
            return block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
