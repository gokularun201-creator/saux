package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelJson;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MemoryExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@¢\u0006\u0002\u0010\u0012JJ\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J*\u0010\u001a\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryExtractor;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;)V", "extract", "", "Lcom/wangzan101/mika/core/learn/memory/Change;", "utterances", "", "related", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "store", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", TaskService.EXTRA_SOURCE, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/learn/memory/MemorySource;", "(Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/learn/memory/MemoryStore;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apply", "o", "Lkotlinx/serialization/json/JsonObject;", "labels", "", "said", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "request", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryExtractor {
    public static final int MAX_OPS = 5;
    public static final int MAX_RELATED = 10;
    private final ChatModel model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex FORGET = new Regex("忘|别记|删|不用记|forget", RegexOption.IGNORE_CASE);
    private static final Regex ONE_OFF = new Regex("这次|这一次|今天先|this time", RegexOption.IGNORE_CASE);
    private static final Lazy<String> PROMPT$delegate = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.learn.memory.MemoryExtractor$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MemoryExtractor.PROMPT_delegate$lambda$18();
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.memory.MemoryExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemoryExtractor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.memory.MemoryExtractor", f = "MemoryExtractor.kt", i = {0, 0, 0, 0}, l = {51}, m = "extract", n = {"utterances", "store", TaskService.EXTRA_SOURCE, "labels"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return MemoryExtractor.this.extract(null, null, null, null, this);
        }
    }

    public MemoryExtractor(ChatModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object extract(List<String> list, List<MemoryItem> list2, MemoryStore memoryStore, Function1<? super String, MemorySource> function1, Continuation<? super List<? extends Change>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Map<String, MemoryItem> map;
        MemoryStore memoryStore2;
        Function1<? super String, MemorySource> function2;
        Object objCompleteParsed;
        List list3;
        List<String> list4 = list;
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
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> list5 = list4;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator<T> it = list5.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (StringsKt.isBlank((String) it.next()));
                    List listTake = CollectionsKt.take(list2, 10);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                    int i2 = 0;
                    for (Object obj2 : listTake) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(TuplesKt.to("#" + i3, (MemoryItem) obj2));
                        i2 = i3;
                    }
                    map = MapsKt.toMap(arrayList);
                    try {
                        ModelJson modelJson = ModelJson.INSTANCE;
                        ChatModel chatModel = this.model;
                        Companion companion = INSTANCE;
                        String prompt = companion.getPROMPT();
                        List<Message> listListOf = CollectionsKt.listOf(new Message(Role.User, CollectionsKt.listOf(new Part.Text(request(list4, map))), Author.Mika, false, 8, null));
                        MemoryExtractor$extract$ops$1 memoryExtractor$extract$ops$1 = new MemoryExtractor$extract$ops$1(companion);
                        anonymousClass2.L$0 = list4;
                        memoryStore2 = memoryStore;
                        try {
                            anonymousClass2.L$1 = memoryStore2;
                            function2 = function1;
                            try {
                                anonymousClass2.L$2 = function2;
                                anonymousClass2.L$3 = map;
                                anonymousClass2.label = 1;
                                objCompleteParsed = modelJson.completeParsed(chatModel, prompt, listListOf, memoryExtractor$extract$ops$1, anonymousClass2);
                                if (objCompleteParsed == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list3 = (List) objCompleteParsed;
                            } catch (Exception unused) {
                                list3 = null;
                            }
                        } catch (Exception unused2) {
                            function2 = function1;
                            list3 = null;
                        }
                    } catch (Exception unused3) {
                        memoryStore2 = memoryStore;
                    }
                }
                return CollectionsKt.emptyList();
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map<String, MemoryItem> map2 = (Map) anonymousClass2.L$3;
            Function1<? super String, MemorySource> function3 = (Function1) anonymousClass2.L$2;
            MemoryStore memoryStore3 = (MemoryStore) anonymousClass2.L$1;
            List<String> list6 = (List) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                function2 = function3;
                memoryStore2 = memoryStore3;
                objCompleteParsed = obj;
                map = map2;
                list4 = list6;
                list3 = (List) objCompleteParsed;
            } catch (Exception unused4) {
                map = map2;
                function2 = function3;
                memoryStore2 = memoryStore3;
                list4 = list6;
                list3 = null;
            }
            Map<String, MemoryItem> map3 = map;
            if (list3 == null) {
                return CollectionsKt.emptyList();
            }
            UserUtterances userUtterances = new UserUtterances();
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                userUtterances.add((String) it2.next());
            }
            List listTake2 = CollectionsKt.take(list3, 5);
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = listTake2.iterator();
            while (it3.hasNext()) {
                Change changeApply = apply((JsonObject) it3.next(), map3, userUtterances, memoryStore2, function2);
                if (changeApply != null) {
                    arrayList2.add(changeApply);
                }
            }
            return arrayList2;
        } catch (CancellationException e) {
            throw e;
        }
    }

    private static final String apply$str(JsonObject jsonObject, String str) {
        String contentOrNull;
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
            return null;
        }
        return StringsKt.trim((CharSequence) contentOrNull).toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    private final Change apply(JsonObject o, Map<String, MemoryItem> labels, UserUtterances said, MemoryStore store, Function1<? super String, MemorySource> source) throws Throwable {
        ArrayList arrayListEmptyList;
        MemoryItem memoryItem;
        String strApply$str;
        MemoryKind next;
        String strApply$str2;
        String content;
        String strApply$str3 = apply$str(o, "quote");
        if (strApply$str3 == null) {
            return null;
        }
        if (!said.contains(strApply$str3)) {
            strApply$str3 = null;
        }
        if (strApply$str3 == null) {
            return null;
        }
        Object obj = o.get("keywords");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                if (jsonPrimitive == null) {
                    content = null;
                } else {
                    if (!jsonPrimitive.getIsString()) {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        content = jsonPrimitive.getContent();
                    } else {
                        content = null;
                    }
                }
                if (content != null) {
                    arrayList.add(content);
                }
            }
            arrayListEmptyList = arrayList;
        }
        String strApply$str4 = apply$str(o, "target");
        if (strApply$str4 != null) {
            memoryItem = labels.get(strApply$str4);
            if (memoryItem == null) {
                memoryItem = labels.get("#" + strApply$str4);
            }
        } else {
            memoryItem = null;
        }
        String strApply$str5 = apply$str(o, "op");
        if (strApply$str5 == null) {
            return null;
        }
        int iHashCode = strApply$str5.hashCode();
        if (iHashCode == -1268784659) {
            if (!strApply$str5.equals("forget") || memoryItem == null || !FORGET.containsMatchIn(strApply$str3)) {
                return null;
            }
            Object objM7692forgetIoAF18A = store.m7692forgetIoAF18A(memoryItem.getId());
            return (Change) (Result.m9755isFailureimpl(objM7692forgetIoAF18A) ? null : objM7692forgetIoAF18A);
        }
        if (iHashCode == -838846263) {
            if (strApply$str5.equals("update") && memoryItem != null && !ONE_OFF.containsMatchIn(strApply$str3) && (strApply$str = apply$str(o, "content")) != null) {
                if (!apply$fromUser(arrayListEmptyList, said, strApply$str3, strApply$str)) {
                    strApply$str = null;
                }
                if (strApply$str != null) {
                    String id = memoryItem.getId();
                    if (arrayListEmptyList.isEmpty()) {
                        arrayListEmptyList = null;
                    }
                    Object objM7693updateBWLJW6A = store.m7693updateBWLJW6A(id, strApply$str, arrayListEmptyList, source.invoke(strApply$str3));
                    return (Change) (Result.m9755isFailureimpl(objM7693updateBWLJW6A) ? null : objM7693updateBWLJW6A);
                }
            }
            return null;
        }
        if (iHashCode != 96417 || !strApply$str5.equals("add")) {
            return null;
        }
        Iterator<MemoryKind> it = MemoryKind.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.name(), apply$str(o, "kind")));
        MemoryKind memoryKind = next;
        if (memoryKind != null && (strApply$str2 = apply$str(o, "content")) != null) {
            if (!apply$fromUser(arrayListEmptyList, said, strApply$str3, strApply$str2)) {
                strApply$str2 = null;
            }
            if (strApply$str2 != null) {
                Object objM7691addBWLJW6A = store.m7691addBWLJW6A(memoryKind, strApply$str2, arrayListEmptyList, source.invoke(strApply$str3));
                return (Change) (Result.m9755isFailureimpl(objM7691addBWLJW6A) ? null : objM7691addBWLJW6A);
            }
        }
        return null;
    }

    private static final boolean apply$fromUser(List<String> list, UserUtterances userUtterances, String str, String str2) {
        List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(str2), (Iterable) list);
        if ((listPlus instanceof Collection) && listPlus.isEmpty()) {
            return true;
        }
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            if (!userUtterances.unsupportedSpecifics((String) it.next(), str).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private final String request(List<String> utterances, Map<String, MemoryItem> labels) {
        StringBuilder sb = new StringBuilder("用户本次说的话:\n");
        ArrayList arrayList = new ArrayList();
        for (Object obj : utterances) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        int i = 0;
        for (Object obj2 : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sb.append(i2 + ". " + ((String) obj2)).append('\n');
            i = i2;
        }
        sb.append('\n');
        if (labels.isEmpty()) {
            sb.append("已有的相关记忆:无");
        } else {
            sb.append("已有的相关记忆:\n");
            for (Map.Entry<String, MemoryItem> entry : labels.entrySet()) {
                String key = entry.getKey();
                MemoryItem value = entry.getValue();
                sb.append(key + " [" + value.getKind().name() + "] " + value.getContent()).append('\n');
            }
        }
        return StringsKt.trimEnd((CharSequence) sb.toString()).toString();
    }

    /* JADX INFO: compiled from: MemoryExtractor.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0011J\u001d\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00112\u0006\u0010\u001b\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/MemoryExtractor$Companion;", "", "<init>", "()V", "MAX_OPS", "", "MAX_RELATED", "FORGET", "Lkotlin/text/Regex;", "ONE_OFF", "PROMPT", "", "getPROMPT", "()Ljava/lang/String;", "PROMPT$delegate", "Lkotlin/Lazy;", "related", "", "Lcom/wangzan101/mika/core/learn/memory/MemoryItem;", "utterances", "items", "notes", "Lcom/wangzan101/mika/core/learn/memory/MemoryNote;", "changes", "Lcom/wangzan101/mika/core/learn/memory/Change;", "parse", "Lkotlinx/serialization/json/JsonObject;", "text", "parse$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getPROMPT() {
            return (String) MemoryExtractor.PROMPT$delegate.getValue();
        }

        public final List<MemoryItem> related(List<String> utterances, List<MemoryItem> items) {
            Intrinsics.checkNotNullParameter(utterances, "utterances");
            Intrinsics.checkNotNullParameter(items, "items");
            List<Pair<MemoryItem, Double>> listSearch = new MemoryIndex(items).search(CollectionsKt.joinToString$default(utterances, StringUtils.LF, null, null, 0, null, null, 62, null), 10, true);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSearch, 10));
            Iterator<T> it = listSearch.iterator();
            while (it.hasNext()) {
                arrayList.add((MemoryItem) ((Pair) it.next()).getFirst());
            }
            return arrayList;
        }

        public final List<MemoryNote> notes(List<? extends Change> changes) {
            MemoryNote memoryNote;
            Intrinsics.checkNotNullParameter(changes, "changes");
            List<? extends Change> list = changes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Change change : list) {
                if (change instanceof Change.Added) {
                    Change.Added added = (Change.Added) change;
                    memoryNote = added.getItem().getStatus() == MemoryStatus.pending ? new MemoryNote(NoteKind.pending, added.getItem().getId(), added.getUndoToken(), added.getItem().getId()) : new MemoryNote(NoteKind.added, added.getItem().getId(), added.getUndoToken(), null);
                } else if (change instanceof Change.Updated) {
                    Change.Updated updated = (Change.Updated) change;
                    memoryNote = updated.getItem().getStatus() == MemoryStatus.pending ? new MemoryNote(NoteKind.pending, updated.getItem().getId(), updated.getUndoToken(), updated.getItem().getId()) : new MemoryNote(NoteKind.updated, updated.getItem().getId(), updated.getUndoToken(), null);
                } else {
                    if (!(change instanceof Change.Forgot)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Change.Forgot forgot = (Change.Forgot) change;
                    memoryNote = new MemoryNote(NoteKind.forgot, forgot.getBefore().getId(), forgot.getUndoToken(), null);
                }
                arrayList.add(memoryNote);
            }
            return arrayList;
        }

        public final List<JsonObject> parse$core(String text) throws IOException {
            Intrinsics.checkNotNullParameter(text, "text");
            JsonObject jsonObjectFirstObject = ModelJson.INSTANCE.firstObject(text);
            if (jsonObjectFirstObject == null) {
                return null;
            }
            JsonElement jsonElementField = ModelJson.INSTANCE.field(jsonObjectFirstObject, "ops", "operations");
            JsonArray jsonArray = jsonElementField instanceof JsonArray ? (JsonArray) jsonElementField : null;
            if (jsonArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    arrayList.add(jsonObject);
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PROMPT_delegate$lambda$18() {
        return Prompts.INSTANCE.role("memory_extract");
    }
}
