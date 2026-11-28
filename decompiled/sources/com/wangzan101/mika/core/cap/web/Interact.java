package com.wangzan101.mika.core.cap.web;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.CdpKeys;
import com.wangzan101.mika.core.screen.uistate.DwellStop;
import com.wangzan101.mika.core.screen.uistate.DwellStopKt;
import com.wangzan101.mika.core.screen.uistate.KeyCombo;
import com.wangzan101.mika.core.screen.uistate.KeyModifier;
import com.wangzan101.mika.core.screen.uistate.RefStabilizer;
import com.wangzan101.mika.core.screen.uistate.Resolved;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ArgsKt;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.EvidenceLogKt;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.SkinSpec;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: Interact.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J8\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0082@¢\u0006\u0002\u0010)JB\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020$2\u0006\u0010 \u001a\u00020!2\"\u0010,\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0.\u0012\u0006\u0012\u0004\u0018\u00010/0-H\u0082@¢\u0006\u0002\u00100J \u00101\u001a\u00020&2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/Interact;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "gateTarget", "Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "getGateTarget", "()Lcom/wangzan101/mika/core/safety/gate/GateTarget;", "showsScreenAfter", "", "getShowsScreenAfter", "()Z", "reportsEffect", "getReportsEffect", "logged", "getLogged", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "point", "Lcom/wangzan101/mika/core/cap/web/WebPoint;", "refKey", "", "xKey", "yKey", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withPortPoint", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "act", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/wangzan101/mika/core/cap/web/WebPoint;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Interact implements WebTool {
    public static final Interact INSTANCE = new Interact();
    private static final Verb verb = Verb.Interact;
    private static final Risk risk = Risk.External;
    private static final GateTarget gateTarget = GateTarget.Interact;
    private static final boolean showsScreenAfter = true;
    private static final boolean reportsEffect = true;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("web_interact", Prompts.INSTANCE.tool("web_interact", new Pair[0]), MapsKt.mapOf(TuplesKt.to("action", ToolDefKt.str("What to do.", CollectionsKt.listOf((Object[]) new String[]{"hover", "drag", "select", "key", "dialog"}))), TuplesKt.to("ref", ToolDefKt.str$default("Element from the latest web_observe/web_list_elements: hover target, drag start, or the drop-down for select.", null, 2, null)), TuplesKt.to("snapshotId", ToolDefKt.str$default("snapshotId of that web_observe/web_list_elements result (also used for toRef).", null, 2, null)), TuplesKt.to("x", ToolDefKt.m7936int("Instead of ref for hover/drag: point 0-999 across the screen.", 0, 999)), TuplesKt.to("y", ToolDefKt.m7936int("Instead of ref for hover/drag: point 0-999 down the screen.", 0, 999)), TuplesKt.to("toRef", ToolDefKt.str$default("drag: element to release over.", null, 2, null)), TuplesKt.to("toX", ToolDefKt.m7936int("drag: release point 0-999 across, instead of toRef.", 0, 999)), TuplesKt.to("toY", ToolDefKt.m7936int("drag: release point 0-999 down, instead of toRef.", 0, 999)), TuplesKt.to("steps", ToolDefKt.m7936int("drag: mouse moves between press and release, 1-50 (default 10).", 1, 50)), TuplesKt.to("option", ToolDefKt.str$default("select: the option's shown text or its value.", null, 2, null)), TuplesKt.to(TaskService.EXTRA_ANSWER, ToolDefKt.str("dialog: accept (OK) or dismiss (Cancel) the page's open dialog.", CollectionsKt.listOf((Object[]) new String[]{"accept", "dismiss"}))), TuplesKt.to("text", ToolDefKt.str$default("dialog: text to enter into a prompt dialog before accepting (default: its prefilled text).", null, 2, null)), TuplesKt.to("key", ToolDefKt.str$default("key: one key (Enter, Tab, Escape, Backspace, Delete, Space, ArrowUp/Down/Left/Right, Home, End, PageUp, PageDown, a letter or digit), optionally after Control+, Shift+, Alt+ or Meta+.", null, 2, null))), CollectionsKt.listOf("action"));

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact", f = "Interact.kt", i = {1, 1, 1, 4, 4, 6, 6, 6, 7, 7, 7, 7}, l = {81, 91, SkinSpec.MAX_SCRIM, 97, 100, MlKitException.NOT_ENOUGH_SPACE, LocationRequestCompat.QUALITY_LOW_POWER, 105, 107}, m = "execute", n = {"ctx", "w", "combo", "ctx", "w", "a", "ctx", "w", "a", "ctx", "w", MainScreenWatch.KEY_FROM}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interact.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$point$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact", f = "Interact.kt", i = {0, 0}, l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "point", n = {"x", "y"}, s = {"L$0", "L$1"})
    static final class C13091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13091(Continuation<? super C13091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Interact.this.point(null, null, null, null, null, this);
        }
    }

    private Interact() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return WebTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return WebTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return WebTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return WebTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return WebTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return WebTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return WebTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return WebTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return WebTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return WebTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return WebTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return WebTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return WebTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return WebTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return WebTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return WebTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return WebTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return WebTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return WebTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return WebTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return WebTool.DefaultImpls.readOnly(this, jsonObject);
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
    public GateTarget getGateTarget() {
        return gateTarget;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return showsScreenAfter;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return reportsEffect;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x029d A[Catch: DwellStop -> 0x00a6, TryCatch #0 {DwellStop -> 0x00a6, blocks: (B:20:0x009e, B:106:0x02be, B:100:0x0297, B:102:0x029d), top: B:182:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:120:0x0307  */
    /* JADX WARN: Code duplicated, block: B:122:0x0316  */
    /* JADX WARN: Code duplicated, block: B:124:0x031e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0328  */
    /* JADX WARN: Code duplicated, block: B:128:0x033b  */
    /* JADX WARN: Code duplicated, block: B:130:0x034a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:131:0x034b A[PHI: r1
  0x034b: PHI (r1v49 java.lang.Object) = (r1v26 java.lang.Object), (r1v1 java.lang.Object) binds: [B:129:0x0348, B:17:0x0084] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x034c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0354  */
    /* JADX WARN: Code duplicated, block: B:136:0x035c  */
    /* JADX WARN: Code duplicated, block: B:139:0x036c  */
    /* JADX WARN: Code duplicated, block: B:141:0x037a  */
    /* JADX WARN: Code duplicated, block: B:143:0x0382  */
    /* JADX WARN: Code duplicated, block: B:150:0x03b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:153:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:157:0x03df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:162:0x0403 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x0404  */
    /* JADX WARN: Code duplicated, block: B:166:0x040f  */
    /* JADX WARN: Code duplicated, block: B:168:0x041a  */
    /* JADX WARN: Code duplicated, block: B:169:0x041f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0442 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x0443 A[PHI: r1
  0x0443: PHI (r1v70 java.lang.Object) = (r1v68 java.lang.Object), (r1v1 java.lang.Object) binds: [B:171:0x0440, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x0444  */
    /* JADX WARN: Code duplicated, block: B:176:0x044c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0454  */
    /* JADX WARN: Code duplicated, block: B:185:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x01b8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x027c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0199  */
    /* JADX WARN: Code duplicated, block: B:49:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ce A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:61:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:70:0x0205  */
    /* JADX WARN: Code duplicated, block: B:72:0x021c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x021d A[PHI: r1
  0x021d: PHI (r1v54 java.lang.Object) = (r1v53 java.lang.Object), (r1v1 java.lang.Object) binds: [B:71:0x021a, B:15:0x0071] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x021e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0226  */
    /* JADX WARN: Code duplicated, block: B:78:0x0233  */
    /* JADX WARN: Code duplicated, block: B:79:0x0237  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0248  */
    /* JADX WARN: Code duplicated, block: B:83:0x0250  */
    /* JADX WARN: Code duplicated, block: B:85:0x025a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0264  */
    /* JADX WARN: Code duplicated, block: B:93:0x0278  */
    /* JADX WARN: Code duplicated, block: B:98:0x028f  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        int i;
        Set of;
        Set of2;
        Iterator<T> it;
        Object obj;
        String str;
        WebPort web;
        ToolContext toolContext2;
        Object obj2;
        Object obj3;
        String strStr$default;
        ToolContext toolContext3;
        Object obj4;
        Object obj5;
        Pair pairRef$default;
        String strStr$default2;
        int i2;
        String strStr$default3;
        KeyCombo combo;
        List<KeyModifier> modifiers;
        PageDwell dwell;
        Object obj6;
        ToolContext toolContext4;
        Object objBefore$default;
        WebPort webPort;
        KeyCombo keyCombo;
        Object obj7;
        ToolContext toolContext5;
        WebPort webPort2;
        Object obj8;
        String str2;
        ToolContext toolContext6;
        WebPoint webPoint;
        WebPoint webPoint2;
        WebPort webPort3;
        Args args2;
        WebPoint webPoint3;
        ToolContext toolContext7;
        WebPoint webPoint4;
        Integer numM7932int;
        int iIntValue;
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
        Object objAnswerDialog = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (anonymousClass2.label) {
                case 0:
                    ResultKt.throwOnFailure(objAnswerDialog);
                    String strStr$default4 = Args.str$default(args, "action", 0, 0, 6, null);
                    Intrinsics.checkNotNull(strStr$default4);
                    switch (strStr$default4.hashCode()) {
                        case -1332085432:
                            coroutine_suspended = coroutine_suspended;
                            i = 2;
                            if (strStr$default4.equals("dialog")) {
                                of = SetsKt.setOf((Object[]) new String[]{TaskService.EXTRA_ANSWER, "text"});
                                it = args.getO().keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        str2 = (String) next;
                                        if (Intrinsics.areEqual(str2, "action") && !Intrinsics.areEqual(str2, HelperHandoff.KEY_REASON) && !of.contains(str2)) {
                                            obj = next;
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                str = (String) obj;
                                if (str != null) {
                                    throw new ArgError(str, "not used by action " + strStr$default4);
                                }
                                web = WebCapabilityKt.getWeb(toolContext);
                                Intrinsics.checkNotNull(web);
                                switch (strStr$default4.hashCode()) {
                                    case -1332085432:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        if (strStr$default4.equals("dialog")) {
                                            strStr$default = Args.str$default(args, TaskService.EXTRA_ANSWER, 0, 0, 6, null);
                                            if (strStr$default == null) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "required for action dialog: accept or dismiss");
                                            }
                                            if (Intrinsics.areEqual(strStr$default, "accept") && !Intrinsics.areEqual(strStr$default, "dismiss")) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "must be accept or dismiss");
                                            }
                                            boolean zAreEqual = Intrinsics.areEqual(strStr$default, "accept");
                                            String strStr$default5 = Args.str$default(args, "text", 0, 2000, 2, null);
                                            anonymousClass2.L$0 = toolContext2;
                                            anonymousClass2.label = 1;
                                            objAnswerDialog = web.answerDialog(zAreEqual, strStr$default5, anonymousClass2);
                                            if (objAnswerDialog == obj2) {
                                                return obj2;
                                            }
                                            return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass7 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass7, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case -906021636:
                                        toolContext3 = toolContext;
                                        obj4 = coroutine_suspended;
                                        obj5 = null;
                                        if (strStr$default4.equals("select")) {
                                            pairRef$default = Args.ref$default(args, false, 1, null);
                                            if (pairRef$default == null) {
                                                throw new ArgError("ref", "required for action select");
                                            }
                                            strStr$default2 = Args.str$default(args, "option", 0, 200, 2, null);
                                            if (strStr$default2 == null) {
                                                throw new ArgError("option", "required for action select");
                                            }
                                            AnonymousClass5 anonymousClass5 = new AnonymousClass5(toolContext3, web, strStr$default2, null);
                                            anonymousClass2.label = 4;
                                            objAnswerDialog = ScreenContextKt.withPortRef(toolContext3, pairRef$default, anonymousClass5, anonymousClass2);
                                            if (objAnswerDialog == obj4) {
                                                return obj4;
                                            }
                                            return objAnswerDialog;
                                        }
                                        anonymousClass2 = anonymousClass2;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        toolContext2 = toolContext3;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass8 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass8, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case 106079:
                                        toolContext3 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj5 = null;
                                        if (!strStr$default4.equals("key")) {
                                            obj3 = obj5;
                                            toolContext2 = toolContext3;
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.label = 7;
                                            obj8 = obj2;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPoint2 = (WebPoint) objAnswerDialog;
                                            if (webPoint2 == null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                            }
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.L$3 = webPoint2;
                                            anonymousClass2.label = 8;
                                            objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPort3 = web;
                                            args2 = args;
                                            webPoint3 = webPoint2;
                                            toolContext7 = toolContext2;
                                            webPoint4 = (WebPoint) objAnswerDialog;
                                            if (webPoint4 != null) {
                                                throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                            }
                                            numM7932int = args2.m7932int("steps", 1, 50);
                                            if (numM7932int != null) {
                                                iIntValue = numM7932int.intValue();
                                            } else {
                                                iIntValue = 10;
                                            }
                                            AnonymousClass7 anonymousClass9 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                            anonymousClass2.L$0 = obj3;
                                            anonymousClass2.L$1 = obj3;
                                            anonymousClass2.L$2 = obj3;
                                            anonymousClass2.L$3 = obj3;
                                            anonymousClass2.label = 9;
                                            objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass9, anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            return objAnswerDialog;
                                        }
                                        i2 = i;
                                        strStr$default3 = Args.str$default(args, "key", 0, 60, 2, null);
                                        if (strStr$default3 == null) {
                                            throw new ArgError("key", "required for action key");
                                        }
                                        combo = CdpKeys.INSTANCE.parseCombo(strStr$default3);
                                        if (combo == null) {
                                            throw new ArgError("key", "not a supported key or combination: '" + strStr$default3 + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                        }
                                        modifiers = combo.getModifiers();
                                        if ((modifiers instanceof Collection) || !modifiers.isEmpty()) {
                                            for (KeyModifier keyModifier : modifiers) {
                                                if (keyModifier != KeyModifier.Control || keyModifier == KeyModifier.Meta) {
                                                    if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                        throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                    }
                                                }
                                            }
                                        }
                                        dwell = WebCapabilityKt.getDwell(toolContext);
                                        if (dwell != null) {
                                            anonymousClass2.L$0 = toolContext3;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.L$2 = combo;
                                            anonymousClass2.label = i2;
                                            obj6 = obj2;
                                            objBefore$default = PageDwell.before$default(dwell, null, web, false, anonymousClass2, 5, null);
                                            if (objBefore$default == obj6) {
                                                return obj6;
                                            }
                                            toolContext4 = toolContext3;
                                            webPort = web;
                                            objAnswerDialog = objBefore$default;
                                            keyCombo = combo;
                                            combo = keyCombo;
                                            web = webPort;
                                        } else {
                                            obj6 = obj2;
                                            anonymousClass2 = anonymousClass2;
                                            toolContext4 = toolContext3;
                                        }
                                        anonymousClass2.L$0 = toolContext4;
                                        anonymousClass2.L$1 = obj5;
                                        anonymousClass2.L$2 = obj5;
                                        anonymousClass2.label = 3;
                                        objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                                        if (objAnswerDialog == obj6) {
                                            return obj6;
                                        }
                                        toolContext6 = toolContext4;
                                        return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                                    case 99469628:
                                        if (strStr$default4.equals("hover")) {
                                            anonymousClass2.L$0 = toolContext;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.label = 5;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            obj7 = coroutine_suspended;
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            toolContext5 = toolContext;
                                            webPort2 = web;
                                            webPoint = (WebPoint) objAnswerDialog;
                                            if (webPoint != null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y");
                                            }
                                            AnonymousClass6 anonymousClass6 = new AnonymousClass6(toolContext5, webPort2, null);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.label = 6;
                                            objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass6, anonymousClass2);
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            return objAnswerDialog;
                                        }
                                    default:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass10 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass10, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                }
                            }
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        case -906021636:
                            coroutine_suspended = coroutine_suspended;
                            if (strStr$default4.equals("select")) {
                                i = 2;
                                of = SetsKt.setOf((Object[]) new String[]{"ref", "snapshotId", "option"});
                                it = args.getO().keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next2 = it.next();
                                        str2 = (String) next2;
                                        if (Intrinsics.areEqual(str2, "action")) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                str = (String) obj;
                                if (str != null) {
                                    throw new ArgError(str, "not used by action " + strStr$default4);
                                }
                                web = WebCapabilityKt.getWeb(toolContext);
                                Intrinsics.checkNotNull(web);
                                switch (strStr$default4.hashCode()) {
                                    case -1332085432:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        if (strStr$default4.equals("dialog")) {
                                            strStr$default = Args.str$default(args, TaskService.EXTRA_ANSWER, 0, 0, 6, null);
                                            if (strStr$default == null) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "required for action dialog: accept or dismiss");
                                            }
                                            if (Intrinsics.areEqual(strStr$default, "accept")) {
                                                break;
                                            }
                                            boolean zAreEqual2 = Intrinsics.areEqual(strStr$default, "accept");
                                            String strStr$default6 = Args.str$default(args, "text", 0, 2000, 2, null);
                                            anonymousClass2.L$0 = toolContext2;
                                            anonymousClass2.label = 1;
                                            objAnswerDialog = web.answerDialog(zAreEqual2, strStr$default6, anonymousClass2);
                                            if (objAnswerDialog == obj2) {
                                                return obj2;
                                            }
                                            return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass11 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass11, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case -906021636:
                                        toolContext3 = toolContext;
                                        obj4 = coroutine_suspended;
                                        obj5 = null;
                                        if (strStr$default4.equals("select")) {
                                            pairRef$default = Args.ref$default(args, false, 1, null);
                                            if (pairRef$default == null) {
                                                throw new ArgError("ref", "required for action select");
                                            }
                                            strStr$default2 = Args.str$default(args, "option", 0, 200, 2, null);
                                            if (strStr$default2 == null) {
                                                throw new ArgError("option", "required for action select");
                                            }
                                            AnonymousClass5 anonymousClass12 = new AnonymousClass5(toolContext3, web, strStr$default2, null);
                                            anonymousClass2.label = 4;
                                            objAnswerDialog = ScreenContextKt.withPortRef(toolContext3, pairRef$default, anonymousClass12, anonymousClass2);
                                            if (objAnswerDialog == obj4) {
                                                return obj4;
                                            }
                                            return objAnswerDialog;
                                        }
                                        anonymousClass2 = anonymousClass2;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        toolContext2 = toolContext3;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass13 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass13, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case 106079:
                                        toolContext3 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj5 = null;
                                        if (!strStr$default4.equals("key")) {
                                            obj3 = obj5;
                                            toolContext2 = toolContext3;
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.label = 7;
                                            obj8 = obj2;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPoint2 = (WebPoint) objAnswerDialog;
                                            if (webPoint2 == null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                            }
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.L$3 = webPoint2;
                                            anonymousClass2.label = 8;
                                            objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPort3 = web;
                                            args2 = args;
                                            webPoint3 = webPoint2;
                                            toolContext7 = toolContext2;
                                            webPoint4 = (WebPoint) objAnswerDialog;
                                            if (webPoint4 != null) {
                                                throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                            }
                                            numM7932int = args2.m7932int("steps", 1, 50);
                                            if (numM7932int != null) {
                                                iIntValue = numM7932int.intValue();
                                            } else {
                                                iIntValue = 10;
                                            }
                                            AnonymousClass7 anonymousClass14 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                            anonymousClass2.L$0 = obj3;
                                            anonymousClass2.L$1 = obj3;
                                            anonymousClass2.L$2 = obj3;
                                            anonymousClass2.L$3 = obj3;
                                            anonymousClass2.label = 9;
                                            objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass14, anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            return objAnswerDialog;
                                        }
                                        i2 = i;
                                        strStr$default3 = Args.str$default(args, "key", 0, 60, 2, null);
                                        if (strStr$default3 == null) {
                                            throw new ArgError("key", "required for action key");
                                        }
                                        combo = CdpKeys.INSTANCE.parseCombo(strStr$default3);
                                        if (combo == null) {
                                            throw new ArgError("key", "not a supported key or combination: '" + strStr$default3 + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                        }
                                        modifiers = combo.getModifiers();
                                        if (modifiers instanceof Collection) {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        }
                                        dwell = WebCapabilityKt.getDwell(toolContext);
                                        if (dwell != null) {
                                            anonymousClass2.L$0 = toolContext3;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.L$2 = combo;
                                            anonymousClass2.label = i2;
                                            obj6 = obj2;
                                            objBefore$default = PageDwell.before$default(dwell, null, web, false, anonymousClass2, 5, null);
                                            if (objBefore$default == obj6) {
                                                return obj6;
                                            }
                                            toolContext4 = toolContext3;
                                            webPort = web;
                                            objAnswerDialog = objBefore$default;
                                            keyCombo = combo;
                                            combo = keyCombo;
                                            web = webPort;
                                        } else {
                                            obj6 = obj2;
                                            anonymousClass2 = anonymousClass2;
                                            toolContext4 = toolContext3;
                                        }
                                        anonymousClass2.L$0 = toolContext4;
                                        anonymousClass2.L$1 = obj5;
                                        anonymousClass2.L$2 = obj5;
                                        anonymousClass2.label = 3;
                                        objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                                        if (objAnswerDialog == obj6) {
                                            return obj6;
                                        }
                                        toolContext6 = toolContext4;
                                        return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                                    case 99469628:
                                        if (strStr$default4.equals("hover")) {
                                            anonymousClass2.L$0 = toolContext;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.label = 5;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            obj7 = coroutine_suspended;
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            toolContext5 = toolContext;
                                            webPort2 = web;
                                            webPoint = (WebPoint) objAnswerDialog;
                                            if (webPoint != null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y");
                                            }
                                            AnonymousClass6 anonymousClass15 = new AnonymousClass6(toolContext5, webPort2, null);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.label = 6;
                                            objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass15, anonymousClass2);
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            return objAnswerDialog;
                                        }
                                    default:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass16 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass16, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                }
                            }
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        case 106079:
                            if (strStr$default4.equals("key")) {
                                of2 = SetsKt.setOf("key");
                                of = of2;
                                i = 2;
                                it = args.getO().keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next3 = it.next();
                                        str2 = (String) next3;
                                        if (Intrinsics.areEqual(str2, "action")) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                str = (String) obj;
                                if (str != null) {
                                    throw new ArgError(str, "not used by action " + strStr$default4);
                                }
                                web = WebCapabilityKt.getWeb(toolContext);
                                Intrinsics.checkNotNull(web);
                                switch (strStr$default4.hashCode()) {
                                    case -1332085432:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        if (strStr$default4.equals("dialog")) {
                                            strStr$default = Args.str$default(args, TaskService.EXTRA_ANSWER, 0, 0, 6, null);
                                            if (strStr$default == null) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "required for action dialog: accept or dismiss");
                                            }
                                            if (Intrinsics.areEqual(strStr$default, "accept")) {
                                                break;
                                            }
                                            boolean zAreEqual3 = Intrinsics.areEqual(strStr$default, "accept");
                                            String strStr$default7 = Args.str$default(args, "text", 0, 2000, 2, null);
                                            anonymousClass2.L$0 = toolContext2;
                                            anonymousClass2.label = 1;
                                            objAnswerDialog = web.answerDialog(zAreEqual3, strStr$default7, anonymousClass2);
                                            if (objAnswerDialog == obj2) {
                                                return obj2;
                                            }
                                            return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass17 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass17, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case -906021636:
                                        toolContext3 = toolContext;
                                        obj4 = coroutine_suspended;
                                        obj5 = null;
                                        if (strStr$default4.equals("select")) {
                                            pairRef$default = Args.ref$default(args, false, 1, null);
                                            if (pairRef$default == null) {
                                                throw new ArgError("ref", "required for action select");
                                            }
                                            strStr$default2 = Args.str$default(args, "option", 0, 200, 2, null);
                                            if (strStr$default2 == null) {
                                                throw new ArgError("option", "required for action select");
                                            }
                                            AnonymousClass5 anonymousClass18 = new AnonymousClass5(toolContext3, web, strStr$default2, null);
                                            anonymousClass2.label = 4;
                                            objAnswerDialog = ScreenContextKt.withPortRef(toolContext3, pairRef$default, anonymousClass18, anonymousClass2);
                                            if (objAnswerDialog == obj4) {
                                                return obj4;
                                            }
                                            return objAnswerDialog;
                                        }
                                        anonymousClass2 = anonymousClass2;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        toolContext2 = toolContext3;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass19 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass19, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case 106079:
                                        toolContext3 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj5 = null;
                                        if (!strStr$default4.equals("key")) {
                                            obj3 = obj5;
                                            toolContext2 = toolContext3;
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.label = 7;
                                            obj8 = obj2;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPoint2 = (WebPoint) objAnswerDialog;
                                            if (webPoint2 == null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                            }
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.L$3 = webPoint2;
                                            anonymousClass2.label = 8;
                                            objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPort3 = web;
                                            args2 = args;
                                            webPoint3 = webPoint2;
                                            toolContext7 = toolContext2;
                                            webPoint4 = (WebPoint) objAnswerDialog;
                                            if (webPoint4 != null) {
                                                throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                            }
                                            numM7932int = args2.m7932int("steps", 1, 50);
                                            if (numM7932int != null) {
                                                iIntValue = numM7932int.intValue();
                                            } else {
                                                iIntValue = 10;
                                            }
                                            AnonymousClass7 anonymousClass110 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                            anonymousClass2.L$0 = obj3;
                                            anonymousClass2.L$1 = obj3;
                                            anonymousClass2.L$2 = obj3;
                                            anonymousClass2.L$3 = obj3;
                                            anonymousClass2.label = 9;
                                            objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass110, anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            return objAnswerDialog;
                                        }
                                        i2 = i;
                                        strStr$default3 = Args.str$default(args, "key", 0, 60, 2, null);
                                        if (strStr$default3 == null) {
                                            throw new ArgError("key", "required for action key");
                                        }
                                        combo = CdpKeys.INSTANCE.parseCombo(strStr$default3);
                                        if (combo == null) {
                                            throw new ArgError("key", "not a supported key or combination: '" + strStr$default3 + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                        }
                                        modifiers = combo.getModifiers();
                                        if (modifiers instanceof Collection) {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        }
                                        dwell = WebCapabilityKt.getDwell(toolContext);
                                        if (dwell != null) {
                                            anonymousClass2.L$0 = toolContext3;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.L$2 = combo;
                                            anonymousClass2.label = i2;
                                            obj6 = obj2;
                                            objBefore$default = PageDwell.before$default(dwell, null, web, false, anonymousClass2, 5, null);
                                            if (objBefore$default == obj6) {
                                                return obj6;
                                            }
                                            toolContext4 = toolContext3;
                                            webPort = web;
                                            objAnswerDialog = objBefore$default;
                                            keyCombo = combo;
                                            combo = keyCombo;
                                            web = webPort;
                                        } else {
                                            obj6 = obj2;
                                            anonymousClass2 = anonymousClass2;
                                            toolContext4 = toolContext3;
                                        }
                                        anonymousClass2.L$0 = toolContext4;
                                        anonymousClass2.L$1 = obj5;
                                        anonymousClass2.L$2 = obj5;
                                        anonymousClass2.label = 3;
                                        objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                                        if (objAnswerDialog == obj6) {
                                            return obj6;
                                        }
                                        toolContext6 = toolContext4;
                                        return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                                    case 99469628:
                                        if (strStr$default4.equals("hover")) {
                                            anonymousClass2.L$0 = toolContext;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.label = 5;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            obj7 = coroutine_suspended;
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            toolContext5 = toolContext;
                                            webPort2 = web;
                                            webPoint = (WebPoint) objAnswerDialog;
                                            if (webPoint != null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y");
                                            }
                                            AnonymousClass6 anonymousClass111 = new AnonymousClass6(toolContext5, webPort2, null);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.label = 6;
                                            objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass111, anonymousClass2);
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            return objAnswerDialog;
                                        }
                                    default:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass112 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass112, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                }
                            }
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        case 3091764:
                            if (strStr$default4.equals("drag")) {
                                of2 = SetsKt.setOf((Object[]) new String[]{"ref", "snapshotId", "x", "y", "toRef", "toX", "toY", "steps"});
                                of = of2;
                                i = 2;
                                it = args.getO().keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next4 = it.next();
                                        str2 = (String) next4;
                                        if (Intrinsics.areEqual(str2, "action")) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                str = (String) obj;
                                if (str != null) {
                                    throw new ArgError(str, "not used by action " + strStr$default4);
                                }
                                web = WebCapabilityKt.getWeb(toolContext);
                                Intrinsics.checkNotNull(web);
                                switch (strStr$default4.hashCode()) {
                                    case -1332085432:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        if (strStr$default4.equals("dialog")) {
                                            strStr$default = Args.str$default(args, TaskService.EXTRA_ANSWER, 0, 0, 6, null);
                                            if (strStr$default == null) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "required for action dialog: accept or dismiss");
                                            }
                                            if (Intrinsics.areEqual(strStr$default, "accept")) {
                                                break;
                                            }
                                            boolean zAreEqual4 = Intrinsics.areEqual(strStr$default, "accept");
                                            String strStr$default8 = Args.str$default(args, "text", 0, 2000, 2, null);
                                            anonymousClass2.L$0 = toolContext2;
                                            anonymousClass2.label = 1;
                                            objAnswerDialog = web.answerDialog(zAreEqual4, strStr$default8, anonymousClass2);
                                            if (objAnswerDialog == obj2) {
                                                return obj2;
                                            }
                                            return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass113 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass113, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case -906021636:
                                        toolContext3 = toolContext;
                                        obj4 = coroutine_suspended;
                                        obj5 = null;
                                        if (strStr$default4.equals("select")) {
                                            pairRef$default = Args.ref$default(args, false, 1, null);
                                            if (pairRef$default == null) {
                                                throw new ArgError("ref", "required for action select");
                                            }
                                            strStr$default2 = Args.str$default(args, "option", 0, 200, 2, null);
                                            if (strStr$default2 == null) {
                                                throw new ArgError("option", "required for action select");
                                            }
                                            AnonymousClass5 anonymousClass114 = new AnonymousClass5(toolContext3, web, strStr$default2, null);
                                            anonymousClass2.label = 4;
                                            objAnswerDialog = ScreenContextKt.withPortRef(toolContext3, pairRef$default, anonymousClass114, anonymousClass2);
                                            if (objAnswerDialog == obj4) {
                                                return obj4;
                                            }
                                            return objAnswerDialog;
                                        }
                                        anonymousClass2 = anonymousClass2;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        toolContext2 = toolContext3;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass115 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass115, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case 106079:
                                        toolContext3 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj5 = null;
                                        if (!strStr$default4.equals("key")) {
                                            obj3 = obj5;
                                            toolContext2 = toolContext3;
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.label = 7;
                                            obj8 = obj2;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPoint2 = (WebPoint) objAnswerDialog;
                                            if (webPoint2 == null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                            }
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.L$3 = webPoint2;
                                            anonymousClass2.label = 8;
                                            objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPort3 = web;
                                            args2 = args;
                                            webPoint3 = webPoint2;
                                            toolContext7 = toolContext2;
                                            webPoint4 = (WebPoint) objAnswerDialog;
                                            if (webPoint4 != null) {
                                                throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                            }
                                            numM7932int = args2.m7932int("steps", 1, 50);
                                            if (numM7932int != null) {
                                                iIntValue = numM7932int.intValue();
                                            } else {
                                                iIntValue = 10;
                                            }
                                            AnonymousClass7 anonymousClass116 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                            anonymousClass2.L$0 = obj3;
                                            anonymousClass2.L$1 = obj3;
                                            anonymousClass2.L$2 = obj3;
                                            anonymousClass2.L$3 = obj3;
                                            anonymousClass2.label = 9;
                                            objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass116, anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            return objAnswerDialog;
                                        }
                                        i2 = i;
                                        strStr$default3 = Args.str$default(args, "key", 0, 60, 2, null);
                                        if (strStr$default3 == null) {
                                            throw new ArgError("key", "required for action key");
                                        }
                                        combo = CdpKeys.INSTANCE.parseCombo(strStr$default3);
                                        if (combo == null) {
                                            throw new ArgError("key", "not a supported key or combination: '" + strStr$default3 + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                        }
                                        modifiers = combo.getModifiers();
                                        if (modifiers instanceof Collection) {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        }
                                        dwell = WebCapabilityKt.getDwell(toolContext);
                                        if (dwell != null) {
                                            anonymousClass2.L$0 = toolContext3;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.L$2 = combo;
                                            anonymousClass2.label = i2;
                                            obj6 = obj2;
                                            objBefore$default = PageDwell.before$default(dwell, null, web, false, anonymousClass2, 5, null);
                                            if (objBefore$default == obj6) {
                                                return obj6;
                                            }
                                            toolContext4 = toolContext3;
                                            webPort = web;
                                            objAnswerDialog = objBefore$default;
                                            keyCombo = combo;
                                            combo = keyCombo;
                                            web = webPort;
                                        } else {
                                            obj6 = obj2;
                                            anonymousClass2 = anonymousClass2;
                                            toolContext4 = toolContext3;
                                        }
                                        anonymousClass2.L$0 = toolContext4;
                                        anonymousClass2.L$1 = obj5;
                                        anonymousClass2.L$2 = obj5;
                                        anonymousClass2.label = 3;
                                        objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                                        if (objAnswerDialog == obj6) {
                                            return obj6;
                                        }
                                        toolContext6 = toolContext4;
                                        return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                                    case 99469628:
                                        if (strStr$default4.equals("hover")) {
                                            anonymousClass2.L$0 = toolContext;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.label = 5;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            obj7 = coroutine_suspended;
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            toolContext5 = toolContext;
                                            webPort2 = web;
                                            webPoint = (WebPoint) objAnswerDialog;
                                            if (webPoint != null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y");
                                            }
                                            AnonymousClass6 anonymousClass117 = new AnonymousClass6(toolContext5, webPort2, null);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.label = 6;
                                            objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass117, anonymousClass2);
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            return objAnswerDialog;
                                        }
                                    default:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass118 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass118, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                }
                            }
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        case 99469628:
                            if (strStr$default4.equals("hover")) {
                                coroutine_suspended = coroutine_suspended;
                                of = SetsKt.setOf((Object[]) new String[]{"ref", "snapshotId", "x", "y"});
                                i = 2;
                                it = args.getO().keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next5 = it.next();
                                        str2 = (String) next5;
                                        if (Intrinsics.areEqual(str2, "action")) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                str = (String) obj;
                                if (str != null) {
                                    throw new ArgError(str, "not used by action " + strStr$default4);
                                }
                                web = WebCapabilityKt.getWeb(toolContext);
                                Intrinsics.checkNotNull(web);
                                switch (strStr$default4.hashCode()) {
                                    case -1332085432:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        if (strStr$default4.equals("dialog")) {
                                            strStr$default = Args.str$default(args, TaskService.EXTRA_ANSWER, 0, 0, 6, null);
                                            if (strStr$default == null) {
                                                throw new ArgError(TaskService.EXTRA_ANSWER, "required for action dialog: accept or dismiss");
                                            }
                                            if (Intrinsics.areEqual(strStr$default, "accept")) {
                                                break;
                                            }
                                            boolean zAreEqual5 = Intrinsics.areEqual(strStr$default, "accept");
                                            String strStr$default9 = Args.str$default(args, "text", 0, 2000, 2, null);
                                            anonymousClass2.L$0 = toolContext2;
                                            anonymousClass2.label = 1;
                                            objAnswerDialog = web.answerDialog(zAreEqual5, strStr$default9, anonymousClass2);
                                            if (objAnswerDialog == obj2) {
                                                return obj2;
                                            }
                                            return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass119 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass119, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case -906021636:
                                        toolContext3 = toolContext;
                                        obj4 = coroutine_suspended;
                                        obj5 = null;
                                        if (strStr$default4.equals("select")) {
                                            pairRef$default = Args.ref$default(args, false, 1, null);
                                            if (pairRef$default == null) {
                                                throw new ArgError("ref", "required for action select");
                                            }
                                            strStr$default2 = Args.str$default(args, "option", 0, 200, 2, null);
                                            if (strStr$default2 == null) {
                                                throw new ArgError("option", "required for action select");
                                            }
                                            AnonymousClass5 anonymousClass1110 = new AnonymousClass5(toolContext3, web, strStr$default2, null);
                                            anonymousClass2.label = 4;
                                            objAnswerDialog = ScreenContextKt.withPortRef(toolContext3, pairRef$default, anonymousClass1110, anonymousClass2);
                                            if (objAnswerDialog == obj4) {
                                                return obj4;
                                            }
                                            return objAnswerDialog;
                                        }
                                        anonymousClass2 = anonymousClass2;
                                        obj2 = obj4;
                                        obj3 = obj5;
                                        toolContext2 = toolContext3;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass1111 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass1111, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                    case 106079:
                                        toolContext3 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj5 = null;
                                        if (!strStr$default4.equals("key")) {
                                            obj3 = obj5;
                                            toolContext2 = toolContext3;
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.label = 7;
                                            obj8 = obj2;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPoint2 = (WebPoint) objAnswerDialog;
                                            if (webPoint2 == null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                            }
                                            anonymousClass2.L$0 = args;
                                            anonymousClass2.L$1 = toolContext2;
                                            anonymousClass2.L$2 = web;
                                            anonymousClass2.L$3 = webPoint2;
                                            anonymousClass2.label = 8;
                                            objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            webPort3 = web;
                                            args2 = args;
                                            webPoint3 = webPoint2;
                                            toolContext7 = toolContext2;
                                            webPoint4 = (WebPoint) objAnswerDialog;
                                            if (webPoint4 != null) {
                                                throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                            }
                                            numM7932int = args2.m7932int("steps", 1, 50);
                                            if (numM7932int != null) {
                                                iIntValue = numM7932int.intValue();
                                            } else {
                                                iIntValue = 10;
                                            }
                                            AnonymousClass7 anonymousClass1112 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                            anonymousClass2.L$0 = obj3;
                                            anonymousClass2.L$1 = obj3;
                                            anonymousClass2.L$2 = obj3;
                                            anonymousClass2.L$3 = obj3;
                                            anonymousClass2.label = 9;
                                            objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass1112, anonymousClass2);
                                            if (objAnswerDialog == obj8) {
                                                return obj8;
                                            }
                                            return objAnswerDialog;
                                        }
                                        i2 = i;
                                        strStr$default3 = Args.str$default(args, "key", 0, 60, 2, null);
                                        if (strStr$default3 == null) {
                                            throw new ArgError("key", "required for action key");
                                        }
                                        combo = CdpKeys.INSTANCE.parseCombo(strStr$default3);
                                        if (combo == null) {
                                            throw new ArgError("key", "not a supported key or combination: '" + strStr$default3 + "'. Use names like Enter, Escape, Tab, ArrowDown, Control+A, Shift+Tab");
                                        }
                                        modifiers = combo.getModifiers();
                                        if (modifiers instanceof Collection) {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        } else {
                                            while (true) {
                                                if (keyModifier != KeyModifier.Control) {
                                                }
                                                if (InteractKt.CLIPBOARD_KEYS.contains(combo.getKey().getCode())) {
                                                    throw new ArgError("key", "clipboard shortcuts (copy, cut, paste) are not allowed; use web_type_text to enter text");
                                                }
                                            }
                                        }
                                        dwell = WebCapabilityKt.getDwell(toolContext);
                                        if (dwell != null) {
                                            anonymousClass2.L$0 = toolContext3;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.L$2 = combo;
                                            anonymousClass2.label = i2;
                                            obj6 = obj2;
                                            objBefore$default = PageDwell.before$default(dwell, null, web, false, anonymousClass2, 5, null);
                                            if (objBefore$default == obj6) {
                                                return obj6;
                                            }
                                            toolContext4 = toolContext3;
                                            webPort = web;
                                            objAnswerDialog = objBefore$default;
                                            keyCombo = combo;
                                            combo = keyCombo;
                                            web = webPort;
                                        } else {
                                            obj6 = obj2;
                                            anonymousClass2 = anonymousClass2;
                                            toolContext4 = toolContext3;
                                        }
                                        anonymousClass2.L$0 = toolContext4;
                                        anonymousClass2.L$1 = obj5;
                                        anonymousClass2.L$2 = obj5;
                                        anonymousClass2.label = 3;
                                        objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                                        if (objAnswerDialog == obj6) {
                                            return obj6;
                                        }
                                        toolContext6 = toolContext4;
                                        return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                                    case 99469628:
                                        if (strStr$default4.equals("hover")) {
                                            anonymousClass2.L$0 = toolContext;
                                            anonymousClass2.L$1 = web;
                                            anonymousClass2.label = 5;
                                            objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                            obj7 = coroutine_suspended;
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            toolContext5 = toolContext;
                                            webPort2 = web;
                                            webPoint = (WebPoint) objAnswerDialog;
                                            if (webPoint != null) {
                                                throw new ArgError("ref", "give ref+snapshotId or x+y");
                                            }
                                            AnonymousClass6 anonymousClass1113 = new AnonymousClass6(toolContext5, webPort2, null);
                                            anonymousClass2.L$0 = null;
                                            anonymousClass2.L$1 = null;
                                            anonymousClass2.label = 6;
                                            objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass1113, anonymousClass2);
                                            if (objAnswerDialog == obj7) {
                                                return obj7;
                                            }
                                            return objAnswerDialog;
                                        }
                                    default:
                                        this = this;
                                        args = args;
                                        toolContext2 = toolContext;
                                        obj2 = coroutine_suspended;
                                        obj3 = null;
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.label = 7;
                                        obj8 = obj2;
                                        objAnswerDialog = point(args, toolContext, "ref", "x", "y", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPoint2 = (WebPoint) objAnswerDialog;
                                        if (webPoint2 == null) {
                                            throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                                        }
                                        anonymousClass2.L$0 = args;
                                        anonymousClass2.L$1 = toolContext2;
                                        anonymousClass2.L$2 = web;
                                        anonymousClass2.L$3 = webPoint2;
                                        anonymousClass2.label = 8;
                                        objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        webPort3 = web;
                                        args2 = args;
                                        webPoint3 = webPoint2;
                                        toolContext7 = toolContext2;
                                        webPoint4 = (WebPoint) objAnswerDialog;
                                        if (webPoint4 != null) {
                                            throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                                        }
                                        numM7932int = args2.m7932int("steps", 1, 50);
                                        if (numM7932int != null) {
                                            iIntValue = numM7932int.intValue();
                                        } else {
                                            iIntValue = 10;
                                        }
                                        AnonymousClass7 anonymousClass1114 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                                        anonymousClass2.L$0 = obj3;
                                        anonymousClass2.L$1 = obj3;
                                        anonymousClass2.L$2 = obj3;
                                        anonymousClass2.L$3 = obj3;
                                        anonymousClass2.label = 9;
                                        objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass1114, anonymousClass2);
                                        if (objAnswerDialog == obj8) {
                                            return obj8;
                                        }
                                        return objAnswerDialog;
                                }
                            }
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                        default:
                            throw new ArgError("action", "must be hover, drag, select, key or dialog");
                    }
                case 1:
                    ToolContext toolContext8 = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    toolContext2 = toolContext8;
                    return ScreenContextKt.action(toolContext2, (ActionResult) objAnswerDialog);
                case 2:
                    keyCombo = (KeyCombo) anonymousClass2.L$2;
                    webPort = (WebPort) anonymousClass2.L$1;
                    toolContext4 = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    obj5 = null;
                    obj6 = coroutine_suspended;
                    combo = keyCombo;
                    web = webPort;
                    anonymousClass2.L$0 = toolContext4;
                    anonymousClass2.L$1 = obj5;
                    anonymousClass2.L$2 = obj5;
                    anonymousClass2.label = 3;
                    objAnswerDialog = web.pressCombo(combo, anonymousClass2);
                    if (objAnswerDialog == obj6) {
                        return obj6;
                    }
                    toolContext6 = toolContext4;
                    return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                case 3:
                    toolContext6 = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    return ScreenContextKt.action(toolContext6, (ActionResult) objAnswerDialog);
                case 4:
                    ResultKt.throwOnFailure(objAnswerDialog);
                    return objAnswerDialog;
                case 5:
                    webPort2 = (WebPort) anonymousClass2.L$1;
                    toolContext5 = (ToolContext) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    obj7 = coroutine_suspended;
                    webPoint = (WebPoint) objAnswerDialog;
                    if (webPoint != null) {
                        throw new ArgError("ref", "give ref+snapshotId or x+y");
                    }
                    AnonymousClass6 anonymousClass1115 = new AnonymousClass6(toolContext5, webPort2, null);
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.label = 6;
                    objAnswerDialog = withPortPoint(webPoint, toolContext5, anonymousClass1115, anonymousClass2);
                    if (objAnswerDialog == obj7) {
                        return obj7;
                    }
                    return objAnswerDialog;
                case 6:
                    ResultKt.throwOnFailure(objAnswerDialog);
                    return objAnswerDialog;
                case 7:
                    WebPort webPort4 = (WebPort) anonymousClass2.L$2;
                    ToolContext toolContext9 = (ToolContext) anonymousClass2.L$1;
                    Args args3 = (Args) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    this = this;
                    web = webPort4;
                    args = args3;
                    obj3 = null;
                    obj8 = coroutine_suspended;
                    toolContext2 = toolContext9;
                    webPoint2 = (WebPoint) objAnswerDialog;
                    if (webPoint2 == null) {
                        throw new ArgError("ref", "give ref+snapshotId or x+y for where the drag starts");
                    }
                    anonymousClass2.L$0 = args;
                    anonymousClass2.L$1 = toolContext2;
                    anonymousClass2.L$2 = web;
                    anonymousClass2.L$3 = webPoint2;
                    anonymousClass2.label = 8;
                    objAnswerDialog = point(args, toolContext2, "toRef", "toX", "toY", anonymousClass2);
                    if (objAnswerDialog == obj8) {
                        return obj8;
                    }
                    webPort3 = web;
                    args2 = args;
                    webPoint3 = webPoint2;
                    toolContext7 = toolContext2;
                    webPoint4 = (WebPoint) objAnswerDialog;
                    if (webPoint4 != null) {
                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                    }
                    numM7932int = args2.m7932int("steps", 1, 50);
                    if (numM7932int != null) {
                        iIntValue = numM7932int.intValue();
                    } else {
                        iIntValue = 10;
                    }
                    AnonymousClass7 anonymousClass1116 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                    anonymousClass2.L$0 = obj3;
                    anonymousClass2.L$1 = obj3;
                    anonymousClass2.L$2 = obj3;
                    anonymousClass2.L$3 = obj3;
                    anonymousClass2.label = 9;
                    objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass1116, anonymousClass2);
                    if (objAnswerDialog == obj8) {
                        return obj8;
                    }
                    return objAnswerDialog;
                case 8:
                    webPoint3 = (WebPoint) anonymousClass2.L$3;
                    WebPort webPort5 = (WebPort) anonymousClass2.L$2;
                    toolContext7 = (ToolContext) anonymousClass2.L$1;
                    args2 = (Args) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAnswerDialog);
                    this = this;
                    webPort3 = webPort5;
                    obj3 = null;
                    obj8 = coroutine_suspended;
                    webPoint4 = (WebPoint) objAnswerDialog;
                    if (webPoint4 != null) {
                        throw new ArgError("toRef", "give toRef (with snapshotId) or toX+toY for where the drag ends");
                    }
                    numM7932int = args2.m7932int("steps", 1, 50);
                    if (numM7932int != null) {
                        iIntValue = numM7932int.intValue();
                    } else {
                        iIntValue = 10;
                    }
                    AnonymousClass7 anonymousClass1117 = new AnonymousClass7(webPoint4, toolContext7, webPort3, iIntValue, null);
                    anonymousClass2.L$0 = obj3;
                    anonymousClass2.L$1 = obj3;
                    anonymousClass2.L$2 = obj3;
                    anonymousClass2.L$3 = obj3;
                    anonymousClass2.label = 9;
                    objAnswerDialog = this.withPortPoint(webPoint3, toolContext7, anonymousClass1117, anonymousClass2);
                    if (objAnswerDialog == obj8) {
                        return obj8;
                    }
                    return objAnswerDialog;
                case 9:
                    ResultKt.throwOnFailure(objAnswerDialog);
                    return objAnswerDialog;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (DwellStop e) {
            return DwellStopKt.dwellStopped(e);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$execute$5, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "r", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact$execute$5", f = "Interact.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Pair<? extends String, ? extends String>, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ String $option;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(ToolContext toolContext, WebPort webPort, String str, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$w = webPort;
            this.$option = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$ctx, this.$w, this.$option, continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends String, ? extends String> pair, Continuation<? super ToolExecution> continuation) {
            return invoke2((Pair<String, String>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<String, String> pair, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass5) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Pair pair = (Pair) this.L$0;
                ToolContext toolContext2 = this.$ctx;
                WebPort webPort = this.$w;
                Intrinsics.checkNotNull(pair);
                this.L$0 = toolContext2;
                this.label = 1;
                obj = webPort.selectOption((String) pair.getFirst(), (String) pair.getSecond(), this.$option, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = toolContext2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext = (ToolContext) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return ScreenContextKt.action(toolContext, (ActionResult) obj);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$execute$6, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact$execute$6", f = "Interact.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(ToolContext toolContext, WebPort webPort, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$ctx = toolContext;
            this.$w = webPort;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$ctx, this.$w, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass6) create(webPoint, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ToolContext toolContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebPoint webPoint = (WebPoint) this.L$0;
                ToolContext toolContext2 = this.$ctx;
                this.L$0 = toolContext2;
                this.label = 1;
                obj = this.$w.hover(webPoint, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext = toolContext2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext = (ToolContext) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return ScreenContextKt.action(toolContext, (ActionResult) obj);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$execute$7, reason: invalid class name */
    /* JADX INFO: compiled from: Interact.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "pf", "Lcom/wangzan101/mika/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact$execute$7", f = "Interact.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ ToolContext $ctx;
        final /* synthetic */ int $steps;
        final /* synthetic */ WebPoint $to;
        final /* synthetic */ WebPort $w;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(WebPoint webPoint, ToolContext toolContext, WebPort webPort, int i, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$to = webPoint;
            this.$ctx = toolContext;
            this.$w = webPort;
            this.$steps = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$to, this.$ctx, this.$w, this.$steps, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass7) create(webPoint, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.Interact$execute$7$1, reason: invalid class name */
        /* JADX INFO: compiled from: Interact.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "pt", "Lcom/wangzan101/mika/core/cap/web/WebPoint;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.Interact$execute$7$1", f = "Interact.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<WebPoint, Continuation<? super ToolExecution>, Object> {
            final /* synthetic */ ToolContext $ctx;
            final /* synthetic */ WebPoint $pf;
            final /* synthetic */ int $steps;
            final /* synthetic */ WebPort $w;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ToolContext toolContext, WebPort webPort, WebPoint webPoint, int i, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$ctx = toolContext;
                this.$w = webPort;
                this.$pf = webPoint;
                this.$steps = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$ctx, this.$w, this.$pf, this.$steps, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(WebPoint webPoint, Continuation<? super ToolExecution> continuation) {
                return ((AnonymousClass1) create(webPoint, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ToolContext toolContext;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    WebPoint webPoint = (WebPoint) this.L$0;
                    ToolContext toolContext2 = this.$ctx;
                    this.L$0 = toolContext2;
                    this.label = 1;
                    obj = this.$w.drag(this.$pf, webPoint, this.$steps, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    toolContext = toolContext2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    toolContext = (ToolContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return ScreenContextKt.action(toolContext, (ActionResult) obj);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebPoint webPoint = (WebPoint) this.L$0;
                this.label = 1;
                obj = Interact.INSTANCE.withPortPoint(this.$to, this.$ctx, new AnonymousClass1(this.$ctx, this.$w, webPoint, this.$steps, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object point(Args args, ToolContext toolContext, String str, String str2, String str3, Continuation<? super WebPoint> continuation) throws ArgError {
        C13091 c13091;
        Integer num;
        Integer num2;
        if (continuation instanceof C13091) {
            c13091 = (C13091) continuation;
            if ((c13091.label & Integer.MIN_VALUE) != 0) {
                c13091.label -= Integer.MIN_VALUE;
            } else {
                c13091 = new C13091(continuation);
            }
        } else {
            c13091 = new C13091(continuation);
        }
        Object objLastOrSnapshot = c13091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13091.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLastOrSnapshot);
            String strStr$default = Args.str$default(args, str, 0, 0, 6, null);
            Integer numCoord = args.coord(str2);
            Integer numCoord2 = args.coord(str3);
            if (strStr$default != null) {
                if (numCoord != null || numCoord2 != null) {
                    throw new ArgError(str2, "give either " + str + " or " + str2 + "+" + str3 + ", not both");
                }
                if (!ArgsKt.getPAGE_REF_RE().matches(strStr$default)) {
                    throw new ArgError(str, "must look like @e3");
                }
                String strStr$default2 = Args.str$default(args, "snapshotId", 0, 0, 6, null);
                if (strStr$default2 == null) {
                    throw new ArgError("snapshotId", "required when " + str + " is given");
                }
                return new WebPoint.Ref(strStr$default, strStr$default2);
            }
            if ((numCoord == null) != (numCoord2 == null)) {
                throw new ArgError(numCoord == null ? str2 : str3, "give both " + str2 + " and " + str3);
            }
            if (numCoord == null) {
                return null;
            }
            c13091.L$0 = numCoord;
            c13091.L$1 = numCoord2;
            c13091.label = 1;
            objLastOrSnapshot = ScreenContextKt.lastOrSnapshot(toolContext, c13091);
            if (objLastOrSnapshot == coroutine_suspended) {
                return coroutine_suspended;
            }
            num = numCoord;
            num2 = numCoord2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num2 = (Integer) c13091.L$1;
            num = (Integer) c13091.L$0;
            ResultKt.throwOnFailure(objLastOrSnapshot);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objLastOrSnapshot;
        int px = ScreenSessionKt.toPx(num.intValue(), screenSnapshot.getWidth());
        Intrinsics.checkNotNull(num2);
        return new WebPoint.Xy(px, ScreenSessionKt.toPx(num2.intValue(), screenSnapshot.getHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object withPortPoint(WebPoint webPoint, ToolContext toolContext, Function2<? super WebPoint, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation) {
        RefStabilizer stabilizer = ScreenContextKt.getSession(toolContext).getStabilizer();
        if (!(webPoint instanceof WebPoint.Ref) || stabilizer == null) {
            return function2.invoke(webPoint, continuation);
        }
        WebPoint.Ref ref = (WebPoint.Ref) webPoint;
        Resolved resolvedResolve = stabilizer.resolve(ref.getRef(), ref.getSnapshotId());
        if (resolvedResolve instanceof Resolved.Current) {
            Resolved.Current current = (Resolved.Current) resolvedResolve;
            return function2.invoke(new WebPoint.Ref(current.getPortRef(), current.getPortSnapshotId()), continuation);
        }
        if (resolvedResolve instanceof Resolved.Stale) {
            return ToolResultsKt.refExpired(Feedback.INSTANCE.get("ref_expired"), ((Resolved.Stale) resolvedResolve).getCause().getWire());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        List<UiElement> elements;
        Object next;
        String name;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String[] strArr = new String[5];
        strArr[0] = EvidenceLogKt.argStr(o, "action");
        strArr[1] = EvidenceLogKt.argStr(o, TaskService.EXTRA_ANSWER);
        String strArgStr = EvidenceLogKt.argStr(o, "key");
        if (strArgStr == null) {
            String strArgStr2 = EvidenceLogKt.argStr(o, "option");
            strArgStr = strArgStr2 != null ? "「" + StringsKt.take(strArgStr2, 40) + "」" : null;
        }
        strArr[2] = strArgStr;
        String strArgStr3 = EvidenceLogKt.argStr(o, "ref");
        if (strArgStr3 != null) {
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(ctx);
            if (lastSnapshot != null && (elements = lastSnapshot.getElements()) != null) {
                Iterator<T> it = elements.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((UiElement) next).getRef(), strArgStr3));
                UiElement uiElement = (UiElement) next;
                if (uiElement != null && (name = uiElement.getName()) != null) {
                    if (StringsKt.isBlank(name)) {
                        name = null;
                    }
                    if (name != null) {
                        strArgStr3 = name;
                    }
                }
            }
        } else {
            strArgStr3 = null;
        }
        strArr[3] = strArgStr3;
        String strArgStr4 = EvidenceLogKt.argStr(o, "toRef");
        strArr[4] = strArgStr4 != null ? "→ " + strArgStr4 : null;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
