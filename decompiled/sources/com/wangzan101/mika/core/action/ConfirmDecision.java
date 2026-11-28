package com.wangzan101.mika.core.action;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.safety.gate.IrrevAction;
import com.wangzan101.mika.core.safety.gate.Irreversible;
import com.wangzan101.mika.core.safety.gate.IrreversibleDetector;
import com.wangzan101.mika.core.safety.gate.Permit;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionTarget;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ConfirmDecision.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u00013BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\"\u0010%\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002JR\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020)2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010*\u001a\u0004\u0018\u00010\u00112\b\u0010+\u001a\u0004\u0018\u00010\u0011H\u0002J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0011J'\u0010.\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00102R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00064"}, d2 = {"Lcom/wangzan101/mika/core/action/ConfirmDecision;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "confirmations", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "approvals", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "risks", "Lcom/wangzan101/mika/core/action/RiskJudge;", "recorder", "Lcom/wangzan101/mika/core/action/ActionRecorder;", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "autonomous", "", "selfPackage", "", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;Lcom/wangzan101/mika/core/action/ApprovalSettings;Lcom/wangzan101/mika/core/action/RiskJudge;Lcom/wangzan101/mika/core/action/ActionRecorder;Lcom/wangzan101/mika/core/run/RunProvenance;ZLjava/lang/String;)V", "value", "outwardSite", "getOutwardSite", "()Ljava/lang/String;", "judge", "Lcom/wangzan101/mika/core/action/Decision;", "tool", "args", "Lkotlinx/serialization/json/JsonObject;", "origin", "Lcom/wangzan101/mika/core/action/Origin;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/action/Origin;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outward", "hit", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "ownApp", "approve", UiStates.CHECKED, "risk", "Lcom/wangzan101/mika/core/action/Risk;", "typing", "seen", "noteWrite", "", "unresolvedDetail", "readAgeMs", "", "freshRead", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/Long;Z)Ljava/lang/String;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfirmDecision {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ApprovalSettings approvals;
    private final boolean autonomous;
    private final ConfirmationGate confirmations;
    private String outwardSite;
    private final RunProvenance provenance;
    private final ActionRecorder recorder;
    private final RiskJudge risks;
    private final String selfPackage;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ConfirmDecision$judge$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ConfirmDecision", f = "ConfirmDecision.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {88}, m = "judge", n = {"tool", "args", "origin", "policy", "target", "aim", UiStates.CHECKED, "verb", "typing", "snap"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return ConfirmDecision.this.judge(null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScreenSnapshot judge$lambda$1(ScreenSnapshot screenSnapshot, ScreenSnapshot screenSnapshot2) {
        return screenSnapshot == null ? screenSnapshot2 : screenSnapshot;
    }

    public ConfirmDecision(ToolDispatcher tools, ConfirmationGate confirmationGate, ApprovalSettings approvals, RiskJudge risks, ActionRecorder actionRecorder, RunProvenance provenance, boolean z, String str) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(risks, "risks");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        this.tools = tools;
        this.confirmations = confirmationGate;
        this.approvals = approvals;
        this.risks = risks;
        this.recorder = actionRecorder;
        this.provenance = provenance;
        this.autonomous = z;
        this.selfPackage = str;
    }

    public /* synthetic */ ConfirmDecision(ToolDispatcher toolDispatcher, ConfirmationGate confirmationGate, ApprovalSettings approvalSettings, RiskJudge riskJudge, ActionRecorder actionRecorder, RunProvenance runProvenance, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, confirmationGate, (i & 4) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i & 8) != 0 ? ClassifiedRisk.INSTANCE : riskJudge, (i & 16) != 0 ? null : actionRecorder, (i & 32) != 0 ? new RunProvenance(null, null, 3, null) : runProvenance, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str);
    }

    public final String getOutwardSite() {
        return this.outwardSite;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object judge(String str, JsonObject jsonObject, Origin origin, Continuation<? super Decision> continuation) {
        AnonymousClass1 anonymousClass1;
        ActionTarget actionTarget;
        GateTarget gateTarget;
        OriginPolicy originPolicy;
        Verb verb;
        final ScreenSnapshot screenSnapshot;
        JsonObject jsonObject2;
        String str2;
        Origin origin2;
        JsonObject jsonObject3;
        Decision traced;
        String str3 = str;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String contentOrNull = null;
            this.outwardSite = null;
            if (this.autonomous || this.approvals.getAuto()) {
                GateTarget gateTarget2 = this.tools.gateTarget(str3);
                if (IrreversibleDetector.INSTANCE.needsCheck(gateTarget2, jsonObject)) {
                    ActionTarget actionTarget2 = ScreenContextKt.getInterfaces(this.tools).actionTarget(this.tools.declared$core(str3), jsonObject);
                    this.outwardSite = outward(IrreversibleDetector.classify$default(IrreversibleDetector.INSTANCE, gateTarget2, actionTarget2.getArgs(), actionTarget2.getAimed(), null, 8, null), actionTarget2.getAimed());
                }
                return Decision.Clear.INSTANCE;
            }
            OriginPolicy policy = origin.getPolicy();
            GateTarget gateTarget3 = this.tools.gateTarget(str3);
            ActionTarget actionTarget3 = ScreenContextKt.getInterfaces(this.tools).actionTarget(this.tools.declared$core(str3), jsonObject);
            JsonObject args = actionTarget3.getArgs();
            if (ownApp(str3, jsonObject, actionTarget3.getAimed())) {
                return Decision.OwnApp.INSTANCE;
            }
            Risk riskApprovalRisk = this.tools.approvalRisk(str3, args);
            if (riskApprovalRisk != null) {
                Decision decisionApprove = approve(str, args, origin, null, riskApprovalRisk, null, null, null);
                return decisionApprove == null ? Decision.Clear.INSTANCE : decisionApprove;
            }
            if (this.confirmations == null && !policy.getJudgeWithoutGate()) {
                return Decision.Clear.INSTANCE;
            }
            Verb verb2 = this.tools.verb(str3);
            if (verb2 == Verb.TypeText) {
                Object obj2 = jsonObject.get("text");
                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                if (jsonPrimitive != null) {
                    contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                }
            }
            if (!IrreversibleDetector.INSTANCE.needsCheck(gateTarget3, jsonObject)) {
                return Decision.Clear.INSTANCE;
            }
            ScreenSnapshot aimed = actionTarget3.getAimed();
            anonymousClass1.L$0 = str3;
            anonymousClass1.L$1 = jsonObject;
            anonymousClass1.L$2 = origin;
            anonymousClass1.L$3 = policy;
            anonymousClass1.L$4 = gateTarget3;
            anonymousClass1.L$5 = actionTarget3;
            anonymousClass1.L$6 = args;
            anonymousClass1.L$7 = verb2;
            anonymousClass1.L$8 = contentOrNull;
            anonymousClass1.L$9 = aimed;
            anonymousClass1.label = 1;
            Object objNow = actionTarget3.now(anonymousClass1);
            if (objNow == coroutine_suspended) {
                return coroutine_suspended;
            }
            actionTarget = actionTarget3;
            gateTarget = gateTarget3;
            originPolicy = policy;
            verb = verb2;
            screenSnapshot = aimed;
            jsonObject2 = jsonObject;
            str2 = contentOrNull;
            obj = objNow;
            origin2 = origin;
            jsonObject3 = args;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) anonymousClass1.L$9;
            String str4 = (String) anonymousClass1.L$8;
            verb = (Verb) anonymousClass1.L$7;
            JsonObject jsonObject4 = (JsonObject) anonymousClass1.L$6;
            ActionTarget actionTarget4 = (ActionTarget) anonymousClass1.L$5;
            GateTarget gateTarget4 = (GateTarget) anonymousClass1.L$4;
            OriginPolicy originPolicy2 = (OriginPolicy) anonymousClass1.L$3;
            Origin origin3 = (Origin) anonymousClass1.L$2;
            jsonObject2 = (JsonObject) anonymousClass1.L$1;
            String str5 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            jsonObject3 = jsonObject4;
            actionTarget = actionTarget4;
            gateTarget = gateTarget4;
            originPolicy = originPolicy2;
            str2 = str4;
            str3 = str5;
            origin2 = origin3;
            screenSnapshot = screenSnapshot2;
        }
        final ScreenSnapshot screenSnapshot3 = (ScreenSnapshot) obj;
        if (ownApp(str3, jsonObject2, screenSnapshot3)) {
            return Decision.OwnApp.INSTANCE;
        }
        String seen = actionTarget.getSeen();
        Irreversible irreversibleClassify = IrreversibleDetector.INSTANCE.classify(gateTarget, jsonObject3, screenSnapshot, screenSnapshot3);
        Risk riskAssess = this.risks.assess(verb, irreversibleClassify, new Function0() { // from class: com.wangzan101.mika.core.action.ConfirmDecision$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmDecision.judge$lambda$1(screenSnapshot3, screenSnapshot);
            }
        });
        this.outwardSite = outward(irreversibleClassify, screenSnapshot3 == null ? screenSnapshot : screenSnapshot3);
        Decision decisionApprove2 = approve(str3, jsonObject3, origin2, irreversibleClassify, riskAssess, screenSnapshot3 == null ? screenSnapshot : screenSnapshot3, str2, seen);
        if (decisionApprove2 != null) {
            return decisionApprove2;
        }
        if (irreversibleClassify != null || !IrreversibleDetector.INSTANCE.unresolved(gateTarget, jsonObject3, screenSnapshot, screenSnapshot3)) {
            return Decision.Clear.INSTANCE;
        }
        if (originPolicy.getRefuseUnresolved()) {
            traced = Decision.Unresolved.INSTANCE;
        } else {
            traced = new Decision.Traced(unresolvedDetail(jsonObject2, actionTarget.getReadAgeMs(), screenSnapshot3 != null));
        }
        return traced;
    }

    private final String outward(Irreversible hit, ScreenSnapshot screen) {
        if ((hit != null ? hit.getAction() : null) != IrrevAction.send) {
            if ((hit != null ? hit.getAction() : null) != IrrevAction.submit) {
                return null;
            }
        }
        return OutwardPacing.INSTANCE.siteOf(screen != null ? screen.getPackageName() : null, (screen != null ? screen.getWeb() : null) != null);
    }

    private final boolean ownApp(String tool, JsonObject args, ScreenSnapshot screen) {
        String contentOrNull;
        String str = this.selfPackage;
        if (str == null || !this.tools.writesScreen(tool)) {
            return false;
        }
        if (Intrinsics.areEqual(screen != null ? screen.getPackageName() : null, str)) {
            return true;
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{MainScreenWatch.KEY_PACKAGE, "uri"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            Object obj = args.get(it.next());
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null && StringsKt.contains$default((CharSequence) contentOrNull, (CharSequence) str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final Decision approve(String tool, JsonObject checked, Origin origin, Irreversible hit, Risk risk, ScreenSnapshot screen, String typing, String seen) {
        Irreversible irreversible;
        Permit permitPermits;
        String str;
        String string;
        String name;
        OriginPolicy policy = origin.getPolicy();
        if (hit == null) {
            ConfirmationRequest ask = risk.getAsk();
            Irreversible irreversible2 = ask != null ? new Irreversible(ask.getAction(), ask.getContent()) : null;
            if (irreversible2 == null) {
                IrrevAction irrevAction = IrrevAction.other;
                if (screen != null) {
                    str = tool;
                    UiElement uiElementTarget = ClassifiedRisk.INSTANCE.target(this.tools.verb(tool), checked, screen);
                    if (uiElementTarget != null && (name = uiElementTarget.getName()) != null && (string = StringsKt.trim((CharSequence) name).toString()) != null) {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null) {
                        }
                    }
                    irreversible = new Irreversible(irrevAction, string);
                } else {
                    str = tool;
                }
                string = str;
                irreversible = new Irreversible(irrevAction, string);
            } else {
                irreversible = irreversible2;
            }
        } else {
            irreversible = hit;
        }
        Approval approvalDecide = ApprovalPolicy.INSTANCE.decide(risk, this.provenance);
        if (Intrinsics.areEqual(approvalDecide, Approval.Allow.INSTANCE)) {
            approve$audit(risk, this, origin, tool, irreversible, "allowed");
            return null;
        }
        if (Intrinsics.areEqual(approvalDecide, Approval.Deny.INSTANCE)) {
            Decision.Denied denied = new Decision.Denied(irreversible);
            approve$audit(risk, this, origin, tool, irreversible, "denied");
            return denied;
        }
        if (!Intrinsics.areEqual(approvalDecide, Approval.Ask.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Decision.Required required = new Decision.Required(irreversible, risk.getAsk());
        ConfirmationGate confirmationGate = this.confirmations;
        if (confirmationGate != null) {
            ConfirmationGate confirmationGate2 = policy.getUsesGrant() ? confirmationGate : null;
            if (confirmationGate2 != null) {
                ConfirmationRequest ask2 = risk.getAsk();
                if (ask2 == null || (permitPermits = confirmationGate2.permitsExactly(ask2, origin.getStep())) == null) {
                    permitPermits = confirmationGate2.permits(irreversible, screen, origin.getStep(), typing, CollectionsKt.listOfNotNull(seen));
                }
                if (Intrinsics.areEqual(permitPermits, Permit.Allowed.INSTANCE)) {
                    approve$audit(risk, this, origin, tool, irreversible, "allowed");
                    return null;
                }
                if (Intrinsics.areEqual(permitPermits, Permit.NoGrant.INSTANCE)) {
                    approve$audit(risk, this, origin, tool, irreversible, "required");
                    return required;
                }
                if (!(permitPermits instanceof Permit.Mismatch)) {
                    throw new NoWhenBranchMatchedException();
                }
                Decision.Mismatch mismatch = new Decision.Mismatch(irreversible, ((Permit.Mismatch) permitPermits).getReason());
                approve$audit(risk, this, origin, tool, irreversible, "mismatch");
                return mismatch;
            }
        }
        approve$audit(risk, this, origin, tool, irreversible, "required");
        return required;
    }

    private static final void approve$audit(Risk risk, ConfirmDecision confirmDecision, Origin origin, String str, Irreversible irreversible, String str2) {
        ActionRecorder actionRecorder;
        if ((!Intrinsics.areEqual(str2, "allowed") || risk.getLevel().getOutward() || risk.getPayment()) && (actionRecorder = confirmDecision.recorder) != null) {
            actionRecorder.approval(origin, str, irreversible, risk, str2);
        }
    }

    public final void noteWrite(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        ConfirmationGate confirmationGate = this.confirmations;
        if (confirmationGate != null) {
            confirmationGate.noteWrite(this.tools.verb(tool));
        }
    }

    private static final String unresolvedDetail$arg(JsonObject jsonObject, String str) {
        String contentOrNull;
        JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
        if (jsonElement == null) {
            return null;
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        return (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? jsonElement.toString() : contentOrNull;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    private final String unresolvedDetail(JsonObject args, Long readAgeMs, boolean freshRead) {
        String str;
        String strUnresolvedDetail$arg = unresolvedDetail$arg(args, "ref");
        if (strUnresolvedDetail$arg != null) {
            String strUnresolvedDetail$arg2 = unresolvedDetail$arg(args, "snapshotId");
            if (readAgeMs != null) {
                str = readAgeMs.longValue() + "ms";
                if (str == null) {
                    str = EnvironmentCompat.MEDIA_UNKNOWN;
                }
            } else {
                str = EnvironmentCompat.MEDIA_UNKNOWN;
            }
            return "ref=" + strUnresolvedDetail$arg + " snapshotId=" + strUnresolvedDetail$arg2 + " age=" + str;
        }
        return "x=" + unresolvedDetail$arg(args, "x") + ",y=" + unresolvedDetail$arg(args, "y") + " freshRead=" + freshRead;
    }

    /* JADX INFO: compiled from: ConfirmDecision.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/action/ConfirmDecision$Companion;", "", "<init>", "()V", "mayBeIrreversible", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "tool", "", "args", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean mayBeIrreversible(ToolDispatcher tools, String tool, JsonObject args) {
            Intrinsics.checkNotNullParameter(tools, "tools");
            Intrinsics.checkNotNullParameter(tool, "tool");
            Intrinsics.checkNotNullParameter(args, "args");
            GateTarget gateTarget = tools.gateTarget(tool);
            if (!IrreversibleDetector.INSTANCE.needsCheck(gateTarget, args)) {
                return false;
            }
            ActionTarget actionTarget = ScreenContextKt.getInterfaces(tools).actionTarget(tools.declared$core(tool), args);
            JsonObject args2 = actionTarget.getArgs();
            ScreenSnapshot aimed = actionTarget.getAimed();
            return actionTarget.getBySight() || IrreversibleDetector.classify$default(IrreversibleDetector.INSTANCE, gateTarget, args2, aimed, null, 8, null) != null || IrreversibleDetector.unresolved$default(IrreversibleDetector.INSTANCE, gateTarget, args2, aimed, null, 8, null);
        }
    }
}
