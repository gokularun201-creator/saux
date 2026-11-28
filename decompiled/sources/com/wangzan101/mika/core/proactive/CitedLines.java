package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.model.ModelJson;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: CitedLines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000bJ'\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/CitedLines;", "", "<init>", "()V", "parse", "Lcom/wangzan101/mika/core/proactive/CitedLines$Parsed;", "raw", "", "key", "idPrefix", "count", "", "maxItems", "maxLen", "id", "prefix", "index", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Integer;", "Parsed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CitedLines {
    public static final CitedLines INSTANCE = new CitedLines();

    private CitedLines() {
    }

    /* JADX INFO: compiled from: CitedLines.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/proactive/CitedLines$Parsed;", "", "lines", "", "Lcom/wangzan101/mika/core/proactive/NoteSignal;", "dropped", "", "Lcom/wangzan101/mika/core/proactive/NoteDrop;", "", TaskService.EXTRA_BRIEF, "", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)V", "getLines", "()Ljava/util/List;", "getDropped", "()Ljava/util/Map;", "getBrief", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Parsed {
        private final String brief;
        private final Map<NoteDrop, Integer> dropped;
        private final List<NoteSignal> lines;

        public Parsed(List<NoteSignal> lines, Map<NoteDrop, Integer> dropped, String str) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(dropped, "dropped");
            this.lines = lines;
            this.dropped = dropped;
            this.brief = str;
        }

        public /* synthetic */ Parsed(List list, Map map, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, map, (i & 4) != 0 ? null : str);
        }

        public final String getBrief() {
            return this.brief;
        }

        public final Map<NoteDrop, Integer> getDropped() {
            return this.dropped;
        }

        public final List<NoteSignal> getLines() {
            return this.lines;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01be  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:124:0x021b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    public final Parsed parse(String raw, String key, String idPrefix, int count, int maxItems, int maxLen) throws IOException {
        String content;
        JsonArray jsonArray;
        List listDistinct;
        JsonElement jsonElementField;
        JsonPrimitive jsonPrimitive;
        String content2;
        String strClean$core;
        String string;
        Integer numIndex;
        String content3;
        String string2;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(idPrefix, "idPrefix");
        String strBrief = null;
        if (raw.length() > 32000) {
            return null;
        }
        ReplyJson.Ending ending = ReplyJson.INSTANCE.ending(ReplyJson.INSTANCE.normalise(raw));
        if (ending instanceof ReplyJson.Ending.Value) {
            JsonElement element = ((ReplyJson.Ending.Value) ending).getElement();
            boolean z = false;
            if (element instanceof JsonArray) {
                jsonArray = (JsonArray) element;
                content = null;
            } else if (element instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) element;
                JsonElement jsonElementField2 = ModelJson.INSTANCE.field(jsonObject, TaskService.EXTRA_BRIEF);
                JsonPrimitive jsonPrimitive2 = jsonElementField2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementField2 : null;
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
                JsonElement jsonElementField3 = ModelJson.INSTANCE.field(jsonObject, key);
                jsonArray = jsonElementField3 instanceof JsonArray ? (JsonArray) jsonElementField3 : null;
                if (jsonArray == null) {
                    return null;
                }
            }
            if (!jsonArray.isEmpty()) {
                JsonArray jsonArray2 = jsonArray;
                if (!(jsonArray2 instanceof Collection) || !jsonArray2.isEmpty()) {
                    Iterator<JsonElement> it = jsonArray2.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof JsonObject) {
                        }
                    }
                }
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (JsonElement jsonElement : jsonArray) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement2 = jsonElement;
                if (i >= maxItems) {
                    parse$drop(linkedHashMap, NoteDrop.OverLimit);
                } else {
                    JsonObject jsonObject2 = jsonElement2 instanceof JsonObject ? (JsonObject) jsonElement2 : null;
                    if (jsonObject2 == null) {
                        parse$drop(linkedHashMap, NoteDrop.Malformed);
                    } else {
                        JsonElement jsonElementField4 = ModelJson.INSTANCE.field(jsonObject2, "ids");
                        JsonArray jsonArrayEmptyList = jsonElementField4 instanceof JsonArray ? (JsonArray) jsonElementField4 : null;
                        if (jsonArrayEmptyList == null) {
                            jsonArrayEmptyList = CollectionsKt.emptyList();
                        }
                        Iterable<JsonElement> iterable = jsonArrayEmptyList;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                        for (JsonElement jsonElement3 : iterable) {
                            JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                            if (jsonPrimitive3 == null) {
                                numIndex = null;
                            } else {
                                if (!jsonPrimitive3.getIsString()) {
                                    jsonPrimitive3 = null;
                                }
                                if (jsonPrimitive3 == null || (content3 = jsonPrimitive3.getContent()) == null || (string2 = StringsKt.trim((CharSequence) content3).toString()) == null) {
                                    numIndex = null;
                                } else {
                                    numIndex = INSTANCE.index(string2, idPrefix, count);
                                }
                            }
                            arrayList2.add(numIndex);
                        }
                        ArrayList arrayList3 = arrayList2;
                        if ((arrayList3 instanceof Collection) && arrayList3.isEmpty()) {
                            listDistinct = CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList3));
                            if (listDistinct.isEmpty()) {
                                parse$drop(linkedHashMap, NoteDrop.NoIds);
                            } else {
                                jsonElementField = ModelJson.INSTANCE.field(jsonObject2, "text");
                                if (jsonElementField instanceof JsonPrimitive) {
                                    jsonPrimitive = (JsonPrimitive) jsonElementField;
                                } else {
                                    jsonPrimitive = null;
                                }
                                if (jsonPrimitive == null) {
                                    content2 = null;
                                } else {
                                    if (!jsonPrimitive.getIsString()) {
                                        jsonPrimitive = null;
                                    }
                                    if (jsonPrimitive != null) {
                                        content2 = jsonPrimitive.getContent();
                                    } else {
                                        content2 = null;
                                    }
                                }
                                if (content2 == null) {
                                    content2 = "";
                                }
                                strClean$core = NoticeFilter.INSTANCE.clean$core(content2, 1000);
                                if (strClean$core.length() == 0) {
                                    parse$drop(linkedHashMap, NoteDrop.Malformed);
                                } else if (LearnText.INSTANCE.sensitive(strClean$core)) {
                                    parse$drop(linkedHashMap, NoteDrop.Sensitive);
                                } else {
                                    string = StringsKt.trim((CharSequence) NoticeFilter.INSTANCE.cap$core(LearnText.INSTANCE.maskLinksAndLongNumbers(strClean$core, 6), maxLen)).toString();
                                    if (string.length() == 0) {
                                        parse$drop(linkedHashMap, NoteDrop.Malformed);
                                    } else {
                                        arrayList.add(new NoteSignal(listDistinct, string));
                                    }
                                }
                            }
                        } else {
                            Iterator it2 = arrayList3.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    listDistinct = CollectionsKt.distinct(CollectionsKt.filterNotNull(arrayList3));
                                    if (listDistinct.isEmpty()) {
                                        parse$drop(linkedHashMap, NoteDrop.NoIds);
                                    } else {
                                        jsonElementField = ModelJson.INSTANCE.field(jsonObject2, "text");
                                        if (jsonElementField instanceof JsonPrimitive) {
                                            jsonPrimitive = (JsonPrimitive) jsonElementField;
                                        } else {
                                            jsonPrimitive = null;
                                        }
                                        if (jsonPrimitive == null) {
                                            content2 = null;
                                        } else {
                                            if (!jsonPrimitive.getIsString()) {
                                                jsonPrimitive = null;
                                            }
                                            if (jsonPrimitive != null) {
                                                content2 = jsonPrimitive.getContent();
                                            } else {
                                                content2 = null;
                                            }
                                        }
                                        if (content2 == null) {
                                            content2 = "";
                                        }
                                        strClean$core = NoticeFilter.INSTANCE.clean$core(content2, 1000);
                                        if (strClean$core.length() == 0) {
                                            parse$drop(linkedHashMap, NoteDrop.Malformed);
                                        } else if (LearnText.INSTANCE.sensitive(strClean$core)) {
                                            parse$drop(linkedHashMap, NoteDrop.Sensitive);
                                        } else {
                                            string = StringsKt.trim((CharSequence) NoticeFilter.INSTANCE.cap$core(LearnText.INSTANCE.maskLinksAndLongNumbers(strClean$core, 6), maxLen)).toString();
                                            if (string.length() == 0) {
                                                parse$drop(linkedHashMap, NoteDrop.Malformed);
                                            } else {
                                                arrayList.add(new NoteSignal(listDistinct, string));
                                            }
                                        }
                                    }
                                } else if (((Integer) it2.next()) == null) {
                                    parse$drop(linkedHashMap, NoteDrop.UnknownId);
                                }
                            }
                        }
                    }
                    i = i2;
                }
                i = i2;
            }
            if (!arrayList.isEmpty()) {
                Set setKeySet = linkedHashMap.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                Set set = setKeySet;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it3 = set.iterator();
                    do {
                        if (!it3.hasNext()) {
                            z = true;
                            break;
                        }
                    } while (((NoteDrop) it3.next()) == NoteDrop.OverLimit);
                } else {
                    z = true;
                    break;
                }
            }
            ArrayList arrayList4 = arrayList;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            if (z && content != null) {
                strBrief = LearnText.INSTANCE.brief(content);
            }
            return new Parsed(arrayList4, linkedHashMap2, strBrief);
        }
        return null;
    }

    private static final void parse$drop(LinkedHashMap<NoteDrop, Integer> linkedHashMap, NoteDrop noteDrop) {
        LinkedHashMap<NoteDrop, Integer> linkedHashMap2 = linkedHashMap;
        Integer num = linkedHashMap.get(noteDrop);
        linkedHashMap2.put(noteDrop, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public final String id(String prefix, int index) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return prefix + (index + 1);
    }

    private final Integer index(String id, String prefix, int count) {
        if (!StringsKt.startsWith$default(id, prefix, false, 2, (Object) null)) {
            return null;
        }
        String strSubstring = id.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strSubstring);
        if (intOrNull == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(intOrNull.intValue() - 1);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue >= count || !Intrinsics.areEqual(INSTANCE.id(prefix, iIntValue), id)) {
            return null;
        }
        return numValueOf;
    }
}
