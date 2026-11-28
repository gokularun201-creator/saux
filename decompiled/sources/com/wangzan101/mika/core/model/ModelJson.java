package com.wangzan101.mika.core.model;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ModelJson.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002J%\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00072\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0013\"\u00020\t¢\u0006\u0002\u0010\u0014JN\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u0001H\u00170\u001fH\u0086@¢\u0006\u0002\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelJson;", "", "<init>", "()V", "lenient", "Lkotlinx/serialization/json/Json;", "firstObject", "Lkotlinx/serialization/json/JsonObject;", "text", "", "balancedEnd", "", "s", RootControl.KEY_START, "key", "k", "field", "Lkotlinx/serialization/json/JsonElement;", "names", "", "(Lkotlinx/serialization/json/JsonObject;[Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "JSON_ONLY", "completeParsed", ExifInterface.GPS_DIRECTION_TRUE, ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "system", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "parse", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelJson {
    public static final String JSON_ONLY = "上一条回复读不出 JSON。请只输出一个 JSON 对象,不要代码块标记,不要任何其他文字,格式照系统提示。";
    public static final ModelJson INSTANCE = new ModelJson();
    private static final Json lenient = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelJson$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelJson.lenient$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.ModelJson$completeParsed$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelJson.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.ModelJson", f = "ModelJson.kt", i = {0, 0, 0, 0, 1}, l = {74, 79}, m = "completeParsed", n = {ProviderStore.USE_MODEL, "system", "messages", "parse", "parse"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return ModelJson.this.completeParsed(null, null, null, null, this);
        }
    }

    private ModelJson() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lenient$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setLenient(true);
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final JsonObject firstObject(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_OBJ, 0, false, 6, (Object) null);
        while (true) {
            JsonObject jsonObject = null;
            if (iIndexOf$default < 0) {
                return null;
            }
            int iBalancedEnd = balancedEnd(text, iIndexOf$default);
            if (iBalancedEnd > iIndexOf$default) {
                try {
                    Json json = lenient;
                    String strSubstring = text.substring(iIndexOf$default, iBalancedEnd + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    JsonElement toJsonElement = json.parseToJsonElement(strSubstring);
                    if (toJsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) toJsonElement;
                    }
                } catch (Exception unused) {
                }
                if (jsonObject != null) {
                    return jsonObject;
                }
            }
            iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, AbstractJsonLexerKt.BEGIN_OBJ, iIndexOf$default + 1, false, 4, (Object) null);
        }
    }

    private final int balancedEnd(String s, int start) {
        int length = s.length();
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        while (start < length) {
            char cCharAt = s.charAt(start);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z2 = true;
                } else if (cCharAt == '\"') {
                    z = false;
                }
            } else if (cCharAt == '\"') {
                z = true;
            } else if (cCharAt == '{') {
                i++;
            } else if (cCharAt == '}' && (i = i - 1) == 0) {
                return start;
            }
            start++;
        }
        return -1;
    }

    private final String key(String k) throws IOException {
        String lowerCase = k.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public final JsonElement field(JsonObject jsonObject, String... names) throws IOException {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(names, "names");
        int length = names.length;
        int i = 0;
        while (true) {
            Object obj = null;
            if (i >= length) {
                return null;
            }
            String str = names[i];
            JsonElement jsonElement = (JsonElement) jsonObject.get((Object) str);
            if (jsonElement != null) {
                return jsonElement;
            }
            String strKey = key(str);
            for (Object obj2 : jsonObject.entrySet()) {
                if (Intrinsics.areEqual(INSTANCE.key((String) ((Map.Entry) obj2).getKey()), strKey)) {
                    obj = obj2;
                    break;
                }
            }
            Map.Entry entry = (Map.Entry) obj;
            if (entry != null) {
                return (JsonElement) entry.getValue();
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0137  */
    /* JADX WARN: Code duplicated, block: B:44:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final <T> Object completeParsed(ChatModel chatModel, String str, List<Message> list, Function1<? super String, ? extends T> function1, Continuation<? super T> continuation) {
        AnonymousClass1 anonymousClass1;
        Function1<? super String, ? extends T> function2;
        Function1<? super String, ? extends T> function3;
        ArrayList arrayList;
        ChatModel chatModel2 = chatModel;
        String str2 = str;
        List<Message> list2 = list;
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
        Object objComplete = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objComplete);
            List<ToolSpec> listEmptyList = CollectionsKt.emptyList();
            anonymousClass1.L$0 = chatModel2;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = list2;
            function2 = function1;
            anonymousClass1.L$3 = function2;
            anonymousClass1.label = 1;
            objComplete = chatModel2.complete(str2, list2, listEmptyList, anonymousClass1);
            if (objComplete == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                Function1<? super String, ? extends T> function4 = (Function1) anonymousClass1.L$3;
                List<Message> list3 = (List) anonymousClass1.L$2;
                String str3 = (String) anonymousClass1.L$1;
                ChatModel chatModel3 = (ChatModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objComplete);
                function2 = function4;
                chatModel2 = chatModel3;
                list2 = list3;
                str2 = str3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function3 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objComplete);
            }
            List<Part> parts = ((ModelReply) objComplete).getParts();
            arrayList = new ArrayList();
            for (T t : parts) {
                if (t instanceof Part.Text) {
                    arrayList.add(t);
                }
            }
            return function3.invoke(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelJson$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ModelJson.completeParsed$lambda$8((Part.Text) obj);
                }
            }, 30, null));
        }
        List<Part> parts2 = ((ModelReply) objComplete).getParts();
        ArrayList arrayList2 = new ArrayList();
        for (T t2 : parts2) {
            if (t2 instanceof Part.Text) {
                arrayList2.add(t2);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelJson$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelJson.completeParsed$lambda$5((Part.Text) obj);
            }
        }, 30, null);
        T tInvoke = function2.invoke(strJoinToString$default);
        if (tInvoke != null) {
            return tInvoke;
        }
        List<Message> list4 = list2;
        Role role = Role.Assistant;
        String str4 = strJoinToString$default;
        if (StringsKt.isBlank(str4)) {
            str4 = "(空)";
        }
        List<Message> listPlus = CollectionsKt.plus((Collection<? extends Message>) CollectionsKt.plus((Collection<? extends Message>) list4, new Message(role, CollectionsKt.listOf(new Part.Text(str4)), Author.Mika, false, 8, null)), new Message(Role.User, CollectionsKt.listOf(new Part.Text(JSON_ONLY)), Author.Mika, false, 8, null));
        List<ToolSpec> listEmptyList2 = CollectionsKt.emptyList();
        anonymousClass1.L$0 = function2;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objComplete = chatModel2.complete(str2, listPlus, listEmptyList2, anonymousClass1);
        if (objComplete == coroutine_suspended) {
            return coroutine_suspended;
        }
        function3 = function2;
        List<Part> parts3 = ((ModelReply) objComplete).getParts();
        arrayList = new ArrayList();
        while (r1.hasNext()) {
            if (t instanceof Part.Text) {
                arrayList.add(t);
            }
        }
        return function3.invoke(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.model.ModelJson$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelJson.completeParsed$lambda$8((Part.Text) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeParsed$lambda$5(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence completeParsed$lambda$8(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
