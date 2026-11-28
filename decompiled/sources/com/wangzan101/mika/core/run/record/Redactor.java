package com.wangzan101.mika.core.run.record;

import androidx.autofill.HintConstants;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Redactor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\u001e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0002J\u000e\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J6\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010,J\u000e\u0010-\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J\u0015\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0005H\u0000¢\u0006\u0002\b4J\u0018\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0011H\u0002J\u0010\u0010:\u001a\u00020\u00052\u0006\u0010;\u001a\u00020\u0005H\u0002J\u0010\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u0005H\u0002J\u0018\u0010C\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/wangzan101/mika/core/run/record/Redactor;", "", "<init>", "()V", "MASK", "", "SK_KEY", "Lkotlin/text/Regex;", "BEARER", "GOOGLE_KEY", "GOOGLE_AUTH_KEY", "GITHUB_TOKEN", "args", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "argsJson", "secretField", "", "phoneRun", "script", "NOTICE_TEXT_FIELDS", "", "result", "Lkotlinx/serialization/json/JsonObject;", "content", "noticeOutcomeMasked", "o", "maskFields", "fields", "STRING_LITERAL", "TEMPLATE_HOLE", "MEMORY_ARGS", "CODE_WORD", "CODE_DIGITS", "CODE_WINDOW", "", "evidence", "s", "text", "network", "Lcom/wangzan101/mika/core/run/record/Redactor$Network;", ImagesContract.URL, "body", "headers", "", "pageData", "SECRET_WORDS", "SECRET_COMPOUNDS", "CASE_BOUNDARY", "WORD_SPLIT", "secretName", "name", "secretName$core", "OAUTH_MARKERS", "OAUTH_RESULTS", "maskParams", "q", "bareKey", "maskUrl", "u", "JSON_PAIR", "FORM", "maskBody", "b", "JWT", "LONG_WITH_SLASH", "LONG", "values", "slash", "Network", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Redactor {
    private static final int CODE_WINDOW = 24;
    public static final String MASK = "***";
    public static final Redactor INSTANCE = new Redactor();
    private static final Regex SK_KEY = new Regex("\\bsk-[A-Za-z0-9_\\-]{16,}");
    private static final Regex BEARER = new Regex("\\bBearer\\s+[A-Za-z0-9._~+/=\\-]{8,}");
    private static final Regex GOOGLE_KEY = new Regex("\\bAIza[0-9A-Za-z_\\-]{30,}");
    private static final Regex GOOGLE_AUTH_KEY = new Regex("\\bAQ\\.[0-9A-Za-z_\\-]{20,}");
    private static final Regex GITHUB_TOKEN = new Regex("\\bgh[pousr]_[A-Za-z0-9]{20,}");
    private static final Set<String> NOTICE_TEXT_FIELDS = SetsKt.setOf((Object[]) new String[]{"chat", "sender", "text"});
    private static final Regex STRING_LITERAL = new Regex("'(?:\\\\.|[^'\\\\])*'|\"(?:\\\\.|[^\"\\\\])*\"|`(?:\\\\.|[^`\\\\])*`");
    private static final Regex TEMPLATE_HOLE = new Regex("\\$\\{[^}]*\\}");
    private static final Set<String> MEMORY_ARGS = SetsKt.setOf((Object[]) new String[]{"content", "quote", "keywords"});
    private static final Regex CODE_WORD = new Regex("验证|校验码|动态码|动态密码|确认码|安全码|短信|口令|(?i:\\b(?:code|otp|passcode|pin|2fa)\\b)");
    private static final Regex CODE_DIGITS = new Regex("(?<![\\d.¥$€£])(?<!\\d,)(?<![¥$€£] )\\d(?:[ \\-]?\\d){3,7}(?!\\d)(?!\\.\\d)(?!,\\d{3}(?!\\d))(?!\\s*(?:年|元|块|角|分钟|小时|秒|天|月|日|号|次|个|人|件|条|米|公里|千米|克|公斤|千克|斤|吨|度|℃|°|%|‰|[¥$€£]|(?i:km|kg|mb|gb|kb|ms|cm|mm|mah|rmb|usd|cny)\\b))");
    private static final Set<String> SECRET_WORDS = SetsKt.setOf((Object[]) new String[]{HelperHandoff.KEY_TOKEN, "tokens", "secret", HintConstants.AUTOFILL_HINT_PASSWORD, "passwd", "pwd", "passcode", "session", "sessionid", "sessid", "sid", "auth", "authorization", "csrf", "xsrf", "signature", "sig", "otp", "cookie", "credential", "credentials", "apikey", "jwt", "bearer", "pin", "privatekey"});
    private static final Set<String> SECRET_COMPOUNDS = SetsKt.setOf((Object[]) new String[]{"apikey", "accesskey", "secretkey", "privatekey", "clientsecret", "sessionkey", "authkey"});
    private static final Regex CASE_BOUNDARY = new Regex("(?<=[a-z0-9])(?=[A-Z])");
    private static final Regex WORD_SPLIT = new Regex("[^A-Za-z0-9]+");
    private static final Set<String> OAUTH_MARKERS = SetsKt.setOf((Object[]) new String[]{"state", "redirect_uri", "client_id", "code_verifier"});
    private static final Set<String> OAUTH_RESULTS = SetsKt.setOf((Object[]) new String[]{"code", "state"});
    private static final Regex JSON_PAIR = new Regex("\"((?:[^\"\\\\]|\\\\.){1,100})\"(\\s*:\\s*)(\"(?:[^\"\\\\]|\\\\.)*\"|-?\\d[\\d.eE+\\-]*|true|false|null)");
    private static final Regex FORM = new Regex("^[^\\s{}\\[\\]\"<>]+=[^\\s]*$");
    private static final Regex JWT = new Regex("\\beyJ[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}\\.[A-Za-z0-9_\\-]{8,}");
    private static final Regex LONG_WITH_SLASH = new Regex("[A-Za-z0-9_\\-+/=]{32,}");
    private static final Regex LONG = new Regex("[A-Za-z0-9_\\-+=]{32,}");

    /* JADX INFO: compiled from: Redactor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verb.values().length];
            try {
                iArr[Verb.MemorySearch.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Verb.NoticesRead.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Verb.HistoryRead.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Verb.HandToUser.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Verb.PhoneCommand.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Redactor() {
    }

    public final String args(Verb verb, String argsJson, boolean secretField) {
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        if (verb == Verb.MemorySave || verb == Verb.MemoryEdit) {
            return maskFields(argsJson, MEMORY_ARGS);
        }
        if (verb == Verb.Script) {
            return script(argsJson);
        }
        if (verb == Verb.PhoneCommand) {
            return maskFields(argsJson, SetsKt.setOf("command"));
        }
        if (verb == Verb.NoticesRead) {
            return maskFields(argsJson, SetsKt.setOf(SearchIntents.EXTRA_QUERY));
        }
        if (verb == Verb.PhoneRun) {
            return phoneRun(argsJson);
        }
        if (verb != Verb.TypeText || !secretField) {
            return text(argsJson);
        }
        JsonObject jsonObject = null;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            if (toJsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) toJsonElement;
            }
        } catch (SerializationException unused) {
        }
        if (jsonObject == null) {
            return "***";
        }
        JsonObject jsonObject2 = jsonObject;
        if (jsonObject2.containsKey((Object) "text")) {
            jsonObject = new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***"))));
        }
        return text(jsonObject.toString());
    }

    private final String phoneRun(String argsJson) {
        JsonObject jsonObject;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (SerializationException unused) {
        }
        if (jsonObject == null) {
            return "***";
        }
        Object obj = jsonObject.get((Object) RootControl.KEY_COMMANDS);
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return text(argsJson);
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonObject jsonObject2 : jsonArray2) {
            JsonObject jsonObject3 = jsonObject2 instanceof JsonObject ? (JsonObject) jsonObject2 : null;
            if (jsonObject3 != null) {
                JsonObject jsonObject4 = jsonObject3;
                if (jsonObject4.containsKey((Object) "text") && Intrinsics.areEqual(jsonObject3.get((Object) "op"), JsonElementKt.JsonPrimitive("type"))) {
                    jsonObject3 = new JsonObject(MapsKt.plus(jsonObject4, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***"))));
                }
                jsonObject2 = jsonObject3;
            }
            arrayList.add(jsonObject2);
        }
        return text(new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to(RootControl.KEY_COMMANDS, new JsonArray(arrayList)))).toString());
    }

    private final String script(String argsJson) {
        JsonObject jsonObject;
        String content;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
        } catch (SerializationException unused) {
        }
        if (jsonObject == null) {
            return "***";
        }
        Object obj = jsonObject.get((Object) "code");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            JsonPrimitive jsonPrimitive2 = jsonPrimitive.getIsString() ? jsonPrimitive : null;
            if (jsonPrimitive2 != null && (content = jsonPrimitive2.getContent()) != null) {
                return text(new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("code", JsonElementKt.JsonPrimitive(STRING_LITERAL.replace(content, new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Redactor.script$lambda$4((MatchResult) obj2);
                    }
                }))))).toString());
            }
        }
        return text(argsJson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        char cFirst = StringsKt.first(m.getValue());
        String strSubstring = m.getValue().substring(1, m.getValue().length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str = strSubstring;
        if (str.length() == 0) {
            return m.getValue();
        }
        if (cFirst == '`') {
            return "`" + SequencesKt.joinToString$default(Regex.findAll$default(TEMPLATE_HOLE, str, 0, 2, null), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Redactor.script$lambda$4$lambda$3((MatchResult) obj);
                }
            }, 30, null) + "***`";
        }
        return cFirst + "***" + cFirst;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4$lambda$3(MatchResult h) {
        Intrinsics.checkNotNullParameter(h, "h");
        return "***" + STRING_LITERAL.replace(h.getValue(), new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.script$lambda$4$lambda$3$lambda$2((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence script$lambda$4$lambda$3$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "'***'";
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0200  */
    public final JsonObject result(Verb verb, JsonObject content) {
        JsonElement jsonElementJsonPrimitive;
        JsonObject jsonObjectNoticeOutcomeMasked;
        Intrinsics.checkNotNullParameter(content, "content");
        int i = verb == null ? -1 : WhenMappings.$EnumSwitchMapping$0[verb.ordinal()];
        if (i == 1) {
            Object obj = content.get("memories");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null) {
                return content;
            }
            JsonObject jsonObject = content;
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            for (JsonElement jsonElement : jsonArray2) {
                JsonElement jsonElementJsonPrimitive2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonElementJsonPrimitive2 != null) {
                    Map map = (Map) jsonElementJsonPrimitive2;
                    if (map.containsKey("content")) {
                        jsonElementJsonPrimitive2 = new JsonObject(MapsKt.plus(map, TuplesKt.to("content", JsonElementKt.JsonPrimitive("***"))));
                    }
                    if (jsonElementJsonPrimitive2 == null) {
                        jsonElementJsonPrimitive2 = JsonElementKt.JsonPrimitive("***");
                    }
                } else {
                    jsonElementJsonPrimitive2 = JsonElementKt.JsonPrimitive("***");
                }
                arrayList.add(jsonElementJsonPrimitive2);
            }
            return new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("memories", new JsonArray(arrayList))));
        }
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    JsonObject jsonObject2 = content;
                    return jsonObject2.containsKey((Object) "userNote") ? new JsonObject(MapsKt.plus(jsonObject2, TuplesKt.to("userNote", JsonElementKt.JsonPrimitive("***")))) : content;
                }
                if (i != 5) {
                    return content;
                }
                JsonObject jsonObject3 = content;
                return jsonObject3.containsKey((Object) "output") ? new JsonObject(MapsKt.plus(jsonObject3, TuplesKt.to("output", JsonElementKt.JsonPrimitive("***")))) : content;
            }
            JsonObject jsonObjectNoticeOutcomeMasked2 = noticeOutcomeMasked(content);
            Object obj2 = jsonObjectNoticeOutcomeMasked2.get("turns");
            JsonArray jsonArray3 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (jsonArray3 == null) {
                return jsonObjectNoticeOutcomeMasked2;
            }
            JsonObject jsonObject4 = jsonObjectNoticeOutcomeMasked2;
            JsonArray jsonArray4 = jsonArray3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray4, 10));
            for (JsonObject jsonObject5 : jsonArray4) {
                JsonObject jsonObject6 = jsonObject5 instanceof JsonObject ? (JsonObject) jsonObject5 : null;
                if (jsonObject6 != null && (jsonObjectNoticeOutcomeMasked = INSTANCE.noticeOutcomeMasked(jsonObject6)) != null) {
                    jsonObject5 = jsonObjectNoticeOutcomeMasked;
                }
                arrayList2.add(jsonObject5);
            }
            return new JsonObject(MapsKt.plus(jsonObject4, TuplesKt.to("turns", new JsonArray(arrayList2))));
        }
        JsonObject jsonObject7 = content;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject7.size()));
        Iterator<T> it = jsonObject7.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            Object obj3 = (JsonElement) entry.getValue();
            if ((Intrinsics.areEqual(str, "items") || Intrinsics.areEqual(str, "notes")) && (obj3 instanceof JsonArray)) {
                Iterable<JsonElement> iterable = (Iterable) obj3;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                for (JsonElement jsonElement2 : iterable) {
                    JsonObject jsonObject8 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                    if (jsonObject8 != null) {
                        JsonObject jsonObject9 = jsonObject8;
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(jsonObject9.size()));
                        Iterator<T> it2 = jsonObject9.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            Object key2 = entry2.getKey();
                            String str2 = (String) entry2.getKey();
                            JsonPrimitive JsonPrimitive = (JsonElement) entry2.getValue();
                            if (NOTICE_TEXT_FIELDS.contains(str2)) {
                                JsonPrimitive = JsonElementKt.JsonPrimitive("***");
                            }
                            linkedHashMap2.put(key2, JsonPrimitive);
                        }
                        jsonElementJsonPrimitive = new JsonObject(linkedHashMap2);
                    } else {
                        jsonElementJsonPrimitive = JsonElementKt.JsonPrimitive("***");
                    }
                    arrayList3.add(jsonElementJsonPrimitive);
                }
                obj3 = (JsonElement) new JsonArray(arrayList3);
            }
            linkedHashMap.put(key, obj3);
        }
        return new JsonObject(linkedHashMap);
    }

    private final JsonObject noticeOutcomeMasked(JsonObject o) {
        Object obj = o.get(HistoryRead.NOTICE);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (!(jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true) : false)) {
            return o;
        }
        JsonObject jsonObject = o;
        return jsonObject.containsKey((Object) "outcome") ? new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("outcome", JsonElementKt.JsonPrimitive("***")))) : o;
    }

    private final String maskFields(String argsJson, Set<String> fields) {
        JsonObject jsonObject = null;
        try {
            JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
            if (toJsonElement instanceof JsonObject) {
                jsonObject = (JsonObject) toJsonElement;
            }
        } catch (SerializationException unused) {
        }
        if (jsonObject == null) {
            return "***";
        }
        JsonObject jsonObject2 = jsonObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(jsonObject2.size()));
        for (Map.Entry entry : jsonObject2.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            JsonPrimitive JsonPrimitive = (JsonElement) entry.getValue();
            if (fields.contains(str)) {
                JsonPrimitive = JsonElementKt.JsonPrimitive("***");
            }
            linkedHashMap.put(key, JsonPrimitive);
        }
        return text(new JsonObject(linkedHashMap).toString());
    }

    public final String evidence(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String strText = text(s);
        String str = strText;
        final List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(CODE_WORD, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.evidence$lambda$16((MatchResult) obj);
            }
        }));
        return list.isEmpty() ? strText : CODE_DIGITS.replace(str, new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.evidence$lambda$18(list, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntRange evidence$lambda$16(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence evidence$lambda$18(List list, MatchResult m) {
        int first;
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            value = m.getValue();
        } else {
            Iterator it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    IntRange intRange = (IntRange) it.next();
                    int first2 = m.getRange().getFirst() - intRange.getLast();
                    if ((1 <= first2 && first2 < 26) || (1 <= (first = intRange.getFirst() - m.getRange().getLast()) && first < 26)) {
                        value = "***";
                    }
                } else {
                    value = m.getValue();
                }
            }
        }
        return value;
    }

    public final String text(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Iterator it = CollectionsKt.listOf((Object[]) new Regex[]{SK_KEY, GOOGLE_KEY, GOOGLE_AUTH_KEY, GITHUB_TOKEN}).iterator();
        while (it.hasNext()) {
            s = ((Regex) it.next()).replace(s, "***");
        }
        return BEARER.replace(s, "Bearer ***");
    }

    /* JADX INFO: compiled from: Redactor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/run/record/Redactor$Network;", "", ImagesContract.URL, "", "body", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getUrl", "()Ljava/lang/String;", "getBody", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Network {
        private final String body;
        private final Map<String, String> headers;
        private final String url;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Network copy$default(Network network, String str, String str2, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = network.url;
            }
            if ((i & 2) != 0) {
                str2 = network.body;
            }
            if ((i & 4) != 0) {
                map = network.headers;
            }
            return network.copy(str, str2, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Map<String, String> component3() {
            return this.headers;
        }

        public final Network copy(String url, String body, Map<String, String> headers) {
            return new Network(url, body, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Network)) {
                return false;
            }
            Network network = (Network) other;
            return Intrinsics.areEqual(this.url, network.url) && Intrinsics.areEqual(this.body, network.body) && Intrinsics.areEqual(this.headers, network.headers);
        }

        public int hashCode() {
            String str = this.url;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.body;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Map<String, String> map = this.headers;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Network(url=" + this.url + ", body=" + this.body + ", headers=" + this.headers + ")";
        }

        public Network(String str, String str2, Map<String, String> map) {
            this.url = str;
            this.body = str2;
            this.headers = map;
        }

        public final String getBody() {
            return this.body;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Network network$default(Redactor redactor, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return redactor.network(str, str2, map);
    }

    public final Network network(String url, String body, Map<String, String> headers) {
        String strValues;
        String strValues2;
        LinkedHashMap linkedHashMap = null;
        if (url != null) {
            Redactor redactor = INSTANCE;
            strValues = redactor.values(redactor.maskUrl(url), false);
        } else {
            strValues = null;
        }
        if (body != null) {
            Redactor redactor2 = INSTANCE;
            strValues2 = redactor2.values(redactor2.maskBody(body), true);
        } else {
            strValues2 = null;
        }
        if (headers != null) {
            linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(headers.size()));
            Iterator<T> it = headers.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Redactor redactor3 = INSTANCE;
                linkedHashMap.put(key, redactor3.secretName$core(str) ? "***" : redactor3.values(str2, true));
            }
        }
        return new Network(strValues, strValues2, linkedHashMap);
    }

    public final String pageData(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return values(maskBody(s), false);
    }

    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    public final boolean secretName$core(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<String> listSplit = WORD_SPLIT.split(name, 0);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listSplit.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, CASE_BOUNDARY.split((String) it.next(), 0));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String lowerCase = ((String) it2.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList3.add(lowerCase);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = arrayList4;
        if ((arrayList5 instanceof Collection) && arrayList5.isEmpty()) {
            if (SECRET_COMPOUNDS.contains(CollectionsKt.joinToString$default(arrayList5, "", null, null, 0, null, null, 62, null))) {
                return false;
            }
        } else {
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                if (SECRET_WORDS.contains((String) it3.next())) {
                }
            }
            if (SECRET_COMPOUNDS.contains(CollectionsKt.joinToString$default(arrayList5, "", null, null, 0, null, null, 62, null))) {
                return false;
            }
        }
        return true;
    }

    private final String maskParams(String q, final boolean bareKey) {
        final boolean z = true;
        List listSplit$default = StringsKt.split$default((CharSequence) q, new char[]{Typography.amp}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.substringBefore$default((String) it.next(), '=', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        boolean z2 = arrayList3 instanceof Collection;
        if (z2 && arrayList3.isEmpty()) {
            z = false;
        } else {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (OAUTH_MARKERS.contains((String) it2.next())) {
                    if (!arrayList2.contains("code")) {
                        if (!z2 || !arrayList3.isEmpty()) {
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                if (INSTANCE.secretName$core((String) it3.next())) {
                                }
                            }
                            break;
                        }
                    }
                }
            }
            z = false;
        }
        return CollectionsKt.joinToString$default(listSplit$default, "&", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.maskParams$lambda$29(bareKey, z, (String) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maskParams$lambda$29(boolean z, boolean z2, String p) {
        Intrinsics.checkNotNullParameter(p, "p");
        String str = p;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '=', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return str;
        }
        String strSubstring = p.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String lowerCase = strSubstring.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return (INSTANCE.secretName$core(strSubstring) || (z && Intrinsics.areEqual(lowerCase, "key")) || (z2 && OAUTH_RESULTS.contains(lowerCase))) ? strSubstring + "=***" : str;
    }

    private final String maskUrl(String u) {
        String strSubstring;
        String strMaskParams;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) u, '#', 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            strSubstring = u.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = u;
        }
        if (iIndexOf$default >= 0) {
            strMaskParams = u.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strMaskParams, "substring(...)");
        } else {
            strMaskParams = null;
        }
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strSubstring, '?', 0, false, 6, (Object) null);
        if (iIndexOf$default2 >= 0) {
            int i = iIndexOf$default2 + 1;
            String strSubstring2 = strSubstring.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String strSubstring3 = strSubstring.substring(i);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            strSubstring = strSubstring2 + maskParams(strSubstring3, true);
        }
        if (strMaskParams == null) {
            return strSubstring;
        }
        if (StringsKt.contains$default((CharSequence) strMaskParams, '=', false, 2, (Object) null)) {
            strMaskParams = maskParams(strMaskParams, true);
        }
        return strSubstring + "#" + strMaskParams;
    }

    private final String maskBody(String b) {
        String str = b;
        return FORM.matches(str) ? maskParams(b, false) : JSON_PAIR.replace(str, new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.maskBody$lambda$30((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence maskBody$lambda$30(MatchResult m) {
        String value;
        Intrinsics.checkNotNullParameter(m, "m");
        if (INSTANCE.secretName$core(m.getGroupValues().get(1))) {
            value = "\"" + ((Object) m.getGroupValues().get(1)) + "\"" + ((Object) m.getGroupValues().get(2)) + "\"***\"";
        } else {
            value = m.getValue();
        }
        return value;
    }

    private final String values(String s, boolean slash) {
        return text((slash ? LONG_WITH_SLASH : LONG).replace(JWT.replace(s, "***"), new Function1() { // from class: com.wangzan101.mika.core.run.record.Redactor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Redactor.values$lambda$34((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence values$lambda$34(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        String value = m.getValue();
        String str = value;
        for (int i = 0; i < str.length(); i++) {
            if (Character.isUpperCase(str.charAt(i))) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (Character.isLowerCase(str.charAt(i2))) {
                        for (int i3 = 0; i3 < str.length(); i3++) {
                            if (Character.isDigit(str.charAt(i3))) {
                                value = "***";
                                break;
                            }
                        }
                        break;
                    }
                }
                break;
            }
        }
        return value;
    }
}
