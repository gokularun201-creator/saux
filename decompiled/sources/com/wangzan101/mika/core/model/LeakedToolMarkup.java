package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LeakedToolMarkup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J&\u0010\"\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\t2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0$H\u0002J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0&2\u0006\u0010'\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/model/LeakedToolMarkup;", "", "<init>", "()V", "B", "", "bars", "prefix", "INVOKE", "Lkotlin/text/Regex;", "PARAM", "TAG", "TOOL_CALL_BLOCK", "PIPE_TOOL_CALL_BLOCK", "json", "Lkotlinx/serialization/json/Json;", "PARTIAL_TAIL", "stripMarkup", "text", "scan", "Lcom/wangzan101/mika/core/model/LeakedToolMarkup$Scan;", "repair", "Lcom/wangzan101/mika/core/model/ModelReply;", TaskService.KEY_REPLY, "paramsJson", "block", "jsonValue", "Lkotlinx/serialization/json/JsonElement;", "raw", "callId", "c", "Lcom/wangzan101/mika/core/model/LeakedToolMarkup$Invocation;", "index", "", "extractJsonBlocks", "calls", "", "invocationsOf", "", "body", "Invocation", "Scan", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LeakedToolMarkup {
    private static final String B = "[｜|]";
    public static final LeakedToolMarkup INSTANCE;
    private static final Regex INVOKE;
    private static final Regex PARAM;
    private static final Regex PARTIAL_TAIL;
    private static final Regex PIPE_TOOL_CALL_BLOCK;
    private static final Regex TAG;
    private static final Regex TOOL_CALL_BLOCK;
    private static final Json json;

    /* JADX INFO: compiled from: LeakedToolMarkup.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/model/LeakedToolMarkup$Invocation;", "", "name", "", "argsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getArgsJson", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Invocation {
        private final String argsJson;
        private final String name;

        public static /* synthetic */ Invocation copy$default(Invocation invocation, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invocation.name;
            }
            if ((i & 2) != 0) {
                str2 = invocation.argsJson;
            }
            return invocation.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        public final Invocation copy(String name, String argsJson) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            return new Invocation(name, argsJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Invocation)) {
                return false;
            }
            Invocation invocation = (Invocation) other;
            return Intrinsics.areEqual(this.name, invocation.name) && Intrinsics.areEqual(this.argsJson, invocation.argsJson);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.argsJson.hashCode();
        }

        public String toString() {
            return "Invocation(name=" + this.name + ", argsJson=" + this.argsJson + ")";
        }

        public Invocation(String name, String argsJson) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            this.name = name;
            this.argsJson = argsJson;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final String getName() {
            return this.name;
        }
    }

    private LeakedToolMarkup() {
    }

    /* JADX INFO: compiled from: LeakedToolMarkup.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/model/LeakedToolMarkup$Scan;", "", "text", "", "calls", "", "Lcom/wangzan101/mika/core/model/LeakedToolMarkup$Invocation;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getCalls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Scan {
        private final List<Invocation> calls;
        private final String text;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Scan copy$default(Scan scan, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = scan.text;
            }
            if ((i & 2) != 0) {
                list = scan.calls;
            }
            return scan.copy(str, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final List<Invocation> component2() {
            return this.calls;
        }

        public final Scan copy(String text, List<Invocation> calls) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(calls, "calls");
            return new Scan(text, calls);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Scan)) {
                return false;
            }
            Scan scan = (Scan) other;
            return Intrinsics.areEqual(this.text, scan.text) && Intrinsics.areEqual(this.calls, scan.calls);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.calls.hashCode();
        }

        public String toString() {
            return "Scan(text=" + this.text + ", calls=" + this.calls + ")";
        }

        public Scan(String text, List<Invocation> calls) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(calls, "calls");
            this.text = text;
            this.calls = calls;
        }

        public final List<Invocation> getCalls() {
            return this.calls;
        }

        public final String getText() {
            return this.text;
        }
    }

    private final String bars(String prefix) {
        return prefix + "[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}";
    }

    static {
        LeakedToolMarkup leakedToolMarkup = new LeakedToolMarkup();
        INSTANCE = leakedToolMarkup;
        INVOKE = new Regex(leakedToolMarkup.bars("<") + "\\s*invoke\\s+name\\s*=\\s*\"([^\"]*)\"\\s*>(.*?)</[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}\\s*invoke\\s*>", RegexOption.DOT_MATCHES_ALL);
        PARAM = new Regex(leakedToolMarkup.bars("<") + "\\s*parameter\\s+name\\s*=\\s*\"([^\"]*)\"(?:\\s+string\\s*=\\s*\"(true|false)\")?\\s*>(.*?)</[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}\\s*parameter\\s*>", RegexOption.DOT_MATCHES_ALL);
        TAG = new Regex("</?[｜|]{1,2}\\s*DSML\\s*[｜|]{1,2}[^>]*>");
        TOOL_CALL_BLOCK = new Regex("<tool_call>\\s*(.*?)\\s*</tool_call>", RegexOption.DOT_MATCHES_ALL);
        PIPE_TOOL_CALL_BLOCK = new Regex("<[｜|]{1,2}tool_call[｜|]{1,2}\\s*>(.*?)</[｜|]{1,2}tool_call[｜|]{1,2}\\s*>", RegexOption.DOT_MATCHES_ALL);
        json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.LeakedToolMarkup$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeakedToolMarkup.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
        PARTIAL_TAIL = new Regex("^/?[｜|]{1,2}\\s*(?:D(?:S(?:M(?:L.*)?)?)?)?$", RegexOption.DOT_MATCHES_ALL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final String stripMarkup(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return scan(text).getText();
    }

    public final Scan scan(String text) {
        String strReplace;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        if (str.length() == 0) {
            return new Scan(text, CollectionsKt.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        if (StringsKt.contains((CharSequence) str, (CharSequence) "DSML", true)) {
            for (MatchResult matchResult : Regex.findAll$default(INVOKE, str, 0, 2, null)) {
                String string = StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString();
                if (string.length() != 0) {
                    arrayList.add(new Invocation(string, paramsJson(matchResult.getGroupValues().get(2))));
                }
            }
            strReplace = TAG.replace(!arrayList.isEmpty() ? INVOKE.replace(str, StringUtils.SPACE) : text, StringUtils.SPACE);
        } else {
            strReplace = text;
        }
        String strExtractJsonBlocks = extractJsonBlocks(extractJsonBlocks(strReplace, TOOL_CALL_BLOCK, arrayList), PIPE_TOOL_CALL_BLOCK, arrayList);
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strExtractJsonBlocks, Typography.less, 0, false, 6, (Object) null);
        if (iLastIndexOf$default >= 0) {
            String strSubstring = strExtractJsonBlocks.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str2 = strSubstring;
            if (!StringsKt.contains$default((CharSequence) str2, Typography.greater, false, 2, (Object) null) && PARTIAL_TAIL.matches(str2)) {
                strExtractJsonBlocks = strExtractJsonBlocks.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strExtractJsonBlocks, "substring(...)");
            }
        }
        if (arrayList.isEmpty() && Intrinsics.areEqual(strExtractJsonBlocks, text)) {
            return new Scan(text, CollectionsKt.emptyList());
        }
        return new Scan(StringsKt.trim((CharSequence) new Regex("\n{3,}").replace(CollectionsKt.joinToString$default(StringsKt.lines(strExtractJsonBlocks), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.LeakedToolMarkup$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeakedToolMarkup.scan$lambda$1((String) obj);
            }
        }, 30, null), "\n\n")).toString(), arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scan$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trimEnd((CharSequence) it).toString();
    }

    public final ModelReply repair(ModelReply reply) {
        LeakedToolMarkup leakedToolMarkup = this;
        Intrinsics.checkNotNullParameter(reply, "reply");
        List<Part> parts = reply.getParts();
        if (!(parts instanceof Collection) || !parts.isEmpty()) {
            for (Part part : parts) {
                if ((part instanceof Part.Text) || (part instanceof Part.Thinking)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    boolean z = false;
                    for (Part part2 : reply.getParts()) {
                        if (part2 instanceof Part.Thinking) {
                            Part.Thinking thinking = (Part.Thinking) part2;
                            String strStripMarkup = leakedToolMarkup.stripMarkup(thinking.getText());
                            if (!Intrinsics.areEqual(strStripMarkup, thinking.getText())) {
                                z = true;
                            }
                            if (strStripMarkup.length() > 0) {
                                arrayList.add(new Part.Thinking(strStripMarkup, (String) null, 2, (DefaultConstructorMarker) null));
                            }
                        } else if (!(part2 instanceof Part.Text)) {
                            arrayList.add(part2);
                        } else {
                            Part.Text text = (Part.Text) part2;
                            Scan scan = leakedToolMarkup.scan(text.getText());
                            if (!Intrinsics.areEqual(scan.getText(), text.getText()) || !scan.getCalls().isEmpty()) {
                                z = true;
                            }
                            if (scan.getText().length() > 0) {
                                arrayList.add(new Part.Text(scan.getText()));
                            }
                            for (Invocation invocation : scan.getCalls()) {
                                arrayList2.add(new Part.ToolCall(INSTANCE.callId(invocation, arrayList2.size()), invocation.getName(), invocation.getArgsJson(), (String) null, 8, (DefaultConstructorMarker) null));
                            }
                            leakedToolMarkup = this;
                        }
                    }
                    if (!z) {
                        return reply;
                    }
                    CollectionsKt.addAll(arrayList, arrayList2);
                    return new ModelReply(arrayList, arrayList2.isEmpty() ? reply.getStopReason() : StopReason.ToolUse, reply.getUsage());
                }
            }
        }
        return reply;
    }

    private final String paramsJson(String block) {
        Regex regex = PARAM;
        String str = block;
        if (Regex.find$default(regex, str, 0, 2, null) == null) {
            return "{}";
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        for (MatchResult matchResult : Regex.findAll$default(regex, str, 0, 2, null)) {
            String string = StringsKt.trim((CharSequence) matchResult.getGroupValues().get(1)).toString();
            if (string.length() != 0) {
                String str2 = matchResult.getGroupValues().get(3);
                jsonObjectBuilder.put(string, !Intrinsics.areEqual(matchResult.getGroupValues().get(2), "false") ? JsonElementKt.JsonPrimitive(str2) : INSTANCE.jsonValue(str2));
            }
        }
        return jsonObjectBuilder.build().toString();
    }

    private final JsonElement jsonValue(String raw) {
        try {
            return json.parseToJsonElement(raw);
        } catch (Exception unused) {
            return JsonElementKt.JsonPrimitive(raw);
        }
    }

    private final String callId(Invocation c, int index) {
        return "leaked_" + Integer.toHexString((c.getName() + "\u0000" + c.getArgsJson()).hashCode()) + "_" + index;
    }

    private final String extractJsonBlocks(String text, Regex block, final List<Invocation> calls) {
        return block.replace(text, new Function1() { // from class: com.wangzan101.mika.core.model.LeakedToolMarkup$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LeakedToolMarkup.extractJsonBlocks$lambda$6(calls, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence extractJsonBlocks$lambda$6(List list, MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        List<Invocation> listInvocationsOf = INSTANCE.invocationsOf(m.getGroupValues().get(1));
        if (listInvocationsOf.isEmpty()) {
            value = m.getValue();
        } else {
            CollectionsKt.addAll(list, listInvocationsOf);
            value = StringUtils.SPACE;
        }
        return value;
    }

    private final List<Invocation> invocationsOf(String body) {
        List<JsonElement> listListOf;
        String contentOrNull;
        try {
            Object toJsonElement = json.parseToJsonElement(body);
            if (toJsonElement instanceof JsonArray) {
                listListOf = CollectionsKt.toList((Iterable) toJsonElement);
            } else {
                if (!(toJsonElement instanceof JsonObject)) {
                    return CollectionsKt.emptyList();
                }
                listListOf = CollectionsKt.listOf(toJsonElement);
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : listListOf) {
                Invocation invocation = null;
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    Object obj = jsonObject.get((Object) "name");
                    JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                    String string = (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) ? null : StringsKt.trim((CharSequence) contentOrNull).toString();
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() != 0) {
                        JsonElement jsonElement2 = (JsonElement) jsonObject.get((Object) "arguments");
                        if (jsonElement2 == null) {
                            jsonElement2 = (JsonElement) jsonObject.get((Object) "parameters");
                        }
                        String string2 = "{}";
                        if (jsonElement2 != null) {
                            if (jsonElement2 instanceof JsonPrimitive) {
                                Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                                String contentOrNull2 = JsonElementKt.getContentOrNull((JsonPrimitive) jsonElement2);
                                if (contentOrNull2 != null) {
                                    string2 = contentOrNull2;
                                }
                            } else {
                                string2 = jsonElement2.toString();
                            }
                        }
                        invocation = new Invocation(string, string2);
                    }
                }
                if (invocation != null) {
                    arrayList.add(invocation);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }
}
