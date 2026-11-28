package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: BrowserScript.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u001e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\fH\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\fH\u0002J\u000e\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0003H\u0002J\u0018\u0010(\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002J!\u0010+\u001a\u00020\f2\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001c0-¢\u0006\u0002\b/H\u0002J\u0018\u00100\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002J\u0010\u00101\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u0003H\u0002J\u001a\u00102\u001a\u0004\u0018\u00010\u00032\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u0003H\u0002J/\u00105\u001a\u0004\u0018\u00010\u000f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00108J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020;0:*\u0004\u0018\u00010<H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ScriptCalls;", "Lcom/wangzan101/mika/core/cap/web/ScriptBridge;", "callId", "", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/tool/SubActions;Lcom/wangzan101/mika/core/tool/ToolIndex;)V", "steps", "", "Lkotlinx/serialization/json/JsonObject;", "logs", "droppedLogs", "", "n", "actions", "reads", "navigations", "snapshotId", "abort", "Lcom/wangzan101/mika/core/cap/web/ScriptAbort;", "abortExtra", "tool", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "log", "", "text", NotificationCompat.CATEGORY_CALL, "op", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pageRead", "content", "run", "Lcom/wangzan101/mika/core/cap/web/ScriptRun;", "hintFor", "error", "stop", "", "message", "value", "b", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "fail", "bad", "str", "o", "k", "int", "min", "max", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;II)Ljava/lang/Integer;", "orEmpty", "", "Lkotlinx/serialization/json/JsonElement;", "Lkotlinx/serialization/json/JsonArray;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScriptCalls implements ScriptBridge {
    private ScriptAbort abort;
    private JsonObject abortExtra;
    private int actions;
    private final String callId;
    private int droppedLogs;
    private final List<String> logs;
    private int n;
    private int navigations;
    private int reads;
    private String snapshotId;
    private final List<JsonObject> steps;
    private final SubActions sub;
    private final ToolIndex tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ScriptCalls$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ScriptCalls", f = "BrowserScript.kt", i = {0, 0, 0}, l = {115}, m = NotificationCompat.CATEGORY_CALL, n = {"op", "toolArgs", "write"}, s = {"L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScriptCalls.this.call(null, null, this);
        }
    }

    public ScriptCalls(String callId, SubActions subActions, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.callId = callId;
        this.sub = subActions;
        this.tools = tools;
        this.steps = new ArrayList();
        this.logs = new ArrayList();
        this.abortExtra = new JsonObject(MapsKt.emptyMap());
    }

    private final String tool(Verb verb) {
        String strNameOf = this.tools.nameOf(verb, "web");
        Intrinsics.checkNotNull(strNameOf);
        return strNameOf;
    }

    @Override // com.wangzan101.mika.core.cap.web.ScriptBridge
    public void log(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.logs.size() < 50) {
            this.logs.add(StringsKt.take(text, 500));
        } else {
            this.droppedLogs++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:119:0x0320  */
    /* JADX WARN: Code duplicated, block: B:127:0x0335  */
    /* JADX WARN: Code duplicated, block: B:130:0x033a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0352  */
    /* JADX WARN: Code duplicated, block: B:143:0x0365  */
    /* JADX WARN: Code duplicated, block: B:150:0x037b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x037d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0384  */
    /* JADX WARN: Code duplicated, block: B:155:0x0390  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:249:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0170, code lost:
    
        if (r1.equals("type") == false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01fd, code lost:
    
        if (r1.equals("tap") == false) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0201, code lost:
    
        r3 = str(r31, "ref");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0205, code lost:
    
        if (r3 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x021e, code lost:
    
        return bad("mika." + r1 + " needs an element ref from mika.snapshot(), e.g. \"@e3\"");
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x021f, code lost:
    
        r7 = r29.snapshotId;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0221, code lost:
    
        if (r7 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x022b, code lost:
    
        return fail("no_snapshot", "call mika.snapshot() first; tap and type use refs from the latest snapshot in this script");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0230, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "tap") == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0232, code lost:
    
        r2 = tool(com.wangzan101.mika.core.tool.Verb.Tap);
        r5 = new kotlinx.serialization.json.JsonObjectBuilder();
        kotlinx.serialization.json.JsonElementBuildersKt.put(r5, "ref", r3);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r5, "snapshotId", r7);
        r2 = kotlin.TuplesKt.to(r2, r5.build());
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x024e, code lost:
    
        r14 = str(r31, "text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0252, code lost:
    
        if (r14 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x025a, code lost:
    
        return bad("mika.type needs the text to type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x025b, code lost:
    
        r15 = tool(com.wangzan101.mika.core.tool.Verb.TypeText);
        r12 = new kotlinx.serialization.json.JsonObjectBuilder();
        kotlinx.serialization.json.JsonElementBuildersKt.put(r12, "ref", r3);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r12, "snapshotId", r7);
        kotlinx.serialization.json.JsonElementBuildersKt.put(r12, "text", r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0284, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r31.get("enter"), kotlinx.serialization.json.JsonElementKt.JsonPrimitive(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true))) == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0286, code lost:
    
        kotlinx.serialization.json.JsonElementBuildersKt.put(r12, "pressEnter", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x028f, code lost:
    
        r2 = kotlin.TuplesKt.to(r15, r12.build());
        r3 = "scroll";
     */
    @Override // com.wangzan101.mika.core.cap.web.ScriptBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object call(java.lang.String r30, kotlinx.serialization.json.JsonObject r31, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonObject> r32) throws com.wangzan101.mika.core.cap.web.ScriptAbort {
        /*
            Method dump skipped, instruction units count: 1582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.ScriptCalls.call(java.lang.String, kotlinx.serialization.json.JsonObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$21(JsonObject jsonObject, ScriptCalls scriptCalls, JsonObjectBuilder value) {
        JsonObject jsonObjectBuild;
        Intrinsics.checkNotNullParameter(value, "$this$value");
        JsonNull jsonNull = (JsonElement) jsonObject.get("snapshotId");
        if (jsonNull == null) {
            jsonNull = JsonNull.INSTANCE;
        }
        value.put("snapshotId", jsonNull);
        JsonElement jsonElement = (JsonElement) jsonObject.get(ImagesContract.URL);
        if (jsonElement != null) {
            value.put(ImagesContract.URL, jsonElement);
        }
        JsonElement jsonElement2 = (JsonElement) jsonObject.get(TerminalActivity.EXTRA_TITLE);
        if (jsonElement2 != null) {
            value.put(TerminalActivity.EXTRA_TITLE, jsonElement2);
        }
        Object obj = jsonObject.get("elements");
        List<JsonElement> listOrEmpty = scriptCalls.orEmpty(obj instanceof JsonArray ? (JsonArray) obj : null);
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement3 : listOrEmpty) {
            JsonObject jsonObject2 = jsonElement3 instanceof JsonObject ? (JsonObject) jsonElement3 : null;
            if (jsonObject2 == null) {
                jsonObjectBuild = null;
            } else {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonNull jsonNull2 = (JsonElement) jsonObject2.get((Object) "ref");
                if (jsonNull2 == null) {
                    jsonNull2 = JsonNull.INSTANCE;
                }
                jsonObjectBuilder.put("ref", jsonNull2);
                JsonNull jsonNull3 = (JsonElement) jsonObject2.get((Object) InterfacesKt.DESCRIBED_ROLE);
                if (jsonNull3 == null) {
                    jsonNull3 = JsonNull.INSTANCE;
                }
                jsonObjectBuilder.put(InterfacesKt.DESCRIBED_ROLE, jsonNull3);
                JsonNull jsonNull4 = (JsonElement) jsonObject2.get((Object) "name");
                if (jsonNull4 == null) {
                    jsonNull4 = JsonNull.INSTANCE;
                }
                jsonObjectBuilder.put("name", jsonNull4);
                JsonNull jsonNull5 = (JsonElement) jsonObject2.get((Object) "center");
                if (jsonNull5 == null) {
                    jsonNull5 = JsonNull.INSTANCE;
                }
                jsonObjectBuilder.put("center", jsonNull5);
                jsonObjectBuild = jsonObjectBuilder.build();
            }
            if (jsonObjectBuild != null) {
                arrayList.add(jsonObjectBuild);
            }
        }
        value.put("elements", new JsonArray(arrayList));
        JsonPrimitive JsonPrimitive = (JsonElement) jsonObject.get("truncated");
        if (JsonPrimitive == null) {
            JsonPrimitive = JsonElementKt.JsonPrimitive((Boolean) false);
        }
        value.put("truncated", JsonPrimitive);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$23(JsonObject jsonObject, JsonObjectBuilder value) {
        Intrinsics.checkNotNullParameter(value, "$this$value");
        for (String str : CollectionsKt.listOf((Object[]) new String[]{ImagesContract.URL, TerminalActivity.EXTRA_TITLE, "text", "links", "truncated", "nextOffset"})) {
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
            if (jsonElement != null) {
                value.put(str, jsonElement);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$25(JsonObject jsonObject, JsonObjectBuilder value) {
        Intrinsics.checkNotNullParameter(value, "$this$value");
        for (String str : CollectionsKt.listOf((Object[]) new String[]{ImagesContract.URL, TerminalActivity.EXTRA_TITLE, "loaded", "httpStatus"})) {
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
            if (jsonElement != null) {
                value.put(str, jsonElement);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit call$lambda$28(ToolExecution toolExecution, JsonObject jsonObject, JsonObjectBuilder value) {
        JsonNull jsonNullJsonPrimitive;
        Intrinsics.checkNotNullParameter(value, "$this$value");
        Boolean changed = toolExecution.getChanged();
        if (changed == null || (jsonNullJsonPrimitive = JsonElementKt.JsonPrimitive(changed)) == null) {
            jsonNullJsonPrimitive = JsonNull.INSTANCE;
        }
        value.put("changed", jsonNullJsonPrimitive);
        JsonElement jsonElement = (JsonElement) jsonObject.get("verification");
        if (jsonElement != null) {
            value.put("verification", jsonElement);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    private final JsonObject pageRead(String op, JsonObject args) throws ScriptAbort {
        ArrayList arrayListListOf;
        String str;
        String content;
        String str2 = str(args, "selector");
        if (str2 != null) {
            if (str2.length() > 500) {
                str2 = null;
            }
            if (str2 != null) {
                if (SelectorPolicy.INSTANCE.selectsByValue(str2)) {
                    return fail("invalid_selector", "selecting by the value attribute is not allowed; read values with fields: ['value']");
                }
                Object obj = (JsonElement) args.get("fields");
                if (obj == null || (obj instanceof JsonNull)) {
                    arrayListListOf = CollectionsKt.listOf("text");
                } else if (obj instanceof JsonPrimitive) {
                    if (!((JsonPrimitive) obj).getIsString()) {
                        obj = null;
                    }
                    JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
                    arrayListListOf = CollectionsKt.listOfNotNull(jsonPrimitive != null ? jsonPrimitive.getContent() : null);
                } else {
                    if (!(obj instanceof JsonArray)) {
                        return bad("fields must be a list of 'text', 'attrs', 'value', 'box' or 'count'");
                    }
                    ArrayList arrayList = new ArrayList();
                    for (JsonElement jsonElement : (Iterable) obj) {
                        JsonPrimitive jsonPrimitive2 = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                        if (jsonPrimitive2 == null) {
                            content = null;
                        } else {
                            if (!jsonPrimitive2.getIsString()) {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null) {
                                content = jsonPrimitive2.getContent();
                            } else {
                                content = null;
                            }
                        }
                        if (content != null) {
                            arrayList.add(content);
                        }
                    }
                    arrayListListOf = arrayList;
                }
                if (!arrayListListOf.isEmpty()) {
                    List list = arrayListListOf;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!BrowserScriptKt.QUERY_FIELDS.contains((String) it.next())) {
                            }
                        }
                    }
                    Integer numM7580int = m7580int(args, "limit", 1, 200);
                    if (numM7580int == null) {
                        return bad("limit must be 1-200");
                    }
                    int iIntValue = numM7580int.intValue();
                    int i = Intrinsics.areEqual(op, "text") ? 30000 : 4000;
                    Integer numM7580int2 = m7580int(args, "maxChars", 1, i);
                    if (numM7580int2 == null) {
                        return bad("maxChars must be 1-" + i);
                    }
                    int iIntValue2 = numM7580int2.intValue();
                    int i2 = this.reads;
                    if (i2 >= 40) {
                        stop("limit_exceeded", "the script reached its limit of 40 reads");
                        throw new KotlinNothingValueException();
                    }
                    this.reads = i2 + 1;
                    List<JsonObject> list2 = this.steps;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    int i3 = this.n + 1;
                    this.n = i3;
                    JsonElementBuildersKt.put(jsonObjectBuilder, "n", Integer.valueOf(i3));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "op", op);
                    JsonElementBuildersKt.put(jsonObjectBuilder, "selector", StringsKt.take(str2, 100));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
                    list2.add(jsonObjectBuilder.build());
                    if (Intrinsics.areEqual(op, "text")) {
                        str = "text";
                    } else {
                        str = "count";
                        if (!Intrinsics.areEqual(arrayListListOf, CollectionsKt.listOf("count"))) {
                            str = Intrinsics.areEqual(op, SearchIntents.EXTRA_QUERY) ? "one" : McpCategory.ALL;
                        }
                    }
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", (Boolean) true);
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "mode", str);
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "selector", str2);
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(JsonElementKt.JsonPrimitive((String) it2.next()));
                    }
                    jsonObjectBuilder3.put("fields", new JsonArray(arrayList2));
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "limit", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 50));
                    Integer numValueOf2 = Integer.valueOf(iIntValue2);
                    if (numValueOf2.intValue() <= 0) {
                        numValueOf2 = null;
                    }
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "maxChars", Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : Intrinsics.areEqual(op, "text") ? 4000 : 500));
                    Unit unit = Unit.INSTANCE;
                    jsonObjectBuilder2.put("read", jsonObjectBuilder3.build());
                    return jsonObjectBuilder2.build();
                }
                return bad("fields must be a list of 'text', 'attrs', 'value', 'box' or 'count'");
            }
        }
        return bad("mika." + op + " needs a CSS selector (at most 500 characters)");
    }

    public final JsonObject content(ScriptRun run) {
        String strTake;
        Intrinsics.checkNotNullParameter(run, "run");
        ScriptAbort scriptAbort = this.abort;
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (scriptAbort != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", scriptAbort.getError());
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", scriptAbort.getMessage() + hintFor(scriptAbort.getError()));
            for (Map.Entry<String, JsonElement> entry : this.abortExtra.entrySet()) {
                jsonObjectBuilder.put(entry.getKey(), entry.getValue());
            }
            if (Intrinsics.areEqual(scriptAbort.getError(), "confirmation_required")) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", (Boolean) false);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        } else if (run instanceof ScriptRun.Done) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
            JsonElementBuildersKt.put(jsonObjectBuilder, "endedBy", "return");
            String valueJson = ((ScriptRun.Done) run).getValueJson();
            if (valueJson == null || (strTake = StringsKt.take(valueJson, 20000)) == null) {
                strTake = AbstractJsonLexerKt.NULL;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "result", strTake);
            JsonElementBuildersKt.put(jsonObjectBuilder, "truncated", Boolean.valueOf((valueJson != null ? valueJson.length() : 0) > 20000));
        } else if (run instanceof ScriptRun.Navigated) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
            JsonElementBuildersKt.put(jsonObjectBuilder, "endedBy", NotificationCompat.CATEGORY_NAVIGATION);
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", "The page navigated to a new document, which ends the script (its state is gone). Observe the new page, then continue or run another script.");
        } else if (run instanceof ScriptRun.Failed) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
            ScriptRun.Failed failed = (ScriptRun.Failed) run;
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", failed.getError());
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", failed.getMessage() + hintFor(failed.getError()));
            Integer line = failed.getLine();
            if (line != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "line", Integer.valueOf(line.intValue()));
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        }
        jsonObjectBuilder.put("actions", new JsonArray(this.steps));
        if (!this.logs.isEmpty()) {
            List<String> list = this.logs;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("logs", new JsonArray(arrayList));
        }
        int i = this.droppedLogs;
        if (i > 0) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "logsDropped", Integer.valueOf(i));
        }
        return jsonObjectBuilder.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0056 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0059 A[ORIG_RETURN, RETURN] */
    private final String hintFor(String error) {
        switch (error) {
            case "blocked_network":
                return ". The script stopped: only mika actions may change the page. Observe before going on.";
            case "limit_exceeded":
                return ". Split the work: return what you have and continue with another script.";
            case "devtools_unavailable":
                return ". Do the steps with web_observe, web_tap and web_type_text instead.";
            case "timeout":
                return ". Do less per script, or raise timeoutMs (at most 60000).";
            case "script_error":
                return ". Fix the script and run it again. The script has no DOM (document, window and the like are undefined): read with mika.query / mika.queryAll / mika.text, act with mika.tap / mika.type / mika.scroll / mika.navigate.";
            case "blocked_navigation":
                return ". The script stopped: only mika actions may change the page. Observe before going on.";
            case "confirmation_required":
                return ". That action was not run, and the script stopped. Irreversible actions never run from a script: call request_confirmation, then do that step as a normal tool call.";
            default:
                return "";
        }
    }

    private final Void stop(String error, String message) throws ScriptAbort {
        ScriptAbort scriptAbort = new ScriptAbort(error, message);
        this.abort = scriptAbort;
        throw scriptAbort;
    }

    private final JsonObject bad(String message) {
        return fail("invalid_arguments", message);
    }

    private final String str(JsonObject o, String k) {
        String content;
        Object obj = o.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || StringsKt.isBlank(content)) {
            return null;
        }
        return content;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final Integer m7580int(JsonObject o, String k, int min, int max) {
        Integer intOrNull;
        JsonElement jsonElement = (JsonElement) o.get((Object) k);
        if (jsonElement == null || (jsonElement instanceof JsonNull)) {
            return 0;
        }
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(intOrNull.intValue());
        int iIntValue = numValueOf.intValue();
        if (min > iIntValue || iIntValue > max) {
            return null;
        }
        return numValueOf;
    }

    private final List<JsonElement> orEmpty(JsonArray jsonArray) {
        return jsonArray != null ? jsonArray : CollectionsKt.emptyList();
    }

    private final JsonObject value(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) true);
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        b.invoke(jsonObjectBuilder2);
        jsonObjectBuilder.put("value", jsonObjectBuilder2.build());
        return jsonObjectBuilder.build();
    }

    private final JsonObject fail(String error, String message) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", error);
        JsonElementBuildersKt.put(jsonObjectBuilder, "message", message);
        return jsonObjectBuilder.build();
    }
}
