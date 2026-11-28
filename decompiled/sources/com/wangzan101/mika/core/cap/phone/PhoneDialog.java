package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneDialog;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "composite", "", "getComposite", "()Z", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsDialog", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneDialog implements PhoneTool {
    public static final PhoneDialog INSTANCE = new PhoneDialog();
    private static final Verb verb = Verb.PhoneDialog;
    private static final Risk risk = Risk.Write;
    private static final boolean composite = true;
    private static final String label = "检查弹窗";
    private static final ToolDef def = new ToolDef("phone_dialog", Prompts.INSTANCE.tool("phone_dialog", new Pair[0]), MapsKt.mapOf(TuplesKt.to("buttonText", ToolDefKt.str$default("Optional exact visible button label to dismiss the dialog.", null, 2, null))), null, 8, null);

    private PhoneDialog() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return PhoneTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return PhoneTool.DefaultImpls.getCapability(this);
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
    public Entry getEntry() {
        return PhoneTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return PhoneTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return PhoneTool.DefaultImpls.getLogged(this);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return PhoneTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.cap.phone.PhoneTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return PhoneTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return PhoneTool.DefaultImpls.getShowsScreenAfter(this);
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
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return PhoneTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return PhoneTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return PhoneTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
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

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return composite;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneDialog$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneDialog$execute$2", f = "PhoneAdvancedTools.kt", i = {1, 1, 1, 1, 1, 1}, l = {225, 254}, m = "invokeSuspend", n = {"screen", "dialog", "labels", "buttons", "clicked", "error"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ToolContext toolContext, Args args, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.$a = args;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$ctx, this.$a, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x027a  */
        /* JADX WARN: Code duplicated, block: B:103:0x027c  */
        /* JADX WARN: Code duplicated, block: B:106:0x028f  */
        /* JADX WARN: Code duplicated, block: B:110:0x02e3  */
        /* JADX WARN: Code duplicated, block: B:116:0x0315 A[LOOP:1: B:114:0x030f->B:116:0x0315, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:119:0x034e  */
        /* JADX WARN: Code duplicated, block: B:122:0x0359  */
        /* JADX WARN: Code duplicated, block: B:126:0x02f6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x02dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:132:0x00ee A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:135:0x0122 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x008a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:139:0x008a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x0118 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:0x0102 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:44:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:47:0x0108  */
        /* JADX WARN: Code duplicated, block: B:99:0x0270  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlinx.serialization.json.JsonObject] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ScreenSnapshot lastSnapshot;
            Object next;
            UiWindowTree uiWindowTree;
            List arrayList;
            List arrayList2;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object objRun;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            List<UiTreeNode> nodes;
            Iterator it;
            int i;
            JsonObjectBuilder jsonObjectBuilder;
            boolean z;
            boolean z2;
            HashSet hashSet;
            ArrayList arrayList3;
            ArrayList arrayList4;
            String str;
            JsonObject jsonObject;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef3 = (Ref.ObjectRef) this.L$6;
                    Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.L$5;
                    objectRef4 = (Ref.ObjectRef) this.L$4;
                    arrayList2 = (List) this.L$3;
                    arrayList = (List) this.L$2;
                    uiWindowTree = (UiWindowTree) this.L$1;
                    ScreenSnapshot screenSnapshot = (ScreenSnapshot) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef2 = objectRef5;
                    lastSnapshot = screenSnapshot;
                    objRun = obj;
                }
                objectRef3.element = ((ToolExecution) objRun).getContent();
                objectRef = objectRef4;
                jsonObjectBuilder = new JsonObjectBuilder();
                if (objectRef2.element == 0 || !(objectRef.element == 0 || Intrinsics.areEqual(((JsonObject) objectRef.element).get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))))) {
                    z = false;
                } else {
                    z = true;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(z));
                if (uiWindowTree != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "found", Boxing.boxBoolean(z2));
                JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", lastSnapshot.getSnapshotId());
                if (uiWindowTree != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, uiWindowTree.getTitle());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "packageName", uiWindowTree.getPackageName());
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), StringUtils.LF, null, null, 0, null, null, 62, null), 8000));
                hashSet = new HashSet();
                arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (hashSet.add((String) ((Pair) obj2).getFirst())) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList<Pair> arrayList5 = arrayList3;
                arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                for (Pair pair : arrayList5) {
                    String str2 = (String) pair.component1();
                    String str3 = (String) pair.component2();
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "text", str2);
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "ref", str3);
                    arrayList4.add(jsonObjectBuilder2.build());
                }
                jsonObjectBuilder.put("buttons", new JsonArray(arrayList4));
                str = (String) objectRef2.element;
                if (str != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
                }
                jsonObject = (JsonObject) objectRef.element;
                if (jsonObject != null) {
                    jsonObjectBuilder.put("action", jsonObject);
                    Unit unit = Unit.INSTANCE;
                }
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (ScreenSession.observe$default(ScreenContextKt.getSession(this.$ctx), false, false, false, this, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lastSnapshot = ScreenContextKt.getSession(this.$ctx).getLastSnapshot();
            if (lastSnapshot == null) {
                return PhoneAdvancedToolsKt.fail("read_failed");
            }
            List listSortedWith = CollectionsKt.sortedWith(lastSnapshot.getWindows(), new Comparator() { // from class: com.wangzan101.mika.core.cap.phone.PhoneDialog$execute$2$invokeSuspend$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((UiWindowTree) t2).getLayer()), Integer.valueOf(((UiWindowTree) t).getLayer()));
                }
            });
            List list = listSortedWith;
            Iterator it2 = list.iterator();
            loop2: while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                UiWindowTree uiWindowTree2 = (UiWindowTree) next;
                List<UiTreeNode> nodes2 = uiWindowTree2.getNodes();
                if (!(nodes2 instanceof Collection) || !nodes2.isEmpty()) {
                    Iterator<T> it3 = nodes2.iterator();
                    while (it3.hasNext()) {
                        if (PhoneDialog.INSTANCE.containsDialog((UiTreeNode) it3.next())) {
                            break loop2;
                        }
                    }
                    if (!Intrinsics.areEqual(uiWindowTree2.getType(), "system") && uiWindowTree2.getActive() && !uiWindowTree2.getNodes().isEmpty()) {
                        break;
                    }
                    if (Intrinsics.areEqual(uiWindowTree2.getType(), "application")) {
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((UiWindowTree) it.next()).getType(), "application") && (i = i + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i = 0;
                        }
                        if (i <= 1 && Intrinsics.areEqual(uiWindowTree2, CollectionsKt.first(listSortedWith))) {
                            break;
                        }
                    }
                } else if (!Intrinsics.areEqual(uiWindowTree2.getType(), "system")) {
                    if (Intrinsics.areEqual(uiWindowTree2.getType(), "application")) {
                        if (list instanceof Collection) {
                            it = list.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((UiWindowTree) it.next()).getType(), "application")) {
                                }
                            }
                        } else {
                            it = list.iterator();
                            i = 0;
                            while (it.hasNext()) {
                                if (!Intrinsics.areEqual(((UiWindowTree) it.next()).getType(), "application")) {
                                }
                            }
                        }
                        if (i <= 1) {
                            continue;
                        }
                    }
                } else if (Intrinsics.areEqual(uiWindowTree2.getType(), "application")) {
                    if (list instanceof Collection) {
                        it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((UiWindowTree) it.next()).getType(), "application")) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (!Intrinsics.areEqual(((UiWindowTree) it.next()).getType(), "application")) {
                            }
                        }
                    }
                    if (i <= 1) {
                        continue;
                    }
                }
            }
            uiWindowTree = (UiWindowTree) next;
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            if (uiWindowTree != null && (nodes = uiWindowTree.getNodes()) != null) {
                Iterator<T> it4 = nodes.iterator();
                while (it4.hasNext()) {
                    invokeSuspend$visit(arrayList, arrayList2, (UiTreeNode) it4.next());
                }
                Unit unit2 = Unit.INSTANCE;
            }
            String strStr$default = Args.str$default(this.$a, "buttonText", 0, 100, 2, null);
            objectRef = new Ref.ObjectRef();
            objectRef2 = new Ref.ObjectRef();
            if (strStr$default != null) {
                if (uiWindowTree == null) {
                    objectRef2.element = "dialog_not_found";
                } else {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (StringsKt.equals((String) ((Pair) obj3).getFirst(), strStr$default, true)) {
                            arrayList6.add(obj3);
                        }
                    }
                    ArrayList arrayList7 = arrayList6;
                    if (arrayList7.size() != 1) {
                        objectRef2.element = arrayList7.isEmpty() ? "button_not_found" : "ambiguous_button";
                    } else {
                        SubActions sub = this.$ctx.getSub();
                        if (sub == null) {
                            objectRef2.element = "actions_unavailable";
                        } else {
                            String str4 = this.$ctx.getCallId() + ".dismiss";
                            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder3, "ref", (String) ((Pair) CollectionsKt.single((List) arrayList7)).getSecond());
                            JsonElementBuildersKt.put(jsonObjectBuilder3, "snapshotId", lastSnapshot.getSnapshotId());
                            Unit unit3 = Unit.INSTANCE;
                            this.L$0 = lastSnapshot;
                            this.L$1 = uiWindowTree;
                            this.L$2 = arrayList;
                            this.L$3 = arrayList2;
                            this.L$4 = objectRef;
                            this.L$5 = objectRef2;
                            this.L$6 = objectRef;
                            this.label = 2;
                            objRun = sub.run(new Part.ToolCall(str4, "phone_tap", jsonObjectBuilder3.build().toString(), (String) null, 8, (DefaultConstructorMarker) null), this);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef3 = objectRef;
                            objectRef4 = objectRef3;
                            objectRef3.element = ((ToolExecution) objRun).getContent();
                            objectRef = objectRef4;
                        }
                    }
                }
            }
            jsonObjectBuilder = new JsonObjectBuilder();
            if (objectRef2.element == 0) {
                z = false;
            } else {
                z = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(z));
            if (uiWindowTree != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "found", Boxing.boxBoolean(z2));
            JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", lastSnapshot.getSnapshotId());
            if (uiWindowTree != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, TerminalActivity.EXTRA_TITLE, uiWindowTree.getTitle());
                JsonElementBuildersKt.put(jsonObjectBuilder, "packageName", uiWindowTree.getPackageName());
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", Untrusted.INSTANCE.wrapWithin(CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), StringUtils.LF, null, null, 0, null, null, 62, null), 8000));
            hashSet = new HashSet();
            arrayList3 = new ArrayList();
            while (r5.hasNext()) {
                if (hashSet.add((String) ((Pair) obj2).getFirst())) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList<Pair> arrayList8 = arrayList3;
            arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            while (r4.hasNext()) {
                String str5 = (String) pair.component1();
                String str6 = (String) pair.component2();
                JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder4, "text", str5);
                JsonElementBuildersKt.put(jsonObjectBuilder4, "ref", str6);
                arrayList4.add(jsonObjectBuilder4.build());
            }
            jsonObjectBuilder.put("buttons", new JsonArray(arrayList4));
            str = (String) objectRef2.element;
            if (str != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
            }
            jsonObject = (JsonObject) objectRef.element;
            if (jsonObject != null) {
                jsonObjectBuilder.put("action", jsonObject);
                Unit unit4 = Unit.INSTANCE;
            }
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }

        private static final void invokeSuspend$visit(List<String> list, List<Pair<String, String>> list2, UiTreeNode uiTreeNode) {
            if (!uiTreeNode.getSecret()) {
                String text = uiTreeNode.getText();
                Object obj = null;
                if (text != null) {
                    if (StringsKt.isBlank(text)) {
                        text = null;
                    }
                    if (text != null) {
                        list.add(text);
                    }
                }
                if (uiTreeNode.getClickable() && uiTreeNode.getRef() != null) {
                    for (Object obj2 : CollectionsKt.listOfNotNull((Object[]) new String[]{uiTreeNode.getText(), uiTreeNode.getDescription()})) {
                        if (!StringsKt.isBlank((String) obj2)) {
                            obj = obj2;
                            break;
                        }
                    }
                    String str = (String) obj;
                    if (str != null) {
                        list2.add(TuplesKt.to(str, uiTreeNode.getRef()));
                    }
                }
            }
            Iterator<T> it = uiTreeNode.getChildren().iterator();
            while (it.hasNext()) {
                invokeSuspend$visit(list, list2, (UiTreeNode) it.next());
            }
        }
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(toolContext).textOnly(new AnonymousClass2(toolContext, args, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean containsDialog(UiTreeNode node) {
        if (StringsKt.contains((CharSequence) node.getRole(), (CharSequence) "Dialog", true)) {
            return true;
        }
        List<UiTreeNode> children = node.getChildren();
        if (!(children instanceof Collection) || !children.isEmpty()) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                if (containsDialog((UiTreeNode) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
