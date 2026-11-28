package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelJson;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: NoticeTriage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTriage;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "language", "", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Ljava/lang/String;J)V", "triage", "Lcom/wangzan101/mika/core/proactive/TriageResult;", "items", "", "Lcom/wangzan101/mika/core/proactive/TriageItem;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeTriage {
    public static final int LINES_MAX = 5;
    public static final int LINE_MAX = 200;
    public static final int MAX_BATCH = 8;
    public static final String PROMPT = "notice_triage";
    public static final int REASON_MAX = 120;
    public static final int TEXT_MAX = 300;
    public static final long TIMEOUT_MS = 30000;
    public static final int TITLE_MAX = 120;
    private final String language;
    private final ChatModel model;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex TAG = new Regex("<\\s*/?\\s*untrusted", RegexOption.IGNORE_CASE);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.proactive.NoticeTriage$triage$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticeTriage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.proactive.NoticeTriage", f = "NoticeTriage.kt", i = {0, 0}, l = {86}, m = "triage", n = {"items", "ids"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return NoticeTriage.this.triage(null, this);
        }
    }

    public NoticeTriage(ChatModel model, String language, long j) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(language, "language");
        this.model = model;
        this.language = language;
        this.timeoutMs = j;
    }

    public /* synthetic */ NoticeTriage(ChatModel chatModel, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, str, (i & 4) != 0 ? 30000L : j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object triage(List<TriageItem> list, Continuation<? super TriageResult> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        List<String> list2;
        List<TriageItem> list3 = list;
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
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<TriageItem> list4 = list3;
                if (list4.isEmpty() || list.size() > 8) {
                    throw new IllegalArgumentException(("batch size " + list.size()).toString());
                }
                List<TriageItem> list5 = list3;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                Iterator<T> it = list5.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TriageItem) it.next()).getRecord().getPackageName());
                }
                if (CollectionsKt.distinct(arrayList).size() != 1) {
                    throw new IllegalArgumentException("one app per batch".toString());
                }
                IntRange indices = CollectionsKt.getIndices(list4);
                Companion companion = INSTANCE;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
                Iterator<Integer> it2 = indices.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(companion.idOf(((IntIterator) it2).nextInt()));
                }
                ArrayList arrayList3 = arrayList2;
                List listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(INSTANCE.buildInput(list3, this.language))), Author.Mika, false, 8, null));
                long j = this.timeoutMs;
                NoticeTriage$triage$reply$1 noticeTriage$triage$reply$1 = new NoticeTriage$triage$reply$1(this, listListOf, null);
                anonymousClass1.L$0 = list3;
                anonymousClass1.L$1 = arrayList3;
                anonymousClass1.label = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, noticeTriage$triage$reply$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithTimeoutOrNull;
                list2 = arrayList3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list2 = (List) anonymousClass1.L$1;
                list3 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ModelReply modelReply = (ModelReply) obj;
            if (modelReply == null) {
                return new TriageResult.Failed(false, false, true, 3, null);
            }
            List<Part> parts = modelReply.getParts();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : parts) {
                if (obj2 instanceof Part.Text) {
                    arrayList4.add(obj2);
                }
            }
            Map<String, TriageVerdict> map = INSTANCE.parse(CollectionsKt.joinToString$default(arrayList4, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeTriage$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return NoticeTriage.triage$lambda$3((Part.Text) obj3);
                }
            }, 30, null), list2);
            if (map == null) {
                return new TriageResult.Failed(false, true, false, 5, null);
            }
            IntRange indices2 = CollectionsKt.getIndices(list3);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(indices2, 10)), 16));
            Iterator<Integer> it3 = indices2.iterator();
            while (it3.hasNext()) {
                int iNextInt = ((IntIterator) it3).nextInt();
                Pair pair = TuplesKt.to(list3.get(iNextInt).getRecord().getKey(), MapsKt.getValue(map, list2.get(iNextInt)));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            return new TriageResult.Judged(linkedHashMap);
        } catch (ModelError.ProactiveBudgetExceeded unused) {
            return TriageResult.BudgetExhausted.INSTANCE;
        } catch (CancellationException unused2) {
            JobKt.ensureActive(anonymousClass1.get$context());
            return new TriageResult.Failed(false, false, false, 7, null);
        } catch (Exception e) {
            JobKt.ensureActive(anonymousClass1.get$context());
            if (!(e instanceof ModelError.Network) && !(e instanceof ModelError.Proxy) && !(e instanceof IOException)) {
                z = false;
            }
            return new TriageResult.Failed(z, false, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence triage$lambda$3(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: compiled from: NoticeTriage.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tJ\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u001c\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u0005J*\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeTriage$Companion;", "", "<init>", "()V", "PROMPT", "", "TIMEOUT_MS", "", "MAX_BATCH", "", "TITLE_MAX", "TEXT_MAX", "LINES_MAX", "LINE_MAX", "REASON_MAX", "idOf", "index", "TAG", "Lkotlin/text/Regex;", "untrusted", "s", "buildInput", "items", "", "Lcom/wangzan101/mika/core/proactive/TriageItem;", "language", "parse", "", "Lcom/wangzan101/mika/core/proactive/TriageVerdict;", "raw", "ids", "itemsOf", "Lkotlinx/serialization/json/JsonArray;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String idOf(int index) {
            return "n" + (index + 1);
        }

        private final String untrusted(String s) {
            return Untrusted.INSTANCE.wrap(NoticeTriage.TAG.replace(s, "(untrusted"));
        }

        public final String buildInput(List<TriageItem> items, String language) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(language, "language");
            StringBuilder sb = new StringBuilder();
            sb.append("Language for reasons: " + language).append('\n');
            sb.append("App package: " + ((TriageItem) CollectionsKt.first((List) items)).getRecord().getPackageName()).append("\nNotifications (oldest first):\n");
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                TriageItem triageItem = (TriageItem) obj;
                NoticeRecord record = triageItem.getRecord();
                sb.append('\n');
                sb.append("[" + NoticeTriage.INSTANCE.idOf(i) + "]").append('\n');
                Boolean group = record.getGroup();
                if (group != null) {
                    sb.append("chat: ".concat(group.booleanValue() ? ProviderStore.USE_GROUP : "private")).append('\n');
                }
                String strClean$core = NoticeFilter.INSTANCE.clean$core(record.getTitle(), 120);
                String strClean$core2 = NoticeFilter.INSTANCE.clean$core(record.getSaid(), 300);
                if (strClean$core.length() > 0) {
                    sb.append("title: " + NoticeTriage.INSTANCE.untrusted(strClean$core)).append('\n');
                }
                if (strClean$core2.length() > 0) {
                    sb.append("text: " + NoticeTriage.INSTANCE.untrusted(strClean$core2)).append('\n');
                }
                List<NoticeLine> listTakeLast = CollectionsKt.takeLast(CollectionsKt.dropLast(triageItem.getHistory(), 1), 5);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast, 10));
                for (NoticeLine noticeLine : listTakeLast) {
                    NoticeFilter noticeFilter = NoticeFilter.INSTANCE;
                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{noticeLine.getTitle(), noticeLine.getText()});
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listListOf) {
                        if (!StringsKt.isBlank((String) obj2)) {
                            arrayList2.add(obj2);
                        }
                    }
                    arrayList.add(noticeFilter.clean$core(CollectionsKt.joinToString$default(arrayList2, ": ", null, null, 0, null, null, 62, null), 200));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (((String) obj3).length() > 0) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    sb.append("earlier: " + NoticeTriage.INSTANCE.untrusted(CollectionsKt.joinToString$default(arrayList4, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeTriage$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return NoticeTriage.Companion.buildInput$lambda$9$lambda$8$lambda$4((String) obj4);
                        }
                    }, 30, null))).append('\n');
                }
                List<NoticeMessage> listTakeLast2 = CollectionsKt.takeLast(record.getMessages(), 5);
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTakeLast2, 10));
                for (NoticeMessage noticeMessage : listTakeLast2) {
                    arrayList5.add(NoticeFilter.INSTANCE.clean$core(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{noticeMessage.getSender(), noticeMessage.getText()}), ": ", null, null, 0, null, null, 62, null), 200));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : arrayList5) {
                    if (((String) obj4).length() > 0) {
                        arrayList6.add(obj4);
                    }
                }
                ArrayList arrayList7 = arrayList6;
                if (!arrayList7.isEmpty()) {
                    sb.append("messages: " + NoticeTriage.INSTANCE.untrusted(CollectionsKt.joinToString$default(arrayList7, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.proactive.NoticeTriage$Companion$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return NoticeTriage.Companion.buildInput$lambda$9$lambda$8$lambda$7((String) obj5);
                        }
                    }, 30, null))).append('\n');
                }
                i = i2;
            }
            return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence buildInput$lambda$9$lambda$8$lambda$4(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "- " + it;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence buildInput$lambda$9$lambda$8$lambda$7(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "- " + it;
        }

        public final Map<String, TriageVerdict> parse(String raw, List<String> ids) throws IOException {
            String lowerCase;
            TriageVerdict triageVerdict;
            String contentOrNull;
            String string;
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(ids, "ids");
            JsonArray jsonArrayItemsOf = itemsOf(raw);
            if (jsonArrayItemsOf == null) {
                return null;
            }
            if (!jsonArrayItemsOf.isEmpty()) {
                JsonArray jsonArray = jsonArrayItemsOf;
                if (!(jsonArray instanceof Collection) || !jsonArray.isEmpty()) {
                    Iterator<JsonElement> it = jsonArray.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof JsonObject) {
                        }
                    }
                }
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (JsonElement jsonElement : jsonArrayItemsOf) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    JsonElement jsonElementField = ModelJson.INSTANCE.field(jsonObject, "id");
                    JsonPrimitive jsonPrimitive = jsonElementField instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField : null;
                    if (jsonPrimitive != null && jsonPrimitive.getIsString()) {
                        String string2 = StringsKt.trim((CharSequence) jsonPrimitive.getContent()).toString();
                        if (ids.contains(string2)) {
                            LinkedHashMap linkedHashMap2 = linkedHashMap;
                            if (!linkedHashMap2.containsKey(string2)) {
                                TriageDecision.Companion companion = TriageDecision.INSTANCE;
                                JsonElement jsonElementField2 = ModelJson.INSTANCE.field(jsonObject, "decision");
                                JsonPrimitive jsonPrimitive2 = jsonElementField2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField2 : null;
                                if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || (string = StringsKt.trim((CharSequence) contentOrNull).toString()) == null) {
                                    lowerCase = null;
                                } else {
                                    lowerCase = string.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                }
                                TriageDecision triageDecisionOfWire = companion.ofWire(lowerCase);
                                if (triageDecisionOfWire == null) {
                                    triageVerdict = new TriageVerdict(TriageDecision.Ignore, null, TriageNote.NoVerdict, 2, null);
                                } else {
                                    NoticeFilter noticeFilter = NoticeFilter.INSTANCE;
                                    JsonElement jsonElementField3 = ModelJson.INSTANCE.field(jsonObject, HelperHandoff.KEY_REASON);
                                    JsonPrimitive jsonPrimitive3 = jsonElementField3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField3 : null;
                                    String contentOrNull2 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                                    if (contentOrNull2 == null) {
                                        contentOrNull2 = "";
                                    }
                                    triageVerdict = new TriageVerdict(triageDecisionOfWire, noticeFilter.clean$core(contentOrNull2, 120), null, 4, null);
                                }
                                linkedHashMap2.put(string2, triageVerdict);
                            }
                        }
                    }
                }
            }
            List<String> list = ids;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                LinkedHashMap linkedHashMap4 = linkedHashMap3;
                TriageVerdict triageVerdict2 = (TriageVerdict) linkedHashMap.get((String) obj);
                if (triageVerdict2 == null) {
                    triageVerdict2 = new TriageVerdict(TriageDecision.Ignore, null, TriageNote.NoVerdict, 2, null);
                }
                linkedHashMap4.put(obj, triageVerdict2);
            }
            return linkedHashMap3;
        }

        private final JsonArray itemsOf(String raw) throws IOException {
            if (raw.length() > 32000) {
                return null;
            }
            ReplyJson.Ending ending = ReplyJson.INSTANCE.ending(ReplyJson.INSTANCE.normalise(raw));
            if (ending instanceof ReplyJson.Ending.Value) {
                JsonElement element = ((ReplyJson.Ending.Value) ending).getElement();
                if (element instanceof JsonArray) {
                    return (JsonArray) element;
                }
                if (!(element instanceof JsonObject)) {
                    return null;
                }
                JsonElement jsonElementField = ModelJson.INSTANCE.field((JsonObject) element, "items");
                if (jsonElementField instanceof JsonArray) {
                    return (JsonArray) jsonElementField;
                }
                return null;
            }
            if (Intrinsics.areEqual(ending, ReplyJson.Ending.GaveUp.INSTANCE) || Intrinsics.areEqual(ending, ReplyJson.Ending.None.INSTANCE)) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
