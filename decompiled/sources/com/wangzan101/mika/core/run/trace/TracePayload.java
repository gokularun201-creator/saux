package com.wangzan101.mika.core.run.trace;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.model.InferenceProtocol;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okio.ByteString;
import org.apache.commons.lang3.CharUtils;

/* JADX INFO: compiled from: TracePayload.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001$B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007JB\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00162\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 J&\u0010!\u001a\u00020\"2\u0006\u0010!\u001a\u00020#2\u0016\u0010\u001c\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TracePayload;", "", "<init>", "()V", "MAX_BLOCK", "", "MASK", "", "HIDDEN_TYPES", "", "HIDDEN_FIELDS", "headers", "Lkotlin/text/Regex;", ImagesContract.URL, "userInfo", "dataUri", "assignment", "identifier", "scrub", "value", "label", "blocks", "", "Lcom/wangzan101/mika/core/run/trace/RequestBlock;", "body", "Lkotlinx/serialization/json/JsonObject;", "messages", "Lcom/wangzan101/mika/core/model/Message;", "verb", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/tool/Verb;", "protocol", "Lcom/wangzan101/mika/core/model/InferenceProtocol;", TaskService.KEY_REPLY, "Lcom/wangzan101/mika/core/run/trace/CapturedReply;", "Lcom/wangzan101/mika/core/model/ModelReply;", "View", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TracePayload {
    private static final String MASK = "[redacted]";
    public static final int MAX_BLOCK = 32768;
    public static final TracePayload INSTANCE = new TracePayload();
    private static final Set<String> HIDDEN_TYPES = SetsKt.setOf((Object[]) new String[]{"reasoning", "reasoning_content", "thinking", "redacted_thinking"});
    private static final Set<String> HIDDEN_FIELDS = SetsKt.setOf((Object[]) new String[]{"encrypted_content", "reasoning_content", "thinking", "signature", "thoughtSignature", "thought_signature"});
    private static final Regex headers = new Regex("(?im)\\b(?:authorization|proxy-authorization|set-cookie|cookie)\\s*:\\s*[^\\r\\n]*");
    private static final Regex url = new Regex("https?://[^\\s\"'<>]+", RegexOption.IGNORE_CASE);
    private static final Regex userInfo = new Regex("(://)[^/?#\\s]*@");
    private static final Regex dataUri = new Regex("(?i)data:[^,\\s\"']{0,100};base64,[a-z0-9+/=_-]+");
    private static final Regex assignment = new Regex("(?i)((?:\\b(?:password|passwd|token|api[_-]?key|secret|otp|pin|authorization|cookie|session[_-]?id)|密码|口令)\\s*[=:：]\\s*)[^\\s,;&]+");
    private static final Regex identifier = new Regex("[a-zA-Z0-9_.:/-]{1,96}");

    private TracePayload() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String scrub(String value) {
        return Redactor.INSTANCE.evidence(Redactor.INSTANCE.pageData(assignment.replace(headers.replace(url.replace(dataUri.replace(value, "[attachment]"), new Function1() { // from class: com.wangzan101.mika.core.run.trace.TracePayload$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TracePayload.scrub$lambda$0((MatchResult) obj);
            }
        }), MASK), "$1[redacted]")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrub$lambda$0(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String strReplace = userInfo.replace(m.getValue(), "$1");
        String str = strReplace;
        int iIndexOfAny$default = StringsKt.indexOfAny$default((CharSequence) str, new char[]{'?', '#'}, 0, false, 6, (Object) null);
        if (iIndexOfAny$default < 0) {
            return str;
        }
        return StringsKt.take(strReplace, iIndexOfAny$default) + "?[redacted]";
    }

    public final String label(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.length() > 96) {
            return "other";
        }
        String strScrub = scrub(value);
        if (!identifier.matches(strScrub)) {
            strScrub = null;
        }
        return strScrub == null ? "other" : strScrub;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Sequence blocks$lambda$2(Message it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.asSequence(it.getParts());
    }

    public final List<RequestBlock> blocks(JsonObject body, List<Message> messages, Function1<? super String, ? extends Verb> verb, InferenceProtocol protocol) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(verb, "verb");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Sequence sequenceFilter = SequencesKt.filter(SequencesKt.flatMap(CollectionsKt.asSequence(messages), new Function1() { // from class: com.wangzan101.mika.core.run.trace.TracePayload$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TracePayload.blocks$lambda$2((Message) obj);
            }
        }), new Function1<Object, Boolean>() { // from class: com.wangzan101.mika.core.run.trace.TracePayload$blocks$$inlined$filterIsInstance$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Part.Image);
            }
        });
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        View view = new View(sequenceFilter.iterator(), verb);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        for (Map.Entry<String, JsonElement> entry : body.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!Intrinsics.areEqual(key, protocol.getInstruction()) && !Intrinsics.areEqual(key, "tools") && !Intrinsics.areEqual(key, protocol.getMessages())) {
                blocks$lambda$7$block(view, listCreateListBuilder, key, value);
            }
        }
        String instruction = protocol.getInstruction();
        if (instruction != null && (jsonElement = (JsonElement) body.get((Object) instruction)) != null) {
            blocks$lambda$7$block(view, listCreateListBuilder, instruction, jsonElement);
        }
        Object obj = body.get((Object) "tools");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        int i = 0;
        if (jsonArray != null) {
            int i2 = 0;
            for (JsonElement jsonElement2 : jsonArray) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                blocks$lambda$7$block(view, listCreateListBuilder, "tools[" + i2 + "]", jsonElement2);
                i2 = i3;
            }
        }
        Object obj2 = body.get((Object) protocol.getMessages());
        JsonArray jsonArray2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
        if (jsonArray2 != null) {
            for (JsonElement jsonElement3 : jsonArray2) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                blocks$lambda$7$block(view, listCreateListBuilder, protocol.getMessages() + "[" + i + "]", jsonElement3);
                i = i4;
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    private static final void blocks$lambda$7$block(View view, List<RequestBlock> list, String str, JsonElement jsonElement) {
        String strHex = ByteString.INSTANCE.encodeUtf8(jsonElement.toString()).sha256().hex();
        view.setTruncation(null);
        String string = View.clean$default(view, jsonElement, 0, 2, null).toString();
        list.add(new RequestBlock(str, strHex, StringsKt.take(string, 32768), view.reasonFor(string)));
    }

    public final CapturedReply reply(ModelReply reply, Function1<? super String, ? extends Verb> verb) {
        Intrinsics.checkNotNullParameter(reply, "reply");
        Intrinsics.checkNotNullParameter(verb, "verb");
        View view = new View(CollectionsKt.emptyList().iterator(), verb);
        StringBuilder sb = new StringBuilder();
        for (Part part : reply.getParts()) {
            if (part instanceof Part.Text) {
                sb.append(View.clean$default(view, JsonElementKt.JsonPrimitive(((Part.Text) part).getText()), 0, 2, null)).append('\n');
            } else if (!(part instanceof Part.ToolCall)) {
                Unit unit = Unit.INSTANCE;
            } else {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "function_call");
                Part.ToolCall toolCall = (Part.ToolCall) part;
                JsonElementBuildersKt.put(jsonObjectBuilder, "name", toolCall.getName());
                JsonElementBuildersKt.put(jsonObjectBuilder, PhoneCallPortKt.CALL_ID_FIELD, toolCall.getId());
                JsonElementBuildersKt.put(jsonObjectBuilder, "arguments", toolCall.getArgsJson());
                sb.append(View.clean$default(view, jsonObjectBuilder.build(), 0, 2, null)).append('\n');
            }
            if (sb.length() > 32768) {
                break;
            }
        }
        String string = sb.toString();
        String strReasonFor = view.reasonFor(string);
        if (strReasonFor != null) {
            string = StringsKt.take(string, 32768) + "\n[truncated]";
        }
        return new CapturedReply(string, strReasonFor);
    }

    /* JADX INFO: compiled from: TracePayload.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0007*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0007H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/run/trace/TracePayload$View;", "", "images", "", "Lcom/wangzan101/mika/core/model/Part$Image;", "verb", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/tool/Verb;", "<init>", "(Ljava/util/Iterator;Lkotlin/jvm/functions/Function1;)V", "calls", "", "truncation", "getTruncation", "()Ljava/lang/String;", "setTruncation", "(Ljava/lang/String;)V", "reasonFor", "text", "clean", "Lkotlinx/serialization/json/JsonElement;", "v", "depth", "", "Lkotlinx/serialization/json/JsonObject;", "key", "encoded", "Lkotlinx/serialization/json/JsonPrimitive;", "original", "safe", "parsed", "s", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class View {
        private final Map<String, Verb> calls;
        private final Iterator<Part.Image> images;
        private String truncation;
        private final Function1<String, Verb> verb;

        /* JADX WARN: Multi-variable type inference failed */
        public View(Iterator<Part.Image> images, Function1<? super String, ? extends Verb> verb) {
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(verb, "verb");
            this.images = images;
            this.verb = verb;
            this.calls = new LinkedHashMap();
        }

        public final String getTruncation() {
            return this.truncation;
        }

        public final void setTruncation(String str) {
            this.truncation = str;
        }

        public final String reasonFor(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            String str = this.truncation;
            if (str != null) {
                return str;
            }
            if (text.length() > 32768) {
                return "block_size_limit";
            }
            return null;
        }

        public static /* synthetic */ JsonElement clean$default(View view, JsonElement jsonElement, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return view.clean(jsonElement, i);
        }

        /* JADX WARN: Code duplicated, block: B:123:0x024a  */
        /* JADX WARN: Code duplicated, block: B:191:0x0416  */
        /* JADX WARN: Code duplicated, block: B:64:0x0142  */
        /* JADX WARN: Code duplicated, block: B:66:0x014f  */
        /* JADX WARN: Code duplicated, block: B:67:0x0152  */
        /* JADX WARN: Code duplicated, block: B:69:0x0155  */
        /* JADX WARN: Code duplicated, block: B:70:0x015a  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final JsonElement clean(JsonElement v, int depth) {
            Object obj;
            JsonObject jsonObject;
            String strText;
            Iterator it;
            JsonElement jsonElementJsonPrimitive;
            Intrinsics.checkNotNullParameter(v, "v");
            if (depth > 32) {
                this.truncation = "nesting_limit";
                return JsonElementKt.JsonPrimitive("[truncated]");
            }
            boolean z = v instanceof JsonPrimitive;
            if (z) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) v;
                if (jsonPrimitive.getIsString() && jsonPrimitive.getContent().length() > 32768) {
                    this.truncation = "block_size_limit";
                    String strTake = StringsKt.take(jsonPrimitive.getContent(), 32768);
                    int iLastIndexOfAny$default = StringsKt.lastIndexOfAny$default((CharSequence) strTake, new char[]{' ', '\n', CharUtils.CR, '\t'}, 0, false, 6, (Object) null);
                    return JsonElementKt.JsonPrimitive(TracePayload.INSTANCE.scrub(iLastIndexOfAny$default < 0 ? "" : StringsKt.take(strTake, iLastIndexOfAny$default)) + "[truncated]");
                }
            }
            boolean z2 = true;
            if (!(v instanceof JsonArray)) {
                if (!(v instanceof JsonObject)) {
                    if (z) {
                        JsonPrimitive jsonPrimitive2 = (JsonPrimitive) v;
                        if (jsonPrimitive2.getIsString()) {
                            return JsonElementKt.JsonPrimitive(TracePayload.INSTANCE.scrub(jsonPrimitive2.getContent()));
                        }
                    }
                    return v;
                }
                String strClean$str = clean$str(v, "type");
                String strClean$str2 = null;
                strClean$str2 = null;
                strClean$str2 = null;
                strClean$str2 = null;
                strClean$str2 = null;
                strClean$str2 = null;
                if (strClean$str == null) {
                    obj = ((JsonObject) v).get((Object) "inlineData");
                    if (obj instanceof JsonObject) {
                        jsonObject = (JsonObject) obj;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        strText = text(jsonObject, McpCategory.DATA);
                    } else {
                        strText = null;
                    }
                } else {
                    int iHashCode = strClean$str.hashCode();
                    if (iHashCode != -877823861) {
                        if (iHashCode != 27255974) {
                            if (iHashCode == 100313435 && strClean$str.equals("image")) {
                                Object obj2 = ((JsonObject) v).get((Object) TaskService.EXTRA_SOURCE);
                                JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                                if (jsonObject2 != null) {
                                    strText = text(jsonObject2, McpCategory.DATA);
                                } else {
                                    strText = null;
                                }
                            } else {
                                obj = ((JsonObject) v).get((Object) "inlineData");
                                if (obj instanceof JsonObject) {
                                    jsonObject = (JsonObject) obj;
                                } else {
                                    jsonObject = null;
                                }
                                if (jsonObject != null) {
                                    strText = text(jsonObject, McpCategory.DATA);
                                } else {
                                    strText = null;
                                }
                            }
                        } else if (strClean$str.equals("input_image")) {
                            strText = clean$str(v, "image_url");
                        } else {
                            obj = ((JsonObject) v).get((Object) "inlineData");
                            if (obj instanceof JsonObject) {
                                jsonObject = (JsonObject) obj;
                            } else {
                                jsonObject = null;
                            }
                            if (jsonObject != null) {
                                strText = text(jsonObject, McpCategory.DATA);
                            } else {
                                strText = null;
                            }
                        }
                    } else if (strClean$str.equals("image_url")) {
                        Object obj3 = ((JsonObject) v).get((Object) "image_url");
                        JsonObject jsonObject3 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                        if (jsonObject3 != null) {
                            strText = text(jsonObject3, ImagesContract.URL);
                        } else {
                            strText = null;
                        }
                    } else {
                        obj = ((JsonObject) v).get((Object) "inlineData");
                        if (obj instanceof JsonObject) {
                            jsonObject = (JsonObject) obj;
                        } else {
                            jsonObject = null;
                        }
                        if (jsonObject != null) {
                            strText = text(jsonObject, McpCategory.DATA);
                        } else {
                            strText = null;
                        }
                    }
                }
                if (strText == null) {
                    if (CollectionsKt.contains(TracePayload.HIDDEN_TYPES, strClean$str) || Intrinsics.areEqual(clean$str(v, HintConstants.AUTOFILL_HINT_PASSWORD), "true") || Intrinsics.areEqual(clean$str(v, "isPassword"), "true") || StringsKt.equals(strClean$str, HintConstants.AUTOFILL_HINT_PASSWORD, true) || Intrinsics.areEqual(clean$str(v, "thought"), "true")) {
                        return JsonElementKt.JsonPrimitive(TracePayload.MASK);
                    }
                    String str = PhoneCallPortKt.CALL_ID_FIELD;
                    String strClean$str3 = clean$str(v, PhoneCallPortKt.CALL_ID_FIELD);
                    if (strClean$str3 == null) {
                        strClean$str3 = clean$str(v, "id");
                    }
                    if (strClean$str3 != null) {
                        if (strClean$str != null) {
                            int iHashCode2 = strClean$str.hashCode();
                            if (iHashCode2 != -983248288) {
                                if (iHashCode2 != 1380938712) {
                                    if (iHashCode2 == 2053138021 && strClean$str.equals("function_call")) {
                                        strClean$str2 = clean$str(v, "name");
                                    }
                                } else if (strClean$str.equals("function")) {
                                    Object obj4 = ((JsonObject) v).get((Object) "function");
                                    JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                                    if (jsonObject4 != null) {
                                        strClean$str2 = text(jsonObject4, "name");
                                    }
                                }
                            } else if (strClean$str.equals("tool_use")) {
                                strClean$str2 = clean$str(v, "name");
                            }
                        }
                        if (strClean$str2 != null) {
                            this.calls.put(strClean$str3, this.verb.invoke(strClean$str2));
                        }
                    }
                    Map map = (Map) v;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        Object key = entry.getKey();
                        String str2 = (String) entry.getKey();
                        JsonElement jsonElement = (JsonElement) entry.getValue();
                        if (Redactor.INSTANCE.secretName$core(str2) || TracePayload.HIDDEN_FIELDS.contains(str2)) {
                            it = it2;
                        } else {
                            it = it2;
                            if (!StringsKt.contains(str2, "base64", z2)) {
                                if (Intrinsics.areEqual(str2, "reasoning") && !(jsonElement instanceof JsonObject)) {
                                    jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive(TracePayload.MASK);
                                } else if (Intrinsics.areEqual(str2, "arguments") && (Intrinsics.areEqual(strClean$str, "function_call") || clean$str(v, "name") != null)) {
                                    jsonElementJsonPrimitive = clean$arguments(this, depth, clean$str(v, "name"), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "input") && Intrinsics.areEqual(strClean$str, "tool_use")) {
                                    jsonElementJsonPrimitive = clean$arguments(this, depth, clean$str(v, "name"), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "args") && clean$str(v, "name") != null) {
                                    jsonElementJsonPrimitive = clean$arguments(this, depth, clean$str(v, "name"), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "output") && Intrinsics.areEqual(strClean$str, "function_call_output")) {
                                    jsonElementJsonPrimitive = clean$result(this, depth, this.calls.get(clean$str(v, str)), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "content") && Intrinsics.areEqual(strClean$str, "tool_result")) {
                                    jsonElementJsonPrimitive = clean$result(this, depth, this.calls.get(clean$str(v, "tool_use_id")), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "content") && Intrinsics.areEqual(clean$str(v, InterfacesKt.DESCRIBED_ROLE), "tool")) {
                                    jsonElementJsonPrimitive = clean$result(this, depth, this.calls.get(clean$str(v, "tool_call_id")), jsonElement);
                                } else if (Intrinsics.areEqual(str2, "response") && clean$str(v, "name") != null && (jsonElement instanceof JsonObject)) {
                                    Map map2 = (Map) jsonElement;
                                    if (!map2.containsKey("content")) {
                                        str = str;
                                        strClean$str = strClean$str;
                                        jsonElementJsonPrimitive = clean(jsonElement, depth + 1);
                                    } else {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
                                        for (Map.Entry entry2 : map2.entrySet()) {
                                            Object key2 = entry2.getKey();
                                            String str3 = str;
                                            String str4 = (String) entry2.getKey();
                                            JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                                            linkedHashMap2.put(key2, Intrinsics.areEqual(str4, "content") ? clean$result(this, depth, this.verb.invoke(clean$str(v, "name")), jsonElement2) : clean(jsonElement2, depth + 1));
                                            strClean$str = strClean$str;
                                            str = str3;
                                        }
                                        str = str;
                                        strClean$str = strClean$str;
                                        jsonElementJsonPrimitive = new JsonObject(linkedHashMap2);
                                    }
                                } else {
                                    str = str;
                                    strClean$str = strClean$str;
                                    jsonElementJsonPrimitive = clean(jsonElement, depth + 1);
                                }
                                str = str;
                                strClean$str = strClean$str;
                            }
                            linkedHashMap.put(key, jsonElementJsonPrimitive);
                            it2 = it;
                            strClean$str = strClean$str;
                            str = str;
                            z2 = true;
                        }
                        jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive(TracePayload.MASK);
                        linkedHashMap.put(key, jsonElementJsonPrimitive);
                        it2 = it;
                        strClean$str = strClean$str;
                        str = str;
                        z2 = true;
                    }
                    return new JsonObject(linkedHashMap);
                }
                Part.Image next = this.images.hasNext() ? this.images.next() : null;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", "input_image");
                JsonElementBuildersKt.put(jsonObjectBuilder, "width", Integer.valueOf(next != null ? next.getWidth() : 0));
                JsonElementBuildersKt.put(jsonObjectBuilder, "height", Integer.valueOf(next != null ? next.getHeight() : 0));
                JsonElementBuildersKt.put(jsonObjectBuilder, "sha256", ByteString.INSTANCE.encodeUtf8(strText).sha256().hex());
                return jsonObjectBuilder.build();
            }
            Iterable iterable = (Iterable) v;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it3 = iterable.iterator();
            while (it3.hasNext()) {
                arrayList.add(clean((JsonElement) it3.next(), depth + 1));
            }
            return new JsonArray(arrayList);
        }

        private static final String clean$str(JsonElement jsonElement, String str) {
            Object obj = ((JsonObject) jsonElement).get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x001b  */
        private static final JsonElement clean$arguments(View view, int i, String str, JsonElement jsonElement) {
            String string;
            boolean z = jsonElement instanceof JsonPrimitive;
            JsonPrimitive jsonPrimitive = z ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null) {
                string = jsonElement.toString();
            } else {
                JsonPrimitive jsonPrimitive2 = jsonPrimitive.getIsString() ? jsonPrimitive : null;
                if (jsonPrimitive2 == null || (string = jsonPrimitive2.getContent()) == null) {
                    string = jsonElement.toString();
                }
            }
            JsonElement jsonElementClean = view.clean(view.parsed(Redactor.INSTANCE.args(view.verb.invoke(str), string, true)), i + 1);
            return (z && ((JsonPrimitive) jsonElement).getIsString()) ? view.encoded(string, jsonElementClean) : jsonElementClean;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final JsonElement clean$result(View view, int i, Verb verb, JsonElement jsonElement) {
            JsonElement jsonElementClean;
            if (verb == Verb.AskUser) {
                return JsonElementKt.JsonPrimitive(TracePayload.MASK);
            }
            if (!(jsonElement instanceof JsonArray)) {
                return clean$result$plain(view, verb, i, jsonElement);
            }
            Iterable<JsonElement> iterable = (Iterable) jsonElement;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (JsonElement jsonElement2 : iterable) {
                if ((jsonElement2 instanceof JsonObject) && Intrinsics.areEqual(view.text((JsonObject) jsonElement2, "type"), "text")) {
                    Map map = (Map) jsonElement2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        String str = (String) entry.getKey();
                        JsonElement jsonElement3 = (JsonElement) entry.getValue();
                        linkedHashMap.put(key, Intrinsics.areEqual(str, "text") ? clean$result$plain(view, verb, i, jsonElement3) : view.clean(jsonElement3, i + 1));
                    }
                    jsonElementClean = new JsonObject(linkedHashMap);
                } else {
                    jsonElementClean = view.clean(jsonElement2, i + 1);
                }
                arrayList.add(jsonElementClean);
            }
            return new JsonArray(arrayList);
        }

        private static final JsonElement clean$result$plain(View view, Verb verb, int i, JsonElement jsonElement) {
            JsonElement dVar;
            String content = null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                }
            }
            if (content != null && (dVar = view.parsed(content)) != null) {
                jsonElement = dVar;
            }
            if (jsonElement instanceof JsonObject) {
                jsonElement = Redactor.INSTANCE.result(verb, (JsonObject) jsonElement);
            }
            JsonElement jsonElementClean = view.clean(jsonElement, i + 1);
            return content == null ? jsonElementClean : view.encoded(content, jsonElementClean);
        }

        private final String text(JsonObject jsonObject, String str) {
            Object obj = jsonObject.get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getContentOrNull(jsonPrimitive);
            }
            return null;
        }

        private final JsonPrimitive encoded(String original, JsonElement safe) {
            if (Intrinsics.areEqual(parsed(original), safe)) {
                return JsonElementKt.JsonPrimitive(original);
            }
            if (safe instanceof JsonPrimitive) {
                JsonPrimitive jsonPrimitive = (JsonPrimitive) safe;
                if (jsonPrimitive.getIsString()) {
                    return jsonPrimitive;
                }
            }
            return JsonElementKt.JsonPrimitive(safe.toString());
        }

        private final JsonElement parsed(String s) {
            JsonPrimitive jsonPrimitiveM9749constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                View view = this;
                jsonPrimitiveM9749constructorimpl = Result.m9749constructorimpl(Json.INSTANCE.parseToJsonElement(s));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                jsonPrimitiveM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9752exceptionOrNullimpl(jsonPrimitiveM9749constructorimpl) != null) {
                jsonPrimitiveM9749constructorimpl = JsonElementKt.JsonPrimitive(s);
            }
            return (JsonElement) jsonPrimitiveM9749constructorimpl;
        }
    }
}
