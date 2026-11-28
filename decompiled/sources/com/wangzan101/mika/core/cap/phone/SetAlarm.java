package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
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
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SystemActionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\"\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0016J\u0012\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020\u001dH\u0002J&\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/SetAlarm;", "Lcom/wangzan101/mika/core/cap/phone/PhoneTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "logged", "", "getLogged", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logTarget", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "time", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetAlarm implements PhoneTool {
    public static final SetAlarm INSTANCE = new SetAlarm();
    private static final Verb verb = Verb.SetAlarm;
    private static final String label = "设闹钟";
    private static final Risk risk = Risk.Write;
    private static final Entry entry = Entry.Alone;
    private static final boolean logged = true;
    private static final ToolDef def = new ToolDef("phone_set_alarm", Prompts.INSTANCE.tool("phone_set_alarm", new Pair[0]), MapsKt.mapOf(TuplesKt.to("hour", ToolDefKt.m7936int("Hour of day, 0-23 (24-hour clock).", 0, 23)), TuplesKt.to("minute", ToolDefKt.m7936int("Minute, 0-59.", 0, 59)), TuplesKt.to("label", ToolDefKt.str$default("Optional label shown with the alarm.", null, 2, null)), TuplesKt.to("days", ToolDefKt.strArray("Optional repeat days: MON, TUE, WED, THU, FRI, SAT, SUN. Omit for a one-time alarm.", 7)), TuplesKt.to("vibrate", ToolDefKt.bool("Optional: vibrate when it rings."))), CollectionsKt.listOf((Object[]) new String[]{"hour", "minute"}));

    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AlarmCheck.Status.values().length];
            try {
                iArr[AlarmCheck.Status.VERIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AlarmCheck.Status.EARLIER_FIRST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AlarmCheck.Status.NOT_SEEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AlarmCheck.Status.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.SetAlarm$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: SystemActionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.SetAlarm", f = "SystemActionTools.kt", i = {0, 0, 0, 0, 0}, l = {74}, m = "execute", n = {"ctx", "days", "label", "hour", "minute"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SetAlarm.this.execute(null, null, this);
        }
    }

    private SetAlarm() {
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
    public boolean getLogged() {
        return logged;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        List listEmptyList;
        ToolContext toolContext2;
        final String str;
        final int i;
        final int i2;
        final List list;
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
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numM7932int = args.m7932int("hour", 0, 23);
            Intrinsics.checkNotNull(numM7932int);
            int iIntValue = numM7932int.intValue();
            Integer numM7932int2 = args.m7932int("minute", 0, 59);
            Intrinsics.checkNotNull(numM7932int2);
            int iIntValue2 = numM7932int2.intValue();
            List listStrList$default = Args.strList$default(args, "days", 1, 7, 0, 8, null);
            if (listStrList$default != null) {
                List<String> list2 = listStrList$default;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (String str2 : list2) {
                    List list3 = SystemActionToolsKt.WEEKDAYS;
                    String upperCase = StringsKt.trim((CharSequence) str2).toString().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    Integer numBoxInt = Boxing.boxInt(list3.indexOf(StringsKt.take(upperCase, 3)));
                    if (numBoxInt.intValue() < 0) {
                        numBoxInt = null;
                    }
                    if (numBoxInt == null) {
                        throw new ArgError("days", "items must be MON, TUE, WED, THU, FRI, SAT or SUN");
                    }
                    arrayList.add(Boxing.boxInt(numBoxInt.intValue() + 1));
                }
                List listDistinct = CollectionsKt.distinct(arrayList);
                if (listDistinct != null) {
                    listEmptyList = CollectionsKt.sorted(listDistinct);
                } else {
                    listEmptyList = null;
                }
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list4 = listEmptyList;
            String strStr$default = Args.str$default(args, "label", 0, 100, 2, null);
            Boolean boolBoxBoolean = ((JsonElement) args.getO().get("vibrate")) != null ? Boxing.boxBoolean(args.bool("vibrate", false)) : null;
            ScreenPort screen = PhoneCapabilityKt.getPhone(toolContext).getScreen();
            SystemAction.SetAlarm setAlarm = new SystemAction.SetAlarm(iIntValue, iIntValue2, strStr$default, list4, boolBoxBoolean);
            toolContext2 = toolContext;
            anonymousClass2.L$0 = toolContext2;
            anonymousClass2.L$1 = list4;
            anonymousClass2.L$2 = strStr$default;
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.I$1 = iIntValue2;
            anonymousClass2.label = 1;
            Object objSystemAction = screen.systemAction(setAlarm, anonymousClass2);
            if (objSystemAction == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strStr$default;
            obj = objSystemAction;
            i = iIntValue;
            i2 = iIntValue2;
            list = list4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = anonymousClass2.I$1;
            int i5 = anonymousClass2.I$0;
            String str3 = (String) anonymousClass2.L$2;
            List list5 = (List) anonymousClass2.L$1;
            ToolContext toolContext3 = (ToolContext) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
            str = str3;
            list = list5;
            i2 = i4;
            i = i5;
            toolContext2 = toolContext3;
        }
        final SystemActionResult systemActionResult = (SystemActionResult) obj;
        return SystemActionToolsKt.systemResult(toolContext2, systemActionResult, new Function1() { // from class: com.wangzan101.mika.core.cap.phone.SetAlarm$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return SetAlarm.execute$lambda$7(i, i2, systemActionResult, str, list, (JsonObjectBuilder) obj2);
            }
        });
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject o, ToolExecution r, ToolContext ctx) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return time(r);
    }

    private final String time(ToolExecution r) {
        Object obj = r.getContent().get("requested");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "time") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        String strTime;
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        if (Intrinsics.areEqual(r.getContent().get("ok"), JsonElementKt.JsonPrimitive((Boolean) true)) && (strTime = time(r)) != null) {
            Object obj = r.getContent().get("check");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            String contentOrNull = jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null;
            Object obj2 = r.getContent().get("handledBy");
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
            String str = Intrinsics.areEqual(contentOrNull, AlarmCheck.Status.VERIFIED.getWire()) ? ",系统报的下一个闹钟就是它" : ",系统没报出它(未核实)";
            ObsKind obsKind = ObsKind.Fact;
            String name = getName();
            if (contentOrNull2 == null) {
                contentOrNull2 = "时钟 App";
            }
            return CollectionsKt.listOf(new Observation(obsKind, name + " 把 " + strTime + " 的闹钟交给了 " + contentOrNull2 + str, "phone", null, null, null, null, null, null, 0, 0L, 0, 4088, null));
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$7(int i, int i2, SystemActionResult systemActionResult, String str, List list, JsonObjectBuilder systemResult) {
        String str2;
        Intrinsics.checkNotNullParameter(systemResult, "$this$systemResult");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        String str3 = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        JsonElementBuildersKt.put(jsonObjectBuilder, "time", str3);
        if (str != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "label", str);
        }
        if (!list.isEmpty()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) SystemActionToolsKt.WEEKDAYS.get(((Number) it.next()).intValue() - 1)));
            }
            jsonObjectBuilder.put("days", new JsonArray(arrayList));
        }
        Unit unit = Unit.INSTANCE;
        systemResult.put("requested", jsonObjectBuilder.build());
        AlarmCheck.Status statusOf$default = AlarmCheck.of$default(AlarmCheck.INSTANCE, i, i2, systemActionResult, null, 0L, 24, null);
        JsonElementBuildersKt.put(systemResult, "check", statusOf$default.getWire());
        Long nextAlarmAfter = systemActionResult.getNextAlarmAfter();
        if (nextAlarmAfter != null) {
            JsonElementBuildersKt.put(systemResult, "nextAlarm", SystemActionToolsKt.local(nextAlarmAfter.longValue()));
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[statusOf$default.ordinal()];
        if (i3 == 1) {
            str2 = null;
        } else if (i3 == 2) {
            Feedback feedback = Feedback.INSTANCE;
            Long nextAlarmAfter2 = systemActionResult.getNextAlarmAfter();
            Intrinsics.checkNotNull(nextAlarmAfter2);
            str2 = feedback.format("alarm.earlier_first", TuplesKt.to(HelperHandoff.KEY_NEXT, SystemActionToolsKt.local(nextAlarmAfter2.longValue())));
        } else {
            if (i3 != 3 && i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = Feedback.INSTANCE.get("alarm.unconfirmed");
        }
        SystemActionToolsKt.hint(systemResult, str2, systemActionResult, true);
        return Unit.INSTANCE;
    }
}
