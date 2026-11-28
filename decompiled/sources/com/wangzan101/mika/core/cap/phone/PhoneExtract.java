package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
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
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: PhoneAdvancedTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneExtract;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "label", "", "getLabel", "()Ljava/lang/String;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneExtract implements PhoneTool {
    public static final PhoneExtract INSTANCE = new PhoneExtract();
    private static final Verb verb = Verb.PhoneExtract;
    private static final Risk risk = Risk.Read;
    private static final String label = "提取界面数据";
    private static final ToolDef def = new ToolDef("phone_extract", Prompts.INSTANCE.tool("phone_extract", new Pair[0]), MapsKt.mapOf(TuplesKt.to("mode", ToolDefKt.str("text, list, or form.", CollectionsKt.listOf((Object[]) new String[]{"text", "list", "form"}))), TuplesKt.to("maxItems", ToolDefKt.m7936int("Maximum records, 1-200 (default 100).", 1, 200))), CollectionsKt.listOf("mode"));

    private PhoneExtract() {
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

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneExtract$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAdvancedTools.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneExtract$execute$2", f = "PhoneAdvancedTools.kt", i = {0, 0}, l = {165}, m = "invokeSuspend", n = {"mode", "max"}, s = {"L$0", "I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ ToolContext $ctx;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Args args, ToolContext toolContext, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$a = args;
            this.$ctx = toolContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$a, this.$ctx, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ArgError {
            String strStr$default;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                strStr$default = Args.str$default(this.$a, "mode", 0, 0, 6, null);
                Intrinsics.checkNotNull(strStr$default);
                Integer numM7932int = this.$a.m7932int("maxItems", 1, 200);
                int iIntValue = numM7932int != null ? numM7932int.intValue() : 100;
                this.L$0 = strStr$default;
                this.I$0 = iIntValue;
                this.label = 1;
                if (ScreenSession.observe$default(ScreenContextKt.getSession(this.$ctx), false, false, false, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = iIntValue;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                strStr$default = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ScreenSnapshot lastSnapshot = ScreenContextKt.getSession(this.$ctx).getLastSnapshot();
            if (lastSnapshot == null) {
                return PhoneAdvancedToolsKt.fail("read_failed");
            }
            ArrayList arrayList = new ArrayList();
            for (UiWindowTree uiWindowTree : lastSnapshot.getWindows()) {
                Iterator<T> it = uiWindowTree.getNodes().iterator();
                while (it.hasNext()) {
                    invokeSuspend$walk(arrayList, i, strStr$default, (UiTreeNode) it.next(), CollectionsKt.listOfNotNull(uiWindowTree.getTitle()));
                }
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder, "mode", strStr$default);
            JsonElementBuildersKt.put(jsonObjectBuilder, "snapshotId", lastSnapshot.getSnapshotId());
            String packageName = lastSnapshot.getPackageName();
            if (packageName == null) {
                packageName = lastSnapshot.getUnreadableApp();
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, ScreenFamily.APP_PLACE, packageName);
            jsonObjectBuilder.put("items", new JsonArray(arrayList));
            JsonElementBuildersKt.put(jsonObjectBuilder, "count", Boxing.boxInt(arrayList.size()));
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boxing.boxBoolean(arrayList.size() == i));
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }

        private static final List<String> invokeSuspend$text(UiTreeNode uiTreeNode) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (!uiTreeNode.getSecret()) {
                String text = uiTreeNode.getText();
                String str = null;
                if (text != null) {
                    if (StringsKt.isBlank(text)) {
                        text = null;
                    }
                    if (text != null) {
                        listCreateListBuilder.add(text);
                    }
                }
                String description = uiTreeNode.getDescription();
                if (description != null) {
                    if (!StringsKt.isBlank(description) && !Intrinsics.areEqual(description, uiTreeNode.getText())) {
                        str = description;
                    }
                    if (str != null) {
                        listCreateListBuilder.add(str);
                    }
                }
            }
            Iterator<T> it = uiTreeNode.getChildren().iterator();
            while (it.hasNext()) {
                listCreateListBuilder.addAll(invokeSuspend$text((UiTreeNode) it.next()));
            }
            return CollectionsKt.build(listCreateListBuilder);
        }

        private static final void invokeSuspend$walk(List<JsonObject> list, int i, String str, UiTreeNode uiTreeNode, List<String> list2) {
            String text;
            Object next;
            if (list.size() >= i) {
                return;
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 3148996) {
                if (iHashCode != 3322014) {
                    if (iHashCode == 3556653 && str.equals("text") && !uiTreeNode.getSecret()) {
                        List listDistinct = CollectionsKt.distinct(CollectionsKt.listOfNotNull((Object[]) new String[]{uiTreeNode.getText(), uiTreeNode.getDescription()}));
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : listDistinct) {
                            if (!StringsKt.isBlank((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        for (String str2 : arrayList) {
                            if (list.size() < i) {
                                List<JsonObject> list3 = list;
                                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(jsonObjectBuilder, "text", StringsKt.take(str2, 2000));
                                String ref = uiTreeNode.getRef();
                                if (ref != null) {
                                    JsonElementBuildersKt.put(jsonObjectBuilder, "ref", ref);
                                }
                                List<String> list4 = list2;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                                Iterator<T> it = list4.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(JsonElementKt.JsonPrimitive((String) it.next()));
                                }
                                jsonObjectBuilder.put("parents", new JsonArray(arrayList2));
                                list3.add(jsonObjectBuilder.build());
                            }
                        }
                    }
                } else if (str.equals("list") && (uiTreeNode.getScrollable() || StringsKt.contains((CharSequence) uiTreeNode.getRole(), (CharSequence) "RecyclerView", true) || StringsKt.contains((CharSequence) uiTreeNode.getRole(), (CharSequence) "ListView", true))) {
                    for (UiTreeNode uiTreeNode2 : uiTreeNode.getChildren()) {
                        if (list.size() < i) {
                            List listDistinct2 = CollectionsKt.distinct(invokeSuspend$text(uiTreeNode2));
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : listDistinct2) {
                                if (!StringsKt.isBlank((String) obj2)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            ArrayList arrayList4 = arrayList3;
                            if (!arrayList4.isEmpty()) {
                                List<JsonObject> list5 = list;
                                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                                ArrayList arrayList5 = arrayList4;
                                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                                Iterator it2 = arrayList5.iterator();
                                while (it2.hasNext()) {
                                    arrayList6.add(JsonElementKt.JsonPrimitive(StringsKt.take((String) it2.next(), 2000)));
                                }
                                jsonObjectBuilder2.put("texts", new JsonArray(arrayList6));
                                String ref2 = uiTreeNode2.getRef();
                                if (ref2 != null) {
                                    JsonElementBuildersKt.put(jsonObjectBuilder2, "ref", ref2);
                                }
                                List<Integer> bounds = uiTreeNode2.getBounds();
                                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(bounds, 10));
                                Iterator<T> it3 = bounds.iterator();
                                while (it3.hasNext()) {
                                    arrayList7.add(JsonElementKt.JsonPrimitive((Number) it3.next()));
                                }
                                jsonObjectBuilder2.put("bounds", new JsonArray(arrayList7));
                                list5.add(jsonObjectBuilder2.build());
                            }
                        }
                    }
                    return;
                }
            } else if (str.equals("form") && uiTreeNode.getEditable()) {
                List<JsonObject> list6 = list;
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, InterfacesKt.DESCRIBED_ROLE, uiTreeNode.getRole());
                JsonElementBuildersKt.put(jsonObjectBuilder3, "secret", Boolean.valueOf(uiTreeNode.getSecret()));
                String ref3 = uiTreeNode.getRef();
                if (ref3 != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "ref", ref3);
                }
                String resourceId = uiTreeNode.getResourceId();
                if (resourceId != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "resourceId", resourceId);
                }
                String hintText = uiTreeNode.getHintText();
                if (hintText != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "hint", hintText);
                }
                if (!uiTreeNode.getSecret() && (text = uiTreeNode.getText()) != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "value", StringsKt.take(text, 2000));
                }
                List<String> list7 = list2;
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                Iterator<T> it4 = list7.iterator();
                while (it4.hasNext()) {
                    arrayList8.add(JsonElementKt.JsonPrimitive((String) it4.next()));
                }
                jsonObjectBuilder3.put("parents", new JsonArray(arrayList8));
                list6.add(jsonObjectBuilder3.build());
            }
            List<String> list8 = list2;
            Iterator it5 = CollectionsKt.listOfNotNull((Object[]) new String[]{uiTreeNode.getText(), uiTreeNode.getDescription()}).iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (StringsKt.isBlank((String) next));
            String str3 = (String) next;
            if (str3 == null) {
                str3 = "";
            }
            List listPlus = CollectionsKt.plus((Collection<? extends String>) list8, str3);
            ArrayList arrayList9 = new ArrayList();
            for (Object obj3 : listPlus) {
                if (!StringsKt.isBlank((String) obj3)) {
                    arrayList9.add(obj3);
                }
            }
            List listTakeLast = CollectionsKt.takeLast(arrayList9, 6);
            Iterator<T> it6 = uiTreeNode.getChildren().iterator();
            while (it6.hasNext()) {
                invokeSuspend$walk(list, i, str, (UiTreeNode) it6.next(), listTakeLast);
            }
        }
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        return ScreenContextKt.getSession(toolContext).textOnly(new AnonymousClass2(args, toolContext, null), continuation);
    }
}
