package com.wangzan101.mika.core.cap.phone;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenPortKt;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AppTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J\"\u0010)\u001a\u0004\u0018\u00010\u000f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0016J&\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u00102\u001a\u000203X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/LaunchApp;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "batchable", "", "getBatchable", "()Z", "routable", "getRoutable", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "showsScreenAfter", "getShowsScreenAfter", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", "MAX_USER", "", "MAX_WAIT_S", "COPY_NOT_FOUND", "WAIT_WOULD_DEADLOCK", "WAIT_TIMED_OUT", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LaunchApp implements PhoneTool {
    public static final String COPY_NOT_FOUND = "copy_not_found";
    private static final int MAX_USER = 99999;
    public static final int MAX_WAIT_S = 180;
    public static final String WAIT_TIMED_OUT = "app_wait_timed_out";
    public static final String WAIT_WOULD_DEADLOCK = "app_wait_would_deadlock";
    public static final LaunchApp INSTANCE = new LaunchApp();
    private static final Verb verb = Verb.LaunchApp;
    private static final boolean batchable = true;
    private static final boolean routable = true;
    private static final String label = "打开 App";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Opens;
    private static final boolean showsScreenAfter = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_launch_app", Prompts.INSTANCE.tool("phone_launch_app", new Pair[0]), MapsKt.mapOf(TuplesKt.to(MainScreenWatch.KEY_PACKAGE, ToolDefKt.str$default("Exact package name, e.g. com.example.app.", null, 2, null)), TuplesKt.to("cold", ToolDefKt.bool("Restart the app first (default false).")), TuplesKt.to("user", ToolDefKt.m7936int("Only to open another copy of the app (a clone or work-profile copy): the user value of that copy's phone_list_apps entry. Leave out for the main app.", 0, 99999)), TuplesKt.to("wait", ToolDefKt.m7936int("Only when another task is using this app: seconds to wait for it to be free, then open it (at most 180). Leave out to get the in-use result at once.", 1, 180))), CollectionsKt.listOf(MainScreenWatch.KEY_PACKAGE));

    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppWait.values().length];
            try {
                iArr[AppWait.Free.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppWait.WouldDeadlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppWait.TimedOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppWait.Unsupported.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.LaunchApp$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.LaunchApp", f = "AppTools.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3}, l = {TaskService.REQUEST_CLOSE_KEPT, 105, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 118}, m = "execute", n = {"ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "wait", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "wait", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "user", "opened", "cold", "ctx", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LaunchApp.this.execute(null, null, this);
        }
    }

    private LaunchApp() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return PhoneTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return PhoneTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return PhoneTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return PhoneTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return PhoneTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return PhoneTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return PhoneTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return PhoneTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return PhoneTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return PhoneTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return PhoneTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return PhoneTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return PhoneTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return PhoneTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return PhoneTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return batchable;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return routable;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return entry;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01be  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x01dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x0208 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0209  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x021e A[PHI: r0
  0x021e: PHI (r0v40 java.lang.Object) = (r0v37 java.lang.Object), (r0v1 java.lang.Object) binds: [B:85:0x021b, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String strStr$default;
        Integer numM7932int;
        boolean zBool;
        Integer numM7932int2;
        ToolContext toolContext2;
        ToolContext toolContext3;
        String str;
        ActionResult actionResult;
        String str2;
        ToolContext toolContext4;
        Integer num;
        ActionResult actionResult2;
        ToolContext toolContext5;
        boolean z;
        String str3;
        int i;
        ToolContext toolContext6;
        ToolExecution toolExecutionAction;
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
        Object objAppCopies = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAppCopies);
            strStr$default = Args.str$default(args, MainScreenWatch.KEY_PACKAGE, 0, 0, 6, null);
            Intrinsics.checkNotNull(strStr$default);
            if (!LinkPolicy.INSTANCE.getPACKAGE().matches(strStr$default)) {
                throw new ArgError(MainScreenWatch.KEY_PACKAGE, "must be an Android package name");
            }
            numM7932int = args.m7932int("user", 0, 99999);
            zBool = args.bool("cold", false);
            numM7932int2 = args.m7932int("wait", 1, 180);
            if (numM7932int != null) {
                ScreenPort screen = PhoneCapabilityKt.getPhone(toolContext).getScreen();
                toolContext2 = toolContext;
                anonymousClass2.L$0 = toolContext2;
                anonymousClass2.L$1 = strStr$default;
                anonymousClass2.L$2 = numM7932int;
                anonymousClass2.L$3 = numM7932int2;
                anonymousClass2.Z$0 = zBool;
                anonymousClass2.label = 1;
                objAppCopies = screen.appCopies(anonymousClass2);
                if (objAppCopies == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                toolContext2 = toolContext;
            }
            toolContext2.setRefusedPay(null);
            anonymousClass2.L$0 = toolContext2;
            anonymousClass2.L$1 = strStr$default;
            anonymousClass2.L$2 = numM7932int;
            anonymousClass2.L$3 = numM7932int2;
            anonymousClass2.Z$0 = zBool;
            anonymousClass2.label = 2;
            objAppCopies = execute$open(numM7932int, toolContext2, strStr$default, zBool, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
            Integer num2 = numM7932int;
            toolContext3 = toolContext2;
            str = strStr$default;
            actionResult = (ActionResult) objAppCopies;
            if (numM7932int2 == null) {
            }
            str2 = str;
            toolContext4 = toolContext3;
            toolExecutionAction = ScreenContextKt.action(toolContext4, actionResult);
            if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            toolContext4.setAppOpened(true);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 5;
            objAppCopies = AppToolsKt.unreadable(toolContext4, str2, toolExecutionAction, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objAppCopies;
        }
        if (i2 == 1) {
            zBool = anonymousClass2.Z$0;
            numM7932int2 = (Integer) anonymousClass2.L$3;
            numM7932int = (Integer) anonymousClass2.L$2;
            strStr$default = (String) anonymousClass2.L$1;
            toolContext2 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objAppCopies);
        } else if (i2 == 2) {
            zBool = anonymousClass2.Z$0;
            numM7932int2 = (Integer) anonymousClass2.L$3;
            numM7932int = (Integer) anonymousClass2.L$2;
            strStr$default = (String) anonymousClass2.L$1;
            toolContext2 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objAppCopies);
            Integer num3 = numM7932int;
            toolContext3 = toolContext2;
            str = strStr$default;
            actionResult = (ActionResult) objAppCopies;
            if (numM7932int2 == null && (actionResult instanceof ActionResult.Failed) && Intrinsics.areEqual(((ActionResult.Failed) actionResult).getReason(), ScreenPortKt.APP_IN_USE_BY_OTHER_TASK)) {
                ScreenPort screen2 = PhoneCapabilityKt.getPhone(toolContext3).getScreen();
                long jIntValue = ((long) numM7932int2.intValue()) * 1000;
                anonymousClass2.L$0 = toolContext3;
                anonymousClass2.L$1 = str;
                anonymousClass2.L$2 = num3;
                anonymousClass2.L$3 = actionResult;
                anonymousClass2.Z$0 = zBool;
                anonymousClass2.label = 3;
                num = num3;
                Object objAwaitAppFree = screen2.awaitAppFree(str, num3, jIntValue, anonymousClass2);
                if (objAwaitAppFree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                actionResult2 = actionResult;
                objAppCopies = objAwaitAppFree;
                toolContext5 = toolContext3;
                z = zBool;
                str3 = str;
                i = WhenMappings.$EnumSwitchMapping$0[((AppWait) objAppCopies).ordinal()];
                if (i != 1) {
                    anonymousClass2.L$0 = toolContext5;
                    anonymousClass2.L$1 = str3;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 4;
                    objAppCopies = execute$open(num, toolContext5, str3, z, anonymousClass2);
                    if (objAppCopies == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext6 = toolContext5;
                    actionResult = (ActionResult) objAppCopies;
                    str2 = str3;
                    toolContext4 = toolContext6;
                } else {
                    if (i != 2) {
                        return ToolResultsKt.failCode(WAIT_WOULD_DEADLOCK);
                    }
                    if (i != 3) {
                        return ToolResultsKt.failCode(WAIT_TIMED_OUT);
                    }
                    if (i == 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    actionResult = actionResult2;
                    toolContext4 = toolContext5;
                    str2 = str3;
                }
            } else {
                str2 = str;
                toolContext4 = toolContext3;
            }
            toolExecutionAction = ScreenContextKt.action(toolContext4, actionResult);
            if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            toolContext4.setAppOpened(true);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 5;
            objAppCopies = AppToolsKt.unreadable(toolContext4, str2, toolExecutionAction, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 3) {
            boolean z2 = anonymousClass2.Z$0;
            ActionResult actionResult3 = (ActionResult) anonymousClass2.L$3;
            Integer num4 = (Integer) anonymousClass2.L$2;
            String str4 = (String) anonymousClass2.L$1;
            toolContext5 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objAppCopies);
            num = num4;
            actionResult2 = actionResult3;
            z = z2;
            str3 = str4;
            i = WhenMappings.$EnumSwitchMapping$0[((AppWait) objAppCopies).ordinal()];
            if (i != 1) {
                anonymousClass2.L$0 = toolContext5;
                anonymousClass2.L$1 = str3;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.label = 4;
                objAppCopies = execute$open(num, toolContext5, str3, z, anonymousClass2);
                if (objAppCopies == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext6 = toolContext5;
                actionResult = (ActionResult) objAppCopies;
                str2 = str3;
                toolContext4 = toolContext6;
            } else {
                if (i != 2) {
                    return ToolResultsKt.failCode(WAIT_WOULD_DEADLOCK);
                }
                if (i != 3) {
                    return ToolResultsKt.failCode(WAIT_TIMED_OUT);
                }
                if (i == 4) {
                    throw new NoWhenBranchMatchedException();
                }
                actionResult = actionResult2;
                toolContext4 = toolContext5;
                str2 = str3;
            }
            toolExecutionAction = ScreenContextKt.action(toolContext4, actionResult);
            if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            toolContext4.setAppOpened(true);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 5;
            objAppCopies = AppToolsKt.unreadable(toolContext4, str2, toolExecutionAction, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 4) {
            str3 = (String) anonymousClass2.L$1;
            toolContext6 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objAppCopies);
            actionResult = (ActionResult) objAppCopies;
            str2 = str3;
            toolContext4 = toolContext6;
            toolExecutionAction = ScreenContextKt.action(toolContext4, actionResult);
            if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            toolContext4.setAppOpened(true);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 5;
            objAppCopies = AppToolsKt.unreadable(toolContext4, str2, toolExecutionAction, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAppCopies);
        }
        return objAppCopies;
        Iterable iterable = (Iterable) objAppCopies;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (it.hasNext()) {
                    AppCopy appCopy = (AppCopy) it.next();
                    if (Intrinsics.areEqual(appCopy.getPackageName(), strStr$default)) {
                        int userId = appCopy.getUserId();
                        if (numM7932int != null && userId == numM7932int.intValue()) {
                            break;
                        }
                    }
                }
            }
            toolContext2.setRefusedPay(null);
            anonymousClass2.L$0 = toolContext2;
            anonymousClass2.L$1 = strStr$default;
            anonymousClass2.L$2 = numM7932int;
            anonymousClass2.L$3 = numM7932int2;
            anonymousClass2.Z$0 = zBool;
            anonymousClass2.label = 2;
            objAppCopies = execute$open(numM7932int, toolContext2, strStr$default, zBool, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
            Integer num5 = numM7932int;
            toolContext3 = toolContext2;
            str = strStr$default;
            actionResult = (ActionResult) objAppCopies;
            if (numM7932int2 == null) {
            }
            str2 = str;
            toolContext4 = toolContext3;
            toolExecutionAction = ScreenContextKt.action(toolContext4, actionResult);
            if (!Intrinsics.areEqual(toolExecutionAction.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                return toolExecutionAction;
            }
            toolContext4.setAppOpened(true);
            anonymousClass2.L$0 = null;
            anonymousClass2.L$1 = null;
            anonymousClass2.L$2 = null;
            anonymousClass2.L$3 = null;
            anonymousClass2.label = 5;
            objAppCopies = AppToolsKt.unreadable(toolContext4, str2, toolExecutionAction, anonymousClass2);
            if (objAppCopies == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objAppCopies;
        }
        return ScreenContextKt.action(toolContext2, new ActionResult.Failed("copy_not_found", null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object execute$open(Integer num, ToolContext toolContext, String str, boolean z, Continuation<? super ActionResult> continuation) {
        return num != null ? PhoneCapabilityKt.getPhone(toolContext).getScreen().openAppCopy(str, num.intValue(), z, continuation) : PhoneCapabilityKt.getPhone(toolContext).getScreen().openApp(str, z, continuation);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        String contentOrNull;
        String str;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String strArgStr = EvidenceLogKt.argStr(o, MainScreenWatch.KEY_PACKAGE);
        if (strArgStr == null) {
            return null;
        }
        Object obj = o.get("user");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && (str = strArgStr + " (user " + contentOrNull + ")") != null) {
            strArgStr = str;
        }
        return strArgStr;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String str;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (!Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            return CollectionsKt.emptyList();
        }
        String strArgStr = EvidenceLogKt.argStr(o, MainScreenWatch.KEY_PACKAGE);
        Observation observation = null;
        str = null;
        String str2 = null;
        if (strArgStr != null) {
            Object obj = o.get("user");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                str2 = "(另一份,用户 " + contentOrNull + ")";
            }
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            ObsKind obsKind = ObsKind.Fact;
            String name = INSTANCE.getName();
            String str4 = log.getAppLabels().get(strArgStr);
            if (str4 != null && (str = "(App 名字「" + str4 + "」)") != null) {
                str3 = str;
            }
            observation = new Observation(obsKind, name + " 打开了 " + strArgStr + str2 + str3, "phone", null, null, null, null, null, null, 0, 0L, 0, 4088, null);
        }
        return CollectionsKt.listOfNotNull(observation);
    }
}
